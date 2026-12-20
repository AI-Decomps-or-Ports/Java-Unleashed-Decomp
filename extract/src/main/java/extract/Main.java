package extract;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/** Standalone, offline extraction from a locally supplied retail file. */
public final class Main {
    static final String TARGET_SHA1 = "0e42b102ca01b7796f9c4185e11b29e49d17d0cd";
    private static final String[] PACKS = {
            "1", "2", "3", "5", "7", "8", "9", "10",
            "12", "13", "14", "15", "16", "17", "18", "19", "EN"
    };
    // Game.Q selects one of three tileset banks and optionally palette 1.
    private static final int[] TILESET_SELECTORS = {0, 256, 1, 1, 513, 2, 258, 514};

    private Main() {}

    public static void main(String[] args) {
        System.setProperty("java.awt.headless", "true");
        int status = run(args);
        if (status != 0) System.exit(status);
    }

    static int run(String[] args) {
        if (args.length == 1 && ("--help".equals(args[0]) || "-h".equals(args[0]))) {
            usage();
            return 0;
        }
        if (args.length != 2) {
            usage();
            return 2;
        }
        try {
            Path input = Path.of(args[0]).toRealPath();
            if (!Files.isRegularFile(input)) throw new IOException("Input is not a regular file");
            String hash = sha1(input);
            if (!TARGET_SHA1.equals(hash)) {
                throw new IOException("Unsupported JAR SHA-1: " + hash
                        + " (expected " + TARGET_SHA1 + ")");
            }
            Path output = prepareOutput(Path.of(args[1]));
            try (ZipFile jar = new ZipFile(input.toFile())) {
                List<String> failures = extract(jar, output);
                System.out.println("Extraction report: " + output.resolve("report.txt"));
                if (!failures.isEmpty()) {
                    System.err.println(failures.size() + " extraction error(s); see report.txt.");
                    return 1;
                }
                System.out.println("Extraction complete: " + output);
                return 0;
            }
        } catch (IOException | RuntimeException e) {
            System.err.println("Extraction failed: " + e.getMessage());
            return 1;
        }
    }

    private static void usage() {
        System.out.println("Usage: unleashed-extract <retail.jar> <new-or-empty-output-directory>");
        System.out.println("Supported input: English 1.2.9, 176x220 (exact SHA-1 in docs/BUILD-TARGET.md).");
        System.out.println("Inside a Git checkout, use the ignored extract/out/ directory.");
    }

    private static String sha1(Path input) throws IOException {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            try (InputStream in = Files.newInputStream(input)) {
                byte[] buffer = new byte[8192];
                int count;
                while ((count = in.read(buffer)) != -1) md.update(buffer, 0, count);
            }
            return HexFormat.of().formatHex(md.digest());
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-1 is unavailable", e);
        }
    }

    /**
     * Require an empty/fresh directory. Resolve existing ancestors first so a
     * symlink cannot inadvertently put outputs in tracked repository paths.
     */
    static Path prepareOutput(Path requested) throws IOException {
        Path path = requested.toAbsolutePath().normalize();
        Path ancestor = path;
        while (ancestor != null && !Files.exists(ancestor)) ancestor = ancestor.getParent();
        if (ancestor == null) throw new IOException("Cannot resolve output directory");
        path = ancestor.toRealPath().resolve(ancestor.relativize(path)).normalize();
        for (Path parent = path; parent != null; parent = parent.getParent()) {
            if (Files.exists(parent.resolve(".git"))) {
                Path ignored = parent.resolve("extract/out");
                if (!path.startsWith(ignored)) {
                    throw new IOException("Output inside a Git checkout must be under " + ignored);
                }
            }
        }
        if (Files.exists(path)) {
            if (!Files.isDirectory(path)) throw new IOException("Output is not a directory: " + path);
            try (var children = Files.list(path)) {
                if (children.findAny().isPresent()) {
                    throw new IOException("Output directory is not empty: " + path);
                }
            }
        } else {
            Files.createDirectories(path);
        }
        return path;
    }

    /** Package-private for synthetic tests. The public CLI always verifies the retail hash. */
    static List<String> extract(ZipFile jar, Path output) throws IOException {
        Files.createDirectories(output);
        List<String> report = new ArrayList<>();
        List<String> failures = new ArrayList<>();
        report.add("Local extraction report");
        report.add("Known formats follow checked-in readers; no game data is distributed.");
        report.add("");
        report.add("Root resources (uncompressed ZIP sizes):");
        for (int i = 0; i < 20; i++) inventory(jar, report, Integer.toString(i));
        inventory(jar, report, "999");
        inventory(jar, report, "EN");
        report.add("Resources 4, 6, 11 and 999 have no confirmed consumer; left untouched.");
        report.add("");

        Map<String, List<PackText.Entry>> packs = new HashMap<>();
        for (String name : PACKS) {
            attempt("pack " + name, failures, report, () -> {
                List<PackText.Entry> entries = PackText.readPack(jar, name);
                packs.put(name, entries);
                report.add("pack " + name + ": " + entries.size() + " entries");
                for (int i = 0; i < entries.size(); i++) {
                    PackText.Entry entry = entries.get(i);
                    report.add("  entry " + i + ": " + entry.data().length
                            + " payload bytes, flag " + entry.flags());
                }
            });
        }

        Path text = output.resolve("text");
        Files.createDirectories(text);
        List<String> strings = new ArrayList<>();
        attempt("resource 0 strings", failures, report, () -> {
            strings.addAll(PackText.readStringTable(PackText.readResource(jar, "0")));
            PackText.writeText(text.resolve("0.tsv"), strings);
        });
        attempt("English text EN:0", failures, report, () ->
                PackText.writeText(text.resolve("EN.tsv"),
                        PackText.readTextPack(payload(packs, "EN", 0))));
        attempt("font character map 2:1", failures, report, () -> {
            Object values = PackText.readArray(payload(packs, "2", 1));
            if (!(values instanceof short[] chars)) throw new IOException("Expected short[]");
            List<String> lines = new ArrayList<>();
            lines.add("index\tsigned-value\tunsigned-value");
            for (int i = 0; i < chars.length; i++) {
                lines.add(i + "\t" + chars[i] + "\t" + (chars[i] & 0xffff));
            }
            Files.write(text.resolve("font-charmap-raw.tsv"), lines, StandardCharsets.UTF_8);
            FontMap.write(text.resolve("font-charmap.tsv"), chars);
        });

        Map<String, SpriteDecoder> tileSets = new HashMap<>();
        exportSprite(packs, "2", 0, output, tileSets, failures, report);
        for (int i = 0; i < 4; i++) exportSprite(packs, "5", i, output, tileSets, failures, report);
        List<PackText.Entry> gameplaySprites = packs.get("7");
        if (gameplaySprites != null) {
            for (int i = 0; i < Math.min(gameplaySprites.size(), 42); i++) {
                // Game.Q explicitly skips slot 24; other nonempty slots in this bank are candidates.
                if (i != 24 && gameplaySprites.get(i).data().length > 0) {
                    exportSprite(packs, "7", i, output, tileSets, failures, report);
                }
            }
            report.add("pack 7: slots >= 42 and slot 24 are not classified by Game.Q.");
        }
        for (String bank : List.of("8", "9", "10")) {
            for (int i = 0; i < 2; i++) exportSprite(packs, bank, i, output, tileSets, failures, report);
        }

        List<PackText.Entry> soundEntries = packs.get("3");
        if (soundEntries != null) {
            for (int i = 0; i < soundEntries.size(); i++) {
                PackText.Entry entry = soundEntries.get(i);
                if (entry.data().length == 0) continue;
                int id = i;
                String mime = entry.flags() >= 0 && entry.flags() < strings.size()
                        ? strings.get(entry.flags()) : null;
                attempt("sound 3:" + id, failures, report, () -> {
                    Path destination = SoundExtractor.write(output.resolve("sounds"), id,
                            entry.flags(), entry.data(), mime);
                    report.add("sound 3:" + id + " -> " + destination.getFileName()
                            + " (format table index " + entry.flags() + ")");
                });
            }
        }

        for (int level = 0; level < TILESET_SELECTORS.length; level++) {
            String bank = Integer.toString(12 + level);
            int selector = TILESET_SELECTORS[level];
            String tiles = Integer.toString(8 + (selector & 255));
            int palette = (selector & 256) == 0 ? 0 : 1;
            Path path = output.resolve("tile-layers").resolve("pack-" + bank);
            for (int layer = 0; layer < 2; layer++) {
                int base = 3 * layer;
                int id = layer;
                attempt("layer " + bank + ":" + id, failures, report, () -> {
                    SpriteDecoder sprite = tileSets.get(tiles + ":" + id);
                    if (sprite == null) throw new IOException("Missing tileset " + tiles + ":" + id);
                    Files.createDirectories(path);
                    TilemapDecoder.exportLayer(path.resolve("layer-" + id),
                            payload(packs, bank, base), payload(packs, bank, base + 1),
                            payload(packs, bank, base + 2), sprite, palette, id == 0, id == 0);
                });
            }
            attempt("collision " + bank + ":7", failures, report, () -> {
                Files.createDirectories(path);
                byte[] collision = payload(packs, bank, 7);
                if (collision.length > 0) {
                    TilemapDecoder.exportCollision(path.resolve("collision"),
                            payload(packs, bank, 3), collision);
                } else {
                    report.add("collision " + bank + ":7 is empty; no diagnostic exported");
                }
            });
        }

        report.add("");
        report.add("Errors: " + failures.size());
        report.addAll(failures);
        Files.write(output.resolve("report.txt"), report, StandardCharsets.UTF_8);
        return List.copyOf(failures);
    }

    private static void inventory(ZipFile jar, List<String> report, String name) {
        ZipEntry resource = jar.getEntry(name);
        report.add("  " + name + ": " + (resource == null ? "missing" : resource.getSize() + " bytes"));
    }

    private static byte[] payload(Map<String, List<PackText.Entry>> packs,
                                  String pack, int id) throws IOException {
        List<PackText.Entry> entries = packs.get(pack);
        if (entries == null || id < 0 || id >= entries.size()) {
            throw new IOException("Missing pack entry " + pack + ":" + id);
        }
        return entries.get(id).data();
    }

    private static void exportSprite(Map<String, List<PackText.Entry>> packs, String bank, int id,
                                     Path output, Map<String, SpriteDecoder> tileSets,
                                     List<String> failures, List<String> report) {
        String label = bank + ":" + id;
        attempt("sprite " + label, failures, report, () -> {
            SpriteDecoder sprite = SpriteDecoder.parse(payload(packs, bank, id));
            String stem = "pack-" + bank + "-entry-" + id;
            Path directory = output.resolve("sprites").resolve(stem);
            Files.createDirectories(directory);
            sprite.writeSheets(directory, stem);
            if (List.of("8", "9", "10").contains(bank)) tileSets.put(label, sprite);
        });
    }

    @FunctionalInterface
    private interface Action {
        void run() throws IOException;
    }

    private static void attempt(String context, List<String> failures,
                                List<String> report, Action action) {
        try {
            action.run();
            report.add("OK: " + context);
        } catch (IOException | RuntimeException e) {
            String message = context + ": " + e.toString();
            failures.add(message);
            report.add("FAIL: " + message);
        }
    }
}
