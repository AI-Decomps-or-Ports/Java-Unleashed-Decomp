package unleashed.tools;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.stream.Stream;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.tree.ClassNode;

/** Compares the rebuilt (readable) classes against the original game, method by method. */
public final class Verifier {
    private Verifier() {}

    public static Report run(Path originalJar, Path rebuiltClassesDir, Mapping mapping, Path nonMatchingTsv)
            throws IOException {
        return run(originalJar, rebuiltClassesDir, null, mapping, nonMatchingTsv);
    }

    /**
     * Like {@link #run(Path, Path, Mapping, Path)}; a method that differs in the plain javac build
     * but matches in {@code optimizedClassesDir} (the same build after the ProGuard pass, may be
     * null) counts as matched.
     */
    public static Report run(Path originalJar, Path rebuiltClassesDir, Path optimizedClassesDir, Mapping mapping,
            Path nonMatchingTsv) throws IOException {
        return optimizedClassesDir == null
                ? run(originalJar, rebuiltClassesDir, List.of(), List.of(), mapping, nonMatchingTsv)
                : run(originalJar, rebuiltClassesDir, List.of(optimizedClassesDir), List.of("the ProGuard pass"), mapping, nonMatchingTsv);
    }

    /**
     * Like {@link #run(Path, Path, Mapping, Path)}; a method that differs in the plain javac build
     * but matches in one of the {@code variants} (the same build after a ProGuard run, labelled
     * by {@code labels}) counts as matched, with detail "matches after " + its label.
     */
    public static Report run(Path originalJar, Path rebuiltClassesDir, List<Path> variants, List<String> labels,
            Mapping mapping, Path nonMatchingTsv) throws IOException {
        Map<String, ClassNode> original = readJar(originalJar);
        List<MethodResult> results = compareAll(original, rebuiltClassesDir, mapping);
        List<Map<String, MethodResult>> opts = new ArrayList<>();
        List<String> optLabels = new ArrayList<>();
        for (int vi = 0; vi < variants.size(); vi++) {
            Path v = variants.get(vi);
            if (v == null || !Files.isDirectory(v)) continue;
            optLabels.add(labels.get(vi));
            Map<String, MethodResult> opt = new java.util.HashMap<>();
            for (MethodResult r : compareAll(original, v, mapping)) opt.put(r.owner() + "." + r.name() + r.desc(), r);
            opts.add(opt);
        }
        if (!opts.isEmpty()) {
            // a helper only the source has, which the optimizer inlined away, is not an extra method
            results.removeIf(r -> r.status() == MethodResult.Status.EXTRA
                    && opts.stream().anyMatch(o -> !o.containsKey(r.owner() + "." + r.name() + r.desc())));
            for (int i = 0; i < results.size(); i++) {
                MethodResult r = results.get(i);
                if (r.status() == MethodResult.Status.MATCH) continue;
                for (int k = 0; k < opts.size(); k++) {
                    MethodResult o = opts.get(k).get(r.owner() + "." + r.name() + r.desc());
                    if (o != null && o.status() == MethodResult.Status.MATCH) {
                        results.set(i, new MethodResult(r.owner(), r.name(), r.desc(), MethodResult.Status.MATCH, "matches after " + optLabels.get(k)));
                        break;
                    }
                }
            }
        }
        Map<String, String> reasons = readReasons(nonMatchingTsv);
            List<Report.Entry> entries = new ArrayList<>();
            for (MethodResult r : results) {
                String owner = mapping.mapClass(r.owner());
                String name = mapping.mapMethod(r.owner(), r.name(), r.desc());
                String desc = Mapping.mapMethodDesc(r.desc(), mapping::mapClass);
                String reason = null;
                if (r.status() != MethodResult.Status.MATCH) {
                    reason = reasons.get(r.owner() + "\t" + r.name() + "\t" + r.desc()); // original names
                    if (reason == null) reason = reasons.get(owner + "\t" + name + "\t" + desc); // readable names
                }
                entries.add(new Report.Entry(owner, name, desc, r.status(), r.detail(), reason));
            }
            return new Report(entries);
    }

    /**
     * Fingerprint of a folder of class files (paths and contents). scripts/rebuild.sh writes the
     * rebuild's fingerprint into optimized/.made-from, so a stale optimized build is ignored.
     */
    public static String treeHash(Path dir) throws IOException {
        try {
            java.security.MessageDigest md = java.security.MessageDigest.getInstance("SHA-1");
            List<Path> files;
            try (Stream<Path> s = Files.walk(dir)) {
                files = s.filter(p -> p.toString().endsWith(".class")).sorted().toList();
            }
            for (Path p : files) {
                md.update(dir.relativize(p).toString().replace('\\', '/').getBytes(java.nio.charset.StandardCharsets.UTF_8));
                md.update((byte) 0);
                md.update(Files.readAllBytes(p));
            }
            StringBuilder sb = new StringBuilder();
            for (byte b : md.digest()) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (java.security.NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    /** Detail of a method that matches only after the ProGuard pass. */
    public static final String OPTIMIZED = "matches after the ProGuard pass";

    /** True for the detail of a method that matched only in an optimized build. */
    public static boolean afterOptimizer(String detail) {
        return detail != null && detail.startsWith("matches after ");
    }

    private static List<MethodResult> compareAll(Map<String, ClassNode> original, Path classesDir, Mapping mapping)
            throws IOException {
        Path back = Files.createTempDirectory("unleashed-verify");
        try {
            JarRemapper.remapDir(classesDir, mapping.inverse(), back);
            Map<String, ClassNode> rebuilt = readDir(back);
            List<MethodResult> results = new ArrayList<>();
            for (ClassNode o : original.values()) {
                ClassNode r = rebuilt.remove(o.name);
                results.addAll(r == null ? MethodComparator.compareMissingClass(o) : MethodComparator.compare(o, r));
            }
            for (ClassNode extra : rebuilt.values()) {
                for (var m : extra.methods) {
                    results.add(new MethodResult(extra.name, m.name, m.desc, MethodResult.Status.EXTRA, "class not in original"));
                }
            }
            return results;
        } finally {
            try (Stream<Path> s = Files.walk(back)) {
                s.sorted(java.util.Comparator.reverseOrder()).forEach(p -> p.toFile().delete());
            }
        }
    }

    private static Map<String, String> readReasons(Path tsv) throws IOException {
        Map<String, String> reasons = new HashMap<>();
        if (tsv == null || !Files.exists(tsv)) return reasons;
        for (String line : Files.readAllLines(tsv)) {
            if (line.isBlank() || line.startsWith("#")) continue;
            String[] f = line.split("\t", 4);
            if (f.length < 4 || f[3].isBlank()) continue;
            reasons.put(f[0].replace('.', '/') + "\t" + f[1] + "\t" + f[2], f[3].strip());
        }
        return reasons;
    }

    static Map<String, ClassNode> readJar(Path jar) throws IOException {
        Map<String, ClassNode> out = new LinkedHashMap<>();
        try (JarFile jf = new JarFile(jar.toFile())) {
            for (JarEntry e : java.util.Collections.list(jf.entries())) {
                if (!e.getName().endsWith(".class")) continue;
                try (InputStream in = jf.getInputStream(e)) {
                    ClassNode n = node(in.readAllBytes());
                    out.put(n.name, n);
                }
            }
        }
        return out;
    }

    private static Map<String, ClassNode> readDir(Path dir) throws IOException {
        Map<String, ClassNode> out = new LinkedHashMap<>();
        try (Stream<Path> files = Files.walk(dir)) {
            for (Path p : files.filter(f -> f.toString().endsWith(".class")).sorted().toList()) {
                ClassNode n = node(Files.readAllBytes(p));
                out.put(n.name, n);
            }
        }
        return out;
    }

    private static ClassNode node(byte[] bytes) {
        ClassNode n = new ClassNode();
        new ClassReader(bytes).accept(n, ClassReader.SKIP_FRAMES);
        return n;
    }
}
