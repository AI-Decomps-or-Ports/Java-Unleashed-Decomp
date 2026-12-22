package unleashed.tools;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class SlotLintTest {
    private static final String SRC = String.join("\n",
            "class A {",
            "   static final int SLOT_X = 2;",
            "   int[] params; int[][] rows; int[] other;",
            "   /** Javadoc mentioning params[7] is not code. */",
            "   int f(A a, int i) {",
            "      // params[8] in a comment",
            "      int x = params[SLOT_X] + a.params[3] + rows[i][1] + other[4];",
            "      x += ((params))[i];",
            "      return x + params[5]; // TODO-SLOT: written once, never read",
            "   }",
            "}", "");

    @Test
    void findsLiteralIndexesOnlyInCode() {
        List<SlotLint.Site> s = SlotLint.sites("A.java", SRC, Set.of("params", "rows"));
        assertEquals(3, s.size());
        assertEquals("params", s.get(0).array());
        assertEquals(3, s.get(0).index());
        assertEquals("rows", s.get(1).array());
        assertEquals(1, s.get(1).index());
        assertEquals(5, s.get(2).index());
        assertTrue(s.get(2).marked());
    }

    @Test
    void marksNeedAnAllowlistEntryAndStaleEntriesFail(@TempDir Path dir) throws Exception {
        Path src = Files.createDirectories(dir.resolve("src"));
        Files.writeString(src.resolve("A.java"), SRC.replace(" + a.params[3] + rows[i][1]", ""));
        Path arrays = Files.writeString(dir.resolve("arrays.txt"), "# names\nparams\n");
        Path allow = dir.resolve("todo.txt");
        Files.writeString(allow, "# A.java\n");
        SlotLint.Result r = SlotLint.run(src, arrays, allow);
        assertEquals(1, r.problems().size(), r.problems().toString());
        assertTrue(r.problems().get(0).contains("not listed"));
        Files.writeString(allow, "A.java\tparams\t5\twritten once, never read\n");
        assertEquals(List.of(), SlotLint.run(src, arrays, allow).problems());
        Files.writeString(allow, "A.java\tparams\t5\twritten once\nA.java\tparams\t6\tgone\n");
        r = SlotLint.run(src, arrays, allow);
        assertEquals(1, r.problems().size());
        assertTrue(r.problems().get(0).contains("stale"));
    }
}
