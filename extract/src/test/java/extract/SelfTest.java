package extract;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.HexFormat;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
import javax.imageio.ImageIO;

/** Runs dependency-free tests, including a complete invented ZIP fixture. */
public final class SelfTest {
    public static void main(String[] args) throws Exception {
        PackTextTest.run();
        SpriteDecoderTest.main(new String[0]);
        TilemapDecoderTest.main(new String[0]);
        SoundExtractorTest.run();
        integration();
        System.out.println("All extractor synthetic tests passed.");
    }

    private static byte[] hex(String value) {
        return HexFormat.of().parseHex(value.replace(" ", ""));
    }

    private static byte[] pack(byte[]... entries) {
        ByteBuffer header = ByteBuffer.allocate(6 + 4 * (entries.length + 1))
                .order(ByteOrder.LITTLE_ENDIAN);
        header.putShort((short) entries.length).putShort((short) 1).putShort((short) 0);
        int end = header.capacity();
        header.putInt(end);
        for (byte[] entry : entries) header.putInt(end += entry.length);
        ByteArrayOutputStream result = new ByteArrayOutputStream();
        result.writeBytes(header.array());
        for (byte[] entry : entries) result.writeBytes(entry);
        return result.toByteArray();
    }

    private static byte[] entry(byte[] payload) {
        ByteArrayOutputStream result = new ByteArrayOutputStream();
        result.write(0);
        result.writeBytes(payload);
        return result.toByteArray();
    }

    private static void add(ZipOutputStream out, String name, byte[] bytes) throws Exception {
        out.putNextEntry(new ZipEntry(name));
        out.write(bytes);
        out.closeEntry();
    }

    private static void integration() throws Exception {
        Path temp = Files.createTempDirectory("extractor-synthetic-");
        try {
            Path file = temp.resolve("fixture.zip");
            byte[] sprite = entry(hex("0000 00000001 0100 00 0101 0000 0000 0000 0000"
                    + " 8888 0201 0000ffff 00ff00ff 0256 0100 00"));
            byte[] empty = new byte[0];
            // Primary bucket 0: character 65 -> frame 0; collision 66 -> frame 1.
            byte[] map = entry(hex("0107 01410000014201"));
            byte[] language = entry(hex("02000000 03000000 03000000 486579"));
            byte[] sound = entry(hex("0102030405")); // invented bytes, not playable media
            byte[] dimensions = entry(hex("02000100"));
            byte[] ids = entry(hex("00ff"));
            byte[] attrs = entry(hex("0000"));
            byte[] collision = entry(hex("01"));
            try (ZipOutputStream zip = new ZipOutputStream(Files.newOutputStream(file))) {
                add(zip, "0", hex("0103616263"));
                add(zip, "1", pack(empty, empty));
                add(zip, "2", pack(sprite, map));
                add(zip, "3", pack(sound));
                add(zip, "5", pack(sprite, sprite, sprite, sprite));
                add(zip, "7", pack(sprite));
                for (String bank : List.of("8", "9", "10")) add(zip, bank, pack(sprite, sprite));
                for (int i = 12; i <= 19; i++) {
                    add(zip, Integer.toString(i), pack(dimensions, ids, attrs, dimensions,
                            ids, attrs, empty, collision, empty, empty));
                }
                add(zip, "EN", pack(language));
                // Unclassified resources must never be interpreted or exported as content.
                add(zip, "999", hex("010203"));
            }

            Path rejected = temp.resolve("rejected");
            check(Main.run(new String[]{file.toString(), rejected.toString()}) == 1
                    && !Files.exists(rejected), "CLI rejects a non-target digest before writing");
            Path fakeRepo = temp.resolve("checkout");
            Files.createDirectories(fakeRepo.resolve(".git"));
            expectIo(() -> Main.prepareOutput(fakeRepo.resolve("tracked")));
            Path destination = Main.prepareOutput(fakeRepo.resolve("extract/out/local"));
            try (ZipFile zip = new ZipFile(file.toFile())) {
                List<String> errors = Main.extract(zip, destination);
                check(errors.isEmpty(), "integration errors: " + errors);
            }
            check(Files.readString(destination.resolve("text/EN.tsv")).equals("0\t\"Hey\"\n1\tnull\n"),
                    "English text file");
            check(Files.readString(destination.resolve("text/font-charmap.tsv")).contains("0042\t1\ttrue"),
                    "collision glyph lookup row");
            check(java.util.Arrays.equals(Files.readAllBytes(destination.resolve("sounds/sound-0.bin")),
                    hex("0102030405")), "verbatim sound payload");
            check(Files.isRegularFile(destination.resolve("sprites/pack-2-entry-0/pack-2-entry-0-p0-0.png")),
                    "sprite sheet");
            check(ImageIO.read(destination.resolve("tile-layers/pack-12/layer-0.png").toFile()).getRGB(0, 0)
                    == 0xFFFF0000, "default palette");
            check(ImageIO.read(destination.resolve("tile-layers/pack-13/layer-0.png").toFile()).getRGB(0, 0)
                    == 0xFF00FF00, "selected alternate palette");
            check(Files.readString(destination.resolve("tile-layers/pack-12/layer-0.json"))
                    .contains("\"tileIds\""), "tile JSON");
            check(Files.readString(destination.resolve("report.txt")).contains("Errors: 0"),
                    "report summary");
            expectIo(() -> Main.prepareOutput(destination));
        } finally {
            try (var paths = Files.walk(temp)) {
                for (Path path : paths.sorted(Comparator.reverseOrder()).toList()) Files.deleteIfExists(path);
            }
        }
    }

    @FunctionalInterface private interface Operation { void run() throws Exception; }
    private static void expectIo(Operation call) throws Exception {
        try {
            call.run();
            throw new AssertionError("Expected IOException");
        } catch (java.io.IOException expected) {
            // expected
        }
    }

    private static void check(boolean value, String message) {
        if (!value) throw new AssertionError(message);
    }
}
