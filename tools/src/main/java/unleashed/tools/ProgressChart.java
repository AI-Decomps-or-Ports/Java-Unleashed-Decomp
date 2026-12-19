package unleashed.tools;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Progress history (docs/progress-history.csv) and the README chart (docs/progress.svg):
 * headline percentage, percentage over time, and matched methods per class.
 * Static SVG with light and dark palettes; contains only names and counts.
 */
public final class ProgressChart {
    public record Point(LocalDate date, int matched, int total) {
        double percent() {
            return total == 0 ? 0 : Math.round(matched * 10000.0 / total) / 100.0;
        }
    }

    private ProgressChart() {}

    /** Adds today's figures to the history, replacing an earlier entry from the same day. */
    public static void record(Path csv, LocalDate date, int matched, int total) throws IOException {
        List<Point> points = new ArrayList<>(readHistory(csv));
        points.removeIf(p -> p.date().equals(date));
        points.add(new Point(date, matched, total));
        points.sort(java.util.Comparator.comparing(Point::date));
        StringBuilder sb = new StringBuilder("date,matched,total\n");
        for (Point p : points) sb.append(p.date()).append(',').append(p.matched()).append(',').append(p.total()).append('\n');
        Files.createDirectories(csv.toAbsolutePath().getParent());
        Files.writeString(csv, sb.toString());
    }

    public static List<Point> readHistory(Path csv) throws IOException {
        List<Point> out = new ArrayList<>();
        if (!Files.exists(csv)) return out;
        for (String line : Files.readAllLines(csv)) {
            if (line.isBlank() || line.startsWith("date")) continue;
            String[] f = line.split(",");
            out.add(new Point(LocalDate.parse(f[0]), Integer.parseInt(f[1]), Integer.parseInt(f[2])));
        }
        return out;
    }

    private static final int W = 720, PAD = 24;
    private static final int PLOT_TOP = 120, PLOT_H = 160, PLOT_LEFT = 64, PLOT_RIGHT = W - PAD;
    private static final int ROW = 28, BAR_LEFT = 140, BAR_W = 440;

    public static void writeSvg(Path file, List<Point> history, Map<String, int[]> perClass) throws IOException {
        Point latest = history.get(history.size() - 1);
        int classesTop = PLOT_TOP + PLOT_H + 64;
        int height = classesTop + 16 + perClass.size() * ROW + PAD;
        StringBuilder s = new StringBuilder();
        s.append("<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"").append(W).append("\" height=\"").append(height)
                .append("\" viewBox=\"0 0 ").append(W).append(' ').append(height)
                .append("\" font-family=\"-apple-system, Segoe UI, Helvetica, Arial, sans-serif\" role=\"img\" aria-label=\"")
                .append(latest.matched()).append(" of ").append(latest.total()).append(" methods match the original (")
                .append(fmt(latest.percent())).append("%)\">\n");
        s.append("<style>\n")
                .append(".t1{fill:#191919}.t2{fill:#666666}.grid{stroke:#e5e5e5}.track{fill:#efefef}")
                .append(".line{stroke:#257de0;fill:none;stroke-width:2}.bar{fill:#257de0}")
                .append(".point{fill:#257de0;stroke:#ffffff;stroke-width:2}\n")
                .append("@media (prefers-color-scheme: dark){.t1{fill:#efefef}.t2{fill:#9c9c9c}.grid{stroke:#30363d}")
                .append(".track{fill:#383838}.line{stroke:#338ced}.bar{fill:#338ced}.point{fill:#338ced;stroke:#0d1117}}\n")
                .append("</style>\n");

        // Headline.
        s.append(text(PAD, 52, "t1", 40, "700", "start", fmt(latest.percent()) + "%"));
        s.append(text(PAD, 78, "t2", 15, "400", "start",
                latest.matched() + " of " + latest.total() + " methods match the original"));
        s.append(text(W - PAD, 78, "t2", 12, "400", "end", "Updated " + latest.date()));

        // Percentage over time.
        s.append(text(PAD, PLOT_TOP - 16, "t1", 13, "600", "start", "Methods matched over time"));
        for (int pct = 0; pct <= 100; pct += 25) {
            int y = yFor(pct);
            s.append("<line class=\"grid\" x1=\"").append(PLOT_LEFT).append("\" x2=\"").append(PLOT_RIGHT)
                    .append("\" y1=\"").append(y).append("\" y2=\"").append(y).append("\" stroke-width=\"1\"/>\n");
            s.append(text(PLOT_LEFT - 8, y + 4, "t2", 11, "400", "end", pct + "%"));
        }
        LocalDate first = history.get(0).date();
        long span = ChronoUnit.DAYS.between(first, latest.date());
        List<int[]> xy = new ArrayList<>();
        for (Point p : history) {
            int x = span == 0 ? (PLOT_LEFT + PLOT_RIGHT) / 2
                    : PLOT_LEFT + (int) Math.round((PLOT_RIGHT - PLOT_LEFT) * ChronoUnit.DAYS.between(first, p.date()) / (double) span);
            xy.add(new int[] {x, yFor(p.percent())});
        }
        if (xy.size() > 1) {
            StringBuilder d = new StringBuilder();
            for (int i = 0; i < xy.size(); i++) d.append(i == 0 ? "M" : "L").append(xy.get(i)[0]).append(' ').append(xy.get(i)[1]);
            s.append("<path class=\"line\" d=\"").append(d).append("\" stroke-linejoin=\"round\" stroke-linecap=\"round\"/>\n");
        }
        for (int i = 0; i < xy.size(); i++) {
            Point p = history.get(i);
            s.append("<circle class=\"point\" cx=\"").append(xy.get(i)[0]).append("\" cy=\"").append(xy.get(i)[1])
                    .append("\" r=\"4\"><title>").append(p.date()).append(": ").append(fmt(p.percent())).append("% (")
                    .append(p.matched()).append(" of ").append(p.total()).append(")</title></circle>\n");
        }
        int axisY = yFor(0) + 18;
        s.append(text(xy.get(0)[0], axisY, "t2", 11, "400", span == 0 ? "middle" : "start", first.toString()));
        if (span > 0) s.append(text(PLOT_RIGHT, axisY, "t2", 11, "400", "end", latest.date().toString()));

        // Per class.
        s.append(text(PAD, classesTop, "t1", 13, "600", "start", "Methods matched by class"));
        int y = classesTop + 16;
        for (var e : perClass.entrySet()) {
            int matched = e.getValue()[0], total = e.getValue()[1];
            int fill = total == 0 ? 0 : (int) Math.round(BAR_W * matched / (double) total);
            int barY = y + 6;
            s.append(text(BAR_LEFT - 12, barY + 11, "t1", 12, "400", "end", e.getKey()));
            s.append("<rect class=\"track\" x=\"").append(BAR_LEFT).append("\" y=\"").append(barY).append("\" width=\"")
                    .append(BAR_W).append("\" height=\"14\" rx=\"4\"/>\n");
            if (fill > 0) {
                s.append("<rect class=\"bar\" x=\"").append(BAR_LEFT).append("\" y=\"").append(barY).append("\" width=\"")
                        .append(Math.max(fill, 8)).append("\" height=\"14\" rx=\"4\"><title>").append(e.getKey()).append(": ")
                        .append(matched).append(" of ").append(total).append("</title></rect>\n");
            }
            s.append(text(BAR_LEFT + BAR_W + 12, barY + 11, "t2", 12, "400", "start", matched + " / " + total));
            y += ROW;
        }
        s.append("</svg>\n");
        Files.createDirectories(file.toAbsolutePath().getParent());
        Files.writeString(file, s.toString());
    }

    private static int yFor(double pct) {
        return PLOT_TOP + PLOT_H - (int) Math.round(PLOT_H * pct / 100.0);
    }

    private static String fmt(double pct) {
        return String.format(Locale.ROOT, "%.2f", pct);
    }

    private static String text(int x, int y, String cls, int size, String weight, String anchor, String content) {
        return "<text class=\"" + cls + "\" x=\"" + x + "\" y=\"" + y + "\" font-size=\"" + size + "\" font-weight=\""
                + weight + "\" text-anchor=\"" + anchor + "\">" + content.replace("&", "&amp;").replace("<", "&lt;")
                + "</text>\n";
    }
}
