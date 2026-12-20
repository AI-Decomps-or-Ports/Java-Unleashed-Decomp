package unleashed.tools;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

class MethodComparatorTest {
    static ClassNode compileOne(String code, boolean debug) {
        return Fixtures.node(Fixtures.compile(Map.of("T", code), debug).get("T"));
    }

    static List<MethodResult.Status> statuses(List<MethodResult> rs) {
        return rs.stream().map(MethodResult::status).toList();
    }

    @Test
    void identicalCodeMatches() {
        String src = "class T { int f(int a) { int s = 0; for (int i = 0; i < a; i++) s += i; return s; } }";
        List<MethodResult> rs = MethodComparator.compare(compileOne(src, false), compileOne(src, false));
        assertFalse(rs.isEmpty());
        assertTrue(rs.stream().allMatch(r -> r.status() == MethodResult.Status.MATCH), rs.toString());
    }

    @Test
    void differentConstantMismatches() {
        List<MethodResult> rs = MethodComparator.compare(
                compileOne("class T { int f() { return 1234567; } }", false),
                compileOne("class T { int f() { return 7654321; } }", false));
        MethodResult f = rs.stream().filter(r -> r.name().equals("f")).findFirst().orElseThrow();
        assertEquals(MethodResult.Status.MISMATCH, f.status());
        assertFalse(f.detail().contains("1234567"));
        assertFalse(f.detail().contains("7654321"));
    }

    @Test
    void lineNumbersIgnored() {
        assertTrue(statuses(MethodComparator.compare(
                compileOne("class T { int f(int a) { return a * 2; } }", true),
                compileOne("class T {\n\n\n int f(int a) {\n\n return a * 2;\n } }", true)))
                .stream().allMatch(s -> s == MethodResult.Status.MATCH));
    }

    @Test
    void localVariableNamesIgnored() {
        assertTrue(statuses(MethodComparator.compare(
                compileOne("class T { int f(int a) { int x = a + 1; return x; } }", true),
                compileOne("class T { int f(int a) { int speed = a + 1; return speed; } }", true)))
                .stream().allMatch(s -> s == MethodResult.Status.MATCH));
    }

    // Builds class T with one static method (I)I from the given instructions.
    static ClassNode withMethod(String name, String desc, int access, Object... insns) {
        ClassNode c = new ClassNode();
        c.version = Opcodes.V1_1;
        c.name = "T";
        c.superName = "java/lang/Object";
        MethodNode m = new MethodNode(access, name, desc, null, null);
        for (Object o : insns) {
            if (o instanceof int[] v) m.instructions.add(new VarInsnNode(v[0], v[1]));
            else m.instructions.add(new InsnNode((Integer) o));
        }
        c.methods.add(m);
        return c;
    }

    static int[] v(int opcode, int slot) {
        return new int[] {opcode, slot};
    }

    @Test
    void slotReallocationIgnored() {
        int S = Opcodes.ACC_STATIC;
        ClassNode original = withMethod("f", "(I)I", S,
                v(Opcodes.ILOAD, 0), Opcodes.ICONST_1, Opcodes.IADD, v(Opcodes.ISTORE, 1),
                v(Opcodes.ILOAD, 1), Opcodes.ICONST_2, Opcodes.IMUL, v(Opcodes.ISTORE, 1),
                v(Opcodes.ILOAD, 1), Opcodes.IRETURN);
        ClassNode rebuilt = withMethod("f", "(I)I", S,
                v(Opcodes.ILOAD, 0), Opcodes.ICONST_1, Opcodes.IADD, v(Opcodes.ISTORE, 1),
                v(Opcodes.ILOAD, 1), Opcodes.ICONST_2, Opcodes.IMUL, v(Opcodes.ISTORE, 2),
                v(Opcodes.ILOAD, 2), Opcodes.IRETURN);
        assertEquals(List.of(MethodResult.Status.MATCH), statuses(MethodComparator.compare(original, rebuilt)));
    }

    @Test
    void wrongVariableIsCaught() {
        int S = Opcodes.ACC_STATIC;
        ClassNode original = withMethod("f", "(I)I", S,
                v(Opcodes.ILOAD, 0), Opcodes.ICONST_1, Opcodes.IADD, v(Opcodes.ISTORE, 1),
                v(Opcodes.ILOAD, 1), Opcodes.ICONST_2, Opcodes.IMUL, v(Opcodes.ISTORE, 2),
                v(Opcodes.ILOAD, 2), Opcodes.IRETURN);
        ClassNode rebuilt = withMethod("f", "(I)I", S,
                v(Opcodes.ILOAD, 0), Opcodes.ICONST_1, Opcodes.IADD, v(Opcodes.ISTORE, 1),
                v(Opcodes.ILOAD, 1), Opcodes.ICONST_2, Opcodes.IMUL, v(Opcodes.ISTORE, 2),
                v(Opcodes.ILOAD, 1), Opcodes.IRETURN);
        assertEquals(List.of(MethodResult.Status.MISMATCH), statuses(MethodComparator.compare(original, rebuilt)));
    }

    @Test
    void thisSlotReuseMatches() {
        // Original reuses slot 0 (this) for a new object once `this` is no longer needed.
        ClassNode original = withMethod("f", "()Ljava/lang/Object;", 0,
                v(Opcodes.ALOAD, 0), Opcodes.POP, Opcodes.ACONST_NULL, v(Opcodes.ASTORE, 0),
                v(Opcodes.ALOAD, 0), Opcodes.ARETURN);
        ClassNode rebuilt = withMethod("f", "()Ljava/lang/Object;", 0,
                v(Opcodes.ALOAD, 0), Opcodes.POP, Opcodes.ACONST_NULL, v(Opcodes.ASTORE, 1),
                v(Opcodes.ALOAD, 1), Opcodes.ARETURN);
        assertEquals(List.of(MethodResult.Status.MATCH), statuses(MethodComparator.compare(original, rebuilt)));
    }

    @Test
    void controlFlowWithLoopsMatchesAcrossSlotChoices() {
        String a = "class T { static int f(int n) { int s = 0; for (int i = 0; i < n; i++) { s += i; } int t = s * 2; return t; } }";
        String b = "class T { static int f(int n) { int s = 0; int i = 0; while (i < n) { s += i; i++; } int t = s * 2; return t; } }";
        List<MethodResult> rs = MethodComparator.compare(compileOne(a, false), compileOne(b, false));
        assertTrue(rs.stream().allMatch(r -> r.status() == MethodResult.Status.MATCH), rs.toString());
    }

    @Test
    void missingAndExtraMethodsAreCounted() {
        List<MethodResult> rs = MethodComparator.compare(
                compileOne("class T { void keep() {} void gone() {} }", false),
                compileOne("class T { void keep() {} void added() {} }", false));
        assertTrue(rs.stream().anyMatch(r -> r.name().equals("gone") && r.status() == MethodResult.Status.MISSING));
        assertTrue(rs.stream().anyMatch(r -> r.name().equals("added") && r.status() == MethodResult.Status.EXTRA));
        assertTrue(rs.stream().anyMatch(r -> r.name().equals("keep") && r.status() == MethodResult.Status.MATCH));
    }

    @Test
    void missingClassMarksEveryMethodMissing() {
        List<MethodResult> rs = MethodComparator.compareMissingClass(compileOne("class T { void a() {} void b() {} }", false));
        assertEquals(3, rs.size()); // a, b, <init>
        assertTrue(rs.stream().allMatch(r -> r.status() == MethodResult.Status.MISSING));
    }

    @Test
    void exceptionHandlersAreCompared() {
        String a = "class T { int f(String s) { try { return Integer.parseInt(s); } catch (NumberFormatException e) { return 0; } } }";
        String b = "class T { int f(String s) { try { return Integer.parseInt(s); } catch (RuntimeException e) { return 0; } } }";
        List<MethodResult> rs = MethodComparator.compare(compileOne(a, false), compileOne(b, false));
        MethodResult f = rs.stream().filter(r -> r.name().equals("f")).findFirst().orElseThrow();
        assertEquals(MethodResult.Status.MISMATCH, f.status());
    }

    @Test
    void unreadStoreLeftByOptimizerIsIgnored() {
        int S = Opcodes.ACC_STATIC;
        // original: x * 2, also stored into a local nobody reads (dup; istore 1), then returned
        ClassNode original = withMethod("f", "(I)I", S,
                v(Opcodes.ILOAD, 0), Opcodes.ICONST_2, Opcodes.IMUL, Opcodes.DUP, v(Opcodes.ISTORE, 1), Opcodes.IRETURN);
        ClassNode rebuilt = withMethod("f", "(I)I", S,
                v(Opcodes.ILOAD, 0), Opcodes.ICONST_2, Opcodes.IMUL, Opcodes.IRETURN);
        assertEquals(List.of(MethodResult.Status.MATCH), statuses(MethodComparator.compare(original, rebuilt)));
    }

    @Test
    void variablesAfterARemovedUnreadStoreAreNumberedTheSame() {
        int S = Opcodes.ACC_STATIC;
        // original: x * 2 also stored into unread local 1, then a real local 2 = x + 1 returned;
        // rebuild: no unread store, the real local is 1
        ClassNode original = withMethod("f", "(I)I", S,
                v(Opcodes.ILOAD, 0), Opcodes.ICONST_2, Opcodes.IMUL, Opcodes.DUP, v(Opcodes.ISTORE, 1), Opcodes.POP,
                v(Opcodes.ILOAD, 0), Opcodes.ICONST_1, Opcodes.IADD, v(Opcodes.ISTORE, 2), v(Opcodes.ILOAD, 2), Opcodes.IRETURN);
        ClassNode rebuilt = withMethod("f", "(I)I", S,
                v(Opcodes.ILOAD, 0), Opcodes.ICONST_2, Opcodes.IMUL, Opcodes.POP,
                v(Opcodes.ILOAD, 0), Opcodes.ICONST_1, Opcodes.IADD, v(Opcodes.ISTORE, 1), v(Opcodes.ILOAD, 1), Opcodes.IRETURN);
        assertEquals(List.of(MethodResult.Status.MATCH), statuses(MethodComparator.compare(original, rebuilt)));
    }

    @Test
    void unreadStoreIsTheSameAsPop() {
        ClassNode original = withMethod("f", "(Ljava/lang/Object;)V", Opcodes.ACC_STATIC,
                v(Opcodes.ALOAD, 0), Opcodes.POP, Opcodes.RETURN);
        ClassNode rebuilt = withMethod("f", "(Ljava/lang/Object;)V", Opcodes.ACC_STATIC,
                v(Opcodes.ALOAD, 0), v(Opcodes.ASTORE, 1), Opcodes.RETURN);
        assertEquals(List.of(MethodResult.Status.MATCH), statuses(MethodComparator.compare(original, rebuilt)));
    }

    @Test
    void storesThatAreReadStillCount() {
        int S = Opcodes.ACC_STATIC;
        ClassNode original = withMethod("f", "(I)I", S,
                v(Opcodes.ILOAD, 0), Opcodes.DUP, v(Opcodes.ISTORE, 1), v(Opcodes.ILOAD, 1), Opcodes.IADD, Opcodes.IRETURN);
        ClassNode rebuilt = withMethod("f", "(I)I", S,
                v(Opcodes.ILOAD, 0), v(Opcodes.ILOAD, 0), Opcodes.IADD, Opcodes.IRETURN);
        assertEquals(List.of(MethodResult.Status.MISMATCH), statuses(MethodComparator.compare(original, rebuilt)));
    }

    @Test
    void differentValueIntoUnreadStoreIsStillCaught() {
        int S = Opcodes.ACC_STATIC;
        ClassNode original = withMethod("f", "(I)V", S, v(Opcodes.ILOAD, 0), Opcodes.ICONST_1, Opcodes.IADD,
                v(Opcodes.ISTORE, 1), Opcodes.RETURN);
        ClassNode rebuilt = withMethod("f", "(I)V", S, v(Opcodes.ILOAD, 0), Opcodes.ICONST_2, Opcodes.IADD,
                v(Opcodes.ISTORE, 1), Opcodes.RETURN);
        assertEquals(List.of(MethodResult.Status.MISMATCH), statuses(MethodComparator.compare(original, rebuilt)));
    }

    @Test
    void jumpsAfterARemovedUnreadStoreStillLineUp() {
        int S = Opcodes.ACC_STATIC;
        // original: (dup; istore 1 unread) then a forward jump; rebuild: same without the store
        org.objectweb.asm.tree.LabelNode endA = new org.objectweb.asm.tree.LabelNode();
        ClassNode original = withMethod("f", "(I)I", S, v(Opcodes.ILOAD, 0), Opcodes.DUP, v(Opcodes.ISTORE, 1));
        MethodNode ma = original.methods.get(0);
        ma.instructions.add(new org.objectweb.asm.tree.JumpInsnNode(Opcodes.IFEQ, endA));
        ma.instructions.add(new InsnNode(Opcodes.ICONST_1));
        ma.instructions.add(new InsnNode(Opcodes.IRETURN));
        ma.instructions.add(endA);
        ma.instructions.add(new InsnNode(Opcodes.ICONST_0));
        ma.instructions.add(new InsnNode(Opcodes.IRETURN));
        org.objectweb.asm.tree.LabelNode endB = new org.objectweb.asm.tree.LabelNode();
        ClassNode rebuilt = withMethod("f", "(I)I", S, v(Opcodes.ILOAD, 0));
        MethodNode mb = rebuilt.methods.get(0);
        mb.instructions.add(new org.objectweb.asm.tree.JumpInsnNode(Opcodes.IFEQ, endB));
        mb.instructions.add(new InsnNode(Opcodes.ICONST_1));
        mb.instructions.add(new InsnNode(Opcodes.IRETURN));
        mb.instructions.add(endB);
        mb.instructions.add(new InsnNode(Opcodes.ICONST_0));
        mb.instructions.add(new InsnNode(Opcodes.IRETURN));
        assertEquals(List.of(MethodResult.Status.MATCH), statuses(MethodComparator.compare(original, rebuilt)));
    }

    @Test
    void swappedParametersAreAMismatch() {
        int S = Opcodes.ACC_STATIC;
        ClassNode original = withMethod("f", "(II)I", S, v(Opcodes.ILOAD, 0), v(Opcodes.ILOAD, 1), Opcodes.ISUB, Opcodes.IRETURN);
        ClassNode rebuilt = withMethod("f", "(II)I", S, v(Opcodes.ILOAD, 1), v(Opcodes.ILOAD, 0), Opcodes.ISUB, Opcodes.IRETURN);
        assertEquals(List.of(MethodResult.Status.MISMATCH), statuses(MethodComparator.compare(original, rebuilt)));
    }

    @Test
    void readingADifferentParameterIsAMismatch() {
        int S = Opcodes.ACC_STATIC;
        ClassNode original = withMethod("f", "(II)I", S, v(Opcodes.ILOAD, 0), Opcodes.IRETURN);
        ClassNode rebuilt = withMethod("f", "(II)I", S, v(Opcodes.ILOAD, 1), Opcodes.IRETURN);
        assertEquals(List.of(MethodResult.Status.MISMATCH), statuses(MethodComparator.compare(original, rebuilt)));
    }

    @Test
    void differentMethodFlagsAreAMismatch() {
        ClassNode original = withMethod("f", "()V", Opcodes.ACC_SYNCHRONIZED, Opcodes.RETURN);
        ClassNode rebuilt = withMethod("f", "()V", 0, Opcodes.RETURN);
        assertEquals(List.of(MethodResult.Status.MISMATCH), statuses(MethodComparator.compare(original, rebuilt)));
    }

    @Test
    void aLineNumberLabelBeforeAnUnreadStoreIsNotAJumpTarget() {
        int S = Opcodes.ACC_STATIC;
        ClassNode original = withMethod("f", "(I)I", S,
                v(Opcodes.ILOAD, 0), Opcodes.ICONST_2, Opcodes.IMUL, Opcodes.DUP, v(Opcodes.ISTORE, 1), Opcodes.IRETURN);
        ClassNode rebuilt = withMethod("f", "(I)I", S,
                v(Opcodes.ILOAD, 0), Opcodes.ICONST_2, Opcodes.IMUL, Opcodes.DUP, v(Opcodes.ISTORE, 1), Opcodes.IRETURN);
        // javac's line table puts a label (used only by a LineNumberNode) right before the store
        var m = rebuilt.methods.get(0);
        var store = m.instructions.get(4);
        var label = new org.objectweb.asm.tree.LabelNode();
        m.instructions.insertBefore(store, label);
        m.instructions.insertBefore(store, new org.objectweb.asm.tree.LineNumberNode(12, label));
        ClassNode plain = withMethod("f", "(I)I", S, v(Opcodes.ILOAD, 0), Opcodes.ICONST_2, Opcodes.IMUL, Opcodes.IRETURN);
        assertEquals(List.of(MethodResult.Status.MATCH), statuses(MethodComparator.compare(plain, rebuilt)));
        assertEquals(List.of(MethodResult.Status.MATCH), statuses(MethodComparator.compare(original, rebuilt)));
    }

    @Test
    void twoRebuiltMethodsWithTheSameNameAfterRemappingAreAMismatch() {
        // a source-only helper whose name equals another method's original (obfuscated) name
        ClassNode original = withMethod("b", "()V", 0, Opcodes.RETURN);
        ClassNode rebuilt = withMethod("b", "()V", 0, Opcodes.RETURN);
        MethodNode clash = new MethodNode(0, "b", "()V", null, null);
        clash.instructions.add(new InsnNode(Opcodes.RETURN));
        rebuilt.methods.add(clash);
        List<MethodResult> rs = MethodComparator.compare(original, rebuilt);
        assertEquals(List.of(MethodResult.Status.MISMATCH), statuses(rs), rs.toString());
        assertTrue(rs.get(0).detail().contains("same name"), rs.get(0).detail());
    }

    @Test
    void methodsWithJsrSubroutinesAreNeverCountedAsMatching() {
        // JSR/RET subroutines aren't modelled by the variable analysis, so a store read only inside
        // a subroutine could be dropped as unread; such methods are refused instead of compared
        ClassNode a = withMethod("f", "()V", Opcodes.ACC_STATIC);
        ClassNode b = withMethod("f", "()V", Opcodes.ACC_STATIC);
        for (ClassNode c : List.of(a, b)) {
            MethodNode m = c.methods.get(0);
            org.objectweb.asm.tree.LabelNode sub = new org.objectweb.asm.tree.LabelNode();
            m.instructions.add(new org.objectweb.asm.tree.JumpInsnNode(Opcodes.JSR, sub));
            m.instructions.add(new InsnNode(Opcodes.RETURN));
            m.instructions.add(sub);
            m.instructions.add(new VarInsnNode(Opcodes.ASTORE, 0));
            m.instructions.add(new VarInsnNode(Opcodes.RET, 0));
        }
        List<MethodResult> rs = MethodComparator.compare(a, b);
        assertEquals(List.of(MethodResult.Status.MISMATCH), statuses(rs), rs.toString());
        assertTrue(rs.get(0).detail().contains("JSR"), rs.get(0).detail());
    }
}
