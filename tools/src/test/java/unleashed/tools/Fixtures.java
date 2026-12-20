package unleashed.tools;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.jar.Attributes;
import java.util.jar.JarEntry;
import java.util.jar.JarOutputStream;
import java.util.jar.Manifest;
import javax.tools.FileObject;
import javax.tools.ForwardingJavaFileManager;
import javax.tools.JavaCompiler;
import javax.tools.JavaFileManager;
import javax.tools.JavaFileObject;
import javax.tools.SimpleJavaFileObject;
import javax.tools.ToolProvider;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.tree.ClassNode;

/** Test helpers: compile small Java sources in memory. */
final class Fixtures {
    private Fixtures() {}

    /** Compiles sources (class name -> code). Returns internal name -> class bytes. */
    static Map<String, byte[]> compile(Map<String, String> sources, boolean debug) {
        JavaCompiler javac = ToolProvider.getSystemJavaCompiler();
        Map<String, ByteArrayOutputStream> out = new HashMap<>();
        List<JavaFileObject> units = new ArrayList<>();
        sources.forEach((name, code) -> units.add(new SimpleJavaFileObject(
                URI.create("string:///" + name.replace('.', '/') + ".java"), JavaFileObject.Kind.SOURCE) {
            @Override
            public CharSequence getCharContent(boolean ignore) {
                return code;
            }
        }));
        JavaFileManager fm = new ForwardingJavaFileManager<>(javac.getStandardFileManager(null, null, null)) {
            @Override
            public JavaFileObject getJavaFileForOutput(Location l, String className, JavaFileObject.Kind k, FileObject s) {
                return new SimpleJavaFileObject(URI.create("mem:///" + className.replace('.', '/') + ".class"), k) {
                    @Override
                    public OutputStream openOutputStream() {
                        ByteArrayOutputStream b = new ByteArrayOutputStream();
                        out.put(className.replace('.', '/'), b);
                        return b;
                    }
                };
            }
        };
        List<String> opts = List.of("--release", "8", debug ? "-g" : "-g:none", "-nowarn");
        if (!javac.getTask(null, fm, null, opts, null, units).call()) {
            throw new IllegalStateException("fixture did not compile");
        }
        Map<String, byte[]> result = new HashMap<>();
        out.forEach((k, v) -> result.put(k, v.toByteArray()));
        return result;
    }

    static ClassNode node(byte[] bytes) {
        ClassNode n = new ClassNode();
        new ClassReader(bytes).accept(n, 0);
        return n;
    }

    private static final long FIXED_TIME = 946684800000L; // 2000-01-01

    static Path jar(Path file, Map<String, byte[]> classes, String midletClass) throws IOException {
        Manifest mf = new Manifest();
        mf.getMainAttributes().put(Attributes.Name.MANIFEST_VERSION, "1.0");
        if (midletClass != null) mf.getMainAttributes().putValue("MIDlet-1", "Game, /icon.png, " + midletClass);
        // Fixed entry times, so building the same jar twice gives the same bytes (and SHA-1).
        try (JarOutputStream jo = new JarOutputStream(Files.newOutputStream(file))) {
            JarEntry me = new JarEntry("META-INF/MANIFEST.MF");
            me.setTime(FIXED_TIME);
            jo.putNextEntry(me);
            mf.write(jo);
            jo.closeEntry();
            for (var e : new java.util.TreeMap<>(classes).entrySet()) {
                JarEntry je = new JarEntry(e.getKey() + ".class");
                je.setTime(FIXED_TIME);
                jo.putNextEntry(je);
                jo.write(e.getValue());
                jo.closeEntry();
            }
            JarEntry data = new JarEntry("data/1");
            data.setTime(FIXED_TIME);
            jo.putNextEntry(data);
            jo.write(new byte[] {1, 2, 3});
            jo.closeEntry();
        }
        return file;
    }
}
