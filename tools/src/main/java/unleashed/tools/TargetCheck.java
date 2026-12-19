package unleashed.tools;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Confirms the user's JAR is the exact build recorded in docs/BUILD-TARGET.md. */
public final class TargetCheck {
    private static final Pattern SHA_LINE = Pattern.compile("(?m)^SHA-1:\\s*([0-9a-fA-F]{40})\\s*$");

    private TargetCheck() {}

    public static String sha1(Path file) throws IOException {
        try (InputStream in = Files.newInputStream(file)) {
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            byte[] buf = new byte[8192];
            for (int n; (n = in.read(buf)) > 0; ) md.update(buf, 0, n);
            return HexFormat.of().formatHex(md.digest());
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    public static void requireSha1(Path jar, String expectedSha1) throws IOException, WrongBuildException {
        String expected = expectedSha1.toLowerCase(Locale.ROOT);
        String actual = sha1(jar);
        if (!actual.equals(expected)) {
            throw new WrongBuildException("Wrong game build: expected " + expected + ", got " + actual
                    + ". See docs/BUILD-TARGET.md.");
        }
    }

    public static String loadExpected(Path buildTargetMd) throws IOException {
        Matcher m = SHA_LINE.matcher(Files.readString(buildTargetMd));
        if (!m.find()) {
            throw new IllegalStateException("No 'SHA-1: <40 hex chars>' line in " + buildTargetMd);
        }
        return m.group(1).toLowerCase(Locale.ROOT);
    }
}
