package unleashed.tools;

import java.util.Map;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.tree.analysis.Analyzer;
import org.objectweb.asm.tree.analysis.AnalyzerException;
import org.objectweb.asm.tree.analysis.BasicValue;
import org.objectweb.asm.tree.analysis.Frame;
import org.objectweb.asm.tree.analysis.SimpleVerifier;

/**
 * Gameloft's optimizer inlined methods, leaving copies such as {@code int b = a;} and
 * {@code (t = this).x = ...}. Decompilers fold those copies away, so the rebuilt code loses the
 * stores. Before decompiling, this wraps each copied value in an opaque marker call
 * ({@code Keep.i(a)}, {@code (T) Keep.a(this)}) that the decompiler cannot fold; the marker is
 * removed from the source afterwards ({@link MatchFix#stripKeeps}).
 */
public final class KeepCopies {
    private KeepCopies() {}

    public static final String OWNER = "Keep";

    public static void apply(ClassNode n) {
        apply(n, Map.of(n.name, n));
    }

    public static void apply(ClassNode n, Map<String, ClassNode> all) {
        apply(n, all, java.util.Set.of());
    }

    /** {@code skip} holds "Class.name(desc)" keys of methods to leave alone. */
    public static void apply(ClassNode n, Map<String, ClassNode> all, java.util.Set<String> skip) {
        for (MethodNode m : n.methods) {
            if (m.instructions.size() == 0 || skip.contains(n.name + "." + m.name + m.desc)) continue;
            Frame<org.objectweb.asm.tree.analysis.SourceValue>[] sources = null;
            try {
                sources = new Analyzer<>(new org.objectweb.asm.tree.analysis.SourceInterpreter()).analyze(n.name, m);
            } catch (AnalyzerException | RuntimeException e) {
                sources = null;
            }
            Frame<BasicValue>[] frames = null;
            try {
                frames = new Analyzer<>(new Hierarchy(all)).analyze(n.name, m);
            } catch (AnalyzerException | RuntimeException e) {
                frames = null;
            }
            AbstractInsnNode[] insns = m.instructions.toArray();
            for (int idx = 0; idx < insns.length; idx++) {
                if (!(insns[idx] instanceof VarInsnNode load) || !isLoad(load.getOpcode())) continue;
                AbstractInsnNode next = real(load.getNext());
                if (next != null && next.getOpcode() == Opcodes.DUP) next = real(next.getNext());
                if (!(next instanceof VarInsnNode store) || store.getOpcode() != load.getOpcode() + (Opcodes.ISTORE - Opcodes.ILOAD)
                        || store.var == load.var) continue;
                InsnList wrap = new InsnList();
                switch (load.getOpcode()) {
                    case Opcodes.ILOAD -> {
                        if (sources == null) continue;
                        Boolean bool = isBoolean(m, sources[idx], load.var);
                        if (bool == null) continue;
                        wrap.add(bool ? new MethodInsnNode(Opcodes.INVOKESTATIC, OWNER, "z", "(Z)Z")
                                : new MethodInsnNode(Opcodes.INVOKESTATIC, OWNER, "i", "(I)I"));
                    }
                    case Opcodes.LLOAD -> wrap.add(new MethodInsnNode(Opcodes.INVOKESTATIC, OWNER, "l", "(J)J"));
                    case Opcodes.FLOAD -> wrap.add(new MethodInsnNode(Opcodes.INVOKESTATIC, OWNER, "f", "(F)F"));
                    case Opcodes.DLOAD -> wrap.add(new MethodInsnNode(Opcodes.INVOKESTATIC, OWNER, "d", "(D)D"));
                    default -> {
                        String type = refType(frames == null ? null : frames[idx], load);
                        if (type == null) continue;
                        wrap.add(new MethodInsnNode(Opcodes.INVOKESTATIC, OWNER, "a", "(Ljava/lang/Object;)Ljava/lang/Object;"));
                        if (!type.equals("java/lang/Object")) wrap.add(new TypeInsnNode(Opcodes.CHECKCAST, type));
                    }
                }
                m.instructions.insert(load, wrap);
            }
        }
    }

    /**
     * Whether the int-category value in {@code var} is a boolean, judged by where it was set:
     * a boolean parameter, field or method result (true), or a number-typed one (false).
     * Null when the evidence disagrees.
     */
    private static Boolean isBoolean(MethodNode m, Frame<org.objectweb.asm.tree.analysis.SourceValue> f, int var) {
        if (f == null) return null;
        boolean sawBool = false, sawInt = false;
        for (AbstractInsnNode def : f.getLocal(var).insns) {
            Character t = null;
            if (def instanceof VarInsnNode st) {
                AbstractInsnNode prev = st.getPrevious();
                while (prev != null && prev.getOpcode() < 0) prev = prev.getPrevious();
                t = producedType(prev);
            }
            if (t == null) continue;
            if (t == 'Z') sawBool = true; else sawInt = true;
        }
        if (f.getLocal(var).insns.isEmpty()) { // a parameter
            int slot = (m.access & Opcodes.ACC_STATIC) != 0 ? 0 : 1;
            for (Type a : Type.getArgumentTypes(m.desc)) {
                if (slot == var) {
                    if (a.getSort() == Type.BOOLEAN) sawBool = true; else sawInt = true;
                }
                slot += a.getSize();
            }
        }
        if (sawBool == sawInt) return null;
        return sawBool;
    }

    private static Character producedType(AbstractInsnNode i) {
        if (i instanceof MethodInsnNode c) return Type.getReturnType(c.desc).getDescriptor().charAt(0);
        if (i instanceof org.objectweb.asm.tree.FieldInsnNode fi && (i.getOpcode() == Opcodes.GETFIELD || i.getOpcode() == Opcodes.GETSTATIC)) {
            return fi.desc.charAt(0);
        }
        if (i == null) return null;
        int op = i.getOpcode();
        if (op == Opcodes.IADD || op == Opcodes.ISUB || op == Opcodes.IMUL || op == Opcodes.IDIV || op == Opcodes.IREM
                || op == Opcodes.ARRAYLENGTH || op == Opcodes.IALOAD || op == Opcodes.SALOAD || op == Opcodes.CALOAD
                || op == Opcodes.BIPUSH || op == Opcodes.SIPUSH || op == Opcodes.ISHL || op == Opcodes.ISHR || op == Opcodes.IUSHR) {
            return 'I';
        }
        return null;
    }

    private static boolean isLoad(int op) {
        return op >= Opcodes.ILOAD && op <= Opcodes.ALOAD;
    }

    private static AbstractInsnNode real(AbstractInsnNode i) {
        while (i != null && (i.getType() == AbstractInsnNode.LINE || i.getType() == AbstractInsnNode.FRAME)) i = i.getNext();
        return i;
    }

    private static String refType(Frame<BasicValue> f, VarInsnNode load) {
        if (f == null) return null;
        BasicValue v = f.getLocal(load.var);
        if (v == null || v.getType() == null) return null;
        Type t = v.getType();
        if (t.getSort() == Type.ARRAY) return t.getDescriptor();
        if (t.getSort() != Type.OBJECT || t.getInternalName().equals("null")) return null;
        return t.getInternalName();
    }

    /** Type merging over the game's own classes; anything else counts as a direct Object subclass. */
    private static final class Hierarchy extends SimpleVerifier {
        private final Map<String, ClassNode> all;

        Hierarchy(Map<String, ClassNode> all) {
            super(Opcodes.ASM9, null, null, null, false);
            this.all = all;
        }

        @Override
        protected boolean isInterface(Type type) {
            ClassNode n = all.get(type.getInternalName());
            return n != null && (n.access & Opcodes.ACC_INTERFACE) != 0;
        }

        @Override
        protected Type getSuperClass(Type type) {
            ClassNode n = all.get(type.getInternalName());
            if (type.getInternalName().equals("java/lang/Object")) return null;
            return Type.getObjectType(n != null && n.superName != null ? n.superName : "java/lang/Object");
        }

        @Override
        protected boolean isAssignableFrom(Type type1, Type type2) {
            if (type1.equals(type2)) return true;
            if (type1.getSort() == Type.OBJECT && type1.getInternalName().equals("java/lang/Object")) return true;
            if (type1.getSort() == Type.ARRAY || type2.getSort() == Type.ARRAY) {
                if (type1.getSort() == Type.ARRAY && type2.getSort() == Type.ARRAY && type1.getDimensions() == type2.getDimensions()) {
                    Type e1 = type1.getElementType(), e2 = type2.getElementType();
                    return e1.getSort() == Type.OBJECT && e2.getSort() == Type.OBJECT && isAssignableFrom(e1, e2);
                }
                return false;
            }
            if (isInterface(type1)) return true;
            for (Type t = type2; t != null; t = getSuperClass(t)) if (t.equals(type1)) return true;
            return false;
        }

        @Override
        protected Class<?> getClass(Type type) {
            throw new UnsupportedOperationException(type.toString());
        }
    }
}
