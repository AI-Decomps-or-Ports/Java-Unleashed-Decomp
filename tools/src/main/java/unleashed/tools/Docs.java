package unleashed.tools;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;

/** Generated contributor docs: MAPPING.md (name map) and docs/PLATFORM.md (J2ME API use). */
public final class Docs {
    private Docs() {}

    public static void writeMappingDoc(Mapping m, Path out) throws IOException {
        UnaryOperator<String> toReadable = m::mapClass;
        StringBuilder sb = new StringBuilder("# Name mapping\n\n")
                .append("Generated from `mappings/names.txt` by `unleashed-tools mapping-doc`. Do not edit by hand.\n\n")
                .append("Original names are the obfuscated names in the retail game; use them to find the same code\n")
                .append("in the original `.class` files.\n\n## Classes\n\n| Original | Clean name |\n| --- | --- |\n");
        for (var c : m.classEntries()) {
            sb.append("| `").append(c.original()).append("` | `").append(c.readable().replace('/', '.')).append("` |\n");
        }
        Map<String, List<String>> fieldRows = new TreeMap<>();
        for (var f : m.fieldEntries()) {
            fieldRows.computeIfAbsent(f.originalOwner(), k -> new ArrayList<>()).add("| `" + f.originalName() + "` | `"
                    + f.readableName() + "` | `" + javaType(Type.getType(Mapping.mapFieldDesc(f.originalDesc(), toReadable)))
                    + "` |");
        }
        Map<String, List<String>> methodRows = new TreeMap<>();
        for (var e : m.methodEntries()) {
            Type t = Type.getMethodType(Mapping.mapMethodDesc(e.originalDesc(), toReadable));
            List<String> args = new ArrayList<>();
            for (Type a : t.getArgumentTypes()) args.add(javaType(a));
            methodRows.computeIfAbsent(e.originalOwner(), k -> new ArrayList<>()).add("| `" + e.originalName() + "` | `"
                    + e.readableName() + "` | `(" + String.join(", ", args) + ") " + javaType(t.getReturnType()) + "` |");
        }
        Set<String> owners = new LinkedHashSet<>();
        for (var c : m.classEntries()) owners.add(c.original());
        owners.addAll(fieldRows.keySet());
        owners.addAll(methodRows.keySet());
        for (String o : owners) {
            List<String> fs = fieldRows.getOrDefault(o, List.of()), ms = methodRows.getOrDefault(o, List.of());
            if (fs.isEmpty() && ms.isEmpty()) continue;
            sb.append("\n## `").append(m.mapClass(o).replace('/', '.')).append("` (original `").append(o).append("`)\n");
            if (!fs.isEmpty()) {
                sb.append("\n### Fields\n\n| Original | Clean name | Type |\n| --- | --- | --- |\n");
                fs.forEach(r -> sb.append(r).append('\n'));
            }
            if (!ms.isEmpty()) {
                sb.append("\n### Methods\n\n| Original | Clean name | Signature |\n| --- | --- | --- |\n");
                ms.forEach(r -> sb.append(r).append('\n'));
            }
        }
        Files.createDirectories(out.toAbsolutePath().getParent());
        Files.writeString(out, sb.toString());
    }

    public static void writePlatformDoc(Path classesDir, Path out) throws IOException {
        Map<String, Map<String, Set<String>>> byClass = new TreeMap<>();
        Map<String, String> platformSuper = new TreeMap<>();
        List<Path> files;
        try (Stream<Path> s = Files.walk(classesDir)) {
            files = s.filter(p -> p.toString().endsWith(".class")).sorted().toList();
        }
        for (Path p : files) {
            ClassNode c = new ClassNode();
            new ClassReader(Files.readAllBytes(p)).accept(c, ClassReader.SKIP_FRAMES);
            String cls = c.name.replace('/', '.');
            if (isPlatform(c.superName)) platformSuper.put(cls, shortName(c.superName));
            for (MethodNode m : c.methods) {
                Set<String> apis = new java.util.TreeSet<>();
                for (AbstractInsnNode i : m.instructions) {
                    if (i instanceof MethodInsnNode mi && isPlatform(mi.owner)) apis.add(shortName(mi.owner) + "." + mi.name);
                    else if (i instanceof FieldInsnNode fi && isPlatform(fi.owner)) apis.add(shortName(fi.owner) + "." + fi.name);
                    else if (i instanceof TypeInsnNode ti && isPlatform(ti.desc)) apis.add(shortName(ti.desc));
                }
                if (!apis.isEmpty()) byClass.computeIfAbsent(cls, k -> new TreeMap<>()).put(m.name, apis);
            }
        }
        StringBuilder sb = new StringBuilder("# J2ME platform surface\n\n")
                .append("Generated from the rebuilt classes by `unleashed-tools platform-doc`. Do not edit by hand.\n\n")
                .append("This decompilation keeps the original structure so it can be verified against the retail\n")
                .append("game, so J2ME (`javax.microedition`) calls stay where Gameloft put them. To port the game,\n")
                .append("reimplement the calls listed here. Everything else is plain Java game logic.\n");
        if (!platformSuper.isEmpty()) {
            sb.append("\n## Classes that extend J2ME classes\n\n| Class | Extends |\n| --- | --- |\n");
            platformSuper.forEach((k, v) -> sb.append("| `").append(k).append("` | `").append(v).append("` |\n"));
        }
        for (var e : byClass.entrySet()) {
            int calls = e.getValue().values().stream().mapToInt(Set::size).sum();
            sb.append("\n## `").append(e.getKey()).append("`\n\n").append(e.getValue().size()).append(" methods, ")
                    .append(calls).append(" J2ME API uses.\n\n| Method | J2ME APIs used |\n| --- | --- |\n");
            for (var m : e.getValue().entrySet()) {
                List<String> apis = new ArrayList<>();
                for (String a : m.getValue()) apis.add("`" + a + "`");
                sb.append("| `").append(m.getKey()).append("` | ").append(String.join(", ", apis)).append(" |\n");
            }
        }
        Files.createDirectories(out.toAbsolutePath().getParent());
        Files.writeString(out, sb.toString());
    }

    private static boolean isPlatform(String internalName) {
        return internalName != null && internalName.replaceFirst("^\\[*L?", "").startsWith("javax/microedition/");
    }

    private static String shortName(String internalName) {
        return internalName.replaceFirst("^\\[*L?", "").replace(";", "").replace("javax/microedition/", "").replace('/', '.');
    }

    private static String javaType(Type t) {
        return t.getSort() == Type.ARRAY ? javaType(t.getElementType()) + "[]".repeat(t.getDimensions()) : t.getClassName();
    }

    /**
     * docs/NONMATCHING.md: every method that is not byte-identical to the original yet, with the
     * reason when one is known. For porters: these are the places to double-check.
     */
    public static void writeNonMatchingDoc(Report report, Path out) throws IOException {
        writeNonMatchingDoc(report, out, null);
    }

    /** As above; with {@code srcDir}, also lists matched methods that rely on a MATCHING AID helper. */
    public static void writeNonMatchingDoc(Report report, Path out, Path srcDir) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append("# Methods that don't match the original yet\n\n")
          .append("Generated by `unleashed-tools nonmatching-doc`. Do not edit by hand.\n\n")
          .append("Every method not listed here has the same instructions as the retail game (straight from javac,\n")
          .append("or after one of the ProGuard replays in scripts/rebuild.sh; see \"How correctness is checked\" in\n")
          .append("the README for exactly what is compared). The ones below compile and run, but their\n")
          .append("bytecode differs. Where a reason is given, the difference is known to come from Gameloft's\n")
          .append("tools, not from the source; the source is still not proven exact. \"Not solved yet\" means\n")
          .append("nobody has found the matching source yet. If your port behaves differently from the original,\n")
          .append("look at these methods first.\n\n")
          .append(report.matched()).append(" of ").append(report.total()).append(" methods match; ")
          .append(report.total() - report.matched()).append(" are listed here.\n\n")
          .append("| Class | Method | Why it differs | First difference |\n| --- | --- | --- | --- |\n");
        for (Report.Entry e : report.entries()) {
            if (e.status() == MethodResult.Status.MATCH || e.status() == MethodResult.Status.EXTRA) continue;
            sb.append("| `").append(e.owner()).append("` | `").append(e.name()).append(e.desc()).append("` | ")
              .append(e.reason() == null ? "not solved yet" : e.reason().replace("|", "\\|")).append(" | ")
              .append(e.detail() == null ? "" : e.detail().replace("|", "\\|")).append(" |\n");
        }
        if (srcDir != null) {
            java.util.Set<String> originals = new java.util.HashSet<>();
            for (Report.Entry e : report.entries()) originals.add(e.owner() + "." + e.name());
            java.util.Map<String, java.util.List<String>> aids = matchingAids(srcDir, originals);
            StringBuilder fm = new StringBuilder();
            for (Report.Entry e : report.entries()) {
                if (e.status() != MethodResult.Status.MATCH) continue;
                java.util.List<String> used = aids.get(e.owner() + "." + e.name());
                if (used == null || used.isEmpty()) continue;
                fm.append("| `").append(e.owner()).append("` | `").append(e.name()).append(e.desc()).append("` | ");
                for (int i = 0; i < used.size(); i++) fm.append(i == 0 ? "" : ", ").append('`').append(used.get(i)).append('`');
                fm.append(" |\n");
            }
            if (fm.length() > 0) {
                sb.append("\n## Matched with a matching aid (\"fake matches\")\n\n")
                  .append("These methods match, but only because the source calls a small helper marked\n")
                  .append("`MATCHING AID (not original code)`: a method that does nothing (or returns a constant) and\n")
                  .append("exists only so our ProGuard replay keeps the same leftovers Gameloft's optimizer kept.\n")
                  .append("Behavior is unaffected and the optimizer removes the call, but Gameloft's source almost\n")
                  .append("certainly looked different at these spots.\n\n")
                  .append("| Class | Method | Matching aid |\n| --- | --- | --- |\n").append(fm);
            }
        }
        Files.writeString(out, sb.toString());
    }

    /**
     * "Class.method" -> the MATCHING AID helpers it calls, directly or through source-only helpers
     * of its class (not through the original's own methods, which stay separate methods).
     */
    private static java.util.Map<String, java.util.List<String>> matchingAids(Path srcDir, java.util.Set<String> originals)
            throws IOException {
        java.util.Map<String, java.util.List<String>> out = new java.util.HashMap<>();
        com.github.javaparser.ParserConfiguration cfg = new com.github.javaparser.ParserConfiguration()
                .setLanguageLevel(com.github.javaparser.ParserConfiguration.LanguageLevel.JAVA_8);
        java.util.List<Path> files;
        try (java.util.stream.Stream<Path> s = Files.walk(srcDir)) {
            files = s.filter(p -> p.toString().endsWith(".java")).sorted().toList();
        }
        for (Path f : files) {
            var cu = new com.github.javaparser.JavaParser(cfg).parse(Files.readString(f)).getResult().orElse(null);
            if (cu == null) continue;
            for (var type : cu.findAll(com.github.javaparser.ast.body.ClassOrInterfaceDeclaration.class)) {
                java.util.Map<String, java.util.Set<String>> calls = new java.util.HashMap<>();
                java.util.Set<String> aid = new java.util.TreeSet<>();
                for (var m : type.getMethods()) {
                    var set = calls.computeIfAbsent(m.getNameAsString(), k -> new java.util.HashSet<>());
                    for (var c : m.findAll(com.github.javaparser.ast.expr.MethodCallExpr.class)) set.add(c.getNameAsString());
                    if (m.getComment().map(c -> c.getContent().contains("MATCHING AID")).orElse(false)) aid.add(m.getNameAsString());
                }
                if (aid.isEmpty()) continue;
                for (String m : calls.keySet()) {
                    java.util.Set<String> seen = new java.util.HashSet<>(), found = new java.util.TreeSet<>();
                    java.util.ArrayDeque<String> todo = new java.util.ArrayDeque<>(calls.get(m));
                    while (!todo.isEmpty()) {
                        String c = todo.pop();
                        if (!seen.add(c)) continue;
                        if (aid.contains(c)) found.add(c);
                        else if (calls.containsKey(c) && !originals.contains(type.getNameAsString() + "." + c)) todo.addAll(calls.get(c));
                    }
                    if (!found.isEmpty() && !aid.contains(m)) out.put(type.getNameAsString() + "." + m, new java.util.ArrayList<>(found));
                }
            }
        }
        return out;
    }
}
