package unleashed.tools;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.IincInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

/**
 * Gives every local variable live range its own slot. The original game's optimizer reused slots
 * across unrelated values (even {@code this}), which confuses decompilers. Splitting them changes
 * nothing that {@link MethodComparator} checks.
 */
public final class LocalSplitter {
    private LocalSplitter() {}

    public static ClassNode split(ClassNode c) {
        for (MethodNode m : c.methods) {
            if (m.instructions.size() > 0) split(m);
        }
        return c;
    }

    static void split(MethodNode m) {
        LiveRanges.Code code = LiveRanges.code(m);
        List<AbstractInsnNode> insns = code.insns();
        int[] web = LiveRanges.webs(m, code);
        List<Integer> params = LiveRanges.paramSlots(m);

        // Which webs (or unreachable raw slots, keyed negative) hold long/double values.
        Map<Integer, Boolean> wide = new HashMap<>();
        for (int i = 0; i < insns.size(); i++) {
            if (web[i] == -1) continue;
            int op = insns.get(i).getOpcode();
            boolean w = op == Opcodes.LLOAD || op == Opcodes.DLOAD || op == Opcodes.LSTORE || op == Opcodes.DSTORE;
            wide.merge(web[i], w, Boolean::logicalOr);
        }
        int next = params.isEmpty() ? 0 : params.get(params.size() - 1) + paramWidth(m, params.size() - 1);
        Map<Integer, Integer> slotOf = new HashMap<>();
        for (int k = 0; k < params.size(); k++) slotOf.put(k, params.get(k));
        for (int i = 0; i < insns.size(); i++) {
            int w = web[i];
            if (w == -1) continue;
            Integer slot = slotOf.get(w);
            if (slot == null) {
                slot = next;
                next += wide.get(w) ? 2 : 1;
                slotOf.put(w, slot);
            }
            AbstractInsnNode insn = insns.get(i);
            if (insn instanceof VarInsnNode v) v.var = slot;
            else if (insn instanceof IincInsnNode ii) ii.var = slot;
        }
        m.localVariables = null;
        m.maxLocals = Math.max(m.maxLocals, next);
    }

    private static int paramWidth(MethodNode m, int index) {
        boolean isStatic = (m.access & Opcodes.ACC_STATIC) != 0;
        if (!isStatic && index == 0) return 1;
        org.objectweb.asm.Type[] args = org.objectweb.asm.Type.getArgumentTypes(m.desc);
        return args[isStatic ? index : index - 1].getSize();
    }
}
