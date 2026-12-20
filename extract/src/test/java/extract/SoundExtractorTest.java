package extract;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Path;
import java.util.Arrays;

/** Synthetic bytes only: no retail media or real audio. */
public final class SoundExtractorTest {
    private SoundExtractorTest() {}

    public static void main(String[] args) throws Exception {
        run();
    }

    public static void run() throws Exception {
        byte[] fakeHeader = "MThdSYNTHETIC".getBytes(StandardCharsets.US_ASCII);
        byte[] unknown = {1, 2, 3, 4};
        Path temp = Files.createTempDirectory("sound-extractor-test-");
        try {
            Path midi = SoundExtractor.write(temp, 2, 0, unknown, "AUDIO/MIDI; foo=bar");
            check(midi.getFileName().toString().equals("sound-2.mid"), "MIME extension");
            check(Arrays.equals(unknown, Files.readAllBytes(midi)), "byte-for-byte copy");
            Path guessed = SoundExtractor.write(temp, 3, 1, fakeHeader, null);
            check(guessed.getFileName().toString().equals("sound-3.mid"), "magic extension");
            Path fallback = SoundExtractor.write(temp, 4, 255, unknown, "../../out");
            check(fallback.getFileName().toString().equals("sound-4.bin"), "unknown type is safe");
            check(Arrays.equals(unknown, Files.readAllBytes(fallback)), "unknown bytes preserved");
            Path conflict = SoundExtractor.write(temp, 5, 2, fakeHeader, "audio/wav");
            check(conflict.getFileName().toString().equals("sound-5.mid"), "signature wins MIME conflict");
            check(Arrays.equals(fakeHeader, Files.readAllBytes(conflict)), "conflicting metadata does not alter bytes");
            try {
                SoundExtractor.write(temp, 2, 0, fakeHeader, "audio/midi");
                throw new AssertionError("overwriting an existing output should fail");
            } catch (FileAlreadyExistsException expected) {
                // Do not overwrite earlier extraction output.
                check(Arrays.equals(unknown, Files.readAllBytes(midi)), "original output preserved");
            }
        } finally {
            try (var paths = Files.list(temp)) {
                for (Path path : paths.toList()) Files.delete(path);
            }
            Files.delete(temp);
        }
    }

    private static void check(boolean success, String message) {
        if (!success) throw new AssertionError(message);
    }
}
