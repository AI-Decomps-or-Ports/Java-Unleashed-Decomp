package unleashed.tools;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class ReportTest {
    @TempDir Path tmp;

    @Test
    void neverContainsStringConstants() throws Exception {
        Path jar = Fixtures.jar(tmp.resolve("game.jar"),
                Fixtures.compile(Map.of("a", "public class a { String t() { return \"SECRET_GAME_TEXT\"; } }"), false), "a");
        Path dir = Files.createDirectories(tmp.resolve("rebuilt"));
        for (var e : Fixtures.compile(Map.of("a", "public class a { String t() { return \"OTHER_TEXT_HERE\"; } }"), false).entrySet()) {
            Files.write(dir.resolve(e.getKey() + ".class"), e.getValue());
        }
        Report r = Verifier.run(jar, dir, Mapping.empty(), Files.writeString(tmp.resolve("r.tsv"), ""));
        assertEquals(1, r.unexplained().size());
        Path json = tmp.resolve("report.json"), md = tmp.resolve("report.md");
        r.writeJson(json);
        r.writeMarkdown(md);
        for (Path p : new Path[] {json, md}) {
            String s = Files.readString(p);
            assertFalse(s.contains("SECRET_GAME_TEXT"), p.toString());
            assertFalse(s.contains("OTHER_TEXT_HERE"), p.toString());
        }
    }

    @Test
    void jsonHasOverallFigures() throws Exception {
        Path jar = Fixtures.jar(tmp.resolve("game.jar"), Fixtures.compile(Map.of("a", "public class a { int f() { return 1; } }"), false), "a");
        Path dir = Files.createDirectories(tmp.resolve("rebuilt"));
        for (var e : Fixtures.compile(Map.of("a", "public class a { int f() { return 1; } }"), false).entrySet()) {
            Files.write(dir.resolve(e.getKey() + ".class"), e.getValue());
        }
        Report r = Verifier.run(jar, dir, Mapping.empty(), Files.writeString(tmp.resolve("r.tsv"), ""));
        Path json = tmp.resolve("report.json");
        r.writeJson(json);
        String s = Files.readString(json);
        assertTrue(s.contains("\"matched\": 2"), s);
        assertTrue(s.contains("\"total\": 2"), s);
        assertTrue(s.contains("\"percent\": 100.0"), s);
    }

    @Test
    void badgeJsonFollowsShieldsEndpointFormat() throws Exception {
        Path jar = Fixtures.jar(tmp.resolve("game.jar"), Fixtures.compile(Map.of("a", "public class a { int f() { return 1; } int g() { return 2; } }"), false), "a");
        Path dir = Files.createDirectories(tmp.resolve("rebuilt"));
        for (var e : Fixtures.compile(Map.of("a", "public class a { int f() { return 1; } int g() { return 3; } }"), false).entrySet()) {
            Files.write(dir.resolve(e.getKey() + ".class"), e.getValue());
        }
        Report r = Verifier.run(jar, dir, Mapping.empty(), null);
        Path badge = tmp.resolve("progress.json");
        r.writeBadgeJson(badge);
        assertEquals("{\"schemaVersion\": 1, \"label\": \"methods matched\", \"message\": \"66.67%\", \"color\": \"yellow\"}\n",
                Files.readString(badge));
    }
}
