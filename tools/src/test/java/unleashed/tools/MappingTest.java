package unleashed.tools;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class MappingTest {
    @TempDir Path tmp;

    // ProGuard format: readable -> original (obfuscated)
    static final String SAMPLE = String.join("\n",
            "# comment line",
            "game.Player -> a:",
            "    int speed -> b",
            "    game.Level level -> c",
            "    void jump() -> d",
            "    void move(int,game.Level) -> d",
            "    12:20:int[] ringsAt(java.lang.String) -> e",
            "game.Level -> f:",
            "    int width -> a",
            "");

    Path write(String text) throws Exception {
        return Files.writeString(tmp.resolve("names.txt"), text);
    }

    @Test
    void forwardMapsOriginalToReadable() throws Exception {
        Mapping m = Mapping.parse(write(SAMPLE));
        assertEquals("game/Player", m.mapClass("a"));
        assertEquals("game/Level", m.mapClass("f"));
        assertEquals("speed", m.mapField("a", "b", "I"));
        assertEquals("level", m.mapField("a", "c", "Lf;"));
        assertEquals("width", m.mapField("f", "a", "I"));
        assertEquals("ringsAt", m.mapMethod("a", "e", "(Ljava/lang/String;)[I"));
    }

    @Test
    void inverseMapsBack() throws Exception {
        Mapping inv = Mapping.parse(write(SAMPLE)).inverse();
        assertEquals("a", inv.mapClass("game/Player"));
        assertEquals("b", inv.mapField("game/Player", "speed", "I"));
        assertEquals("c", inv.mapField("game/Player", "level", "Lgame/Level;"));
        assertEquals("d", inv.mapMethod("game/Player", "move", "(ILgame/Level;)V"));
    }

    @Test
    void methodOverloadsByDescriptor() throws Exception {
        Mapping m = Mapping.parse(write(SAMPLE));
        assertEquals("jump", m.mapMethod("a", "d", "()V"));
        assertEquals("move", m.mapMethod("a", "d", "(ILf;)V"));
    }

    @Test
    void unmappedPassThrough() throws Exception {
        Mapping m = Mapping.parse(write(SAMPLE));
        assertEquals("zz", m.mapClass("zz"));
        assertEquals("q", m.mapField("a", "q", "I"));
        assertEquals("q", m.mapMethod("zz", "q", "()V"));
        assertEquals("javax/microedition/lcdui/Canvas", m.mapClass("javax/microedition/lcdui/Canvas"));
    }

    @Test
    void emptyMappingIsIdentity() {
        Mapping m = Mapping.empty();
        assertEquals("a", m.mapClass("a"));
        assertEquals("a", m.inverse().mapClass("a"));
    }

    @Test
    void roundTrips() throws Exception {
        Mapping m = Mapping.parse(write(SAMPLE));
        Path out = tmp.resolve("out.txt");
        m.write(out);
        Mapping again = Mapping.parse(out);
        assertEquals(m, again);
    }

    @Test
    void rejectsCollisions() throws Exception {
        MappingException e = assertThrows(MappingException.class,
                () -> Mapping.parse(write("game.Player -> a:\ngame.Player -> b:\n")));
        assertTrue(e.getMessage().contains("a") && e.getMessage().contains("b"));
        assertTrue(e.getMessage().contains("game.Player"));
    }

    @Test
    void rejectsTwoReadableNamesForOneOriginalMember() throws Exception {
        MappingException e = assertThrows(MappingException.class,
                () -> Mapping.parse(write("game.Player -> a:\n    int timer -> b\n    int waitFrames -> b\n")));
        assertTrue(e.getMessage().contains("waitFrames"), e.getMessage());
    }

    @Test
    void rejectsReservedPlatformNames() throws Exception {
        assertThrows(MappingException.class, () -> Mapping.parse(write("javax.microedition.lcdui.Canvas -> a:\n")));
        assertThrows(MappingException.class, () -> Mapping.parse(write("java.lang.Thread -> a:\n")));
    }

    @Test
    void rejectsDuplicateMemberNames() throws Exception {
        assertThrows(MappingException.class, () -> Mapping.parse(write(
                "game.Player -> a:\n    int speed -> b\n    int speed -> c\n")));
        assertThrows(MappingException.class, () -> Mapping.parse(write(
                "game.Player -> a:\n    void go() -> b\n    void go() -> c\n")));
    }

    @Test
    void rejectsMalformedLine() throws Exception {
        MappingException e = assertThrows(MappingException.class,
                () -> Mapping.parse(write("game.Player -> a:\n    this is not valid\n")));
        assertTrue(e.getMessage().contains("line 2"));
    }
}
