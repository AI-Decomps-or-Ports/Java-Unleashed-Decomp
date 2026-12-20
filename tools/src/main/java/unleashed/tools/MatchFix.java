package unleashed.tools;

import com.github.javaparser.JavaParser;
import com.github.javaparser.ParserConfiguration;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.NodeList;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.expr.BinaryExpr;
import com.github.javaparser.ast.expr.BooleanLiteralExpr;
import com.github.javaparser.ast.expr.ConditionalExpr;
import com.github.javaparser.ast.expr.EnclosedExpr;
import com.github.javaparser.ast.expr.Expression;
import com.github.javaparser.ast.expr.UnaryExpr;
import com.github.javaparser.ast.stmt.BlockStmt;
import com.github.javaparser.ast.stmt.IfStmt;
import com.github.javaparser.ast.stmt.ReturnStmt;
import com.github.javaparser.ast.stmt.Statement;
import com.github.javaparser.ast.stmt.ThrowStmt;
import com.github.javaparser.printer.lexicalpreservation.LexicalPreservingPrinter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

/**
 * Rewrites decompiled source so javac produces the same branch layout as the original.
 *
 * <p>Gameloft's optimizer replaced every jump to a {@code return} with the return itself. javac
 * compiles {@code return c ? a : b;}, {@code return x != 0;} and an if/else at the end of a void
 * method with a jump to one shared return, so those methods don't match. Writing them as
 * explicit if/else returns gives javac's code the original's shape. Only how the code is
 * written changes, never what it does; the verifier checks every result.
 */
public final class MatchFix {
    private MatchFix() {}

    public static String rewrite(String source) {
        ParserConfiguration cfg = new ParserConfiguration().setLanguageLevel(ParserConfiguration.LanguageLevel.JAVA_8);
        CompilationUnit cu = new JavaParser(cfg).parse(source).getResult()
                .orElseThrow(() -> new IllegalArgumentException("cannot parse source"));
        LexicalPreservingPrinter.setup(cu);
        boolean changed = false;
        for (MethodDeclaration m : cu.findAll(MethodDeclaration.class)) {
            if (m.getBody().isEmpty()) continue;
            changed |= rewriteReturns(m);
            if (m.getType().isVoidType()) changed |= addTailReturns(m);
            changed |= explicitLargeIncrements(m);
        }
        return changed ? LexicalPreservingPrinter.print(cu) : source;
    }

    /**
     * Turns an {@code if (c) { body }} without else that ends a void method into
     * {@code if (!c) { return; } body}: the original jumps into the body and returns otherwise.
     * Separate from {@link #rewrite} because it only helps some methods; callers choose where.
     */
    public static String guardClauses(String source) {
        return guardClauses(source, m -> true, true);
    }

    /** As {@link #guardClauses(String)}, only for methods {@code select} accepts. */
    public static String guardClauses(String source, java.util.function.Predicate<MethodDeclaration> select) {
        return guardClauses(source, select, false);
    }

    /** With {@code repeat}, keeps adding guard clauses while the method still ends in an if. */
    public static String guardClauses(String source, java.util.function.Predicate<MethodDeclaration> select, boolean repeat) {
        ParserConfiguration cfg = new ParserConfiguration().setLanguageLevel(ParserConfiguration.LanguageLevel.JAVA_8);
        CompilationUnit cu = new JavaParser(cfg).parse(source).getResult()
                .orElseThrow(() -> new IllegalArgumentException("cannot parse source"));
        LexicalPreservingPrinter.setup(cu);
        boolean changed = false;
        for (MethodDeclaration m : cu.findAll(MethodDeclaration.class)) {
            if (m.getBody().isEmpty() || !m.getType().isVoidType() || !select.test(m)) continue;
            if (repeat) {
                while (guardClause(m)) changed = true;
            } else {
                changed |= guardClause(m);
            }
        }
        return changed ? LexicalPreservingPrinter.print(cu) : source;
    }

    /**
     * Reorders switch cases so javac lays out their code in the same order as {@code original}.
     * The decompiler sorts cases by value; the original's order is read from its jump tables.
     * Cases that fall through into each other move together, and a group that falls out of the
     * switch must stay last, so behaviour never changes.
     */
    public static String orderSwitchCases(String source, org.objectweb.asm.tree.ClassNode original) {
        ParserConfiguration cfg = new ParserConfiguration().setLanguageLevel(ParserConfiguration.LanguageLevel.JAVA_8);
        CompilationUnit cu = new JavaParser(cfg).parse(source).getResult()
                .orElseThrow(() -> new IllegalArgumentException("cannot parse source"));
        LexicalPreservingPrinter.setup(cu);
        boolean changed = false;
        for (MethodDeclaration m : cu.findAll(MethodDeclaration.class)) {
            if (m.getBody().isEmpty()) continue;
            org.objectweb.asm.tree.MethodNode mn = null;
            for (var cand : original.methods) if (sameMethod(m, cand.name, cand.desc)) mn = cand;
            if (mn == null) continue;
            LiveRanges.Code code = LiveRanges.code(mn);
            List<java.util.Map<Integer, Integer>> tables = new java.util.ArrayList<>();
            List<Integer> defaults = new java.util.ArrayList<>();
            for (var insn : code.insns()) {
                java.util.Map<Integer, Integer> t = new java.util.HashMap<>();
                if (insn instanceof org.objectweb.asm.tree.TableSwitchInsnNode ts) {
                    for (int k = 0; k < ts.labels.size(); k++) t.put(ts.min + k, code.labels().get(ts.labels.get(k)));
                    tables.add(t);
                    defaults.add(code.labels().get(ts.dflt));
                } else if (insn instanceof org.objectweb.asm.tree.LookupSwitchInsnNode ls) {
                    for (int k = 0; k < ls.keys.size(); k++) t.put(ls.keys.get(k), code.labels().get(ls.labels.get(k)));
                    tables.add(t);
                    defaults.add(code.labels().get(ls.dflt));
                }
            }
            List<com.github.javaparser.ast.stmt.SwitchStmt> switches = m.findAll(com.github.javaparser.ast.stmt.SwitchStmt.class);
            if (switches.size() != tables.size()) continue;
            for (int i = 0; i < switches.size(); i++) changed |= reorder(switches.get(i), tables.get(i), defaults.get(i));
        }
        return changed ? LexicalPreservingPrinter.print(cu) : source;
    }

    private static boolean reorder(com.github.javaparser.ast.stmt.SwitchStmt ss, java.util.Map<Integer, Integer> targets,
            int defaultTarget) {
        var entries = ss.getEntries();
        // A case that falls through into cases that only break might as well break itself.
        boolean addedBreak = false;
        for (int i = 0; i < entries.size(); i++) {
            var e = entries.get(i);
            if (e.getStatements().isEmpty() || endsAbruptly(e.getStatements().getLast().get())) continue;
            int j = i + 1;
            while (j < entries.size() && entries.get(j).getStatements().isEmpty()) j++;
            if (j < entries.size() && entries.get(j).getStatements().size() == 1
                    && entries.get(j).getStatements().get(0) instanceof com.github.javaparser.ast.stmt.BreakStmt b
                    && b.getLabel().isEmpty()) {
                e.addStatement(new com.github.javaparser.ast.stmt.BreakStmt());
                addedBreak = true;
            }
        }
        List<List<com.github.javaparser.ast.stmt.SwitchEntry>> groups = new java.util.ArrayList<>();
        List<Integer> position = new java.util.ArrayList<>();
        List<Boolean> closed = new java.util.ArrayList<>();
        List<com.github.javaparser.ast.stmt.SwitchEntry> current = new java.util.ArrayList<>();
        int min = Integer.MAX_VALUE;
        for (var e : entries) {
            if (e.getLabels().isEmpty()) {
                min = Math.min(min, defaultTarget);
            } else {
                for (Expression label : e.getLabels()) {
                    Integer key = intValue(label);
                    if (key == null) return false;
                    min = Math.min(min, targets.getOrDefault(key, defaultTarget));
                }
            }
            current.add(e);
            boolean ends = !e.getStatements().isEmpty() && endsAbruptly(e.getStatements().getLast().get());
            if (ends) {
                groups.add(current);
                position.add(min);
                closed.add(true);
                current = new java.util.ArrayList<>();
                min = Integer.MAX_VALUE;
            }
        }
        if (!current.isEmpty()) {
            groups.add(current);
            position.add(min);
            closed.add(false);
        }
        List<Integer> kept = new java.util.ArrayList<>();
        for (int i = 0; i < groups.size(); i++) if (!(closed.get(i) && onlyBreaks(groups.get(i)))) kept.add(i);
        Integer[] order = kept.toArray(new Integer[0]);
        java.util.Arrays.sort(order, java.util.Comparator.comparing(position::get));
        boolean same = order.length == groups.size();
        for (int i = 0; same && i < order.length; i++) same &= order[i] == i;
        if (same && !addedBreak) return false;
        for (int i = 0; i < order.length - 1; i++) if (!closed.get(order[i])) return false;
        NodeList<com.github.javaparser.ast.stmt.SwitchEntry> sorted = new NodeList<>();
        for (Integer g : order) for (var e : groups.get(g)) sorted.add(e.clone());
        // Replace the whole statement so it is printed fresh (and neatly) rather than patched.
        com.github.javaparser.ast.stmt.SwitchStmt fresh = new com.github.javaparser.ast.stmt.SwitchStmt(
                ss.getSelector().clone(), sorted);
        String text = new com.github.javaparser.printer.DefaultPrettyPrinter().print(fresh);
        ss.replace(new JavaParser(new ParserConfiguration().setLanguageLevel(ParserConfiguration.LanguageLevel.JAVA_8))
                .parseStatement(text).getResult().orElseThrow());
        return true;
    }

    private static boolean endsAbruptly(Statement s) {
        if (s instanceof BlockStmt b) return !b.getStatements().isEmpty() && endsAbruptly(b.getStatements().getLast().get());
        if (s instanceof IfStmt i) {
            return i.getElseStmt().isPresent() && endsAbruptly(i.getThenStmt()) && endsAbruptly(i.getElseStmt().get());
        }
        return s instanceof ReturnStmt || s instanceof ThrowStmt || s instanceof com.github.javaparser.ast.stmt.BreakStmt
                || s instanceof com.github.javaparser.ast.stmt.ContinueStmt;
    }

    /** A group that only breaks out of the switch does nothing; the original has no code for it. */
    private static boolean onlyBreaks(List<com.github.javaparser.ast.stmt.SwitchEntry> group) {
        for (int i = 0; i < group.size() - 1; i++) if (!group.get(i).getStatements().isEmpty()) return false;
        var last = group.get(group.size() - 1).getStatements();
        return last.size() == 1 && last.get(0) instanceof com.github.javaparser.ast.stmt.BreakStmt b && b.getLabel().isEmpty();
    }

    private static Integer intValue(Expression e) {
        e = unwrap(e);
        if (e instanceof com.github.javaparser.ast.expr.IntegerLiteralExpr i) return i.asNumber().intValue();
        if (e instanceof com.github.javaparser.ast.expr.CharLiteralExpr c) return (int) c.asChar();
        if (e instanceof UnaryExpr u && u.getOperator() == UnaryExpr.Operator.MINUS) {
            Integer v = intValue(u.getExpression());
            return v == null ? null : -v;
        }
        return null;
    }

    /**
     * Turns {@code if (c) { return x; } rest...} into {@code if (!c) { rest... } else { return x; }}
     * inside the selected methods: the original often kept the return in the else branch.
     */
    public static String invertEarlyReturns(String source, java.util.function.Predicate<MethodDeclaration> select) {
        ParserConfiguration cfg = new ParserConfiguration().setLanguageLevel(ParserConfiguration.LanguageLevel.JAVA_8);
        CompilationUnit cu = new JavaParser(cfg).parse(source).getResult()
                .orElseThrow(() -> new IllegalArgumentException("cannot parse source"));
        LexicalPreservingPrinter.setup(cu);
        boolean changed = false;
        for (MethodDeclaration m : cu.findAll(MethodDeclaration.class)) {
            if (m.getBody().isEmpty() || !select.test(m)) continue;
            boolean again = true;
            while (again) {
                again = false;
                for (BlockStmt b : m.findAll(BlockStmt.class)) {
                    NodeList<Statement> st = b.getStatements();
                    for (int i = 0; i < st.size() - 1; i++) {
                        if (!(st.get(i) instanceof IfStmt s) || s.getElseStmt().isPresent()) continue;
                        Statement then = s.getThenStmt();
                        Statement last = then instanceof BlockStmt tb && !tb.getStatements().isEmpty()
                                ? tb.getStatements().getLast().get() : then;
                        if (!(last instanceof ReturnStmt || last instanceof ThrowStmt)) continue;
                        NodeList<Statement> rest = new NodeList<>();
                        while (st.size() > i + 1) rest.add(st.remove(i + 1));
                        st.set(i, new IfStmt(negate(s.getCondition()), new BlockStmt(rest), then.clone()));
                        again = true;
                        changed = true;
                        break;
                    }
                    if (again) break;
                }
            }
        }
        return changed ? LexicalPreservingPrinter.print(cu) : source;
    }

    static boolean guardClause(MethodDeclaration m) {
        BlockStmt body = m.getBody().get();
        if (body.getStatements().isEmpty()) return false;
        if (!(body.getStatements().getLast().get() instanceof IfStmt s) || s.getElseStmt().isPresent()) return false;
        NodeList<Statement> inner = s.getThenStmt() instanceof BlockStmt b ? b.getStatements() : new NodeList<>(s.getThenStmt());
        int at = body.getStatements().indexOf(s);
        body.getStatements().set(at, new IfStmt(negate(s.getCondition()), block(new ReturnStmt()), null));
        for (Statement st : inner) body.addStatement(st.clone());
        return true;
    }

    static Expression negate(Expression cond) {
        Expression e = unwrap(cond);
        if (e instanceof UnaryExpr u && u.getOperator() == UnaryExpr.Operator.LOGICAL_COMPLEMENT) {
            return unwrap(u.getExpression()).clone();
        }
        if (e instanceof BinaryExpr b) {
            BinaryExpr.Operator flipped = switch (b.getOperator()) {
                case EQUALS -> BinaryExpr.Operator.NOT_EQUALS;
                case NOT_EQUALS -> BinaryExpr.Operator.EQUALS;
                case LESS -> BinaryExpr.Operator.GREATER_EQUALS;
                case GREATER_EQUALS -> BinaryExpr.Operator.LESS;
                case GREATER -> BinaryExpr.Operator.LESS_EQUALS;
                case LESS_EQUALS -> BinaryExpr.Operator.GREATER;
                default -> null;
            };
            if (flipped != null) return new BinaryExpr(b.getLeft().clone(), b.getRight().clone(), flipped);
        }
        boolean simple = e instanceof com.github.javaparser.ast.expr.NameExpr || e instanceof com.github.javaparser.ast.expr.FieldAccessExpr
                || e instanceof com.github.javaparser.ast.expr.MethodCallExpr || e instanceof com.github.javaparser.ast.expr.ArrayAccessExpr;
        return new UnaryExpr(simple ? e.clone() : new EnclosedExpr(e.clone()), UnaryExpr.Operator.LOGICAL_COMPLEMENT);
    }

    /**
     * True if declaration {@code m} in class {@code className} is the method {@code name+desc}
     * (readable names). Parameter types are compared by simple name.
     */
    static boolean sameMethod(MethodDeclaration m, String name, String desc) {
        if (!m.getNameAsString().equals(name)) return false;
        org.objectweb.asm.Type[] args = org.objectweb.asm.Type.getArgumentTypes(desc);
        if (args.length != m.getParameters().size()) return false;
        for (int i = 0; i < args.length; i++) {
            String want = simple(args[i].getClassName());
            String have = simple(m.getParameter(i).getType().asString());
            if (!want.equals(have)) return false;
        }
        return true;
    }

    private static String simple(String type) {
        String t = type.replace('$', '.');
        int lt = t.indexOf('[');
        String base = lt >= 0 ? t.substring(0, lt) : t;
        String dims = lt >= 0 ? t.substring(lt) : "";
        return base.substring(base.lastIndexOf('.') + 1) + dims;
    }

    /** Selective rules: applied only to listed methods because they help some and not others. */
    public static final List<String> RULES = List.of("guard", "guards", "invert", "arraycast");

    /**
     * Rewrites every .java file under {@code srcDir}: {@link #rewrite} everywhere, plus each
     * selective rule for its methods (readable {@code Class.name+desc} keys; null = every method).
     */
    public static int rewriteDir(Path srcDir, java.util.Map<String, java.util.Set<String>> rules) throws IOException {
        return rewriteDir(srcDir, rules, java.util.Map.of());
    }

    /**
     * Like {@link #rewriteDir(Path, java.util.Map)}, then replays saved {@link Permuter} edit
     * sequences, keyed "Class.name(desc)" in readable names.
     */
    public static int rewriteDir(Path srcDir, java.util.Map<String, java.util.Set<String>> rules,
            java.util.Map<String, String> permutations) throws IOException {
        int n = 0;
        List<Path> files;
        try (Stream<Path> s = Files.walk(srcDir)) {
            files = s.filter(p -> p.toString().endsWith(".java")).sorted().toList();
        }
        for (Path p : files) {
            String cls = srcDir.relativize(p).toString().replace(".java", "");
            String before = Files.readString(p, StandardCharsets.UTF_8);
            String after = rewrite(before);
            after = guardClauses(after, selector(cls, rules.get("guard")), false);
            after = guardClauses(after, selector(cls, rules.get("guards")), true);
            after = invertEarlyReturns(after, selector(cls, rules.get("invert")));
            after = arrayCasts(after, selector(cls, rules.get("arraycast")));
            after = replayPermutations(after, cls, permutations);
            if (!after.equals(before)) {
                Files.writeString(p, after, StandardCharsets.UTF_8);
                n++;
            }
        }
        return n;
    }

    /**
     * The original has some {@code static final} fields without a constant value (set in the
     * static initializer), so their reads stay field reads. A decompiled {@code static final int
     * X = 2;} would be inlined by javac; this turns such fields into blank finals assigned in a
     * static block right after the declaration, which keeps the static initializer's order.
     */
    public static String blankFinals(String source, org.objectweb.asm.tree.ClassNode original) {
        ParserConfiguration cfg = new ParserConfiguration().setLanguageLevel(ParserConfiguration.LanguageLevel.JAVA_8);
        CompilationUnit cu = new JavaParser(cfg).parse(source).getResult()
                .orElseThrow(() -> new IllegalArgumentException("cannot parse source"));
        LexicalPreservingPrinter.setup(cu);
        boolean changed = false;
        for (var type : cu.findAll(com.github.javaparser.ast.body.ClassOrInterfaceDeclaration.class)) {
            if (type.isInterface() || !type.getNameAsString().equals(original.name.substring(original.name.lastIndexOf('/') + 1))) continue;
            var members = type.getMembers();
            for (int i = 0; i < members.size(); i++) {
                if (!(members.get(i) instanceof com.github.javaparser.ast.body.FieldDeclaration f)) continue;
                if (!f.isStatic() || !f.isFinal() || f.getVariables().size() != 1) continue;
                var v = f.getVariable(0);
                // only primitives and String can be compile-time constants
                if (!v.getType().isPrimitiveType() && !v.getType().asString().equals("String")) continue;
                if (v.getInitializer().isEmpty()) continue;
                var fn = original.fields.stream().filter(x -> x.name.equals(v.getNameAsString())).findFirst();
                if (fn.isEmpty() || fn.get().value != null
                        || (fn.get().access & (org.objectweb.asm.Opcodes.ACC_STATIC | org.objectweb.asm.Opcodes.ACC_FINAL))
                                != (org.objectweb.asm.Opcodes.ACC_STATIC | org.objectweb.asm.Opcodes.ACC_FINAL)) continue;
                Expression init = v.getInitializer().get().clone();
                v.removeInitializer();
                f.setLineComment(" ORIGINAL BEHAVIOR: set in the static initializer, not a compile-time constant, so reads stay field reads.");
                var block = new BlockStmt(new com.github.javaparser.ast.NodeList<>(new com.github.javaparser.ast.stmt.ExpressionStmt(
                        new com.github.javaparser.ast.expr.AssignExpr(new com.github.javaparser.ast.expr.NameExpr(v.getNameAsString()),
                                init, com.github.javaparser.ast.expr.AssignExpr.Operator.ASSIGN))));
                members.add(i + 1, new com.github.javaparser.ast.body.InitializerDeclaration(true, block));
                i++;
                changed = true;
            }
        }
        return changed ? LexicalPreservingPrinter.print(cu) : source;
    }

    /**
     * javac 8 emits two identical checkcasts for a cast to an array type; the original compiler
     * emitted one. Casting through Object first, {@code (int[]) (Object) x}, makes javac 8 emit one.
     * Selective: only kept for methods where it makes them match.
     */
    public static String arrayCasts(String source, java.util.function.Predicate<MethodDeclaration> select) {
        ParserConfiguration cfg = new ParserConfiguration().setLanguageLevel(ParserConfiguration.LanguageLevel.JAVA_8);
        CompilationUnit cu = new JavaParser(cfg).parse(source).getResult()
                .orElseThrow(() -> new IllegalArgumentException("cannot parse source"));
        LexicalPreservingPrinter.setup(cu);
        boolean changed = false;
        for (MethodDeclaration m : cu.findAll(MethodDeclaration.class)) {
            if (m.getBody().isEmpty() || !select.test(m)) continue;
            for (var cast : m.findAll(com.github.javaparser.ast.expr.CastExpr.class)) {
                if (!cast.getType().isArrayType()) continue;
                Expression inner = cast.getExpression();
                if (inner instanceof com.github.javaparser.ast.expr.CastExpr c && c.getType().asString().equals("Object")) continue;
                cast.setExpression(new com.github.javaparser.ast.expr.CastExpr(
                        new com.github.javaparser.ast.type.ClassOrInterfaceType(null, "Object"), inner.clone()));
                changed = true;
            }
        }
        return changed ? LexicalPreservingPrinter.print(cu) : source;
    }

    /**
     * Cleans decompiler leftovers that only exist because of unread stores: local variables
     * that are declared with a constant (or another variable) and never used, and
     * {@code varNNNNN} temporaries that hold a call's receiver for exactly the next statement.
     */
    public static String tidy(String source) {
        ParserConfiguration cfg = new ParserConfiguration().setLanguageLevel(ParserConfiguration.LanguageLevel.JAVA_8);
        CompilationUnit cu = new JavaParser(cfg).parse(source).getResult()
                .orElseThrow(() -> new IllegalArgumentException("cannot parse source"));
        LexicalPreservingPrinter.setup(cu);
        boolean changed = false;
        for (MethodDeclaration m : cu.findAll(MethodDeclaration.class)) {
            if (m.getBody().isEmpty()) continue;
            // 1. unused locals with a side-effect-free initializer
            for (var st : m.findAll(com.github.javaparser.ast.stmt.ExpressionStmt.class)) {
                if (!(st.getExpression() instanceof com.github.javaparser.ast.expr.VariableDeclarationExpr d) || d.getVariables().size() != 1) continue;
                var v = d.getVariable(0);
                if (v.getInitializer().isEmpty()) continue;
                Expression init = v.getInitializer().get();
                boolean pure = init instanceof com.github.javaparser.ast.expr.LiteralExpr || init instanceof com.github.javaparser.ast.expr.NameExpr
                        || init instanceof UnaryExpr u && u.getExpression() instanceof com.github.javaparser.ast.expr.LiteralExpr;
                if (!pure) continue;
                String name = v.getNameAsString();
                boolean used = m.findAll(com.github.javaparser.ast.expr.NameExpr.class).stream().anyMatch(n -> n.getNameAsString().equals(name));
                if (used) continue;
                st.remove();
                changed = true;
            }
            // 2. "T varNNNNN = E;" (or "varNNNNN = E;") then "varNNNNN.m(...)" as the next statement's receiver
            boolean again = true;
            while (again) {
                again = false;
                for (var st : m.findAll(com.github.javaparser.ast.stmt.ExpressionStmt.class)) {
                    String name;
                    Expression value;
                    Expression e = st.getExpression();
                    if (e instanceof com.github.javaparser.ast.expr.VariableDeclarationExpr d && d.getVariables().size() == 1
                            && d.getVariable(0).getInitializer().isPresent()) {
                        name = d.getVariable(0).getNameAsString();
                        value = d.getVariable(0).getInitializer().get();
                    } else if (e instanceof com.github.javaparser.ast.expr.AssignExpr a && a.getOperator() == com.github.javaparser.ast.expr.AssignExpr.Operator.ASSIGN
                            && a.getTarget() instanceof com.github.javaparser.ast.expr.NameExpr t) {
                        name = t.getNameAsString();
                        value = a.getValue();
                    } else continue;
                    if (!name.matches("var1000[0-9]")) continue;
                    if (!(st.getParentNode().orElse(null) instanceof BlockStmt b)) continue;
                    int i = b.getStatements().indexOf(st);
                    if (i + 1 >= b.getStatements().size()) continue;
                    if (!(b.getStatement(i + 1) instanceof com.github.javaparser.ast.stmt.ExpressionStmt next)
                            || !(next.getExpression() instanceof com.github.javaparser.ast.expr.MethodCallExpr call)
                            || call.getScope().isEmpty() || !(call.getScope().get() instanceof com.github.javaparser.ast.expr.NameExpr sc)
                            || !sc.getNameAsString().equals(name)) continue;
                    long uses = next.findAll(com.github.javaparser.ast.expr.NameExpr.class).stream().filter(n -> n.getNameAsString().equals(name)).count();
                    if (uses != 1) continue;
                    // no later reads before it is assigned again
                    boolean laterRead = false;
                    for (int j = i + 2; j < b.getStatements().size(); j++) {
                        Statement later = b.getStatement(j);
                        if (later instanceof com.github.javaparser.ast.stmt.ExpressionStmt les && les.getExpression() instanceof com.github.javaparser.ast.expr.AssignExpr la
                                && la.getTarget() instanceof com.github.javaparser.ast.expr.NameExpr lt && lt.getNameAsString().equals(name)
                                && la.getValue().findAll(com.github.javaparser.ast.expr.NameExpr.class).stream().noneMatch(n -> n.getNameAsString().equals(name))) break;
                        if (later.findAll(com.github.javaparser.ast.expr.NameExpr.class).stream().anyMatch(n -> n.getNameAsString().equals(name))) {
                            laterRead = true;
                            break;
                        }
                    }
                    if (laterRead) continue;
                    Expression v2 = value.clone();
                    sc.replace(v2 instanceof com.github.javaparser.ast.expr.CastExpr || v2 instanceof com.github.javaparser.ast.expr.ConditionalExpr
                            || v2 instanceof BinaryExpr ? new EnclosedExpr(v2) : v2);
                    if (e instanceof com.github.javaparser.ast.expr.AssignExpr) {
                        st.remove();
                    } else {
                        // keep the declaration if a later "varNNNNN = ..." still needs it
                        boolean assignedLater = m.findAll(com.github.javaparser.ast.expr.AssignExpr.class).stream()
                                .anyMatch(a -> a.getTarget() instanceof com.github.javaparser.ast.expr.NameExpr t && t.getNameAsString().equals(name));
                        if (assignedLater) {
                            var d = (com.github.javaparser.ast.expr.VariableDeclarationExpr) e;
                            d.getVariable(0).removeInitializer();
                        } else {
                            st.remove();
                        }
                    }
                    changed = true;
                    again = true;
                    break;
                }
            }
            // a declaration "T varNNNNN;" left with no uses
            for (var st : m.findAll(com.github.javaparser.ast.stmt.ExpressionStmt.class)) {
                if (st.getExpression() instanceof com.github.javaparser.ast.expr.VariableDeclarationExpr d && d.getVariables().size() == 1
                        && d.getVariable(0).getInitializer().isEmpty()) {
                    String name = d.getVariable(0).getNameAsString();
                    if (m.findAll(com.github.javaparser.ast.expr.NameExpr.class).stream().noneMatch(n -> n.getNameAsString().equals(name))) {
                        st.remove();
                        changed = true;
                    }
                }
            }
        }
        return changed ? LexicalPreservingPrinter.print(cu) : source;
    }

    /** Replaces the listed methods ("Class.name(desc)") in {@code source} with their versions in {@code backup}. */
    public static String restoreMethods(String source, String backup, java.util.Set<String> keys) {
        ParserConfiguration cfg = new ParserConfiguration().setLanguageLevel(ParserConfiguration.LanguageLevel.JAVA_8);
        CompilationUnit cu = new JavaParser(cfg).parse(source).getResult().orElseThrow();
        CompilationUnit old = new JavaParser(cfg).parse(backup).getResult().orElseThrow();
        LexicalPreservingPrinter.setup(cu);
        boolean changed = false;
        for (String k : keys) {
            int dot = k.indexOf('.'), paren = k.indexOf('(');
            String cls = k.substring(0, dot), name = k.substring(dot + 1, paren), desc = k.substring(paren);
            MethodDeclaration now = null, was = null;
            for (MethodDeclaration m : cu.findAll(MethodDeclaration.class)) {
                if (owner(m).equals(cls) && sameMethod(m, name, desc)) now = m;
            }
            for (MethodDeclaration m : old.findAll(MethodDeclaration.class)) {
                if (owner(m).equals(cls) && sameMethod(m, name, desc)) was = m;
            }
            if (now == null || was == null) continue;
            now.replace(new JavaParser(cfg).parseBodyDeclaration(was.toString()).getResult().orElseThrow().asMethodDeclaration());
            changed = true;
        }
        return changed ? LexicalPreservingPrinter.print(cu) : source;
    }

    private static String owner(MethodDeclaration m) {
        return m.findAncestor(com.github.javaparser.ast.body.ClassOrInterfaceDeclaration.class).map(c -> c.getNameAsString()).orElse("");
    }

    /**
     * Adds "// ORIGINAL BEHAVIOR (not byte-identical): reason" above each listed method of class
     * {@code cls} (keys "name(desc)"), unless an ORIGINAL BEHAVIOR comment is already there.
     */
    public static String annotateUnmatched(String source, String cls, java.util.Map<String, String> reasons) {
        ParserConfiguration cfg = new ParserConfiguration().setLanguageLevel(ParserConfiguration.LanguageLevel.JAVA_8);
        CompilationUnit cu = new JavaParser(cfg).parse(source).getResult()
                .orElseThrow(() -> new IllegalArgumentException("cannot parse source"));
        java.util.List<String> lines = new java.util.ArrayList<>(java.util.Arrays.asList(source.split("\n", -1)));
        java.util.TreeMap<Integer, String> inserts = new java.util.TreeMap<>(java.util.Comparator.reverseOrder());
        for (MethodDeclaration m : cu.findAll(MethodDeclaration.class)) {
            if (!owner(m).equals(cls) || m.getBegin().isEmpty()) continue;
            String reason = null;
            for (var e : reasons.entrySet()) {
                String k = e.getKey();
                int paren = k.indexOf('(');
                if (paren > 0 && sameMethod(m, k.substring(0, paren), k.substring(paren))) reason = e.getValue();
            }
            if (reason == null) continue;
            int at = m.getComment().filter(c -> c.getBegin().isPresent()).map(c -> c.getBegin().get().line)
                    .orElse(m.getBegin().get().line) - 1; // 0-based line of the method or its comment
            // include the whole block of comment lines right above it
            while (at > 0) {
                String prev = lines.get(at - 1).strip();
                if (prev.startsWith("//") || prev.startsWith("*") || prev.startsWith("/*")) at--;
                else break;
            }
            boolean already = false;
            for (int i = at; i < m.getBegin().get().line - 1; i++) already |= lines.get(i).contains("ORIGINAL BEHAVIOR");
            if (already) continue;
            String line = lines.get(m.getBegin().get().line - 1);
            String indent = line.substring(0, line.length() - line.stripLeading().length());
            StringBuilder block = new StringBuilder();
            String first = "// ORIGINAL BEHAVIOR (not byte-identical): ";
            StringBuilder cur = new StringBuilder(indent + first);
            for (String word : reason.strip().split("\\s+")) {
                if (cur.length() + word.length() + 1 > 100 && cur.length() > (indent + first).length()) {
                    block.append(cur.toString().stripTrailing()).append('\n');
                    cur = new StringBuilder(indent + "//   ");
                }
                cur.append(word).append(' ');
            }
            block.append(cur.toString().stripTrailing());
            inserts.put(at, block.toString());
        }
        for (var e : inserts.entrySet()) lines.add(e.getKey(), e.getValue());
        return String.join("\n", lines);
    }

    /** Removes the {@code Keep.x(...)} markers left by {@link KeepCopies} (and their casts). */
    public static String stripKeeps(String source) {
        if (!source.contains(KeepCopies.OWNER + ".")) return source;
        ParserConfiguration cfg = new ParserConfiguration().setLanguageLevel(ParserConfiguration.LanguageLevel.JAVA_8);
        CompilationUnit cu = new JavaParser(cfg).parse(source).getResult()
                .orElseThrow(() -> new IllegalArgumentException("cannot parse source"));
        LexicalPreservingPrinter.setup(cu);
        for (var call : cu.findAll(com.github.javaparser.ast.expr.MethodCallExpr.class)) {
            if (call.getArguments().size() != 1 || call.getScope().isEmpty()
                    || !call.getScope().get().toString().equals(KeepCopies.OWNER)) continue;
            Expression arg = call.getArgument(0).clone();
            Node target = call;
            if (call.getParentNode().orElse(null) instanceof com.github.javaparser.ast.expr.CastExpr cast) target = cast;
            if (target.getParentNode().orElse(null) instanceof EnclosedExpr enc
                    && !(enc.getParentNode().orElse(null) instanceof com.github.javaparser.ast.expr.FieldAccessExpr)
                    && !(enc.getParentNode().orElse(null) instanceof com.github.javaparser.ast.expr.MethodCallExpr)) target = enc;
            target.replace(arg);
        }
        return LexicalPreservingPrinter.print(cu);
    }

    /** Marker for "apply this rule to every method" (used by --try-all). */
    public static final java.util.Set<String> ALL = java.util.Collections.unmodifiableSet(new java.util.HashSet<>());

    static String replayPermutations(String source, String cls, java.util.Map<String, String> permutations) {
        java.util.List<java.util.Map.Entry<String, String>> mine = permutations.entrySet().stream()
                .filter(e -> e.getKey().startsWith(cls + ".")).toList();
        if (mine.isEmpty()) return source;
        ParserConfiguration cfg = new ParserConfiguration().setLanguageLevel(ParserConfiguration.LanguageLevel.JAVA_8);
        CompilationUnit cu = new JavaParser(cfg).parse(source).getResult()
                .orElseThrow(() -> new IllegalArgumentException("cannot parse source"));
        LexicalPreservingPrinter.setup(cu);
        boolean changed = false;
        for (var e : mine) {
            String k = e.getKey();
            int dot = k.indexOf('.'), paren = k.indexOf('(');
            for (MethodDeclaration m : cu.findAll(MethodDeclaration.class)) {
                if (m.getBody().isPresent() && sameMethod(m, k.substring(dot + 1, paren), k.substring(paren))) {
                    // Edit a detached, pretty-printed copy, then swap it in: the lexical printer
                    // mangles moved statements.
                    MethodDeclaration copy = new JavaParser(cfg).parseBodyDeclaration(m.toString()).getResult()
                            .orElseThrow().asMethodDeclaration();
                    if (Permuter.replay(copy, e.getValue())) {
                        MethodDeclaration clean = new JavaParser(cfg).parseBodyDeclaration(copy.toString()).getResult()
                                .orElseThrow().asMethodDeclaration();
                        m.replace(clean);
                        changed = true;
                    }
                    break;
                }
            }
        }
        return changed ? LexicalPreservingPrinter.print(cu) : source;
    }

    private static java.util.function.Predicate<MethodDeclaration> selector(String cls, java.util.Set<String> keys) {
        return m -> keys == ALL || keys != null && keys.stream().anyMatch(k -> {
            int dot = k.indexOf('.'), paren = k.indexOf('(');
            return k.substring(0, dot).equals(cls) && sameMethod(m, k.substring(dot + 1, paren), k.substring(paren));
        });
    }

    /** Rewrites every .java file under {@code srcDir} in place; returns how many changed. */
    public static int rewriteDir(Path srcDir) throws IOException {
        int n = 0;
        List<Path> files;
        try (Stream<Path> s = Files.walk(srcDir)) {
            files = s.filter(p -> p.toString().endsWith(".java")).sorted().toList();
        }
        for (Path p : files) {
            String before = Files.readString(p, StandardCharsets.UTF_8);
            String after = rewrite(before);
            if (!after.equals(before)) {
                Files.writeString(p, after, StandardCharsets.UTF_8);
                n++;
            }
        }
        return n;
    }

    private static boolean rewriteReturns(MethodDeclaration m) {
        boolean isBoolean = m.getType().isPrimitiveType()
                && m.getType().asPrimitiveType().getType() == com.github.javaparser.ast.type.PrimitiveType.Primitive.BOOLEAN;
        boolean changed = false;
        while (true) {
            Optional<ReturnStmt> target = m.findFirst(ReturnStmt.class,
                    r -> ownMethod(r) == m && r.getExpression().isPresent() && needsRewrite(r.getExpression().get(), isBoolean));
            if (target.isEmpty()) return changed;
            ReturnStmt r = target.get();
            Expression e = unwrap(r.getExpression().get());
            IfStmt replacement;
            if (e instanceof ConditionalExpr c) {
                replacement = new IfStmt(unwrap(c.getCondition()).clone(),
                        block(new ReturnStmt(unwrap(c.getThenExpr()).clone())),
                        block(new ReturnStmt(unwrap(c.getElseExpr()).clone())));
            } else {
                replacement = new IfStmt(e.clone(),
                        block(new ReturnStmt(new BooleanLiteralExpr(true))),
                        block(new ReturnStmt(new BooleanLiteralExpr(false))));
            }
            r.replace(replacement);
            changed = true;
        }
    }

    /**
     * javac 1.4.2 (the original's compiler) used {@code iinc} only for increments of -128..127;
     * newer javac also uses it for larger ones. {@code x = x + c} compiles the 1.4.2 way.
     */
    private static boolean explicitLargeIncrements(MethodDeclaration m) {
        java.util.Set<String> intLocals = new java.util.HashSet<>();
        for (var p : m.getParameters()) if (p.getType().asString().equals("int")) intLocals.add(p.getNameAsString());
        for (var v : m.findAll(com.github.javaparser.ast.body.VariableDeclarator.class)) {
            if (v.getType().asString().equals("int")) intLocals.add(v.getNameAsString());
        }
        boolean changed = false;
        for (var a : m.findAll(com.github.javaparser.ast.expr.AssignExpr.class)) {
            var op = a.getOperator();
            if (op != com.github.javaparser.ast.expr.AssignExpr.Operator.PLUS
                    && op != com.github.javaparser.ast.expr.AssignExpr.Operator.MINUS) continue;
            if (!(a.getTarget() instanceof com.github.javaparser.ast.expr.NameExpr n) || !intLocals.contains(n.getNameAsString())) continue;
            Integer c = intValue(a.getValue());
            if (c == null) continue;
            long inc = op == com.github.javaparser.ast.expr.AssignExpr.Operator.PLUS ? c : -(long) c;
            if (inc >= -128 && inc <= 127) continue;
            BinaryExpr.Operator bop = op == com.github.javaparser.ast.expr.AssignExpr.Operator.PLUS
                    ? BinaryExpr.Operator.PLUS : BinaryExpr.Operator.MINUS;
            a.replace(new com.github.javaparser.ast.expr.AssignExpr(n.clone(),
                    new BinaryExpr(n.clone(), a.getValue().clone(), bop), com.github.javaparser.ast.expr.AssignExpr.Operator.ASSIGN));
            changed = true;
        }
        return changed;
    }

    private static boolean needsRewrite(Expression expr, boolean isBoolean) {
        Expression e = unwrap(expr);
        if (e instanceof ConditionalExpr) return true;
        if (!isBoolean) return false;
        if (e instanceof UnaryExpr u) return u.getOperator() == UnaryExpr.Operator.LOGICAL_COMPLEMENT;
        if (e instanceof BinaryExpr b) {
            switch (b.getOperator()) {
                case EQUALS: case NOT_EQUALS: case LESS: case LESS_EQUALS: case GREATER: case GREATER_EQUALS:
                case AND: case OR:
                    return true;
                default:
                    return false;
            }
        }
        return false;
    }

    /**
     * For an if/else chain that ends a void method, make each branch end where javac would
     * otherwise jump to the method's return (the original has a return there instead).
     */
    private static boolean addTailReturns(MethodDeclaration m) {
        BlockStmt body = m.getBody().get();
        if (body.getStatements().isEmpty()) return false;
        Statement last = body.getStatements().getLast().get();
        boolean changed = false;
        while (last instanceof IfStmt s && s.getElseStmt().isPresent()) {
            changed |= tail(s.getThenStmt(), s::setThenStmt);
            last = s.getElseStmt().get();
            if (last instanceof IfStmt e && e.getElseStmt().isEmpty()) {
                changed |= tail(e.getThenStmt(), e::setThenStmt);
            }
        }
        return changed;
    }

    /**
     * Ends {@code st} with a return wherever control would fall off its end. A trailing if
     * without else gets the return inside its then-branch: its false path is a conditional
     * jump straight to the method's return in both javac's and the original's code.
     */
    private static boolean tail(Statement st, java.util.function.Consumer<Statement> replace) {
        if (st instanceof IfStmt s) {
            boolean c = tail(s.getThenStmt(), s::setThenStmt);
            if (s.getElseStmt().isPresent()) c |= tail(s.getElseStmt().get(), s::setElseStmt);
            return c;
        }
        BlockStmt b;
        if (st instanceof BlockStmt bs) {
            b = bs;
        } else {
            b = block(st.clone());
            replace.accept(b);
        }
        if (b.getStatements().isEmpty()) {
            b.addStatement(new ReturnStmt());
            return true;
        }
        Statement last = b.getStatements().getLast().get();
        if (last instanceof ReturnStmt || last instanceof ThrowStmt) return false;
        if (last instanceof IfStmt s) {
            boolean c = tail(s.getThenStmt(), s::setThenStmt);
            if (s.getElseStmt().isPresent()) c |= tail(s.getElseStmt().get(), s::setElseStmt);
            return c;
        }
        b.addStatement(new ReturnStmt());
        return true;
    }

    private static MethodDeclaration ownMethod(Node n) {
        return n.findAncestor(MethodDeclaration.class).orElse(null);
    }

    private static Expression unwrap(Expression e) {
        while (e instanceof EnclosedExpr en) e = en.getInner();
        return e;
    }

    private static BlockStmt block(Statement s) {
        return new BlockStmt(new NodeList<>(s));
    }
}
