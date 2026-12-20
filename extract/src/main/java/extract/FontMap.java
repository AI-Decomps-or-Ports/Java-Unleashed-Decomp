package extract;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** A readable representation of the font's bucket table, without guessing unused keys. */
final class FontMap {
    private FontMap() {}

    static void write(Path output, short[] words) throws IOException {
        if (words.length == 0 || words[0] <= 0 || 1 + 2 * words[0] > words.length) {
            throw new IOException("Invalid font character-map bucket count");
        }
        List<short[]> buckets = new ArrayList<>();
        int pos = 1;
        for (int i = 0; i < words[0]; i++) {
            buckets.add(new short[]{words[pos++], words[pos++]});
        }
        while (pos < words.length) {
            if (words.length - pos < 2) throw new IOException("Truncated font collision header");
            int bucket = words[pos++];
            int pairs = words[pos++];
            if (bucket < 0 || bucket >= buckets.size() || pairs < 0
                    || 2 * pairs > words.length - pos) {
                throw new IOException("Invalid font collision group");
            }
            short[] primary = buckets.get(bucket);
            short[] extended = new short[2 + pairs * 2];
            extended[0] = primary[0];
            extended[1] = primary[1];
            System.arraycopy(words, pos, extended, 2, pairs * 2);
            pos += pairs * 2;
            buckets.set(bucket, extended);
        }

        List<String> lines = new ArrayList<>();
        lines.add("bucket\tpair\tkeySigned\tkeyHex\tframeId\tlookupBucketMatches");
        for (int i = 0; i < buckets.size(); i++) {
            short[] pairs = buckets.get(i);
            for (int p = 0; p < pairs.length; p += 2) {
                int key = pairs[p];
                lines.add(i + "\t" + (p / 2) + "\t" + key + "\t"
                        + String.format(Locale.ROOT, "%04X", key & 0xffff) + "\t" + pairs[p + 1]
                        + "\t" + (key >= 0 && key % buckets.size() == i));
            }
        }
        Files.write(output, lines, StandardCharsets.UTF_8);
    }
}
