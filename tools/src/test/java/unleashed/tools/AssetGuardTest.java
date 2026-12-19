package unleashed.tools;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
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
}
