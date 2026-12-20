package unleashed.tools;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/** Keeps game files out of the repository. */
public final class AssetGuard {
    static final Set<String> FORBIDDEN_EXTENSIONS = Set.of(
            "jar", "jad", "cod", "png", "gif", "bmp", "mid", "midi", "wav", "amr", "mmf", "ott", "class");
    /** Names like the retail jar's data files: 0..19, 999, EN, and 14.1 or 7.4. */
    static final java.util.regex.Pattern DATA_NAME = java.util.regex.Pattern.compile("[0-9]+(\\.[0-9]+)?|EN");
    /** Files shorter than this are not compared by content (too likely to collide by chance). */
    static final int MIN_COMPARED_SIZE = 32;
    static final String FORBIDDEN_PREFIX = "game/";

    private AssetGuard() {}

    public static List<String> findForbidden(List<String> trackedPaths) {
        return trackedPaths.stream().filter(AssetGuard::isForbidden).toList();
    }

    private static boolean isForbidden(String path) {
        if (path.startsWith(FORBIDDEN_PREFIX)) return true;
        String name = path.substring(path.lastIndexOf('/') + 1);
        if (DATA_NAME.matcher(name).matches()) return true;
        int dot = name.lastIndexOf('.');
        return dot >= 0 && FORBIDDEN_EXTENSIONS.contains(name.substring(dot + 1).toLowerCase(Locale.ROOT));
    }

    /**
     * Tracked files whose bytes equal a file in the game jar, under any name: catches game data
     * copied into the repository with an ordinary-looking name.
     */
    public static List<String> findCopiesOfGameFiles(Path gameJar, Path root, List<String> trackedPaths) throws IOException {
        Set<String> game = new HashSet<>();
        try (JarFile jar = new JarFile(gameJar.toFile())) {
            for (JarEntry e : java.util.Collections.list(jar.entries())) {
                if (e.isDirectory()) continue;
                try (InputStream in = jar.getInputStream(e)) {
                    byte[] b = in.readAllBytes();
                    if (b.length >= MIN_COMPARED_SIZE) game.add(sha1(b));
                }
            }
        }
        List<String> out = new ArrayList<>();
        for (String p : trackedPaths) {
            Path f = root.resolve(p);
            if (!Files.isRegularFile(f) || Files.size(f) < MIN_COMPARED_SIZE) continue;
            if (game.contains(sha1(Files.readAllBytes(f)))) out.add(p);
        }
        return out;
    }

    private static String sha1(byte[] b) {
        try {
            StringBuilder sb = new StringBuilder();
            for (byte x : MessageDigest.getInstance("SHA-1").digest(b)) sb.append(String.format("%02x", x));
            return sb.toString();
        } catch (java.security.NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }
}
