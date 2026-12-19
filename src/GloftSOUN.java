import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public final class GloftSOUN extends MIDlet {
   private static ClassF b = null;
   public static GloftSOUN a;

   public GloftSOUN() {
      a = this;
   }

   public final void startApp() {
      if (b == null) {
         (b = new ClassF(this, Display.getDisplay(this))).b();
      }

      b.d();
   }

   public final void pauseApp() {
      ClassD.c();
   }

   public final void destroyApp(boolean var1) {
      if (b != null) {
         ClassD.e();
      }
   }
}
