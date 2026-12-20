package extract;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.imageio.ImageIO;

/** Desktop-only, finite-grid export. Inputs are entry payloads from the user's archive. */
public final class TilemapDecoder {
    private TilemapDecoder() {}

    private static final int TILE_SIZE = 16;
    // A malformed dimension record must not trigger an unbounded image allocation.
    private static final long MAX_PIXELS = 64_000_000L;
    private static final int[] COLLISION_COLORS = {0x00000000, 0xFF64748B, 0xFFF59E0B, 0xFFEC4899};

    private record Dimensions(int width, int height) {
        int cells() { return width * height; }
    }

    @FunctionalInterface
    private interface CellValue {
        int at(int i);
    }

    private static int u8(byte value) { return value & 0xFF; }

    private static Dimensions dimensions(byte[] entry) throws IOException {
        if (entry == null || entry.length < 4) {
            throw new IOException("Tile dimensions must have at least four bytes");
        }
        int width = (short)(u8(entry[0]) | u8(entry[1]) << 8);
        int height = (short)(u8(entry[2]) | u8(entry[3]) << 8);
        if (width <= 0 || height <= 0) {
            throw new IOException("Nonpositive tile grid dimensions: " + width + " x " + height);
        }
        if ((long) width * height * TILE_SIZE * TILE_SIZE > MAX_PIXELS) {
            throw new IOException("Tile grid exceeds the " + MAX_PIXELS + " pixel export limit");
        }
        return new Dimensions(width, height);
    }

    private static Path output(Path stem, String extension) throws IOException {
        Path target = stem.resolveSibling(stem.getFileName().toString() + extension);
        Files.createDirectories(target.toAbsolutePath().getParent());
        return target;
    }

    private static void writePng(Path stem, BufferedImage image) throws IOException {
        if (!ImageIO.write(image, "PNG", output(stem, ".png").toFile())) {
            throw new IOException("No PNG writer available");
        }
    }

    /**
     * Export the finite extent of a layer into stem.png plus stem.json.
     * A null attribute array means all flags are zero (Entity.drawLayerTiles);
     * a short non-null array may only omit attributes of empty/missing tiles.
     */
    public static void exportLayer(Path stem, byte[] dimensionEntry, byte[] ids,
                                   byte[] attrs, SpriteDecoder tileset, int palette,
                                   boolean wrapX, boolean wrapY) throws IOException {
        Dimensions d = dimensions(dimensionEntry);
        if (ids == null || tileset == null) {
            throw new IOException("Missing tile IDs or sprite");
        }
        boolean frames = tileset.frameCount() > 0;
        if (palette < 0 || (tileset.paletteCount() > 0 && palette >= tileset.paletteCount())) {
            throw new IOException("Invalid layer palette " + palette);
        }
        BufferedImage image = new BufferedImage(d.width * TILE_SIZE, d.height * TILE_SIZE,
                BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics = image.createGraphics();
        try {
            for (int i = 0; i < d.cells() && i < ids.length; i++) {
                int tile = u8(ids[i]);
                if (tile == 255) continue;
                if (attrs != null && i >= attrs.length) {
                    throw new IOException("Missing attribute byte at nonempty tile index " + i);
                }
                int flags = attrs == null ? 0 : u8(attrs[i]);
                int x = (i % d.width) * TILE_SIZE;
                int y = (i / d.width) * TILE_SIZE;
                try {
                    if (frames) {
                        // The layer reader offsets the frame origin before passing flip flags.
                        if ((flags & 1) != 0) x += TILE_SIZE;
                        if ((flags & 2) != 0) y += TILE_SIZE;
                        tileset.paintFrame(graphics, tile, palette, x, y, flags);
                    } else {
                        tileset.paintModule(graphics, tile, palette, x, y, flags);
                    }
                } catch (IOException e) {
                    throw new IOException("Tile " + i + " (sprite ID " + tile + "): " + e.getMessage(), e);
                }
            }
        } finally {
            graphics.dispose();
        }

        writePng(stem, image);
        try (BufferedWriter out = Files.newBufferedWriter(output(stem, ".json"), StandardCharsets.UTF_8)) {
            out.write("{\n");
            integerField(out, "widthTiles", d.width);
            integerField(out, "heightTiles", d.height);
            integerField(out, "tileWidthPixels", TILE_SIZE);
            integerField(out, "tileHeightPixels", TILE_SIZE);
            integerField(out, "palette", palette);
            integerField(out, "emptyId", 255);
            integerField(out, "sourceIdBytes", ids.length);
            if (attrs != null) integerField(out, "sourceAttributeBytes", attrs.length);
            else out.write("  \"sourceAttributeBytes\": null,\n");
            out.write("  \"indexKind\": \"" + (frames ? "frame" : "module") + "\",\n");
            out.write("  \"wrapX\": " + wrapX + ",\n");
            out.write("  \"wrapY\": " + wrapY + ",\n");
            out.write("  \"tileIds\": ");
            writeGrid(out, d, i -> i < ids.length ? u8(ids[i]) : -1);
            out.write(",\n  \"attributeFlags\": ");
            writeGrid(out, d, i -> attrs == null ? 0 : i < attrs.length ? u8(attrs[i]) : -1);
            out.write("\n}\n");
        }
    }

    /** Export packed 2-bit collision codes as JSON and a synthetic 1-pixel-per-cell PNG. */
    public static void exportCollision(Path stem, byte[] foregroundDimensions, byte[] data)
            throws IOException {
        Dimensions d = dimensions(foregroundDimensions);
        int minimum = (d.cells() + 3) / 4;
        if (data == null || data.length < minimum) {
            throw new IOException("Truncated collision grid: expected at least " + minimum + " bytes");
        }
        BufferedImage image = new BufferedImage(d.width, d.height, BufferedImage.TYPE_INT_ARGB);
        for (int i = 0; i < d.cells(); i++) {
            image.setRGB(i % d.width, i / d.width, COLLISION_COLORS[collisionCode(data, i)]);
        }
        writePng(stem, image);
        try (BufferedWriter out = Files.newBufferedWriter(output(stem, ".json"), StandardCharsets.UTF_8)) {
            out.write("{\n");
            integerField(out, "widthTiles", d.width);
            integerField(out, "heightTiles", d.height);
            integerField(out, "tileWidthPixels", TILE_SIZE);
            integerField(out, "tileHeightPixels", TILE_SIZE);
            integerField(out, "sourceBytes", data.length);
            out.write("  \"pngPixelsPerCell\": 1,\n");
            out.write("  \"pngColorsArgb\": {\"0\":\"#00000000\", \"1\":\"#FF64748B\", "
                    + "\"2\":\"#FFF59E0B\", \"3\":\"#FFEC4899\"},\n");
            out.write("  \"collisionCodes\": ");
            writeGrid(out, d, i -> collisionCode(data, i));
            out.write("\n}\n");
        }
    }

    private static int collisionCode(byte[] data, int index) {
        return (u8(data[index / 4]) >>> (2 * (index % 4))) & 3;
    }

    private static void integerField(BufferedWriter out, String name, int value) throws IOException {
        out.write("  \"" + name + "\": " + value + ",\n");
    }

    // Emit explicit nulls for cells for which no source byte is present, rather than inventing IDs.
    private static void writeGrid(BufferedWriter out, Dimensions d, CellValue values) throws IOException {
        out.write("[\n");
        for (int y = 0; y < d.height; y++) {
            out.write("    [");
            for (int x = 0; x < d.width; x++) {
                if (x != 0) out.write(", ");
                int value = values.at(y * d.width + x);
                out.write(value < 0 ? "null" : Integer.toString(value));
            }
            out.write(y + 1 == d.height ? "]\n" : "],\n");
        }
        out.write("  ]");
    }
}
