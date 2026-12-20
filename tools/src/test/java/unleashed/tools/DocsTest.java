package unleashed.tools;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class DocsTest {
    @TempDir Path tmp;

    @Test
    void mappingDocListsClassesFieldsAndMethods() throws Exception {
        Path names = Files.writeString(tmp.resolve("names.txt"), String.join("\n",
                "game.Player -> a:", "    int health -> b", "    void move(int,game.Player) -> c", ""));
        Path out = tmp.resolve("MAPPING.md");
        Docs.writeMappingDoc(Mapping.parse(names), out);
        String s = Files.readString(out);
        assertTrue(s.contains("| `a` | `game.Player` |"), s);
        assertTrue(s.contains("| `b` | `health` | `int` |"), s);
        assertTrue(s.contains("| `c` | `move` | `(int, game.Player) void` |"), s);
    }

    @Test
    void platformDocListsJ2meCallsPerMethod() throws Exception {
        Map<String, String> src = Map.of(
                "Lib", "public class Lib { static java.util.Hashtable t = new java.util.Hashtable(); "
                        + "static void beep() { java.lang.Thread.yield(); } "
                        + "static void draw(javax.microedition.lcdui.Graphics g) { g.setColor(1); g.fillRect(0, 0, 1, 1); g.setColor(2); } }",
                "Game", "public class Game { void play() { Lib.beep(); } }");
        Path dir = Files.createDirectories(tmp.resolve("classes"));
        // Compile against a tiny stand-in for the MIDP Graphics class.
        Map<String, String> withStub = new java.util.HashMap<>(src);
        withStub.put("javax.microedition.lcdui.Graphics",
                "package javax.microedition.lcdui; public class Graphics { public void setColor(int c) {} public void fillRect(int a, int b, int c, int d) {} }");
        for (var e : Fixtures.compile(withStub, false).entrySet()) {
            if (e.getKey().startsWith("javax/")) continue;
            Files.write(dir.resolve(e.getKey() + ".class"), e.getValue());
        }
        Path out = tmp.resolve("PLATFORM.md");
        Docs.writePlatformDoc(dir, out);
        String s = Files.readString(out);
        assertTrue(s.contains("## `Lib`"), s);
        assertTrue(s.contains("`draw`"), s);
        assertTrue(s.contains("`lcdui.Graphics.fillRect`"), s);
        assertTrue(s.contains("`lcdui.Graphics.setColor`"), s);
        assertFalse(s.contains("## `Game`"), "classes without J2ME calls are not listed");
        assertFalse(s.contains("Thread.yield"), "only javax.microedition calls are listed");
    }

    @Test
    void nonMatchingDocListsEveryMethodThatDiffers() throws Exception {
        Report r = new Report(java.util.List.of(
                new Report.Entry("Game", "run", "()V", MethodResult.Status.MATCH, "", null),
                new Report.Entry("Game", "draw", "(I)V", MethodResult.Status.MISMATCH, "instruction 3: original IFEQ, rebuild IFNE", "optimizer leftover"),
                new Report.Entry("Sprite", "load", "([BI)V", MethodResult.Status.MISMATCH, "instruction 9: original POP, rebuild ICONST_0", null)));
        Path out = tmp.resolve("NONMATCHING.md");
        Docs.writeNonMatchingDoc(r, out);
        String s = Files.readString(out);
        assertTrue(s.contains("| `Game` | `draw(I)V` | optimizer leftover |"), s);
        assertTrue(s.contains("| `Sprite` | `load([BI)V` | not solved yet"), s);
        assertFalse(s.contains("`run()V`"), s);
    }

    @Test
    void nonMatchingDocListsMethodsThatNeedAMatchingAid() throws Exception {
        Path src = Files.createDirectories(tmp.resolve("src"));
        Files.writeString(src.resolve("Game.java"), "class Game { void run() { helper(1); } void tick() { } "
                + "private static void helper(int a) { keep(a); } /** MATCHING AID (not original code): x */ private static void keep(int a) { } }");
        Report r = new Report(java.util.List.of(
                new Report.Entry("Game", "run", "()V", MethodResult.Status.MATCH, "", null),
                new Report.Entry("Game", "tick", "()V", MethodResult.Status.MATCH, "", null)));
        Path out = tmp.resolve("NONMATCHING.md");
        Docs.writeNonMatchingDoc(r, out, src);
        String s = Files.readString(out);
        assertTrue(s.contains("| `Game` | `run()V` | `keep` |"), s);
        assertFalse(s.contains("`tick()V`"), s);
    }
}
