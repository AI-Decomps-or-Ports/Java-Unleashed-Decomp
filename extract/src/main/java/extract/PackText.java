package extract;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/** Reads indexed resource packs and their two text table formats. */
public final class PackText {
    private static final int MAX_RESOURCE_BYTES = 64 * 1024 * 1024;

    private PackText() {}

    /** The flag is -1 for a zero-length stored entry (there is no flag byte). */
    public record Entry(int flags, byte[] data) {}

    /** Read exactly the named JAR resource, with a bound on decompressed size. */
    public static byte[] readResource(ZipFile zip, String name) throws IOException {
        if (name.startsWith("/")) {
            name = name.substring(1);
        }
        ZipEntry entry = zip.getEntry(name);
        if (entry == null || entry.isDirectory()) {
            throw new IOException("Missing JAR resource: " + name);
        }
        if (entry.getSize() > MAX_RESOURCE_BYTES) {
            throw new IOException("Resource too large: " + name);
        }
        try (InputStream in = zip.getInputStream(entry)) {
            byte[] bytes = in.readNBytes(MAX_RESOURCE_BYTES + 1);
            if (bytes.length > MAX_RESOURCE_BYTES) {
                throw new IOException("Resource too large: " + name);
            }
            return bytes;
        }
    }

    /**
     * Open the pack and concatenate its segment entry lists in global ID order.
     * Offsets are absolute from each segment file's start, not data-relative.
     */
    public static List<Entry> readPack(ZipFile zip, String name) throws IOException {
        byte[] base = readResource(zip, name);
        Cursor head = new Cursor(base);
        int count = head.u16();
        int segmentCount = head.u16();
        if (count > Short.MAX_VALUE || segmentCount == 0 || segmentCount > Short.MAX_VALUE
                || segmentCount > head.remaining() / 2) {
            throw new IOException("Invalid pack header: " + name);
        }

        int[] first = new int[segmentCount + 1];
        for (int i = 0; i < segmentCount; i++) {
            first[i] = head.u16();
            if (first[i] > count || (i == 0 ? first[i] != 0 : first[i] < first[i - 1])) {
                throw new IOException("Invalid first entry ID for segment " + i + ": " + name);
            }
        }
        first[segmentCount] = count;

        List<Entry> result = new ArrayList<>(count);
        long totalPayload = 0;
        for (int segment = 0; segment < segmentCount; segment++) {
            String part = segment == 0 ? name : name + "." + segment;
            byte[] bytes = segment == 0 ? base : readResource(zip, part);
            Cursor table = segment == 0 ? head : new Cursor(bytes);
            int spanCount = first[segment + 1] - first[segment];
            if (spanCount + 1 > table.remaining() / 4) {
                throw new IOException("Truncated offset table: " + part);
            }

            int tableEnd = table.position + (spanCount + 1) * 4;
            int start = table.i32();
            if (start < tableEnd || start > bytes.length) {
                throw new IOException("Invalid first entry offset: " + part);
            }
            for (int local = 0; local < spanCount; local++) {
                int end = table.i32();
                if (end < start || end > bytes.length) {
                    throw new IOException("Invalid entry offsets: " + part
                            + ", global ID " + (first[segment] + local));
                }
                int len = end - start;
                totalPayload += len;
                if (totalPayload > MAX_RESOURCE_BYTES) {
                    throw new IOException("Pack too large: " + name);
                }
                if (len == 0) {
                    result.add(new Entry(-1, new byte[0]));
                } else {
                    result.add(new Entry(bytes[start] & 0xff,
                            Arrays.copyOfRange(bytes, start + 1, end)));
                }
                start = end;
            }
        }
        return List.copyOf(result);
    }

    /** Raw u8 count + repeated u8 byte length / UTF-8 bytes (resource 0). */
    public static List<String> readStringTable(byte[] bytes) throws IOException {
        Cursor in = new Cursor(bytes);
        int count = in.u8();
        List<String> result = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            result.add(in.utf8(in.u8()));
        }
        return List.copyOf(result);
    }

    /** Read the language pack entry payload. Empty texts are null, as in the reader. */
    public static List<String> readTextPack(byte[] payload) throws IOException {
        Cursor in = new Cursor(payload);
        int count = in.i32();
        if (count < 0 || count > in.remaining() / 4) {
            throw new IOException("Invalid text table count");
        }
        int[] ends = new int[count + 1];
        for (int i = 1; i <= count; i++) {
            ends[i] = in.i32();
            if (ends[i] < ends[i - 1]) {
                throw new IOException("Descending text end offset at ID " + (i - 1));
            }
        }
        if (ends[count] > in.remaining()) {
            throw new IOException("Text block longer than payload");
        }
        List<String> result = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            int len = ends[i + 1] - ends[i];
            result.add(len == 0 ? null : in.utf8(len));
        }
        // List.copyOf disallows nulls; preserve the distinct missing-text state.
        return Collections.unmodifiableList(result);
    }

    /**
     * Emit stable UTF-8 lines: numeric ID, TAB, quoted/escaped string or null.
     * Each string (including embedded tabs/newlines) can be read back as JSON.
     */
    public static void writeText(Path path, List<String> strings) throws IOException {
        try (BufferedWriter out = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
            for (int i = 0; i < strings.size(); i++) {
                out.write(Integer.toString(i));
                out.write('\t');
                String value = strings.get(i);
                out.write(value == null ? "null" : quote(value));
                out.write('\n');
            }
        }
    }

    private static String quote(String text) {
        StringBuilder s = new StringBuilder("\"");
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            switch (c) {
                case '"' -> s.append("\\\"");
                case '\\' -> s.append("\\\\");
                case '\n' -> s.append("\\n");
                case '\r' -> s.append("\\r");
                case '\t' -> s.append("\\t");
                case '\b' -> s.append("\\b");
                case '\f' -> s.append("\\f");
                default -> {
                    if (c < 32 || c == 0x7f) {
                        s.append(String.format("\\u%04x", (int) c));
                    } else {
                        s.append(c);
                    }
                }
            }
        }
        return s.append('"').toString();
    }

    /** Parse a typed-array payload into its declared Java primitive array type. */
    public static Object readArray(byte[] payload) throws IOException {
        return readArray(new Cursor(payload), 0);
    }

    private static Object readArray(Cursor in, int depth) throws IOException {
        if (depth > 2) {
            throw new IOException("Typed array nested deeper than three dimensions");
        }
        int descriptor = in.u8();
        int selector = descriptor >>> 4;
        int type = descriptor & 7;
        int count = (descriptor & 8) != 0 ? in.u16() : in.u8();

        if (type == 0) {
            in.require(count);
            byte[] values = new byte[count];
            for (int i = 0; i < count; i++) {
                values[i] = (byte) in.u8();
            }
            return values;
        }
        if (type == 1) {
            in.require(count * (selector == 0 ? 1 : 2));
            short[] values = new short[count];
            for (int i = 0; i < count; i++) {
                values[i] = selector == 0 ? (byte) in.u8() : (short) in.u16();
            }
            return values;
        }
        if (type == 2) {
            in.require(count * (selector == 0 ? 1 : selector == 1 ? 2 : 4));
            int[] values = new int[count];
            for (int i = 0; i < count; i++) {
                values[i] = selector == 0 ? (byte) in.u8()
                        : selector == 1 ? (short) in.u16() : in.i32();
            }
            return values;
        }

        // The visible reader declares either a 2D or 3D ragged primitive array.
        // Every child carries its own array descriptor.
        in.require(count * 2); // Every child occupies at least descriptor + count.
        Class<?> scalar = switch (type & 3) {
            case 0 -> byte.class;
            case 1 -> short.class;
            default -> int.class;
        };
        Class<?> childType = Array.newInstance(scalar, new int[selector == 2 ? 1 : 2]).getClass();
        Object[] values = (Object[]) Array.newInstance(childType, count);
        for (int i = 0; i < count; i++) {
            Object child = readArray(in, depth + 1);
            if (!childType.isInstance(child)) {
                throw new IOException("Typed-array child does not match declared type");
            }
            values[i] = child;
        }
        return values;
    }

    private static final class Cursor {
        final byte[] data;
        int position;

        Cursor(byte[] data) {
            this.data = data;
        }

        int remaining() {
            return data.length - position;
        }

        void require(int n) throws IOException {
            if (n < 0 || n > remaining()) {
                throw new IOException("Truncated data at byte " + position + " (need " + n + ")");
            }
        }

        int u8() throws IOException {
            require(1);
            return data[position++] & 0xff;
        }

        int u16() throws IOException {
            return u8() | (u8() << 8);
        }

        int i32() throws IOException {
            return u8() | (u8() << 8) | (u8() << 16) | (u8() << 24);
        }

        String utf8(int count) throws IOException {
            require(count);
            try {
                String s = StandardCharsets.UTF_8.newDecoder()
                        .onMalformedInput(CodingErrorAction.REPORT)
                        .onUnmappableCharacter(CodingErrorAction.REPORT)
                        .decode(ByteBuffer.wrap(data, position, count)).toString();
                position += count;
                return s;
            } catch (CharacterCodingException e) {
                throw new IOException("Malformed UTF-8 at byte " + position, e);
            }
        }
    }
}
