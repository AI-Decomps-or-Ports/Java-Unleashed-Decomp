package unleashed.tools;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

/** Entry point: check-target | guard | remap | verify. */
public final class Cli {
    private Cli() {}

    public static void main(String[] args) throws Exception {
        System.exit(run(args, Path.of("")));
    }

    /** Runs a command; {@code root} is the repository root (where docs/ and mappings/ live). */
    static int run(String[] args, Path root) throws Exception {
        if (args.length == 0) return usage();
        String[] rest = Arrays.copyOfRange(args, 1, args.length);
        return switch (args[0]) {
            case "check-target" -> checkTarget(rest, root);
            case "guard" -> guard();
            case "remap" -> remap(rest, root);
            case "verify" -> verify(rest, root);
            case "progress" -> progress(rest, root);
            case "matchfix" -> {
                if (rest.length != 1) yield usage();
                System.out.println("matchfix: rewrote " + MatchFix.rewriteDir(Path.of(rest[0])) + " files");
                yield 0;
            }
            case "mapping-doc" -> {
                Docs.writeMappingDoc(loadMapping(root), root.resolve("MAPPING.md"));
                yield 0;
            }
            case "platform-doc" -> {
                if (rest.length != 1) yield usage();
                Docs.writePlatformDoc(Path.of(rest[0]), root.resolve("docs/PLATFORM.md"));
                yield 0;
            }
            default -> usage();
        };
    }

    private static Mapping loadMapping(Path root) throws Exception {
        Path names = root.resolve("mappings/names.txt");
        return Files.exists(names) ? Mapping.parse(names) : Mapping.empty();
    }

    private static boolean targetOk(Path jar, Path root) throws Exception {
        try {
            TargetCheck.requireSha1(jar, TargetCheck.loadExpected(root.resolve("docs/BUILD-TARGET.md")));
            return true;
        } catch (WrongBuildException e) {
            System.err.println(e.getMessage());
            return false;
        }
    }

    // remap <game.jar> <out.jar> [--split-locals]: original names -> readable names
    private static int remap(String[] args, Path root) throws Exception {
        if (args.length < 2 || args.length > 3 || (args.length == 3 && !args[2].equals("--split-locals"))) {
            return usage();
        }
        if (!targetOk(Path.of(args[0]), root)) return 1;
        JarRemapper.remap(Path.of(args[0]), loadMapping(root), Path.of(args[1]), new JarRemapper.Options(
                args.length == 3, JarRemapper.readThrowsList(root.resolve("mappings/throws.txt"))));
        return 0;
    }

    // progress <game.jar> <rebuiltClassesDir>: refresh the public progress page, badge, history and chart
    private static int progress(String[] args, Path root) throws Exception {
        if (args.length != 2) return usage();
        if (!targetOk(Path.of(args[0]), root)) return 1;
        Report r = Verifier.run(Path.of(args[0]), Path.of(args[1]), loadMapping(root),
                root.resolve("mappings/nonmatching.tsv"));
        Path docs = root.resolve("docs");
        r.writeMarkdown(docs.resolve("PROGRESS.md"));
        r.writeBadgeJson(docs.resolve("progress.json"));
        Path history = docs.resolve("progress-history.csv");
        ProgressChart.record(history, java.time.LocalDate.now(java.time.ZoneOffset.UTC), r.matched(), r.total());
        ProgressChart.writeSvg(docs.resolve("progress.svg"), ProgressChart.readHistory(history), r.perClass());
        System.out.println(r.matched() + " of " + r.total() + " methods match (" + r.matchPercent() + "%).");
        return 0;
    }

    // verify <game.jar> <rebuiltClassesDir> [--require-explained]
    private static int verify(String[] args, Path root) throws Exception {
        if (args.length < 2 || args.length > 3 || (args.length == 3 && !args[2].equals("--require-explained"))) {
            return usage();
        }
        if (!targetOk(Path.of(args[0]), root)) return 1;
        Report r = Verifier.run(Path.of(args[0]), Path.of(args[1]), loadMapping(root),
                root.resolve("mappings/nonmatching.tsv"));
        r.writeJson(root.resolve("build/report.json"));
        r.writeMarkdown(root.resolve("build/report.md"));
        r.writeBadgeJson(root.resolve("build/progress.json"));
        System.out.println(r.matched() + " of " + r.total() + " methods match (" + r.matchPercent() + "%); "
                + r.unexplained().size() + " unexplained.");
        return args.length == 3 && !r.unexplained().isEmpty() ? 1 : 0;
    }

    private static int usage() {
        System.err.println("usage: unleashed-tools check-target <jar> | guard | remap <jar> <out.jar> [--split-locals] | verify <jar> <rebuiltDir> [--require-explained] | progress <jar> <rebuiltDir> | matchfix <srcDir> | mapping-doc | platform-doc <rebuiltDir>");
        return 2;
    }

    private static int checkTarget(String[] args, Path root) throws Exception {
        if (args.length != 1) return usage();
        if (!targetOk(Path.of(args[0]), root)) return 1;
        System.out.println("OK: this is the targeted build.");
        return 0;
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
