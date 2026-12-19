import java.io.ByteArrayInputStream;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;

class ClassA implements Runnable {
   int a;
   int b;
   int c;
   ClassB d;
   private int g;
   private int h;
   public int e;
   private boolean i;
   private static int j = 40;
   private static final int k = 2;
   private static int l;
   static int f;
   private static boolean m;
   private static byte[][] n;
   private static int[] o;
   private static Player[] p;
   private static int[] q;
   private static int[] r;
   private static int[] s;
   private static int[] t;
   private static int[] u;
   private static int[] v;
   private static int[] w;
   private static int[] x;
   private static boolean y = false;
   private static int z = 4;
   private static int[] A;
   private static int[][] B;
   private static byte[][][] C;
   private static Image[][] D;
   private static Graphics[][] E;
   private static ClassB[] F;

   ClassA() {
      this.a();
   }

   final void a() {
      this.a = 0;
      this.b = 0;
      this.g = -1;
      this.h = 0;
      this.d = null;
      this.c = 0;
      this.e = 0;
      this.i = true;
   }

   final void a(int var1, int var2) {
      this.a = var1;
      this.b = var2;
   }

   final void a(int var1) {
      this.b(var1, -1);
   }

   void b(int var1, int var2) {
      if (this.i || var1 != this.g) {
         this.g = var1;
         this.b(0);
         this.i = false;
      }
   }

   final int b() {
      return this.g;
   }

   final int b(int var1) {
      if (this.g < 0) {
         return -1;
      } else {
         int var2 = this.d();

         while (var1 > var2) {
            var1 -= var2;
         }

         this.h = var1;
         this.e = 0;
         return var1;
      }
   }

   final int c() {
      return this.h;
   }

   final int d() {
      return this.g >= 0 ? this.d.a(this.g) : -1;
   }

   final int e() {
      return this.g >= 0 ? this.d.a(this.g, this.h) * j : 0;
   }

   final void f() {
      if (this.g >= 0) {
         this.d.a(ClassD.a_, this.g, this.h, this.a, this.b, this.c, 0, 0);
      }
   }

   private static int n(int var0) {
      while (var0 >= 7) {
         var0 -= 7;
      }

      while (var0 < 0) {
         var0 += 7;
      }

      return var0;
   }

   private static int c(int var0, int var1) {
      return var0 * 7 * 5 + var1 * 5;
   }

   private static int d(int var0, int var1) {
      return v[c(var0, w[var0]) + var1];
   }

   private static void a(int var0, int var1, int var2, int var3, int var4, int var5) {
      if (m) {
         int var6 = w[var0];
         int var7 = x[var0];
         var6 = n(var6 + var7);

         for (int var9 = 0; var9 < var7; var9++) {
            int var8 = n(var6 - var9 - 1);
            var8 = c(var0, var8);
            if (v[var8] == var1 && (var1 != 3 && var1 != 1 || v[var8 + 2] >= var3)) {
               v[var8] = 0;
            }
         }

         int var12 = c(var0, var6);
         v[var12] = var1;
         v[var12 + 1] = var2;
         v[var12 + 2] = var3;
         v[var12 + 3] = var4;
         v[var12 + 4] = var5;
         x[var0]++;
      }
   }

   static void c(int var0) {
      p = new Player[k];
      q = new int[k];
      r = new int[k];
      s = new int[k];
      t = new int[k];
      u = new int[k];
      v = new int[k * 7 * 5];
      w = new int[k];
      x = new int[k];

      for (int var1 = 0; var1 < k; var1++) {
         q[var1] = -1;
         w[var1] = 0;
         x[var1] = 0;
      }

      f = 10;
      n = new byte[10][];
      o = new int[f];
      l = 100;
      m = true;
   }

   static void a(String var0, int var1) {
      boolean var3 = true;
      if (m && var1 >= 0) {
         ClassD.a(var0);
         byte[] var8 = ClassD.e(var1);
         boolean var5 = true;
         var1 = ClassD.j;
         byte[] var6 = var8;
         if (m) {
            n[var1] = var6;
            o[var1] = var1;
         }
      }
   }

   static void d(int var0) {
      if (m) {
         if (var0 >= 0) {
            n[var0] = null;
            ClassD.j();
         }
      }
   }

   static final void e(int var0) {
      a(var0, 2, -1, -1, -1, -1);
   }

   static void a(int var0, int var1, int var2, int var3, int var4) {
      if (var1 >= 0) {
         a(var0, 3, var1, var4, 100, 1);
      }
   }

   static final void f(int var0) {
      byte var1 = 4;
      a(var0, 4, -1, -1, -1, -1);
   }

   private static void o(int var0) {
      int var1 = d(var0, 1);
      int var2 = d(var0, 2);
      if (s[var0] != 2 || r[var0] >= var2) {
         if (q[var0] != var1 || s[var0] == 0) {
            p(var0);
            p[var0] = Manager.createPlayer(new ByteArrayInputStream(n[var1]), ClassD.g(o[var1]));
            if (p[var0] != null) {
               p[var0].realize();
               p[var0].prefetch();
               s[var0] = 1;
               q[var0] = var1;
            }
         }
      }
   }

   static void g(int var0) {
      if (m) {
         l = var0;

         try {
            for (int var2 = 0; var2 < k; var2++) {
               if (p[var2] != null && p[var2] != null) {
                  ((VolumeControl)p[var2].getControl("VolumeControl")).setLevel(t[var2] * l * 100 / 10000);
               }
            }
         } catch (Exception var1) {
         }
      }
   }

   static void g() {
      if (m) {
         for (int var0 = 0; var0 < k; var0++) {
            if (x[var0] > 0 && s[var0] == 2) {
               boolean var1;
               try {
                  var1 = h(var0);
               } catch (Exception var7) {
                  var1 = false;
               }

               if (!var1) {
                  s[var0] = 1;
               }
            }

            while (x[var0] > 0) {
               try {
                  switch (d(var0, 0)) {
                     case 1:
                        o(var0);
                        break;
                     case 2:
                        p(var0);
                        break;
                     case 3:
                        o(var0);
                        if (s[var0] == 1 && p[var0] != null) {
                           int var2 = d(var0, 1);
                           int var3 = d(var0, 2);
                           int var4 = d(var0, 4);
                           int var5 = d(var0, 3);
                           if (var4 == 0) {
                              p[var0].setLoopCount(-1);
                           } else {
                              p[var0].setLoopCount(var4);
                           }

                           ((VolumeControl)p[var0].getControl("VolumeControl")).setLevel(var5 * l * 100 / 10000);
                           p[var0].start();
                           s[var0] = 2;
                           t[var0] = var5;
                           u[var0] = var4;
                           r[var0] = var3;
                           q[var0] = var2;
                        }
                        break;
                     case 4:
                        if (p[var0] != null) {
                           p[var0].stop();
                           s[var0] = 1;
                           p(var0);
                        }
                        break;
                     case 5:
                        if (s[var0] == 2 && p[var0] != null) {
                           p[var0].stop();
                           s[var0] = 3;
                        }
                        break;
                     case 6:
                        if (s[var0] == 3 && p[var0] != null) {
                           p[var0].start();
                           s[var0] = 2;
                        }
                  }
               } catch (Exception var6) {
               }

               w[var0] = n(w[var0] + 1);
               x[var0]--;
            }
         }
      }
   }

   public void run() {
   }

   protected static boolean h(int var0) {
      if (!m) {
         return false;
      } else {
         return p[var0] == null ? false : p[var0].getState() == 400;
      }
   }

   private static void p(int var0) {
      if (m) {
         if (p[var0] != null) {
            p[var0].stop();
            p[var0].deallocate();
            p[var0].close();
            p[var0] = null;
            ClassD.j();
         }

         s[var0] = 0;
      }
   }

   static void h() {
      for (int var0 = 0; var0 < k; var0++) {
         f(var0);
      }

      g();
   }

   static void a(int var0, int var1, int var2, int var3) {
      A = new int[8];
      B = new int[z][15];
      C = new byte[z][2][];
      D = new Image[z][1];
      E = new Graphics[z][1];
      F = new ClassB[z];
      A[0] = var0;
      A[1] = var1;
      A[2] = 16;
      A[4] = 0;
      A[5] = 16;
      A[7] = 0;
      y = true;
   }

   private static final boolean e(int var0, int var1) {
      return (B[var0][14] & var1) != 0;
   }

   private static final void a(int var0, int var1, boolean var2) {
      if (var2) {
         B[var0][14] = B[var0][14] | var1;
      } else {
         B[var0][14] = B[var0][14] & ~var1;
      }
   }

   static void a(int var0, byte[] var1, byte[] var2, byte[] var3, ClassB var4, int var5, int var6, int var7, int var8) {
      if (y) {
         a(var0, false);
         C[var0][0] = var2;
         C[var0][1] = var3;
         B[var0][2] = ClassD.a(var1, 0);
         B[var0][3] = ClassD.a(var1, 2);
         B[var0][4] = B[var0][2] * A[2];
         B[var0][5] = B[var0][3] * A[5];
         F[var0] = var4;

         try {
            int var10 = A[0] % A[2];
            int var12 = 1 + (var10 != 0 ? 1 : 0);
            B[var0][6] = A[0] - var10 + var12 * A[2];
            int var11 = A[1] % A[5];
            int var13 = 1 + (var11 != 0 ? 1 : 0);
            B[var0][7] = A[1] - var11 + var13 * A[5];
            if (0 == var0) {
               if (D[var0][0] == null || D[var0][0].getWidth() != B[var0][6] || D[var0][0].getHeight() != B[var0][7]) {
                  D[var0][0] = Image.createImage(B[var0][6], B[var0][7]);
                  E[var0][0] = D[var0][0].getGraphics();
               }
            } else {
               D[var0][0] = D[0][0];
               E[var0][0] = E[0][0];
            }

            a(var0, 4, true);
         } catch (Exception var9) {
         }

         B[var0][8] = -1;
         B[var0][9] = -1;
         B[var0][10] = -1;
         B[var0][11] = -1;
         B[var0][0] = 1;
         B[var0][1] = 1;
         B[var0][12] = 0;
         B[var0][13] = 0;
         a(var0, 1, var7 == 1);
         a(var0, 2, var8 == 1);
         a(var0, 8, false);
      }
   }

   static void i(int var0) {
      a(var0, true);
   }

   private static void a(int var0, boolean var1) {
      if (y) {
         B[var0] = new int[15];
         if (var1) {
            D[var0] = new Image[1];
            E[var0] = new Graphics[1];
         }

         C[var0] = new byte[2][];
         F[var0] = null;
      }
   }

   static void a(Graphics var0, int var1, int var2, int var3) {
      if (y) {
         var1 = 0;
         int var4 = 0;
         int var5 = 0;
         int var6 = 0;
         if (var0 != null) {
            var1 = var0.getClipX();
            var4 = var0.getClipY();
            var5 = var0.getClipWidth();
            var6 = var0.getClipHeight();
         }

         int var7 = A[0];
         int var8 = A[1];
         if (var3 == -1) {
            for (int var19 = 0; var19 < z; var19++) {
               a(var0, 0, 0, var19);
            }
         } else if (B[var3][0] == 1 && B[var3][1] == 1) {
            int var9 = B[var3][12];
            int var10 = B[var3][13];
            if (e(var3, 4)) {
               int var15 = var9;
               int var16 = var10;
               if (var9 < 0) {
                  var15 = var9 - A[2];
               }

               if (var10 < 0) {
                  var16 = var10 - A[5];
               }

               int var11 = var15 / A[2];
               int var12 = var16 / A[5];
               int var13 = var11 + B[var3][6] / A[2] - 1;
               int var14 = var12 + B[var3][7] / A[5] - 1;
               if (B[var3][8] != var11 || B[var3][10] != var13) {
                  if (B[var3][8] >= var11 && B[var3][10] >= var13) {
                     if (B[var3][8] > var13) {
                        var15 = var11;
                        var16 = var13;
                     } else {
                        var15 = var11;
                        var16 = B[var3][8] - 1;
                     }
                  } else if (B[var3][10] < var11) {
                     var15 = var11;
                     var16 = var13;
                  } else {
                     var15 = B[var3][10] + 1;
                     var16 = var13;
                  }

                  b(E[var3][0], var3, var15, var12, var16 - var15, var14 - var12, 0, 0);
                  B[var3][8] = var11;
                  B[var3][10] = var13;
               }

               if (B[var3][9] != var12 || B[var3][11] != var14) {
                  if (B[var3][9] >= var12 && B[var3][11] >= var14) {
                     if (B[var3][9] > var14) {
                        var15 = var12;
                        var16 = var14;
                     } else {
                        var15 = var12;
                        var16 = B[var3][9] - 1;
                     }
                  } else if (B[var3][11] < var12) {
                     var15 = var12;
                     var16 = var14;
                  } else {
                     var15 = B[var3][11] + 1;
                     var16 = var14;
                  }

                  b(E[var3][0], var3, var11, var15, var13 - var11, var16 - var15, 0, 0);
                  B[var3][9] = var12;
                  B[var3][11] = var14;
               }

               if (var0 != null) {
                  while (var9 < 0) {
                     var9 += B[var3][6];
                  }

                  while (var10 < 0) {
                     var10 += B[var3][7];
                  }

                  var11 = var9 % B[var3][6];
                  var12 = var10 % B[var3][7];
                  var9 = (var9 + var7) % B[var3][6];
                  var10 = (var10 + var8) % B[var3][7];
                  if (var9 > var11) {
                     if (var10 > var12) {
                        a(var0, var3, var11, var12, var7, var8, 0, var2 + 0);
                     } else {
                        a(var0, var3, var11, var12, var7, var8 - var10, 0, var2 + 0);
                        a(var0, var3, var11, 0, var7, var10, 0, var8 - var10 + var2);
                     }
                  } else if (var10 > var12) {
                     a(var0, var3, var11, var12, var7 - var9, var8, 0, var2 + 0);
                     a(var0, var3, 0, var12, var9, var8, var7 - var9, var2 + 0);
                  } else {
                     a(var0, var3, var11, var12, var7 - var9, var8 - var10, 0, var2 + 0);
                     a(var0, var3, var11, 0, var7 - var9, var10, 0, var8 - var10 + var2);
                     a(var0, var3, 0, var12, var9, var8 - var10, var7 - var9, var2 + 0);
                     a(var0, var3, 0, 0, var9, var10, var7 - var9, var8 - var10 + var2);
                  }
               }
            } else {
               int var22 = var9;
               int var25 = var10;
               if (var9 < 0) {
                  var22 = var9 - A[2];
               }

               if (var10 < 0) {
                  var25 = var10 - A[5];
               }

               var22 /= A[2];
               var25 /= A[5];
               int var27;
               if ((var27 = var7 / A[2]) * A[2] < var7) {
                  var27++;
               }

               int var28;
               if ((var28 = var8 / A[5]) * A[5] < var8) {
                  var28++;
               }

               int var31 = var22 * A[2] - var9;
               int var34 = var25 * A[5] - var10;
               b(var0, var3, var22, var25, var27, var28, var31, var34 + var2);
            }

            if (var0 != null) {
               var0.setClip(var1, var4, var5, var6);
            }
         }
      }
   }

   private static void a(Graphics var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      var0.setClip(var6, var7, var4, var5);
      var0.drawImage(D[var1][0], var6 - var2, var7 - var3, 0);
   }

   private static void b(Graphics var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      boolean var8 = e(var1, 4);
      boolean var9 = e(var1, 1);
      boolean var10 = e(var1, 2);
      int var11 = B[var1][2];
      int var12 = B[var1][3];
      byte[] var13 = C[var1][0];
      byte[] var14 = C[var1][1];
      int var15 = A[2];
      int var16 = A[5];
      if (var8) {
         var6 = var2 * A[2] % B[var1][6] + var6;
         var7 = var3 * A[5] % B[var1][7] + var7;
         if (var6 < 0) {
            var6 += B[var1][6];
         }

         if (var7 < 0) {
            var7 += B[var1][7];
         }
      } else {
         var6 = var6;
         var7 = var7;
      }

      if (!var9) {
         if (var2 < 0) {
            var4 += var2;
            var2 = 0;
         }

         if (var2 + var4 >= var11) {
            var4 = var11 - var2;
         }
      } else {
         while (var2 < 0) {
            var2 += var11;
         }

         while (var2 >= var11) {
            var2 -= var11;
         }
      }

      if (!var10) {
         if (var3 < 0) {
            var5 += var3;
            var3 = 0;
         }

         if (var3 + var5 >= var12 && (var5 = var12 - var3) == 0) {
            return;
         }
      } else {
         while (var3 < 0) {
            var3 += var12;
         }

         while (var3 >= var12) {
            var3 -= var12;
         }
      }

      while (var5-- >= 0) {
         int var17 = var6;
         int var18 = var4;
         int var19 = var2;

         while (var18-- >= 0) {
            int var20;
            int var21;
            if ((var20 = var19 + var3 * var11) < var13.length && (var21 = var13[var20] & 255) != 255) {
               if (var14 == null) {
                  var20 = 0;
               } else {
                  var20 = var14[var20] & 255;
               }

               if (F[var1].a() == 0) {
                  F[var1].b(var0, var21, var17, var7, var20);
               } else {
                  int var22 = var17;
                  int var23 = var7;
                  if ((var20 & 1) != 0) {
                     var22 = var17 + A[2];
                  }

                  if ((var20 & 2) != 0) {
                     var23 = var7 + A[5];
                  }

                  F[var1].a(var0, var21, var22, var23, var20);
               }
            }

            if (++var19 >= var11) {
               if (!var9) {
                  break;
               }

               var19 = 0;
            }

            var17 += var15;
            if (var8 && var17 >= B[var1][6]) {
               var17 = 0;
            }
         }

         if (++var3 >= var12) {
            if (!var10) {
               break;
            }

            var3 = 0;
         }

         var7 += var16;
         if (var8 && var7 >= B[var1][7]) {
            var7 = 0;
         }
      }
   }

   static final void a(int var0, int var1, int var2) {
      B[var0][12] = var1;
      B[var0][13] = e(var0, 8) ? B[var0][5] - A[1] - var2 : var2;
      if (!e(var0, 1)) {
         if (B[var0][12] < 0) {
            B[var0][12] = 0;
         } else if (B[var0][12] + A[0] > B[var0][4]) {
            B[var0][12] = B[var0][4] - A[0];
         }
      }

      if (!e(var0, 2)) {
         if (B[var0][13] < 0) {
            B[var0][13] = 0;
            return;
         }

         if (B[var0][13] + A[1] > B[var0][5]) {
            B[var0][13] = B[var0][5] - A[1];
         }
      }
   }

   static final int j(int var0) {
      return B[1][12];
   }

   static final int k(int var0) {
      return e(1, 8) ? B[1][5] - A[1] - B[1][13] : B[1][13];
   }

   static final int l(int var0) {
      return B[1][4];
   }

   static final int m(int var0) {
      return B[1][5];
   }
}
