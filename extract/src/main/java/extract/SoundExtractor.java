package extract;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Locale;
import java.util.Objects;

/** Writes original media payloads without decoding or transcoding them. */
public final class SoundExtractor {
    private SoundExtractor() {}

    /**
     * Writes one pack-entry payload to a new file. The pack tag has already been
     * removed; mediaType is the corresponding table string, or null if unknown.
     * An unsupported media type is still exported losslessly.
     */
    public static Path write(Path directory, int entryIndex, int formatIndex,
                             byte[] payload, String mediaType) throws IOException {
        Objects.requireNonNull(payload, "payload");
        if (entryIndex < 0 || formatIndex < 0 || formatIndex > 255 || payload.length == 0) {
            throw new IllegalArgumentException("Expected nonempty sound entry with unsigned format tag");
        }
        Files.createDirectories(directory);
        Path destination = directory.resolve("sound-" + entryIndex + extension(mediaType, payload));
        Files.write(destination, payload, StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE);
        return destination;
    }

    /** Extension hints are not a validation of the encoded media. */
    static String extension(String mediaType, byte[] payload) {
        // Prefer a recognizable stream signature, including when the MIME tag conflicts.
        // It is only a naming hint; the contents are preserved unconditionally.
        if (matches(payload, 0, "MThd")) return ".mid";
        if (matches(payload, 0, "RIFF") && matches(payload, 8, "WAVE")) return ".wav";
        if (matches(payload, 0, "#!AMR\n")) return ".amr";
        if (matches(payload, 0, "#!AMR-WB\n")) return ".awb";
        if (matches(payload, 0, "MMMD")) return ".mmf";
        if (matches(payload, 0, "ID3")) return ".mp3";
        if (matches(payload, 0, "OggS")) return ".ogg";
        if (matches(payload, 0, "FORM") && (matches(payload, 8, "AIFF") || matches(payload, 8, "AIFC"))) return ".aiff";
        if (matches(payload, 0, "fLaC")) return ".flac";
        if (matches(payload, 0, ".snd")) return ".au";

        // Remove MIME parameters, and never let an arbitrary table string become a path.
        String type = mediaType == null ? "" : mediaType.split(";", 2)[0].trim().toLowerCase(Locale.ROOT);
        return switch (type) {
            case "audio/midi", "audio/mid", "audio/x-midi", "audio/x-mid", "audio/sp-midi",
                 "application/x-midi", "audio/smf", "audio/x-smf" -> ".mid";
            case "audio/wav", "audio/wave", "audio/x-wav", "audio/x-pn-wav", "audio/vnd.wave" -> ".wav";
            case "audio/amr" -> ".amr";
            case "audio/amr-wb" -> ".awb";
            case "audio/mmf", "application/vnd.smaf", "audio/vnd.smaf", "audio/x-smaf" -> ".mmf";
            case "audio/ott", "audio/x-ott", "audio/vnd.nok.ringing-tone" -> ".ott";
            case "audio/mpeg", "audio/mp3", "audio/x-mp3" -> ".mp3";
            case "audio/aac", "audio/aacp" -> ".aac";
            case "audio/mp4", "audio/x-m4a" -> ".m4a";
            case "audio/3gpp" -> ".3gp";
            case "audio/3gpp2" -> ".3g2";
            case "audio/ogg", "application/ogg" -> ".ogg";
            case "audio/aiff", "audio/x-aiff" -> ".aiff";
            case "audio/flac", "audio/x-flac" -> ".flac";
            case "audio/basic" -> ".au";
            default -> ".bin";
        };
    }

    private static boolean matches(byte[] data, int offset, String ascii) {
        if (data.length - offset < ascii.length()) return false;
        for (int i = 0; i < ascii.length(); i++) {
            if ((data[offset + i] & 0xff) != ascii.charAt(i)) return false;
        }
        return true;
    }
}
