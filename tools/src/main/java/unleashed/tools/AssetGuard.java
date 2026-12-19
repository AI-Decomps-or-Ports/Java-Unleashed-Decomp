package unleashed.tools;

import java.util.List;
import java.util.Locale;
import java.util.Set;

/** Keeps game files out of the repository. */
public final class AssetGuard {
    static final Set<String> FORBIDDEN_EXTENSIONS = Set.of(
            "jar", "jad", "cod", "png", "gif", "bmp", "mid", "midi", "wav", "amr", "mmf", "ott");
    static final String FORBIDDEN_PREFIX = "game/";

    private AssetGuard() {}

    public static List<String> findForbidden(List<String> trackedPaths) {
        return trackedPaths.stream().filter(AssetGuard::isForbidden).toList();
    }

    private static boolean isForbidden(String path) {
        if (path.startsWith(FORBIDDEN_PREFIX)) return true;
        String name = path.substring(path.lastIndexOf('/') + 1);
        int dot = name.lastIndexOf('.');
        return dot >= 0 && FORBIDDEN_EXTENSIONS.contains(name.substring(dot + 1).toLowerCase(Locale.ROOT));
    }
}
