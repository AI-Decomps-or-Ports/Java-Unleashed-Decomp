package unleashed.tools;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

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
            case "guard" -> guard(rest, root);
            case "remap" -> remap(rest, root);
            case "verify" -> verify(rest, root);
            case "method-hashes" -> methodHashes(rest, root);
            case "slot-lint" -> slotLint(rest, root);
            case "progress" -> progress(rest, root);
            case "matchfix" -> matchfix(rest, root);
            case "dump" -> dump(rest, root);
            case "keep-copies" -> keepCopies(rest, root);
            case "proguard-keeps" -> proguardKeeps(rest, root);
            case "tree-hash" -> {
                if (rest.length != 1) yield usage();
                System.out.println(Verifier.treeHash(Path.of(rest[0])));
                yield 0;
            }
            case "tidy" -> {
                if (rest.length != 1) yield usage();
                int n = 0;
                try (var files = Files.walk(Path.of(rest[0]))) {
                    for (Path f : files.filter(x -> x.toString().endsWith(".java")).toList()) {
                        String a = Files.readString(f), b = MatchFix.tidy(a);
                        if (!a.equals(b)) {
                            Files.writeString(f, b);
                            n++;
                        }
                    }
                }
                System.out.println("tidy: changed " + n + " files");
                yield 0;
            }
            case "restore-methods" -> {
                // restore-methods <backupSrcDir> <srcDir> <report-before.json> <report-after.json>:
                // puts back every method that matched before and not after
                if (rest.length != 4) yield usage();
                java.util.Set<String> before = notMatched(Path.of(rest[2])), after = notMatched(Path.of(rest[3]));
                Map<String, java.util.Set<String>> byClass = new java.util.HashMap<>();
                for (String k : after) if (!before.contains(k)) byClass.computeIfAbsent(k.substring(0, k.indexOf('.')), c -> new java.util.HashSet<>()).add(k);
                for (var e : byClass.entrySet()) {
                    Path f = Path.of(rest[1]).resolve(e.getKey() + ".java"), b = Path.of(rest[0]).resolve(e.getKey() + ".java");
                    Files.writeString(f, MatchFix.restoreMethods(Files.readString(f), Files.readString(b), e.getValue()));
                    System.out.println("restored " + e.getValue());
                }
                yield 0;
            }
            case "permute" -> permute(rest, root);
            case "keep-new-matches" -> keepNewMatches(rest, root);
            case "mapping-doc" -> {
                Docs.writeMappingDoc(loadMapping(root), root.resolve("MAPPING.md"));
                yield 0;
            }
            case "nonmatching-doc" -> { // nonmatching-doc <game.jar> <rebuiltDir>
                if (rest.length != 2) yield usage();
                if (!targetOk(Path.of(rest[0]), root)) yield 1;
                Docs.writeNonMatchingDoc(Verifier.run(Path.of(rest[0]), Path.of(rest[1]), optimizedNextTo(Path.of(rest[1])),
                        VARIANT_LABELS, loadMapping(root), root.resolve("mappings/nonmatching.tsv")), root.resolve("docs/NONMATCHING.md"),
                        root.resolve("src"));
                yield 0;
            }
            case "annotate-unmatched" -> { // annotate-unmatched <game.jar> <rebuiltDir> <srcDir>
                if (rest.length != 3) yield usage();
                if (!targetOk(Path.of(rest[0]), root)) yield 1;
                Report rep = Verifier.run(Path.of(rest[0]), Path.of(rest[1]), optimizedNextTo(Path.of(rest[1])),
                        VARIANT_LABELS, loadMapping(root), root.resolve("mappings/nonmatching.tsv"));
                Map<String, Map<String, String>> byClass = new java.util.HashMap<>();
                for (Report.Entry e : rep.entries()) {
                    if (e.status() == MethodResult.Status.MATCH || e.reason() == null) continue;
                    byClass.computeIfAbsent(e.owner(), k -> new java.util.HashMap<>()).put(e.name() + e.desc(), e.reason());
                }
                int n = 0;
                for (var e : byClass.entrySet()) {
                    Path f = Path.of(rest[2]).resolve(e.getKey() + ".java");
                    if (!Files.exists(f)) continue;
                    String a = Files.readString(f), b = MatchFix.annotateUnmatched(a, e.getKey(), e.getValue());
                    if (!a.equals(b)) {
                        Files.writeString(f, b);
                        n++;
                    }
                }
                System.out.println("annotate-unmatched: updated " + n + " files");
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

    // dump <game.jar> <rebuiltDir> <Class> <name+desc>: the method's normalized instructions,
    // original (left) and rebuild (right). For local debugging only: it prints constants.
    private static int dump(String[] args, Path root) throws Exception {
        if (args.length != 4) return usage();
        Mapping m = loadMapping(root);
        // the remapped copy contains game data, so it is deleted right away
        Path tmp = Files.createTempDirectory("dump");
        Path named = tmp.resolve("named.jar");
        org.objectweb.asm.tree.ClassNode o;
        try {
            JarRemapper.remap(Path.of(args[0]), m, named, true);
            o = Verifier.readJar(named).get(args[2]);
        } finally {
            Files.deleteIfExists(named);
            Files.deleteIfExists(tmp);
        }
        org.objectweb.asm.tree.ClassNode r = new org.objectweb.asm.tree.ClassNode();
        new org.objectweb.asm.ClassReader(Files.readAllBytes(Path.of(args[1]).resolve(args[2] + ".class"))).accept(r, 0);
        List<MethodComparator.Norm> a = null, b = null;
        for (var mn : o.methods) if ((mn.name + mn.desc).equals(args[3])) a = MethodComparator.normalize(mn);
        for (var mn : r.methods) if ((mn.name + mn.desc).equals(args[3])) b = MethodComparator.normalize(mn);
        if (a == null || b == null) { System.err.println("method not found"); return 1; }
        for (int i = 0; i < Math.max(a.size(), b.size()); i++) {
            String l = i < a.size() ? a.get(i).opcode() + " " + a.get(i).operands() : "";
            String rr = i < b.size() ? b.get(i).opcode() + " " + b.get(i).operands() : "";
            System.out.printf("%4d %s %-60s | %s%n", i, l.equals(rr) ? " " : "*", l.length() > 60 ? l.substring(0, 60) : l, rr);
        }
        return 0;
    }

    // matchfix <srcDir> [--try-all <rule>] [--original <jar>]: source rewrites that reproduce the original's layout
    private static int matchfix(String[] args, Path root) throws Exception {
        if (args.length < 1) return usage();
        String tryAll = null;
        Path originalJar = null;
        for (int i = 1; i < args.length; i++) {
            if (args[i].equals("--try-all") && i + 1 < args.length) tryAll = args[++i];
            else if (args[i].equals("--original") && i + 1 < args.length) originalJar = Path.of(args[++i]);
            else return usage();
        }
        try (var files = Files.walk(Path.of(args[0]))) {
            for (Path p : files.filter(f -> f.toString().endsWith(".java")).toList()) {
                String before = Files.readString(p);
                String after = MatchFix.stripKeeps(before);
                if (!after.equals(before)) Files.writeString(p, after);
            }
        }
        if (originalJar != null) {
            int n = 0;
            Map<String, org.objectweb.asm.tree.ClassNode> classes = Verifier.readJar(originalJar);
            try (var files = Files.walk(Path.of(args[0]))) {
                for (Path p : files.filter(f -> f.toString().endsWith(".java")).toList()) {
                    String cls = Path.of(args[0]).relativize(p).toString().replace(".java", "");
                    if (!classes.containsKey(cls)) continue;
                    String before = Files.readString(p);
                    String after = MatchFix.orderSwitchCases(before, classes.get(cls));
                    after = MatchFix.blankFinals(after, classes.get(cls));
                    if (!after.equals(before)) {
                        Files.writeString(p, after);
                        n++;
                    }
                }
            }
            System.out.println("matchfix: reordered switches in " + n + " files");
        }
        Mapping m = loadMapping(root);
        Map<String, java.util.Set<String>> rules = new java.util.HashMap<>();
        for (String rule : MatchFix.RULES) {
            if (rule.equals(tryAll)) {
                rules.put(rule, MatchFix.ALL);
                continue;
            }
            java.util.Set<String> keys = new java.util.HashSet<>();
            for (String key : JarRemapper.readThrowsList(root.resolve("mappings/matchfix-" + rule + ".txt"))) {
                int dot = key.indexOf('.'), paren = key.indexOf('(');
                String owner = key.substring(0, dot), name = key.substring(dot + 1, paren), desc = key.substring(paren);
                keys.add(m.mapClass(owner) + "." + m.mapMethod(owner, name, desc) + Mapping.mapMethodDesc(desc, m::mapClass));
            }
            rules.put(rule, keys);
        }
        Map<String, String> perms = new java.util.LinkedHashMap<>();
        for (var e : readPermutations(root).entrySet()) perms.put(readableKey(m, e.getKey()), e.getValue());
        System.out.println("matchfix: rewrote " + MatchFix.rewriteDir(Path.of(args[0]), rules, perms) + " files");
        return 0;
    }

    // keep-copies <in.jar> <out.jar>: mark copied values so the decompiler keeps the copies (see KeepCopies)
    // Methods listed (original names) in mappings/keepcopies-skip.txt are left alone: for those the
    // marked copies trip up the decompiler.
    private static int keepCopies(String[] args, Path root) throws Exception {
        if (args.length != 2) return usage();
        Map<String, org.objectweb.asm.tree.ClassNode> all = Verifier.readJar(Path.of(args[0]));
        Mapping m = loadMapping(root);
        java.util.Set<String> skip = new java.util.HashSet<>();
        for (String k : JarRemapper.readThrowsList(root.resolve("mappings/keepcopies-skip.txt"))) skip.add(readableKey(m, k));
        try (var out = new java.util.jar.JarOutputStream(Files.newOutputStream(Path.of(args[1])))) {
            for (var n : all.values()) {
                KeepCopies.apply(n, all, skip);
                var cw = new org.objectweb.asm.ClassWriter(org.objectweb.asm.ClassWriter.COMPUTE_MAXS);
                n.accept(cw);
                out.putNextEntry(new java.util.jar.JarEntry(n.name + ".class"));
                out.write(cw.toByteArray());
                out.closeEntry();
            }
        }
        return 0;
    }

    // proguard-keeps <game.jar> <out.pro>: ProGuard rules keeping exactly the original's classes
    // and members (readable names), so helpers that only the source has may be inlined away.
    private static int proguardKeeps(String[] args, Path root) throws Exception {
        if (args.length != 2) return usage();
        Mapping m = loadMapping(root);
        StringBuilder sb = new StringBuilder("# Generated by 'unleashed-tools proguard-keeps': keep exactly the members the original\n"
                + "# game has (readable names). Used by scripts/rebuild.sh for the ProGuard pass.\n");
        for (var n : Verifier.readJar(Path.of(args[0])).values()) {
            sb.append("-keep class ").append(m.mapClass(n.name).replace('/', '.')).append(" {\n");
            for (var f : n.fields) {
                sb.append("    ").append(org.objectweb.asm.Type.getType(Mapping.mapFieldDesc(f.desc, m::mapClass)).getClassName())
                        .append(' ').append(m.mapField(n.name, f.name, f.desc)).append(";\n");
            }
            for (var meth : n.methods) {
                if (meth.name.equals("<clinit>")) continue;
                var t = org.objectweb.asm.Type.getMethodType(Mapping.mapMethodDesc(meth.desc, m::mapClass));
                java.util.StringJoiner j = new java.util.StringJoiner(",");
                for (var a : t.getArgumentTypes()) j.add(a.getClassName());
                sb.append("    ");
                if (!meth.name.equals("<init>")) sb.append(t.getReturnType().getClassName()).append(' ');
                sb.append(meth.name.equals("<init>") ? "<init>" : m.mapMethod(n.name, meth.name, meth.desc)).append('(').append(j).append(");\n");
            }
            sb.append("}\n");
        }
        Files.writeString(Path.of(args[1]), sb.toString());
        return 0;
    }

    private static String readableKey(Mapping m, String key) {
        int dot = key.indexOf('.'), paren = key.indexOf('(');
        String owner = key.substring(0, dot), name = key.substring(dot + 1, paren), desc = key.substring(paren);
        return m.mapClass(owner) + "." + m.mapMethod(owner, name, desc) + Mapping.mapMethodDesc(desc, m::mapClass);
    }

    /** mappings/permuter.txt: "Class.name(desc) kind:n,kind:n" per line, original names. */
    static Map<String, String> readPermutations(Path root) throws java.io.IOException {
        Map<String, String> out = new java.util.LinkedHashMap<>();
        Path f = root.resolve("mappings/permuter.txt");
        if (!Files.exists(f)) return out;
        for (String line : Files.readAllLines(f)) {
            line = line.strip();
            if (line.isEmpty() || line.startsWith("#")) continue;
            String[] kv = line.split("\\s+");
            out.put(kv[0], kv.length > 1 ? kv[1] : "");
        }
        return out;
    }

    // permute <named.jar> <rebuiltDir> <srcDir> [--only Class.name(desc)] [--rounds N] [--max-sites N]:
    // search per-method source edits (see Permuter) that make mismatched methods match; saves hits
    // to mappings/permuter.txt and applies them to srcDir. named.jar = original remapped to readable names.
    private static int permute(String[] args, Path root) throws Exception {
        if (args.length < 3) return usage();
        String only = null;
        int rounds = 4, maxSites = 150;
        for (int i = 3; i < args.length; i++) {
            if (args[i].equals("--only") && i + 1 < args.length) only = args[++i];
            else if (args[i].equals("--rounds") && i + 1 < args.length) rounds = Integer.parseInt(args[++i]);
            else if (args[i].equals("--max-sites") && i + 1 < args.length) maxSites = Integer.parseInt(args[++i]);
            else return usage();
        }
        Path rebuiltDir = Path.of(args[1]), srcDir = Path.of(args[2]);
        Mapping m = loadMapping(root), inv = m.inverse();
        Path deps = root.resolve("tools/build/deps");
        String stubs = deps.resolve("cldcapi10.jar") + ":" + deps.resolve("midpapi20.jar");
        Path java8 = Path.of(System.getenv().getOrDefault("JAVA8_HOME", "/usr/lib/jvm/java-8-openjdk-amd64"));
        Map<String, org.objectweb.asm.tree.ClassNode> original = Verifier.readJar(Path.of(args[0]));
        Map<String, String> saved = readPermutations(root);
        java.util.Set<String> explained = new java.util.HashSet<>();
        Path tsv = root.resolve("mappings/nonmatching.tsv");
        if (Files.exists(tsv)) {
            for (String line : Files.readAllLines(tsv)) {
                String[] f = line.split("\t");
                if (line.startsWith("#") || f.length < 3) continue;
                explained.add(f[0] + "." + f[1] + f[2]);
            }
        }
        int found = 0, tried = 0;
        for (var on : original.values()) {
            Path srcFile = srcDir.resolve(on.name + ".java");
            Path classFile = rebuiltDir.resolve(on.name + ".class");
            if (!Files.exists(srcFile) || !Files.exists(classFile)) continue;
            var rn = new org.objectweb.asm.tree.ClassNode();
            new org.objectweb.asm.ClassReader(Files.readAllBytes(classFile)).accept(rn, 0);
            for (var om : on.methods) {
                if (om.instructions.size() == 0) continue;
                String key = on.name + "." + om.name + om.desc;
                if (only != null && !only.equals(key)) continue;
                if (explained.contains(readableKey(inv, key))) continue; // listed as unmatchable
                var rm = rn.methods.stream().filter(x -> x.name.equals(om.name) && x.desc.equals(om.desc)).findFirst();
                if (rm.isEmpty() || MethodComparator.normalize(om).equals(MethodComparator.normalize(rm.get()))) continue;
                tried++;
                String source = Files.readString(srcFile);
                System.out.println("permute: " + key);
                String seq;
                try {
                    seq = Permuter.search(source, on.name, om, rebuiltDir, stubs, java8, rounds, maxSites, System.out::println);
                } catch (Exception e) {
                    System.out.println("  error: " + e.getMessage());
                    continue;
                }
                if (seq == null || seq.isEmpty()) continue;
                String after = MatchFix.replayPermutations(source, on.name, Map.of(key, seq));
                Files.writeString(srcFile, after);
                saved.put(readableKey(inv, key), seq);
                found++;
                System.out.println("  MATCH with " + seq);
                StringBuilder sb = new StringBuilder("# Per-method source edits found by 'permute' (original names); replayed by matchfix.\n");
                for (var e : saved.entrySet()) sb.append(e.getKey()).append(' ').append(e.getValue()).append('\n');
                Files.writeString(root.resolve("mappings/permuter.txt"), sb.toString());
            }
        }
        System.out.println("permute: " + found + " of " + tried + " mismatched methods now match");
        return 0;
    }

    // keep-new-matches <before-report.json> <after-report.json> <list-file>: append methods that
    // match only in the "after" build to the list, as original names
    private static int keepNewMatches(String[] args, Path root) throws Exception {
        if (args.length != 3) return usage();
        java.util.Set<String> before = notMatched(Path.of(args[0])), after = notMatched(Path.of(args[1]));
        Mapping inv = loadMapping(root).inverse();
        java.util.Set<String> list = JarRemapper.readThrowsList(Path.of(args[2]));
        int added = 0;
        for (String k : before) {
            if (after.contains(k)) continue;
            int dot = k.indexOf('.'), paren = k.indexOf('(');
            String owner = k.substring(0, dot), name = k.substring(dot + 1, paren), desc = k.substring(paren);
            String orig = inv.mapClass(owner) + "." + inv.mapMethod(owner, name, desc) + Mapping.mapMethodDesc(desc, inv::mapClass);
            if (list.add(orig)) added++;
        }
        StringBuilder sb = new StringBuilder("# Methods (original names) that get this selective rewrite; see MatchFix.\n");
        for (String k : list) sb.append(k).append('\n');
        Files.writeString(Path.of(args[2]), sb.toString());
        System.out.println("keep-new-matches: " + added + " added, " + list.size() + " total");
        return 0;
    }

    private static java.util.Set<String> notMatched(Path reportJson) throws Exception {
        java.util.Set<String> out = new java.util.HashSet<>();
        java.util.regex.Matcher mm = java.util.regex.Pattern.compile(
                "\\{\"class\": \"([^\"]+)\", \"method\": \"([^\"]+)\", \"desc\": \"([^\"]+)\"")
                .matcher(Files.readString(reportJson));
        while (mm.find()) out.add(mm.group(1).replace('/', '.') + "." + mm.group(2) + mm.group(3));
        return out;
    }

    // progress <game.jar> <rebuiltClassesDir>: refresh the public progress page, badge, history and chart
    private static int progress(String[] args, Path root) throws Exception {
        if (args.length != 2) return usage();
        if (!targetOk(Path.of(args[0]), root)) return 1;
        Report r = Verifier.run(Path.of(args[0]), Path.of(args[1]), optimizedNextTo(Path.of(args[1])), VARIANT_LABELS, loadMapping(root),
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
        Report r = Verifier.run(Path.of(args[0]), Path.of(args[1]), optimizedNextTo(Path.of(args[1])), VARIANT_LABELS, loadMapping(root),
                root.resolve("mappings/nonmatching.tsv"));
        r.writeJson(root.resolve("build/report.json"));
        r.writeMarkdown(root.resolve("build/report.md"));
        r.writeBadgeJson(root.resolve("build/progress.json"));
        StringBuilder via = new StringBuilder();
        for (var b : r.matchedIn().entrySet()) via.append(via.length() == 0 ? "" : ", ").append(b.getValue()).append(" ").append(b.getKey());
        System.out.println(r.matched() + " of " + r.total() + " methods match (" + r.matchPercent() + "%"
                + (r.matchedIn().size() > 1 ? ": " + via : "") + "); "
                + r.unexplained().size() + " unexplained.");
        if (!r.classProblems().isEmpty()) {
            System.err.println("FAIL: class headers or fields differ from the original:");
            for (String pr : r.classProblems()) System.err.println("  " + pr);
            return 1;
        }
        List<Report.Entry> extras = r.entries().stream().filter(e -> e.status() == MethodResult.Status.EXTRA).toList();
        if (!extras.isEmpty()) {
            // code only the rebuild has can change behavior (e.g. a platform callback override)
            System.err.println("FAIL: " + extras.size() + " method(s) exist only in the rebuild and survive the optimizer:");
            for (Report.Entry e : extras) System.err.println("  " + e.owner() + "." + e.name() + e.desc() + " (" + e.detail() + ")");
            return 1;
        }
        return args.length == 3 && !r.unexplained().isEmpty() ? 1 : 0;
    }

    // slot-lint [--all]: numbered indexes into the slot arrays must be named or marked TODO-SLOT (see SlotLint)
    private static int slotLint(String[] args, Path root) throws Exception {
        boolean all = args.length == 1 && args[0].equals("--all");
        if (args.length > 1 || (args.length == 1 && !all)) return usage();
        SlotLint.Result r = SlotLint.run(root.resolve("src"), root.resolve("mappings/slot-arrays.txt"),
                root.resolve("mappings/slot-todo.txt"));
        int shown = 0;
        for (String pr : r.problems()) {
            if (!all && shown++ >= 40) {
                System.err.println("  ... " + (r.problems().size() - 40) + " more (slot-lint --all lists them)");
                break;
            }
            System.err.println(pr);
        }
        StringBuilder sb = new StringBuilder();
        for (var e : r.perFile().entrySet()) {
            if (e.getValue()[0] + e.getValue()[1] == 0) continue;
            sb.append(sb.length() == 0 ? "" : ", ").append(e.getKey()).append(" ").append(e.getValue()[0])
                    .append(" unnamed/").append(e.getValue()[1]).append(" TODO-SLOT");
        }
        if (r.problems().isEmpty()) {
            System.out.println("slot-lint: OK" + (sb.length() == 0 ? "" : " (" + sb + ")"));
            return 0;
        }
        System.err.println("slot-lint: FAIL, " + r.problems().size() + " problem(s)" + (sb.length() == 0 ? "" : " (" + sb + ")"));
        return 1;
    }

    // method-hashes <jar> <rebuiltDir> <out.tsv>: per-method bytecode fingerprints of the three
    // builds with each method's match status (see MethodHashes; scripts/check-bytecode.sh)
    private static int methodHashes(String[] args, Path root) throws Exception {
        if (args.length != 3) return usage();
        if (!targetOk(Path.of(args[0]), root)) return 1;
        Path rebuilt = Path.of(args[1]);
        List<Path> variants = optimizedNextTo(rebuilt);
        if (variants.contains(null)) {
            System.err.println("method-hashes: the optimized builds are missing or stale; run scripts/rebuild.sh");
            return 1;
        }
        Report r = Verifier.run(Path.of(args[0]), rebuilt, variants, VARIANT_LABELS, loadMapping(root),
                root.resolve("mappings/nonmatching.tsv"));
        List<String> lines = MethodHashes.lines(rebuilt, r);
        Path out = Path.of(args[2]);
        if (out.toAbsolutePath().getParent() != null) Files.createDirectories(out.toAbsolutePath().getParent());
        Files.write(out, lines);
        System.out.println("method-hashes: " + lines.stream().filter(l -> l.startsWith("M\t")).count() + " methods, "
                + r.matched() + " of " + r.total() + " matching; written to " + out);
        return 0;
    }

    /** ProGuard runs made by scripts/rebuild.sh, as sibling folders of build/rebuilt, and their labels. */
    static final List<String> VARIANTS = List.of("optimized", "optimized-1pass");
    static final List<String> VARIANT_LABELS = List.of("3-pass ProGuard replay", "1-pass ProGuard replay");

    /** The optimized builds next to the rebuild; one not made from the current rebuild is skipped. */
    private static List<Path> optimizedNextTo(Path rebuilt) throws java.io.IOException {
        List<Path> out = new java.util.ArrayList<>();
        String hash = null;
        for (String v : VARIANTS) {
            Path p = rebuilt.toAbsolutePath().normalize().resolveSibling(v);
            if (!Files.isDirectory(p)) {
                out.add(null);
                continue;
            }
            if (hash == null) hash = Verifier.treeHash(rebuilt);
            Path stamp = p.resolve(".made-from");
            if (!Files.exists(stamp) || !Files.readString(stamp).strip().equals(hash)) {
                System.err.println("note: ignoring " + p + ": it was not made from the current rebuild (run scripts/rebuild.sh)");
                out.add(null);
            } else {
                out.add(p);
            }
        }
        return out;
    }

    private static int usage() {
        System.err.println(String.join("\n",
                "usage: unleashed-tools <command> ...",
                "  check-target <jar>                         is this the supported retail build?",
                "  guard [<jar>]                              no game files committed (with the jar: none copied in)",
                "  verify <jar> <rebuiltDir> [--require-explained]   compare the rebuild with the original",
                "  slot-lint [--all]                          numbered slots in src/ named or marked TODO-SLOT (CONTRIBUTING.md)",
                "  method-hashes <jar> <rebuiltDir> <out.tsv>  per-method bytecode fingerprints (scripts/check-bytecode.sh)",
                "  progress <jar> <rebuiltDir>                update docs/PROGRESS.md and the chart",
                "  nonmatching-doc <jar> <rebuiltDir>         write docs/NONMATCHING.md",
                "  annotate-unmatched <jar> <rebuiltDir> <srcDir>   add ORIGINAL BEHAVIOR comments",
                "  mapping-doc | platform-doc <rebuiltDir>    write MAPPING.md / docs/PLATFORM.md",
                "  dump <jar> <rebuiltDir> <Class> <name+desc>   side-by-side normalized method (local use only)",
                "  remap <jar> <out.jar> [--split-locals]     rename the original's classes and members",
                "  proguard-keeps <jar> <out.pro> | tree-hash <dir>   used by scripts/rebuild.sh",
                "  keep-copies <in> <out> | tidy <srcDir> | restore-methods <backup> <src> <before.json> <after.json>",
                "  matchfix <srcDir> [--try-all <rule>] [--original <jar>] | keep-new-matches <before.json> <after.json> <list>",
                "  permute <named.jar> <rebuiltDir> <srcDir> [--only key] [--rounds N] [--max-sites N]"));
        return 2;
    }

    private static int checkTarget(String[] args, Path root) throws Exception {
        if (args.length != 1) return usage();
        if (!targetOk(Path.of(args[0]), root)) return 1;
        System.out.println("OK: this is the targeted build.");
        return 0;
    }

    // guard [<game.jar>]: no game files tracked; with the jar, also no tracked file equal to one of its files
    private static int guard(String[] args, Path root) throws Exception {
        if (args.length > 1) return usage();
        Process p = new ProcessBuilder("git", "ls-files").directory(root.toAbsolutePath().toFile()).redirectErrorStream(true).start();
        List<String> tracked;
        try (BufferedReader r = new BufferedReader(new InputStreamReader(p.getInputStream(), StandardCharsets.UTF_8))) {
            tracked = r.lines().toList();
        }
        if (p.waitFor() != 0) {
            System.err.println("git ls-files failed");
            return 1;
        }
        List<String> bad = new java.util.ArrayList<>(AssetGuard.findForbidden(tracked));
        if (args.length == 1) {
            for (String c : AssetGuard.findCopiesOfGameFiles(Path.of(args[0]), root, tracked)) if (!bad.contains(c)) bad.add(c);
        }
        if (bad.isEmpty()) {
            System.out.println("OK: no game files tracked.");
            return 0;
        }
        System.err.println("Game files must not be committed:");
        bad.forEach(b -> System.err.println("  " + b));
        return 1;
    }
}
