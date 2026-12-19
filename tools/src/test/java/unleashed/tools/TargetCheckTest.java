package unleashed.tools;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class TargetCheckTest {
    @TempDir Path tmp;

    // SHA-1 of the ASCII bytes "abc"
    static final String ABC_SHA1 = "a9993e364706816aba3e25717850c26c9cd0d89d";

    @Test
    void acceptsMatchingBuild() throws Exception {
        Path jar = Files.writeString(tmp.resolve("game.jar"), "abc");
        assertDoesNotThrow(() -> TargetCheck.requireSha1(jar, ABC_SHA1));
    }

    @Test
    void acceptsUppercaseExpected() throws Exception {
        Path jar = Files.writeString(tmp.resolve("game.jar"), "abc");
        assertDoesNotThrow(() -> TargetCheck.requireSha1(jar, ABC_SHA1.toUpperCase()));
    }

    @Test
    void rejectsWrongBuild() throws Exception {
        Path jar = Files.writeString(tmp.resolve("game.jar"), "abc");
        String expected = "00".repeat(20);
        WrongBuildException e = assertThrows(WrongBuildException.class,
                () -> TargetCheck.requireSha1(jar, expected));
        assertTrue(e.getMessage().contains(expected));
        assertTrue(e.getMessage().contains(ABC_SHA1));
        assertTrue(e.getMessage().contains("docs/BUILD-TARGET.md"));
    }

    @Test
    void loadsExpectedFromBuildTargetDoc() throws Exception {
        Path md = Files.writeString(tmp.resolve("BUILD-TARGET.md"),
                "# Target\n\nSHA-1: " + ABC_SHA1 + "\nOther: x\n");
        assertEquals(ABC_SHA1, TargetCheck.loadExpected(md));
    }

    @Test
    void loadExpectedFailsWithoutShaLine() throws Exception {
        Path md = Files.writeString(tmp.resolve("BUILD-TARGET.md"), "# Target\n\nTBD\n");
        assertThrows(IllegalStateException.class, () -> TargetCheck.loadExpected(md));
    }
}
