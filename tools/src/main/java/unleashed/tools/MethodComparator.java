package unleashed.tools;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.IincInsnNode;
import org.objectweb.asm.tree.IntInsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.LineNumberNode;
import org.objectweb.asm.tree.LookupSwitchInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.MultiANewArrayInsnNode;
import org.objectweb.asm.tree.TableSwitchInsnNode;
import org.objectweb.asm.tree.TryCatchBlockNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.util.Printer;

/**
 * Compares methods of two versions of a class.
 *
 * <p>Two methods match when their instructions and exception handlers are identical after
 * local variables are renumbered by live range: each value's slot number is replaced by the order
 * in which that variable first appears. This ignores how an optimizer assigned (or reused) local
 * slots, while still catching any difference in what the code does. Line numbers, local variable
 * names, stack map frames, max stack/locals and constant-pool layout are ignored.
 */
public final class MethodComparator {
    private MethodComparator() {}

    public static List<MethodResult> compare(ClassNode original, ClassNode rebuilt) {
        Map<String, MethodNode> rebuiltByKey = new LinkedHashMap<>();
        for (MethodNode m : rebuilt.methods) rebuiltByKey.put(m.name + m.desc, m);
        List<MethodResult> out = new ArrayList<>();
        for (MethodNode o : original.methods) {
            MethodNode r = rebuiltByKey.remove(o.name + o.desc);
            if (r == null) {
                out.add(new MethodResult(original.name, o.name, o.desc, MethodResult.Status.MISSING, "not in rebuild"));
                continue;
            }
            String diff = firstDifference(normalize(o), normalize(r));
            out.add(new MethodResult(original.name, o.name, o.desc,
                    diff == null ? MethodResult.Status.MATCH : MethodResult.Status.MISMATCH, diff == null ? "" : diff));
        }
        for (MethodNode r : rebuiltByKey.values()) {
            out.add(new MethodResult(original.name, r.name, r.desc, MethodResult.Status.EXTRA, "not in original"));
        }
        return out;
    }

    public static List<MethodResult> compareMissingClass(ClassNode original) {
        List<MethodResult> out = new ArrayList<>();
        for (MethodNode m : original.methods) {
            out.add(new MethodResult(original.name, m.name, m.desc, MethodResult.Status.MISSING, "class not in rebuild"));
        }
        return out;
    }

    /** One normalized instruction: the opcode name (safe to report) plus full operands (never reported). */
    record Norm(String opcode, String operands) {}

    private static String firstDifference(List<Norm> a, List<Norm> b) {
        int n = Math.min(a.size(), b.size());
        for (int i = 0; i < n; i++) {
            if (!a.get(i).equals(b.get(i))) {
                String what = a.get(i).opcode().equals(b.get(i).opcode()) ? " (operands differ)" : "";
                return "instruction " + i + ": original " + a.get(i).opcode() + ", rebuild " + b.get(i).opcode() + what;
            }
        }
        if (a.size() != b.size()) {
            return "length differs: original " + a.size() + " instructions, rebuild " + b.size();
        }
        return null;
    }

    // ---- normalization ----

    static List<Norm> normalize(MethodNode m) {
        List<AbstractInsnNode> code = new ArrayList<>();
        Map<LabelNode, Integer> labelIndex = new HashMap<>();
        for (AbstractInsnNode insn : m.instructions) {
            if (insn instanceof LabelNode l) labelIndex.put(l, code.size());
            else if (!(insn instanceof LineNumberNode) && !(insn instanceof FrameNode)) code.add(insn);
        }
        int[] web = new Webs(m, code, labelIndex).compute();

        List<Norm> out = new ArrayList<>();
        for (int i = 0; i < code.size(); i++) {
            AbstractInsnNode insn = code.get(i);
            String op = Printer.OPCODES[insn.getOpcode()];
            out.add(new Norm(op, operands(insn, web[i], labelIndex)));
        }
        for (TryCatchBlockNode t : m.tryCatchBlocks) {
            out.add(new Norm("TRYCATCH", labelIndex.get(t.start) + "," + labelIndex.get(t.end) + ","
                    + labelIndex.get(t.handler) + "," + t.type));
        }
        return out;
    }

    private static String operands(AbstractInsnNode insn, int web, Map<LabelNode, Integer> labels) {
        if (insn instanceof VarInsnNode) return "w" + web;
        if (insn instanceof IincInsnNode ii) return "w" + web + " " + ii.incr;
        if (insn instanceof IntInsnNode ii) return Integer.toString(ii.operand);
        if (insn instanceof LdcInsnNode l) return l.cst.getClass().getSimpleName() + ":" + l.cst;
        if (insn instanceof TypeInsnNode t) return t.desc;
        if (insn instanceof FieldInsnNode f) return f.owner + "." + f.name + ":" + f.desc;
        if (insn instanceof MethodInsnNode mi) return mi.owner + "." + mi.name + mi.desc + (mi.itf ? " itf" : "");
        if (insn instanceof JumpInsnNode j) return "@" + labels.get(j.label);
        if (insn instanceof TableSwitchInsnNode ts) {
            StringBuilder sb = new StringBuilder(ts.min + ".." + ts.max + " default@" + labels.get(ts.dflt));
            for (LabelNode l : ts.labels) sb.append(" @").append(labels.get(l));
            return sb.toString();
        }
        if (insn instanceof LookupSwitchInsnNode ls) {
            StringBuilder sb = new StringBuilder("default@" + labels.get(ls.dflt));
            for (int k = 0; k < ls.keys.size(); k++) sb.append(" ").append(ls.keys.get(k)).append("@").append(labels.get(ls.labels.get(k)));
            return sb.toString();
        }
        if (insn instanceof MultiANewArrayInsnNode mn) return mn.desc + " " + mn.dims;
        return "";
    }

    /**
     * Groups every local-variable store/load/iinc into "webs" (live ranges) using reaching
     * definitions, then numbers the webs in order of first appearance. Parameters (including
     * {@code this}) are webs 0..P-1 in slot order.
     */
    private static final class Webs {
        private final MethodNode m;
        private final List<AbstractInsnNode> code;
        private final Map<LabelNode, Integer> labels;

        Webs(MethodNode m, List<AbstractInsnNode> code, Map<LabelNode, Integer> labels) {
            this.m = m;
            this.code = code;
            this.labels = labels;
        }

        int[] compute() {
            int n = code.size();
            // Parameter slots.
            List<Integer> paramSlots = new ArrayList<>();
            int slot = 0;
            if ((m.access & Opcodes.ACC_STATIC) == 0) paramSlots.add(slot++);
            for (Type t : Type.getArgumentTypes(m.desc)) {
                paramSlots.add(slot);
                slot += t.getSize();
            }
            int maxLocal = slot + 1;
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
}
