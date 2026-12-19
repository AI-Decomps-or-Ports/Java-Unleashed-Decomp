package unleashed.tools;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.jar.JarFile;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.MethodNode;

class JarRemapperTest {
    @TempDir Path tmp;

    static final Map<String, String> SOURCES = Map.of(
            "a", "public class a { int b; int c() { return b + 1; } }",
            "d", "public class d extends a { int e() { return b + c(); } }");

    static final String MAPPING = String.join("\n",
            "game.Base -> a:",
            "    int health -> b",
            "    int heal() -> c",
            "game.Player -> d:",
            "    int total() -> e",
            "");

    Map<String, ClassNode> readJar(Path jar) throws Exception {
        Map<String, ClassNode> out = new HashMap<>();
        try (JarFile jf = new JarFile(jar.toFile())) {
            for (var e : java.util.Collections.list(jf.entries())) {
                if (e.getName().endsWith(".class")) {
                    ClassNode n = Fixtures.node(jf.getInputStream(e).readAllBytes());
                    out.put(n.name, n);
                }
            }
        }
        return out;
    }

    @Test
    void renamesClassesAndMembers() throws Exception {
        Path in = Fixtures.jar(tmp.resolve("in.jar"), Fixtures.compile(SOURCES, false), "d");
        Mapping m = Mapping.parse(Files.writeString(tmp.resolve("names.txt"), MAPPING));
        Path out = tmp.resolve("out.jar");
        JarRemapper.remap(in, m, out);
        Map<String, ClassNode> classes = readJar(out);
        assertTrue(classes.containsKey("game/Base"));
        assertTrue(classes.containsKey("game/Player"));
        assertEquals("game/Base", classes.get("game/Player").superName);
        assertTrue(classes.get("game/Base").methods.stream().anyMatch(x -> x.name.equals("heal")));
    }

    @Test
    void inheritedMemberReferenceIsRenamed() throws Exception {
        Path in = Fixtures.jar(tmp.resolve("in.jar"), Fixtures.compile(SOURCES, false), "d");
        Mapping m = Mapping.parse(Files.writeString(tmp.resolve("names.txt"), MAPPING));
        Path out = tmp.resolve("out.jar");
        JarRemapper.remap(in, m, out);
        MethodNode total = readJar(out).get("game/Player").methods.stream()
                .filter(x -> x.name.equals("total")).findFirst().orElseThrow();
        boolean seesHealth = false;
        for (var insn : total.instructions) {
            if (insn instanceof FieldInsnNode f) {
                assertEquals("health", f.name);
                seesHealth = true;
            }
            if (insn instanceof org.objectweb.asm.tree.MethodInsnNode mi && mi.owner.equals("game/Player")) {
                assertEquals("heal", mi.name);
            }
        }
        assertTrue(seesHealth);
    }

    @Test
    void manifestMidletAndDataEntriesHandled() throws Exception {
        Path in = Fixtures.jar(tmp.resolve("in.jar"), Fixtures.compile(SOURCES, false), "d");
        Mapping m = Mapping.parse(Files.writeString(tmp.resolve("names.txt"), MAPPING));
        Path out = tmp.resolve("out.jar");
        JarRemapper.remap(in, m, out);
        try (JarFile jf = new JarFile(out.toFile())) {
            assertEquals("Game, /icon.png, game.Player", jf.getManifest().getMainAttributes().getValue("MIDlet-1"));
            assertArrayEquals(new byte[] {1, 2, 3}, jf.getInputStream(jf.getEntry("data/1")).readAllBytes());
        }
    }

    @Test
    void remapThenInverseIsIdentity() throws Exception {
        Map<String, byte[]> compiled = Fixtures.compile(SOURCES, false);
        Path in = Fixtures.jar(tmp.resolve("in.jar"), compiled, "d");
        Mapping m = Mapping.parse(Files.writeString(tmp.resolve("names.txt"), MAPPING));
        Path named = tmp.resolve("named.jar");
        JarRemapper.remap(in, m, named);
        Path back = tmp.resolve("back.jar");
        JarRemapper.remap(named, m.inverse(), back);
        Map<String, ClassNode> result = readJar(back);
        for (var e : compiled.entrySet()) {
            ClassNode orig = Fixtures.node(e.getValue());
            for (MethodResult r : MethodComparator.compare(orig, result.get(e.getKey()))) {
                assertEquals(MethodResult.Status.MATCH, r.status(), r.toString());
            }
        }
    }

    @Test
    void remapDirWritesRenamedClassFiles() throws Exception {
        Path dir = Files.createDirectories(tmp.resolve("classes"));
        for (var e : Fixtures.compile(SOURCES, false).entrySet()) Files.write(dir.resolve(e.getKey() + ".class"), e.getValue());
        Mapping m = Mapping.parse(Files.writeString(tmp.resolve("names.txt"), MAPPING));
        Path out = tmp.resolve("out");
        JarRemapper.remapDir(dir, m, out);
        assertTrue(Files.exists(out.resolve("game/Base.class")));
        assertTrue(Files.exists(out.resolve("game/Player.class")));
    }

    @Test
    void splitLocalsKeepsEveryMethodMatching() throws Exception {
        Map<String, String> src = Map.of("a", "public class a { int f(int n) { int s = 0; for (int i = 0; i < n; i++) s += i; "
                + "String t = String.valueOf(s); return t.length(); } }");
        Path in = Fixtures.jar(tmp.resolve("in.jar"), Fixtures.compile(src, false), "a");
        Path out = tmp.resolve("split.jar");
        JarRemapper.remap(in, Mapping.empty(), out, true);
        Path dir = Files.createDirectories(tmp.resolve("splitdir"));
        for (ClassNode n : readJar(out).values()) {
            org.objectweb.asm.ClassWriter w = new org.objectweb.asm.ClassWriter(0);
            n.accept(w);
            Files.write(dir.resolve(n.name + ".class"), w.toByteArray());
        }
        Report r = Verifier.run(in, dir, Mapping.empty(), null);
        assertEquals(100.0, r.matchPercent());
    }

    @Test
    void addsThrowsExceptionToListedMethods() throws Exception {
        Path in = Fixtures.jar(tmp.resolve("in.jar"), Fixtures.compile(SOURCES, false), "d");
        Mapping m = Mapping.parse(Files.writeString(tmp.resolve("names.txt"), MAPPING));
        Path out = tmp.resolve("out.jar");
        JarRemapper.remap(in, m, out, new JarRemapper.Options(false, java.util.Set.of("a.c()I")));
        Map<String, ClassNode> classes = readJar(out);
        MethodNode heal = classes.get("game/Base").methods.stream().filter(x -> x.name.equals("heal")).findFirst().orElseThrow();
        assertEquals(java.util.List.of("java/lang/Exception"), heal.exceptions);
        MethodNode total = classes.get("game/Player").methods.stream().filter(x -> x.name.equals("total")).findFirst().orElseThrow();
        assertTrue(total.exceptions.isEmpty());
    }

    @Test
    void readsThrowsList() throws Exception {
        Path f = Files.writeString(tmp.resolve("throws.txt"), "# comment\na.o(I)V\n\nd.b(Ljava/io/InputStream;)I\n");
        assertEquals(java.util.Set.of("a.o(I)V", "d.b(Ljava/io/InputStream;)I"), JarRemapper.readThrowsList(f));
    }

    @Test
    void unrelatedSameNamedMethodsInSubclassAreNotRenamed() throws Exception {
        Map<String, String> src = Map.of(
                "a", "public class a { private static void o() {} static void s() {} void v() {} void call() { o(); s(); v(); } }",
                "d", "public class d extends a { private void o() {} void v() {} void x() { o(); s(); v(); } }");
        Path in = Fixtures.jar(tmp.resolve("in.jar"), Fixtures.compile(src, false), null);
        Mapping m = Mapping.parse(Files.writeString(tmp.resolve("names.txt"), String.join("\n",
                "Base -> a:", "    void showScreen() -> o", "    void staticHelper() -> s", "    void virt() -> v",
                "Sub -> d:", "")));
        Path out = tmp.resolve("out.jar");
        JarRemapper.remap(in, m, out);
        Map<String, ClassNode> classes = readJar(out);
        java.util.Set<String> subMethods = new java.util.HashSet<>();
        for (MethodNode x : classes.get("Sub").methods) subMethods.add(x.name);
        assertTrue(subMethods.contains("o"), "Sub's own private o() keeps its name: " + subMethods);
        assertTrue(subMethods.contains("virt"), "Sub's override of v() follows the parent: " + subMethods);
        MethodNode x = classes.get("Sub").methods.stream().filter(n -> n.name.equals("x")).findFirst().orElseThrow();
        java.util.List<String> calls = new java.util.ArrayList<>();
        for (var insn : x.instructions) if (insn instanceof org.objectweb.asm.tree.MethodInsnNode mi) calls.add(mi.name);
        assertEquals(java.util.List.of("o", "staticHelper", "virt"), calls);
    }
}
