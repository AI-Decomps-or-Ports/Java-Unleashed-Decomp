package unleashed.tools;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

/** Entry point: check-target | guard | remap | verify. */
public final class Cli {
    private Cli() {}

    public static void main(String[] args) throws Exception {
        System.exit(run(args));
    }

    static int run(String[] args) throws Exception {
        if (args.length == 0) return usage();
        String[] rest = Arrays.copyOfRange(args, 1, args.length);
        return switch (args[0]) {
            case "check-target" -> checkTarget(rest);
            case "guard" -> guard();
            default -> usage();
        };
    }

    private static int usage() {
        System.err.println("usage: tools <check-target <jar> | guard | remap ... | verify ...>");
        return 2;
    }

    private static int checkTarget(String[] args) throws Exception {
        if (args.length != 1) return usage();
        try {
            TargetCheck.requireSha1(Path.of(args[0]), TargetCheck.loadExpected(Path.of("docs/BUILD-TARGET.md")));
            System.out.println("OK: this is the targeted build.");
            return 0;
        } catch (WrongBuildException e) {
            System.err.println(e.getMessage());
            return 1;
        }
    }

    private static int guard() throws Exception {
        Process p = new ProcessBuilder("git", "ls-files").redirectErrorStream(true).start();
        List<String> tracked;
        try (BufferedReader r = new BufferedReader(new InputStreamReader(p.getInputStream(), StandardCharsets.UTF_8))) {
            tracked = r.lines().toList();
        }
        if (p.waitFor() != 0) {
            System.err.println("git ls-files failed");
            return 1;
        }
        List<String> bad = AssetGuard.findForbidden(tracked);
        if (bad.isEmpty()) {
            System.out.println("OK: no game files tracked.");
            return 0;
        }
        System.err.println("Game files must not be committed:");
        bad.forEach(b -> System.err.println("  " + b));
        return 1;
    }
}
