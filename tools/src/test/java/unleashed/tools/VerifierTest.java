package unleashed.tools;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class VerifierTest {
    @TempDir Path tmp;

    // Obfuscated "original": class a (3 methods + <init>), class b (1 method + <init>).
    static final Map<String, String> ORIGINAL = Map.of(
            "a", "public class a { int b; int c() { return b + 1; } int d() { return b * 2; } int e() { return 7; } }",
            "b", "public class b { int f() { return 3; } }");

    Path originalJar() throws Exception {
        return Fixtures.jar(tmp.resolve("game.jar"), Fixtures.compile(ORIGINAL, false), "a");
    }

    Path rebuiltDir(Map<String, String> sources) throws Exception {
        Path dir = Files.createDirectories(tmp.resolve("rebuilt-" + sources.hashCode()));
        for (var e : Fixtures.compile(sources, false).entrySet()) {
            Path f = dir.resolve(e.getKey() + ".class");
            Files.createDirectories(f.getParent());
            Files.write(f, e.getValue());
        }
        return dir;
    }

    Path noReasons() throws Exception {
        return Files.writeString(tmp.resolve("nonmatching.tsv"), "");
    }

    @Test
    void fullMatchIs100() throws Exception {
        Report r = Verifier.run(originalJar(), rebuiltDir(ORIGINAL), Mapping.empty(), noReasons());
        assertEquals(100.0, r.matchPercent());
        assertTrue(r.unexplained().isEmpty());
    }

    @Test
    void oneMismatchOfFourIs75InThatClass() throws Exception {
        Map<String, String> changed = Map.of(
                "a", "public class a { int b; int c() { return b + 1; } int d() { return b * 3; } int e() { return 7; } }",
                "b", ORIGINAL.get("b"));
        Report r = Verifier.run(originalJar(), rebuiltDir(changed), Mapping.empty(), noReasons());
        // 6 original methods in total, 5 match.
        assertEquals(83.33, r.matchPercent());
        assertEquals(1, r.unexplained().size());
        assertEquals("d", r.unexplained().get(0).name());
    }

    @Test
    void missingClassCountsAgainstTotal() throws Exception {
        Report r = Verifier.run(originalJar(), rebuiltDir(Map.of("a", ORIGINAL.get("a"))), Mapping.empty(), noReasons());
        assertEquals(66.67, r.matchPercent());
        assertEquals(2, r.unexplained().size());
    }

    @Test
    void extraClassIsReported() throws Exception {
        Map<String, String> plus = new java.util.HashMap<>(ORIGINAL);
        plus.put("z", "public class z { }");
        Report r = Verifier.run(originalJar(), rebuiltDir(plus), Mapping.empty(), noReasons());
        assertEquals(100.0, r.matchPercent());
        assertTrue(r.unexplained().stream().anyMatch(x -> x.status() == MethodResult.Status.EXTRA));
    }

    @Test
    void explainedPasses() throws Exception {
        Map<String, String> changed = Map.of(
                "a", "public class a { int b; int c() { return b + 1; } int d() { return b * 3; } int e() { return 7; } }",
                "b", ORIGINAL.get("b"));
        Path tsv = Files.writeString(tmp.resolve("reasons.tsv"), "# owner\tname\tdesc\treason\na\td\t()I\toptimizer folded a constant\n");
        Report r = Verifier.run(originalJar(), rebuiltDir(changed), Mapping.empty(), tsv);
        assertTrue(r.unexplained().isEmpty());
        assertEquals(83.33, r.matchPercent());
    }

    @Test
    void readableRebuildIsComparedThroughMapping() throws Exception {
        Map<String, String> readable = Map.of(
                "game.Player", "package game; public class Player { int health; int heal() { return health + 1; } int twice() { return health * 2; } int seven() { return 7; } }",
                "game.Ring", "package game; public class Ring { int value() { return 3; } }");
        Path names = Files.writeString(tmp.resolve("names.txt"), String.join("\n",
                "game.Player -> a:", "    int health -> b", "    int heal() -> c", "    int twice() -> d", "    int seven() -> e",
                "game.Ring -> b:", "    int value() -> f", ""));
        Path tsv = Files.writeString(tmp.resolve("reasons.tsv"), "");
        Report r = Verifier.run(originalJar(), rebuiltDir(readable), Mapping.parse(names), tsv);
        assertEquals(100.0, r.matchPercent(), r.unexplained().toString());
    }

    @Test
    void reasonsUseReadableNames() throws Exception {
        Map<String, String> readable = Map.of(
                "game.Player", "package game; public class Player { int health; int heal() { return health + 1; } int twice() { return health * 5; } int seven() { return 7; } }",
                "game.Ring", "package game; public class Ring { int value() { return 3; } }");
        Path names = Files.writeString(tmp.resolve("names.txt"), String.join("\n",
                "game.Player -> a:", "    int health -> b", "    int heal() -> c", "    int twice() -> d", "    int seven() -> e",
                "game.Ring -> b:", "    int value() -> f", ""));
        Path tsv = Files.writeString(tmp.resolve("reasons.tsv"), "game/Player\ttwice\t()I\tknown difference\n");
        Report r = Verifier.run(originalJar(), rebuiltDir(readable), Mapping.parse(names), tsv);
        assertTrue(r.unexplained().isEmpty(), r.unexplained().toString());
    }

    @Test
    void reasonsMayAlsoUseOriginalNamesSoTheySurviveRenames() throws Exception {
        Map<String, String> readable = Map.of(
                "game.Player", "package game; public class Player { int health; int heal() { return health + 1; } int twice() { return health * 5; } int seven() { return 7; } }",
                "game.Ring", "package game; public class Ring { int value() { return 3; } }");
        Path names = Files.writeString(tmp.resolve("names.txt"), String.join("\n",
                "game.Player -> a:", "    int health -> b", "    int heal() -> c", "    int twice() -> d", "    int seven() -> e",
                "game.Ring -> b:", "    int value() -> f", ""));
        Path tsv = Files.writeString(tmp.resolve("reasons.tsv"), "a\td\t()I\tknown difference\n");
        Report r = Verifier.run(originalJar(), rebuiltDir(readable), Mapping.parse(names), tsv);
        assertTrue(r.unexplained().isEmpty(), r.unexplained().toString());
    }

    @Test
    void aMethodMayMatchInTheOptimizedBuildInstead() throws Exception {
        // plain build: d differs (b * 3); optimized build: d matches but c differs
        Path plain = rebuiltDir(Map.of("a", "public class a { int b; int c() { return b + 1; } int d() { return b * 3; } int e() { return 7; } }",
                "b", ORIGINAL.get("b")));
        Path optimized = rebuiltDir(Map.of("a", "public class a { int b; int c() { return b + 2; } int d() { return b * 2; } int e() { return 7; } }",
                "b", ORIGINAL.get("b")));
        Report r = Verifier.run(originalJar(), plain, optimized, Mapping.empty(), noReasons());
        assertEquals(100.0, r.matchPercent());
        assertEquals(1, r.entries().stream().filter(e -> "matches after the ProGuard pass".equals(e.detail())).count());
        Report without = Verifier.run(originalJar(), plain, null, Mapping.empty(), noReasons());
        assertTrue(without.matchPercent() < 100.0);
    }

    @Test
    void cliUsesTheOptimizedBuildNextToTheRebuild() throws Exception {
        Path root = Files.createDirectories(tmp.resolve("repo2"));
        Files.createDirectories(root.resolve("docs"));
        Files.writeString(root.resolve("docs/BUILD-TARGET.md"), "SHA-1: " + TargetCheck.sha1(originalJar()) + "\n");
        Path plain = rebuiltDir(Map.of("a", "public class a { int b; int c() { return b + 1; } int d() { return b * 3; } int e() { return 7; } }",
                "b", ORIGINAL.get("b")));
        Path build = Files.createDirectories(tmp.resolve("build"));
        Path rebuilt = Files.move(plain, build.resolve("rebuilt"));
        Files.move(rebuiltDir(ORIGINAL), build.resolve("optimized"));
        // without a stamp saying it was made from this rebuild, the optimized build is ignored
        assertEquals(1, Cli.run(new String[] {"verify", originalJar().toString(), rebuilt.toString(), "--require-explained"}, root));
        Files.writeString(build.resolve("optimized/.made-from"), Verifier.treeHash(rebuilt));
        assertEquals(0, Cli.run(new String[] {"verify", originalJar().toString(), rebuilt.toString(), "--require-explained"}, root));
        // a later, different rebuild makes the stamp stale
        Files.write(rebuilt.resolve("b.class"), Fixtures.compile(Map.of("b", "public class b { int f() { return 4; } }"), false).get("b"));
        assertEquals(1, Cli.run(new String[] {"verify", originalJar().toString(), rebuilt.toString(), "--require-explained"}, root));
    }

    @Test
    void aHelperThatTheOptimizerInlinesAwayIsNotExtra() throws Exception {
        // the source has a helper the original doesn't (it was inlined); the optimized build doesn't have it either
        Path plain = rebuiltDir(Map.of("a", "public class a { int b; int c() { return b + 1; } int d() { return b * 2; } int e() { return h(); } int h() { return 7; } }",
                "b", ORIGINAL.get("b")));
        Path optimized = rebuiltDir(ORIGINAL);
        Report r = Verifier.run(originalJar(), plain, optimized, Mapping.empty(), noReasons());
        assertEquals(100.0, r.matchPercent());
        assertTrue(r.entries().stream().noneMatch(e -> e.status() == MethodResult.Status.EXTRA), r.entries().toString());
    }

    @Test
    void cliWritesProguardKeepRulesInReadableNames() throws Exception {
        Path root = Files.createDirectories(tmp.resolve("repo3"));
        Files.createDirectories(root.resolve("mappings"));
        Files.writeString(root.resolve("mappings/names.txt"), String.join("\n",
                "Player -> a:", "    int health -> b", "    int heal() -> c", "Ring -> b:", ""));
        Path out = tmp.resolve("keep.pro");
        assertEquals(0, Cli.run(new String[] {"proguard-keeps", originalJar().toString(), out.toString()}, root));
        String pro = Files.readString(out);
        assertTrue(pro.contains("-keep class Player {"), pro);
        assertTrue(pro.contains("    int health;"), pro);
        assertTrue(pro.contains("    int heal();"), pro);
        assertTrue(pro.contains("    int d();"), pro);
        assertTrue(pro.contains("    <init>();"), pro);
        assertTrue(pro.contains("-keep class Ring {"), pro);
    }

    @Test
    void anyOfSeveralOptimizedBuildsMayMatch() throws Exception {
        Path plain = rebuiltDir(Map.of("a", "public class a { int b; int c() { return b + 2; } int d() { return b * 3; } int e() { return 7; } }",
                "b", ORIGINAL.get("b")));
        Path opt3 = rebuiltDir(Map.of("a", "public class a { int b; int c() { return b + 1; } int d() { return b * 4; } int e() { return 7; } }",
                "b", ORIGINAL.get("b")));
        Path opt1 = rebuiltDir(Map.of("a", "public class a { int b; int c() { return b + 5; } int d() { return b * 2; } int e() { return 7; } }",
                "b", ORIGINAL.get("b")));
        Report r = Verifier.run(originalJar(), plain, java.util.List.of(opt3, opt1), java.util.List.of("pass A", "pass B"),
                Mapping.empty(), noReasons());
        assertEquals(100.0, r.matchPercent());
        assertEquals(java.util.Set.of("matches after pass A", "matches after pass B"),
                r.entries().stream().map(e -> e.detail()).filter(d -> d.startsWith("matches after")).collect(java.util.stream.Collectors.toSet()));
    }

    @Test
    void cliRejectsWrongBuild() throws Exception {
        Path root = Files.createDirectories(tmp.resolve("repo"));
        Files.createDirectories(root.resolve("docs"));
        Files.writeString(root.resolve("docs/BUILD-TARGET.md"), "SHA-1: " + "00".repeat(20) + "\n");
        int code = Cli.run(new String[] {"verify", originalJar().toString(), rebuiltDir(ORIGINAL).toString()}, root);
        assertEquals(1, code);
        assertFalse(Files.exists(root.resolve("build/report.json")));
    }

    @Test
    void cliWritesReportsAndEnforcesExplanations() throws Exception {
        Path root = Files.createDirectories(tmp.resolve("repo"));
        Files.createDirectories(root.resolve("docs"));
        Files.writeString(root.resolve("docs/BUILD-TARGET.md"), "SHA-1: " + TargetCheck.sha1(originalJar()) + "\n");
        Map<String, String> changed = Map.of(
                "a", "public class a { int b; int c() { return b + 1; } int d() { return b * 3; } int e() { return 7; } }",
                "b", ORIGINAL.get("b"));
        Path rebuilt = rebuiltDir(changed);
        assertEquals(0, Cli.run(new String[] {"verify", originalJar().toString(), rebuilt.toString()}, root));
        assertTrue(Files.exists(root.resolve("build/report.json")));
        assertTrue(Files.exists(root.resolve("build/report.md")));
        assertEquals(1, Cli.run(new String[] {"verify", originalJar().toString(), rebuilt.toString(), "--require-explained"}, root));
    }
}
