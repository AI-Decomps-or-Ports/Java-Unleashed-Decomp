package extract;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Comparator;
import javax.imageio.ImageIO;

/** All fixtures are invented byte sequences, never retail game data. */
public final class SpriteDecoderTest {
    private SpriteDecoderTest() {}

    public static void main(String[] args) throws IOException {
        run();
        System.out.println("SpriteDecoderTest passed");
    }

    public static void run() throws IOException {
        testEncodings();
        testPalettes();
        testModuleAndFrame();
        testAtlases();
        reject(() -> SpriteDecoder.parse(new byte[2]));
        reject(() -> SpriteDecoder.parse(fixture(0x8888, 0x7777, 2, 1, new int[]{-1}, bytes(0, 0))));
        reject(() -> SpriteDecoder.parse(fixture(0x8888, 0x5602, 2, 1, new int[]{-1}, bytes(0))).moduleImage(0, 0));
        reject(() -> SpriteDecoder.parse(fixture(0x8888, 0x5602, 2, 1, new int[]{-1}, bytes(0, 1))).moduleImage(0, 0));
    }

    private static void testEncodings() throws IOException {
        int[] palette = {11, 22, 33, 44};
        pixels(0x64f0, palette, bytes(9, 2), 22, 22, 22, 33); // low two bits = index, upper bits + 1 = run
        pixels(0x27f1, palette, bytes(0, 130, 3, 1), 11, 44, 44, 22);
        pixels(0x56f2, palette, bytes(2, 3, 130, 0, 1), 44, 44, 11, 22);
        pixels(0x1600, palette, bytes(0x12, 0x30), 22, 33, 44);
        pixels(0x0400, palette, bytes(0x1b), 11, 22, 33, 44);
        pixels(0x0200, palette, bytes(0xa0), 22, 11, 22, 11, 11);
        pixels(0x5602, palette, bytes(0, 3, 2), 11, 44, 33);
        reject(() -> SpriteDecoder.decodePixels(bytes(0xa0), palette, 0x5602, 1));
        reject(() -> SpriteDecoder.decodePixels(bytes(130), palette, 0x56f2, 2));
    }

    private static void pixels(int encoding, int[] colors, byte[] input, int... expected) throws IOException {
        check(Arrays.equals(SpriteDecoder.decodePixels(input, colors, encoding, expected.length), expected),
                "pixel encoding 0x" + Integer.toHexString(encoding));
    }

    private static void testPalettes() throws IOException {
        color(0x8888, 0x12345678, 0x12345678);
        color(0x4444, 0x1234, 0x11223344);
        color(0x5515, 0x83e0, 0xff00f800);
        color(0x6505, 0xf81f, 0xfff800f8);
    }

    private static void color(int tag, int packed, int argb) throws IOException {
        SpriteDecoder sprite = SpriteDecoder.parse(fixture(tag, 0x5602, 1, 1, new int[]{packed}, bytes(0)));
        check(sprite.moduleImage(0, 0).getRGB(0, 0) == argb,
                "palette encoding 0x" + Integer.toHexString(tag));
    }

    private static void testModuleAndFrame() throws IOException {
        SpriteDecoder sprite = SpriteDecoder.parse(fixture(0x8888, 0x5602, 2, 1,
                new int[]{0xffff0000, 0xff00ff00}, bytes(0, 1)));
        check(sprite.moduleCount() == 1 && sprite.frameCount() == 0 && sprite.paletteCount() == 1,
                "sprite counts");
        BufferedImage image = new BufferedImage(3, 3, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = image.createGraphics();
        try {
            sprite.paintModule(g, 0, 0, 0, 0, 1);
            sprite.paintModule(g, 0, 0, 2, 0, 4);
        } finally { g.dispose(); }
        check(image.getRGB(0, 0) == 0xff00ff00 && image.getRGB(1, 0) == 0xffff0000, "flip X");
        check(image.getRGB(2, 0) == 0xffff0000 && image.getRGB(2, 1) == 0xff00ff00, "rotate CW");
    }

    private static void testAtlases() throws IOException {
        SpriteDecoder sprite = SpriteDecoder.parse(fixture(0x8888, 0x5602, 2, 1,
                new int[]{0x005533cc, 0x7f33cc55}, bytes(0, 1)));
        Path temp = Files.createTempDirectory("sprite-fixture-");
        try {
            check(sprite.writeSheets(temp, "test") == 1, "atlas page count");
            BufferedImage sheet = ImageIO.read(temp.resolve("test-p0-0.png").toFile());
            check(sheet.getWidth() == 2 && sheet.getHeight() == 1, "atlas size");
            check(sheet.getRGB(0, 0) == 0x005533cc && sheet.getRGB(1, 0) == 0x7f33cc55,
                    "transparent color values preserved");
            check(Files.readString(temp.resolve("test.json")).contains("\"id\":0,\"page\":0"),
                    "module atlas coordinates");
        } finally {
            try (var paths = Files.walk(temp)) {
                for (Path path : paths.sorted(Comparator.reverseOrder()).toList()) Files.deleteIfExists(path);
            }
        }
    }

    private static byte[] fixture(int paletteTag, int encoding, int w, int h, int[] colors, byte[] data) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        little(out, 0, 2); little(out, 0x01000000, 4); little(out, 1, 2);
        out.write(0); out.write(w); out.write(h); // bitmap module
        for (int i = 0; i < 4; i++) little(out, 0, 2); // fmodules, frames, aframes, animations
        little(out, paletteTag, 2); out.write(1); out.write(colors.length);
        for (int color : colors) little(out, color, paletteTag == 0x8888 ? 4 : 2);
        little(out, encoding, 2); little(out, data.length, 2); out.writeBytes(data);
        return out.toByteArray();
    }

    private static void little(ByteArrayOutputStream out, int number, int n) {
        for (int i = 0; i < n; i++) out.write(number >>> (8 * i));
    }
    private static byte[] bytes(int... input) {
        byte[] out = new byte[input.length];
        for (int i = 0; i < input.length; i++) out[i] = (byte) input[i];
        return out;
    }
    private static void check(boolean valid, String message) {
        if (!valid) throw new AssertionError(message);
    }
    @FunctionalInterface private interface Checked { void run() throws IOException; }
    private static void reject(Checked action) throws IOException {
        try { action.run(); } catch (IOException expected) { return; }
        throw new AssertionError("Malformed sprite data accepted");
    }
}
