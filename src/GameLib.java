import java.io.InputStream;
import java.util.Hashtable;
import java.util.Random;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.midlet.MIDlet;

public abstract class GameLib extends Canvas implements Runnable {
   public static Graphics a_ = null;
   private static Graphics k = null;
   static boolean b_;
   private static int l;
   private static long m;
   private static long n;
   static boolean c;
   private static int o = 0;
   private static int p = 0;
   private static Display q;
   private static boolean r;
   static MIDlet d;
   private static int s = 62;
   private long t;
   private Image u = null;
   private Graphics v = null;
   static int e;
   private static long w;
   private static int x;
   static int f;
   static GameLib g;
   private static byte[] y;
   private static byte[] z;
   private static int A = -9999;
   private static Hashtable B;
   private static Hashtable C;
   private static int D = 256;
   private static Random E;
   private static int[] F;
   private static int[] G;
   private static int H = 256;
   static final int h = l(90);
   static final int i = l(180);
   private static int I = l(270);
   private static int J = l(360);
   private static int K = 804;
   private static String L;
   private static InputStream M;
   private static int N;
   private static short O;
   private static int[] P;
   private static short Q;
   private static short[] R;
   private static int S;
   static int j;
   private static boolean T;
   private static byte[] U;
   private static byte[][] V;
   private static int W = 0;
   private static int X;
   private static String Y = "UTF-8";
   private static byte[] Z;
   private static int[] aa;
   private static String[] ab;
   private static String ac = "EN";
   private static String ad = "DE";
   private static String ae = "FR";
   private static String af = "IT";
   private static String ag = "ES";
   private static String ah = "BR";
   private static String ai = "PT";
   private static String aj = "JP";
   private static String ak = "CN";
   private static String al = "KR";
   private static String am = "RU";
   private static String an = "TR";
   private static String ao = "PL";
   private static String ap = "CZ";

   abstract void a();

   public GameLib(Object var1, Object var2) {
      g = this;
      l = -1;
      r = true;
      d = (MIDlet)var1;
      q = (Display)var2;
      this.o();
      C = new Hashtable();
      (B = new Hashtable()).put(new Integer(48), new Integer(6));
      B.put(new Integer(49), new Integer(7));
      B.put(new Integer(50), new Integer(1));
      B.put(new Integer(51), new Integer(9));
      B.put(new Integer(52), new Integer(3));
      B.put(new Integer(53), new Integer(5));
      B.put(new Integer(54), new Integer(4));
      B.put(new Integer(55), new Integer(13));
      B.put(new Integer(56), new Integer(2));
      B.put(new Integer(57), new Integer(15));
      B.put(new Integer(35), new Integer(17));
      B.put(new Integer(42), new Integer(16));
      B.put(new Integer(21), new Integer(18));
      B.put(new Integer(22), new Integer(19));
      C.put(new Integer(20), new Integer(5));
      C.put(new Integer(1), new Integer(1));
      C.put(new Integer(6), new Integer(2));
      C.put(new Integer(2), new Integer(3));
      C.put(new Integer(5), new Integer(4));
      w = System.currentTimeMillis();
      this.t = w;
   }

   protected final void b() {
      if (l < 0) {
         o = 176;
         p = 220;
         y = new byte[20];
         z = new byte[20];
         long var1 = System.currentTimeMillis();
         if (E == null) {
            E = new Random(var1);
         } else {
            E.setSeed(var1);
         }

         l = 0;
         new Thread(this).start();
      }
   }

   protected static void c() {
      b_ = true;
   }

   protected final void d() {
      if (b_) {
         long var1;
         m = var1 = System.currentTimeMillis();
         w = var1;
         this.t = var1;
         b_ = false;
         this.o();
         c = true;
         this.repaint();
         if (y != null && z != null) {
            for (int var3 = 0; var3 < 20; var3++) {
               y[var3] = 0;
               z[var3] = 0;
            }
         }
      }
   }

   public void hideNotify() {
      b_ = true;
   }

   public void showNotify() {
      this.d();
   }

   public void sizeChanged(int var1, int var2) {
      o = var1;
      p = var2;
   }

   private void o() {
      if (q.getCurrent() != this) {
         q.setCurrent(this);
      }

      this.setFullScreenMode(true);
   }

   protected static void e() {
      l = -1;
   }

   public void run() {
      try {
         this.o();
         r = false;

         while (l >= 0) {
            if (!b_) {
               this.repaint();
               this.serviceRepaints();
               long var1 = System.currentTimeMillis();
               this.t = Math.min(this.t, var1);

               try {
                  Thread.sleep(Math.max(1L, s - (var1 - this.t)));
               } catch (Exception var5) {
               }

               this.t = System.currentTimeMillis();
            } else {
               this.t = Math.min(this.t, System.currentTimeMillis());

               try {
                  Thread.sleep(1L);
               } catch (Exception var4) {
               }
            }
         }
      } catch (Exception var6) {
         l = -1;
      }

      y = null;
      z = null;
      V = null;
      System.gc();
      d.notifyDestroyed();
   }

   public void paint(Graphics var1) {
      Graphics var2 = var1;
      GameLib var3 = this;
      long var4 = System.currentTimeMillis() - n;
      n = System.currentTimeMillis();
      if (var4 > 4000 && n != 0L) {
         b_ = true;
         this.d();
      }

      if (!b_ && !r) {
         r = true;

         for (int var6 = 0; var6 < 20; var6++) {
            y[var6] = z[var6];
            if (z[var6] != 0) {
               if (z[var6] < 0) {
                  z[var6] = 0;
               } else if (z[var6] < 126) {
                  z[var6]++;
                  if (var6 >= 18) {
                     z[var6] = (byte)(-z[var6]);
                  }
               }
            }
         }

         if ((e = (int)((m = System.currentTimeMillis()) - w)) < 0) {
            e = 0;
         }

         if (e > 1000) {
            e = 1000;
         }

         w = m;
         x = x + e;
         f++;

         try {
            k = var2;
            a_ = var2;
            var3.a();
         } catch (Exception var7) {
            l = -1;
         }

         c = false;
         r = false;
      }
   }

   protected void keyPressed(int var1) {
      byte var2 = k(var1);
      if (z[var2] <= 0) {
         if (z[var2] < 0) {
            z[var2] = 0;
         }

         if (z[var2] < 126) {
            z[var2]++;
         }
      }
   }

   protected void keyReleased(int var1) {
      byte var2 = k(var1);
      if (z[var2] > 0) {
         z[var2] = (byte)(-z[var2]);
      }
   }

   public static void a(boolean var0, int var1, int var2) {
      Object var3 = null;
      Integer var4 = new Integer(var1);
      Hashtable var5 = B;
      if ((Integer)B.get(var4) != null) {
         var5.remove(var4);
      }

      var5.put(var4, new Integer(var2));
   }

   private static byte k(int var0) {
      if (var0 < 0) {
         var0 = -var0;
      }

      Integer var1 = new Integer(var0);
      Integer var2;
      if ((var2 = (Integer)B.get(var1)) != null) {
         return var2.byteValue();
      } else {
         Integer var3;
         return (var3 = (Integer)C.get(var1)) != null ? var3.byteValue() : 0;
      }
   }

   static void a(String var0, int var1, int var2) {
      a(var0);
      F = (int[])f(0);
      f(1);
      g();
   }

   static final int f() {
      return E.nextInt();
   }

   private static int l(int var0) {
      return var0 * H / 360;
   }

   static int a(int var0) {
      return var0 * 360 >> 8;
   }

   static int b(int var0) {
      return c(h - var0);
   }

   static int c(int var0) {
      if (var0 < 0) {
         var0 = -var0;
      }

      int var1;
      if ((var1 = var0 & J - 1) <= h) {
         return F[var1];
      } else if (var1 < i) {
         int var2 = i - var1;
         return -F[var2];
      } else if (var1 <= I) {
         int var3 = var1 - i;
         return -F[var3];
      } else {
         int var4 = J - var1;
         return F[var4];
      }
   }

   private static int m(int var0) {
      int var1;
      return (var1 = c(var0)) == 0 ? Integer.MAX_VALUE : (b(var0) << 8) / var1;
   }

   private static int a(int var0, int var1, int var2) {
      for (int var3 = var0; var3 < var1; var3++) {
         if (m(var3) <= var2 && var2 < m(var3 + 1)) {
            return var3;
         }
      }

      if (var0 == h || var1 == h) {
         return h;
      } else {
         return var0 != I && var1 != I ? 0 : I;
      }
   }

   static int a(int var0, int var1) {
      if (G == null) {
         G = new int[D + 1];

         for (int var2 = 0; var2 < D + 1; var2++) {
            int var4 = D;
            G[var2] = D > 0
               ? (var2 > 0 ? a(0, h, var2 * D / var4) : (var2 == 0 ? 0 : a(I, J, var2 * D / var4)))
               : (var4 == 0 ? (var2 > 0 ? h : (var2 == 0 ? 0 : I)) : (var2 > 0 ? a(h, i, var2 * D / var4) : (var2 == 0 ? i : a(i, I, var2 * D / var4))));
         }
      }

      if (var0 == 0) {
         if (var1 > 0) {
            return h;
         } else {
            return var1 == 0 ? 0 : I;
         }
      } else if (var0 > 0) {
         if (var1 >= 0) {
            if (var0 >= var1) {
               int var5 = var1 * D / var0;
               return G[var5];
            } else {
               int var6 = var0 * D / var1;
               return h - G[var6];
            }
         } else {
            int var7 = -var1;
            if (var0 >= var7) {
               int var8 = var7 * D / var0;
               return J - G[var8];
            } else {
               int var9 = var0 * D / var7;
               return I + G[var9];
            }
         }
      } else {
         int var10 = -var0;
         if (var1 >= 0) {
            if (var10 >= var1) {
               int var11 = var1 * D / var10;
               return i - G[var11];
            } else {
               int var12 = var10 * D / var1;
               return h + G[var12];
            }
         } else {
            int var13 = -var1;
            if (var10 >= var13) {
               int var14 = var13 * D / var10;
               return i + G[var14];
            } else {
               int var15 = var10 * D / var13;
               return I - G[var15];
            }
         }
      }
   }

   static int b(int var0, int var1) {
      return (int)((long)var0 * var1 + (D >> 1) >> 8);
   }

   static int c(int var0, int var1) {
      return (int)(((long)var0 << 8 << 1) / var1 + 1L) >> 1;
   }

   static final int d(int var0) {
      return Math.abs(var0);
   }

   static final int d(int var0, int var1) {
      return Math.max(var0, 0);
   }

   static void a(String var0) {
      if (L == null || var0.compareTo(L) != 0) {
         g();
         L = var0;
         M = d(var0);
         O = (short)r();
         R = new short[Q = (short)r()];

         for (int var1 = 0; var1 < Q; var1++) {
            R[var1] = (short)r();
         }

         S = 0;
         p();
      }
   }

   private static InputStream d(String var0) {
      return "".getClass().getResourceAsStream(var0);
   }

   private static void p() {
      int var0;
      if (S == Q - 1) {
         var0 = O - R[S];
      } else {
         var0 = R[S + 1] - R[S];
      }

      P = new int[var0 + 1];

      for (int var1 = 0; var1 < var0 + 1; var1++) {
         P[var1] = q() & 0xFF | (q() & 0xFF) << 8 | (q() & 0xFF) << 16 | (q() & 0xFF) << 24;
      }
   }

   static void g() {
      if (M != null) {
         try {
            M.close();
         } catch (Exception var0) {
         }

         M = null;
      }

      N = 0;
      System.gc();
   }

   private static int n(int var0) {
      int var1 = Q - 1;

      while (var1 >= 0 && R[var1] > var0) {
         var1--;
      }

      if (S != var1) {
         S = var1;
         g();
         if (S == 0) {
            String var2 = L;
            L = null;
            a(var2);
         } else {
            M = d(L + "." + S);
            p();
         }
      } else if (M == null) {
         if (S == 0) {
            String var3 = L;
            L = null;
            a(var3);
         } else {
            M = d(L + "." + S);
         }
      }

      int var4 = var0 - R[S];
      int var5 = P[var4];
      int var6 = P[var4 + 1] - P[var4];
      int var7 = var5;
      if (N != var5) {
         if (N > var5) {
            g();
            if (S == 0) {
               M = d(L);
            } else {
               M = d(L + "." + S);
            }
         } else {
            var7 = var5 - N;
         }

         o(var7);
      }

      T = false;
      if (var6 > 0) {
         j = q() & 0xFF;
         var6--;
      }

      return var6;
   }

   static byte[] e(int var0) {
      int var1 = n(var0);
      Object var2 = null;
      byte[] var3;
      a(var3 = new byte[var1], 0, var3.length);
      return var3;
   }

   private static void o(int var0) {
      if (var0 != 0) {
         if (U == null) {
            U = new byte[256];
         }

         while (var0 > 256) {
            a(U, 0, 256);
            var0 -= 256;
         }

         if (var0 > 0) {
            a(U, 0, var0);
         }
      }
   }

   private static int q() {
      int var0 = 0;

      try {
         var0 = M.read();
      } catch (Exception var1) {
      }

      N++;
      return var0;
   }

   private static int r() {
      return q() & 0xFF | (q() & 0xFF) << 8;
   }

   private static int a(byte[] var0, int var1, int var2) {
      int var3 = 0;
      int var4 = var2;
      boolean var5 = false;

      try {
         while (var4 > 0) {
            int var6 = M.read(var0, var3, var4);
            var4 -= var6;
            var3 += var6;
         }
      } catch (Exception var7) {
      }

      N += var2;
      return var2;
   }

   static Object f(int var0) {
      n(var0);
      W = 0;
      Object var1 = a(M);
      N = N + W;
      return var1;
   }

   static void b(String var0) {
      if (V == null) {
         InputStream var1 = M;
         M = d(var0);
         int var2;
         V = new byte[var2 = q()][];

         for (int var3 = 0; var3 < var2; var3++) {
            int var4 = q();
            V[var3] = new byte[var4];
            a(V[var3], 0, var4);
         }

         try {
            M.close();
         } catch (Exception var5) {
         }

         M = var1;
      }
   }

   static String g(int var0) {
      if (var0 >= V.length) {
         return "";
      } else {
         try {
            return new String(V[var0], "UTF-8");
         } catch (Exception var1) {
            return "";
         }
      }
   }

   static final int h() {
      return o;
   }

   static final int i() {
      return p;
   }

   static final void j() {
      System.gc();
   }

   static final void h(int var0) {
      a_.setColor(var0);
   }

   static final int k() {
      return a_.getClipX();
   }

   static final int l() {
      return a_.getClipY();
   }

   static final int m() {
      return a_.getClipWidth();
   }

   static final int n() {
      return a_.getClipHeight();
   }

   static final void a(int var0, int var1, int var2, int var3) {
      a_.setClip(var0, var1, var2, var3);
   }

   static final void b(int var0, int var1, int var2, int var3) {
      a_.drawLine(var0, var1, var2, var3);
   }

   static final void c(int var0, int var1, int var2, int var3) {
      a_.fillRect(var0, var1, var2, var3);
   }

   static final void d(int var0, int var1, int var2, int var3) {
      a_.drawRect(var0, var1, var2, var3);
   }

   static final void a(int var0, int var1, int var2, int var3, int var4, int var5) {
      a_.fillTriangle(var0, var1, var2, var3, var4, var5);
   }

   static short a(byte[] var0, int var1) {
      return (short)(var0[var1++] & 255 | (var0[var1] & 255) << 8);
   }

   static int b(byte[] var0, int var1) {
      return var0[var1++] & 0xFF | (var0[var1++] & 0xFF) << 8 | (var0[var1++] & 0xFF) << 16 | (var0[var1] & 0xFF) << 24;
   }

   private static Object a(InputStream var0) {
      Object var1 = null;

      try {
         int var2;
         int var3 = (var2 = b(var0)) >> 4;
         int var4 = var2 & 7;
         int var5;
         if ((var2 & 8) != 0) {
            var5 = c(var0);
         } else {
            var5 = b(var0);
         }

         switch (var4) {
            case 0:
               byte[] var6 = new byte[var5];

               for (int var7 = 0; var7 < var5; var7++) {
                  var6[var7] = (byte)b(var0);
               }

               var1 = var6;
               break;
            case 1:
               short[] var8 = new short[var5];
               if (var3 == 0) {
                  for (int var9 = 0; var9 < var5; var9++) {
                     var8[var9] = (byte)b(var0);
                  }
               } else {
                  for (int var10 = 0; var10 < var5; var10++) {
                     var8[var10] = (short)c(var0);
                  }
               }

               var1 = var8;
               break;
            case 2:
               int[] var11 = new int[var5];
               if (var3 == 0) {
                  for (int var12 = 0; var12 < var5; var12++) {
                     var11[var12] = (byte)b(var0);
                  }
               } else if (var3 == 1) {
                  for (int var13 = 0; var13 < var5; var13++) {
                     var11[var13] = (short)c(var0);
                  }
               } else {
                  for (int var14 = 0; var14 < var5; var14++) {
                     var11[var14] = d(var0);
                  }
               }

               var1 = var11;
               break;
            default:
               int var15;
               Object[] var17;
               switch (var15 = var4 & 3) {
                  case 0:
                     if (var3 == 2) {
                        var17 = (Object[])(new byte[var5][]);
                     } else {
                        var17 = (Object[])(new byte[var5][][]);
                     }
                     break;
                  case 1:
                     if (var3 == 2) {
                        var17 = (Object[])(new short[var5][]);
                     } else {
                        var17 = (Object[])(new short[var5][][]);
                     }
                     break;
                  default:
                     if (var3 == 2) {
                        var17 = (Object[])(new int[var5][]);
                     } else {
                        var17 = (Object[])(new int[var5][][]);
                     }
               }

               for (int var23 = 0; var23 < var5; var23++) {
                  var17[var23] = a(var0);
               }

               var1 = var17;
         }
      } catch (Exception var24) {
      }

      return var1;
   }

   private static int b(InputStream var0) throws Exception {
      int var1;
      if ((var1 = var0.read()) >= 0) {
         W++;
      }

      return var1;
   }

   private static int c(InputStream var0) throws Exception {
      return b(var0) & 0xFF | (b(var0) & 0xFF) << 8;
   }

   private static int d(InputStream var0) throws Exception {
      return b(var0) & 0xFF | (b(var0) & 0xFF) << 8 | (b(var0) & 0xFF) << 16 | (b(var0) & 0xFF) << 24;
   }

   private static int a(InputStream var0, byte[] var1, int var2, int var3) {
      int var4 = 0;
      int var5 = var3;
      boolean var6 = false;

      try {
         while (var5 > 0) {
            int var7 = var0.read(var1, var4, var5);
            var5 -= var7;
            var4 += var7;
         }
      } catch (Exception var8) {
      }

      W += var3;
      return var3;
   }

   static String i(int var0) {
      switch (var0) {
         case 0:
            return ac;
         case 1:
            return ad;
         case 2:
            return ae;
         case 3:
            return af;
         case 4:
            return ag;
         case 5:
            return ah;
         case 6:
            return ai;
         case 7:
            return aj;
         case 8:
            return ak;
         case 9:
            return al;
         case 10:
            return am;
         case 11:
            return an;
         case 12:
            return ao;
         case 13:
            return ap;
         default:
            return null;
      }
   }

   private static int e(InputStream var0) {
      try {
         aa = new int[(X = d(var0)) + 1];

         for (int var1 = 1; var1 < X + 1; var1++) {
            aa[var1] = d(var0);
         }

         Z = new byte[aa[X]];
         a(var0, Z, 0, Z.length);
      } catch (Exception var2) {
      }

      return Z.length + (X + 1 << 2);
   }

   static void a(String var0, int var1) {
      if (ab != null) {
         for (int var2 = 0; var2 < X; var2++) {
            ab[var2] = null;
         }

         ab = null;
      }

      aa = null;
      Z = null;
      X = 0;
      a(var0);
      n(0);
      e(M);
      g();
   }

   static final void c(String var0) {
      Y = var0;
   }

   static String j(int var0) {
      try {
         int var1;
         return (var1 = aa[var0 + 1] - aa[var0]) == 0 ? null : new String(Z, aa[var0], var1, Y);
      } catch (Exception var2) {
         return null;
      }
   }
}
