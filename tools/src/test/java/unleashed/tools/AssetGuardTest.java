package unleashed.tools;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.jar.JarEntry;
import java.util.jar.JarOutputStream;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.api.Test;

class AssetGuardTest {
    @Test
    void flagsGameFileTypes() {
        List<String> tracked = List.of("src/a/B.java", "x/title.png", "game/anything.txt",
                "y/Sonic.JAR", "z/s.mid", "t/x.amr");
        assertEquals(List.of("x/title.png", "game/anything.txt", "y/Sonic.JAR", "z/s.mid", "t/x.amr"),
                AssetGuard.findForbidden(tracked));
    }

    @Test
    void flagsEveryForbiddenExtension() {
        for (String ext : List.of("jar", "jad", "cod", "png", "gif", "bmp", "mid", "midi", "wav", "amr", "mmf", "ott")) {
            assertEquals(List.of("a/f." + ext), AssetGuard.findForbidden(List.of("a/f." + ext)), ext);
        }
    }

    @Test
    void allowsToolsAndDocs() {
        assertEquals(List.of(), AssetGuard.findForbidden(List.of(
                "README.md", "docs/formats/levels.md", "tools/build.gradle", "mappings/names.txt")));
    }

    @Test
    void gameFolderOnlyAtRoot() {
        assertEquals(List.of(), AssetGuard.findForbidden(List.of("docs/game/notes.md")));
    }

    @Test
    void flagsClassFilesAndTheGamesDataFileNames() {
        // the retail jar holds data packs named 0..19, 999, EN, and 14.1 / 7.4 style files
        List<String> bad = List.of("res/5", "x/14.1", "a/EN", "b/Game.class", "999");
        assertEquals(bad, AssetGuard.findForbidden(bad));
        assertEquals(List.of(), AssetGuard.findForbidden(List.of("LICENSE", "LICENSE-tools", "tools/gradlew", "docs/EN.md")));
    }

    @TempDir Path tmp;

    @Test
    void flagsAnyTrackedFileWhoseBytesAreAGameFile() throws Exception {
        byte[] data = new byte[200];
        for (int i = 0; i < data.length; i++) data[i] = (byte) (i * 7 + 3);
        Path jar = tmp.resolve("game.jar");
        try (JarOutputStream out = new JarOutputStream(Files.newOutputStream(jar))) {
            out.putNextEntry(new JarEntry("5"));
            out.write(data);
            out.closeEntry();
        }
        Path root = Files.createDirectories(tmp.resolve("repo"));
        Files.createDirectories(root.resolve("docs"));
        Files.write(root.resolve("docs/levels.txt"), data);
        Files.writeString(root.resolve("README.md"), "hello");
        assertEquals(List.of("docs/levels.txt"),
                AssetGuard.findCopiesOfGameFiles(jar, root, List.of("README.md", "docs/levels.txt")));
    }
}
