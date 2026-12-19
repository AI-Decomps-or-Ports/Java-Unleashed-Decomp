import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public final class GloftSOUN extends MIDlet {
   private static Game game = null;
   public static GloftSOUN instance;

   public GloftSOUN() {
      instance = this;
   }

   public final void startApp() {
      if (game == null) {
         (game = new Game(this, Display.getDisplay(this))).startGameLoop();
      }

      game.resume();
   }

   public final void pauseApp() {
      GameLib.pause();
   }

   public final void destroyApp(boolean var1) {
      if (game != null) {
         GameLib.requestExit();
      }
   }
}
