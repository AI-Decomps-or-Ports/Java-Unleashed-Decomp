package extract;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.imageio.ImageIO;

/** Standalone sprite-entry reader, without any MIDP or game-code dependencies. */
public final class SpriteDecoder {
    private static final int LIMIT_PIXELS = 4_194_304;
    private static final int PAGE_SIZE = 2048;
    private record Module(int type, int width, int height, int color, int[] shape) {}
    private record Component(int id, int x, int y, int palette, int flags) {}
    private record Frame(int first, int count) {}
    private record Position(int id, int page, int x, int y) {}

    private final Module[] modules;
    private final Component[] components;
    private final Frame[] frames;
    private final int[][] palettes;
    private final int pixelFormat;
    private final byte[][] pixels;
    private final Map<Long, BufferedImage> cache = new LinkedHashMap<>(16, .75f, true);
    private int cachePixels;

    private SpriteDecoder(Module[] modules, Component[] components, Frame[] frames,
                          int[][] palettes, int pixelFormat, byte[][] pixels) {
        this.modules = modules;
        this.components = components;
        this.frames = frames;
        this.palettes = palettes;
        this.pixelFormat = pixelFormat;
        this.pixels = pixels;
    }

    private static final class Cursor {
        final byte[] data;
        int pos;
        Cursor(byte[] data) { this.data = data; }
        void need(int n) throws IOException {
            if (n < 0 || n > data.length - pos)
                throw new IOException("Sprite data truncated at byte " + pos + " (need " + n + ")");
        }
        int u8() throws IOException { need(1); return data[pos++] & 255; }
        int s8() throws IOException { return (byte) u8(); }
        int u16() throws IOException { return u8() | u8() << 8; }
        int s16() throws IOException { return (short) u16(); }
        int i32() throws IOException { return u16() | u16() << 16; }
        int count(String what) throws IOException {
            int n = s16();
            if (n < 0) throw new IOException("Negative " + what + " at byte " + (pos - 2));
            return n;
        }
        void skip(int n) throws IOException { need(n); pos += n; }
        byte[] block(int n) throws IOException {
            need(n);
            byte[] bytes = Arrays.copyOfRange(data, pos, pos + n);
            pos += n;
            return bytes;
        }
    }

    public static SpriteDecoder parse(byte[] data) throws IOException {
        Cursor in = new Cursor(data);
        in.skip(2);  // Prefix meaning not established; Sprite.load never checks it.
        int flags = in.i32();
        Module[] modules = new Module[in.count("module count")];
        for (int n = 0; n < modules.length; n++) {
            int tag = in.u8();
            if (tag != 0 && (tag < 0xf9 || tag > 0xff))
                throw new IOException("Unknown sprite module tag 0x" + Integer.toHexString(tag));
            boolean hasColor = tag != 0 && tag != 0xfd;
            int color = hasColor ? in.i32() : 0;
            if (tag == 0 && (flags & 0x20) != 0) in.skip(4); // unused image X/Y
            boolean hasDimensions = tag != 0xf9 && tag != 0xfa;
            int width = hasDimensions ? ((flags & 0x10) == 0 ? in.u8() : in.u16()) : 0;
            int height = hasDimensions ? ((flags & 0x10) == 0 ? in.u8() : in.u16()) : 0;
            int[] shape = new int[tag == 0xfb || tag == 0xfc ? 2 :
                                   tag == 0xf9 || tag == 0xfa ? 4 : 0];
            for (int j = 0; j < shape.length; j++) shape[j] = in.s16();
            if (tag == 0 && (long) width * height > LIMIT_PIXELS)
                throw new IOException("Bitmap module " + n + " exceeds pixel limit");
            modules[n] = new Module(tag, width, height, color, shape);
        }

        Component[] components = new Component[in.count("fmodule count")];
        for (int n = 0; n < components.length; n++) {
            int id = in.u8();
            int x = in.s8();
            int y = in.s8();
            int palette = (flags & 0x4000) != 0 ? in.u8() : -1;
            components[n] = new Component(id, x, y, palette, in.u8());
        }

        int rectCount = 0;
        if ((flags & 0x8000) != 0) {
            rectCount = in.count("frame rectangle count");
            in.skip(rectCount * ((flags & 0x400) == 0 ? 4 : 8));
        }
        Frame[] frames = new Frame[in.count("frame count")];
        int rectIndex = 0;
        for (int n = 0; n < frames.length; n++) {
            int count = in.u8();
            in.skip(1);
            int first = in.s16();
            if (count != 0 && (first < 0 || first > components.length || count > components.length - first))
                throw new IOException("Frame " + n + " component range outside table");
            if ((flags & 0x8000) != 0) {
                rectIndex += in.s8();
                if (rectIndex < 0 || rectIndex > rectCount)
                    throw new IOException("Frame " + n + " rectangle range outside table");
            }
            frames[n] = new Frame(first, count);
        }
        in.skip(frames.length * ((flags & 0x400) == 0 ? 4 : 8));
        int aframeCount = in.count("aframe count");
        // Animation data is indexed in the file but not needed to export modules or tile frames.
        in.skip(aframeCount * 5);
        int animCount = in.count("animation count");
        for (int n = 0; n < animCount; n++) {
            int count = in.u8();
            in.skip(1);
            int first = in.s16();
            if (count != 0 && (first < 0 || first > aframeCount || count > aframeCount - first))
                throw new IOException("Animation " + n + " aframe range outside table");
        }

        int[][] palettes = new int[0][];
        int pixelFormat = 0;
        byte[][] pixels = new byte[modules.length][];
        if (modules.length != 0 && (flags & 0x01000000) != 0 && in.pos < data.length) {
            int colorFormat = in.u16();
            int paletteCount = in.u8();
            int colorCount = in.u8();
            if (colorCount == 0) colorCount = 256;
            if (paletteCount > 16) throw new IOException("Too many sprite palettes: " + paletteCount);
            if (colorFormat != 0x8888 && colorFormat != 0x4444
                    && colorFormat != 0x5515 && colorFormat != 0x6505)
                throw new IOException("Unknown palette format 0x" + Integer.toHexString(colorFormat));
            palettes = new int[paletteCount][colorCount];
            for (int[] palette : palettes) for (int n = 0; n < colorCount; n++) {
                palette[n] = switch (colorFormat) {
                    case 0x8888 -> in.i32();
                    case 0x4444 -> {
                        int v = in.u16();
                        yield ((v >>> 12) & 15) * 17 << 24
                                | ((v >>> 8) & 15) * 17 << 16
                                | ((v >>> 4) & 15) * 17 << 8
                                | (v & 15) * 17;
                    }
                    case 0x5515 -> {
                        int v = in.u16();
                        yield ((v & 0x8000) != 0 ? 0xff000000 : 0)
                                | (v & 0x7c00) << 9 | (v & 0x03e0) << 6 | (v & 31) << 3;
                    }
                    case 0x6505 -> {
                        int v = in.u16();
                        // Sprite.load compares a signed short with an unsigned char;
                        // its intended 0xf81f transparency branch is unreachable.
                        yield 0xff000000 | (v & 0xf800) << 8 | (v & 0x07e0) << 5 | (v & 31) << 3;
                    }
                    default -> throw new AssertionError();
                };
            }
            pixelFormat = in.u16();
            if (pixelFormat != 0x64f0 && pixelFormat != 0x27f1 && pixelFormat != 0x56f2
                    && pixelFormat != 0x1600 && pixelFormat != 0x0400 && pixelFormat != 0x0200
                    && pixelFormat != 0x5602)
                throw new IOException("Unknown sprite pixel format 0x" + Integer.toHexString(pixelFormat));
            for (int n = 0; n < modules.length; n++) {
                int length = (flags & 0x80) != 0 ? in.i32() : in.s16();
                pixels[n] = in.block(length);
            }
        }

        for (int n = 0; n < components.length; n++) {
            Component c = components[n];
            int limit = (c.flags & 16) != 0 ? frames.length : modules.length;
            if (c.id >= limit)
                throw new IOException("Fmodule " + n + " index outside " + ((c.flags & 16) != 0 ? "frame" : "module") + " table");
        }
        for (int n = 0; n < modules.length; n++) {
            Module m = modules[n];
            if (m.type == 0 && m.width != 0 && m.height != 0
                    && (pixels[n] == null || palettes.length == 0))
                throw new IOException("Bitmap module " + n + " lacks indexed image data");
        }
        return new SpriteDecoder(modules, components, frames, palettes, pixelFormat, pixels);
    }

    public int frameCount() { return frames.length; }
    public int moduleCount() { return modules.length; }
    public int paletteCount() { return palettes.length; }

    private Module module(int id) throws IOException {
        if (id < 0 || id >= modules.length) throw new IOException("Module index out of range: " + id);
        return modules[id];
    }

    public BufferedImage moduleImage(int id, int paletteId) throws IOException {
        Module m = module(id);
        if (m.type != 0 || m.width == 0 || m.height == 0) return null;
        if (paletteId < 0 || paletteId >= palettes.length)
            throw new IOException("Sprite palette index out of range: " + paletteId);
        long key = ((long) paletteId << 32) | id;
        BufferedImage image = cache.get(key);
        if (image != null) return image;
        int[] colors = palettes[paletteId];
        int[] argb = decodePixels(pixels[id], colors, pixelFormat, m.width * m.height);
        image = new BufferedImage(m.width, m.height, BufferedImage.TYPE_INT_ARGB);
        image.setRGB(0, 0, m.width, m.height, argb, 0, m.width);
        while (!cache.isEmpty() && cachePixels + argb.length > LIMIT_PIXELS) {
            var iterator = cache.entrySet().iterator();
            BufferedImage old = iterator.next().getValue();
            cachePixels -= old.getWidth() * old.getHeight();
            iterator.remove();
        }
        cache.put(key, image);
        cachePixels += argb.length;
        return image;
    }

    // Bounded by the input block and declared image dimensions. Packed groups may
    // contain unused indices at the very end; only the defined pixel area is emitted.
    static int[] decodePixels(byte[] source, int[] colors, int encoding, int pixelCount) throws IOException {
        if (pixelCount < 0 || pixelCount > LIMIT_PIXELS || colors.length < 1 || colors.length > 256)
            throw new IOException("Invalid pixel count or palette size");
        Cursor in = new Cursor(source);
        int[] output = new int[pixelCount];
        int bits = 32 - Integer.numberOfLeadingZeros(colors.length - 1);
        int mask = (1 << bits) - 1;
        int n = 0;
        while (n < pixelCount) {
            int token = in.u8();
            switch (encoding) {
                case 0x64f0 -> n = repeat(output, n, color(colors, token & mask), (token >>> bits) + 1);
                case 0x27f1 -> {
                    if (token > 127) n = repeat(output, n, color(colors, in.u8()), token - 128);
                    else output[n++] = color(colors, token);
                }
                case 0x56f2 -> {
                    if (token > 127) {
                        for (int j = 0; j < token - 128; j++) {
                            int index = in.u8();
                            if (n < pixelCount) output[n++] = color(colors, index);
                        }
                    } else n = repeat(output, n, color(colors, in.u8()), token);
                }
                case 0x1600, 0x0400, 0x0200, 0x5602 -> {
                    int b = encoding == 0x1600 ? 4 : encoding == 0x0400 ? 2 : encoding == 0x0200 ? 1 : 8;
                    int packedMask = (1 << b) - 1;
                    for (int shift = 8 - b; shift >= 0 && n < pixelCount; shift -= b)
                        output[n++] = color(colors, (token >>> shift) & packedMask);
                }
                default -> throw new IOException("Unsupported pixel encoding 0x" + Integer.toHexString(encoding));
            }
        }
        return output;
    }

    private static int repeat(int[] out, int pos, int argb, int n) {
        int end = pos + Math.min(n, out.length - pos);
        Arrays.fill(out, pos, end, argb);
        return end;
    }

    private static int color(int[] colors, int index) throws IOException {
        if (index >= colors.length) throw new IOException("Palette color index out of range: " + index);
        return colors[index];
    }

    public void paintModule(Graphics2D g, int id, int palette, int x, int y, int flags) throws IOException {
        Module m = module(id);
        if (m.type == 0) {
            BufferedImage image = moduleImage(id, palette);
            if (image == null) return;
            AffineTransform at = new AffineTransform();
            at.translate(x, y);
            if ((flags & 4) != 0) {
                at.translate(m.height, 0);
                at.quadrantRotate(1);
            }
            if ((flags & 1) != 0) {
                at.translate(m.width, 0);
                at.scale(-1, 1);
            }
            if ((flags & 2) != 0) {
                at.translate(0, m.height);
                at.scale(1, -1);
            }
            g.drawImage(image, at, null);
            return;
        }
        Color saved = g.getColor();
        try {
            g.setColor(new Color(m.color)); // MIDP shape color is RGB (alpha discarded).
            switch (m.type) {
                case 0xff -> g.drawRect(x, y, m.width, m.height);
                case 0xfe -> g.fillRect(x, y, m.width, m.height);
                case 0xfc -> g.drawArc(x, y, m.width, m.height, m.shape[0], m.shape[1]);
                case 0xfb -> g.fillArc(x, y, m.width, m.height, m.shape[0], m.shape[1]);
                case 0xfa, 0xf9 -> {
                    int[] xs = {x, x + m.shape[0], x + m.shape[2]};
                    int[] ys = {y, y + m.shape[1], y + m.shape[3]};
                    if (m.type == 0xfa) g.drawPolygon(xs, ys, 3);
                    else g.fillPolygon(xs, ys, 3);
                }
                default -> {} // size-only module has no explicit drawing operation
            }
        } finally { g.setColor(saved); }
    }

    public void paintFrame(Graphics2D g, int id, int palette, int x, int y, int flags) throws IOException {
        paintFrame(g, id, new int[]{palette}, x, y, flags, 0, new int[]{0});
    }

    private void paintFrame(Graphics2D g, int id, int[] palette, int x, int y, int flags,
                            int depth, int[] visits) throws IOException {
        if (id < 0 || id >= frames.length) throw new IOException("Frame index out of range: " + id);
        if (depth >= 64 || ++visits[0] > 100_000) throw new IOException("Sprite frame recursion limit exceeded");
        Frame frame = frames[id];
        for (int n = frame.first; n < frame.first + frame.count; n++) {
            Component c = components[n];
            if (c.palette != -1) palette[0] = c.palette;
            boolean nested = (c.flags & 16) != 0;
            Module m = nested ? null : module(c.id);
            int px = (flags & 1) == 0 ? x + c.x : x - c.x - (nested ? 0 : m.width);
            int py = (flags & 2) == 0 ? y + c.y : y - c.y - (nested ? 0 : m.height);
            int transform = flags ^ (c.flags & 15);
            if (nested) paintFrame(g, c.id, palette, px, py, transform, depth + 1, visits);
            else paintModule(g, c.id, palette[0], px, py, transform);
        }
    }

    public void drawTile(Graphics2D g, int id, int x, int y, int palette, int flags) throws IOException {
        if (frameCount() == 0) paintModule(g, id, palette, x, y, flags);
        else paintFrame(g, id, palette, x, y, flags);
    }

    /** Each palette gets a bounded-size set of atlas pages containing bitmap modules. */
    public int writeSheets(Path outputDir, String stem) throws IOException {
        if (!stem.matches("[A-Za-z0-9_.-]+") || stem.equals(".") || stem.equals(".."))
            throw new IOException("Invalid sprite sheet name");
        Files.createDirectories(outputDir);
        List<Position> positions = new ArrayList<>();
        int page = 0, x = 0, y = 0, rowHeight = 0;
        for (int id = 0; id < modules.length; id++) {
            Module m = modules[id];
            if (m.type != 0 || m.width == 0 || m.height == 0) continue;
            if (m.width > PAGE_SIZE || m.height > PAGE_SIZE)
                throw new IOException("Module " + id + " is larger than atlas page");
            if (x + m.width > PAGE_SIZE) { x = 0; y += rowHeight; rowHeight = 0; }
            if (y + m.height > PAGE_SIZE) { page++; x = y = rowHeight = 0; }
            positions.add(new Position(id, page, x, y));
            x += m.width;
            rowHeight = Math.max(rowHeight, m.height);
        }
        int pages = positions.isEmpty() ? 0 : page + 1;
        StringBuilder json = new StringBuilder("{\n  \"moduleCount\": ").append(moduleCount())
                .append(",\n  \"frameCount\": ").append(frameCount())
                .append(",\n  \"paletteCount\": ").append(paletteCount())
                .append(",\n  \"modules\": [");
        String comma = "";
        int nextPosition = 0;
        for (int id = 0; id < modules.length; id++) {
            Module m = modules[id];
            json.append(comma).append("\n    {\"id\":").append(id);
            if (nextPosition < positions.size() && positions.get(nextPosition).id == id) {
                Position p = positions.get(nextPosition++);
                json.append(",\"page\":").append(p.page)
                        .append(",\"x\":").append(p.x).append(",\"y\":").append(p.y);
            }
            json.append(",\"type\":").append(m.type)
                    .append(",\"width\":").append(m.width).append(",\"height\":").append(m.height);
            if (m.type != 0 && m.type != 0xfd) {
                json.append(",\"color\":").append(Integer.toUnsignedLong(m.color))
                        .append(",\"shape\":").append(Arrays.toString(m.shape));
            }
            json.append("}");
            comma = ",";
        }
        json.append("\n  ],\n  \"frames\": [");
        comma = "";
        for (int id = 0; id < frames.length; id++) {
            Frame f = frames[id];
            json.append(comma).append("\n    {\"id\":").append(id).append(",\"components\":[");
            for (int n = f.first; n < f.first + f.count; n++) {
                Component c = components[n];
                if (n != f.first) json.append(",");
                json.append("{\"id\":").append(c.id).append(",\"kind\":\"")
                        .append((c.flags & 16) == 0 ? "module" : "frame")
                        .append("\",\"x\":").append(c.x).append(",\"y\":").append(c.y)
                        .append(",\"flags\":").append(c.flags).append(",\"palette\":")
                        .append(c.palette == -1 ? "null" : Integer.toString(c.palette)).append("}");
            }
            json.append("]}");
            comma = ",";
        }
        json.append("\n  ],\n  \"sheets\": [");
        comma = "";
        int result = 0;
        for (int palette = 0; palette < palettes.length; palette++) {
            int start = 0;
            for (int p = 0; p < pages; p++) {
                int width = 0, height = 0, end = start;
                while (end < positions.size() && positions.get(end).page == p) {
                    Position item = positions.get(end++);
                    Module m = modules[item.id];
                    width = Math.max(width, item.x + m.width);
                    height = Math.max(height, item.y + m.height);
                }
                BufferedImage sheet = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
                // Copy ARGB samples directly instead of alpha-blending into a
                // transparent sheet; this preserves even transparent RGB values.
                for (int n = start; n < end; n++) {
                    Position item = positions.get(n);
                    sheet.getRaster().setRect(item.x, item.y, moduleImage(item.id, palette).getRaster());
                }
                String file = stem + "-p" + palette + "-" + p + ".png";
                if (!ImageIO.write(sheet, "png", outputDir.resolve(file).toFile()))
                    throw new IOException("No PNG writer available");
                json.append(comma).append("\n    {\"palette\":").append(palette).append(",\"page\":")
                        .append(p).append(",\"file\":\"").append(file).append("\"}");
                comma = ",";
                start = end;
                result++;
            }
        }
        json.append("\n  ]\n}\n");
        Files.writeString(outputDir.resolve(stem + ".json"), json, StandardCharsets.UTF_8);
        return result;
    }
}
