import javax.microedition.lcdui.Graphics;

public class ClassE extends ClassA {
   int g;
   int h;
   int i;
   int j;
   byte k;
   int l;
   short m = 999;
   int n;
   int o = -1;
   int p;
   int q;
   private int ab = 1;
   int[] r;
   int[] s;
   private boolean ac;
   int t;
   int u;
   int v;
   byte w = -1;
   short x = -1;
   private boolean ad;
   static ClassG y;
   static ClassE z;
   static ClassE A;
   static ClassE B;
   static ClassE[] C;
   static ClassE D;
   private static int[] ae;
   private static boolean[] af;
   public static ClassE E;
   ClassE F;
   private static ClassE ag;
   static int[] G = new int[32];
   public byte[][] H;
   public int I;
   public static int[][] J = new int[100][];
   public static int K;
   public static int L;
   public static int M;
   public static int N;
   public static int O;
   public short P = -1;
   public short Q;
   public int R;
   public int S;
   public boolean T;
   public int U;
   public int V;
   public static int W = -1;
   private static int[] ah = new int[4];
   private static boolean ai;
   private static final int[] aj = new int[]{0, 1, 0, 1, 0, 2, 1, 1, 0, 1};
   static int X = 0;
   private static final boolean[][] ak = new boolean[][]{
      {true, false, true, false, true},
      {false, true, false, true, false},
      {true, true, true, false, false},
      {false, false, true, true, true},
      {true, true, false, true, true}
   };
   private static int[][] al = new int[2][2];
   byte Y = 0;
   private static byte[][] am = new byte[][]{{0, -20}, {0, -18}, {1, -17}, {-1, -21}, {-1, -18}, {-2, -19}, {2, -18}, {-15, 33}};
   private static byte[][] an = new byte[][]{
      {-12, -26},
      {-12, -14},
      {-11, -26},
      {-9, -15},
      {-12, -20},
      {-6, -11},
      {-10, -18},
      {-1, -7},
      {-9, -10},
      {4, -8},
      {-7, -8},
      {5, -9},
      {-4, -11},
      {9, -10},
      {-15, 14},
      {-7, 16}
   };
   private static byte[][] ao = new byte[][]{
      {-12, -24},
      {-12, -16},
      {-11, -23},
      {-10, -17},
      {-9, -17},
      {-8, -13},
      {-7, -14},
      {-3, -10},
      {-6, -9},
      {-1, -7},
      {-4, -10},
      {2, -10},
      {-1, -11},
      {5, -10},
      {-14, 16},
      {-9, 17}
   };
   public static int Z = 0;
   static int aa = -1;

   public final void i() {
      this.a();
      this.g = 0;
      this.h = 0;
      this.i = 0;
      this.j = 0;
      this.k = 0;
      this.l = 0;
      this.m = 999;
      this.n = 0;
      this.o = -1;
      this.p = 0;
      this.q = 0;
      this.ab = 1;
      this.r = null;
      this.s = null;
      this.ac = false;
      this.t = 0;
      this.u = 0;
      this.v = 0;
      this.w = -1;
      this.x = -1;
      this.ad = false;
      this.F = null;
      this.H = null;
      this.P = -1;
      this.Q = 0;
      this.R = 0;
      this.S = 0;
      this.T = false;
      this.U = 0;
      this.V = 0;
      this.Y = 0;
   }

   static void j() {
      y = null;
      z = null;
      A = null;
      if (C != null) {
         for (int var0 = 0; var0 < C.length; var0++) {
            C[var0] = null;
         }
      }

      C = null;
      ae = null;
      af = null;
      B = null;
      D = null;
      E = null;
      aa = -1;
   }

   final int[] k() {
      int var1 = this.s != null ? this.s.length : 0;
      int[] var2;
      (var2 = new int[var1 + 11])[0] = this.o;
      var2[1] = this.g;
      var2[2] = this.h;
      var2[3] = this.i;
      var2[4] = this.j;
      var2[5] = super.c;
      var2[6] = this.p;
      if (this.l == 40) {
         var2[6] = 0;
      }

      var2[7] = this.q;
      var2[9] = this.b();
      var2[10] = this.c();

      for (int var3 = 0; var3 < var1; var3++) {
         var2[var3 + 11] = this.s[var3];
      }

      return var2;
   }

   final void a(int[] var1) {
      this.g = var1[1];
      this.h = var1[2];
      this.i = var1[3];
      this.j = var1[4];
      super.c = var1[5];
      this.p = var1[6];
      this.q = var1[7];
      this.b(var1[9], 0);
      int var2 = this.s != null ? this.s.length : 0;

      for (int var3 = 0; var3 < var2; var3++) {
         this.s[var3] = var1[var3 + 11];
      }
   }

   final void l() {
      this.n = 0;
      if (y.g - this.g <= ClassF.n << 8 && y.g - this.g >= -(ClassF.n << 8)) {
         if (this.l == 44 && this.p == 0) {
            this.b(this.s[0], 0);
         }

         if (this.l != 37 && this.l != 38 && this.l != 40 && this.l != 39 && this.l != 43 && this.l != 57 && this.l != 47 && this.l != 48) {
            if (super.d != null) {
               try {
                  super.d.a(ClassD.d(this.b(), 0), ClassD.d(this.o(), 0), super.d.d(super.d.b(ClassD.d(this.b(), 0), ClassD.d(this.o(), 0))) - 1, ah, super.c);
                  ah[2] = ah[2] + ah[0];
                  ah[3] = ah[3] + ah[1];
                  ah[0] = this.g + (ah[0] << 8);
                  ah[2] = this.g + (ah[2] << 8);
                  ah[1] = this.h + (ah[1] << 8);
                  ah[3] = this.h + (ah[3] << 8);
               } catch (Exception var3) {
                  System.out.println("error in screen test act id = " + this.m);
                  var3.printStackTrace();
               }
            }
         } else {
            int[] var1 = this.p();

            for (int var2 = 0; var2 < ah.length; var2++) {
               ah[var2] = var1[var2];
            }
         }

         if (a(ah, ClassF.z)) {
            this.n |= 1;
         }

         if (a(this.g, this.h, ClassF.A)) {
            this.n |= 2;
         }

         if ((this.l == 47 || this.l == 43 || this.l == 57 || this.l == 48 || this.l == 40) && a(ah, ClassF.A)) {
            this.n |= 2;
            if (this.l == 43 || this.l == 57) {
               this.n |= 1;
            }
         }
      }
   }

   public static boolean n(int var0) {
      return var0 == 1;
   }

   public static boolean o(int var0) {
      return var0 == 0;
   }

   static final boolean a(int var0, int var1, int var2, int var3, int var4, int var5) {
      return d(var0, var2, var4) && d(var1, var3, var5);
   }

   public static final boolean a(int var0, int var1, int[] var2) {
      return d(var0, var2[0], var2[2]) && d(var1, var2[1], var2[3]);
   }

   private static boolean a(int[] var0, int[] var1) {
      return var0[0] <= var1[2] && var0[2] >= var1[0] && var0[1] <= var1[3] && var0[3] >= var1[1];
   }

   static final boolean a(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      return var0 <= var6 && var2 >= var4 && var1 <= var7 && var3 >= var5;
   }

   private static boolean a(ClassE var0, ClassE var1) {
      int var2 = 0;
      int var3 = 0;
      int var4 = 0;
      int var5 = 0;
      int var6 = 0;
      int var7 = 0;
      int var8 = 0;
      int var9 = 0;
      if (var0.t >= 0) {
         var3 = var0.t;
      } else {
         var2 = var0.t;
      }

      if (var0.u >= 0) {
         var5 = var0.u;
      } else {
         var4 = var0.u;
      }

      if (var1.t >= 0) {
         var7 = var1.t;
      } else {
         var6 = var1.t;
      }

      if (var1.u >= 0) {
         var9 = var1.u;
      } else {
         var8 = var1.u;
      }

      return a(
         var0.r[0] + var0.g + var2,
         var0.r[1] + var0.h + var4,
         var0.r[2] + var0.g + var3,
         var0.r[3] + var0.h + var5,
         var1.r[0] + var1.g + var6,
         var1.r[1] + var1.h + var8,
         var1.r[2] + var1.g + var7,
         var1.r[3] + var1.h + var9
      );
   }

   private static boolean a(ClassE var0, int[] var1) {
      return a(var0.r[0] + var0.g, var0.r[1] + var0.h, var0.r[2] + var0.g, var0.r[3] + var0.h, var1[0], var1[1], var1[2], var1[3]);
   }

   private static boolean b(ClassE var0, ClassE var1) {
      return a(var0.g, var0.h, var1.g + var1.r[0], var1.h + var1.r[1], var1.g + var1.r[2], var1.h + var1.r[3]);
   }

   private boolean D() {
      return a(y.g, y.h, this.r);
   }

   private static boolean a(int[] var0, int var1, int[] var2, int var3) {
      return var0[0] <= var2[6] && var2[4] <= var0[2] && var0[1] <= var2[7] && var2[5] <= var0[3];
   }

   private static boolean d(int var0, int var1, int var2) {
      return var1 < var2 ? var0 >= var1 && var0 <= var2 : var0 >= var2 && var0 <= var1;
   }

   private static boolean c(int var0, int var1, int var2, int var3) {
      return var1 < var2 ? var0 >= var1 - var3 && var0 <= var2 + var3 : var0 >= var2 - var3 && var0 <= var1 + var3;
   }

   public static final int c(int var0, int var1) {
      if (var0 < 0) {
         var0 = -var0;
      }

      if (var1 < 0) {
         var1 = -var1;
      }

      int var2;
      if (var0 < var1) {
         var2 = var0;
         var0 = var1;
      } else {
         var2 = var1;
         var0 = var0;
      }

      return (var0 << 8) + (var0 << 3) - (var0 << 4) - (var0 << 1) + (var2 << 7) - (var2 << 5) + (var2 << 3) - (var2 << 1) >> 8;
   }

   public boolean a(boolean var1) {
      var1 = var1 ? ClassF.T : ClassF.U;
      return (super.c & 1) == 0 ? (var1 & 4242) != 0 : (var1 & 8776) != 0;
   }

   public boolean b(boolean var1) {
      var1 = var1 ? ClassF.T : ClassF.U;
      return (super.c & 1) != 0 ? (var1 & 4242) != 0 : (var1 & 8776) != 0;
   }

   ClassE() {
      this.r = new int[4];
      if ((this.l & 2097152) == 0) {
         super.c = 33554432;
         this.I = 123;
         this.v |= Integer.MIN_VALUE;
      }
   }

   static ClassE a(int var0, int var1, int var2, int var3, short[] var4) {
      try {
         int var5 = -1;
         short[] var6 = null;
         if (var4 != null) {
            (var6 = new short[var4.length + 5 + 2])[0] = 2;
            var6[1] = (short)(20000 + (short)(ClassF.O++));
            var6[2] = (short)var1;
            var6[3] = var6[1];
            var6[4] = (short)var2;
            var6[5] = (short)var3;
            var6[6] = 1;

            for (int var7 = 7; var7 < var6.length; var7++) {
               var6[var7] = var4[var7 - 5 - 2];
            }

            for (int var10 = 0; var10 < 30; var10++) {
               if (ClassF.J[var10] == null) {
                  ClassF.J[var10] = var6;
                  var5 = var10;
                  ClassF.L++;
                  break;
               }
            }

            if (var5 == -1) {
               System.out.println(" dynamic actor out of range 30");
            }
         }

         byte var11;
         if ((var11 = ClassF.p()) == -1) {
            System.out.println(" error when createDynamicActor no available actor can get");
            return null;
         } else {
            ClassE var8;
            (var8 = ClassF.H[var11]).i();
            var8.w = var11;
            var8.x = (short)var5;
            var8.g = var2 << 8;
            var8.h = var3 << 8;
            var8.d = x(var1);
            var8.l = var0;
            var8.r = new int[4];
            if (var6 != null) {
               var8.o = var6[1];
            }

            var8.a(var4);
            ClassF.a(var8);
            return var8;
         }
      } catch (Exception var9) {
         System.out.println(" err in create dynamic actor");
         return null;
      }
   }

   static ClassE a(ClassE var0, int var1, int var2, int var3, int var4, short[] var5) {
      var0.g = var3 << 8;
      var0.h = var4 << 8;
      var0.d = x(var2);
      var0.l = var1;
      var0.r = new int[4];
      var0.a(var5);
      ClassF.a(var0);
      return var0;
   }

   ClassE(int var1, int var2, int var3, int var4) {
      this.r = new int[4];
      this.g = var2 << 8;
      this.h = var3 << 8;
      this.k = (byte)var4;
      this.l = 99;
      super.d = x(var1);
      super.c = -2147483616;
   }

   private void a(short[] var1) {
      int[] var2 = null;
      if (var1 != null) {
         var2 = new int[var1.length];

         for (int var3 = 0; var3 < var1.length; var3++) {
            var2[var3] = var1[var3];
         }
      }

      switch (this.l) {
         case 50:
         case 53:
         case 54:
         case 55:
         case 58:
         case 59:
         case 60:
         case 64:
         case 65:
         case 65539:
         case 65540:
         case 65542:
         case 65545:
         case 196608:
            this.H = new byte[3][8];
         default:
            if (ClassG.af == 1) {
               this.H = new byte[3][8];
               ClassG.af = 0;
            }

            int[] var5 = var2;
            this = this;
            switch (this.l) {
               case Integer.MIN_VALUE:
               case 41:
               case 51:
               case 62:
                  this.v(var2[0]);
                  this.s = var2;
                  this.k = (byte)this.s[2];
                  if (this.l != 51) {
                     return;
                  }

                  if (this.s[1] != 0) {
                     this.p = 2;
                     return;
                  }

                  this.p = 0;
                  break;
               case 37:
               case 38:
               case 39:
               case 40:
                  this.s = var2;
                  this.p();
                  return;
               case 42:
                  var2 = var2;
                  ClassE var6 = this;
                  this.s = new int[11];

                  for (int var13 = 0; var13 < var2.length; var13++) {
                     var6.s[var13] = var2[var13];
                  }

                  var6.k = (byte)var2[2];
                  var6.s[9] = var2[5];
                  var6.s[7] = var6.s[3] - 1;
                  this.v |= 270336;
                  return;
               case 44:
                  this.s = new int[10];

                  for (int var9 = 0; var9 < var5.length; var9++) {
                     this.s[var9] = var5[var9];
                  }

                  this.s[4] = this.s[4] << 8;
                  this.s[6] = this.s[6] << 8;
                  this.s[7] = this.g;
                  this.s[8] = this.h;
                  this.k = 9;
                  this.v |= 1;
                  if (this.s[0] == 15) {
                     super.c |= 1073741824;
                  }

                  return;
               case 45:
                  this.p = 1;
                  this.s = new int[4];
                  this.s[0] = var2[1];
                  this.s[1] = this.g;
                  this.s[2] = this.h;
                  this.s[3] = 0;
                  this.k = (byte)var2[2];
                  this.v |= 1;
                  return;
               case 48:
                  this.p = 0;
                  this.s = new int[16];
                  this.s[0] = this.g - ((var2[1] << 8) + (var2[3] << 8)) / 2;
                  this.s[1] = this.h - ((var2[2] << 8) + (var2[4] << 8)) / 2;
                  this.s[2] = this.s[0] + (var2[3] << 8);
                  this.s[3] = this.s[1] + (var2[4] << 8);
                  this.s[4] = 1;
                  this.s[6] = 0;
                  this.s[5] = var2[5];
                  this.s[8] = 88;
                  this.s[9] = 39;
                  this.s[10] = 0;
                  this.s[11] = 0;
                  this.s[12] = 88;
                  this.s[13] = 0;
                  this.s[14] = 0;
                  this.s[15] = 0;
                  this.k = (byte)var2[6];
                  D = this;
                  return;
               case 50:
                  this.p = 0;
                  this.s = new int[4];
                  this.s[0] = this.g + (var2[1] << 8);
                  this.s[1] = this.h + (var2[2] << 8);
                  this.s[2] = this.s[0] + (var2[3] << 8);
                  this.s[3] = this.s[1] + (var2[4] << 8);
                  this.k = (byte)var2[5];
                  this.I = 115;
                  super.c |= 1073741824;
                  return;
               case 52:
                  this.p = 0;
                  this.v(var2[0]);
                  this.s = var2;
                  this.k = (byte)this.s[2];
                  return;
               case 53:
                  this.p = 0;
                  this.s = new int[7];
                  this.s[0] = this.g + (var2[1] << 8);
                  this.s[1] = this.h + (var2[2] << 8);
                  this.s[2] = this.s[0] + (var2[3] << 8);
                  this.s[3] = this.s[1] + (var2[4] << 8);
                  this.s[4] = var2[5];
                  this.s[5] = var2[6];
                  if (this.s[5] == 0) {
                     this.s[6] = -(var2[7] << 8);
                  } else {
                     this.s[6] = var2[7] << 8;
                  }

                  this.k = (byte)var2[8];
                  return;
               case 54:
                  this.v(var2[0]);
                  this.s = new int[var2.length];
                  System.arraycopy(var2, 0, this.s, 0, var2.length);
                  this.p = 0;
                  return;
               case 55:
                  this.p = 0;
                  this.s = new int[30];
                  this.s[0] = var2[1];
                  this.k = 19;
                  this.I = 82;
                  super.c |= 1073741824;
                  super.c |= Integer.MIN_VALUE;
                  this.s[1] = 6;
                  this.s[25] = 0;
                  return;
               case 56:
                  this.v(var2[0]);
                  this.s = new int[var2.length];
                  System.arraycopy(var2, 0, this.s, 0, var2.length);
                  this.k = (byte)var2[2];
                  this.p = 0;
                  super.c |= 1073741824;
                  return;
               case 58:
               case 59:
               case 65540:
                  this.p = 1;
                  this.s = new int[var2.length];
                  System.arraycopy(var2, 0, this.s, 0, var2.length);
                  return;
               case 60:
                  this.p = 0;
                  this.s = new int[var2.length];
                  System.arraycopy(var2, 0, this.s, 0, var2.length);
                  return;
               case 61:
                  this.v(var2[0]);
                  this.s = new int[4];
                  System.arraycopy(var2, 0, this.s, 0, var2.length);
                  this.k = -10;
                  this.s[2] = this.g >> 8;
                  this.s[3] = this.h >> 8;
                  return;
               case 63:
                  this.p = 0;
                  this.s = new int[1];
                  this.s[0] = var2[0];
                  this.k = 30;
                  return;
               case 64:
                  this.p = 0;
                  this.s = new int[1];
                  this.s[0] = var2[0];
                  this.k = 30;
                  return;
               case 65:
                  this.I = 115;
                  break;
               case 65537:
                  this.s = new int[10];
                  this.s[0] = var2[1];
                  this.s[1] = var2[2] * 95 / 100;
                  this.s[2] = var2[3] * 95 / 100;
                  this.s[8] = var2[5];
                  this.s[9] = var2[6];
                  this.v(var2[0]);
                  if ((this.s[0] < 0 || this.s[0] > 7)
                     && (this.s[0] < 16 || this.s[0] > 23)
                     && (this.s[0] < 57 || this.s[0] > 64)
                     && this.s[0] != 54
                     && this.s[0] != 55) {
                     if (this.s[0] >= 32 && this.s[0] <= 39) {
                        this.s[3] = 60 + (this.s[0] - 32);
                        if (this.s[2] > 0) {
                           this.s[3] = 66;
                        }

                        if (this.s[1] < 0) {
                           this.s[3] = 64;
                        }

                        this.s[4] = this.s[0];
                        this.s[5] = 16;
                     } else if (this.s[0] >= 40 && this.s[0] <= 47) {
                        this.s[3] = 4;
                        this.s[4] = this.s[0];
                        this.s[5] = 0;
                     }
                  } else {
                     if (this.s[0] >= 0 && this.s[0] <= 7) {
                        this.s[3] = 52 + this.s[0];
                     } else if (this.s[0] >= 16 && this.s[0] <= 23) {
                        this.s[3] = 52 + (this.s[0] - 16);
                     } else if (this.s[0] >= 57 && this.s[0] <= 64) {
                        this.s[3] = 52 + (this.s[0] - 57);
                     } else if (this.s[0] == 54 || this.s[0] == 55) {
                        this.s[3] = 54;
                     }

                     if (this.s[0] != 54 && this.s[0] != 55) {
                        this.s[4] = this.s[0] + 8;
                     } else {
                        this.s[4] = this.s[0];
                     }

                     this.s[5] = 16;
                     if (this.s[0] == 16 || this.s[0] == 20) {
                        this.s[3] = 4;
                        this.s[5] = 0;
                     }
                  }

                  this.s[6] = 1;
                  this.k = (byte)var2[4];
                  return;
               case 65538:
                  this.v(var2[0]);
                  this.s = new int[var2.length];
                  System.arraycopy(var2, 0, this.s, 0, var2.length);
                  this.p = 0;
                  super.c |= 1073741824;
                  this.v |= 262144;
                  return;
               case 65539:
                  this.p = 0;
                  this.s = new int[30];
                  this.s[0] = var2[1];
                  this.k = 19;
                  this.I = 82;
                  this.s[25] = 0;
                  return;
               case 65542:
                  this.p = 1024;
                  this.v(var2[0]);
                  this.s = new int[25];
                  this.s[0] = this.g + (var2[2] << 8);
                  this.s[1] = this.h + (var2[3] << 8);
                  this.s[2] = this.s[0] + (var2[4] << 8);
                  this.s[3] = this.s[1] + (var2[5] << 8);
                  int var8 = this.s[0] + 12288;
                  int var12 = this.s[2] - 12288;
                  if (var8 < var12) {
                     this.s[4] = var8;
                     this.s[5] = var12;
                  } else {
                     this.s[4] = this.s[0];
                     this.s[5] = this.s[2];
                  }

                  this.s[6] = 0;
                  this.s[7] = this.h;
                  this.s[16] = var2[7];
                  this.s[17] = var2[8];
                  this.s[18] = var2[9];
                  this.s[21] = 0;
                  switch (var2[1]) {
                     case 0:
                        this.s[8] = 0;
                        this.s[9] = 1;
                        this.s[10] = 2;
                        this.s[11] = 3;
                        this.s[12] = 4;
                        this.s[13] = 5;
                        this.s[14] = 6;
                        this.s[15] = 8;
                        this.s[22] = 13;
                        this.s[23] = 14;
                        this.s[24] = 15;
                     default:
                        if (this.s[18] > 3) {
                           this.I |= 128;
                        }

                        this.k = (byte)var2[6];
                        this.v |= 2359296;
                        return;
                  }
               case 65543:
                  this.p = 1;
                  this.v(var2[0]);
                  this.s = new int[10];
                  this.s[0] = var2[1];
                  this.s[1] = 0;
                  this.s[2] = 0;
                  this.s[3] = 0;
                  this.s[4] = 256;
                  this.s[5] = 0;
                  this.s[6] = 0;
                  if (var2.length > 3) {
                     this.s[7] = var2[3];
                     this.s[8] = var2[4];
                     this.s[9] = var2[5];
                  }

                  this.k = (byte)var2[2];
                  return;
               case 65545:
                  this.p = 1;
                  this.v(var2[0]);
                  this.s = new int[5];
                  this.s[0] = this.g + (var2[2] << 8);
                  this.s[1] = this.h + (var2[3] << 8);
                  this.s[2] = this.s[0] + (var2[4] << 8);
                  this.s[3] = this.s[1] + (var2[5] << 8);
                  this.s[4] = 0;
                  this.k = (byte)var2[6];
                  return;
               case 65547:
                  super.c |= 1082130432;
                  z = this;
                  this.s = new int[5];
                  System.arraycopy(var2, 0, this.s, 0, var2.length);
                  this.k = 21;
                  return;
               case 65548:
                  this.p = 1024;
                  this.v(var2[0]);
                  this.s = new int[25];
                  this.s[0] = this.g + (var2[2] << 8);
                  this.s[1] = this.h + (var2[3] << 8);
                  this.s[2] = this.s[0] + (var2[4] << 8);
                  this.s[3] = this.s[1] + (var2[5] << 8);
                  int var7 = this.s[0] + 12288;
                  int var11 = this.s[2] - 12288;
                  if (var7 < var11) {
                     this.s[4] = var7;
                     this.s[5] = var11;
                  } else {
                     this.s[4] = this.s[0];
                     this.s[5] = this.s[2];
                  }

                  this.s[6] = 0;
                  this.s[7] = this.h;
                  this.s[16] = var2[7];
                  this.s[17] = var2[8];
                  this.s[18] = var2[9];
                  this.s[21] = 0;
                  switch (var2[1]) {
                     case 0:
                        this.s[8] = 0;
                        this.s[9] = 1;
                        this.s[10] = 2;
                        this.s[11] = 3;
                        this.s[12] = 4;
                        this.s[13] = 5;
                        this.s[14] = 8;
                        this.s[15] = 10;
                     default:
                        if (this.s[18] > 3) {
                           this.I |= 128;
                        }

                        this.k = (byte)var2[6];
                        this.v |= 2359296;
                        this.l = 65542;
                        return;
                  }
            }
      }
   }

   final void p(int var1) {
      if (var1 >= 10) {
         super.c |= 4194304;
      } else {
         super.c &= -4194305;
      }

      if ((var1 & 1) == 0) {
         super.c &= -2097153;
      } else {
         super.c |= 2097152;
      }
   }

   final void m() {
      super.c |= 2097152;
   }

   final void n() {
      super.c &= -2097153;
      super.c &= -1073741825;
      if (this.l == 40 && this.p == 1 && ClassF.y == this) {
         ClassF.y.p = 0;
         ClassF.y = null;
         this.A();
      }
   }

   private boolean E() {
      return (super.c & 2097152) != 0;
   }

   public final void c(boolean var1) {
      if (var1) {
         super.c |= 1;
      } else {
         super.c &= -2;
      }

      this.p();
   }

   private void v(int var1) {
      if (var1 == 1) {
         super.c |= 1;
      } else {
         super.c &= -2;
      }
   }

   public final int o() {
      int var1;
      return (var1 = this.c()) >= this.d() ? this.d() - 1 : var1;
   }

   private void F() {
      if (this.b() >= 0 && this.o() >= 0) {
         int var1 = super.d.a[this.b()] + this.o();
         this.i = super.d.b[var1] << 8;
         if ((super.c & 1) != 0) {
            this.i = -this.i;
         }

         this.j = super.d.c[var1] << 8;
         if ((super.c & 2) != 0) {
            this.j = -this.j;
         }
      }
   }

   final int[] p() {
      if (this.l == 37 || this.l == 38) {
         this.r[0] = this.g;
         this.r[1] = this.h;
         this.r[2] = this.g + (this.s[0] << 8);
         this.r[3] = this.h + (this.s[1] << 8);
      } else if (this.l == 40) {
         this.r[0] = this.g + (this.s[3] << 8);
         this.r[1] = this.h + (this.s[4] << 8);
         this.r[2] = this.r[0] + (this.s[5] << 8);
         this.r[3] = this.r[1] + (this.s[6] << 8);
      } else if (this.l == 39) {
         this.r[0] = this.g;
         this.r[1] = this.h;
         this.r[2] = this.g + 4096;
         this.r[3] = this.h + 4096;
      } else if (this.l == 43 || this.l == 47 || this.l == 57 || this.l == 48) {
         this.r[0] = this.s[0];
         this.r[1] = this.s[1];
         this.r[2] = this.s[2];
         this.r[3] = this.s[3];
      } else if (super.d != null) {
         this.F();
         if (this.l != 196608
            && this.l != 44
            && this.l != 45
            && this.l != 65543
            && this.l != 65538
            && this.l != 65539
            && this.l != 53
            && this.l != 54
            && this.l != 65542
            && this.l != 55
            && this.l != 60
            && (this.v & 524288) == 0) {
            super.d.a(ClassD.d(this.b(), 0), ClassD.d(this.o(), 0), super.d.d(super.d.b(ClassD.d(this.b(), 0), ClassD.d(this.o(), 0))) - 1, this.r, super.c);
            this.r[2] = this.r[2] + this.r[0];
            this.r[3] = this.r[3] + this.r[1];
         } else {
            super.d.a(ClassD.d(this.b(), 0), ClassD.d(this.o(), 0), 0, this.r, super.c);
            this.r[2] = this.r[2] + this.r[0];
            this.r[3] = this.r[3] + this.r[1];
            this.r[0] = this.r[0] - -(this.i >> 8);
            this.r[2] = this.r[2] - -(this.i >> 8);
            this.r[1] = this.r[1] - -(this.j >> 8);
            this.r[3] = this.r[3] - -(this.j >> 8);
         }

         this.r[0] = this.r[0] << 8;
         this.r[2] = this.r[2] << 8;
         this.r[1] = this.r[1] << 8;
         this.r[3] = this.r[3] << 8;
      }

      return this.r;
   }

   private void w(int var1) {
      if (super.d != null) {
         this.F();
         super.d.a(ClassD.d(this.b(), 0), ClassD.d(this.o(), 0), var1, this.r, super.c);
         this.r[2] = this.r[2] + this.r[0];
         this.r[3] = this.r[3] + this.r[1];
         this.r[0] = this.r[0] - -(this.i >> 8);
         this.r[2] = this.r[2] - -(this.i >> 8);
         this.r[1] = this.r[1] - -(this.j >> 8);
         this.r[3] = this.r[3] - -(this.j >> 8);
         this.r[0] = this.r[0] << 8;
         this.r[2] = this.r[2] << 8;
         this.r[1] = this.r[1] << 8;
         this.r[3] = this.r[3] << 8;
      }
   }

   private void b(int[] var1) {
      if (super.d != null) {
         super.d.a(var1, ClassD.d(this.b(), 0), ClassD.d(this.o(), 0), 0, 0, super.c);
         var1[0] = this.g + (var1[0] << 8);
         var1[2] = this.g + (var1[2] << 8);
         var1[1] = this.h + (var1[1] << 8);
         var1[3] = this.h + (var1[3] << 8);
      }
   }

   private static ClassB x(int var0) {
      return var0 >= 0 && var0 <= 100 ? ClassF.E[var0] : null;
   }

   private void a(int var1, boolean var2, int var3) {
      var2 = this.u;
      this.u = this.u + (this.u >= 0 ? var1 : -var1);
      if (this.u * var2 < 0) {
         this.u = 0;
      }
   }

   public final void a(int var1, boolean var2, boolean var3, int var4) {
      if (var4 == 2139062143 || Math.abs(this.t) <= var4) {
         if (var2) {
            if ((super.c & 1) == 0) {
               this.t += var1;
               if (var3 && this.t < 0) {
                  this.t = 0;
               }
            } else {
               this.t -= var1;
               if (var3 && this.t > 0) {
                  this.t = 0;
               }
            }
         } else if ((super.c & 1) == 0) {
            this.t -= var1;
            if (var3 && this.t < 0) {
               this.t = 0;
            }
         } else {
            this.t += var1;
            if (var3 && this.t > 0) {
               this.t = 0;
            }
         }

         if (var4 != 2139062143) {
            if (this.t > var4) {
               this.t = var4;
            }

            if (this.t < -var4) {
               this.t = -var4;
            }
         }
      }
   }

   void q() {
      if (ClassF.c(this)) {
         if (!this.t()) {
            switch (this.l) {
               case Integer.MIN_VALUE:
                  this.Y();
                  return;
               case 37:
                  this.e(false);
                  return;
               case 38:
                  this.e(true);
                  return;
               case 39:
                  this.W();
                  return;
               case 40:
                  this.X();
                  return;
               case 41:
                  this.aa();
                  return;
               case 42:
                  this.ab();
                  return;
               case 44:
                  this.ac();
                  return;
               case 45:
                  this.ad();
                  return;
               case 48:
                  this.ae();
                  return;
               case 49:
               case 1073741824:
                  if (this.s()) {
                     ClassF.b(this);
                  }

                  return;
               case 50:
                  this.af();
                  return;
               case 51:
                  this.ai();
                  break;
               case 52:
                  this.ah();
                  return;
               case 53:
                  this.aj();
                  return;
               case 54:
                  this.H();
                  return;
               case 55:
                  if (!ClassF.W) {
                     ClassF.r = 11;
                     if (ClassF.s * ClassF.r / ClassF.p > (ClassF.r << 4) - ClassF.n) {
                        this.s[21] = 170 - ((ClassF.r << 4) - ClassF.n) + ClassF.s << 8;
                        this.s[22] = 261 - ((ClassF.r << 4) - ClassF.n) + ClassF.s << 8;
                     } else {
                        this.s[21] = 170 - ClassF.s * ClassF.r / ClassF.p + ClassF.s << 8;
                        this.s[22] = 261 - ClassF.s * ClassF.r / ClassF.p + ClassF.s << 8;
                     }

                     switch (this.p) {
                        case 0:
                           this.b(0, 128);
                           if (this.b() == 0 && this.s()) {
                              this.p = 13;
                              this.s[10] = 19;
                           }
                           break;
                        case 1:
                           int var20 = this.s[1] > 1 ? 30 : 48;
                           this.g = (this.s[21] + this.s[22]) / 2;
                           if (this.b() == var20 && this.s()) {
                              this.p = 13;
                              this.s[10] = 2;
                           }
                           break;
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 17:
                           this.g = (this.s[21] + this.s[22]) / 2;
                           switch (this.p) {
                              case 2:
                                 int var19 = this.s[1] > 1 ? 3 : 43;
                                 this.b(var19, 128);
                                 this.p = 3;
                                 break;
                              case 3:
                                 int var9 = this.s[1] > 1 ? 3 : 43;
                                 int var15 = this.s[1] > 1 ? 4 : 44;
                                 if (this.b() == var9 && this.s()) {
                                    this.p = 17;
                                    this.b(var15, 128);
                                    this.s[15] = 0;
                                    ae = new int[9];
                                 }
                              case 4:
                              default:
                                 break;
                              case 5:
                                 this.p = 13;
                                 this.s[10] = 27;
                                 break;
                              case 17:
                                 if (this.s[15] <= 24) {
                                    this.s[16] = y.g - (ClassF.s << 8) - (y.t << 1) >> 8;
                                    this.s[17] = y.h - 6400 >> 8;
                                    if (this.s[15] % 8 == 0 && this.s[15] != 0) {
                                       ae[(this.s[15] / 8 - 1) * 3] = y.g;
                                       ae[(this.s[15] / 8 - 1) * 3 + 1] = y.h;
                                       ae[(this.s[15] / 8 - 1) * 3 + 2] = 9;
                                    }

                                    this.s[15]++;
                                 } else {
                                    this.p = 4;
                                    this.s[15] = 0;
                                    O();
                                 }
                           }
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 14:
                        case 15:
                        case 16:
                        case 18:
                        case 27:
                        case 29:
                        case 30:
                        case 31:
                        default:
                           break;
                        case 12:
                           if (B.b() == 57 && B.s()) {
                              ClassF.t();
                           }
                           break;
                        case 13:
                           this.p = this.s[10];
                           this.L();
                           break;
                        case 19:
                           if (this.o() != 1 && this.o() != 2 && this.o() != 3 && this.o() != 4) {
                              this.t += 512;
                              if (this.t > 2867) {
                                 this.t = 2867;
                              }
                           } else {
                              this.t = 0;
                           }

                           this.h = this.h + this.u;
                           this.g = this.g + this.t;
                           if (this.g < ClassF.z[0]) {
                              this.g = ClassF.z[0];
                           }

                           if (this.o() == 4) {
                              ClassF.a(3, 3, 3);
                           }

                           if (a(this, y)) {
                              y.a(this, 5);
                           }

                           if (this.g >= 205824) {
                              this.g = 205824;
                              this.u = 0;
                              this.t = 0;
                              B.g = 205824;
                              B.t = 0;
                              if (ClassF.y != null) {
                                 this.p = 13;
                                 this.s[10] = 1;
                              }
                           }
                           break;
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 32:
                        case 33:
                        case 34:
                           this.M();
                           break;
                        case 28:
                           this.g = (this.s[21] + this.s[22]) / 2;
                           this.h = 35840;
                           if (ClassF.l % 5 == 0 && this.s[24] < 512000) {
                              short[] var8;
                              (var8 = new short[2])[0] = 18;
                              var8[1] = -1;
                              ClassE var14;
                              (var14 = a(58, 30, this.s[24] >> 8, 0, var8)).m();
                              var14.I = 82;
                           }

                           this.s[24] = this.s[24] + 1638;
                           if (y.t == 0 && this.s[24] < ClassF.z[0]) {
                              this.s[24] = ClassF.z[0];
                           }

                           if (ClassF.y != null) {
                              this.p = 13;
                              this.s[10] = 1;
                           }
                     }

                     this.k = 19;
                     B.k = 19;
                  }

                  return;
               case 56:
                  return;
               case 58:
                  this.N();
                  return;
               case 59:
                  this.P();
                  return;
               case 60:
                  this.Q();
                  return;
               case 61:
                  this.Z();
                  return;
               case 62:
                  this.J();
                  return;
               case 63:
                  this.ak();
                  return;
               case 64:
                  this.al();
                  return;
               case 65:
                  this.am();
                  return;
               case 65537:
                  if ((this = this).s[6] == 1) {
                     this.b(this.s[0], 0);
                     this.s[6] = 0;
                     this.s[7] = 0;
                  }

                  if (super.d != null) {
                     super.d
                        .a(
                           ClassD.d(this.b(), 0),
                           ClassD.d(this.o(), 0),
                           super.d.d(super.d.b(ClassD.d(this.b(), 0), ClassD.d(this.o(), 0))) - 1,
                           this.r,
                           super.c
                        );
                     this.r[2] = this.r[2] + this.r[0];
                     this.r[3] = this.r[3] + this.r[1];
                     this.r[0] = this.r[0] << 8;
                     this.r[2] = this.r[2] << 8;
                     this.r[1] = this.r[1] << 8;
                     this.r[3] = this.r[3] << 8;
                  }

                  int var6 = (this.r[0] + this.r[2]) / 2;
                  int var13 = (this.r[1] + this.r[3]) / 2;
                  if (a(y, this)) {
                     if (this.s[7] == 1) {
                        int var17 = super.d.d(super.d.b(ClassD.d(this.b(), 0), ClassD.d(this.o(), 0)));

                        for (int var18 = 0; var18 < var17; var18++) {
                           this.w(var18);
                           if (y.u > 0 && (y.h < this.h + this.r[1] || y.h - y.u < this.h + this.r[1])) {
                              if (y.h + y.u > this.h + this.r[3]) {
                                 y.h = this.h + (this.r[1] + this.r[3]) / 2;
                              }
                           } else if (y.u < 0 && y.h > this.h + this.r[3] && y.h + y.u < this.h + this.r[1]) {
                              y.h = this.h + (this.r[1] + this.r[3]) / 2;
                           }

                           if (y.t > 0 && y.g < this.g + this.r[0]) {
                              if (y.g + y.t > this.g + this.r[2]) {
                                 y.g = this.g + (this.r[0] + this.r[2]) / 2;
                              }
                           } else if (y.t < 0 && y.g > this.g + this.r[2] && y.g + y.t < this.g + this.r[0]) {
                              y.g = this.g + (this.r[0] + this.r[2]) / 2;
                           }

                           if (b(y, this)) {
                              switch (this.s[0]) {
                                 case 1:
                                 case 3:
                                 case 5:
                                 case 7:
                                    y.g = this.g + var6;
                                    y.h = this.h + var13;
                                    break;
                                 case 2:
                                    y.h = this.h + this.r[1];
                                 case 4:
                                 case 6:
                                 case 8:
                                 case 9:
                                 case 10:
                                 case 11:
                                 case 12:
                                 case 13:
                                 case 14:
                                 case 15:
                                 case 24:
                                 case 25:
                                 case 26:
                                 case 27:
                                 case 28:
                                 case 29:
                                 case 30:
                                 case 31:
                                 case 41:
                                 case 42:
                                 case 43:
                                 case 45:
                                 case 46:
                                 case 47:
                                 case 48:
                                 case 49:
                                 case 50:
                                 case 51:
                                 case 52:
                                 case 53:
                                 case 54:
                                 case 55:
                                 case 56:
                                 default:
                                    break;
                                 case 16:
                                 case 20:
                                 case 40:
                                 case 44:
                                 case 57:
                                 case 61:
                                    if ((y.c & 1) == 0 && this.s[1] < 0 || (y.c & 1) != 0 && this.s[1] > 0) {
                                       y.I();
                                    }

                                    if (ClassG.ac == -1) {
                                       y.z(4096);
                                    }

                                    if (this.s[1] > 0) {
                                       y.g = this.g + this.r[2] + 2560;
                                    } else if (this.s[1] < 0) {
                                       y.g = this.g + this.r[0] - 2560;
                                    }
                                    break;
                                 case 17:
                                 case 58:
                                    y.g = this.g + this.r[2];
                                    y.h = this.h + this.r[1];
                                    break;
                                 case 18:
                                 case 59:
                                    y.g = this.g + (this.r[0] + this.r[2]) / 2;
                                    y.h = this.h + this.r[1];
                                    break;
                                 case 19:
                                 case 60:
                                    y.g = this.g + this.r[0];
                                    y.h = this.h + this.r[1];
                                    break;
                                 case 21:
                                 case 62:
                                    y.g = this.g + this.r[0];
                                    y.h = this.h + this.r[3];
                                    break;
                                 case 22:
                                 case 63:
                                    y.g = this.g + (this.r[0] + this.r[2]) / 2;
                                    y.h = this.h + this.r[1];
                                    break;
                                 case 23:
                                 case 64:
                                    y.g = this.g + this.r[2];
                                    y.h = this.h + this.r[3];
                                    break;
                                 case 32:
                                 case 33:
                                 case 34:
                                 case 35:
                                 case 36:
                                 case 37:
                                 case 38:
                                 case 39:
                                    y.g = this.g + (this.r[0] + this.r[2]) / 2;
                                    y.h = this.h + (this.r[1] + this.r[3]) / 2;
                              }

                              y.t = this.s[1] << 8;
                              y.u = this.s[2] << 8;
                              if (y.u == 0) {
                                 if (y.t > 0) {
                                    ClassF.r(4242);
                                 } else if (y.t < 0) {
                                    ClassF.r(8776);
                                 }
                              }

                              if (this.s[5] == 16) {
                                 short var7 = 0;
                                 if (this.s[8] == 1) {
                                    var7 = 256;
                                 }

                                 if (this.s[9] == 1) {
                                    var7 |= 192;
                                 }

                                 y.i(this.s[5], var7);
                                 if ((y.c & 1) != 0) {
                                    y.c ^= 1;
                                 }
                              } else {
                                 y.i(this.s[5], 0);
                              }

                              y.b(this.s[3], 6);
                              this.b(this.s[4], 4096);
                              this.s[7] = 0;
                              ClassG.ac = -1;
                              ClassF.a(1, -1, false);
                              if (y.F != null && y.F.l == 45) {
                                 y.F.b(2, 0);
                                 y.F.p = 8;
                                 ClassG.O();
                                 y.F = null;
                              }
                              break;
                           }
                        }
                     }
                  } else {
                     this.s[7] = 1;
                  }

                  if (this.ad && this.b() != this.s[0]) {
                     this.b(this.s[0], 0);
                  }

                  return;
               case 65538:
                  this.I();
                  return;
               case 65539:
                  switch (this.p) {
                     case 0:
                        this.b(4, 128);
                        if (this.b() != 4 || !this.s()) {
                           return;
                        }

                        this.s[1] = 8;
                        this.p = 13;
                        this.s[10] = 1;
                        this.g = 62464;
                        this.h = 11520;
                        super.c |= 1073741824;
                        super.c |= Integer.MIN_VALUE;
                        return;
                     case 1:
                        if (this.s[2] < 60) {
                           this.h = this.h - this.u;
                           this.g = this.g + this.t;
                           if (y.t == 0) {
                              this.t = 2560;
                           } else {
                              this.t = 4096;
                           }

                           label571: {
                              if ((super.c & 1) == 0) {
                                 if (this.g <= ClassF.z[2]) {
                                    break label571;
                                 }

                                 super.c ^= 1;
                              } else if (this.g < ClassF.z[0]) {
                                 super.c ^= 1;
                                 break label571;
                              }

                              this.t = -this.t;
                           }

                           this.s[2]++;
                           return;
                        }

                        this.s[2] = 0;
                        this.p = 13;
                        this.s[10] = 2;
                        return;
                     case 2:
                     case 3:
                     case 4:
                     case 5:
                        switch (this.p) {
                           case 2:
                              this.h = this.h + this.u;
                              this.g = this.g + this.t;
                              if (this.g > this.s[7] + 3840) {
                                 if ((super.c & 1) == 0) {
                                    super.c ^= 1;
                                 }

                                 this.t = -2560;
                              } else {
                                 if (this.g >= this.s[7] - 3840) {
                                    this.t = 0;
                                    this.u = 0;
                                    this.g = this.s[7];
                                    this.h = this.s[8];
                                    this.p = 3;
                                    this.b(5, 128);
                                    return;
                                 }

                                 if ((super.c & 1) != 0) {
                                    super.c ^= 1;
                                 }

                                 this.t = 2560;
                              }

                              return;
                           case 3:
                              if (this.b() == 5 && this.s()) {
                                 this.p = 4;
                                 this.b(6, 0);
                                 this.s[20] = 1;
                                 this.s[5] = this.s[7];
                                 this.s[6] = this.s[8] + 13056;
                                 if (y.g < this.g) {
                                    this.s[29] = 0;
                                 } else {
                                    this.s[29] = 1;
                                 }

                                 if (this.s[29] == 0) {
                                    this.s[16] = ClassF.y.r[0] >> 8;
                                    this.s[17] = (ClassF.y.r[1] >> 8) + 178 - 60;
                                    if (this.s[25] == 1) {
                                       this.s[17] = (ClassF.y.r[1] >> 8) + 178 - 48;
                                    }

                                    this.s[18] = -1;
                                    this.s[19] = -1;
                                 } else {
                                    this.s[16] = ClassF.y.r[2] >> 8;
                                    this.s[17] = (ClassF.y.r[1] >> 8) + 178 - 60;
                                    if (this.s[25] == 1) {
                                       this.s[17] = (ClassF.y.r[1] >> 8) + 178 - 48;
                                    }

                                    this.s[18] = -1;
                                    this.s[19] = -1;
                                 }

                                 return;
                              }

                              return;
                           case 4:
                              if (this.s[25] == 0) {
                                 switch (this.s[20]) {
                                    case 1:
                                       this.s[17] = this.s[17] + 6;
                                       if (this.s[17] == (ClassF.y.r[1] >> 8) + 178) {
                                          this.s[20] = 2;
                                       }
                                       break;
                                    case 2:
                                       if (this.s[29] == 0) {
                                          this.s[16] = this.s[16] + 10;
                                          if (this.s[16] >= (ClassF.y.r[0] >> 8) + ClassF.y.s[5] * 3 / 4) {
                                             this.p = 5;
                                          }
                                       } else {
                                          this.s[16] = this.s[16] - 10;
                                          if (this.s[16] <= (ClassF.y.r[0] >> 8) + ClassF.y.s[5] / 4) {
                                             this.p = 5;
                                          }
                                       }
                                 }
                              } else if (this.s[25] == 1) {
                                 switch (this.s[20]) {
                                    case 1:
                                       if (this.s[29] == 0) {
                                          this.s[16] = this.s[16] + 10;
                                          if (this.s[16] >= (ClassF.y.r[0] >> 8) + 48) {
                                             this.s[20] = 2;
                                          }
                                       } else if (this.s[29] == 1) {
                                          this.s[16] = this.s[16] - 10;
                                          if (this.s[16] <= (ClassF.y.r[2] >> 8) - 42) {
                                             this.s[20] = 2;
                                          }
                                       }
                                       break;
                                    case 2:
                                       this.s[17] = this.s[17] + 6;
                                       if (this.s[17] >= (ClassF.y.r[1] >> 8) + 178) {
                                          this.s[20] = 3;
                                       }
                                       break;
                                    case 3:
                                       if (this.s[29] == 0) {
                                          this.s[16] = this.s[16] + 10;
                                          if (this.s[16] >= (ClassF.y.r[0] + ClassF.y.r[2] >> 8) / 2) {
                                             this.s[20] = 4;
                                             this.s[18] = ClassF.y.r[2] >> 8;
                                             this.s[19] = (ClassF.y.r[1] >> 8) + 178 - 48;
                                          }
                                       } else if (this.s[29] == 1) {
                                          this.s[16] = this.s[16] - 10;
                                          if (this.s[16] <= (ClassF.y.r[0] + ClassF.y.r[2] >> 8) / 2) {
                                             this.s[20] = 4;
                                             this.s[18] = ClassF.y.r[0] >> 8;
                                             this.s[19] = (ClassF.y.r[1] >> 8) + 178 - 48;
                                          }
                                       }
                                       break;
                                    case 4:
                                       if (this.s[29] == 0) {
                                          this.s[18] = this.s[18] - 10;
                                          if (this.s[18] <= (ClassF.y.r[2] >> 8) - 48) {
                                             this.s[20] = 5;
                                          }

                                          if (this.s[16] <= (ClassF.y.r[0] + ClassF.y.r[2] >> 8) / 2 + 20) {
                                             if (this.s[16] != -1) {
                                                this.s[16] = this.s[16] + 10;
                                             }
                                          } else {
                                             this.s[16] = -1;
                                          }
                                       } else if (this.s[29] == 1) {
                                          this.s[18] = this.s[18] + 10;
                                          if (this.s[18] >= (ClassF.y.r[0] >> 8) + 42) {
                                             this.s[20] = 5;
                                          }

                                          if (this.s[16] >= (ClassF.y.r[0] + ClassF.y.r[2] >> 8) / 2 - 20) {
                                             if (this.s[16] != -1) {
                                                this.s[16] = this.s[16] - 10;
                                             }
                                          } else {
                                             this.s[16] = -1;
                                          }
                                       }
                                       break;
                                    case 5:
                                       this.s[19] = this.s[19] + 6;
                                       if (this.s[19] >= (ClassF.y.r[1] >> 8) + 178) {
                                          this.s[20] = 6;
                                       }
                                       break;
                                    case 6:
                                       if (this.s[29] == 0) {
                                          this.s[18] = this.s[18] - 10;
                                          if (this.s[18] <= (ClassF.y.r[0] + ClassF.y.r[2] >> 8) / 2 - 48) {
                                             this.p = 5;
                                          }
                                       } else if (this.s[29] == 1) {
                                          this.s[18] = this.s[18] + 10;
                                          if (this.s[18] >= (ClassF.y.r[0] + ClassF.y.r[2] >> 8) / 2 + 42) {
                                             this.p = 5;
                                          }
                                       }
                                 }
                              }

                              if (this.s[16] != -1
                                 && b(this.s[5], this.s[6], this.s[16] << 8, this.s[17] << 8, y.g + y.r[0], y.h + y.r[1], y.r[2] - y.r[0], y.r[3] - y.r[1])
                                    != 0) {
                                 y.a(this, 0);
                                 return;
                              }

                              if (this.s[18] != -1
                                 && b(this.s[5], this.s[6], this.s[18] << 8, this.s[19] << 8, y.g + y.r[0], y.h + y.r[1], y.r[2] - y.r[0], y.r[3] - y.r[1])
                                    != 0) {
                                 y.a(this, 0);
                                 return;
                              }

                              return;
                           case 5:
                              this.p = 13;
                              this.s[10] = 27;
                              return;
                           default:
                              return;
                        }
                     case 6:
                        if (this.s[9] >= 40) {
                           this.b(7, 128);
                           this.p = 7;
                        } else {
                           this.h = this.h + this.u;
                           this.g = this.g + this.t;
                           int var12 = y.g - this.g;
                           int var16 = y.h - this.h;
                           if (var12 > 0 && (super.c & 1) != 0 || var12 < 0 && (super.c & 1) == 0) {
                              super.c ^= 1;
                           }

                           if (var12 != 0 || var16 != 0) {
                              this.t = var12 * 1536 / c(var12, var16);
                              this.u = var16 * 1536 / c(var12, var16);
                           }

                           if (this.h > ClassF.y.r[1] + 12800) {
                              this.u = 0;
                           }
                        }

                        this.s[9]++;
                        return;
                     case 7:
                     case 8:
                     case 9:
                     case 10:
                     case 11:
                        switch (this.p) {
                           case 7:
                              if (this.b() == 7 && this.s()) {
                                 this.p = 8;
                                 this.b(8, 128);
                                 this.t = 0;
                                 this.u = 2048;
                                 return;
                              }

                              return;
                           case 8:
                              this.h = this.h + this.u;
                              this.g = this.g + this.t;
                              this.p();
                              if (a(this, y)) {
                                 y.a(this, 0);
                              }

                              this.v();
                              if (this.u()) {
                                 this.p = 10;
                                 this.b(9, 128);
                                 this.t = 0;
                                 this.u = 0;
                                 return;
                              }

                              return;
                           case 9:
                              if (a(this, y) && y.b() != 6 && this.b() == 26) {
                                 y.a(this, 0);
                              }

                              if (this.b() == 26 && this.s[1] >= 0 && a(this, y) && y.b() == 6) {
                                 this.a(y, 0);
                              }

                              if ((this.b() == 26 && this.s[13] <= 0 || this.b() == 12 && this.s()) && this.s[1] >= 0) {
                                 this.p = 11;
                                 this.b(2, 128);
                                 this.t = 0;
                                 this.u = -2048;
                              }

                              if (this.s[1] <= 0) {
                                 this.p = 12;
                                 this.b(13, 128);
                              }

                              if (this.b() == 26) {
                                 this.s[13]--;
                                 return;
                              }

                              return;
                           case 10:
                              if (a(this, y)) {
                                 y.a(this, 0);
                              }

                              if (this.b() == 9 && this.s()) {
                                 this.p = 9;
                                 this.b(26, 0);
                                 this.s[13] = 80;
                                 return;
                              }

                              return;
                           case 11:
                              this.h = this.h + this.u;
                              this.g = this.g + this.t;
                              if (a(this, y)) {
                                 y.t = -y.t;
                              }

                              if (this.h <= ClassF.y.r[1] + 11520) {
                                 this.p = 13;
                                 this.s[10] = 27;
                              }

                              return;
                           default:
                              return;
                        }
                     case 12:
                        if (this.b() == 13 && this.s()) {
                           ClassF.t();
                        }

                        return;
                     case 13:
                        this.p = this.s[10];
                        this.K();
                        return;
                     case 14:
                     case 15:
                     case 16:
                        switch (this.p) {
                           case 13:
                              this.p = this.s[10];
                              this.K();
                              break;
                           case 14:
                              this.h = this.h + this.u;
                              this.g = this.g + this.t;
                              int var11 = this.t;
                              if (this.g + this.r[2] < 0) {
                                 this.h = 66048;
                                 this.g = -25600;
                                 this.p = 16;
                                 this.s[12] = 15;
                                 this.b(11, 0);
                                 this.t = -(var11 - 512);
                                 if ((super.c & 1) != 0) {
                                    super.c ^= 1;
                                 }

                                 this.u = 0;
                              } else if (this.g > 204800) {
                                 this.h = 66048;
                                 this.g = 230400;
                                 this.p = 16;
                                 this.s[12] = 15;
                                 this.b(11, 0);
                                 this.t = -(var11 + 512);
                                 if ((super.c & 1) == 0) {
                                    super.c ^= 1;
                                 }

                                 this.u = 0;
                              }
                              break;
                           case 15:
                              this.h = this.h + this.u;
                              this.g = this.g + this.t;
                              this.p();
                              if (a(this, y)) {
                                 y.a(this, 0);
                              }

                              if (this.g + this.r[0] < 0 && this.t < 0) {
                                 this.p = 14;
                              } else if (this.g > 204800 && this.t > 0) {
                                 this.p = 14;
                              }
                              break;
                           case 16:
                              if (this.s[12] >= 0) {
                                 this.s[12]--;
                              } else {
                                 this.p = 15;
                              }
                        }

                        if (ClassF.y != null) {
                           this.p = 13;
                           this.s[10] = 1;
                           return;
                        }

                        return;
                     case 17:
                     case 18:
                     case 19:
                     case 20:
                     case 21:
                     case 22:
                     case 23:
                     case 24:
                     case 25:
                     case 26:
                     case 27:
                     case 28:
                     case 29:
                     case 30:
                     case 31:
                     case 32:
                     case 33:
                     case 34:
                     default:
                        return;
                     case 35:
                     case 36:
                     case 37:
                     case 38:
                     case 39:
                        ClassE var1 = this;
                        switch (this.p) {
                           case 35:
                              ClassE var3 = this;
                              this.h = this.h + this.u;
                              this.g = this.g + this.t;
                              if (this.g > y.g + 3840) {
                                 if ((super.c & 1) == 0) {
                                    super.c ^= 1;
                                 }

                                 this.t = -2560;
                              } else if (this.g < y.g - 3840) {
                                 if ((super.c & 1) != 0) {
                                    super.c ^= 1;
                                 }

                                 this.t = 2560;
                              } else {
                                 this.g = y.g;
                                 this.b(5, 128);
                              }

                              if (this.b() == 5) {
                                 this.g = y.g;
                                 if (this.s()) {
                                    this.p = 36;
                                    ae = new int[8];
                                    (af = new boolean[7])[0] = true;
                                    af[6] = true;

                                    for (int var4 = 0; var4 < 8; var4++) {
                                       ae[var4] = var3.g;
                                    }

                                    var3.s[28] = 0;
                                    ae[7] = var3.h + 3840;
                                    var3.b(31, 0);
                                    var3.s[12] = 0;
                                    return;
                                 }
                              }

                              return;
                           case 36:
                              this.s[28] = this.s[28] + 512;
                              ae[7] = ae[7] + 768;
                              ae[0] = y.g - this.s[28] * 3;
                              ae[1] = y.g - (this.s[28] << 1);
                              ae[2] = y.g - this.s[28];
                              ae[3] = y.g;
                              ae[4] = y.g + this.s[28];
                              ae[5] = y.g + (this.s[28] << 1);
                              ae[6] = y.g + this.s[28] * 3;
                              if (this.s[28] >= 7680) {
                                 this.p = 37;
                                 this.s[11] = 0;
                                 System.arraycopy(ak[0], 0, af, 1, 5);
                                 return;
                              }

                              return;
                           case 37:
                              if (this.s[11] < 190) {
                                 if (this.s[11] % 38 == 0) {
                                    System.arraycopy(ak[this.s[11] / 38], 0, af, 1, 5);
                                 }

                                 this.s[11]++;
                              } else {
                                 this.p = 39;
                              }

                              for (int var10 = 0; var10 < 7; var10++) {
                                 if (af[var10]) {
                                    if (var10 != 0 && var10 != 6 && var1.s[11] % 38 >= 0 && var1.s[11] % 38 <= 18) {
                                       return;
                                    }

                                    if (ae[var10] > y.g + y.r[0] && ae[var10] < y.g + y.r[2]) {
                                       y.a(var1, 0);
                                       var1.p = 38;
                                    }
                                 }
                              }

                              return;
                           case 38:
                              if (y.s[17] > 0) {
                                 ae[0] = y.g - this.s[28] * 3;
                                 ae[1] = y.g - (this.s[28] << 1);
                                 ae[2] = y.g - this.s[28];
                                 ae[3] = y.g;
                                 ae[4] = y.g + this.s[28];
                                 ae[5] = y.g + (this.s[28] << 1);
                                 ae[6] = y.g + this.s[28] * 3;
                                 return;
                              }

                              this.p = 37;
                              this.s[11] = 0;

                              for (int var2 = 1; var2 < 6; var2++) {
                                 if (var2 % 2 == 0) {
                                    af[var2] = true;
                                 } else {
                                    af[var2] = false;
                                 }
                              }

                              return;
                           case 39:
                              if (this.s[12] < 20) {
                                 this.s[12]++;
                                 return;
                              }

                              this.p = 13;
                              this.s[10] = 27;
                              return;
                           default:
                              return;
                        }
                  }
               case 65542:
                  this.T();
                  return;
               case 65543:
                  this.U();
                  return;
               case 65545:
                  this.V();
                  return;
               case 65547:
                  this.e(null);
                  return;
            }
         }
      }
   }

   void r() {
      if (super.d != null || this.l == 43 || this.l == 47 || this.l == 57) {
         if ((super.c & 8388608) == 0) {
            if ((super.c & 262144) == 0) {
               if (this.l != 55 || !ClassF.W) {
                  if ((this.l != 65543 || this.s[2] != 1 || ClassF.l % 2 != 1 || this.s[3] < y.s[22] * 3 / 5)
                     && (this.l != 65542 || this.b() != 9 && this.b() != 7 || ClassF.l % 2 != 1)) {
                     if (this.l == 42) {
                        Graphics var20 = ClassD.a_;
                        ClassE var17 = this;
                        int var22 = (this.g >> 8) - ClassF.s;
                        int var24 = (this.h >> 8) - (ClassF.t - ClassF.m);
                        int var26 = this.s[6];
                        int var30 = 2304 * ClassD.b(var26 >> 8) >> 8;
                        int var31 = 2304 * ClassD.c(var26 >> 8) >> 8;
                        int var32 = this.s[3] - 1;
                        int var9 = var22 << 8;
                        var26 = var24 << 8;
                        super.d.i(this.s[4]);
                        super.d.a(var20, this.s[0], (ClassF.k != 13 ? 1 : ClassF.l) % super.d.a(this.s[0]), var22, var24, super.c, 0, 0);
                        var26 += 2304;

                        for (int var23 = 1; var23 <= var32; var23++) {
                           var17.d.a(var20, 1, 0, var9 >> 8, var26 >> 8, 0, 0, 0);
                           int var10;
                           var9 = (var10 = var9 + var30) - (var30 * ClassD.c((var23 - 1 << 7) / var32) >> 10);
                           int var29;
                           var26 = (var29 = var26 + var31) + (var31 * ClassD.c((var23 - 1 << 7) / var32) >> 10);
                        }
                     } else {
                        int var1 = (this.g >> 8) - ClassA.j(1);
                        int var2 = (this.h >> 8) - (ClassA.k(1) - ClassF.m);
                        if (this.l != 65543 || this.s[5] != 1) {
                           this.a(var1, var2);
                        }

                        if (this.l == 48 && this.s[11] == 1) {
                           if (this.s[10] <= 30) {
                              this.s[10]++;
                           } else {
                              this.s[8] = this.s[8];
                              this.s[9] = this.s[9] + -2;
                              if (this.s[8] >= 88) {
                                 this.s[8] = 88;
                              }

                              if (this.s[9] <= 30) {
                                 this.s[9] = 30;
                              }
                           }

                           if (super.d != null) {
                              super.d.a(ClassD.a_, 2, 0, this.s[8], this.s[9], 0, 0, 0);
                           }

                           var2 = this.s[7] % 10;
                           int var3 = this.s[7] / 10;
                           if (ClassF.E[22] != null) {
                              ClassF.E[22].a(ClassD.a_, var2 + 12, 0, this.s[8] + 9, this.s[9] + 13, 0, 0, 0);
                              ClassF.E[22].a(ClassD.a_, var3 + 12, 0, this.s[8] - 9, this.s[9] + 13, 0, 0, 0);
                           }

                           if (this.s[15] == 1) {
                              this.s[13] = this.s[13] + 2;
                              if (this.s[13] >= 100) {
                                 this.s[13] = 100;
                              }

                              byte var4 = 0;
                              if (this.s[14] > 2) {
                                 var4 = 1;
                              }

                              int var5 = 0;
                              if (this.s[13] >= 100) {
                                 var5 = y.a - this.s[12] >> 2;
                              }

                              super.d.a(ClassD.a_, 3, var4, this.s[12] + var5, this.s[13], 0, 0, 0);
                              this.s[14]++;
                              if (this.s[14] >= 6) {
                                 this.s[14] = 0;
                              }
                           }
                        }

                        if (this.l != 48 || this.p != 0 && this.p != 3) {
                           if (this.l == 196608 && z != null && z.p != 0) {
                              var2 = (z.g >> 8) - ClassA.j(1);
                              int var21 = (z.h >> 8) - (ClassA.k(1) - ClassF.m);
                              z.a(var2, var21);
                              int var25;
                              if ((var25 = t(ClassD.a(Math.abs(y.g - z.g), Math.abs(z.h - y.h)))) > 6) {
                                 var25 = 6;
                              }

                              int var6 = y.g < z.g ? 1 : -1;
                              if (z.b() == 10) {
                                 var25 = 7;
                                 var6 = (y.c & 1) == 0 ? 1 : -1;
                              }

                              int var7 = y.a + (y.r[2] - y.r[0] >> 8);
                              if ((super.c & 1) != 0) {
                                 var7 = y.a - (y.r[2] - y.r[0] >> 8);
                              }

                              int var8 = y.b - (y.r[3] - y.r[1] >> 8);
                              ClassD.a_.setColor(1613039);
                              ClassD.a(
                                 var7 + var6 * am[var25][0],
                                 var8 + am[var25][1],
                                 z.a + var6 * an[var25 << 1][0],
                                 z.b + an[var25 << 1][1],
                                 z.a + var6 * an[(var25 << 1) + 1][0],
                                 z.b + an[(var25 << 1) + 1][1]
                              );
                              ClassD.a_.setColor(8421504);
                              ClassD.a(
                                 var7 + var6 * am[var25][0],
                                 var8 + am[var25][1],
                                 z.a + var6 * ao[var25 << 1][0],
                                 z.b + ao[var25 << 1][1],
                                 z.a + var6 * ao[(var25 << 1) + 1][0],
                                 z.b + ao[(var25 << 1) + 1][1]
                              );
                           }

                           if (this.l == 61
                              && (
                                 A.p == 23 || A.p == 24 || A.p == 25 || A.p == 26 || A.p == 14 || A.p == 15 || A.p == 16 || A.p == 29 || A.p == 30 || A.p == 31
                              )) {
                              ClassF.E[30].a(ClassD.a_, 34, 0, (A.s[21] >> 8) - ClassF.s + 63, 175, 0, 0, 0);
                           }

                           this.f();
                           if (this.l == 45 && this.p == 4) {
                              var1 = (this.s[0] - this.s[3] / 2 + 1) / 3;
                              ClassF.F[0].a(ClassD.a_, "" + var1, super.a - 5, super.b - 45, 0);
                           } else if (this.l == 65542 && (this.p == 256 || this.p == 512) && this.s[18] >= 1) {
                              ClassF.F[0].a(ClassD.a_, "" + this.s[18], super.a - 5, (this.r[1] >> 8) + super.b - 20, 0);
                           } else if (this.l == 65539 && this.p == 4) {
                              if (this.s[16] != -1) {
                                 ClassD.h(16711680);
                                 ClassD.b((this.s[5] >> 8) - ClassF.s, (this.s[6] >> 8) - ClassF.t, this.s[16] - ClassF.s, this.s[17] - ClassF.t);
                                 ClassD.b((this.s[5] >> 8) - ClassF.s + 1, (this.s[6] >> 8) - ClassF.t, this.s[16] - ClassF.s + 1, this.s[17] - ClassF.t);
                              }

                              if (this.s[25] == 0) {
                                 ClassF.E[14].a(ClassD.a_, 28, ClassF.l % 3, this.s[16] - ClassF.s, this.s[17] - ClassF.t, 0, 0, 0);
                              } else if (this.s[25] == 1) {
                                 ClassF.E[14].a(ClassD.a_, 27, ClassF.l % 3, this.s[16] - ClassF.s, this.s[17] - ClassF.t, 0, 0, 0);
                              }

                              if (this.s[25] == 1 && this.s[18] != -1) {
                                 ClassD.h(16711680);
                                 ClassD.b((this.s[5] >> 8) - ClassF.s, (this.s[6] >> 8) - ClassF.t, this.s[18] - ClassF.s, this.s[19] - ClassF.t);
                                 ClassD.b((this.s[5] >> 8) - ClassF.s + 1, (this.s[6] >> 8) - ClassF.t, this.s[18] - ClassF.s + 1, this.s[19] - ClassF.t);
                                 ClassF.E[14].a(ClassD.a_, 27, ClassF.l % 3, this.s[18] - ClassF.s, this.s[19] - ClassF.t, 0, 0, 0);
                              }
                           } else if (this.l == 65539 && this.p == 16 && y.h <= 45568) {
                              if (this.s[12] >= 0) {
                                 var1 = this.g < 0 ? 10 : 230;
                                 ClassF.E[22].a(ClassD.a_, 35, this.s[12], var1, 140, 0, 0, 0);
                              }
                           } else if (this.l == 65539 && (this.p == 7 || this.p == 8 || this.p == 9 || this.p == 11 || this.p == 10 || this.p == 6)) {
                              if (this.p == 9) {
                                 ClassF.E[22].a(ClassD.a_, 32, this.s[11] % 4, super.a, super.b - 20, 0, 0, 0);
                              }

                              ClassF.E[14].a(ClassD.a_, 15, this.s[11] % 18, super.a, this.p == 6 ? super.b : 50, 0, 0, 0);
                              this.s[11]++;
                           }

                           if (this.l == 65539 && (this.p == 36 || this.p == 38)) {
                              for (int var13 = 0; var13 < 7; var13++) {
                                 ClassF.E[14].a(ClassD.a_, 16, ClassF.l % 3, (ae[var13] >> 8) - ClassF.s, (ae[7] >> 8) - ClassF.t, 0, 0, 0);
                              }
                           }

                           if (this.l == 65539 && (this.p == 37 || this.p == 38 && y.s[17] == 50)) {
                              ClassD.h(16711680);
                              y.s[20] = 20000 - ClassD.e;

                              for (int var14 = 0; var14 < 7; var14++) {
                                 if (af[var14]) {
                                    if (var14 != 0 && var14 != 6 && this.s[11] % 38 >= 0 && this.s[11] % 38 <= 18) {
                                       ClassF.E[14].a(ClassD.a_, 30, ClassF.l % 3, (ae[var14] >> 8) - ClassF.s, (ae[7] >> 8) - ClassF.t, 0, 0, 0);
                                    } else {
                                       ClassD.b(
                                          (ae[var14] >> 8) - ClassF.s,
                                          (ae[7] >> 8) - ClassF.t,
                                          (ae[var14] >> 8) - ClassF.s,
                                          (ClassF.y.r[1] >> 8) + 178 - ClassF.t
                                       );
                                       ClassD.b(
                                          (ae[var14] >> 8) - ClassF.s + 1,
                                          (ae[7] >> 8) - ClassF.t,
                                          (ae[var14] >> 8) - ClassF.s + 1,
                                          (ClassF.y.r[1] >> 8) + 178 - ClassF.t
                                       );
                                       ClassF.E[14].a(ClassD.a_, 30, 0, (ae[var14] >> 8) - ClassF.s, (ae[7] >> 8) - ClassF.t, 0, 0, 0);
                                       ClassF.E[14].a(ClassD.a_, 27, ClassF.l % 3, (ae[var14] >> 8) - ClassF.s, (ClassF.y.r[1] >> 8) + 178 - ClassF.t, 0, 0, 0);
                                    }
                                 } else {
                                    ClassF.E[14].a(ClassD.a_, 16, ClassF.l % 3, (ae[var14] >> 8) - ClassF.s, (ae[7] >> 8) - ClassF.t, 0, 0, 0);
                                 }
                              }
                           }

                           if (this.l == 65539 && this.p == 39) {
                              for (int var15 = 0; var15 < 7; var15++) {
                                 if (ClassF.l % 2 != 0) {
                                    ClassF.E[14].a(ClassD.a_, 16, 0, (ae[var15] >> 8) - ClassF.s, (ae[7] >> 8) - ClassF.t, 0, 0, 0);
                                 }
                              }
                           }

                           if (this.l == 196608 && A != null && A.p == 17) {
                              ClassF.E[35].a(ClassD.a_, 0, A.s[15] % 5, A.s[16] - ClassF.s, A.s[17] - ClassF.t, 0, 0, 0);
                           }

                           if (this.l == 55 && this.p == 21) {
                              ClassF.E[30].a(ClassD.a_, 27, 0, this.s[7] - ClassF.s, this.s[8], 0, 0, 0);
                           }

                           if (this.l == 55 && this.p == 22) {
                              ClassF.E[30].a(ClassD.a_, 9, 0, this.s[7] - ClassF.s, this.s[8], this.s[25] == 0 ? 0 : 1, 0, 0);
                           }

                           if (this.l == 196608 && ClassF.p(ClassF.B) && (A.p == 17 || A.p == 4)) {
                              for (int var16 = 0; var16 < 3; var16++) {
                                 if (ae[var16 * 3] != 0) {
                                    if (ae[var16 * 3 + 2] >= 0) {
                                       ClassF.E[35]
                                          .a(
                                             ClassD.a_,
                                             1,
                                             ae[var16 * 3 + 2],
                                             ae[var16 * 3] - (ClassF.s << 8) >> 8,
                                             ae[var16 * 3 + 1] - (ClassF.t << 8) >> 8,
                                             0,
                                             0,
                                             0
                                          );
                                       ae[var16 * 3 + 2]--;
                                    } else {
                                       ClassF.E[35].a(ClassD.a_, 2, 0, ae[var16 * 3] - (ClassF.s << 8) >> 8, ae[var16 * 3 + 1] - (ClassF.s << 8) >> 8, 0, 0, 0);
                                    }
                                 }
                              }
                           }

                           if (ClassF.s(1)
                              && (
                                 this.l == 196608
                                    || this.l == 65545
                                    || this.l == 65542
                                    || this.l == 65543
                                    || this.l == 41
                                    || this.l == 43
                                    || this.l == 57
                                    || this.l == 44
                                    || this.l == 47
                                    || this.l == 49
                                    || this.l == 65538
                                    || this.l == 53
                                    || this.l == 55
                                    || this.l == 60
                              )) {
                              this.p();
                              ClassD.a_.setColor(16711680);
                              ClassD.a_
                                 .drawRect(
                                    (this.r[0] + this.g >> 8) - ClassF.s,
                                    (this.r[1] + this.h >> 8) - (ClassF.t - ClassF.m),
                                    this.r[2] - this.r[0] >> 8,
                                    this.r[3] - this.r[1] >> 8
                                 );
                              ClassD.a_.drawRect((this.g >> 8) - ClassF.s, (this.h >> 8) - (ClassF.t - ClassF.m), 1, 1);
                              if (this.l == 65545 || this.l == 65542 || this.l == 43 || this.l == 47 || this.l == 53 || this.l == 57) {
                                 ClassD.a_.setColor(16711680);
                                 ClassD.a_
                                    .drawRect((this.s[0] >> 8) - ClassF.s, (this.s[1] >> 8) - ClassF.t, this.s[2] - this.s[0] >> 8, this.s[3] - this.s[1] >> 8);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public static void a(Graphics var0) {
      var0.setClip(0, ClassF.m, ClassF.n, ClassF.o);

      for (int var1 = 0; var1 < K; var1++) {
         for (int var2 = 0; var2 < J[var1][1]; var2++) {
            g(var1, var2);
            int var3 = L >> 8;
            int var4 = N >> 8;
            int var5 = M >> 8;
            int var6 = O >> 8;
            int var7 = ClassF.s;
            int var8 = ClassF.t;
            var3 -= var7;
            var5 -= var7;
            var4 -= var8;
            var6 -= var8;
            var0.setColor(16711680);
            var0.drawLine(var3, var4 - 1 + ClassF.m, var5, var6 - 1 + ClassF.m);
            var0.setColor(16776960);
            var0.drawLine(var3, var4 + ClassF.m, var5, var6 + ClassF.m);
            var0.setColor(255);
            var0.drawLine(var3, var4 + 1 + ClassF.m, var5, var6 + 1 + ClassF.m);
         }
      }
   }

   final void q(int var1) {
      this.ad = false;
      if (super.d != null) {
         if (super.e >= 0) {
            if ((super.c & 536870912) == 0) {
               if (this.b() >= 0) {
                  super.e += var1;
                  if ((var1 = this.e()) > super.e && (super.c & 33554432) != 0) {
                     this.w();
                  }

                  while (super.e >= var1) {
                     super.e -= var1;
                     int var2 = this.c();
                     if ((super.c & 8192) == 0) {
                        var2++;
                     } else {
                        var2--;
                     }

                     if (var2 < this.d() && var2 >= 0) {
                        this.b(var2);
                        this.p();
                        if ((super.c & 33554432) != 0) {
                           this.w();
                        }
                     } else {
                        this.ad = true;
                        if ((super.c & 4096) != 0) {
                           if ((super.c & 8192) == 0) {
                              this.b(var2 - 1);
                           } else {
                              this.b(0);
                           }
                        } else {
                           if ((super.c & 8192) == 0) {
                              this.b(0);
                           } else {
                              this.b(var2 - 1);
                           }

                           this.i = 0;
                           this.j = 0;
                           this.p();
                        }

                        if ((super.c & 33554432) != 0) {
                           this.w();
                        }
                     }
                  }

                  if ((this.v & 16384) != 0 && y.F == this && y.p == 3) {
                     y.h = this.h + this.r[1] - 256;
                  }
               }
            }
         }
      }
   }

   final boolean s() {
      return this.ad;
   }

   final void b(int var1, int var2) {
      switch (this.l) {
         case 196608:
            if ((var2 & 256) == 0 && y.D()) {
               if ((var1 == 0 || var1 == 10 || var1 == 11) && ClassG.x(this.b()) != this.b()) {
                  return;
               } else {
                  var1 = y.y(var1);
                  super.c = G[0];
               }
            }
         default:
            if (var1 != super.b() || (var2 & 1) != 0) {
               this.ad = false;
               if ((var2 & 32) != 0) {
                  this.h = this.h + this.r[3];
               }

               super.b(var1, -1);
               this.b(0);
               super.e = 0;
               this.i = 0;
               this.j = 0;
               if ((var2 & 2) == 0) {
                  this.t = 0;
               }

               if ((var2 & 4) == 0) {
                  this.u = 0;
               }

               if ((var2 & 8) == 0) {
                  this.U = 0;
               }

               super.c &= -4097;
               if ((var2 & 128) != 0) {
                  super.c |= 4096;
               }

               super.c &= -8193;
               if ((var2 & 64) != 0) {
                  super.c |= 8192;
                  this.b(super.d.a(this.c()) - 1);
               }
            }

            this.p();
            if ((var2 & 32) != 0) {
               this.h = this.h + this.r[3];
            }

            if ((this.v & 16384) != 0 && y.F == this && y.p == 3) {
               y.h = this.h + this.r[1] - 256;
            }
      }
   }

   public final boolean t() {
      if ((this.v & 1073741824) != 0 && this.ad) {
         ClassF.b(this);
         return true;
      } else {
         if ((this.v & 262144) != 0 || (this.v & 1048576) != 0 || (this.v & 2097152) != 0) {
            ClassE var1 = this;
            int var2 = 0;

            boolean var10000;
            while (true) {
               if (var2 >= ClassF.N) {
                  var10000 = false;
                  break;
               }

               label235: {
                  ClassE var3 = ClassF.M[var2];
                  if ((var1.v & 262144) != 0 && var3.l == 65547) {
                     if (var3.p == 0 || var3.p == 3) {
                        break label235;
                     }

                     if (var1.b(var3, false)) {
                        var3.e(var1);
                        var1.a(var3, 1);
                        var10000 = true;
                        break;
                     }
                  }

                  if ((var1.v & 1048576) != 0 && var3.l == 49) {
                     if (var1.b(var3, false)) {
                        var1.a(var3, 3);
                        var10000 = true;
                        break;
                     }

                     if (a(var3, y)) {
                        y.a(var3, 3);
                        var10000 = true;
                        break;
                     }
                  }

                  if ((var1.v & 2097152) != 0 && var3.l == 50 && var1.b(var3, false)) {
                     var1.a(var3, 4);
                     var10000 = true;
                     break;
                  }
               }

               var2++;
            }

            if (var10000) {
               return true;
            }
         }

         if ((this.v & 495) != 0) {
            boolean var15;
            label248: {
               ClassG var7 = y;
               int var10 = this.v;
               if ((var7.c & 8388608) == 0 && this != var7 && (this.r[1] > 0 || this.l != 45)) {
                  if (this.r[2] <= this.r[0] || this.r[3] <= this.r[1]) {
                     var15 = false;
                     break label248;
                  }

                  if (var7.r[2] <= var7.r[0] || var7.r[3] <= var7.r[1]) {
                     var15 = false;
                     break label248;
                  }

                  if (var7 != y || var7.p != 20) {
                     E.c(var7);
                     int var5 = this.b(var7, var10);
                     if (y.p == 3 && y.F == this || var5 != 0) {
                        if ((this.v & 524288) != 0) {
                           y.a(this, 0);
                           ClassF.a(1, -1, false);
                        }

                        switch (this.l) {
                           case 44:
                              if (y.F != this) {
                                 if (this.s[0] != 15) {
                                    this.b(this.s[0] + 1, 0);
                                 }

                                 y.F = this;
                                 y.a(this, 1, 0);
                              }
                              break;
                           case 45:
                              y.F = this;
                              y.g = this.g;
                              y.a(this, 1, 0);
                              break;
                           case 47:
                              if (y.F != this) {
                                 y.F = this;
                                 y.a(this, 1, 0);
                              }
                              break;
                           case 55:
                              if (y.F != this) {
                                 y.F = this;
                                 y.a(this, 1, 0);
                              }
                        }
                     }

                     int var11;
                     var10 = (var11 = var10 >> 5) & 511;
                     if (E.t * var7.t < 0) {
                        E.t = var7.t;
                     }

                     if (E.u * var7.u < 0) {
                        E.u = var7.u;
                     }

                     int var6;
                     if ((var6 = this.b(E, var10)) != 0) {
                        if (this.l == 65538 && this.p == 1 && (y.b() == 4 || y.b() == 6 || y.b() == 181)) {
                           this.a(y, 0);
                           var15 = true;
                           break label248;
                        }

                        boolean var13 = (super.c & 1) == 0;
                        if ((var6 & 12) != 0 && var7.F != this) {
                           if ((this.v & 32768) == 0) {
                              y.a(0, true);
                           } else if (Math.abs(y.x()) > 1792) {
                              y.a(1792, true);
                           }

                           int var4 = 2139062143;
                           if ((var6 & 4) != 0) {
                              if (var13) {
                                 var4 = this.g + this.r[2] - y.r[0] + 512;
                              } else {
                                 var4 = this.g + this.r[0] - y.r[2] - 512;
                              }
                           }

                           if ((var6 & 8) != 0) {
                              if (!var13) {
                                 var4 = this.g + this.r[2] - y.r[0] + 512;
                              } else {
                                 var4 = this.g + this.r[0] - y.r[2] - 512;
                              }
                           }

                           if (var4 != 2139062143) {
                              E.c(y);
                              E.I = 33;
                              E.t = var4 - E.g;
                              E.u = 0;
                              E.P = -1;
                              E.w();
                              y.g = E.g;
                           }
                        }

                        if (var7 == y && (var6 & 3) != 0) {
                           int var14 = y.h + y.r[3] - (this.h + this.r[1]);
                           if ((var6 & 1) != 0 && y.F != this && (var14 <= 0 || var14 < this.u + y.u)) {
                              y.a(this, 1, 0);
                              if ((this.v & 65536) == 0) {
                                 y.u = 0;
                              }
                           }

                           if ((var6 & 2) != 0) {
                              y.h = this.h + this.r[3] - y.r[1];
                              if ((this.v & 65536) == 0) {
                                 y.u = 0;
                              }
                           }
                        }
                     }
                  }
               }

               var15 = false;
            }

            if (var15) {
               return true;
            }
         }

         return false;
      }
   }

   public final boolean u() {
      boolean var2 = false;
      if (this.H == null) {
         return false;
      } else {
         byte[] var1;
         if (((var1 = this.H[0])[0] & 16) != 0 && this.t != 0 && (this.H[0][2] != 0 || this.H[2][0] != 0)) {
            if ((this.I & 32) != 0) {
               if (this.t > 0) {
                  if (this.t >= 4096) {
                     this.g = ((this.g + this.r[2] + 256 >> 8) / 16 << 8 << 4) - 256 - this.r[2] - (this.t - 4096 >> 2);
                  } else {
                     this.g = ((this.g + this.r[2] + 256 >> 8) / 16 << 8 << 4) - 256 - this.r[2] - 768;
                  }
               } else {
                  this.g = ((this.g + this.r[0] - 256 + 4096 >> 8) / 16 << 8 << 4) + 256 - this.r[0];
               }
            }

            if ((this.I & 8) != 0) {
               this.t = 0;
               var2 = true;
            } else {
               var2 = this.d(true);
            }

            this.v();
         }

         byte var4;
         if (((var4 = (var1 = this.H[1])[0]) & 16) != 0) {
            if ((this.I & 64) != 0) {
               if (this.u > 0) {
                  this.h = ((this.h + this.r[3] + 256 >> 8) / 16 << 8 << 4) - 256 - this.r[3];
               } else {
                  this.h = ((this.h + this.r[1] - 256 + 4096 >> 8) / 16 << 8 << 4) + 256 - this.r[1];
               }
            }

            if ((this.I & 16) != 0) {
               if (this.l == 65543) {
                  if (this.s[2] == 1 && this.u > 0) {
                     this.u = -(this.u - (this.u >> 1));
                  } else {
                     this.u = 0;
                  }
               } else {
                  this.u = 0;
               }

               var2 = true;
            } else {
               var2 = this.d(false);
            }
         } else if ((var4 & 32) != 0) {
            return false;
         }

         return var2;
      }
   }

   private boolean d(boolean var1) {
      if (ai) {
         return false;
      } else {
         ai = true;
         if (this.l == 196608 && var1 && (this.p == 0 || this.p == 3 || y.D())) {
            this.t = 0;
         }

         ai = false;
         return true;
      }
   }

   private boolean G() {
      if (this.u == 0 && this.t == 0) {
         return false;
      } else {
         int var3 = -1;
         int var4 = -1;
         int var5 = this.g;
         int var6 = this.h;

         for (int var1 = 0; var1 < K; var1++) {
            int var2 = r(var1);
            if ((this.l != 196608 || (var2 & 16384) != 16384) && a(var5, var6, J[var1][2], J[var1][3], J[var1][4], J[var1][5])) {
               for (int var7 = 0; var7 < J[var1][1]; var7++) {
                  if (b(var5, var6, var1, var7, this.t, this.u) && (var5 != G[0] || var6 != G[1])) {
                     var3 = var1;
                     var4 = var7;
                     break;
                  }
               }

               if (var3 >= 0) {
                  break;
               }
            }
         }

         if (var3 >= 0) {
            this.P = (short)var3;
            this.Q = (short)var4;
            this.g = G[0];
            this.h = G[1];
            this.T = (super.c & 1) == 0;
            this.a(this.P, this.Q, this.t, this.u, (super.c & 1) == 0);
            this.U = G[0];
            this.R = this.g;
            this.S = this.h;
            this.z(0);
            this.u = 0;
            this.t = 0;
            if (this.l == 65543 && this.s[2] == 1) {
               this.s[4] = 0;
            }

            return true;
         } else {
            return false;
         }
      }
   }

   private void c(ClassE var1) {
      this.P = var1.P;
      this.Q = var1.Q;
      this.T = var1.T;
      this.R = var1.R;
      this.S = var1.S;
      this.g = var1.g;
      this.h = var1.h;
      this.t = var1.t;
      this.u = var1.u;

      for (int var2 = 0; var2 < 4; var2++) {
         this.r[var2] = var1.r[var2];
      }
   }

   private int b(ClassE var1, int var2) {
      byte var4 = 0;
      byte var5 = 0;
      byte var6 = 0;
      if ((var2 & 7) == 0) {
         return 0;
      } else {
         var1.y(0);
         this.y(4);
         boolean var7 = (var2 & 16) != 0;
         if ((var2 & 4) == 4) {
            boolean var3;
            if ((super.c & 1) == 0) {
               var3 = (var1.t < 0 || this.t > 0) && var1.g >= this.g;
               var5 = 0;
               var4 = 6;
            } else {
               var3 = (var1.t > 0 || this.t < 0) && var1.g <= this.g;
               var5 = 2;
               var4 = 4;
            }

            if (var7 || var3) {
               if (var3) {
                  G[var5] = G[var5] + var1.t;
                  G[var4] = G[var4] + this.t;
               }

               if (a(G, 0, G, 4)) {
                  var6 = 4;
               }

               if (var3) {
                  G[var5] = G[var5] - var1.t;
                  G[var4] = G[var4] - this.t;
               }
            }
         }

         if ((var2 & 8) == 8) {
            boolean var8;
            if ((super.c & 1) == 0) {
               var8 = (var1.t > 0 || this.t < 0) && var1.g <= this.g;
               var5 = 2;
               var4 = 4;
            } else {
               var8 = (var1.t < 0 || this.t > 0) && var1.g >= this.g;
               var5 = 0;
               var4 = 6;
            }

            if (var7 || var8) {
               if (var8) {
                  G[var5] = G[var5] + var1.t;
                  G[var4] = G[var4] + this.t;
               }

               if (a(G, 0, G, 4)) {
                  var6 |= 8;
               }

               if (var8) {
                  G[var5] = G[var5] - var1.t;
                  G[var4] = G[var4] - this.t;
               }
            }
         }

         if ((var2 & 1) == 1) {
            boolean var9 = (var1.u > 0 || this.u < 0) && this.h + (this.r[1] + this.r[3]) / 2 >= var1.h + var1.r[3];
            if (var7 || var9) {
               if (var9) {
                  G[3] = G[3] + var1.u;
                  G[5] = G[5] + this.u;
               }

               if (a(G, 0, G, 4)) {
                  var6 |= 1;
               }

               if (var9) {
                  G[3] = G[3] - var1.u;
                  G[5] = G[5] - this.u;
               }
            }
         }

         if ((var2 & 2) == 2) {
            boolean var10 = (var1.u < 0 || this.u > 0) && this.h + (this.r[3] + this.r[1]) / 2 <= var1.h + var1.r[1];
            if (var7 || var10) {
               if (var10) {
                  G[1] = G[1] + var1.u;
                  G[7] = G[7] + this.u;
               }

               if (a(G, 0, G, 4)) {
                  var6 |= 2;
               }

               if (var10) {
                  G[1] = G[1] - var1.u;
                  G[7] = G[7] - this.u;
               }
            }
         }

         return var6;
      }
   }

   public final boolean b(int var1, int var2, int var3) {
      int var5 = c(var1 - this.g, var2 - this.h);
      if ((var3 = Math.abs(var3)) > var5) {
         var3 = var5;
      }

      if (var5 >> 8 == 0) {
         return true;
      } else if (var3 == 0) {
         return this.g == var1 && this.h == var2;
      } else {
         int var4 = var3 * (var1 - this.g >> 8) / (var5 >> 8);
         var3 = var3 * (var2 - this.h >> 8) / (var5 >> 8);
         if (var4 == 0) {
            this.g = var1;
         }

         if (var3 == 0) {
            this.h = var2;
         }

         var4 += this.g;
         var3 += this.h;
         if (this.g <= var1 != var4 <= var1) {
            var4 = var1;
         }

         if (this.h <= var2 != var3 <= var2) {
            var3 = var2;
         }

         this.g = var4;
         this.h = var3;
         return var4 >> 8 == var1 >> 8 && var3 >> 8 == var2 >> 8;
      }
   }

   public final boolean a(ClassE var1, boolean var2) {
      var1.y(0);
      this.y(4);
      if (var2) {
         G[3] = G[3] + var1.u;
      } else {
         G[3] = this.h + this.r[3] - 256;
      }

      return a(G, 0, G, 4);
   }

   private boolean b(ClassE var1, boolean var2) {
      var1.y(0);
      this.y(4);
      return a(G, 0, G, 4);
   }

   private void y(int var1) {
      if (this.l == 47) {
         G[var1] = this.r[0];
         G[var1 + 1] = this.r[1];
         G[var1 + 2] = this.r[2];
         G[var1 + 3] = this.r[3];
      } else {
         G[var1] = this.g + this.r[0];
         G[var1 + 1] = this.h + this.r[1];
         G[var1 + 2] = this.g + this.r[2];
         G[var1 + 3] = this.h + this.r[3];
      }
   }

   public final void v() {
      byte var3 = -1;
      byte var4 = -1;
      if (this.H != null) {
         for (int var1 = 0; var1 < 3; var1++) {
            for (int var2 = 0; var2 < 8; var2++) {
               this.H[var1][var2] = 0;
            }
         }

         if (this.r[2] > this.r[0] && this.r[3] > this.r[1]) {
            if ((this.I & 2) != 0 && this.u > 0) {
               var3 = 1;
            }

            if ((this.I & 4) != 0) {
               var4 = 2;
            }

            if (var3 >= 0 || var4 >= 0) {
               int var6 = 0;
               boolean var7 = true;
               byte var8 = 0;
               int var10 = 256;
               if (this.l == 196608 && this.p == 0 && this.u == 0) {
                  var10 = 1024;
               }

               int var18 = (this.h + this.r[3] + var10 >> 8) / 16;
               var10 = (this.g + this.r[0] >> 8) / 16;
               int var9 = (this.g + this.r[2] + 4096 - 256 >> 8) / 16;
               if (var10 == var9 && this.r[0] != this.r[2]) {
                  var9++;
               }

               for (int var12 = var10; var12 < var9; var12++) {
                  int var5 = ClassF.e(var12, var18);
                  if (var6 + 1 >= 8) {
                     var6 = 1 / 0;
                  }

                  var6++;
                  if (var3 >= 0) {
                     this.H[var3][var6] = (byte)var5;
                  }

                  if (var4 >= 0) {
                     this.H[var4][var6] = (byte)var5;
                  }

                  if (var5 != 0) {
                     var7 = false;
                     if (var5 == 1) {
                        var8 |= 16;
                     } else if (var5 == 2) {
                        var8 |= 32;
                     }
                  }
               }

               var6 |= var8;
               if (var7) {
                  var6 = 0;
               }

               if (var3 >= 0) {
                  this.H[var3][0] = (byte)var6;
               }

               if (var4 >= 0) {
                  this.H[var4][0] = (byte)var6;
               }
            }

            if ((this.I & 2) != 0 && this.u < 0) {
               int var24 = 0;
               boolean var28 = true;
               byte var30 = 0;
               int var19 = (this.h + this.r[1] - 256 >> 8) / 16;
               int var13 = (this.g + this.r[0] >> 8) / 16;
               int var32 = (this.g + this.r[2] + 4096 - 256 >> 8) / 16;
               if (var13 == var32 && this.r[0] != this.r[2]) {
                  var32++;
               }

               for (int var14 = var13; var14 < var32; var14++) {
                  int var21 = ClassF.e(var14, var19);
                  this.H[1][++var24] = (byte)var21;
                  if (var21 != 0) {
                     var28 = false;
                     if (var21 == 1) {
                        var30 |= 16;
                     }
                  }
               }

               var24 |= var30;
               if (var28) {
                  var24 = 0;
               }

               this.H[1][0] = (byte)var24;
            }

            if ((this.I & 1) != 0 && this.t != 0) {
               int var26 = 0;
               boolean var29 = true;
               byte var31 = 0;
               int var20;
               if (this.t > 0) {
                  var20 = (this.g + this.r[2] + 256 >> 8) / 16;
               } else {
                  int var15;
                  var20 = (var15 = this.g + this.r[0] - 256 >> 8) / 16;
                  if (var15 < 0 && var20 == 0) {
                     var20 = -1;
                  }
               }

               int var16 = (this.h + this.r[1] >> 8) / 16;
               int var33 = (this.h + this.r[3] + 4096 - 256 >> 8) / 16;
               if (var16 == var33 && this.r[1] != this.r[3]) {
                  var33++;
               }

               for (int var17 = var16; var17 < var33; var17++) {
                  int var22 = ClassF.e(var20, var17);
                  if (var26 + 1 >= 8) {
                     var26 = 1 / 0;
                  }

                  this.H[0][++var26] = (byte)var22;
                  if (var22 != 0) {
                     var29 = false;
                     if (var22 == 1) {
                        var31 |= 16;
                     }
                  }
               }

               var26 |= var31;
               if (var29) {
                  var26 = 0;
               }

               this.H[0][0] = (byte)var26;
            }
         }
      }
   }

   public final void w() {
      if (!this.ac) {
         this.ac = true;
         if (this.l == 196608) {
            if (y.D()) {
               y.G();
               this.ac = false;
               return;
            }

            if (y.p == 5 || y.p == 16 && (y.q & 2048) != 0) {
               this.ac = false;
               return;
            }
         } else if (this.P >= 0 && (super.c & 2048) != 0) {
            this.d(this.U, 0);
            this.ac = false;
            return;
         }

         if (this.t == 0 && this.u == 0 && (this.I & 4) == 0) {
            this.ac = false;
         } else {
            int var1 = 0;
            int var2 = 0;
            var1 = this.t;
            var2 = this.u;
            int var5;
            if ((var5 = Math.abs(var1)) < Math.abs(var2)) {
               var5 = Math.abs(var2);
            }

            short var3 = 3840;
            short var4 = 3840;
            int var6 = var5 / 3840;
            int var8 = this.g;
            int var9 = this.h;
            int var10 = var8;
            if (this.l == 196608) {
               if (y.L()) {
                  var6 = -1;
                  ClassG.ac = -1;
               } else {
                  ClassG.ac |= 65535;
               }

               if (var6 < 0) {
                  this.ac = false;
                  return;
               }
            }

            for (int var17 = 0; var17 < var6 + 1; var17++) {
               int var7 = var3;
               if (var1 < 0) {
                  var7 = -var3;
               }

               if (Math.abs(var1) < Math.abs(var7)) {
                  var7 = var1;
               }

               var1 -= var7;
               this.g += var7;
               var7 = var4;
               if (var2 < 0) {
                  var7 = -var4;
               }

               if (Math.abs(var2) < Math.abs(var7)) {
                  var7 = var2;
               }

               var2 -= var7;
               this.h += var7;
               this.v();
               if (this.l == 196608) {
                  if (!y.J()) {
                     break;
                  }
               } else {
                  if ((super.c & 2048) != 0 && this.G()) {
                     break;
                  }

                  this.u();
                  if ((this.v & 1024) != 0 && y.F == this) {
                     y.g = y.g + (this.g - var8);
                     y.h = y.h + (this.h - var9);
                  }
               }

               if (this.t == 0) {
                  var1 = 0;
                  var3 = 0;
               }

               if (this.u == 0) {
                  var2 = 0;
                  var4 = 0;
               }

               if (var1 == 0 && var2 == 0) {
                  break;
               }

               var8 = this.g;
               var9 = this.h;
            }

            if (this.g != var10 && this.l == 196608) {
               E.c(this);
               E.I = 33;
               E.t = E.g - var10;
               var1 = 256;
               if (256 > Math.abs(E.t)) {
                  var1 = Math.abs(E.t);
               }

               var2 = E.t;
               var1 = -(E.t < 0 ? -1 : (var2 > 0 ? 1 : 0)) * var1;
               E.g += var1;
               var1 = E.g;
               E.u = 0;
               E.P = -1;
               E.v();
               E.u();
               if (var1 != E.g) {
                  this.g = E.g;
               }
            }

            this.ac = false;
         }
      }
   }

   public final int d(int var1, int var2) {
      int var9 = this.R;
      int var10 = this.S;
      int var11 = this.g;
      int var12 = this.h;
      int var13 = 0;
      if (var1 > 0 && this.P >= 0) {
         a(this.R, this.S, var1, this.P, this.Q, this.T);
         int var3 = G[0] - this.R;
         int var4 = G[1] - this.S;
         this.t = var3;
         this.u = var4;
         int var14 = this.t;
         int var15 = this.u;
         int var6 = 2;
         int var5;
         if ((var5 = Math.max(Math.abs(var3), Math.abs(var4)) >> 8) > 16) {
            var6 = 8;
         } else if (var5 > 32) {
            var6 = 16;
         } else if (var5 > 64) {
            var6 = 32;
         }

         var5 = Math.abs(var3 / var6);
         var6 = Math.abs(var4 / var6);
         if (var5 == 0) {
            var3 = 0;
         }

         if (var6 == 0) {
            var4 = 0;
         }

         if (var5 == 0 && var6 == 0) {
            return 0;
         } else {
            while (var3 != 0 || var4 != 0) {
               int var7 = var5;
               if (var3 < 0) {
                  var7 = -var5;
               }

               if (Math.abs(var3) < Math.abs(var7)) {
                  var7 = var3;
               }

               var3 -= var7;
               this.g += var7;
               this.R += var7;
               int var8 = var6;
               if (var4 < 0) {
                  var8 = -var6;
               }

               if (Math.abs(var4) < Math.abs(var8)) {
                  var8 = var4;
               }

               var4 -= var8;
               this.h += var8;
               this.S += var8;
               if (a(this.R, this.S, this.P, this.Q, this.T, (var2 & 1) != 0)) {
                  if (this.l != 196608 || !y.E() && !y.F()) {
                     this.U = a(this.P, this.Q, this.U, this.T);
                  }

                  if (this.U < 0) {
                     this.U = -this.U;
                  }

                  this.Q = (short)G[0];
                  if (this.l == 196608) {
                     if ((this.p & -2147483648) == 0) {
                        if ((r(this.P) & 15) == 1 && (f(this.P, this.Q) & 4096) == 0) {
                           y.i(2, this.q);
                        } else {
                           y.i(1, this.q);
                        }
                     }

                     y.H();
                     this.b(y.y(this.b()), 14);
                     super.c = G[0];
                  }

                  this.R = G[1];
                  this.S = G[2];
                  this.g = this.R;
                  this.h = this.S;
                  var1 = var1 - c(var9 - this.R, var10 - this.S) + this.V;
                  if ((this.v & 1024) != 0 && y.F == this) {
                     y.g = y.g + (this.g - var11);
                     y.h = y.h + (this.h - var12);
                  }

                  var13 = this.d(var1, var2);
                  this.z(2);
                  return var13;
               }

               if ((this.I & 3) != 0) {
                  this.r[3] = this.r[3] - 512;
                  this.v();
                  this.r[3] = this.r[3] + 512;
                  if (this.l == 196608) {
                     y.K();
                  }
               }

               if (var14 == this.t && var15 == this.u) {
                  if (this.l == 196608 && (this.p & -2147483648) == 0) {
                     if (y.J()) {
                        continue;
                     }
                  } else {
                     if (b(this.R, this.S, this.P, this.Q)) {
                        continue;
                     }

                     if ((var2 & 6) != 0) {
                        boolean var16 = this.T;
                        this.A(this.P);
                        this.g = this.R;
                        this.h = this.S;
                        if ((var2 & 4) != 0) {
                           this.T = var16;
                        }

                        var13 = var2;
                     } else {
                        this.z(1);
                     }
                  }
                  break;
               }

               this.g -= var7;
               this.R -= var7;
               this.h -= var8;
               this.S -= var8;
               this.U = 0;
               break;
            }

            if ((this.v & 1024) != 0 && y.F == this) {
               y.g = y.g + (this.g - var11);
               y.h = y.h + (this.h - var12);
            }

            return var13;
         }
      } else {
         return 0;
      }
   }

   public final void a(int var1, boolean var2) {
      if (this.P < 0) {
         this.t = var1;
         if (var2 && (super.c & 1) != 0 || !var2 && (super.c & 1) == 0) {
            this.t = -var1;
            return;
         }
      } else {
         this.U = var1;
      }
   }

   public final int x() {
      if (this.P < 0) {
         return this.t;
      } else {
         return this.T ? this.U : -this.U;
      }
   }

   private void z(int var1) {
      if (var1 == 1) {
         this.P = -1;
      }
   }

   public final boolean a(int var1, int var2, int var3, int var4, boolean var5) {
      if (var3 == 0 && var4 == 0) {
         g(var1, 0);
         boolean var8 = L < M;
         g(var1, var2);
         boolean var9 = var8 == L < M;
         if (!var5) {
            var9 = !var9;
         }

         return var9;
      } else {
         g(var1, var2);
         int var6 = L;
         var5 = N;
         a(var6, var5, 2048, var1, var2, true);
         int var7 = G[0] - var6;
         var1 = G[1] - var5;
         G[0] = 0;
         if (var7 == 0 && var1 == 0) {
            return true;
         } else {
            if (var7 != 0) {
               G[0] = var3 * 2048 / var7;
            } else {
               G[0] = var4 * 2048 / var1;
            }

            G[0] = Math.abs(G[0]);
            if (var3 > 0) {
               return var7 > 0;
            } else if (var3 < 0) {
               return var7 < 0;
            } else if (var4 > 0) {
               return var1 > 0;
            } else {
               return var4 < 0 ? var1 < 0 : true;
            }
         }
      }
   }

   public static void c(int var0, int var1, int var2) {
      int var6;
      int var7;
      label33: {
         g(var1, var2);
         int var3 = Math.abs(L - M);
         int var4 = Math.abs(N - O);
         var7 = c(var3, var4);
         var6 = var0 * var4 / var7;
         var7 = var0 * var3 / var7;
         if (var3 != 0 && var4 != 0) {
            switch (e(var1, var2)) {
               case 1:
                  break;
               case 2:
                  var6 = -var6;
                  break;
               case 3:
                  var6 = -var6;
               case 4:
               default:
                  break label33;
            }
         } else {
            if (var3 == 0) {
               var6 = var0;
            } else {
               var7 = var0;
            }

            if ((f(var1, var2) & 32768) != 0) {
               break label33;
            }

            var6 = -var6;
         }

         var7 = -var7;
      }

      G[0] = var6;
      G[1] = var7;
   }

   private static void a(int var0, int var1, int var2, int var3, int var4, boolean var5) {
      g(var3, var4);
      if (L == M) {
         var0 = L;
         var2 = var2;
         if (N > O) {
            if (var5) {
               var2 = -var2;
            }
         } else if (!var5) {
            var2 = -var2;
         }

         var1 += var2;
      } else if (N == O) {
         int var7 = var2;
         if (L < M) {
            if (!var5) {
               var7 = -var2;
            }
         } else if (var5) {
            var7 = -var2;
         }

         var0 += var7;
         var1 = N;
      } else {
         int var6 = i(var3, var4);
         int var12 = Math.abs(var2 * (L - M) / var6);
         var2 = Math.abs(var2 * (N - O) / var6);
         switch (e(var3, var4)) {
            case 1:
            case 3:
               if (L < M) {
                  if (!var5) {
                     var12 = -var12;
                     var2 = -var2;
                  }
               } else if (var5) {
                  var12 = -var12;
                  var2 = -var2;
               }
               break;
            case 2:
            case 4:
               if (L < M) {
                  if (var5) {
                     var2 = -var2;
                  } else {
                     var12 = -var12;
                  }
               } else if (!var5) {
                  var2 = -var2;
               } else {
                  var12 = -var12;
               }
         }

         var0 += var12;
         var1 += var2;
      }

      G[0] = var0;
      G[1] = var1;
   }

   public static int e(int var0, int var1) {
      g(var0, var1);
      int var2 = L;
      int var3 = N;
      int var4 = M;
      int var5 = O;
      if (var2 > var4) {
         int var6 = var2;
         var2 = var4;
         var4 = var6;
         var6 = var3;
         var3 = var5;
         var5 = var6;
      }

      if ((var2 - var4 >> 8) * (var3 - var5 >> 8) < 0) {
         return (f(var0, var1) & 32768) != 0 ? 4 : 2;
      } else {
         return (f(var0, var1) & 32768) != 0 ? 3 : 1;
      }
   }

   public static int r(int var0) {
      return var0 < 0 ? 0 : J[var0][0];
   }

   public static int s(int var0) {
      if (var0 < 0) {
      }

      return J[var0][1];
   }

   public static int f(int var0, int var1) {
      return (r(var0) & 32768) == 0 ? 0 : J[var0][var1 + 6 + 3 * J[var0][1] + 2];
   }

   private static int i(int var0, int var1) {
      return J[var0][var1 + 6 + 2 * J[var0][1] + 2];
   }

   public static boolean a(int var0, int var1, int var2, int var3, boolean var4, boolean var5) {
      if (b(var0, var1, var2, var3)) {
         return false;
      } else {
         if (var4) {
            var3++;
         } else {
            var3--;
         }

         if (var3 < 0 || var3 >= s(var2)) {
            if (!var5) {
               return false;
            }

            if (var3 < 0) {
               var3 = s(var2) - 1;
            } else {
               var3 = 0;
            }
         }

         g(var2, var3);
         G[0] = var3;
         if (var4) {
            G[1] = L;
            G[2] = N;
         } else {
            G[1] = M;
            G[2] = O;
         }

         return true;
      }
   }

   public static void g(int var0, int var1) {
      if (var0 >= 0 && var1 >= 0) {
         var1 += var1 + 6;
         int[] var2;
         L = (var2 = J[var0])[var1];
         N = var2[var1 + 1];
         M = var2[var1 + 2];
         O = var2[var1 + 3];
      }
   }

   public static boolean b(int var0, int var1, int var2, int var3, int var4, int var5) {
      g(var2, var3);
      if (c(var0, L, M, 32768) && c(var1, N, O, 32768)) {
         var2 = var0 + var4;
         var3 = var1 + var5;
         var0 = var0 + 128 >> 8;
         var1 = var1 + 128 >> 8;
         var2 = var2 + 128 >> 8;
         var3 = var3 + 128 >> 8;
         L = L + 128 >> 8;
         N = N + 128 >> 8;
         M = M + 128 >> 8;
         O = O + 128 >> 8;
         if (Math.abs(N - O) <= 1 && Math.abs((var1 + var3) / 2 - N) <= 1) {
            G[0] = var2 << 8;
            G[1] = N << 8;
            return d(var2, L, M);
         } else {
            int var11 = O;
            int var10 = M;
            int var9 = N;
            int var8 = L;
            long var16 = var0 - var2;
            long var18 = var1 - var3;
            long var20 = var8 - var10;
            long var22 = var9 - var11;
            long var24 = var2 * var1 - var0 * var3;
            long var26 = var10 * var9 - var8 * var11;
            var16 <<= 8;
            var18 <<= 8;
            var20 <<= 8;
            var22 <<= 8;
            var24 <<= 8;
            var26 <<= 8;
            boolean var10000;
            if (var16 == 0L && var20 == 0L) {
               var10000 = false;
            } else if (var16 == 0L && var22 == 0L && d(var0, var8, var10) && d(var9, var1, var3)) {
               G[0] = var0;
               G[1] = var9;
               var10000 = true;
            } else if (var18 == 0L && var20 == 0L && d(var8, var0, var2) && d(var1, var9, var11)) {
               G[0] = var8;
               G[1] = var1;
               var10000 = true;
            } else {
               long var32 = var20 * var18 - var16 * var22;
               if (var20 * var18 == var16 * var22) {
                  var10000 = false;
               } else {
                  long var28;
                  long var30;
                  label87: {
                     var28 = var20 * var24 - var16 * var26;
                     var24 *= var32;
                     var26 *= var32;
                     if (var22 != 0L || var20 == 0L) {
                        if (var18 == 0L && var16 != 0L) {
                           var30 = (var18 * var28 - var24) / (var16 * var32);
                           break label87;
                        }

                        if (var16 != 0L) {
                           var30 = (var18 * var28 - var24) / (var16 * var32);
                           break label87;
                        }
                     }

                     var30 = (var22 * var28 - var26) / (var20 * var32);
                  }

                  G[0] = (int)(var28 / var32);
                  G[1] = (int)var30;
                  var10000 = true;
               }
            }

            if (var10000) {
               G[0] = G[0] << 8;
               G[1] = G[1] << 8;
               return a(G[0] >> 8, G[1] >> 8, var0, var1, var2, var3) && a(G[0] >> 8, G[1] >> 8, L, N, M, O);
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   public static boolean b(int var0, int var1, int var2, int var3) {
      var3 += var3 + 6;
      int var4 = J[var2][var3];
      int var5 = J[var2][var3 + 1];
      int var6 = J[var2][var3 + 2];
      var2 = J[var2][var3 + 3];
      return (Math.abs(var4 - var6) < 512 || d(var0, var4, var6)) && (Math.abs(var5 - var2) < 512 || d(var1, var5, var2));
   }

   public static int a(int var0, int var1, int var2, boolean var3) {
      g(var0, var1);
      int var4;
      int var5;
      int var6;
      int var7;
      if (var3) {
         var4 = L >> 8;
         var6 = M >> 8;
         var5 = N >> 8;
         var7 = O >> 8;
      } else {
         var4 = M >> 8;
         var6 = L >> 8;
         var5 = O >> 8;
         var7 = N >> 8;
      }

      int var11 = i(var0, var1) >> 8;
      if (var3) {
         var1++;
      } else {
         var1--;
      }

      if (var1 >= 0 && var1 < s(var0)) {
         g(var0, var1);
         int var8;
         int var9;
         int var10;
         if (var3) {
            var3 = L >> 8;
            var9 = M >> 8;
            var8 = N >> 8;
            var10 = O >> 8;
         } else {
            var3 = M >> 8;
            var9 = L >> 8;
            var8 = O >> 8;
            var10 = N >> 8;
         }

         int var12 = i(var0, var1) >> 8;
         var6 -= var4;
         var7 -= var5;
         var3 -= var4;
         var9 -= var4;
         var8 -= var5;
         var10 -= var5;
         var7 = -var7;
         var8 = -var8;
         var10 = -var10;
         if (var6 < 0) {
            var6 = -var6;
            var3 = -var3;
            var9 = -var9;
         }

         if (var7 < 0) {
            var7 = -var7;
            var8 = -var8;
            var10 = -var10;
         }

         byte var20 = 1;
         if (var9 < var3) {
            var20 = -1;
         }

         var0 = Math.abs(var6);
         var4 = Math.abs(var7);
         var1 = Math.abs(var9 - var3);
         var3 = Math.abs(var10 - var8);
         return Math.abs(var2 * var0 * var1 / (var11 * var12) + var20 * var2 * var4 * var3 / (var11 * var12));
      } else {
         return var2;
      }
   }

   private void A(int var1) {
      int var2 = s(var1);
      this.P = (short)var1;
      g(var1, 0);
      int var3 = c(this.g - L >> 8, this.h - N >> 8);
      this.Q = 0;
      this.T = true;
      this.R = L;
      this.S = N;
      g(var1, var2 - 1);
      var1 = c(this.g - M >> 8, this.h - O >> 8);
      if (var3 > var1) {
         this.Q = (short)(var2 - 1);
         this.T = false;
         this.R = M;
         this.S = O;
      }
   }

   public final boolean h(int var1, int var2) {
      boolean var3 = this.T;
      short var8 = 0;
      var8 = (boolean)1;
      var8 = 512;
      int var4 = this.h;
      var2 = this.g;
      if (var1 >= 0 && var2 >= 0) {
         G[0] = var2;
         G[1] = var2;
         G[2] = var4;
         if (!b(var2, var4, var1, var2)) {
            boolean var12 = false;
         } else {
            a(var2, var4, 512, var1, var2, var3);
            G[2] = G[1];
            G[1] = G[0];
            G[0] = this.Q;
            if (!b(G[1], G[2], var1, G[0]) && !a(G[1], G[2], var1, var2, var3, false)) {
               this.A(var1);
               G[0] = this.Q;
               G[1] = this.R;
               G[2] = this.S;
               boolean var14 = false;
            } else {
               boolean var13 = true;
            }
         }
      } else {
         boolean var10000 = false;
      }

      if (G[2] < this.h) {
         var3 = !var3;
      }

      return var3;
   }

   private void H() {
      switch (this.p) {
         case 0:
            this.b(this.s[1], 0);
            this.p = 2;
            return;
         case 2:
            if (ClassF.o(ClassF.B)) {
               this.Y++;
            }

            if (a(this, y)) {
               y.a(this, 3);
               return;
            } else if (ClassF.o(ClassF.B) && this.Y > 25) {
               this.Y = 0;
               ClassF.b(this);
            }
      }
   }

   private void I() {
      switch (this.p) {
         case 0:
            this.b(this.s[1], 0);
            this.p = 1;
            this.v |= 262144;
            return;
         case 1:
            y.b(G);
            this.y(4);
            if (a(G, 0, G, 4) && (ag() || this.S())) {
               this.a(y, 0);
               return;
            }

            if (A != null && a(this, A)) {
               this.a(A, 0);
               return;
            }

            if (this.ad && this.b() == this.s[1] + 1) {
               this.p = 3;
               this.b(6, 0);
               if (A != null) {
                  ClassF.b(this);
                  return;
               }
            }
         case 2:
         default:
            break;
         case 3:
            if (!a(this.g, this.h, ClassF.A)) {
               this.p = 0;
            }
      }
   }

   private void J() {
      switch (this.p) {
         case 0:
            this.b(this.s[1], 0);
            this.p = 1;
            return;
         case 1:
            switch (this.s[1]) {
               case 0:
                  if (A.p != 32) {
                     return;
                  }

                  this.p = 2;
                  A.u = -3072;
                  if (A.g >= this.g - 3840 && A.g <= this.g + 3840) {
                     A.t = 0;
                  } else {
                     A.t = (this.g - A.g) * A.u / (this.h - A.h);
                  }

                  A.v &= -386;
                  return;
               case 1:
                  if (a(this, y) && this.b() == 1 && A.p == 25) {
                     A.p = 32;
                     this.b(2, 128);
                     this.p = 2;
                     A.b(10, 0);
                  }

                  return;
               default:
                  return;
            }
         case 2:
            switch (this.s[1]) {
               case 0:
                  if (A.p == 32 && a(this, A) && A.u != 0) {
                     A.t = 0;
                     A.u = 0;
                     ClassF.b(ClassF.y);
                     A.b(12, 128);
                  }

                  if (A.p == 33) {
                     this.p = 1;
                  }

                  if (A.p == 32 && B.b() != 56) {
                     if (B.g < this.g - 2560) {
                        B.g += 1280;
                     }

                     if (B.g > this.g + 2560) {
                        B.g -= 1280;
                        return;
                     }
                  }
                  break;
               case 1:
                  if (A.p == 33) {
                     this.p = 1;
                     this.b(1, 0);
                  }
            }
         case 3:
      }
   }

   private void K() {
      switch (this.p) {
         case 1:
            this.b(3, 0);
            this.u = 0;
            this.t = 2560;
            this.s[2] = 0;
            this.h = ClassF.y.r[1] + 11520;
            return;
         case 2:
            this.b(3, 0);
            this.s[7] = (ClassF.y.r[0] + ClassF.y.r[2]) / 2;
            this.s[8] = ClassF.y.r[1] + 11520;
            this.h = ClassF.y.r[1] + 11520;
            return;
         case 6:
            this.b(31, 0);
            this.s[9] = 0;
            this.s[11] = 0;
            this.h = ClassF.y.r[1] + 11520;
            this.t = 0;
            this.u = 0;
            return;
         case 7:
            this.b(7, 128);
            this.s[9] = 0;
            return;
         case 27:
            if (this.s[25] == 0) {
               X = 0;
               if (this.s[1] == 5) {
                  this.p = 14;
                  this.t = -2560;
                  if ((super.c & 1) == 0) {
                     super.c ^= 1;
                  }

                  ClassF.b(ClassF.y);
                  this.s[25] = 1;
                  this.s[23] = 0;
                  X = 10;
                  return;
               }
            }

            this.s[23]++;
            this.p = 13;
            int var1;
            switch (var1 = aj[this.s[23] % aj.length]) {
               case 0:
                  this.s[10] = 1;
                  return;
               case 1:
                  this.s[10] = 6;
                  return;
               case 2:
                  if (this.s[25] == 0) {
                     this.s[10] = 1;
                     return;
                  } else if (this.s[25] == 1) {
                     this.s[10] = 35;
                  }
            }
         default:
            return;
         case 35:
            this.b(3, 0);
            this.u = 0;
            this.t = 2560;
      }
   }

   private static int b(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      var4 += var6;
      var5 += var7;
      if (var4 > Math.max(var0, var2)) {
         return 0;
      } else if (var4 < Math.min(var0, var2)) {
         return 0;
      } else if (var5 > Math.max(var1, var3)) {
         return 0;
      } else if (var5 < Math.min(var1, var3)) {
         return 0;
      } else {
         if (var0 - var2 == 0) {
            if (var2 < var4 || var2 > var4) {
               return 0;
            }

            var0 = var2;
            var1 = var5;
            var2 = var2;
            var3 = var5;
         } else if ((var7 = ClassD.c(var1 - var3, var0 - var2)) == 0) {
            if (var3 < var5 || var3 > var5) {
               return 0;
            }

            var0 = var4;
            var1 = var3;
            var2 = var4;
            var3 = var3;
         } else {
            int var9 = -ClassD.b(var7, var2) + var3;
            var0 = var4;
            if ((var1 = ClassD.b(var7, var4) + var9) < var5 || var1 > var5) {
               var1 = var1 < var5 ? var5 : var5;
               if ((var0 = ClassD.c(var9 - var1, -var7)) < var4 || var0 > var4) {
                  return 0;
               }
            }

            var2 = var4;
            if ((var3 = ClassD.b(var7, var4) + var9) < var5 || var3 > var5) {
               var3 = var3 < var5 ? var5 : var5;
               if ((var2 = ClassD.c(var9 - var3, -var7)) < var4 || var2 > var4) {
                  return 0;
               }
            }
         }

         al[0][0] = var0;
         al[0][1] = var1;
         al[1][0] = var2;
         al[1][1] = var3;
         return var0 == var2 && var1 == var3 ? 1 : 2;
      }
   }

   private void L() {
      switch (this.p) {
         case 1:
            int var3 = this.s[1] > 1 ? 30 : 48;
            this.b(var3, 0);
            this.u = 0;
            this.t = 0;
            this.s[2] = 0;
            this.h = 35840;
            this.g = (this.s[21] + this.s[22]) / 2;
            B.p = 1;
            B.s[1] = -1;
            this.s[23] = 1;
            return;
         case 2:
            this.s[23] = 1;
            return;
         case 19:
            this.b(23, 0);
            this.t = 1024;
            this.h = 47513;
            this.u = 0;
            B.g = 38400;
            B.h = 34816;
            B.s[1] = 2;
            B.b(15, 0);
            B.t = 2560;
            B.u = 0;
            return;
         case 20:
            this.s[23] = 2;
            int var2 = this.s[1] > 1 ? 7 : 45;
            this.b(var2, 128);
            this.h = 35840;
            this.g = (this.s[21] + this.s[22]) / 2;
            break;
         case 27:
            if (this.s[25] == 0 && this.s[1] == 1) {
               this.p = 28;
               this.s[24] = ClassF.s << 8;
               ClassF.b(ClassF.y);
               this.b(3, 0);
               B.p = 1;
               B.s[1] = -1;
               if (C != null) {
                  for (int var1 = 0; var1 < 2; var1++) {
                     C[var1].p = 2;
                     ClassF.b(C[var1]);
                  }

                  C = null;
               }

               this.v &= -386;
               this.s[25] = 1;
               this.s[26] = 0;
               return;
            }

            if (this.s[23] == 1) {
               this.p = 13;
               this.s[10] = 20;
            } else if (this.s[23] == 2) {
               this.p = 13;
               this.s[10] = 1;
            }

            if ((super.c & 1) != 0) {
               super.c ^= 1;
               return;
            }
      }
   }

   private void M() {
      int var1 = this.s[1] > 1 ? 7 : 45;
      int var2 = this.s[1] > 1 ? 8 : 46;
      switch (this.p) {
         case 20:
            this.g = (this.s[21] + this.s[22]) / 2;
            if (this.b() == var1 && this.ad) {
               this.p = 21;
               this.s[7] = this.g >> 8;
               this.s[8] = 107;
               return;
            }
            break;
         case 21:
            this.g = (this.s[21] + this.s[22]) / 2;
            if (this.b() != var2) {
               this.s[7] = this.s[7] - 12;
               if (this.s[7] < (ClassF.z[0] >> 8) - 30) {
                  this.b(var2, 128);
               }
            }

            if (this.b() == var2 && this.ad) {
               this.p = 22;
               if (this.s[25] == 0) {
                  this.s[7] = (this.g >> 8) - 27;
               } else {
                  this.s[7] = (this.g >> 8) + 27;
               }

               this.s[8] = 116;
               return;
            }
            break;
         case 22:
            this.g = (this.s[21] + this.s[22]) / 2;
            if (this.s[25] == 0) {
               this.s[7] = this.s[7] - 12;
            } else {
               this.s[7] = this.s[7] + 12;
            }

            if (this.s[7] >= (ClassF.z[0] >> 8) - 30 && this.s[7] <= (ClassF.z[2] >> 8) + 30) {
               break;
            }

            this.p = 23;
            this.b(10, 0);
            this.g = ClassF.z[0] - 7680;
            this.h = this.s[1] > 1 ? 29696 : 25600;
            this.t = 3481;
            this.s[9] = 0;
            this.u = 0;
            B.s[1] = 3;
            var1 = this.s[1] > 3 ? 15 : 37;
            if (this.s[1] <= 1) {
               var1 = 38;
            }

            B.b(var1, 0);
            B.g = ClassF.z[0] - 30720;
            int var10001 = this.s[1];
            boolean var10002 = true;
            B.h = 30720;
            B.t = 1280;
            B.u = 0;
            return;
         case 23:
            if (this.s[9] < 40) {
               this.h = this.h + this.u;
               this.g = this.g + this.t;
               if (this.g >= 753920) {
                  this.g = 753920;
               }

               var1 = y.g - this.g;
               var2 = y.h - this.h;
               if (var1 > 0 && (super.c & 1) != 0 || var1 < 0 && (super.c & 1) == 0) {
                  super.c ^= 1;
               }

               this.t = var1 * 3481 / c(var1, var2);
               this.s[9]++;
               return;
            }

            this.b(36, 128);
            if (this.b() == 36 && this.ad) {
               this.s[9] = 0;
               this.p = 24;
               this.t = 0;
               this.u = 3481;
               this.v |= 385;
               return;
            }
            break;
         case 24:
            this.h = this.h + this.u;
            this.g = this.g + this.t;
            if (a(this, y)) {
               y.a(this, 0);
            }

            this.v();
            if (this.u()) {
               this.p = 25;
               this.b(11, 128);
               this.t = 0;
               this.u = 0;
               ClassF.a(3, 3, 3);
               ClassF.a(1, -1, false);
               if (this.s[1] > 1) {
                  if (B.g < this.g - 17920) {
                     B.t = (this.g - 17920 - B.g << 9) / (this.s[1] > 1 ? 29696 : 25600 - B.h);
                     return;
                  }

                  if (B.g > this.g + 17920) {
                     B.t = (B.g - (this.g + 17920) << 9) / (this.s[1] > 1 ? 29696 : 25600 - B.h);
                     return;
                  }

                  B.t = 0;
                  return;
               }
            }
            break;
         case 25:
            if (this.b() == 11 && this.ad) {
               C = new ClassE[2];

               for (int var7 = 0; var7 < 2; var7++) {
                  short[] var11;
                  (var11 = new short[2])[0] = (short)(var7 + 13);
                  var11[1] = (short)var7;
                  int var3 = A.g;
                  ClassE var12;
                  (var12 = a(59, 30, var3 >> 8, 225, var11)).m();
                  var12.c |= 8388608;
                  var12.c |= 1073741824;
                  C[var7] = var12;
               }

               this.b(12, 128);
            }

            if (this.b() == 12 && this.ad) {
               this.p = 26;
               this.b(10, 0);
               this.t = 0;
               this.u = -2048;
               var1 = this.s[1] > 3 ? 15 : 37;
               if (this.s[1] <= 1) {
                  var1 = 38;
               }

               B.b(var1, 0);
               B.t = 2560;
               B.u = 0;
               this.v &= -386;
               y.F = null;
               return;
            }
            break;
         case 26:
            if (this.s[1] != 1 || this.s[25] != 0) {
               this.g = this.g + this.t;
               this.h = this.h + this.u;
            }

            B.g = B.g + B.t;
            B.h = B.h + B.u;
            if (this.h <= 12800) {
               this.t = 2560;
               this.u = 0;
            }

            boolean var5 = false;
            if (this.s[1] == 1 && this.s[25] == 0) {
               var5 = a(B, ClassF.z);
            } else {
               var5 = a(this, ClassF.z);
            }

            if (!var5) {
               this.p = 13;
               this.s[10] = 27;
               this.b(35, 0);
               this.h = 37376;
               this.g = (this.s[21] + this.s[22]) / 2;
               if ((super.c & 1) != 0) {
                  super.c ^= 1;
                  return;
               }
            }
         case 27:
         case 28:
         case 29:
         case 30:
         case 31:
         default:
            break;
         case 32:
            this.g = this.g + this.t;
            this.h = this.h + this.u;
            if (a(this, B) && B.b() == 38) {
               B.b(56, 128);
               a(1073741824, 7, 5, this.g >> 8, this.h >> 8, this.k + 1, 0);
            }

            if (B.b() == 56) {
               ClassE var4 = B;
               if (B.ad) {
                  B.b(50, 0);
               }
            }

            if (this.u == 0) {
               if (this.b() == 12 && this.ad) {
                  this.p = 33;
                  this.b(10, 0);
                  this.u = 2048;
                  this.t = 0;
                  B.b(38, 0);
                  B.u = 0;
                  B.t = 2560;
                  return;
               }

               if (a(this, y) && y.b() == 6) {
                  this.b(36, 128);
                  a(1073741824, 7, 5, this.g >> 8, this.h >> 8, this.k + 1, 0);
               }

               if (this.b() == 36 && this.ad) {
                  this.p = 34;
                  this.b(10, 0);
                  this.t = 0;
                  this.u = 0;
                  return;
               }
            }
            break;
         case 33:
            this.g = this.g + this.t;
            this.h = this.h + this.u;
            B.g = B.g + B.t;
            B.h = B.h + B.u;
            if (this.h >= 12800) {
               this.t = 2560;
               this.u = 0;
            }

            if (!a(this, ClassF.z)) {
               this.p = 13;
               this.s[10] = 27;
               this.b(35, 0);
               this.h = 37376;
               this.g = (this.s[21] + this.s[22]) / 2;
               if ((super.c & 1) != 0) {
                  super.c ^= 1;
                  return;
               }
            }
            break;
         case 34:
            this.g = this.g + this.t;
            this.h = this.h + this.u;
            this.u += 1024;
            if (a(this, B)) {
               B.p = 5;
               B.b(57, 128);
               a(49, 21, 0, B.g >> 8, B.h >> 8, 30, 0);
            }

            this.v();
            if (this.u()) {
               this.t = 0;
               this.u = 0;
            }
      }
   }

   private void N() {
      if (a(this, y)) {
         y.a(this, 0);
      }

      switch (this.p) {
         case 1:
            if (this.s[1] != -1) {
               this.p = 2;
               return;
            }

            this.p = 4;
            return;
         case 2:
            if (A.p == 4) {
               this.p = 4;
               return;
            }
            break;
         case 4:
            this.b(this.s[0], 0);
            super.c &= -8388609;
            this.t = 0;
            this.u = 3481;
            this.p = 8;
            ClassF.a(1, -1, false);
            return;
         case 8:
            this.h = this.h + this.u;
            this.g = this.g + this.t;
            if (this.s[1] != -1) {
               if (this.h >= ae[3 * this.s[1] + 1]) {
                  this.p = 16;
                  this.b(24, 128);
                  this.h = ae[3 * this.s[1] + 1];
                  a(49, 21, 0, this.g >> 8, this.h >> 8, 30, 0);
                  return;
               }
            } else {
               this.v();
               if (this.u()) {
                  this.p = 16;
                  this.b(24, 128);
                  this.t = 0;
                  this.u = 0;
                  a(49, 21, 0, this.g >> 8, this.h >> 8, 30, 0);
                  return;
               }
            }
            break;
         case 16:
            if (this.b() == 24 && this.ad) {
               this.p = 32;
               if (this.s[1] == -1) {
                  short[] var3;
                  (var3 = new short[3])[0] = 0;
                  var3[1] = 3;
                  var3[2] = 0;
                  return;
               }
            }
            break;
         case 32:
            if (this.s[1] == -1) {
               ClassF.b(this);
               return;
            }

            this.p = 64;
            super.c |= 8388608;
            this.g = 0;
            this.h = 0;
            boolean var2 = true;

            for (int var1 = 0; var1 < 3; var1++) {
               if (C[var1].p != 64) {
                  var2 = false;
                  break;
               }
            }

            if (var2) {
               A.p = 5;

               for (int var4 = 0; var4 < 3; var4++) {
                  ClassF.b(C[var4]);
               }

               C = null;
            }
      }
   }

   private static void O() {
      C = new ClassE[3];

      for (int var0 = 0; var0 < 3; var0++) {
         short[] var1;
         (var1 = new short[2])[0] = 18;
         var1[1] = (short)var0;
         int var2 = ae[var0 * 3];
         ClassE var3;
         (var3 = a(58, 30, var2 >> 8, -10, var1)).I = 4;
         var3.m();
         var3.c |= 1073741824;
         C[var0] = var3;
      }
   }

   private void P() {
      switch (this.p) {
         case 1:
            this.p = 2;
            return;
         case 2:
            if (A.p == 25) {
               this.p = 4;
               return;
            }
            break;
         case 4:
            this.b(this.s[0], 0);
            super.c &= -8388609;
            this.t = 3072 * (this.s[1] == 0 ? 1 : -1);
            this.u = 0;
            this.p = 8;
            return;
         case 8:
            this.h = this.h + this.u;
            this.g = this.g + this.t;
            if (a(this, y)) {
               y.a(this, 0);
            }

            if (this.Y++ > 15) {
               this.p = 32;
               return;
            }

            if (ClassF.y == null) {
               return;
            }

            if (!a(this, ClassF.y.r)) {
               this.p = 32;
               return;
            }
            break;
         case 32:
            this.p = 64;
            super.c |= 8388608;
            this.t = 0;
            this.u = 0;
            this.Y = 0;
            ClassF.b(this);
      }
   }

   private void Q() {
      switch (this.p) {
         case 0:
            this.p = 1;
            return;
         case 1:
            if (this.s[1] == -1) {
               super.c |= 8388608;
               return;
            }

            super.c &= -8388609;
            this.p = this.s[1];
            this.s[1] = -1;
            return;
         case 2:
            this.g = A.g;
            return;
         case 3:
            switch (A.p) {
               case 23:
                  this.g = this.g + this.t;
                  if (this.g < A.g - 12800) {
                     this.t = 1280;
                  } else if (this.g > A.g + 12800) {
                     this.t += -1280;
                  } else {
                     this.t = (A.g - this.g) * 1280 / 12800;
                  }
               case 24:
                  break;
               case 25:
                  if (A.s[25] == 0) {
                     if (this.h < 29696) {
                        this.h += 512;
                        this.g = this.g + this.t;
                     } else {
                        this.h = 29696;
                        if (this.b() == 15 || this.b() == 37) {
                           this.b(49, 0);
                        }

                        this.u = 0;
                        this.t = 0;
                     }

                     int var1 = A.s[1] > 3 ? 15 : 37;
                     if (a(this, y) && (this.b() == var1 || this.b() == 49)) {
                        A.a(y, 0);
                        a(1073741824, 7, 5, this.g >> 8, (this.h >> 8) + 4, this.k + 1, 0);
                     }

                     if ((this.b() == 19 || this.b() == 39) && this.ad) {
                        this.b(var1, 0);
                        A.b(10, 0);
                        A.p = 26;
                        A.v &= -386;
                        y.F = null;
                        this.t = 2560;
                        this.u = 0;
                        A.t = 0;
                        A.u = -2048;
                        this.p = 4;
                        break;
                     }
                  } else if (a(this, y)) {
                     if (y.g + y.r[0] < this.g + this.r[0] || y.g + y.r[2] > this.g + this.r[2]) {
                        y.t = -y.t;
                        if (y.g + y.r[0] < this.g + this.r[0]) {
                           y.g = this.g + this.r[0] - y.r[2];
                        }

                        if (y.g + y.r[2] > this.g + this.r[2]) {
                           y.g = this.g + this.r[2] - y.r[0];
                           break;
                        }
                     } else {
                        y.u = -y.u;
                        y.h = this.h + this.r[3] - y.r[1];
                     }

                     return;
                  }

                  return;
               default:
                  return;
            }
         case 4:
         default:
            break;
         case 5:
            if (this.b() == 57 && this.ad) {
               A.p = 12;
            }
      }
   }

   public final void y() {
      if (B == null) {
         short[] var1;
         (var1 = new short[2])[0] = 15;
         var1[1] = -1;
         ClassE var2;
         (var2 = a(60, 30, 0, 0, var1)).m();
         var2.c |= 8388608;
         var2.c |= 1073741824;
         this.k = 19;
         B = var2;
      }
   }

   private static boolean R() {
      if (y.D()) {
         if (y.U >= 5824) {
            return true;
         }
      } else if (Math.abs(y.t) > 5824) {
         return true;
      }

      return false;
   }

   private boolean S() {
      return y.b() == 226
         || y.b() == 227
         || y.b() == 228
         || y.b() == 230
         || y.b() == 231
         || y.b() == 232
         || y.b() == 233
         || y.p == 10 && y.q == 1
         || this.l == 65542 && this.p == 512;
   }

   private void T() {
      boolean var1;
      int var2;
      label278: {
         var1 = (super.c & 1) == 0;
         var2 = this.g;
         if (y.p == 10 && y.q == 1) {
            ClassG var4 = y;
            if ((y.c & 1) != 0 && this.g < var4.g || (var4.c & 1) == 0 && this.g > var4.g) {
               boolean var10000;
               label262: {
                  y.b(G);
                  this.y(4);
                  boolean var5 = (y.c & 1) == 0;
                  if ((this.v & 262144) != 0) {
                     if (ClassD.d(this.h - y.h) > 12288) {
                        var10000 = false;
                        break label262;
                     }

                     if (var5) {
                        if (this.g < y.g) {
                           var10000 = false;
                           break label262;
                        }
                     } else if (this.g > y.g) {
                        var10000 = false;
                        break label262;
                     }

                     if (c(y.g - this.g, y.h - this.h) > 16384) {
                        var10000 = false;
                        break label262;
                     }
                  }

                  var10000 = true;
               }

               if (var10000) {
                  this.a(y, 2);
                  var10000 = true;
                  break label278;
               }
            }
         }

         boolean var9 = false;
      }

      if (!this.S() && a(this, y) && this.p != 16 && this.p != 32 && this.p != 256) {
         if ((R() || y.b() == 6 || y.b() == 181 || y.b() == 182 || ag()) && this.b() != 72) {
            this.a(y, 0);
         } else if (y.b() != 180) {
            y.a(this, 0);
         }
      }

      switch (this.p) {
         case 1:
            this.b(this.s[8], 6);
            this.v |= 262144;
            if (var1) {
               this.t = 512;
            } else {
               this.t = -512;
            }

            if (a(y, this.s)
               && (y.g - var2 < 0 && !var1 || y.g - var2 > 0 && var1)
               && Math.abs(y.g - var2) <= 20480
               && y.s[17] <= 0
               && this.g < this.s[2]
               && this.g > this.s[0]) {
               this.b(this.s[10], 0);
               this.p = 4;
               return;
            }

            if (((var2 = var2 + this.t) <= this.s[5] || !var1) && (var2 >= this.s[4] || var1)) {
               this.g = this.g + this.t;
               return;
            }

            this.b(this.s[9], 0);
            this.p = 2;
            return;
         case 2:
            if (this.o() < this.d() - 1) {
               return;
            }

            if (var1) {
               this.t = -512;
               this.c(true);
            } else {
               this.t = 512;
               this.c(false);
            }

            if (this.h != this.s[7]) {
               this.t = this.s[6] - this.g >> 4;
               this.u = this.s[7] - this.h >> 4;
               this.b(this.s[8], 6);
               this.p = 64;
               return;
            }

            this.p = 1;
            return;
         case 4:
            if (this.o() < this.d() - 1) {
               return;
            }

            this.b(this.s[11], 134);
            this.p = 8;
            this.s[6] = this.g;
            return;
         case 8:
            if (Math.abs(this.g - this.s[6]) < 20480 && this.b() != 72 || !this.ad && this.b() == 72) {
               if (var1) {
                  this.t = 1536;
               } else {
                  this.t = -1536;
               }

               if ((var2 = var2 + this.t) <= this.s[2] && var2 >= this.s[0]) {
                  this.g = this.g + this.t;
                  return;
               }

               this.t = 0;
               this.p = 1;
               return;
            }

            this.p = 1;
            return;
         case 16:
            this.g = this.g + this.t;
            this.h = this.h - this.u;
            if (this.ad) {
               ClassF.D++;
               this.b(this.s[13], 0);
               this.p = 32;
               return;
            }
            break;
         case 32:
            if (this.o() == this.d() - 1) {
               if (this.s[21] > 0) {
                  ClassF.k(0);
                  ClassF.l(0);
                  ClassF.o();
               }

               ClassF.b(this);
               return;
            }
            break;
         case 64:
            if (ClassD.d(this.h - this.s[7]) <= ClassD.d(this.u)) {
               this.g = this.s[6];
               this.h = this.s[7];
               this.p = 1;
               return;
            }

            this.g = this.g + this.t;
            this.h = this.h + this.u;
            return;
         case 128:
            if (this.ad) {
               this.b(this.s[9], 0);
               this.p = 2;
               return;
            }
            break;
         case 256:
            if (this.s[15] != 10 && this.s[15] != 8) {
               this.g = this.g + this.t;
               this.h = this.h - this.u;
            }

            if (this.ad) {
               if (this.s[15] != 10 && this.s[15] != 8) {
                  this.v |= 262144;
                  if (this.s[18] < 1) {
                     this.b(this.s[13], 0);
                     this.p = 32;
                     this.s[18] = 0;
                     return;
                  }

                  if ((y.g >= this.g || !var1) && (y.g <= this.g || var1)) {
                     this.p = 1;
                     return;
                  }

                  this.b(this.s[9], 0);
                  this.p = 2;
                  return;
               }

               if (this.s[15] == 10) {
                  this.s[15] = 9;
               } else if (this.s[15] == 8) {
                  this.s[15] = 7;
               }

               this.b(this.s[15], 6);
               return;
            }
            break;
         case 512:
            var1 = false;
            if (this.b() == this.s[24] && this.o() >= 10) {
               var1 = true;
               if (this.g > y.g) {
                  this.t = 2048;
               } else {
                  this.t = -2048;
               }

               this.g = this.g + this.t;
               ClassF.a(3, 2, 5);
            }

            this.v |= 262144;
            if (this.ad) {
               if ((this.s[21] > 0 || !var1) && this.s[18] >= 1) {
                  this.p = 1;
                  return;
               }

               this.s[18] = 0;
               ClassF.D++;
               this.b(this.s[13], 0);
               this.p = 32;
               return;
            }
            break;
         case 1024:
            this.p = 1;
            if (this.s[21] > 0) {
               ClassF.k(0);
               ClassF.l(0);
               ClassF.a(0, 4, true);
               return;
            }
            break;
         case 2048:
            if (this.ad) {
               this.p = 1;
            }
      }
   }

   private void U() {
      if (this.s[2] == 1) {
         this.s[3] = this.s[3] + ClassD.e;
      }

      switch (this.p) {
         case 1:
            this.b(this.s[0], 6);
            switch (this.s[0]) {
               case 0:
                  this.s[1] = 4;
                  this.p = 2;
                  return;
               case 2:
               case 5:
               case 12:
               case 15:
               case 16:
                  this.p = 8;
               case 1:
               case 4:
               case 7:
               case 9:
               case 11:
               case 14:
               default:
                  return;
               case 3:
                  this.s[1] = 2;
                  this.p = 2;
                  return;
               case 6:
                  this.s[1] = 16;
                  this.p = 2;
                  return;
               case 8:
                  this.s[1] = 1;
                  this.p = 2;
                  return;
               case 10:
                  this.s[1] = 8;
                  this.p = 2;
                  return;
               case 13:
                  this.s[1] = 32;
                  this.p = 2;
                  return;
            }
         case 2:
            this.w(0);
            if (this.s[2] == 1) {
               this.g = this.g + this.t;
               this.h = this.h + this.u;
               this.u = this.u + this.s[4];
               this.t = this.t - (this.t >> 4);
               this.G();
               this.v();
               this.u();
               if (this.s[3] < 8 * ClassD.e) {
                  return;
               }

               if (this.s[3] >= y.s[22]) {
                  ClassF.b(this);
                  return;
               }
            }

            if (this.s[1] == 1) {
               if (ClassD.d(y.g - this.g) < y.s[21] && ClassD.d(y.h - this.h) < y.s[21]) {
                  this.s[6] = 1;
               }

               if (this.s[6] == 1) {
                  int var1 = ClassD.d(y.g - this.g) / 3;
                  int var2 = ClassD.d(y.h - this.h) / 3;
                  if (ClassD.d(y.g - this.g) < 2560 || ClassD.d(y.h - this.h) < 2560) {
                     var1 = ClassD.d(y.g - this.g);
                     var2 = ClassD.d(y.h - this.h);
                  }

                  if (y.g < this.g) {
                     var1 = -var1;
                  }

                  if (y.h < this.h) {
                     var2 = -var2;
                  }

                  this.g += var1;
                  this.h += var2;
               }
            }

            if (a(y, this)) {
               this.a(y, 0);
               return;
            }
         case 3:
         case 5:
         case 6:
         case 7:
         default:
            break;
         case 4:
            if (this.o() == this.d() - 1) {
               ClassF.b(this);
               return;
            }
            break;
         case 8:
            if (this.s[1] != 1) {
               if (super.b - this.u < 55) {
                  ClassF.f(this.s[0], 3000);
                  ClassF.b(this);
                  return;
               }

               super.a = super.a - this.t;
               super.b = super.b - this.u;
            }
      }
   }

   private static void a(short var0) {
      short[] var1;
      (var1 = new short[3])[0] = 0;
      var1[1] = var0;
      var1[2] = 10;
      ClassE var2;
      (var2 = a(65543, 6, y.g >> 8, y.h >> 8, var1)).a = y.a;
      var2.b = y.b - 35;
      var2.t = var2.a - 10 >> 2;
      var2.u = var2.b - 55 >> 2;
      var2.s[5] = 1;
      var2.m();
   }

   private void V() {
      switch (this.p) {
         case 1:
            this.b(0, 0);
            this.p();
            y.p();
            if (this.r != null && y.r != null) {
               if (R()) {
                  if (a(this, y)) {
                     this.a(y, 0);
                     return;
                  }
               } else if (a(y, this.s)) {
                  this.u = 5120;
                  this.t = 0;
                  this.s[4] = 0;
                  this.p = 2;
                  return;
               }
            }
            break;
         case 2:
            this.h = this.h - this.u;
            this.g = this.g + this.t;
            this.u -= 512;
            if (this.u < 0 && this.s[4] == 1) {
               this.b(4, 0);
               this.p = 4;
            } else if (Math.abs(this.u) == 5632 && this.s[4] == 0) {
               this.b(0, 0);
               this.p = 1;
            } else if (this.s[4] == 1) {
               this.b(3, 6);
            } else {
               if (this.u <= 0) {
                  if (this.u < 0) {
                     this.b(2, 4);
                  }

                  return;
               }

               this.b(1, 4);
            }
         case 3:
         default:
            break;
         case 4:
            if (this.o() == this.d() - 1) {
               ClassF.b(this);
            }
      }
   }

   private void e(boolean var1) {
      ClassE[] var2 = new ClassE[3];
      ClassE[] var3 = new ClassE[3];

      for (int var4 = 0; var4 < 3; var4++) {
         var2[var4] = ClassF.q(this.s[var4 + 3]);
      }

      for (int var6 = 0; var6 < 3; var6++) {
         var3[var6] = ClassF.q(this.s[var6 + 6]);
      }

      boolean var7 = false;

      for (int var5 = 0; var5 < 3; var5++) {
         if (var2[var5] != null) {
            if (!a(var2[var5].g, var2[var5].h, this.r[0], this.r[1], this.r[2], this.r[3])) {
               var7 = false;
               break;
            }

            var7 = true;
         }
      }

      if (var7) {
         switch (this.s[2]) {
            case 0:
            case 1:
               for (int var8 = 0; var8 < 3; var8++) {
                  if (var1) {
                     if (this.s[var8 + 6] >= 0) {
                        if (this.s[2] == 0) {
                           ClassF.u(this.s[var8 + 6]);
                        } else if (this.s[2] == 1) {
                           ClassF.s();
                        }
                        break;
                     }
                  } else if (var3[var8] != null) {
                     if (this.s[2] == 0) {
                        var3[var8].m();
                     } else {
                        var3[var8].n();
                     }
                  }
               }
               break;
            case 2:
               ClassF.b(this);
               ClassF.q();
               return;
            case 3:
               ClassF.t();
         }

         if (this.s[2] != 1 && this.s[2] != 0 || var1) {
            ClassF.b(this);
         }
      }
   }

   private void W() {
      ClassE[] var1 = new ClassE[3];
      ClassE[] var2 = new ClassE[3];

      for (int var3 = 0; var3 < 3; var3++) {
         var1[var3] = ClassF.q(this.s[var3 + 1]);
      }

      boolean var8 = false;
      boolean var4 = this.s[0] < 10;
      boolean var5 = this.s[0] % 10 <= 2;
      int var6 = this.s[0] % 10;

      for (int var7 = 0; var7 < 3; var7++) {
         if (var6 != 0 && var6 != 3) {
            if (var6 != 4 && var6 != 1) {
               if ((var6 == 5 || var6 == 2) && this.s[var7 + 1] >= 0) {
                  if (var1[var7] == null || var1[var7].E()) {
                     var8 = false;
                     break;
                  }

                  var8 = true;
               }
            } else if (this.s[var7 + 1] >= 0) {
               if (var1[var7] == null || !var1[var7].E()) {
                  var8 = false;
                  break;
               }

               var8 = true;
            }
         } else if (this.s[var7 + 1] >= 0) {
            if (var1[var7] != null && !var1[var7].z()) {
               var8 = false;
               break;
            }

            var8 = true;
         }
      }

      if (var8) {
         if (var5) {
            for (int var9 = 0; var9 < 3; var9++) {
               var2[var9] = ClassF.q(this.s[var9 + 4]);
               if (var2[var9] != null) {
                  if (var4) {
                     var2[var9].m();
                  } else {
                     var2[var9].n();
                  }
               }
            }
         } else {
            for (int var10 = 0; var10 < 3; var10++) {
               if (this.s[var10 + 4] >= 0) {
                  if (var4) {
                     ClassF.u(this.s[var10 + 4]);
                     return;
                  }

                  ClassF.s();
                  return;
               }
            }
         }
      }
   }

   boolean z() {
      return this.ab <= 0;
   }

   public final void A() {
      int var1;
      if (((var1 = this.s[2]) & 1) != 0) {
         ClassF.w = 0;
      }

      if ((var1 & 4) != 0) {
         ClassF.u = (ClassF.p << 4) - ClassF.n;
      }

      if ((var1 & 2) != 0) {
         ClassF.x = 0;
      }

      if ((var1 & 8) != 0) {
         ClassF.v = (ClassF.q << 4) - ClassF.o;
      }
   }

   public final void a(ClassE var1) {
      int var2;
      if (((var2 = this.s[2]) & 1) != 0 && var1.g < (ClassF.w << 8) + 6144) {
         var1.g = (ClassF.w << 8) + 6144;
         var1.t = 0;
      }

      if ((var2 & 4) != 0 && var1.g > (ClassF.u + ClassF.n << 8) - 6144) {
         var1.g = (ClassF.u + ClassF.n << 8) - 6144;
         var1.t = 0;
      }
   }

   private void X() {
      if (this.p == 0) {
         if (this.D()) {
            this.p = 1;
            if (ClassF.y != this) {
               ClassF.r();
            }

            ClassF.y = this;
            int var1;
            if (((var1 = this.s[2]) & 1) != 0) {
               ClassF.w = this.g >> 8;
            }

            if ((var1 & 4) != 0) {
               ClassF.u = (this.g >> 8) + this.s[0] - ClassF.n;
            }

            if ((var1 & 2) != 0) {
               ClassF.x = this.h >> 8;
            }

            if ((var1 & 8) != 0) {
               ClassF.v = (this.h >> 8) + this.s[1] - ClassF.o;
            }

            return;
         }
      } else if (this.p == 1 && !this.D()) {
         if (ClassF.y == this) {
            ClassF.r();
         }

         this.A();
         this.p = 0;
      }
   }

   private void Y() {
      this.b(this.s[1], 0);
   }

   private void Z() {
      this.Y();
      if (ClassF.s * ClassF.r / ClassF.p > (ClassF.r << 4) - ClassF.n) {
         this.g = this.s[2] - ((ClassF.r << 4) - ClassF.n) + ClassF.s << 8;
         this.h = this.s[3] - 0 / ClassF.q + ClassF.t << 8;
      } else {
         this.g = this.s[2] - ClassF.s * ClassF.r / ClassF.p + ClassF.s << 8;
         this.h = this.s[3] - 0 / ClassF.q + ClassF.t << 8;
      }
   }

   public static ClassE a(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      ClassE var7;
      (var7 = a(var0, var1, var3, var4, null)).k = (byte)var5;
      var7.c |= -1073741824 | var6;
      var7.b(var2, 128);
      return var7;
   }

   public final void B() {
      if (this.s != null && (this.s[0] != 0 || this.s[1] != 0)) {
         this.g = this.g + this.s[0];
         this.h = this.h + this.s[1];
         this.p();
      }
   }

   private void aa() {
      switch (this.p) {
         case 0:
            this.b(this.s[1], 0);
            if (a(this, y)) {
               this.b(this.s[1] + 1, 128);
               this.p = 1;
               return;
            }
            break;
         case 1:
            if (this.ad) {
               this.b(this.s[1] + 2, 128);
               this.p = 2;
               return;
            }
            break;
         case 2:
            if (!a(this, ClassF.z)) {
               this.b(this.s[1], 128);
               this.p = 0;
            }
      }
   }

   private void ab() {
      int var1 = y.d.a(81);
      if (this.s[9] == 0) {
         this.s[8] = 2275;
      } else {
         this.s[8] = -2275;
      }

      this.s[6] = this.s[6] + this.s[8];
      if (this.s[6] < -2275 * (var1 / 2)) {
         this.s[9] = 0;
         this.s[6] = -2275 * (var1 / 2);
      } else if (this.s[6] > 2275 * (var1 / 2)) {
         this.s[9] = 1;
         this.s[6] = 2275 * (var1 / 2);
      }

      if (this.p == 0 && y.F != this && y.p != 7 && ClassG.v(2) && y.p != 20) {
         this.s[7] = this.s[3] - 1;
         ClassG var2 = y;
         int var10000;
         if (var2.h < this.h) {
            var10000 = -1;
         } else {
            int var3 = 2304 * this.s[3];
            if (var2.g > this.g + var3) {
               var10000 = -1;
            } else if (var2.g < this.g - var3) {
               var10000 = -1;
            } else if (var2.h > this.h + var3 + 10240) {
               var10000 = -1;
            } else {
               var2.y(0);
               if ((super.c & 1) != 0) {
                  G[0] = var2.g - 4096;
                  G[2] = var2.g;
               } else {
                  G[0] = var2.g;
                  G[2] = var2.g + 4096;
               }

               int var4 = 2304 * this.s[7];
               int var5 = this.s[6] >> 8;
               int var6 = var4 * ClassD.b(var5) >> 8;
               int var7 = var4 * ClassD.c(var5) >> 8;
               if (var6 > 0) {
                  this.r[0] = this.g - 1024;
                  this.r[2] = this.g + var6 + 1024;
               } else {
                  this.r[0] = this.g + var6 - 1024;
                  this.r[2] = this.g + 1024;
               }

               this.r[1] = this.h;
               this.r[3] = this.h + var7 + var3 - var4;
               if (!a(G, this.r)) {
                  var10000 = -1;
               } else {
                  var3 = 2304 * ClassD.c(var5) >> 8;
                  int var9;
                  if ((var9 = (var2.h - this.h) / var3) < 0) {
                     var9 = 0;
                  }

                  if (var9 > this.s[3] - 2) {
                     var9 = this.s[3] - 2;
                  }

                  var10000 = var9 < 0 ? -1 : var9 & 65534;
               }
            }
         }

         var1 = var10000;
         if (var10000 >= 0) {
            this.s[7] = var1;
            y.F = this;
            this.p = 1;
            this.b(y);
            y.p = 7;
            y.b(81, 0);
            this.C();
            return;
         }
      } else {
         if (this.p == 1) {
            if (this.s[7] < this.s[3] - 1) {
               this.s[7]++;
            }

            this.b(y);
            this.C();
            return;
         }

         if (this.p == 2) {
            this.s[10]++;
            if (this.s[10] > 5) {
               this.s[10] = 0;
               this.p = 0;
            }
         }
      }
   }

   final void C() {
      int var1 = y.d.a(81);
      int var2 = this.s[6] / 2275 + var1 / 2;
      if (this.s[9] == 0) {
         y.c(false);
      } else {
         y.c(true);
         var2 = var1 - var2;
      }

      if (var2 < 0) {
         var2 = 0;
      } else if (var2 >= var1) {
         var2 = var1 - 1;
      }

      y.b(81, 0);
      y.b(var2);
   }

   public final void b(ClassE var1) {
      if (!ClassF.s(0)) {
         int var2 = this.s[7] * 2304;
         int var3 = this.s[6] >> 8;
         int var4 = var2 * ClassD.b(var3) >> 8;
         var2 = var2 * ClassD.c(var3) >> 8;
         var1.g = this.g + var4;
         var1.h = this.h + var2;
      }
   }

   private void ac() {
      if (this.ad) {
         switch (this.b() % 3) {
            case 0:
            case 2:
               this.b(this.s[0], 0);
               break;
            case 1:
               this.b(this.s[0] + 2, 0);
         }
      }

      switch (this.p) {
         case 0:
            this.b(this.s[0], 0);
            this.p = 1;
            break;
         case 1:
            if (this.s[0] != 15 && this.s[0] != 21) {
               this.s[9]++;
               if (this.s[9] > this.s[5]) {
                  this.p = 2;
                  this.s[9] = 0;
               }
            } else if (y.F == this) {
               this.b(16, 0);
               this.p = 3;
               this.s[9] = 0;
            }

            this.t = this.u = 0;
            break;
         case 2:
            if (this.s[3] == 0) {
               this.u = 0;
               int var1 = this.g;
               if (Math.abs(Math.abs(this.g - this.s[7]) - Math.abs(this.s[6])) <= this.s[4]) {
                  this.p = 1;
                  this.g = this.s[7] + this.s[6];
                  this.s[7] = this.g;
                  this.s[6] = -this.s[6];
               } else {
                  this.g = this.g + (this.s[6] > 0 ? this.s[4] : -this.s[4]);
               }

               this.t = this.g - var1;
            } else if (this.s[3] == 1) {
               this.t = 0;
               int var2 = this.h;
               if (Math.abs(Math.abs(this.h - this.s[8]) - Math.abs(this.s[6])) <= this.s[4]) {
                  this.p = 1;
                  this.h = this.s[8] + this.s[6];
                  this.s[8] = this.h;
                  this.s[6] = -this.s[6];
               } else {
                  this.h = this.h + (this.s[6] > 0 ? this.s[4] : -this.s[4]);
               }

               this.u = this.h - var2;
            }
            break;
         case 3:
            if (this.ad || this.g < ClassF.z[0] + 16640 || this.g > ClassF.z[2] - 16640) {
               if (y.F == this) {
                  y.F = null;
               }

               a(49, 21, 0, this.g >> 8, this.h >> 8, 30, 0);
               ClassF.b(this);
            }
      }

      if (y.F == this) {
         y.g = y.g + this.t;
         y.h = y.h + this.u;
         y.p();
      }
   }

   private void ad() {
      switch (this.p) {
         case 1:
            this.b(1, 6);
            this.p = 2;
            return;
         case 2:
            if (a(y, this) || y.F == this) {
               this.p = 4;
               y.F = this;
               y.p = 3;
               ClassG.j(293872, -1);
               y.t = 0;
               y.u = 0;
               y.g = this.g;
               y.h = this.h + 4608;
               y.b(160, 6);
               return;
            }
            break;
         case 4:
            if (A == null) {
               this.h -= 2048;
               y.h -= 2048;
            }

            this.s[3]++;
            y.s[20] = 20000;
            if (this.s[3] / 2 >= this.s[0] || ClassF.a(1038, true)) {
               this.b(2, 0);
               this.p = 8;
               ClassG.O();
               y.F = null;
               return;
            }
            break;
         case 8:
            if (this.o() == this.d() - 1) {
               super.c |= 8388608;
            }

            if (this.Y++ > 20) {
               super.c &= -8388609;
               this.Y = 0;
               this.b(0, 0);
               this.p = 16;
               this.g = this.s[1];
               this.h = this.s[2];
               return;
            }
            break;
         case 16:
            if (this.o() == this.d() - 1) {
               this.b(1, 0);
               this.p = 2;
               this.s[3] = 0;
            }
      }
   }

   private void d(ClassE var1) {
      this.p = 3;
      if (var1.l == 42) {
         this.p = 4;
         this.F = var1;
      }

      y.i(5, 0);
      y.b(175, 0);
      this.t = this.u = 0;
      this.g = var1.g;
      this.h = var1.h;
      y.h += -7168;
      y.g = y.g + (((super.c & 1) == 0 ? 1 : -1) * 10 << 8);
      this.b(10, 0);
      y.s[23] = this.s[3];
   }

   private void e(ClassE var1) {
      int var2 = 0;
      switch (this.p) {
         case 0:
            this.b(0, 0);
            super.c |= 8388608;
            return;
         case 1:
            if (var1 != null) {
               if ((var1.v & 8192) != 0) {
                  this.d(var1);
                  return;
               }

               if (var1.l == 47) {
                  if (this.t > 0) {
                     this.g = var1.r[0];
                  } else {
                     this.g = var1.r[2];
                  }
               } else if (this.t > 0) {
                  this.g = var1.g + var1.r[0];
               } else {
                  this.g = var1.g + var1.r[2];
               }

               var2 = 1;
            }

            if (this.t == 0 && this.u == 0
               || this.t > 0 && this.g + this.r[2] + this.t >= ClassF.z[2]
               || this.t < 0 && this.g + this.r[0] + this.t <= ClassF.z[0]) {
               var2 = 1;
            }

            if (var2) {
               this.t = -this.t;
               this.u = -this.u;
               this.p = 2;
               super.c &= -33554433;
               return;
            } else if (this.u == 0) {
               this.a(4096, false, true, 2139062143);
               return;
            } else {
               if (this.t == 0) {
                  this.a(-4096, true, 2139062143);
                  return;
               }

               int var3 = 4096 * ClassD.c(this.s[3]) >> 8;
               var2 = 4096 * ClassD.b(this.s[3]) >> 8;
               this.a(Math.abs(var3), false, true, 2139062143);
               this.a(-Math.abs(var2), true, 2139062143);
               return;
            }
         case 2:
            if (var1 != null && (var1.v & 8192) != 0) {
               this.d(var1);
               return;
            } else {
               if (this.b(y.g, y.h, this.t)) {
                  this.p = 0;
                  super.c |= 8388608;
                  return;
               }

               this.a(4096, true, true, 2139062143);
               return;
            }
         case 3:
            this.b(10, 0);
            this.t = this.u = 0;
            if (y.b(this.g, this.h, y.t)) {
               this.p = 0;
               super.c |= 8388608;
               y.b(176, 128);
               return;
            }

            y.a(896, true, true, 3360);
            return;
         case 4:
            this.b(10, 0);
            this.t = this.u = 0;
            if (y.b(this.g, this.h, y.t)) {
               if (c(y.g - this.g, y.h - this.h) <= 13516) {
                  this.F.s[7] = 0;
                  y.F = this.F;
                  this.F.p = 1;
                  this.F.b(y);
                  this.F.s[9] = (y.c & 1) == 0 ? 0 : 1;
                  this.F.s[6] = ((y.c & 1) == 0 ? -1 : 1) * (Math.abs(this.s[3]) % ClassD.h);
                  this.F.s[6] = this.F.s[6] << 8;
                  y.p = 7;
                  y.b(81, 0);
                  this.F.C();
                  this.p = 0;
                  super.c |= 8388608;
                  this.F = null;
                  return;
               }
            } else {
               y.a(896, true, true, 3360);
            }
      }
   }

   static int t(int var0) {
      int var1 = Math.abs(var0);
      if (var0 > ClassD.h) {
         var1 = ClassD.i - var1;
      }

      return (var0 = var1 * 12 / ClassD.h) / 2 + var0 % 2;
   }

   private void ae() {
      if (a(y, this.s)) {
         this.s[7] = 0;

         for (int var2 = 0; var2 < ClassF.K; var2++) {
            ClassE var1;
            if ((var1 = ClassF.G[var2]).l == 65542 && var1.s[16] == this.m) {
               this.s[7]++;
            }
         }
      }

      switch (this.p) {
         case 0:
            this.b(0, 0);
            if (!a(y, this.s)) {
               this.s[11] = 0;
               return;
            }

            this.s[11] = 1;
            this.s[6] = 0;
            if (this.s[13] != 100 && this.s[15] == 1) {
               return;
            }

            for (int var5 = 0; var5 < ClassF.K; var5++) {
               ClassE var3;
               if ((var3 = ClassF.G[var5]).l == 65542 && var3.s[16] == this.m && var3.s[17] == this.s[4]) {
                  if (var3.s[17] == this.s[4]) {
                     this.s[6] = 1;
                  }

                  if (!var3.E()) {
                     if (var3.s[21] > 0 && this.s[15] == 0) {
                        this.s[15] = 1;
                        return;
                     }

                     ag = var3;
                     this.g = ag.g;
                     this.h = ag.h - 5120;
                     this.b(0, 0);
                     this.p = 1;
                     return;
                  }
               }
            }

            if (this.s[6] == 0) {
               this.s[4]++;
            }

            if (this.s[4] > this.s[5]) {
               this.p = 3;
               return;
            }
            break;
         case 1:
            if (this.o() == this.d() - 1) {
               this.b(1, 0);
               ag.m();
               boolean var4 = (ag.c & 1) == 0;
               if (y.g - ag.g < 0 && var4 || y.g - ag.g > 0 && !var4) {
                  ag.b(ag.s[9], 0);
                  ag.p = 2;
               }

               this.p = 2;
               return;
            }
            break;
         case 2:
            if (this.o() == this.d() - 1) {
               this.p = 0;
               return;
            }
            break;
         case 3:
            this.s[13] = this.s[13] - 8;
            if (this.s[13] <= 0 || this.s[15] != 1) {
               ClassF.b(this);
               ag = null;
               D = null;
            }
      }
   }

   private void af() {
      switch (this.p) {
         case 0:
            if (a(y, this)) {
               y.a(this, 0);
            }
            break;
         case 1:
         case 2:
            if (a(y, this)) {
               y.b(80, 128);
               y.i(20, 0);
               y.F = null;
            }
      }

      switch (this.p) {
         case 0:
            this.b(0, 0);
            if (a(y, this.s)) {
               this.b(1, 0);
               this.p = 1;
               return;
            }
            break;
         case 1:
            if (this.ad) {
               this.b(3, 6);
               this.p = 2;
               super.c |= Integer.MIN_VALUE;
               return;
            }
            break;
         case 2:
            if (a(this.g, this.h, ClassF.A)) {
               ClassF.a(1, 1, 3);
            }

            if ((super.c & 1) != 0) {
               this.t -= 1024;
            } else {
               this.t += 1024;
            }

            this.u += 768;
            if (a(this.g, this.h, ClassF.z)) {
               if (this.t > 1241) {
                  this.t = 1241;
               } else if (this.t < -1241) {
                  this.t = -1241;
               }
            } else if (this.t > 3226) {
               this.t = 3226;
            } else if (this.t < -3226) {
               this.t = -3226;
            }

            if (ClassD.d(this.t) > 620) {
               this.b(4, 6);
            }

            this.G();
            if (this.P >= 0 && this.Q >= 0) {
               short var3 = this.Q;
               int var2 = this.P;
               var2 = e(var2, var3);
               boolean var5 = (super.c & 1) == 0;
               boolean var10001;
               switch (var2) {
                  case 1:
                  case 3:
                     if (!this.T) {
                        var10001 = !var5;
                        break;
                     }
                  default:
                     var10001 = var5;
                     break;
                  case 2:
                  case 4:
                     var10001 = this.T ? !var5 : var5;
               }

               this.T = var10001;
            }

            this.c(!this.T);
            this.d(this.U, 0);
            if (this.P == -1) {
               this.g = this.g + this.t;
               this.h = this.h + this.u;
            }

            this.v();
            this.u();
      }
   }

   void a(ClassE var1, int var2) {
      switch (this.l) {
         case 47:
            this.s[12]--;
            if (this.s[12] >= 1) {
               this.p = 16;
            } else {
               this.p = 2;
               this.s[12] = 0;
            }
            break;
         case 55:
            if (y.b() == 6) {
               label323: {
                  if (this.p == 30) {
                     if (y.u <= 0) {
                        break label323;
                     }
                  } else if (y.g + y.r[0] < B.g + B.r[0] || y.g + y.r[2] > B.g + B.r[2]) {
                     y.t = -y.t;
                     break label323;
                  }

                  y.u = -y.u;
               }

               this.s[1]--;
            }

            int var4 = this.s[1] > 3 ? 19 : 39;
            if (this.p == 30) {
               this.b(32, 128);
               return;
            }

            B.b(var4, 128);
            return;
         case 56:
            return;
         case 65538:
            if (var2 != 1 && var2 != 0) {
               ClassF.a(3, 3, 7);
               ClassF.m(300);
            } else {
               this.b(this.s[1] + 1, 128);
               ClassF.a(3, 3, 7);
               ClassF.m(300);
               this.v &= -262145;
            }

            this.B(var2);
            return;
         case 65539:
            if (y.b() == 6 && y.u > 0) {
               y.u = -y.u;
            }

            this.s[1]--;
            this.b(12, 128);
            break;
         case 65542:
            if (this.p != 16 && this.p != 32 && this.p != 256 && this.b() != 72) {
               if ((var2 != 0 || ag() || this.s[21] > 0) && var2 != 4) {
                  if (var2 != 1 && !ag() && this.s[8] != 33) {
                     if (var2 == 2) {
                        this.c((y.c & 1) == 0);
                        if ((this.I & 128) != 0 && this.s[18] >= 1) {
                           if (y.b() == 230 && this.b() != this.s[22]) {
                              this.b(this.s[22], 130);
                              this.s[18]--;
                           } else if (y.b() == 231 && this.b() != this.s[23]) {
                              this.b(this.s[23], 130);
                              this.s[18]--;
                           } else if (y.b() == 232 && this.b() != this.s[24]) {
                              this.b(this.s[24], 130);
                              this.s[18]--;
                           } else if (this.b() != this.s[15] && (y.b() == 226 || y.b() == 227 || y.b() == 228 || y.b() == 229)) {
                              this.b(this.s[15], 130);
                              this.s[18]--;
                           }
                        } else if (this.s[18] >= 1) {
                           if (y.b() == 226 && this.b() != 9) {
                              this.b(9, 130);
                              this.s[18]--;
                           } else if (y.b() == 227 && this.b() != 10) {
                              this.b(10, 130);
                              this.s[18]--;
                           } else if (y.b() == 228 && this.b() != 11) {
                              this.b(11, 130);
                              this.s[18]--;
                           } else if (y.b() == 229 && this.b() != 12) {
                              this.b(12, 130);
                              this.s[18]--;
                           } else if (y.b() == 232) {
                              this.s[18] = 0;
                           }
                        }

                        if (y.b() != 226 && y.b() != 227 && y.b() != 228 && y.b() != 229) {
                           y.y(0);
                        }

                        if (a(G, 0, G, 4)) {
                           boolean var3 = false;
                           var2 = (this.h + this.r[1] - 256) / 4096;
                           if ((y.c & 1) != 0) {
                              if (this.g > G[0] + 256) {
                                 do {
                                    this.g -= 1536;
                                 } while (ClassF.e((this.g + this.r[0]) / 4096, var2) != 1 && this.g >= G[0] + 256);

                                 this.g += 1536;
                              }
                           } else if (this.g < G[2] - 256) {
                              do {
                                 this.g += 1536;
                              } while (ClassF.e((this.g + this.r[2]) / 4096, var2) != 1 && this.g <= G[2] - 256);

                              this.g -= 1536;
                           }
                        }

                        this.p = 512;
                        return;
                     }
                  } else {
                     if (this.g > var1.g) {
                        this.t = 2048;
                     } else {
                        this.t = -2048;
                     }

                     this.u = 0;
                     if (var1.s[4] >= 3 && this.s[8] != 33 && y.b() != 197 && y.b() != 199 && y.b() != 200 && y.b() != 201 && y.b() != 202) {
                        this.s[18] = 0;
                        this.t = this.t + (this.t * (var1.s[4] - 3) >> 2);
                        this.u = 640;
                     } else {
                        this.s[18]--;
                     }

                     if (y.b() == 197) {
                        ClassF.a(3, 3, 7);
                        if (this.s[15] == 9) {
                           this.s[15] = 10;
                        } else if (this.s[15] == 7) {
                           this.s[15] = 8;
                        }
                     } else if (this.s[15] == 10) {
                        this.s[15] = 9;
                     } else if (this.s[15] == 8) {
                        this.s[15] = 7;
                     }

                     this.b(this.s[15], 6);
                  }
               } else {
                  this.s[18] = 0;
                  if ((var1.l != 196608 || var1.b() != 6) && var2 != 4) {
                     this.t = (var1.t * 6 / 5 << 3) / 10;
                     this.u = 1280;
                     this.b(this.s[14], 6);
                  } else {
                     this.t = 0;
                     this.u = 0;
                     this.b(this.s[12], 134);
                  }
               }

               if (this.s[18] >= 1) {
                  this.p = 256;
               } else {
                  this.p = 16;
                  this.s[18] = 0;
               }

               if (y.b() == 6) {
                  if ((y.q & 2048) != 0) {
                     y.q &= -2049;
                     y.t = (-y.s[11] + y.g) / 2;
                     y.u = -y.s[12] + y.h;
                  }

                  if (y.u > 0) {
                     y.u = -y.u;
                  }
               }

               this.B(var2);
               ClassF.a(1, -1, false);
               return;
            }

            return;
         case 65543:
            switch (this.s[1]) {
               case 1:
                  this.b(9, 0);
                  if (y.s[13] < 0) {
                     y.s[13] = 0;
                  }

                  if (this.o == 29999) {
                     y.s[13] = y.s[13] + ClassG.ag;
                  } else if (this.o == 29998) {
                     y.s[13] = y.s[13] + 5;
                  } else {
                     y.s[13]++;
                  }

                  if (y.s[13] > 999) {
                     y.s[13] = 999;
                  }

                  y.s[15]++;
                  if (y.s[15] > 100) {
                     y.s[15] = 100;
                  }
                  break;
               case 2:
                  this.b(4, 0);
                  a((short)5);
                  y.s[15] = y.s[15] + 30;
                  if (y.s[15] > 100) {
                     y.s[15] = 100;
                  }
                  break;
               case 4:
                  this.b(1, 0);
                  a((short)2);
                  if (y.s[13] < 0) {
                     y.s[13] = 0;
                  }

                  y.s[13] = y.s[13] + 5;
                  if (y.s[13] > 999) {
                     y.s[13] = 999;
                  }

                  y.s[15] = y.s[15] + 5;
                  if (y.s[15] > 100) {
                     y.s[15] = 100;
                  }
                  break;
               case 8:
                  this.b(11, 0);
                  a((short)12);
                  y.s[25] = 200;
                  ClassF.k(0);
                  ClassF.l(0);
                  ClassF.a(0, -1, false);
                  break;
               case 16:
                  this.b(7, 0);
                  a((short)16);
                  y.s[24] = 1;
                  ClassF.a(1, -1, false);
                  break;
               case 32:
                  this.b(14, 0);
                  a((short)15);
                  ClassF.k(0);
                  ClassF.l(0);
                  ClassF.a(0, -1, false);
                  y.s[14]++;
                  if (y.s[14] > 99) {
                     y.s[14] = 99;
                  }
            }

            this.p = 4;
            if (this.s[1] != 1) {
               ClassF.C++;
               return;
            }

            return;
         case 65545:
            this.u = 3840;
            this.t = var1.t;
            this.s[4] = 1;
            this.p = 2;
            ClassF.D++;
            ClassF.a(1, -1, false);
            return;
         default:
            return;
      }

      this.B(var2);
   }

   private void B(int var1) {
      int var2 = this.h;
      if (this.l == 47) {
         var2 += 33280;
      }

      if (var1 == 1) {
         a(1073741824, 7, 5, this.g >> 8, var2 >> 8, z.k, z.c);
      } else if (ag()) {
         a(1073741824, 7, 6, this.g >> 8, var2 >> 8, this.k + 1, super.c);
      } else if (this.l == 65539) {
         a(1073741824, 7, 7, this.g >> 8, var2 >> 8, this.k + 1, super.c);
      } else {
         a(1073741824, 7, 5, this.g >> 8, var2 >> 8, this.k + 1, super.c);
      }
   }

   private static boolean ag() {
      return y.b() == 197 || y.b() == 198 || y.b() == 199 || y.b() == 200 || y.b() == 201 || y.b() == 202 || y.b() == 181 || y.b() == 182;
   }

   private void ah() {
      switch (this.p) {
         case 0:
            this.b(3, 0);
            if (b(y, this)) {
               this.b(4, 0);
               this.p = 1;
               return;
            }
            break;
         case 1:
            if (this.ad) {
               ClassF.a(1, -1, false);
               Z = 1;
               y.d(this.g, this.h, 10);
               this.p = 2;
               return;
            }
            break;
         case 2:
            ClassF.b(this);
      }
   }

   private void ai() {
      switch (this.p) {
         case 0:
            this.b(this.s[1], 0);
            if (a(this, y)) {
               this.b(this.s[1] + 1, 128);
               this.p = 1;
               ClassF.q();
               return;
            }
            break;
         case 1:
            if (this.ad) {
               this.b(this.s[1] + 2, 128);
               this.p = 2;
               ClassF.I[this.x][8] = (short)(this.s[1] + 2);
               aa = this.x;
               return;
            }
            break;
         case 2:
            this.b(2, 0);
      }
   }

   private void aj() {
      this.p();
      int[] var1 = new int[4];
      int var4 = this.t;
      int var5 = this.u;
      switch (this.p) {
         case 0:
            if (this.s[4] == 1) {
               this.t = this.s[6];
               this.u = 0;
            } else {
               this.t = 0;
               this.u = this.s[6];
            }

            this.b(0, 6);
            this.p = 1;
            break;
         case 1:
            this.g = this.g + this.t;
            this.h = this.h + this.u;
            int var2 = this.g;
            int var3 = this.h;
            var1[0] = this.g + this.r[0];
            var1[1] = this.h + this.r[1];
            var1[2] = this.g + this.r[2];
            var1[3] = this.h + this.r[3];
            if (this.s[4] == 1) {
               if (var1[0] <= this.s[0]) {
                  this.g = this.s[0] - this.r[0];
                  var4 = this.t - (var2 - this.g);
                  this.t = -this.t;
               } else if (var1[2] >= this.s[2]) {
                  this.g = this.s[2] - this.r[2];
                  var4 = this.t - (var2 - this.g);
                  this.t = -this.t;
               }
            } else if (var1[1] <= this.s[1]) {
               this.h = this.s[1] - this.r[1];
               var5 = this.u - (var3 - this.h);
               this.u = -this.u;
            } else if (var1[3] >= this.s[3]) {
               this.h = this.s[3] - this.r[3];
               var5 = this.u - (var3 - this.h);
               this.u = -this.u;
            }
      }

      if (y.F == this) {
         y.g += var4;
         y.h += var5;
         y.p();
      }

      var1 = new int[4];
      int[] var7 = new int[4];
      if (this.s[4] == 1) {
         var1[0] = this.s[0];
         var1[1] = this.s[1];
         var1[2] = this.g + this.r[0];
         var1[3] = this.s[3];
         var7[0] = this.g + this.r[2];
         var7[1] = this.s[1];
         var7[2] = this.s[2];
         var7[3] = this.s[3];
         if (a(y.g, y.h - 3840, var1) && var1[2] - var1[0] <= 2560 || a(y.g, y.h - 3840, var7) && var7[2] - var7[0] <= 2560) {
            y.b(80, 128);
            ClassF.a(1, -1, false);
            y.i(20, 0);
            y.F = null;
            return;
         }
      } else {
         var1[0] = this.s[0];
         var1[1] = this.s[1];
         var1[2] = this.s[2];
         var1[3] = this.h + this.r[1];
         var7[0] = this.s[0];
         var7[1] = this.h + this.r[3];
         var7[2] = this.s[2];
         var7[3] = this.s[3];
         if (a(y, var1) && var1[3] - var1[1] <= 7680 || a(y, var7) && var7[3] - var7[1] <= 7680) {
            y.b(80, 128);
            ClassF.a(1, -1, false);
            y.i(20, 0);
            y.F = null;
         }
      }
   }

   static void u(int var0) {
      A.g = ClassF.X[var0].g;
      A.h = ClassF.X[var0].h;
      A.p = 13;
      A.s[10] = 1;
   }

   private void ak() {
      switch (this.p) {
         case 0:
            this.b(1, 0);
            this.p = 1;
            return;
         case 1:
            if (this.ad) {
               if (ClassF.E[4] != null) {
                  short[] var1;
                  (var1 = new short[1])[0] = (short)(this.h >> 8);
                  a(64, 4, this.g >> 8, ClassF.z[1] >> 8, var1).m();
               }

               this.s[0]--;
               if (this.s[0] > 0) {
                  this.g = y.g;
                  this.h = y.h;
                  this.p = 0;
                  return;
               } else {
                  ClassF.b(this);
               }
            }
      }
   }

   private void al() {
      switch (this.p) {
         case 0:
            this.b(99, 14);
            this.p = 1;
            return;
         case 1:
            this.h += 6144;
            if (a(this, y) || this.h >= this.s[0] << 8) {
               a(49, 21, 0, this.g >> 8, this.h >> 8, 30, 0);
               ClassF.b(this);
            }
      }
   }

   private void am() {
      if (a(this, y)) {
         y.a(this, 0);
      }

      this.v();
      switch (this.p) {
         case 0:
            if (this.ad) {
               this.b(9, 6);
               this.p = 1;
               this.u = 3840;
               return;
            }
            break;
         case 1:
            this.g = this.g + this.t;
            this.h = this.h - this.u;
            this.u -= 768;
            if (this.u()) {
               this.b(10, 0);
               this.p = 2;
               return;
            }
            break;
         case 2:
            if (this.ad) {
               this.p = 4;
               return;
            }
            break;
         case 3:
            this.g = this.g + this.t;
            if (!a(this.g, this.h, ClassF.z) || this.u()) {
               this.p = 4;
               return;
            }
            break;
         case 4:
            ClassF.b(this);
            break;
         case 5:
            return;
      }
   }

   static {
      int[] var10000 = new int[]{1, 2, 1, 2, 1, 1, 2, 2};
   }
}
