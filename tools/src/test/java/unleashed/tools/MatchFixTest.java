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
}
