package unleashed.tools;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Map;
import org.junit.jupiter.api.Test;
import org.objectweb.asm.tree.ClassNode;

class MatchFixTest {
    /** Compiles both sources and reports whether method f matches. */
    static MethodResult.Status compareF(String original, String rewritten) {
        ClassNode a = Fixtures.node(Fixtures.compile(Map.of("T", original), false).get("T"));
        ClassNode b = Fixtures.node(Fixtures.compile(Map.of("T", rewritten), false).get("T"));
        return MethodComparator.compare(a, b).stream().filter(r -> r.name().equals("f")).findFirst().orElseThrow().status();
    }

    static boolean sameBytecode(String original, String rewritten) {
        ClassNode a = Fixtures.node(Fixtures.compile(Map.of("T", original), false).get("T"));
        ClassNode b = Fixtures.node(Fixtures.compile(Map.of("T", rewritten), false).get("T"));
        return MethodComparator.compare(a, b).stream().allMatch(r -> r.status() == MethodResult.Status.MATCH);
    }

    static String norm(String s) {
        return s.replaceAll("\\s+", " ").trim();
    }

    @Test
    void ternaryReturnBecomesIfElse() {
        String src = "class T { int x; int f(int a) { return a >= 0 ? a * 2 : -1; } }";
        String out = MatchFix.rewrite(src);
        assertTrue(norm(out).contains("if (a >= 0) { return a * 2; } else { return -1; }"), out);
    }

    @Test
    void nestedTernariesAreAllRewritten() {
        String out = MatchFix.rewrite("class T { int f(int a) { return a > 0 ? 1 : (a < 0 ? -1 : 0); } }");
        assertFalse(out.contains("?"), out);
    }

    @Test
    void booleanComparisonReturnBecomesIfElse() {
        String out = MatchFix.rewrite("class T { boolean f(int a, int b) { return (a & b) != 0 && a > 1; } }");
        assertTrue(norm(out).contains("if ((a & b) != 0 && a > 1) { return true; } else { return false; }"), out);
    }

    @Test
    void plainBooleanValuesAreLeftAlone() {
        String src = "class T { boolean v; boolean f(Object o) { if (o == null) { return v; } return o instanceof String; } }";
        String out = MatchFix.rewrite(src);
        assertTrue(out.contains("return v;") && out.contains("return o instanceof String;"), out);
    }

    @Test
    void voidIfElseAtEndGetsExplicitReturn() {
        String src = "class T { int c; void f(int a) { if (a > 0) { c = 1; } else if (a < 0) { c = 2; } else { c = 3; } } }";
        String out = MatchFix.rewrite(src);
        assertEquals(2, out.split("return;", -1).length - 1, out);
    }

    @Test
    void rewritesAreSemanticallyTheSameCode() {
        // The rewritten method must still compile; behaviour equality is checked by the verifier
        // in real use. Here: the rewrite of an if/else-return source is a fixed point.
        String src = "class T { int f(int a) { if (a > 0) { return 1; } else { return 2; } } }";
        assertEquals(MethodResult.Status.MATCH, compareF(src, MatchFix.rewrite(src)));
    }

    @Test
    void returnGoesInsideTrailingIfWithoutElse() {
        String src = "class T { int v, u; void f(int a, boolean b) { if (u < 0) { v = a; if (b) { v = -a; } } else { u = a; } } }";
        String out = norm(MatchFix.rewrite(src));
        assertTrue(out.contains("if (b) { v = -a; return; } } else"), out);
    }

    @Test
    void trailingIfElseInsideBranchGetsReturnsInBothArms() {
        String src = "class T { int v; void f(int a) { if (a > 0) { if (a > 5) { v = 1; } else { v = 2; } } else { v = 3; } } }";
        String out = norm(MatchFix.rewrite(src));
        assertTrue(out.contains("if (a > 5) { v = 1; return; } else { v = 2; return; } } else { v = 3; }"), out);
    }

    @Test
    void trailingIfWithoutElseBecomesGuardClause() {
        String src = "class T { static boolean on; int v; void f(int a) { v = 0; if (on) { v = a; v++; } } }";
        String out = norm(MatchFix.guardClauses(src));
        assertTrue(out.contains("v = 0; if (!on) { return; } v = a; v++; }"), out);
    }

    @Test
    void guardClauseFlipsSimpleComparisons() {
        String out = norm(MatchFix.guardClauses("class T { int v; void f(int a) { if (a >= 0) { v = a; } } }"));
        assertTrue(out.contains("if (a < 0) { return; } v = a;"), out);
        out = norm(MatchFix.guardClauses("class T { int v; void f(int a) { if (a > 0 && v != 2) { v = a; } } }"));
        assertTrue(out.contains("if (!(a > 0 && v != 2)) { return; } v = a;"), out);
    }

    static java.util.Map<String, org.objectweb.asm.tree.ClassNode> classes(String src) {
        java.util.Map<String, org.objectweb.asm.tree.ClassNode> out = new java.util.HashMap<>();
        for (var e : Fixtures.compile(Map.of("T", src), false).entrySet()) out.put(e.getKey(), Fixtures.node(e.getValue()));
        return out;
    }

    @Test
    void switchCasesFollowTheOriginalLayout() {
        String original = "class T { int f(int a) { switch (a) { case 0: return 10; case 2: return 12; case 1: return 11; default: return -1; } } }";
        String sorted = "class T { int f(int a) { switch (a) { case 0: return 10; case 1: return 11; case 2: return 12; default: return -1; } } }";
        String out = MatchFix.orderSwitchCases(sorted, classes(original).get("T"));
        assertTrue(norm(out).contains("case 0: return 10; case 2: return 12; case 1: return 11; default: return -1;"), out);
        assertEquals(MethodResult.Status.MATCH, compareF(original, out));
    }

    @Test
    void fallThroughGroupsStayTogether() {
        String original = "class T { int v; void f(int a) { switch (a) { case 3: v = 3; break; case 1: v = 1; case 2: v += 2; break; } } }";
        String sorted = "class T { int v; void f(int a) { switch (a) { case 1: v = 1; case 2: v += 2; break; case 3: v = 3; break; } } }";
        String out = MatchFix.orderSwitchCases(sorted, classes(original).get("T"));
        assertTrue(norm(out).contains("case 3: v = 3; break; case 1: v = 1; case 2: v += 2; break;"), out);
        assertEquals(MethodResult.Status.MATCH, compareF(original, out));
    }

    @Test
    void sharedLabelsAndNegativeKeysAreHandled() {
        String original = "class T { int f(int a) { switch (a) { case -5: case 7: return 1; case 100: return 2; case -1: return 3; } return 0; } }";
        String sorted = "class T { int f(int a) { switch (a) { case -5: case 7: return 1; case -1: return 3; case 100: return 2; } return 0; } }";
        String out = MatchFix.orderSwitchCases(sorted, classes(original).get("T"));
        assertEquals(MethodResult.Status.MATCH, compareF(original, out), out);
    }

    @Test
    void breakOnlyCasesAreDroppedAndIfElseReturnsCountAsFinished() {
        String original = "class T { int v; void f(int a) { switch (a) { case 0: v = 1; return; "
                + "case 1: if (v > 2) { v = 3; return; } else { v = 4; return; } case 3: v = 9; } } }";
        String decompiled = "class T { int v; void f(int a) { switch (a) { case 0: v = 1; return; "
                + "case 1: if (v > 2) { v = 3; return; } else { v = 4; return; } case 2: default: break; case 3: v = 9; } } }";
        String out = MatchFix.orderSwitchCases(decompiled, classes(original).get("T"));
        assertFalse(out.contains("default"), out);
        assertEquals(MethodResult.Status.MATCH, compareF(original, out));
    }

    @Test
    void fallThroughIntoBreakOnlyCasesBecomesOwnBreak() {
        String original = "class T { static Object A; int st; void b() {} void f() { switch (st) { case 1: st = 2; "
                + "if (A != null) { b(); return; } break; case 3: st = 4; } } }";
        String decompiled = "class T { static Object A; int st; void b() {} void f() { switch (st) { case 1: st = 2; "
                + "if (A != null) { b(); return; } case 2: default: break; case 3: st = 4; } } }";
        String out = MatchFix.orderSwitchCases(decompiled, classes(original).get("T"));
        assertFalse(out.contains("default"), out);
        assertEquals(MethodResult.Status.MATCH, compareF(original, out));
    }

    @Test
    void earlyReturnInvertsIntoIfElse() {
        String original = "class T { static int[][] bb; static int f(int a) { int n = 0; int r = a; "
                + "for (int i = 0; i < 3; i++) { if ((r -= bb[i].length) >= 0) { n++; } else { return n; } } return 3; } }";
        String decompiled = "class T { static int[][] bb; static int f(int a) { int n = 0; int r = a; "
                + "for (int i = 0; i < 3; i++) { if ((r -= bb[i].length) < 0) { return n; } n++; } return 3; } }";
        String out = MatchFix.invertEarlyReturns(decompiled, m -> true);
        assertEquals(MethodResult.Status.MATCH, compareF(original, out), out);
    }

    @Test
    void guardClausesRepeatForNestedIfs() {
        String out = norm(MatchFix.guardClauses("class T { static boolean on; static byte[][] d; static void f(int a) { if (on) { if (a >= 0) { d[a] = null; } } } }"));
        assertTrue(out.contains("if (!on) { return; } if (a < 0) { return; } d[a] = null;"), out);
    }

    @Test
    void largeCompoundConstantsUseExplicitArithmetic() {
        String out = norm(MatchFix.rewrite("class T { void f(int a) { int b = a; b -= 256; b += 100; b += 300; a -= -200; } }"));
        assertTrue(out.contains("b = b - 256;"), out);
        assertTrue(out.contains("b += 100;"), out);
        assertTrue(out.contains("b = b + 300;"), out);
        assertTrue(out.contains("a = a - -200;"), out);
    }

    @Test
    void compoundOnFieldsAndSmallTypesIsLeftAlone() {
        String out = norm(MatchFix.rewrite("class T { int x; void f() { x -= 500; byte b = 0; b += 300; } }"));
        assertTrue(out.contains("x -= 500;") && out.contains("b += 300;"), out);
    }

    @Test
    void staticFinalsThatWereNotConstantsBecomeBlankFinals() {
        String original = "class T { private static final int N; static final int K = 3; static { N = 2; } int f() { return N + K; } }";
        String decompiled = "class T { private static final int N = 2; static final int K = 3; int f() { return N + K; } }";
        String out = MatchFix.blankFinals(decompiled, classes(original).get("T"));
        String n = norm(out);
        assertTrue(n.contains("private static final int N;") && n.contains("ORIGINAL BEHAVIOR"), out);
        assertTrue(n.contains("static { N = 2; }"), out);
        assertTrue(n.contains("static final int K = 3;"), out);
        assertTrue(sameBytecode(original, out), out);
    }

    @Test
    void blankFinalsLeavesInterfacesAndNonConstantTypesAlone() {
        String iface = "interface C { int[] a = new int[]{40}; }";
        assertEquals(iface, MatchFix.blankFinals(iface, classes("interface C { int[] a = new int[]{40}; }").get("C")));
        String arr = "class T { static final int[] A = new int[]{1}; }";
        assertEquals(arr, MatchFix.blankFinals(arr, classes(arr).get("T")));
    }

    @Test
    void arrayCastsGoThroughObjectSoJavac8EmitsOneCheckcast() {
        String out = MatchFix.arrayCasts("class T { static int[] s; static Object r() { return null; } void f() { s = (int[])r(); String t = (String)r(); s = (int[])(Object)r(); } }", m -> true);
        String n = norm(out);
        assertTrue(n.contains("s = (int[])(Object) r(); String t = (String)r(); s = (int[])(Object)r();"), out);
    }

    @Test
    void tidyDropsUnusedConstantLocalsAndInlinesReceiverTemps() {
        String out = MatchFix.tidy("class T { static T[] a; void g(int x) {} void f() { T var10000 = a[0]; byte var0 = 72; var10000.g(72); int k = 3; g(k); } }");
        String n = norm(out);
        assertTrue(n.contains("void f() { a[0].g(72); int k = 3; g(k); }"), out);
    }

    @Test
    void restoreMethodsPutsBackListedMethods() {
        String before = "class T { void f() { int a = 1; } void g() { int b = 2; } }";
        String after = "class T { void f() { } void g() { } }";
        String out = norm(MatchFix.restoreMethods(after, before, java.util.Set.of("T.g()V")));
        assertTrue(out.contains("void f() { }") && out.contains("int b = 2;"), out);
    }

    @Test
    void annotateUnmatchedAddsOneCommentAboveTheMethod() {
        String src = "class T {\n   /** Does f. */\n   void f(int a) {\n   }\n\n   void g() {\n   }\n}\n";
        String out = MatchFix.annotateUnmatched(src, "T", Map.of("f(I)V", "the optimizer kept a dead store"));
        assertTrue(out.contains("   // ORIGINAL BEHAVIOR (not byte-identical): the optimizer kept a dead store\n   /** Does f. */\n   void f(int a) {"), out);
        assertEquals(out, MatchFix.annotateUnmatched(out, "T", Map.of("f(I)V", "the optimizer kept a dead store")));
        String manual = "class T {\n   // ORIGINAL BEHAVIOR: explained by hand\n   void f(int a) {\n   }\n}\n";
        assertEquals(manual, MatchFix.annotateUnmatched(manual, "T", Map.of("f(I)V", "x")));
    }
}
