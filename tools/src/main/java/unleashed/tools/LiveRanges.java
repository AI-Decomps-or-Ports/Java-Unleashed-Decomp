package unleashed.tools;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.IincInsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.LineNumberNode;
import org.objectweb.asm.tree.LookupSwitchInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TableSwitchInsnNode;
import org.objectweb.asm.tree.TryCatchBlockNode;
import org.objectweb.asm.tree.VarInsnNode;

/**
 * Groups every local-variable store/load/iinc into "webs" (live ranges) using reaching
 * definitions, then numbers the webs in order of first appearance. Parameters (including
 * {@code this}) are webs 0..P-1 in slot order.
 */
/**
 * Groups every local-variable store/load/iinc into "webs" (live ranges) using reaching
 * definitions.
 */
final class LiveRanges {
    /** A method's real instructions (no labels, line numbers or frames) and where each label points. */
    record Code(List<AbstractInsnNode> insns, Map<LabelNode, Integer> labels) {}

    static Code code(MethodNode m) {
        List<AbstractInsnNode> insns = new ArrayList<>();
        Map<LabelNode, Integer> labels = new HashMap<>();
        for (AbstractInsnNode insn : m.instructions) {
            if (insn instanceof LabelNode l) labels.put(l, insns.size());
            else if (!(insn instanceof LineNumberNode) && !(insn instanceof FrameNode)) insns.add(insn);
        }
        return new Code(insns, labels);
    }

    /**
     * Web number for every instruction that touches a local variable (-1 for others). Parameters,
     * including {@code this}, are webs 0..P-1 in slot order; other webs are numbered by first
     * appearance. Unreachable accesses get {@code -2 - slot}.
     */
    static int[] webs(MethodNode m, Code c) {
        return new LiveRanges(m, c.insns(), c.labels()).compute();
    }

    /** Slots of the method's parameters (including {@code this}), in order. */
    static List<Integer> paramSlots(MethodNode m) {
        List<Integer> slots = new ArrayList<>();
        int slot = 0;
        if ((m.access & Opcodes.ACC_STATIC) == 0) slots.add(slot++);
        for (Type t : Type.getArgumentTypes(m.desc)) {
            slots.add(slot);
            slot += t.getSize();
        }
        return slots;
    }

    private final MethodNode m;
    private final List<AbstractInsnNode> code;
    private final Map<LabelNode, Integer> labels;

    private LiveRanges(MethodNode m, List<AbstractInsnNode> code, Map<LabelNode, Integer> labels) {
        this.m = m;
        this.code = code;
        this.labels = labels;
    }

    private int[] compute() {
        int n = code.size();
        List<Integer> paramSlots = paramSlots(m);
        int maxLocal = paramSlots.isEmpty() ? 1 : paramSlots.get(paramSlots.size() - 1) + 3;
        for (AbstractInsnNode insn : code) {
            if (insn instanceof VarInsnNode v) maxLocal = Math.max(maxLocal, v.var + 2);
            if (insn instanceof IincInsnNode ii) maxLocal = Math.max(maxLocal, ii.var + 2);
        }
        // Definitions: params first, then one per store/iinc instruction.
        int p = paramSlots.size();
        int[] defOfInsn = new int[n];
        java.util.Arrays.fill(defOfInsn, -1);
        int defs = p;
        for (int i = 0; i < n; i++) if (isStore(code.get(i))) defOfInsn[i] = defs++;
        // Reaching definitions per instruction entry: one BitSet per slot.
        BitSet[][] in = new BitSet[n][];
        BitSet[] entry = emptyState(maxLocal);
        for (int k = 0; k < p; k++) entry[paramSlots.get(k)].set(k);
        List<List<Integer>> succ = successors(n);
        Deque<Integer> work = new ArrayDeque<>();
        if (n > 0) {
            in[0] = entry;
            work.add(0);
        }
        while (!work.isEmpty()) {
            int i = work.poll();
            BitSet[] outState = transfer(i, in[i], defOfInsn);
            for (int s : succ.get(i)) {
                if (s >= n) continue;
                if (in[s] == null) {
                    in[s] = copy(outState);
                    work.add(s);
                } else if (merge(in[s], outState)) {
                    work.add(s);
                }
            }
            for (int h : handlersCovering(i)) {
                boolean changed;
                if (in[h] == null) {
                    in[h] = copy(in[i]);
                    merge(in[h], outState);
                    work.add(h);
                } else {
                    changed = merge(in[h], in[i]);
                    changed |= merge(in[h], outState);
                    if (changed) work.add(h);
                }
            }
        }
        // Union-find over definitions.
        int[] parent = new int[defs];
        for (int d = 0; d < defs; d++) parent[d] = d;
        for (int i = 0; i < n; i++) {
            AbstractInsnNode insn = code.get(i);
            int v = varOf(insn);
            if (v < 0 || in[i] == null) continue;
            if (isLoad(insn) || insn instanceof IincInsnNode || insn.getOpcode() == Opcodes.RET) {
                BitSet reaching = in[i][v];
                int first = reaching.nextSetBit(0);
                if (insn instanceof IincInsnNode && first >= 0) union(parent, first, defOfInsn[i]);
                for (int d = reaching.nextSetBit(0); d >= 0; d = reaching.nextSetBit(d + 1)) {
                    if (first >= 0) union(parent, first, d);
                }
            }
        }
        // Number webs: parameters first, then in order of appearance.
        Map<Integer, Integer> number = new HashMap<>();
        for (int k = 0; k < p; k++) number.putIfAbsent(find(parent, k), number.size());
        int[] web = new int[n];
        java.util.Arrays.fill(web, -1);
        for (int i = 0; i < n; i++) {
            AbstractInsnNode insn = code.get(i);
            int v = varOf(insn);
            if (v < 0) continue;
            int d;
            if (defOfInsn[i] >= 0) d = defOfInsn[i];
            else if (in[i] != null && !in[i][v].isEmpty()) d = in[i][v].nextSetBit(0);
            else {
                web[i] = -2 - v; // unreachable or uninitialized: fall back to raw slot
                continue;
            }
            web[i] = number.computeIfAbsent(find(parent, d), k -> number.size());
        }
        return web;
    }

    private List<Integer> handlersCovering(int i) {
        List<Integer> hs = new ArrayList<>();
        for (TryCatchBlockNode t : m.tryCatchBlocks) {
            if (labels.get(t.start) <= i && i < labels.get(t.end)) hs.add(labels.get(t.handler));
        }
        return hs;
    }

    private List<List<Integer>> successors(int n) {
        List<List<Integer>> succ = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            AbstractInsnNode insn = code.get(i);
            List<Integer> s = new ArrayList<>();
            int op = insn.getOpcode();
            if (insn instanceof JumpInsnNode j) {
                s.add(labels.get(j.label));
                if (op != Opcodes.GOTO) s.add(i + 1);
            } else if (insn instanceof TableSwitchInsnNode ts) {
                s.add(labels.get(ts.dflt));
                for (LabelNode l : ts.labels) s.add(labels.get(l));
            } else if (insn instanceof LookupSwitchInsnNode ls) {
                s.add(labels.get(ls.dflt));
                for (LabelNode l : ls.labels) s.add(labels.get(l));
            } else if (!((op >= Opcodes.IRETURN && op <= Opcodes.RETURN) || op == Opcodes.ATHROW || op == Opcodes.RET)) {
                s.add(i + 1);
            }
            succ.add(s);
        }
        return succ;
    }

    private BitSet[] transfer(int i, BitSet[] state, int[] defOfInsn) {
        AbstractInsnNode insn = code.get(i);
        if (defOfInsn[i] < 0) return state;
        BitSet[] out = copy(state);
        int v = varOf(insn);
        out[v] = new BitSet();
        out[v].set(defOfInsn[i]);
        int op = insn.getOpcode();
        if ((op == Opcodes.LSTORE || op == Opcodes.DSTORE) && v + 1 < out.length) out[v + 1] = new BitSet();
        return out;
    }

    private static BitSet[] emptyState(int size) {
        BitSet[] s = new BitSet[size];
        for (int k = 0; k < size; k++) s[k] = new BitSet();
        return s;
    }

    private static BitSet[] copy(BitSet[] s) {
        BitSet[] c = new BitSet[s.length];
        for (int k = 0; k < s.length; k++) c[k] = (BitSet) s[k].clone();
        return c;
    }

    private static boolean merge(BitSet[] into, BitSet[] from) {
        boolean changed = false;
        for (int k = 0; k < into.length; k++) {
            BitSet before = (BitSet) into[k].clone();
            into[k].or(from[k]);
            changed |= !before.equals(into[k]);
        }
        return changed;
    }

    private static int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    private static void union(int[] parent, int a, int b) {
        if (a < 0 || b < 0) return;
        int ra = find(parent, a), rb = find(parent, b);
        if (ra != rb) parent[Math.max(ra, rb)] = Math.min(ra, rb);
    }

    private static int varOf(AbstractInsnNode insn) {
        if (insn instanceof VarInsnNode v) return v.var;
        if (insn instanceof IincInsnNode ii) return ii.var;
        return -1;
    }

    private static boolean isStore(AbstractInsnNode insn) {
        int op = insn.getOpcode();
        return (op >= Opcodes.ISTORE && op <= Opcodes.ASTORE) || insn instanceof IincInsnNode;
    }

    private static boolean isLoad(AbstractInsnNode insn) {
        int op = insn.getOpcode();
        return op >= Opcodes.ILOAD && op <= Opcodes.ALOAD;
    }
}
