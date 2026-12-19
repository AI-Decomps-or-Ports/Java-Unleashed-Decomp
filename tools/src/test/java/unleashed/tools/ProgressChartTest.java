package unleashed.tools;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class ProgressChartTest {
    @TempDir Path tmp;

    static Map<String, int[]> classes() {
        Map<String, int[]> m = new LinkedHashMap<>();
        m.put("Player", new int[] {18, 51});
        m.put("Game", new int[] {36, 112});
        return m;
    }

    @Test
    void historyAppendsAndReplacesSameDay() throws Exception {
        Path csv = tmp.resolve("history.csv");
        ProgressChart.record(csv, LocalDate.of(2026, 12, 19), 177, 451);
        ProgressChart.record(csv, LocalDate.of(2026, 12, 19), 180, 451);
        ProgressChart.record(csv, LocalDate.of(2026, 12, 20), 200, 451);
        List<ProgressChart.Point> h = ProgressChart.readHistory(csv);
        assertEquals(2, h.size());
        assertEquals(180, h.get(0).matched());
        assertEquals(LocalDate.of(2026, 12, 20), h.get(1).date());
        assertEquals("date,matched,total\n2026-12-19,180,451\n2026-12-20,200,451\n", Files.readString(csv));
    }

    @Test
    void svgShowsHeadlineHistoryAndClasses() throws Exception {
        List<ProgressChart.Point> h = List.of(
                new ProgressChart.Point(LocalDate.of(2026, 12, 19), 177, 451),
                new ProgressChart.Point(LocalDate.of(2026, 12, 26), 240, 451));
        Path svg = tmp.resolve("progress.svg");
        ProgressChart.writeSvg(svg, h, classes());
        String s = Files.readString(svg);
        assertTrue(s.startsWith("<svg"), s);
        assertTrue(s.contains(">53.22%<"), "headline uses the latest point");
        assertTrue(s.contains("240 of 451 methods match the original"));
        assertEquals(2, count(s, "class=\"point\""), "one marker per history point");
        assertEquals(2, count(s, "class=\"bar\""), "one bar per class");
        assertTrue(s.contains(">Player<"));
        assertTrue(s.contains("prefers-color-scheme: dark"), "has a dark-mode palette");
    }

    @Test
    void singlePointStillDraws() throws Exception {
        Path svg = tmp.resolve("progress.svg");
        ProgressChart.writeSvg(svg, List.of(new ProgressChart.Point(LocalDate.of(2026, 12, 19), 177, 451)), classes());
        String s = Files.readString(svg);
        assertEquals(1, count(s, "class=\"point\""));
        assertTrue(s.contains(">39.25%<"));
    }

    static int count(String s, String needle) {
        int n = 0;
        for (int i = s.indexOf(needle); i >= 0; i = s.indexOf(needle, i + 1)) n++;
        return n;
    }
}
