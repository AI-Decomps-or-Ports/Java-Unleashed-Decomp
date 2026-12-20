package unleashed.tools;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Map;
import org.junit.jupiter.api.Test;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;

class KeepCopiesTest {
    static MethodNode f(ClassNode n) {
        return n.methods.stream().filter(m -> m.name.equals("f")).findFirst().orElseThrow();
    }

    static String keepAfterLoads(MethodNode m) {
        StringBuilder sb = new StringBuilder();
        for (AbstractInsnNode i = m.instructions.getFirst(); i != null; i = i.getNext()) {
            if (i instanceof MethodInsnNode c && c.owner.equals(KeepCopies.OWNER)) sb.append(c.name).append(c.desc).append(' ');
            if (i instanceof TypeInsnNode t && t.getOpcode() == Opcodes.CHECKCAST) sb.append("cast:").append(t.desc).append(' ');
        }
        return sb.toString().trim();
    }

    @Test
    void wrapsIntAndReferenceCopiesSoTheDecompilerKeepsThem() {
        ClassNode n = Fixtures.node(Fixtures.compile(Map.of("T",
                "class T { int x; int f(int a) { int b = a; T t = this; t.x = b; return b + a; } }"), false).get("T"));
        KeepCopies.apply(n);
        assertEquals("i(I)I a(Ljava/lang/Object;)Ljava/lang/Object; cast:T", keepAfterLoads(f(n)));
    }

    @Test
    void wrapsAliasesMadeWithDup() {
        ClassNode n = Fixtures.node(Fixtures.compile(Map.of("T",
                "class T { int x, y; T f() { T t; (t = this).x = 1; t.y = 2; return t; } }"), false).get("T"));
        KeepCopies.apply(n);
        assertEquals("a(Ljava/lang/Object;)Ljava/lang/Object; cast:T", keepAfterLoads(f(n)));
    }

    @Test
    void leavesOtherCodeAlone() {
        ClassNode n = Fixtures.node(Fixtures.compile(Map.of("T",
                "class T { int f(int a) { int b = a + 1; return b; } }"), false).get("T"));
        KeepCopies.apply(n);
        assertEquals("", keepAfterLoads(f(n)));
    }

    @Test
    void stripKeepsRemovesTheMarkersAndTheirCasts() {
        String out = MatchFix.stripKeeps("class T { int x; void f(int a) { int b = Keep.i(a); T t = (T)Keep.a(this); (t = (T)Keep.a(this)).x = b; } }");
        assertEquals("class T { int x; void f(int a) { int b = a; T t = this; (t = this).x = b; } }", MatchFixTest.norm(out));
    }

    @Test
    void booleanCopiesUseTheBooleanMarker() {
        ClassNode n = Fixtures.node(Fixtures.compile(Map.of("T",
                "class T { boolean g() { return true; } boolean f(boolean p) { boolean a = g(); boolean b = a; boolean c = p; return b && c; } }"), false).get("T"));
        KeepCopies.apply(n);
        assertEquals("z(Z)Z z(Z)Z", keepAfterLoads(f(n)));
    }

    @Test
    void skipListLeavesAMethodAlone() {
        ClassNode n = Fixtures.node(Fixtures.compile(Map.of("T", "class T { int f(int a) { int b = a; return b; } }"), false).get("T"));
        KeepCopies.apply(n, Map.of("T", n), java.util.Set.of("T.f(I)I"));
        assertEquals("", keepAfterLoads(f(n)));
    }
}
