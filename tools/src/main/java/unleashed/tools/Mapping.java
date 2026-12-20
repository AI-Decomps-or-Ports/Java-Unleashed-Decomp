package unleashed.tools;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.function.UnaryOperator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.objectweb.asm.Type;

/**
 * Name mapping between the game's original (obfuscated) names and readable names.
 *
 * <p>The file uses ProGuard's mapping.txt syntax, written readable -> original.
 * {@link #parse} returns the forward direction (original -> readable), used to turn the
 * original JAR into readable code; {@link #inverse} goes readable -> original, used to compare
 * the rebuilt code against the original. Internal names use slashes (game/Player).
 */
public final class Mapping {
    record ClassEntry(String original, String readable) {}
    record MemberEntry(String originalOwner, String originalName, String originalDesc, String readableName) {}

    private static final Pattern CLASS_LINE = Pattern.compile("^(\\S+) -> (\\S+):$");
    private static final Pattern FIELD_LINE = Pattern.compile("^\\s+(\\S+) (\\S+) -> (\\S+)$");
    private static final Pattern METHOD_LINE =
            Pattern.compile("^\\s+(?:\\d+:\\d+:)?(\\S+) (\\S+)\\(([^)]*)\\) -> (\\S+)$");

    // Entries are stored in original terms, in file order.
    private final List<ClassEntry> classes;
    private final List<MemberEntry> fields;
    private final List<MemberEntry> methods;
    private final boolean inverted;

    private final Map<String, String> classMap = new HashMap<>();
    private final Map<String, String> fieldMap = new HashMap<>();
    private final Map<String, String> methodMap = new HashMap<>();

    private Mapping(List<ClassEntry> classes, List<MemberEntry> fields, List<MemberEntry> methods, boolean inverted) {
        this.classes = List.copyOf(classes);
        this.fields = List.copyOf(fields);
        this.methods = List.copyOf(methods);
        this.inverted = inverted;
        Map<String, String> origToReadable = new HashMap<>();
        for (ClassEntry c : classes) origToReadable.put(c.original(), c.readable());
        UnaryOperator<String> toReadable = n -> origToReadable.getOrDefault(n, n);
        for (ClassEntry c : classes) {
            if (inverted) classMap.put(c.readable(), c.original());
            else classMap.put(c.original(), c.readable());
        }
        for (MemberEntry f : fields) fieldMap.put(memberKey(f, toReadable, false), inverted ? f.originalName() : f.readableName());
        for (MemberEntry m : methods) methodMap.put(memberKey(m, toReadable, true), inverted ? m.originalName() : m.readableName());
    }

    private String memberKey(MemberEntry e, UnaryOperator<String> toReadable, boolean method) {
        if (!inverted) return key(e.originalOwner(), e.originalName(), e.originalDesc());
        String desc = method ? mapMethodDesc(e.originalDesc(), toReadable) : mapFieldDesc(e.originalDesc(), toReadable);
        return key(toReadable.apply(e.originalOwner()), e.readableName(), desc);
    }

    private static String key(String owner, String name, String desc) {
        return owner + "." + name + ":" + desc;
    }

    List<ClassEntry> classEntries() {
        return classes;
    }

    List<MemberEntry> fieldEntries() {
        return fields;
    }

    List<MemberEntry> methodEntries() {
        return methods;
    }

    /** Original class name -> readable name, for every mapped class. */
    String readableClass(String original) {
        for (ClassEntry c : classes) if (c.original().equals(original)) return c.readable();
        return original;
    }

    public static Mapping empty() {
        return new Mapping(List.of(), List.of(), List.of(), false);
    }

    public Mapping inverse() {
        return new Mapping(classes, fields, methods, !inverted);
    }

    public String mapClass(String internalName) {
        return classMap.getOrDefault(internalName, internalName);
    }

    public String mapField(String ownerInternal, String name, String desc) {
        return fieldMap.getOrDefault(key(ownerInternal, name, desc), name);
    }

    public String mapMethod(String ownerInternal, String name, String desc) {
        return methodMap.getOrDefault(key(ownerInternal, name, desc), name);
    }

    // ---- parsing ----

    public static Mapping parse(Path file) throws IOException, MappingException {
        List<String> lines = Files.readAllLines(file);
        // Pass 1: classes, so member types can be translated to original names.
        List<ClassEntry> classes = new ArrayList<>();
        Map<String, String> readableToOrig = new HashMap<>();
        Map<String, String> origToReadable = new HashMap<>();
        for (int i = 0; i < lines.size(); i++) {
            Matcher m = CLASS_LINE.matcher(lines.get(i));
            if (!m.matches()) continue;
            String readable = m.group(1).replace('.', '/');
            String original = m.group(2).replace('.', '/');
            if (readable.startsWith("java/") || readable.startsWith("javax/")) {
                throw new MappingException("line " + (i + 1) + ": readable name " + m.group(1)
                        + " clashes with a Java/J2ME platform class");
            }
            String prev = readableToOrig.putIfAbsent(readable, original);
            if (prev != null) {
                throw new MappingException("line " + (i + 1) + ": " + prev.replace('/', '.') + " and "
                        + original.replace('/', '.') + " are both named " + m.group(1));
            }
            if (origToReadable.putIfAbsent(original, readable) != null) {
                throw new MappingException("line " + (i + 1) + ": class " + m.group(2) + " is mapped twice");
            }
            classes.add(new ClassEntry(original, readable));
        }
        UnaryOperator<String> toOriginal = n -> readableToOrig.getOrDefault(n, n);

        // Pass 2: members.
        List<MemberEntry> fields = new ArrayList<>();
        List<MemberEntry> methods = new ArrayList<>();
        Map<String, String> seen = new HashMap<>();
        Map<String, String> seenOriginal = new HashMap<>();
        String owner = null;
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            if (line.isBlank() || line.stripLeading().startsWith("#")) continue;
            Matcher c = CLASS_LINE.matcher(line);
            if (c.matches()) {
                owner = c.group(2).replace('.', '/');
                continue;
            }
            Matcher mm = METHOD_LINE.matcher(line);
            Matcher fm = FIELD_LINE.matcher(line);
            if (owner != null && mm.matches()) {
                String desc = methodDescriptor(mm.group(1), mm.group(3), toOriginal);
                checkUnique(seen, "method " + owner + "." + mm.group(2) + desc, i);
                checkOriginalUnique(seenOriginal, "method " + owner + "." + mm.group(4) + desc, mm.group(2), i);
                methods.add(new MemberEntry(owner, mm.group(4), desc, mm.group(2)));
            } else if (owner != null && fm.matches()) {
                String desc = toOriginal(typeDescriptor(fm.group(1)), toOriginal);
                checkUnique(seen, "field " + owner + "." + fm.group(2) + desc, i);
                checkOriginalUnique(seenOriginal, "field " + owner + "." + fm.group(3) + desc, fm.group(2), i);
                fields.add(new MemberEntry(owner, fm.group(3), desc, fm.group(2)));
            } else {
                throw new MappingException("line " + (i + 1) + ": cannot read '" + line.strip() + "'");
            }
        }
        return new Mapping(classes, fields, methods, false);
    }

    private static void checkUnique(Map<String, String> seen, String readableKey, int line) throws MappingException {
        if (seen.putIfAbsent(readableKey, "") != null) {
            throw new MappingException("line " + (line + 1) + ": duplicate readable name for " + readableKey);
        }
    }

    private static void checkOriginalUnique(Map<String, String> seen, String originalKey, String readable, int line)
            throws MappingException {
        String prev = seen.putIfAbsent(originalKey, readable);
        if (prev != null) {
            throw new MappingException("line " + (line + 1) + ": " + originalKey + " is named both " + prev + " and " + readable);
        }
    }

    // ---- writing ----

    public void write(Path file) throws IOException {
        Map<String, String> origToReadable = new HashMap<>();
        for (ClassEntry c : classes) origToReadable.put(c.original(), c.readable());
        UnaryOperator<String> toReadable = n -> origToReadable.getOrDefault(n, n);
        Map<String, List<String>> membersByOwner = new TreeMap<>();
        for (MemberEntry f : fields) {
            membersByOwner.computeIfAbsent(f.originalOwner(), k -> new ArrayList<>()).add("    "
                    + javaType(Type.getType(mapFieldDesc(f.originalDesc(), toReadable))) + " "
                    + f.readableName() + " -> " + f.originalName());
        }
        for (MemberEntry m : methods) {
            Type t = Type.getMethodType(mapMethodDesc(m.originalDesc(), toReadable));
            List<String> args = new ArrayList<>();
            for (Type a : t.getArgumentTypes()) args.add(javaType(a));
            membersByOwner.computeIfAbsent(m.originalOwner(), k -> new ArrayList<>()).add("    "
                    + javaType(t.getReturnType()) + " " + m.readableName() + "(" + String.join(",", args) + ") -> "
                    + m.originalName());
        }
        StringBuilder sb = new StringBuilder();
        List<String> owners = new ArrayList<>();
        for (ClassEntry c : classes) owners.add(c.original());
        for (String o : membersByOwner.keySet()) if (!owners.contains(o)) owners.add(o);
        for (String o : owners) {
            sb.append(toReadable.apply(o).replace('/', '.')).append(" -> ").append(o.replace('/', '.')).append(":\n");
            for (String line : membersByOwner.getOrDefault(o, List.of())) sb.append(line).append('\n');
        }
        Files.writeString(file, sb.toString());
    }

    // ---- type helpers ----

    static String typeDescriptor(String javaType) throws MappingException {
        int dims = 0;
        String base = javaType;
        while (base.endsWith("[]")) {
            dims++;
            base = base.substring(0, base.length() - 2);
        }
        String d = switch (base) {
            case "void" -> "V";
            case "boolean" -> "Z";
            case "byte" -> "B";
            case "char" -> "C";
            case "short" -> "S";
            case "int" -> "I";
            case "long" -> "J";
            case "float" -> "F";
            case "double" -> "D";
            default -> {
                if (base.isEmpty()) throw new MappingException("empty type");
                yield "L" + base.replace('.', '/') + ";";
            }
        };
        return "[".repeat(dims) + d;
    }

    private static String methodDescriptor(String ret, String args, UnaryOperator<String> toOriginal)
            throws MappingException {
        StringBuilder sb = new StringBuilder("(");
        if (!args.isBlank()) for (String a : args.split(",")) sb.append(typeDescriptor(a.strip()));
        sb.append(")").append(typeDescriptor(ret));
        return mapMethodDesc(sb.toString(), toOriginal);
    }

    private static String toOriginal(String fieldDesc, UnaryOperator<String> toOriginal) {
        return mapFieldDesc(fieldDesc, toOriginal);
    }

    static String mapFieldDesc(String desc, UnaryOperator<String> classMap) {
        return mapType(Type.getType(desc), classMap).getDescriptor();
    }

    static String mapMethodDesc(String desc, UnaryOperator<String> classMap) {
        Type t = Type.getMethodType(desc);
        Type[] args = t.getArgumentTypes();
        for (int i = 0; i < args.length; i++) args[i] = mapType(args[i], classMap);
        return Type.getMethodDescriptor(mapType(t.getReturnType(), classMap), args);
    }

    private static Type mapType(Type t, UnaryOperator<String> classMap) {
        return switch (t.getSort()) {
            case Type.OBJECT -> Type.getObjectType(classMap.apply(t.getInternalName()));
            case Type.ARRAY -> Type.getType("[".repeat(t.getDimensions())
                    + mapType(t.getElementType(), classMap).getDescriptor());
            default -> t;
        };
    }

    private static String javaType(Type t) {
        return switch (t.getSort()) {
            case Type.ARRAY -> javaType(t.getElementType()) + "[]".repeat(t.getDimensions());
            case Type.OBJECT -> t.getClassName();
            default -> t.getClassName();
        };
    }

    // ---- equality (by content, independent of direction-specific lookup tables) ----

    @Override
    public boolean equals(Object o) {
        return o instanceof Mapping m && inverted == m.inverted && classes.equals(m.classes)
                && new java.util.HashSet<>(fields).equals(new java.util.HashSet<>(m.fields))
                && new java.util.HashSet<>(methods).equals(new java.util.HashSet<>(m.methods));
    }

    @Override
    public int hashCode() {
        return Objects.hash(inverted, classes, new java.util.HashSet<>(fields), new java.util.HashSet<>(methods));
    }
}
