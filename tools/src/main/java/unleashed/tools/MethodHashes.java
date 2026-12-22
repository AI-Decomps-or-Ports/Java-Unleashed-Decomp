package unleashed.tools;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Stream;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.LookupSwitchInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TableSwitchInsnNode;
import org.objectweb.asm.tree.TryCatchBlockNode;
import org.objectweb.asm.util.Textifier;
import org.objectweb.asm.util.TraceMethodVisitor;

/**
 * Per-method bytecode fingerprints of the three builds (build/rebuilt, build/optimized,
 * build/optimized-1pass), with each method's match status. Used to prove that a change which
 * should only touch names and comments (e.g. naming array slots) left every method's
 * instructions exactly as they were.
 *
 * <p>A method's fingerprint is the SHA-1 of its access flags, throws clause, instructions and
 * exception handlers as ASM reads them. Line numbers, frames, local-variable tables and labels
 * nothing jumps to are left out (comments and line breaks move them). ASM reads {@code ldc} and
 * {@code ldc_w} alike, so a constant-pool index growing past 255 does not count as a change;
 * the verifier makes the same choice.
 *
 * <p>Output lines (tab-separated, sorted): {@code M class name+desc status javac 3pass 1pass}
 * for methods ("-" where a build lacks the method), {@code C build class} for each build's class
 * set, and {@code F build class name desc access value} for the fields of the two ProGuard builds
 * (javac's build may gain named constants, which the ProGuard runs remove, so its fields are
 * not listed). Contains names and hashes only, never game data.
 */
public final class MethodHashes {
    private MethodHashes() {}

    static final List<String> BUILDS = List.of("rebuilt", "optimized", "optimized-1pass");

    /** The fingerprint lines for the builds next to {@code rebuilt}, with statuses from {@code report}. */
    public static List<String> lines(Path rebuilt, Report report) throws IOException {
        Map<String, String> status = new TreeMap<>();
        for (Report.Entry e : report.entries()) {
            String s = switch (e.status()) {
                case MATCH -> "match:" + Report.buildOf(e).replace(' ', '-');
                default -> e.status().name().toLowerCase();
            };
            status.put(e.owner() + "\t" + e.name() + e.desc(), s);
        }
        List<Map<String, String>> hashes = new ArrayList<>();
        Set<String> out = new java.util.TreeSet<>();
        for (int b = 0; b < BUILDS.size(); b++) {
            Path dir = rebuilt.toAbsolutePath().normalize().resolveSibling(BUILDS.get(b));
            Map<String, String> h = new TreeMap<>();
            if (Files.isDirectory(dir)) {
                for (ClassNode c : readDir(dir)) {
                    out.add("C\t" + BUILDS.get(b) + "\t" + c.name);
                    for (MethodNode m : c.methods) h.put(c.name + "\t" + m.name + m.desc, hash(m));
                    if (b > 0) {
                        for (FieldNode f : c.fields) {
                            out.add("F\t" + BUILDS.get(b) + "\t" + c.name + "\t" + f.name + "\t" + f.desc + "\t" + f.access
                                    + "\t" + (f.value == null ? "-" : f.value.getClass().getSimpleName() + ":" + f.value));
                        }
                    }
                }
            }
            hashes.add(h);
        }
        Set<String> keys = new java.util.TreeSet<>(status.keySet());
        for (Map<String, String> h : hashes) keys.addAll(h.keySet());
        for (String k : keys) {
            StringBuilder sb = new StringBuilder("M\t").append(k).append('\t').append(status.getOrDefault(k, "not-in-report"));
            for (Map<String, String> h : hashes) sb.append('\t').append(h.getOrDefault(k, "-"));
            out.add(sb.toString());
        }
        return new ArrayList<>(out);
    }

    /** SHA-1 of the method's flags, throws clause, instructions and handlers (see class comment). */
    static String hash(MethodNode m) {
        Set<LabelNode> used = new HashSet<>();
        for (AbstractInsnNode i : m.instructions) {
            if (i instanceof JumpInsnNode j) used.add(j.label);
            else if (i instanceof TableSwitchInsnNode t) {
                used.add(t.dflt);
                used.addAll(t.labels);
            } else if (i instanceof LookupSwitchInsnNode l) {
                used.add(l.dflt);
                used.addAll(l.labels);
            }
        }
        for (TryCatchBlockNode t : m.tryCatchBlocks) {
            used.add(t.start);
            used.add(t.end);
            used.add(t.handler);
        }
        Textifier text = new Textifier();
        TraceMethodVisitor tv = new TraceMethodVisitor(text);
        for (AbstractInsnNode i : m.instructions) {
            int type = i.getType();
            if (type == AbstractInsnNode.LINE || type == AbstractInsnNode.FRAME) continue;
            if (type == AbstractInsnNode.LABEL && !used.contains(i)) continue;
            i.accept(tv);
        }
        for (TryCatchBlockNode t : m.tryCatchBlocks) t.accept(tv);
        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);
        pw.println(m.access + " " + m.exceptions);
        text.print(pw);
        pw.flush();
        try {
            StringBuilder sb = new StringBuilder();
            for (byte x : MessageDigest.getInstance("SHA-1").digest(sw.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8))) {
                sb.append(String.format("%02x", x));
            }
            return sb.toString();
        } catch (java.security.NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    private static List<ClassNode> readDir(Path dir) throws IOException {
        List<ClassNode> out = new ArrayList<>();
        try (Stream<Path> files = Files.walk(dir)) {
            for (Path p : files.filter(f -> f.toString().endsWith(".class")).sorted().toList()) {
                ClassNode n = new ClassNode();
                new ClassReader(Files.readAllBytes(p)).accept(n, ClassReader.SKIP_FRAMES);
                out.add(n);
            }
        }
        return out;
    }
}
