package unleashed.tools;

import com.github.javaparser.JavaParser;
import com.github.javaparser.ParserConfiguration;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.NodeList;
import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.github.javaparser.ast.body.ConstructorDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.expr.BinaryExpr;
import com.github.javaparser.ast.expr.Expression;
import com.github.javaparser.ast.expr.NameExpr;
import com.github.javaparser.ast.stmt.BlockStmt;
import com.github.javaparser.ast.stmt.IfStmt;
import com.github.javaparser.ast.stmt.ReturnStmt;
import com.github.javaparser.ast.stmt.Statement;
import com.github.javaparser.ast.stmt.ThrowStmt;
import com.github.javaparser.ast.type.ClassOrInterfaceType;
import com.github.javaparser.printer.lexicalpreservation.LexicalPreservingPrinter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.SimpleRemapper;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodNode;

/**
 * Searches for small, behaviour-preserving source edits that make a method compile to the
 * original's bytecode. Edits are applied one at a time and identified as "kind:ordinal" (the
 * ordinal counts candidate sites of that kind in the method as it is at that point), so a saved
 * sequence replays deterministically on freshly decompiled source.
 *
 * <p>Edit kinds: swap (if/else with negated condition and swapped branches), invert
 * ({@code if (c) return x; rest} into {@code if (!c) { rest } else return x;}), flip
 * (mirror a comparison: {@code a < b} into {@code b > a}).
 */
public final class Permuter {
    private Permuter() {}

    static final List<String> KINDS = List.of("swap", "invert", "guard", "tryret", "widen", "compoundall", "compound", "arraycasts", "brk", "nest", "flip");

    static ParserConfiguration cfg() {
        return new ParserConfiguration().setLanguageLevel(ParserConfiguration.LanguageLevel.JAVA_8);
    }

    // ---- edits ----

    /** Number of candidate sites of {@code kind} in {@code m}. */
    static int count(MethodDeclaration m, String kind) {
        return sites(m, kind).size();
    }

    private static List<? extends com.github.javaparser.ast.Node> sites(MethodDeclaration m, String kind) {
        return switch (kind) {
            case "swap" -> m.findAll(IfStmt.class, s -> s.getElseStmt().isPresent());
            case "invert" -> m.findAll(IfStmt.class, Permuter::invertible);
            case "flip" -> m.findAll(BinaryExpr.class, b -> mirror(b.getOperator()) != null);
            case "compound" -> m.findAll(com.github.javaparser.ast.expr.AssignExpr.class, Permuter::compoundable);
            case "compoundall" -> m.findAll(com.github.javaparser.ast.expr.AssignExpr.class, Permuter::compoundable).isEmpty()
                    ? List.of() : List.of(m);
            case "nest" -> m.findAll(com.github.javaparser.ast.stmt.ExpressionStmt.class, st -> nestTarget(st) != null);
            case "brk" -> m.findAll(com.github.javaparser.ast.stmt.SwitchEntry.class, Permuter::fallsIntoBreak);
            case "arraycasts" -> m.findAll(com.github.javaparser.ast.expr.CastExpr.class, c -> c.getType().isArrayType()
                    && !(c.getExpression() instanceof com.github.javaparser.ast.expr.CastExpr)).isEmpty() ? List.of() : List.of(m);
            case "widen" -> m.findAll(com.github.javaparser.ast.body.VariableDeclarator.class, v ->
                    v.getParentNode().orElse(null) instanceof com.github.javaparser.ast.expr.VariableDeclarationExpr
                            && v.getType().isPrimitiveType()
                            && List.of("byte", "short", "char").contains(v.getType().asString()));
            case "tryret" -> {
                if (!m.getType().isVoidType() || m.getBody().isEmpty()) yield List.of();
                var st = m.getBody().get().getStatements();
                yield !st.isEmpty() && st.getLast().get() instanceof com.github.javaparser.ast.stmt.TryStmt t
                        && (t.getTryBlock().isEmpty() || !(t.getTryBlock().getStatements().getLast().get() instanceof ReturnStmt))
                        ? List.of(t) : List.<com.github.javaparser.ast.stmt.TryStmt>of();
            }
            case "guard" -> {
                if (!m.getType().isVoidType() || m.getBody().isEmpty()) yield List.of();
                var st = m.getBody().get().getStatements();
                yield !st.isEmpty() && st.getLast().get() instanceof IfStmt s && s.getElseStmt().isEmpty()
                        ? List.of(s) : List.<IfStmt>of();
            }
            default -> List.of();
        };
    }

    /**
     * For "x = v;" followed by a statement that uses the local v, the first such use (which
     * "nest" replaces by "(x = v)"), else null.
     */
    private static Expression nestTarget(com.github.javaparser.ast.stmt.ExpressionStmt st) {
        if (!(st.getExpression() instanceof com.github.javaparser.ast.expr.AssignExpr a)
                || a.getOperator() != com.github.javaparser.ast.expr.AssignExpr.Operator.ASSIGN
                || !(a.getValue() instanceof NameExpr || a.getValue() instanceof com.github.javaparser.ast.expr.LiteralExpr)) return null;
        Expression v = a.getValue();
        if (!(st.getParentNode().orElse(null) instanceof com.github.javaparser.ast.nodeTypes.NodeWithStatements<?> parent)) return null;
        var list = parent.getStatements();
        int i = list.indexOf(st);
        if (i < 0 || i + 1 >= list.size()) return null;
        Statement next = list.get(i + 1);
        if (!(next instanceof com.github.javaparser.ast.stmt.ExpressionStmt || next instanceof ReturnStmt
                || next instanceof IfStmt || next instanceof com.github.javaparser.ast.stmt.SwitchStmt)) return null;
        var head = next instanceof IfStmt is ? is.getCondition() : next instanceof com.github.javaparser.ast.stmt.SwitchStmt sw
                ? sw.getSelector() : next;
        return (Expression) head.findFirst(Expression.class, n -> n.getClass() == v.getClass() && n.toString().equals(v.toString())
                && !(n.getParentNode().orElse(null) instanceof com.github.javaparser.ast.expr.AssignExpr pa && pa.getTarget() == n))
                .orElse(null);
    }

    private static boolean fallsIntoBreak(com.github.javaparser.ast.stmt.SwitchEntry e) {
        if (e.getStatements().isEmpty()) return false;
        Statement last = e.getStatements().getLast().get();
        if (last instanceof ReturnStmt || last instanceof ThrowStmt || last instanceof com.github.javaparser.ast.stmt.BreakStmt
                || last instanceof com.github.javaparser.ast.stmt.ContinueStmt) return false;
        if (!(e.getParentNode().orElse(null) instanceof com.github.javaparser.ast.stmt.SwitchStmt sw)) return false;
        int i = sw.getEntries().indexOf(e);
        if (i + 1 >= sw.getEntries().size()) return false;
        var next = sw.getEntries().get(i + 1).getStatements();
        return next.size() == 1 && next.get(0) instanceof com.github.javaparser.ast.stmt.BreakStmt b && b.getLabel().isEmpty();
    }

    private static boolean compoundable(com.github.javaparser.ast.expr.AssignExpr a) {
        if (a.getOperator() != com.github.javaparser.ast.expr.AssignExpr.Operator.ASSIGN) return false;
        if (!(a.getTarget() instanceof com.github.javaparser.ast.expr.FieldAccessExpr
                || a.getTarget() instanceof com.github.javaparser.ast.expr.ArrayAccessExpr)) return false;
        return a.getValue() instanceof BinaryExpr b && compoundOp(b.getOperator()) != null
                && b.getLeft().toString().equals(a.getTarget().toString());
    }

    private static com.github.javaparser.ast.expr.AssignExpr.Operator compoundOp(BinaryExpr.Operator op) {
        return switch (op) {
            case PLUS -> com.github.javaparser.ast.expr.AssignExpr.Operator.PLUS;
            case MINUS -> com.github.javaparser.ast.expr.AssignExpr.Operator.MINUS;
            case MULTIPLY -> com.github.javaparser.ast.expr.AssignExpr.Operator.MULTIPLY;
            case DIVIDE -> com.github.javaparser.ast.expr.AssignExpr.Operator.DIVIDE;
            case REMAINDER -> com.github.javaparser.ast.expr.AssignExpr.Operator.REMAINDER;
            case BINARY_AND -> com.github.javaparser.ast.expr.AssignExpr.Operator.BINARY_AND;
            case BINARY_OR -> com.github.javaparser.ast.expr.AssignExpr.Operator.BINARY_OR;
            case XOR -> com.github.javaparser.ast.expr.AssignExpr.Operator.XOR;
            case LEFT_SHIFT -> com.github.javaparser.ast.expr.AssignExpr.Operator.LEFT_SHIFT;
            case SIGNED_RIGHT_SHIFT -> com.github.javaparser.ast.expr.AssignExpr.Operator.SIGNED_RIGHT_SHIFT;
            case UNSIGNED_RIGHT_SHIFT -> com.github.javaparser.ast.expr.AssignExpr.Operator.UNSIGNED_RIGHT_SHIFT;
            default -> null;
        };
    }

    private static void compound(com.github.javaparser.ast.expr.AssignExpr a) {
        BinaryExpr b = (BinaryExpr) a.getValue();
        a.setOperator(compoundOp(b.getOperator()));
        a.setValue(b.getRight().clone());
    }

    private static boolean invertible(IfStmt s) {
        if (s.getElseStmt().isPresent() || !(s.getParentNode().orElse(null) instanceof BlockStmt b)) return false;
        Statement then = s.getThenStmt();
        Statement last = then instanceof BlockStmt tb && !tb.getStatements().isEmpty() ? tb.getStatements().getLast().get() : then;
        if (!(last instanceof ReturnStmt || last instanceof ThrowStmt)) return false;
        return b.getStatements().indexOf(s) < b.getStatements().size() - 1;
    }

    private static BinaryExpr.Operator mirror(BinaryExpr.Operator op) {
        return switch (op) {
            case LESS -> BinaryExpr.Operator.GREATER;
            case GREATER -> BinaryExpr.Operator.LESS;
            case LESS_EQUALS -> BinaryExpr.Operator.GREATER_EQUALS;
            case GREATER_EQUALS -> BinaryExpr.Operator.LESS_EQUALS;
            case EQUALS -> BinaryExpr.Operator.EQUALS;
            case NOT_EQUALS -> BinaryExpr.Operator.NOT_EQUALS;
            default -> null;
        };
    }

    /** Applies one edit to {@code m}; false if the site no longer exists. */
    static boolean apply(MethodDeclaration m, String kind, int ordinal) {
        var list = sites(m, kind);
        if (ordinal >= list.size()) return false;
        var node = list.get(ordinal);
        switch (kind) {
            case "swap" -> {
                IfStmt s = (IfStmt) node;
                s.replace(new IfStmt(MatchFix.negate(s.getCondition()), s.getElseStmt().get().clone(), s.getThenStmt().clone()));
            }
            case "invert" -> {
                IfStmt s = (IfStmt) node;
                BlockStmt b = (BlockStmt) s.getParentNode().get();
                NodeList<Statement> st = b.getStatements();
                int i = st.indexOf(s);
                NodeList<Statement> rest = new NodeList<>();
                while (st.size() > i + 1) rest.add(st.remove(i + 1).clone());
                st.set(i, new IfStmt(MatchFix.negate(s.getCondition()), new BlockStmt(rest), s.getThenStmt().clone()));
            }
            case "compound" -> compound((com.github.javaparser.ast.expr.AssignExpr) node);
            case "compoundall" -> m.findAll(com.github.javaparser.ast.expr.AssignExpr.class, Permuter::compoundable)
                    .forEach(Permuter::compound);
            case "nest" -> {
                var st = (com.github.javaparser.ast.stmt.ExpressionStmt) node;
                var use = nestTarget(st);
                var assign = st.getExpression().asAssignExpr();
                var parentNode = use.getParentNode().orElse(null);
                boolean bare = parentNode instanceof com.github.javaparser.ast.expr.MethodCallExpr mc && mc.getArguments().contains(use)
                        || parentNode instanceof com.github.javaparser.ast.expr.ObjectCreationExpr oc && oc.getArguments().contains(use)
                        || parentNode instanceof com.github.javaparser.ast.expr.ArrayAccessExpr aa && aa.getIndex() == use
                        || parentNode instanceof com.github.javaparser.ast.expr.AssignExpr pa && pa.getValue() == use
                        || parentNode instanceof com.github.javaparser.ast.ArrayCreationLevel;
                use.replace(bare ? assign.clone() : new com.github.javaparser.ast.expr.EnclosedExpr(assign.clone()));
                st.remove();
            }
            case "brk" -> ((com.github.javaparser.ast.stmt.SwitchEntry) node).getStatements()
                    .add(new com.github.javaparser.ast.stmt.BreakStmt().removeLabel());
            case "arraycasts" -> {
                for (var c : m.findAll(com.github.javaparser.ast.expr.CastExpr.class)) {
                    if (c.getType().isArrayType() && !(c.getExpression() instanceof com.github.javaparser.ast.expr.CastExpr)) {
                        c.setExpression(new com.github.javaparser.ast.expr.CastExpr(
                                new com.github.javaparser.ast.type.ClassOrInterfaceType(null, "Object"), c.getExpression().clone()));
                    }
                }
            }
            case "widen" -> ((com.github.javaparser.ast.body.VariableDeclarator) node)
                    .setType(com.github.javaparser.ast.type.PrimitiveType.intType());
            case "tryret" -> ((com.github.javaparser.ast.stmt.TryStmt) node).getTryBlock().addStatement(new ReturnStmt());
            case "guard" -> {
                IfStmt s = (IfStmt) node;
                NodeList<Statement> st = m.getBody().get().getStatements();
                int i = st.indexOf(s);
                st.set(i, new IfStmt(MatchFix.negate(s.getCondition()), new BlockStmt(new NodeList<>(new ReturnStmt())), null));
                Statement then = s.getThenStmt();
                if (then instanceof BlockStmt tb) {
                    for (Statement x : tb.getStatements()) st.add(x.clone());
                } else {
                    st.add(then.clone());
                }
            }
            case "flip" -> {
                BinaryExpr b = (BinaryExpr) node;
                b.replace(new BinaryExpr(b.getRight().clone(), b.getLeft().clone(), mirror(b.getOperator())));
            }
            default -> {
                return false;
            }
        }
        return true;
    }

    /** Replays a saved edit sequence ("kind:ordinal,...") on the method. */
    static boolean replay(MethodDeclaration m, String sequence) {
        if (sequence.isBlank()) return true;
        for (String step : sequence.split(",")) {
            String[] kv = step.split(":");
            if (!apply(m, kv[0], Integer.parseInt(kv[1]))) return false;
        }
        return true;
    }

    // ---- variants ----

    /**
     * A small copy of the class, renamed to {@code variantName}: only the target method keeps its
     * body (with the edit sequence applied); every other method body becomes {@code throw null;}.
     */
    static String variant(String classSource, String cls, String name, String desc, String sequence, String variantName) {
        CompilationUnit cu = new JavaParser(cfg()).parse(classSource).getResult().orElseThrow();
        MethodDeclaration target = null;
        for (MethodDeclaration m : cu.findAll(MethodDeclaration.class)) {
            if (MatchFix.sameMethod(m, name, desc) && target == null && m.getBody().isPresent()) target = m;
        }
        if (target == null || !replay(target, sequence)) return null;
        for (MethodDeclaration m : cu.findAll(MethodDeclaration.class)) {
            if (m != target && m.getBody().isPresent()) {
                m.setBody(new BlockStmt(new NodeList<>(new ThrowStmt(new com.github.javaparser.ast.expr.NullLiteralExpr()))));
            }
        }
        for (var t : cu.findAll(ClassOrInterfaceDeclaration.class)) if (t.getNameAsString().equals(cls)) t.setName(variantName);
        for (var c : cu.findAll(ConstructorDeclaration.class)) if (c.getNameAsString().equals(cls)) c.setName(variantName);
        for (var t : cu.findAll(ClassOrInterfaceType.class)) if (t.getNameAsString().equals(cls)) t.setName(variantName);
        for (var n : cu.findAll(NameExpr.class)) if (n.getNameAsString().equals(cls)) n.setName(variantName);
        return cu.toString();
    }

    // ---- scoring ----

    /** Longest common subsequence of the normalized instructions (higher = closer). */
    static int score(MethodNode original, MethodNode candidate) {
        var a = MethodComparator.normalize(original);
        var b = MethodComparator.normalize(candidate);
        int[] prev = new int[b.size() + 1], cur = new int[b.size() + 1];
        for (int i = 1; i <= a.size(); i++) {
            for (int j = 1; j <= b.size(); j++) {
                cur[j] = a.get(i - 1).equals(b.get(j - 1)) ? prev[j - 1] + 1 : Math.max(prev[j], cur[j - 1]);
            }
            int[] t = prev;
            prev = cur;
            cur = t;
        }
        return a.size() == b.size() && MethodComparator.normalize(original).equals(MethodComparator.normalize(candidate))
                ? Integer.MAX_VALUE : prev[b.size()];
    }

    // ---- compile ----

    /** Compiles variant sources; returns variant name -> class bytes for those that compiled. */
    static Map<String, byte[]> compile(Map<String, String> sources, Path rebuiltDir, String stubs, Path java8) throws Exception {
        Path dir = Files.createTempDirectory("permute");
        Path out = Files.createDirectories(dir.resolve("out"));
        List<String> names = new ArrayList<>(sources.keySet());
        for (int round = 0; round < 3 && !names.isEmpty(); round++) {
            List<String> cmd = new ArrayList<>(List.of(java8.resolve("bin/javac").toString(), "-encoding", "UTF-8", "-nowarn",
                    "-source", "1.3", "-target", "1.1", "-bootclasspath", stubs, "-cp", rebuiltDir.toString(),
                    "-d", out.toString(), "-Xmaxerrs", "100000"));
            for (String n : names) {
                Path f = dir.resolve(n + ".java");
                Files.writeString(f, sources.get(n));
                cmd.add(f.toString());
            }
            Process p = new ProcessBuilder(cmd).redirectErrorStream(true).start();
            String log = new String(p.getInputStream().readAllBytes());
            if (p.waitFor() == 0) break;
            List<String> bad = new ArrayList<>();
            for (String n : names) if (log.contains(n + ".java:")) bad.add(n);
            if (bad.isEmpty()) {
                deleteTree(dir);
                return Map.of();
            }
            names.removeAll(bad);
        }
        Map<String, byte[]> result = new java.util.HashMap<>();
        for (String n : names) {
            Path c = out.resolve(n + ".class");
            if (Files.exists(c)) result.put(n, Files.readAllBytes(c));
        }
        deleteTree(dir);
        return result;
    }

    private static void deleteTree(Path dir) throws IOException {
        try (var w = Files.walk(dir)) {
            for (Path p : w.sorted(java.util.Comparator.reverseOrder()).toList()) Files.deleteIfExists(p);
        }
    }

    static MethodNode method(byte[] variantClass, String variantName, String cls, String name, String desc) {
        ClassWriter w = new ClassWriter(0);
        new ClassReader(variantClass).accept(new ClassRemapper(w, new SimpleRemapper(variantName, cls)), 0);
        ClassNode n = new ClassNode();
        new ClassReader(w.toByteArray()).accept(n, 0);
        for (MethodNode m : n.methods) if (m.name.equals(name) && m.desc.equals(desc)) return m;
        return null;
    }

    // ---- search ----

    /**
     * Greedy search for one method. Returns the edit sequence that makes it match, or null.
     * {@code log} receives one line per round.
     */
    static String search(String classSource, String cls, MethodNode original, Path rebuiltDir, String stubs, Path java8,
            int maxRounds, java.util.function.Consumer<String> log) throws Exception {
        return search(classSource, cls, original, rebuiltDir, stubs, java8, maxRounds, Integer.MAX_VALUE, log);
    }

    /**
     * As above, giving up when a method has more than {@code maxSites} edit sites. Each round tries
     * every single further edit and keeps the best-scoring one; when no single edit helps, it
     * tries every pair (if there are at most {@link #PAIR_LIMIT} sites).
     */
    static String search(String classSource, String cls, MethodNode original, Path rebuiltDir, String stubs, Path java8,
            int maxRounds, int maxSites, java.util.function.Consumer<String> log) throws Exception {
        String seq = "";
        Integer start = scores(classSource, cls, original, List.of(seq), rebuiltDir, stubs, java8).get(seq);
        if (start == null) return null;
        int best = start;
        if (best == Integer.MAX_VALUE) return seq;
        for (int round = 0; round < maxRounds; round++) {
            MethodDeclaration pm = target(classSource, original, seq);
            if (pm == null) return null;
            List<String> steps = new ArrayList<>();
            for (String kind : KINDS) for (int i = 0, n = count(pm, kind); i < n; i++) steps.add(kind + ":" + i);
            if (steps.size() > maxSites) {
                // Too many sites to try them all: keep the structural edits, drop per-comparison ones.
                List<String> cheap = new ArrayList<>();
                for (String st : steps) if (!st.startsWith("flip:") && !st.startsWith("swap:") && !st.startsWith("compound:")) cheap.add(st);
                if (cheap.isEmpty() || cheap.size() > maxSites) {
                    log.accept("  " + steps.size() + " sites, skipped");
                    return null;
                }
                log.accept("  " + steps.size() + " sites, trying " + cheap.size() + " structural ones");
                steps = cheap;
            }
            String prefix = seq.isEmpty() ? "" : seq + ",";
            List<String> singles = new ArrayList<>();
            for (String st : steps) singles.add(prefix + st);
            var sc = scores(classSource, cls, original, singles, rebuiltDir, stubs, java8);
            var top = sc.entrySet().stream().max(Map.Entry.comparingByValue()).orElse(null);
            if ((top == null || top.getValue() <= best) && steps.size() <= PAIR_LIMIT) {
                List<String> pairs = new ArrayList<>();
                // the second edit's ordinal is counted after the first edit, so try every combination
                for (String a : steps) {
                    MethodDeclaration after = target(classSource, original, prefix + a);
                    if (after == null) continue;
                    for (String kind : KINDS) {
                        for (int i = 0, n = count(after, kind); i < n; i++) pairs.add(prefix + a + "," + kind + ":" + i);
                    }
                }
                sc = scores(classSource, cls, original, pairs, rebuiltDir, stubs, java8);
                top = sc.entrySet().stream().max(Map.Entry.comparingByValue()).orElse(null);
                log.accept("  round " + round + ": " + pairs.size() + " pairs, best " + show(top));
            } else {
                log.accept("  round " + round + ": " + singles.size() + " edits, best " + show(top));
            }
            if (top == null || top.getValue() <= best) return null;
            seq = top.getKey();
            best = top.getValue();
            if (best == Integer.MAX_VALUE) return seq;
        }
        return null;
    }

    static final int PAIR_LIMIT = 24;

    private static String show(Map.Entry<String, Integer> top) {
        return top == null ? "none" : top.getValue() == Integer.MAX_VALUE ? "MATCH" : String.valueOf(top.getValue());
    }

    private static MethodDeclaration target(String classSource, MethodNode original, String seq) {
        CompilationUnit cu = new JavaParser(cfg()).parse(classSource).getResult().orElseThrow();
        for (MethodDeclaration m : cu.findAll(MethodDeclaration.class)) {
            if (MatchFix.sameMethod(m, original.name, original.desc) && m.getBody().isPresent()) {
                return replay(m, seq) ? m : null;
            }
        }
        return null;
    }

    /** Compiles one variant per edit sequence (in one javac run) and scores each that compiles. */
    static Map<String, Integer> scores(String classSource, String cls, MethodNode original, List<String> seqs,
            Path rebuiltDir, String stubs, Path java8) throws Exception {
        Map<String, String> variants = new java.util.LinkedHashMap<>();
        Map<String, String> seqOf = new java.util.HashMap<>();
        int k = 0;
        for (String s : seqs) {
            String vn = cls + "PermV" + k++;
            String v = variant(classSource, cls, original.name, original.desc, s, vn);
            if (v != null) {
                variants.put(vn, v);
                seqOf.put(vn, s);
            }
        }
        Map<String, Integer> out = new java.util.LinkedHashMap<>();
        if (variants.isEmpty()) return out;
        for (var e : compile(variants, rebuiltDir, stubs, java8).entrySet()) {
            MethodNode mn = method(e.getValue(), e.getKey(), cls, original.name, original.desc);
            if (mn != null) out.put(seqOf.get(e.getKey()), score(original, mn));
        }
        return out;
    }
}
