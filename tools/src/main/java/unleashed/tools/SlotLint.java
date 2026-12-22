package unleashed.tools;

import com.github.javaparser.JavaParser;
import com.github.javaparser.ParseResult;
import com.github.javaparser.ParserConfiguration;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.expr.ArrayAccessExpr;
import com.github.javaparser.ast.expr.EnclosedExpr;
import com.github.javaparser.ast.expr.Expression;
import com.github.javaparser.ast.expr.FieldAccessExpr;
import com.github.javaparser.ast.expr.IntegerLiteralExpr;
import com.github.javaparser.ast.expr.NameExpr;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Stream;

/**
 * Lint for named array slots (CONTRIBUTING.md, "Naming array slots"): a numeric literal index
 * into an array named in {@code mappings/slot-arrays.txt} (any field, local or parameter of that
 * name, at any depth of a multi-dimensional access) is allowed only on a line carrying
 * {@code TODO-SLOT} whose slot ({@code File.java, array, index}) is listed in
 * {@code mappings/slot-todo.txt}. A listed slot that no marked line uses is stale and fails too.
 * Comments and Javadoc are not code, so numbers written there are not checked.
 */
public final class SlotLint {
    private SlotLint() {}

    /** A literal-index access: file name, line, array name, index, and whether the line is marked. */
    public record Site(String file, int line, String array, long index, boolean marked) {
        String slot() {
            return file + "\t" + array + "\t" + index;
        }
    }

    public record Result(List<String> problems, Map<String, int[]> perFile) {}

    /** Literal-index accesses into {@code arrays} in one source file. */
    static List<Site> sites(String fileName, String source, Set<String> arrays) {
        JavaParser parser = new JavaParser(new ParserConfiguration().setLanguageLevel(ParserConfiguration.LanguageLevel.JAVA_8));
        ParseResult<CompilationUnit> r = parser.parse(source);
        if (!r.isSuccessful() || r.getResult().isEmpty()) {
            throw new IllegalArgumentException(fileName + ": does not parse: " + r.getProblems());
        }
        String[] lines = source.split("\n", -1);
        List<Site> out = new ArrayList<>();
        for (ArrayAccessExpr a : r.getResult().get().findAll(ArrayAccessExpr.class)) {
            Expression idx = unwrap(a.getIndex());
            if (!(idx instanceof IntegerLiteralExpr lit)) continue;
            String name = rootName(a);
            if (name == null || !arrays.contains(name)) continue;
            int line = lit.getBegin().orElseThrow().line;
            boolean marked = lines[line - 1].contains("TODO-SLOT");
            out.add(new Site(fileName, line, name, lit.asNumber().longValue(), marked));
        }
        out.sort(java.util.Comparator.comparingInt(Site::line));
        return out;
    }

    private static Expression unwrap(Expression e) {
        while (e instanceof EnclosedExpr en) e = en.getInner();
        return e;
    }

    /** Simple name of the array an access (possibly nested: a[i][2]) reads from, or null. */
    static String rootName(ArrayAccessExpr a) {
        Expression e = unwrap(a.getName());
        while (e instanceof ArrayAccessExpr inner) e = unwrap(inner.getName());
        if (e instanceof NameExpr n) return n.getNameAsString();
        if (e instanceof FieldAccessExpr f) return f.getNameAsString();
        return null;
    }

    /** Names listed one per line (blank lines and # comments ignored). */
    static Set<String> readArrays(Path file) throws IOException {
        Set<String> out = new LinkedHashSet<>();
        for (String l : Files.readAllLines(file)) {
            l = l.strip();
            if (!l.isEmpty() && !l.startsWith("#")) out.add(l);
        }
        return out;
    }

    /** Slots "File.java TAB array TAB index" from the allowlist (the 4th column is the note). */
    static List<String> readAllowlist(Path file, List<String> problems) throws IOException {
        List<String> out = new ArrayList<>();
        int n = 0;
        for (String l : Files.readAllLines(file)) {
            n++;
            if (l.isBlank() || l.startsWith("#")) continue;
            String[] f = l.split("\t");
            if (f.length < 4 || f[3].isBlank() || !f[2].strip().matches("-?\\d+")) {
                problems.add(file.getFileName() + ":" + n + ": expected File.java<TAB>array<TAB>index<TAB>what is known");
                continue;
            }
            String slot = f[0].strip() + "\t" + f[1].strip() + "\t" + Long.parseLong(f[2].strip());
            if (out.contains(slot)) problems.add(file.getFileName() + ":" + n + ": duplicate entry");
            out.add(slot);
        }
        return out;
    }

    public static Result run(Path srcDir, Path arraysFile, Path allowlistFile) throws IOException {
        Set<String> arrays = readArrays(arraysFile);
        List<String> problems = new ArrayList<>();
        List<String> allowed = readAllowlist(allowlistFile, problems);
        Set<String> used = new LinkedHashSet<>();
        Map<String, int[]> perFile = new TreeMap<>();
        List<Path> files;
        try (Stream<Path> s = Files.walk(srcDir)) {
            files = s.filter(p -> p.toString().endsWith(".java")).sorted().toList();
        }
        for (Path p : files) {
            String name = srcDir.relativize(p).toString().replace('\\', '/');
            int[] counts = perFile.computeIfAbsent(name, k -> new int[2]);
            for (Site s : sites(name, Files.readString(p), arrays)) {
                if (s.marked() && allowed.contains(s.slot())) {
                    used.add(s.slot());
                    counts[1]++;
                    continue;
                }
                counts[0]++;
                problems.add(name + ":" + s.line() + ": " + s.array() + "[" + s.index() + "] "
                        + (s.marked() ? "is marked TODO-SLOT but not listed in " + allowlistFile.getFileName()
                                : "is a numbered slot: name it, or mark it TODO-SLOT and list it"));
            }
        }
        for (String a : allowed) {
            if (!used.contains(a)) problems.add(allowlistFile.getFileName() + ": stale entry (no TODO-SLOT line uses it): " + a.replace('\t', ' '));
        }
        return new Result(problems, perFile);
    }
}
