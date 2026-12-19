import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public final class GloftSOUN extends MIDlet {
   private static Game b = null;
   public static GloftSOUN a;

   public GloftSOUN() {
      a = this;
   }

   public final void startApp() {
      if (b == null) {
         (b = new Game(this, Display.getDisplay(this))).startGameLoop();
      }

      b.resume();
   }

   public final void pauseApp() {
      GameLib.pause();
   }

   public final void destroyApp(boolean var1) {
      if (b != null) {
         GameLib.requestExit();
      }
   }
}
