package unleashed.tools;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Match results in readable names. Contains only class/method names, signatures, statuses and
 * opcode-level details: never constant values or game data.
 */
public final class Report {
    public record Entry(String owner, String name, String desc, MethodResult.Status status, String detail, String reason) {}

    private final List<Entry> entries;

    Report(List<Entry> entries) {
        this(entries, List.of());
    }

    /** With differences in class headers and fields, which fail verification on their own. */
    public Report(List<Entry> entries, List<String> classProblems) {
        this.entries = List.copyOf(entries);
        this.classProblems = List.copyOf(classProblems);
    }

    private final List<String> classProblems;

    /** Differences in class headers or fields that every build has. */
    public List<String> classProblems() {
        return classProblems;
    }

    public List<Entry> entries() {
        return entries;
    }

    public int matched() {
        return (int) entries.stream().filter(e -> e.status() == MethodResult.Status.MATCH).count();
    }

    /** Methods of the original game (rebuild-only extras are not counted). */
    public int total() {
        return (int) entries.stream().filter(e -> e.status() != MethodResult.Status.EXTRA).count();
    }

    public double matchPercent() {
        if (total() == 0) return 0.0;
        return Math.round(matched() * 10000.0 / total()) / 100.0;
    }

    /** Build each matched method matched in, with counts: "plain javac" or the optimizer replay's label. */
    public Map<String, Integer> matchedIn() {
        Map<String, Integer> m = new LinkedHashMap<>();
        for (Entry e : entries) {
            if (e.status() != MethodResult.Status.MATCH) continue;
            m.merge(buildOf(e), 1, Integer::sum);
        }
        return m;
    }

    static String buildOf(Entry e) {
        String d = e.detail();
        return d != null && d.startsWith("matches after ") ? d.substring("matches after ".length()) : "plain javac";
    }

    public List<Entry> unexplained() {
        return entries.stream().filter(e -> e.status() != MethodResult.Status.MATCH && e.reason() == null).toList();
    }

    private List<Entry> notMatched() {
        return entries.stream().filter(e -> e.status() != MethodResult.Status.MATCH).toList();
    }

    /** Matched and total original methods per class, in report order. */
    Map<String, int[]> perClass() {
        Map<String, int[]> m = new LinkedHashMap<>();
        for (Entry e : entries) {
            if (e.status() == MethodResult.Status.EXTRA) continue;
            int[] c = m.computeIfAbsent(e.owner(), k -> new int[2]);
            c[1]++;
            if (e.status() == MethodResult.Status.MATCH) c[0]++;
        }
        return m;
    }

    public void writeJson(Path file) throws IOException {
        StringBuilder sb = new StringBuilder("{\n");
        sb.append("  \"matched\": ").append(matched()).append(",\n");
        sb.append("  \"total\": ").append(total()).append(",\n");
        sb.append("  \"percent\": ").append(matchPercent()).append(",\n");
        sb.append("  \"classes\": [");
        String sep = "\n";
        for (var c : perClass().entrySet()) {
            sb.append(sep).append("    {\"name\": ").append(q(c.getKey())).append(", \"matched\": ")
                    .append(c.getValue()[0]).append(", \"total\": ").append(c.getValue()[1]).append("}");
            sep = ",\n";
        }
        sb.append("\n  ],\n  \"matchedIn\": {");
        sep = "";
        for (var b : matchedIn().entrySet()) {
            sb.append(sep).append(q(b.getKey())).append(": ").append(b.getValue());
            sep = ", ";
        }
        sb.append("},\n  \"matchedAfterReplay\": [");
        sep = "\n";
        for (Entry e : entries) {
            if (e.status() != MethodResult.Status.MATCH || buildOf(e).equals("plain javac")) continue;
            sb.append(sep).append("    {\"class\": ").append(q(e.owner())).append(", \"method\": ").append(q(e.name()))
                    .append(", \"desc\": ").append(q(e.desc())).append(", \"build\": ").append(q(buildOf(e))).append("}");
            sep = ",\n";
        }
        sb.append("\n  ],\n  \"classProblems\": [");
        sep = "\n";
        for (String p : classProblems) {
            sb.append(sep).append("    ").append(q(p));
            sep = ",\n";
        }
        sb.append("\n  ],\n  \"notMatched\": [");
        sep = "\n";
        for (Entry e : notMatched()) {
            sb.append(sep).append("    {\"class\": ").append(q(e.owner())).append(", \"method\": ").append(q(e.name()))
                    .append(", \"desc\": ").append(q(e.desc())).append(", \"status\": ").append(q(e.status().name()))
                    .append(", \"detail\": ").append(q(e.detail())).append(", \"reason\": ")
                    .append(e.reason() == null ? "null" : q(e.reason())).append("}");
            sep = ",\n";
        }
        sb.append("\n  ]\n}\n");
        Files.createDirectories(file.toAbsolutePath().getParent());
        Files.writeString(file, sb.toString());
    }

    public void writeMarkdown(Path file) throws IOException {
        StringBuilder sb = new StringBuilder("# Match report\n\n");
        sb.append("**").append(matched()).append(" of ").append(total()).append(" methods match (")
                .append(matchPercent()).append("%).**\n\n");
        sb.append("A method matches when its instructions and exception handlers are identical to the original game's,\n")
                .append("ignoring only which local-variable slots hold each value and stores into local variables that are\n")
                .append("never read.\n\n");
        sb.append("| Class | Matched | Total |\n| --- | --- | --- |\n");
        for (var c : perClass().entrySet()) {
            sb.append("| `").append(c.getKey()).append("` | ").append(c.getValue()[0]).append(" | ")
                    .append(c.getValue()[1]).append(" |\n");
        }
        List<Entry> replay = entries.stream()
                .filter(e -> e.status() == MethodResult.Status.MATCH && !buildOf(e).equals("plain javac")).toList();
        if (!replay.isEmpty()) {
            sb.append("\n## Matched only after an optimizer replay\n\n")
                    .append("These differ when compiled by plain javac, but match after one of the ProGuard replays that\n")
                    .append("reproduce Gameloft's optimizer.\n\n| Class | Method | Build |\n| --- | --- | --- |\n");
            for (Entry e : replay) {
                sb.append("| `").append(e.owner()).append("` | `").append(e.name()).append(e.desc()).append("` | ")
                        .append(buildOf(e)).append(" |\n");
            }
        }
        List<Entry> nm = notMatched();
        if (!nm.isEmpty()) {
            sb.append("\n## Not matched\n\n| Class | Method | Status | Detail | Reason |\n| --- | --- | --- | --- | --- |\n");
            for (Entry e : nm) {
                sb.append("| `").append(e.owner()).append("` | `").append(e.name()).append(e.desc()).append("` | ")
                        .append(e.status()).append(" | ").append(e.detail()).append(" | ")
                        .append(e.reason() == null ? "**unexplained**" : e.reason().replace("|", "\\|")).append(" |\n");
            }
        }
        Files.createDirectories(file.toAbsolutePath().getParent());
        Files.writeString(file, sb.toString());
    }

    /** A shields.io "endpoint" badge showing the match percentage. */
    public void writeBadgeJson(Path file) throws IOException {
        double p = matchPercent();
        String color = p >= 100 ? "brightgreen" : p >= 75 ? "green" : p >= 50 ? "yellow" : p >= 25 ? "orange" : "red";
        Files.createDirectories(file.toAbsolutePath().getParent());
        Files.writeString(file, "{\"schemaVersion\": 1, \"label\": \"methods matched\", \"message\": \""
                + p + "%\", \"color\": \"" + color + "\"}\n");
    }

    private static String q(String s) {
        StringBuilder sb = new StringBuilder("\"");
        for (char c : s.toCharArray()) {
            switch (c) {
                case '"' -> sb.append("\\\"");
                case '\\' -> sb.append("\\\\");
                case '\n' -> sb.append("\\n");
                default -> {
                    if (c < 0x20) sb.append(String.format("\\u%04x", (int) c));
                    else sb.append(c);
                }
            }
        }
        return sb.append('"').toString();
    }
}
