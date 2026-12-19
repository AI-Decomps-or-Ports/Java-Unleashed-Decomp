package unleashed.tools;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.jar.Attributes;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.JarOutputStream;
import java.util.jar.Manifest;
import java.util.stream.Stream;
import org.objectweb.asm.Attribute;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.ClassNode;

/**
 * Renames classes, fields and methods in a JAR or a directory of classes using a {@link Mapping}.
 *
 * <p>Member references are resolved through the class hierarchy, so a reference like
 * {@code Player.health} renames correctly even when {@code health} is declared in {@code Player}'s
 * superclass. Non-standard attributes (such as CLDC {@code StackMap}) are dropped, because they
 * hold raw constant-pool indexes that are invalid after renaming.
 */
public final class JarRemapper {
    private JarRemapper() {}

    /**
     * Extra transforms for decompiling. {@code splitLocals} runs {@link LocalSplitter}.
     * {@code addThrows} lists methods, as original {@code owner.name+desc}, that get
     * {@code throws Exception}: the obfuscator stripped their throws clauses, which Java source
     * needs. Neither changes what {@link MethodComparator} checks.
     */
    public record Options(boolean splitLocals, java.util.Set<String> addThrows) {
        static final Options NONE = new Options(false, java.util.Set.of());
    }

    public static java.util.Set<String> readThrowsList(Path file) throws IOException {
        java.util.Set<String> out = new java.util.LinkedHashSet<>();
        if (file == null || !Files.exists(file)) return out;
        for (String line : Files.readAllLines(file)) {
            String l = line.strip();
            if (!l.isEmpty() && !l.startsWith("#")) out.add(l);
        }
        return out;
    }

    public static void remap(Path inJar, Mapping mapping, Path outJar) throws IOException {
        remap(inJar, mapping, outJar, Options.NONE);
    }

    public static void remap(Path inJar, Mapping mapping, Path outJar, boolean splitLocals) throws IOException {
        remap(inJar, mapping, outJar, new Options(splitLocals, java.util.Set.of()));
    }

    public static void remap(Path inJar, Mapping mapping, Path outJar, Options options) throws IOException {
        Map<String, byte[]> classes = new LinkedHashMap<>();
        Map<String, byte[]> others = new LinkedHashMap<>();
        Manifest manifest;
        try (JarFile jf = new JarFile(inJar.toFile())) {
            manifest = jf.getManifest();
            for (JarEntry e : java.util.Collections.list(jf.entries())) {
                if (e.isDirectory() || e.getName().equalsIgnoreCase("META-INF/MANIFEST.MF")) continue;
                try (InputStream in = jf.getInputStream(e)) {
                    (e.getName().endsWith(".class") ? classes : others).put(e.getName(), in.readAllBytes());
                }
            }
        }
        Map<String, byte[]> renamed = remapAll(classes.values(), mapping, options);
        if (manifest != null) remapManifest(manifest, mapping);
        try (OutputStream os = Files.newOutputStream(outJar);
                JarOutputStream jo = manifest != null ? new JarOutputStream(os, manifest) : new JarOutputStream(os)) {
            for (var e : renamed.entrySet()) put(jo, e.getKey() + ".class", e.getValue());
            for (var e : others.entrySet()) put(jo, e.getKey(), e.getValue());
        }
    }

    public static void remapDir(Path classesDir, Mapping mapping, Path outDir) throws IOException {
        List<byte[]> classes = new ArrayList<>();
        try (Stream<Path> files = Files.walk(classesDir)) {
            for (Path p : files.filter(f -> f.toString().endsWith(".class")).toList()) classes.add(Files.readAllBytes(p));
        }
        for (var e : remapAll(classes, mapping, Options.NONE).entrySet()) {
            Path target = outDir.resolve(e.getKey() + ".class");
            Files.createDirectories(target.getParent());
            Files.write(target, e.getValue());
        }
    }

    private static void put(JarOutputStream jo, String name, byte[] data) throws IOException {
        jo.putNextEntry(new JarEntry(name));
        jo.write(data);
        jo.closeEntry();
    }

    private static Map<String, byte[]> remapAll(Iterable<byte[]> classes, Mapping mapping, Options options) {
        Map<String, List<String>> parents = new HashMap<>();
        Map<String, Map<String, Integer>> methods = new HashMap<>();
        Map<String, java.util.Set<String>> fields = new HashMap<>();
        for (byte[] b : classes) {
            ClassNode n = new ClassNode();
            new ClassReader(b).accept(n, ClassReader.SKIP_CODE);
            List<String> ps = new ArrayList<>();
            if (n.superName != null) ps.add(n.superName);
            ps.addAll(n.interfaces);
            parents.put(n.name, ps);
            Map<String, Integer> ms = new HashMap<>();
            for (var m : n.methods) ms.put(m.name + m.desc, m.access);
            methods.put(n.name, ms);
            java.util.Set<String> fs = new java.util.HashSet<>();
            for (var f : n.fields) fs.add(f.name + ":" + f.desc);
            fields.put(n.name, fs);
        }
        Remapper remapper = new HierarchyRemapper(mapping, parents, methods, fields);
        Map<String, byte[]> out = new LinkedHashMap<>();
        for (byte[] b : classes) {
            ClassReader cr = new ClassReader(b);
            ClassNode original = new ClassNode();
            cr.accept(original, 0);
            java.util.Set<String> throwing = new java.util.HashSet<>();
            for (var m : original.methods) {
                if (options.addThrows().contains(original.name + "." + m.name + m.desc)) {
                    throwing.add(remapper.mapMethodName(original.name, m.name, m.desc) + remapper.mapMethodDesc(m.desc));
                }
            }
            ClassNode node = new ClassNode();
            cr.accept(new ClassRemapper(new DropNonStandardAttributes(node), remapper), 0);
            for (var m : node.methods) {
                if (throwing.contains(m.name + m.desc) && !m.exceptions.contains("java/lang/Exception")) {
                    m.exceptions.add("java/lang/Exception");
                }
            }
            if (options.splitLocals()) LocalSplitter.split(node);
            ClassWriter cw = new ClassWriter(options.splitLocals() ? ClassWriter.COMPUTE_MAXS : 0);
            node.accept(cw);
            out.put(node.name, cw.toByteArray());
        }
        return out;
    }

    private static void remapManifest(Manifest manifest, Mapping mapping) {
        Attributes attrs = manifest.getMainAttributes();
        for (Object key : new ArrayList<>(attrs.keySet())) {
            String k = key.toString();
            if (!k.matches("MIDlet-\\d+")) continue;
            String[] parts = attrs.getValue(k).split(",", -1);
            if (parts.length != 3) continue;
            String cls = parts[2].strip().replace('.', '/');
            parts[2] = " " + mapping.mapClass(cls).replace('/', '.');
            attrs.putValue(k, String.join(",", parts));
        }
    }

    /**
     * Resolves each member reference to the class that declares it, then uses that class's
     * mapping. A method that overrides a mapped parent method takes the parent's name; private
     * and static methods never inherit a name from a parent.
     */
    static final class HierarchyRemapper extends Remapper {
        private final Mapping mapping;
        private final Map<String, List<String>> parents;
        private final Map<String, Map<String, Integer>> methods;
        private final Map<String, java.util.Set<String>> fields;

        HierarchyRemapper(Mapping mapping, Map<String, List<String>> parents,
                Map<String, Map<String, Integer>> methods, Map<String, java.util.Set<String>> fields) {
            this.mapping = mapping;
            this.parents = parents;
            this.methods = methods;
            this.fields = fields;
        }

        @Override
        public String map(String internalName) {
            return mapping.mapClass(internalName);
        }

        @Override
        public String mapFieldName(String owner, String name, String desc) {
            String decl = firstDeclaring(owner, c -> fields.getOrDefault(c, java.util.Set.of()).contains(name + ":" + desc));
            return decl == null ? name : mapping.mapField(decl, name, desc);
        }

        @Override
        public String mapMethodName(String owner, String name, String desc) {
            if (name.startsWith("<")) return name;
            String key = name + desc;
            String decl = firstDeclaring(owner, c -> methods.getOrDefault(c, Map.of()).containsKey(key));
            while (decl != null) {
                String r = mapping.mapMethod(decl, name, desc);
                if (!r.equals(name)) return r;
                if (!overridable(methods.get(decl).get(key))) return name;
                // Look for the parent method this one overrides.
                String next = null;
                for (String p : parents.getOrDefault(decl, List.of())) {
                    next = firstDeclaring(p, c -> methods.getOrDefault(c, Map.of()).containsKey(key));
                    if (next != null && overridable(methods.get(next).get(key))) break;
                    next = null;
                }
                decl = next;
            }
            return name;
        }

        private static boolean overridable(int access) {
            return (access & (Opcodes.ACC_PRIVATE | Opcodes.ACC_STATIC)) == 0;
        }

        private String firstDeclaring(String start, java.util.function.Predicate<String> declares) {
            List<String> queue = new ArrayList<>(List.of(start));
            for (int i = 0; i < queue.size(); i++) {
                String c = queue.get(i);
                if (declares.test(c)) return c;
                for (String p : parents.getOrDefault(c, List.of())) if (!queue.contains(p)) queue.add(p);
            }
            return null;
        }
    }

    private static final class DropNonStandardAttributes extends ClassVisitor {
        DropNonStandardAttributes(ClassVisitor next) {
            super(Opcodes.ASM9, next);
        }

        @Override
        public void visitAttribute(Attribute attribute) {}

        @Override
        public MethodVisitor visitMethod(int access, String name, String desc, String sig, String[] exceptions) {
            return new MethodVisitor(Opcodes.ASM9, super.visitMethod(access, name, desc, sig, exceptions)) {
                @Override
                public void visitAttribute(Attribute attribute) {}
            };
        }
    }
}
