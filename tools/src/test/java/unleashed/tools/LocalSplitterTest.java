package unleashed.tools;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.util.CheckClassAdapter;

class LocalSplitterTest {
    static int[] v(int op, int slot) {
        return new int[] {op, slot};
    }

    static Set<Integer> slotsUsed(MethodNode m) {
        Set<Integer> s = new HashSet<>();
        for (AbstractInsnNode i : m.instructions) if (i instanceof VarInsnNode vi) s.add(vi.var);
        return s;
    }

    static ClassNode roundTrip(ClassNode c) {
        ClassWriter w = new ClassWriter(ClassWriter.COMPUTE_MAXS);
        c.accept(w);
        ClassNode out = new ClassNode();
        new ClassReader(w.toByteArray()).accept(out, 0);
        return out;
    }

    @Test
    void reusedSlotIsSplitAndStillMatches() {
        ClassNode original = MethodComparatorTest.withMethod("f", "(I)Ljava/lang/Object;", Opcodes.ACC_STATIC,
                v(Opcodes.ILOAD, 0), v(Opcodes.ISTORE, 1), v(Opcodes.ILOAD, 1), Opcodes.POP,
                Opcodes.ACONST_NULL, v(Opcodes.ASTORE, 1), v(Opcodes.ALOAD, 1), Opcodes.ARETURN);
        ClassNode split = roundTrip(LocalSplitter.split(roundTrip(original)));
        assertEquals(Set.of(0, 1, 2), slotsUsed(split.methods.get(0)));
        assertEquals(List.of(MethodResult.Status.MATCH),
                MethodComparator.compare(roundTrip(original), split).stream().map(MethodResult::status).toList());
    }

    @Test
    void thisSlotIsNeverOverwrittenAfterSplit() {
        ClassNode original = MethodComparatorTest.withMethod("f", "()Ljava/lang/Object;", 0,
                v(Opcodes.ALOAD, 0), Opcodes.POP, Opcodes.ACONST_NULL, v(Opcodes.ASTORE, 0),
                v(Opcodes.ALOAD, 0), Opcodes.ARETURN);
        MethodNode m = LocalSplitter.split(roundTrip(original)).methods.get(0);
        for (AbstractInsnNode i : m.instructions) {
            if (i instanceof VarInsnNode vi && vi.getOpcode() == Opcodes.ASTORE) assertNotEquals(0, vi.var);
        }
    }

    @Test
    void wideValuesGetTwoSlots() {
        ClassNode original = MethodComparatorTest.withMethod("f", "()J", Opcodes.ACC_STATIC,
                Opcodes.ICONST_1, v(Opcodes.ISTORE, 0), Opcodes.LCONST_1, v(Opcodes.LSTORE, 0),
                v(Opcodes.LLOAD, 0), Opcodes.LRETURN);
        ClassNode split = roundTrip(LocalSplitter.split(roundTrip(original)));
        MethodNode m = split.methods.get(0);
        int intSlot = -1, longSlot = -1;
        for (AbstractInsnNode i : m.instructions) {
            if (i.getOpcode() == Opcodes.ISTORE) intSlot = ((VarInsnNode) i).var;
            if (i.getOpcode() == Opcodes.LSTORE) longSlot = ((VarInsnNode) i).var;
        }
        assertTrue(longSlot + 1 != intSlot && longSlot != intSlot, "long must not overlap the int");
        assertTrue(m.maxLocals >= Math.max(intSlot + 1, longSlot + 2));
    }

    @Test
    void realCompiledCodeStillVerifies() {
        String src = "class T { int f(int n) { int s = 0; for (int i = 0; i < n; i++) { s += i; } Object o = null; "
                + "try { o = Integer.valueOf(s); } catch (RuntimeException e) { s = -1; } return o == null ? s : s + 1; } }";
        ClassNode c = MethodComparatorTest.compileOne(src, false);
        ClassNode split = LocalSplitter.split(c);
        ClassWriter w = new ClassWriter(ClassWriter.COMPUTE_MAXS);
        split.accept(w);
        java.io.StringWriter errors = new java.io.StringWriter();
        CheckClassAdapter.verify(new ClassReader(w.toByteArray()), false, new java.io.PrintWriter(errors));
        assertEquals("", errors.toString());
        for (MethodResult r : MethodComparator.compare(c, roundTrip(split))) {
            assertEquals(MethodResult.Status.MATCH, r.status(), r.toString());
        }
    }
}
