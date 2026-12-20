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
 * in which that variable first appears. Stores into local variables that are never read are
 * treated as discarding the value ("dup; store" as nothing, a lone store as POP). This ignores
 * how an optimizer assigned, reused or left behind local variables, while still catching any
 * difference in what the code does. Line numbers, local variable
 * names, stack map frames, max stack/locals and constant-pool layout are ignored.
 */
public final class MethodComparator {
    private MethodComparator() {}

    /** Method flags that must be the same. */
    static final int FLAGS = Opcodes.ACC_PUBLIC | Opcodes.ACC_PRIVATE | Opcodes.ACC_PROTECTED | Opcodes.ACC_STATIC
            | Opcodes.ACC_FINAL | Opcodes.ACC_SYNCHRONIZED | Opcodes.ACC_ABSTRACT | Opcodes.ACC_NATIVE;

    public static List<MethodResult> compare(ClassNode original, ClassNode rebuilt) {
        Map<String, MethodNode> rebuiltByKey = new LinkedHashMap<>();
        // Two rebuilt methods can end up with the same name after remapping, e.g. a source-only
        // helper named like another method's original name; calls to them can't be told apart.
        java.util.Set<String> clashes = new java.util.HashSet<>();
        for (MethodNode m : rebuilt.methods) {
            if (rebuiltByKey.put(m.name + m.desc, m) != null) clashes.add(m.name + m.desc);
        }
        List<MethodResult> out = new ArrayList<>();
        for (MethodNode o : original.methods) {
            MethodNode r = rebuiltByKey.remove(o.name + o.desc);
            if (r == null) {
                out.add(new MethodResult(original.name, o.name, o.desc, MethodResult.Status.MISSING, "not in rebuild"));
                continue;
            }
            if (clashes.remove(o.name + o.desc)) {
                out.add(new MethodResult(original.name, o.name, o.desc, MethodResult.Status.MISMATCH,
                        "two rebuilt methods have the same name and descriptor after remapping; rename the source-only one"));
                continue;
            }
            String diff = (o.access & FLAGS) != (r.access & FLAGS)
                    ? "method flags differ (static, synchronized, visibility, final, abstract or native)"
                    : hasSubroutines(o) || hasSubroutines(r)
                    ? "uses JSR/RET subroutines, which the comparison does not support"
                    : firstDifference(normalize(o), normalize(r));
            out.add(new MethodResult(original.name, o.name, o.desc,
                    diff == null ? MethodResult.Status.MATCH : MethodResult.Status.MISMATCH, diff == null ? "" : diff));
        }
        for (String k : clashes) {
            MethodNode r = rebuiltByKey.get(k);
            out.add(new MethodResult(original.name, r.name, r.desc, MethodResult.Status.EXTRA,
                    "two rebuilt methods have the same name and descriptor after remapping"));
        }
        for (MethodNode r : rebuiltByKey.values()) {
            if (clashes.contains(r.name + r.desc)) continue;
            out.add(new MethodResult(original.name, r.name, r.desc, MethodResult.Status.EXTRA, "not in original"));
        }
        return out;
    }

    /** True if the method uses JSR/RET (old-style finally blocks); the retail game has none. */
    static boolean hasSubroutines(MethodNode m) {
        for (var i : m.instructions) {
            if (i.getOpcode() == Opcodes.JSR || i.getOpcode() == Opcodes.RET) return true;
        }
        return false;
    }

    public static List<MethodResult> compareMissingClass(ClassNode original) {
        List<MethodResult> out = new ArrayList<>();
        for (MethodNode m : original.methods) {
            out.add(new MethodResult(original.name, m.name, m.desc, MethodResult.Status.MISSING, "class not in rebuild"));
        }
        return out;
    }

    /** Whether a jump, switch or exception range really targets instruction {@code index}. */
    private static boolean isJumpTarget(int index, Map<LabelNode, Integer> labels, java.util.Set<LabelNode> targets) {
        for (LabelNode l : targets) {
            Integer at = labels.get(l);
            if (at != null && at == index) return true;
        }
        return false;
    }

    /** Labels that control flow can reach (line-number and other debug labels are not included). */
    private static java.util.Set<LabelNode> targets(MethodNode m) {
        java.util.Set<LabelNode> t = new java.util.HashSet<>();
        for (AbstractInsnNode i : m.instructions) {
            if (i instanceof JumpInsnNode j) t.add(j.label);
            else if (i instanceof TableSwitchInsnNode ts) {
                t.add(ts.dflt);
                t.addAll(ts.labels);
            } else if (i instanceof LookupSwitchInsnNode ls) {
                t.add(ls.dflt);
                t.addAll(ls.labels);
            }
        }
        for (TryCatchBlockNode tc : m.tryCatchBlocks) {
            t.add(tc.start);
            t.add(tc.end);
            t.add(tc.handler);
        }
        return t;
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
        LiveRanges.Code c = LiveRanges.code(m);
        List<AbstractInsnNode> code = c.insns();
        Map<LabelNode, Integer> labelIndex = c.labels();
        int[] web = LiveRanges.webs(m, c);
        // Variables (webs) that are read somewhere. A store into any other local is unobservable:
        // the original's optimizer left such stores behind, and javac never writes them.
        java.util.Set<Integer> read = new java.util.HashSet<>();
        for (int i = 0; i < code.size(); i++) {
            int op = code.get(i).getOpcode();
            if ((op >= Opcodes.ILOAD && op <= Opcodes.ALOAD) || code.get(i) instanceof IincInsnNode) read.add(web[i]);
        }

        // Decide what each instruction becomes; unread "dup; store" pairs disappear entirely.
        java.util.Set<LabelNode> jumpTargets = targets(m);
        String[] kind = new String[code.size()]; // null = keep, "" = drop, else replacement opcode
        for (int i = 0; i < code.size(); i++) {
            int opcode = code.get(i).getOpcode();
            if (opcode >= Opcodes.ISTORE && opcode <= Opcodes.ASTORE && !read.contains(web[i])) {
                boolean wide = opcode == Opcodes.LSTORE || opcode == Opcodes.DSTORE;
                int dup = wide ? Opcodes.DUP2 : Opcodes.DUP;
                if (i > 0 && code.get(i - 1).getOpcode() == dup && kind[i - 1] == null && !isJumpTarget(i, labelIndex, jumpTargets)) {
                    kind[i - 1] = "";
                    kind[i] = "";
                } else {
                    kind[i] = wide ? "POP2" : "POP";
                }
            }
        }
        // Jump targets count only the instructions that remain.
        int[] newIndex = new int[code.size() + 1];
        for (int i = 0, n = 0; i <= code.size(); i++) {
            newIndex[i] = n;
            if (i < code.size() && !"".equals(kind[i])) n++;
        }
        Map<LabelNode, Integer> target = new HashMap<>();
        labelIndex.forEach((l, i) -> target.put(l, newIndex[i]));

        // Number the variables that remain by first use, so a removed unread store doesn't shift
        // the numbers of the variables after it.
        Map<Integer, Integer> canon = new HashMap<>();
        // Parameters keep their own numbers (they are webs 0..P-1), so reading the wrong
        // parameter is a difference; the other variables are numbered by first use.
        int params = LiveRanges.paramSlots(m).size();
        for (int k = 0; k < params; k++) canon.put(k, k);
        for (int i = 0; i < code.size(); i++) {
            AbstractInsnNode insn = code.get(i);
            if (kind[i] == null && (insn instanceof VarInsnNode || insn instanceof IincInsnNode)) {
                canon.putIfAbsent(web[i], canon.size());
            }
        }
        List<Norm> out = new ArrayList<>();
        for (int i = 0; i < code.size(); i++) {
            AbstractInsnNode insn = code.get(i);
            if (kind[i] == null) out.add(new Norm(Printer.OPCODES[insn.getOpcode()], operands(insn, canon.getOrDefault(web[i], -1), target)));
            else if (!kind[i].isEmpty()) out.add(new Norm(kind[i], ""));
        }
        for (TryCatchBlockNode t : m.tryCatchBlocks) {
            out.add(new Norm("TRYCATCH", target.get(t.start) + "," + target.get(t.end) + ","
                    + target.get(t.handler) + "," + t.type));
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
}
