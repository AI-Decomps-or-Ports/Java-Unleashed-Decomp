package extract;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/** Standalone tests built exclusively from invented pack and text bytes. */
public final class PackTextTest {
    private PackTextTest() {}

    public static void main(String[] args) throws IOException {
        run();
        System.out.println("PackTextTest passed");
    }

    public static void run() throws IOException {
        testPacks();
        testText();
        testArrays();
    }

    private static void testPacks() throws IOException {
        Path file = Files.createTempFile("synthetic-pack-test", ".zip");
        try {
            try (ZipOutputStream zip = new ZipOutputStream(Files.newOutputStream(file))) {
                // Three entries, split across two files. The base resource's
                // first data byte is at 16, whereas the next segment's is at 12.
                ByteBuffer base = le(19);
                base.putShort((short) 3).putShort((short) 2);
                base.putShort((short) 0).putShort((short) 1);
                base.putInt(16).putInt(19).put(bytes(7, 0x48, 0x69));
                put(zip, "synthetic", base.array());
                ByteBuffer second = le(15);
                second.putInt(12).putInt(12).putInt(15).put(bytes(2, 3, 4));
                put(zip, "synthetic.1", second.array());

                // An offset preceding the table and a descending offset
                // must be rejected, not read as entry flag or payload.
                ByteBuffer early = le(15);
                early.putShort((short) 1).putShort((short) 1).putShort((short) 0)
                        .putInt(3).putInt(15).put((byte) 0);
                put(zip, "early", early.array());
                ByteBuffer falling = le(16);
                falling.putShort((short) 1).putShort((short) 1).putShort((short) 0)
                        .putInt(16).putInt(15).putShort((short) 0);
                put(zip, "falling", falling.array());
            }
            try (ZipFile zip = new ZipFile(file.toFile())) {
                List<PackText.Entry> entries = PackText.readPack(zip, "/synthetic");
                check(entries.size() == 3, "global entry count");
                check(entries.get(0).flags() == 7
                        && Arrays.equals(entries.get(0).data(), bytes(0x48, 0x69)), "first flag/payload");
                check(entries.get(1).flags() == -1 && entries.get(1).data().length == 0, "empty entry");
                check(entries.get(2).flags() == 2
                        && Arrays.equals(entries.get(2).data(), bytes(3, 4)), "second segment offsets");
                reject(() -> PackText.readPack(zip, "early"));
                reject(() -> PackText.readPack(zip, "falling"));
                reject(() -> PackText.readPack(zip, "missing"));
            }
        } finally {
            Files.deleteIfExists(file);
        }
    }

    private static void testText() throws IOException {
        List<String> table = PackText.readStringTable(bytes(3, 2, 0xc3, 0xa9, 0, 1, 'z'));
        check(table.equals(List.of("é", "", "z")), "UTF-8 byte lengths / empty string");
        // Includes a multibyte character, embedded newline, tab, quote,
        // missing text, then a string with a backslash and control byte.
        byte[] data = "é\n\t\"\\\u0001".getBytes(StandardCharsets.UTF_8);
        ByteBuffer lang = le(16 + data.length);
        lang.putInt(3).putInt(5).putInt(5).putInt(data.length).put(data);
        List<String> language = PackText.readTextPack(lang.array());
        check(language.equals(Arrays.asList("é\n\t\"", null, "\\\u0001")), "language offsets");

        Path file = Files.createTempFile("synthetic-text-test", ".txt");
        try {
            PackText.writeText(file, language);
            String expect = "0\t\"é\\n\\t\\\"\"\n1\tnull\n2\t\"\\\\\\u0001\"\n";
            check(Files.readString(file, StandardCharsets.UTF_8).equals(expect), "UTF-8 reversible export");
        } finally {
            Files.deleteIfExists(file);
        }

        reject(() -> PackText.readStringTable(bytes(1, 2, 0x61)));
        reject(() -> PackText.readStringTable(bytes(1, 1, 0xc3)));
        reject(() -> PackText.readTextPack(le(12).putInt(2).putInt(2).putInt(1).array()));
        reject(() -> PackText.readTextPack(le(8).putInt(1).putInt(1).array()));
    }

    private static void testArrays() throws IOException {
        check(Arrays.equals((byte[]) PackText.readArray(bytes(0, 2, 0xff, 2)),
                new byte[]{-1, 2}), "signed byte array");
        check(Arrays.equals((short[]) PackText.readArray(bytes(1, 2, 0x80, 0x7f)),
                new short[]{-128, 127}), "widened signed byte");
        check(Arrays.equals((short[]) PackText.readArray(bytes(0x11, 2, 0xfd, 0xff, 0x2c, 1)),
                new short[]{-3, 300}), "little-endian signed short");
        check(Arrays.equals((int[]) PackText.readArray(bytes(0x12, 1, 0, 0x80)), new int[]{-32768}),
                "widened signed short");
        check(Arrays.equals((int[]) PackText.readArray(bytes(0x22, 1, 0, 0, 0, 0x80)),
                new int[]{Integer.MIN_VALUE}), "little-endian signed int");
        check(Arrays.equals((short[]) PackText.readArray(bytes(0x19, 1, 0, 0x34, 0x12)),
                new short[]{0x1234}), "16-bit length");
        short[][] ragged = (short[][]) PackText.readArray(bytes(0x25, 2, 1, 1, 0xff, 0x11, 1, 0x2c, 1));
        check(Arrays.deepEquals(ragged, new short[][]{{-1}, {300}}), "ragged short arrays");
        int[][][] nested = (int[][][]) PackText.readArray(bytes(0x36, 1, 0x26, 1, 2, 1, 9));
        check(Arrays.deepEquals(nested, new int[][][]{{{9}}}), "3D int array");
        reject(() -> PackText.readArray(bytes(0x22, 1, 0)));
        reject(() -> PackText.readArray(bytes(0x25, 1, 0, 0)));
    }

    private static ByteBuffer le(int size) {
        return ByteBuffer.allocate(size).order(ByteOrder.LITTLE_ENDIAN);
    }

    private static byte[] bytes(int... ints) {
        byte[] data = new byte[ints.length];
        for (int i = 0; i < ints.length; i++) {
            data[i] = (byte) ints[i];
        }
        return data;
    }

    private static void put(ZipOutputStream zip, String name, byte[] data) throws IOException {
        zip.putNextEntry(new ZipEntry(name));
        zip.write(data);
        zip.closeEntry();
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    @FunctionalInterface
    private interface ThrowingAction {
        void run() throws IOException;
    }

    private static void reject(ThrowingAction action) throws IOException {
        try {
            action.run();
            throw new AssertionError("Malformed input accepted");
        } catch (IOException expected) {
            // Expected.
        }
    }
}
