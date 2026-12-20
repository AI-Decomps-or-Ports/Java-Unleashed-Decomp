package unleashed.tools;

import static org.junit.jupiter.api.Assertions.*;

import com.github.javaparser.JavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.MethodDeclaration;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PermuterTest {
    static MethodDeclaration method(String src) {
        CompilationUnit cu = new JavaParser(Permuter.cfg()).parse(src).getResult().orElseThrow();
        return cu.findFirst(MethodDeclaration.class).orElseThrow();
    }

    static String norm(String s) {
        return MatchFixTest.norm(s);
    }

    @Test
    void swapNegatesConditionAndSwapsBranches() {
        MethodDeclaration m = method("class T { void f(int a) { if (a > 0) { g(1); } else { g(2); } } void g(int x) {} }");
        assertTrue(Permuter.apply(m, "swap", 0));
        assertTrue(norm(m.toString()).contains("if (a <= 0) { g(2); } else { g(1); }"), m.toString());
    }

    @Test
    void invertMovesTheRestIntoTheNegatedBranch() {
        MethodDeclaration m = method("class T { void f(int a) { if (a == 0) { return; } g(a); g(1); } void g(int x) {} }");
        assertTrue(Permuter.apply(m, "invert", 0));
        assertTrue(norm(m.toString()).contains("if (a != 0) { g(a); g(1); } else { return; }"), m.toString());
    }

    @Test
    void flipMirrorsAComparison() {
        MethodDeclaration m = method("class T { boolean f(int a, int b) { return a < b; } }");
        assertTrue(Permuter.apply(m, "flip", 0));
        assertTrue(norm(m.toString()).contains("return b > a;"), m.toString());
    }

    @Test
    void replayAppliesStepsInOrderAndFailsOnMissingSites() {
        MethodDeclaration m = method("class T { void f(int a) { if (a > 0) { g(1); } else { g(2); } } void g(int x) {} }");
        assertTrue(Permuter.replay(m, "swap:0,flip:0"));
        assertTrue(norm(m.toString()).contains("if (0 >= a)"), m.toString());
        assertFalse(Permuter.replay(method("class T { void f() {} }"), "swap:0"));
    }

    @Test
    void variantRenamesClassAndStubsOtherBodies() {
        String v = Permuter.variant("class T { T() {} static T make() { return new T(); } int f(int a) { if (a > 0) { return 1; } else { return 2; } } }",
                "T", "f", "(I)I", "swap:0", "TPermV1");
        String n = norm(v);
        assertTrue(n.contains("class TPermV1"), v);
        assertTrue(n.contains("TPermV1() {"), v);
        assertTrue(n.contains("static TPermV1 make() { throw null; }"), v);
        assertTrue(n.contains("if (a <= 0) { return 2; } else { return 1; }"), v);
    }

    @Test
    void matchfixReplaysSavedSequencesLast() throws Exception {
        java.nio.file.Path dir = java.nio.file.Files.createTempDirectory("pm");
        java.nio.file.Files.writeString(dir.resolve("T.java"), "class T { void f(int a) { if (a > 0) { g(1); } else { g(2); } } void g(int x) {} }");
        MatchFix.rewriteDir(dir, Map.of(), Map.of("T.f(I)V", "swap:0"));
        String got = java.nio.file.Files.readString(dir.resolve("T.java"));
        assertTrue(norm(got).contains("if (a <= 0) { g(2); } else { g(1);"), got);
    }

    @Test
    void searchFindsTheEditThatMakesTheMethodMatch() throws Exception {
        java.nio.file.Path java8 = java.nio.file.Path.of(System.getProperty("java8.home", "/usr/lib/jvm/java-8-openjdk-amd64"));
        java.nio.file.Path deps = java.nio.file.Path.of("build/deps");
        org.junit.jupiter.api.Assumptions.assumeTrue(java.nio.file.Files.exists(java8.resolve("bin/javac"))
                && java.nio.file.Files.exists(deps.resolve("cldcapi10.jar")));
        String stubs = deps.resolve("cldcapi10.jar") + ":" + deps.resolve("midpapi20.jar");
        java.nio.file.Path empty = java.nio.file.Files.createTempDirectory("rebuilt");
        Map<String, byte[]> orig = Permuter.compile(Map.of("T", "class T { int f(int a) { if (a <= 0) { return 2; } else { return 1; } } }"),
                empty, stubs, java8);
        org.objectweb.asm.tree.MethodNode original = Permuter.method(orig.get("T"), "T", "T", "f", "(I)I");
        String seq = Permuter.search("class T { int f(int a) { if (a > 0) { return 1; } else { return 2; } } }", "T", original,
                empty, stubs, java8, 3, line -> {});
        assertEquals("swap:0", seq);
    }

    @Test
    void guardTurnsATrailingIfIntoAnEarlyReturn() {
        MethodDeclaration m = method("class T { void f(int a) { g(0); if (a > 0) { g(a); g(1); } } void g(int x) {} }");
        assertEquals(1, Permuter.count(m, "guard"));
        assertTrue(Permuter.apply(m, "guard", 0));
        assertTrue(norm(m.toString()).contains("g(0); if (a <= 0) { return; } g(a); g(1);"), m.toString());
    }

    @Test
    void tryretEndsATrailingTryBlockWithReturn() {
        MethodDeclaration m = method("class T { void f(int a) { if (a > 0) { return; } try { g(a); } catch (Exception e) { } } void g(int x) {} }");
        assertEquals(1, Permuter.count(m, "tryret"));
        assertTrue(Permuter.apply(m, "tryret", 0));
        assertTrue(norm(m.toString()).contains("try { g(a); return; } catch (Exception e) { }"), m.toString());
    }

    @Test
    void widenMakesASmallLocalAnInt() {
        MethodDeclaration m = method("class T { int f(int a) { byte i = 2; short s = 1; while (i < a) { i += 2; } return i + s; } }");
        assertEquals(2, Permuter.count(m, "widen"));
        assertTrue(Permuter.apply(m, "widen", 0));
        assertTrue(norm(m.toString()).contains("int i = 2; short s = 1;"), m.toString());
    }

    @Test
    void compoundTurnsRepeatedTargetsIntoCompoundAssignments() {
        MethodDeclaration m = method("class T { int x; int[] a; void f(int v) { this.x = this.x + v; a[v] = a[v] - 1; this.x = v + this.x; } }");
        assertEquals(2, Permuter.count(m, "compound"));
        assertEquals(1, Permuter.count(m, "compoundall"));
        assertTrue(Permuter.apply(m, "compound", 1));
        assertTrue(norm(m.toString()).contains("this.x = this.x + v; a[v] -= 1;"), m.toString());
        assertTrue(Permuter.apply(m, "compoundall", 0));
        assertTrue(norm(m.toString()).contains("this.x += v; a[v] -= 1; this.x = v + this.x;"), m.toString());
    }

    @Test
    void arraycastsAllGoThroughObject() {
        MethodDeclaration m = method("class T { static int[] s; void f() { s = (int[])r(); } static Object r() { return null; } }");
        assertEquals(1, Permuter.count(m, "arraycasts"));
        assertTrue(Permuter.apply(m, "arraycasts", 0));
        assertTrue(norm(m.toString()).contains("s = (int[]) (Object) r();"), m.toString());
    }

    @Test
    void brkEndsACaseThatFallsIntoABreakOnlyCase() {
        MethodDeclaration m = method("class T { void f(int a) { switch (a) { case 1: g(1); case 2: break; case 3: g(3); case 4: g(4); } } void g(int x) {} }");
        assertEquals(1, Permuter.count(m, "brk"));
        assertTrue(Permuter.apply(m, "brk", 0));
        assertTrue(norm(m.toString()).contains("case 1: g(1); break; case 2: break; case 3: g(3); case 4:"), m.toString());
    }

    @Test
    void nestMovesAnAssignmentIntoTheNextUseOfItsValue() {
        MethodDeclaration m = method("class T { static String n; static Object o; void f(String v) { n = v; o = g(v); } static Object g(String s) { return s; } }");
        assertEquals(1, Permuter.count(m, "nest"));
        assertTrue(Permuter.apply(m, "nest", 0));
        assertTrue(norm(m.toString()).contains("{ o = g(n = v); }"), m.toString());
    }

    @Test
    void nestAlsoMovesAConstantAssignmentIntoItsNextUse() {
        MethodDeclaration m = method("class T { static int n; static int[] a; void f() { n = 10; a = new int[10]; } }");
        assertEquals(1, Permuter.count(m, "nest"));
        assertTrue(Permuter.apply(m, "nest", 0));
        assertTrue(norm(m.toString()).contains("{ a = new int[n = 10]; }"), m.toString());
    }
}
