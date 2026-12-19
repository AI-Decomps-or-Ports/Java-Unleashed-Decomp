import javax.microedition.lcdui.Graphics;

public class Actor extends Entity {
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
   static Player y;
   static Actor z;
   static Actor A;
   static Actor B;
   static Actor[] C;
   static Actor D;
   private static int[] ae;
   private static boolean[] af;
   public static Actor E;
   Actor F;
   private static Actor ag;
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
      this.reset();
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
      var2[5] = super.drawFlags;
      var2[6] = this.p;
      if (this.l == 40) {
         var2[6] = 0;
      }

      var2[7] = this.q;
      var2[9] = this.getAnim();
      var2[10] = this.getAFrame();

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
      super.drawFlags = var1[5];
      this.p = var1[6];
      this.q = var1[7];
      this.setAnim(var1[9], 0);
      int var2 = this.s != null ? this.s.length : 0;

      for (int var3 = 0; var3 < var2; var3++) {
         this.s[var3] = var1[var3 + 11];
      }
   }

   final void l() {
      this.n = 0;
      if (y.g - this.g <= Game.n << 8 && y.g - this.g >= -(Game.n << 8)) {
         if (this.l == 44 && this.p == 0) {
            this.setAnim(this.s[0], 0);
         }

         if (this.l != 37 && this.l != 38 && this.l != 40 && this.l != 39 && this.l != 43 && this.l != 57 && this.l != 47 && this.l != 48) {
            if (super.sprite != null) {
               try {
                  super.sprite
                     .getAFrameRect(
                        GameLib.atLeastZero(this.getAnim(), 0),
                        GameLib.atLeastZero(this.o(), 0),
                        super.sprite.getFrameRectCount(super.sprite.getAFrameFrame(GameLib.atLeastZero(this.getAnim(), 0), GameLib.atLeastZero(this.o(), 0)))
                           - 1,
                        ah,
                        super.drawFlags
                     );
                  ah[2] = ah[2] + ah[0];
                  ah[3] = ah[3] + ah[1];
                  ah[0] = this.g + (ah[0] << 8);
                  ah[2] = this.g + (ah[2] << 8);
                  ah[1] = this.h + (ah[1] << 8);
                  ah[3] = this.h + (ah[3] << 8);
               } catch (Exception var4) {
                  System.out.println("error in screen test act id = " + this.m);
                  var4.printStackTrace();
               }
            }
         } else {
            int[] var1 = this.p();

            for (int var2 = 0; var2 < ah.length; var2++) {
               ah[var2] = var1[var2];
            }
         }

         if (a(ah, Game.z)) {
            this.n |= 1;
         }

         if (a(this.g, this.h, Game.A)) {
            this.n |= 2;
         }

         if ((this.l == 47 || this.l == 43 || this.l == 57 || this.l == 48 || this.l == 40) && a(ah, Game.A)) {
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

   private static boolean a(Actor var0, Actor var1) {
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

   private static boolean a(Actor var0, int[] var1) {
      return a(var0.r[0] + var0.g, var0.r[1] + var0.h, var0.r[2] + var0.g, var0.r[3] + var0.h, var1[0], var1[1], var1[2], var1[3]);
   }

   private static boolean b(Actor var0, Actor var1) {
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
      int var3;
      if (var0 < var1) {
         var2 = var0;
         var3 = var1;
      } else {
         var2 = var1;
         var3 = var0;
      }

      return (var3 << 8) + (var3 << 3) - (var3 << 4) - (var3 << 1) + (var2 << 7) - (var2 << 5) + (var2 << 3) - (var2 << 1) >> 8;
   }

   public boolean a(boolean var1) {
      int var2 = var1 ? Game.T : Game.U;
      return (super.drawFlags & 1) == 0 ? (var2 & 4242) != 0 : (var2 & 8776) != 0;
   }

   public boolean b(boolean var1) {
      int var2 = var1 ? Game.T : Game.U;
      return (super.drawFlags & 1) != 0 ? (var2 & 4242) != 0 : (var2 & 8776) != 0;
   }

   Actor() {
      this.r = new int[4];
      if ((this.l & 2097152) == 0) {
         super.drawFlags = 33554432;
         this.I = 123;
         this.v |= Integer.MIN_VALUE;
      }
   }

   static Actor a(int var0, int var1, int var2, int var3, short[] var4) {
      try {
         int var5 = -1;
         short[] var6 = null;
         if (var4 != null) {
            (var6 = new short[var4.length + 5 + 2])[0] = 2;
            var6[1] = (short)(20000 + (short)(Game.O++));
            var6[2] = (short)var1;
            var6[3] = var6[1];
            var6[4] = (short)var2;
            var6[5] = (short)var3;
            var6[6] = 1;

            for (int var7 = 7; var7 < var6.length; var7++) {
               var6[var7] = var4[var7 - 5 - 2];
            }

            for (int var8 = 0; var8 < 30; var8++) {
               if (Game.J[var8] == null) {
                  Game.J[var8] = var6;
                  var5 = var8;
                  Game.L++;
                  break;
               }
            }

            if (var5 == -1) {
               System.out.println(" dynamic actor out of range 30");
            }
         }

         byte var9;
         if ((var9 = Game.p()) == -1) {
            System.out.println(" error when createDynamicActor no available actor can get");
            return null;
         } else {
            Actor var10;
            (var10 = Game.H[var9]).i();
            var10.w = var9;
            var10.x = (short)var5;
            var10.g = var2 << 8;
            var10.h = var3 << 8;
            var10.sprite = x(var1);
            var10.l = var0;
            var10.r = new int[4];
            if (var6 != null) {
               var10.o = var6[1];
            }

            var10.a(var4);
            Game.a(var10);
            return var10;
         }
      } catch (Exception var11) {
         System.out.println(" err in create dynamic actor");
         return null;
      }
   }

   static Actor a(Actor var0, int var1, int var2, int var3, int var4, short[] var5) {
      var0.g = var3 << 8;
      var0.h = var4 << 8;
      var0.sprite = x(var2);
      var0.l = var1;
      var0.r = new int[4];
      var0.a(var5);
      Game.a(var0);
      return var0;
   }

   Actor(int var1, int var2, int var3, int var4) {
      this.r = new int[4];
      this.g = var2 << 8;
      this.h = var3 << 8;
      this.k = (byte)var4;
      this.l = 99;
      super.sprite = x(var1);
      super.drawFlags = -2147483616;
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
            if (Player.af == 1) {
               this.H = new byte[3][8];
               Player.af = 0;
            }

            int[] var4 = var2;
            Actor var5 = this;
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
                  int[] var10 = var2;
                  Actor var11 = this;
                  this.s = new int[11];

                  for (int var12 = 0; var12 < var10.length; var12++) {
                     var11.s[var12] = var10[var12];
                  }

                  var11.k = (byte)var10[2];
                  var11.s[9] = var10[5];
                  var11.s[7] = var11.s[3] - 1;
                  this.v |= 270336;
                  return;
               case 44:
                  this.s = new int[10];

                  for (int var13 = 0; var13 < var4.length; var13++) {
                     var5.s[var13] = var4[var13];
                  }

                  var5.s[4] = var5.s[4] << 8;
                  var5.s[6] = var5.s[6] << 8;
                  var5.s[7] = var5.g;
                  var5.s[8] = var5.h;
                  var5.k = 9;
                  var5.v |= 1;
                  if (var5.s[0] == 15) {
                     var5.drawFlags |= 1073741824;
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
                  super.drawFlags |= 1073741824;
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
                  super.drawFlags |= 1073741824;
                  super.drawFlags |= Integer.MIN_VALUE;
                  this.s[1] = 6;
                  this.s[25] = 0;
                  return;
               case 56:
                  this.v(var2[0]);
                  this.s = new int[var2.length];
                  System.arraycopy(var2, 0, this.s, 0, var2.length);
                  this.k = (byte)var2[2];
                  this.p = 0;
                  super.drawFlags |= 1073741824;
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
                  super.drawFlags |= 1073741824;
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
                  int var9 = this.s[2] - 12288;
                  if (var8 < var9) {
                     this.s[4] = var8;
                     this.s[5] = var9;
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
                  super.drawFlags |= 1082130432;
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
                  int var6 = this.s[0] + 12288;
                  int var7 = this.s[2] - 12288;
                  if (var6 < var7) {
                     this.s[4] = var6;
                     this.s[5] = var7;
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
         super.drawFlags |= 4194304;
      } else {
         super.drawFlags &= -4194305;
      }

      if ((var1 & 1) == 0) {
         super.drawFlags &= -2097153;
      } else {
         super.drawFlags |= 2097152;
      }
   }

   final void m() {
      super.drawFlags |= 2097152;
   }

   final void n() {
      super.drawFlags &= -2097153;
      super.drawFlags &= -1073741825;
      if (this.l == 40 && this.p == 1 && Game.y == this) {
         Game.y.p = 0;
         Game.y = null;
         this.A();
      }
   }

   private boolean E() {
      return (super.drawFlags & 2097152) != 0;
   }

   public final void c(boolean var1) {
      if (var1) {
         super.drawFlags |= 1;
      } else {
         super.drawFlags &= -2;
      }

      this.p();
   }

   private void v(int var1) {
      if (var1 == 1) {
         super.drawFlags |= 1;
      } else {
         super.drawFlags &= -2;
      }
   }

   public final int o() {
      int var1;
      return (var1 = this.getAFrame()) >= this.getAFrameCount() ? this.getAFrameCount() - 1 : var1;
   }

   private void F() {
      if (this.getAnim() >= 0 && this.o() >= 0) {
         int var1 = super.sprite.animFirstAFrame[this.getAnim()] + this.o();
         this.i = super.sprite.aframeX[var1] << 8;
         if ((super.drawFlags & 1) != 0) {
            this.i = -this.i;
         }

         this.j = super.sprite.aframeY[var1] << 8;
         if ((super.drawFlags & 2) != 0) {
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
      } else if (super.sprite != null) {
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
            super.sprite
               .getAFrameRect(
                  GameLib.atLeastZero(this.getAnim(), 0),
                  GameLib.atLeastZero(this.o(), 0),
                  super.sprite.getFrameRectCount(super.sprite.getAFrameFrame(GameLib.atLeastZero(this.getAnim(), 0), GameLib.atLeastZero(this.o(), 0))) - 1,
                  this.r,
                  super.drawFlags
               );
            this.r[2] = this.r[2] + this.r[0];
            this.r[3] = this.r[3] + this.r[1];
         } else {
            super.sprite.getAFrameRect(GameLib.atLeastZero(this.getAnim(), 0), GameLib.atLeastZero(this.o(), 0), 0, this.r, super.drawFlags);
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
      if (super.sprite != null) {
         this.F();
         super.sprite.getAFrameRect(GameLib.atLeastZero(this.getAnim(), 0), GameLib.atLeastZero(this.o(), 0), var1, this.r, super.drawFlags);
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
      if (super.sprite != null) {
         super.sprite.getAFrameBounds(var1, GameLib.atLeastZero(this.getAnim(), 0), GameLib.atLeastZero(this.o(), 0), 0, 0, super.drawFlags);
         var1[0] = this.g + (var1[0] << 8);
         var1[2] = this.g + (var1[2] << 8);
         var1[1] = this.h + (var1[1] << 8);
         var1[3] = this.h + (var1[3] << 8);
      }
   }

   private static Sprite x(int var0) {
      return var0 >= 0 && var0 <= 100 ? Game.E[var0] : null;
   }

   private void a(int var1, boolean var2, int var3) {
      int var4 = this.u;
      this.u = this.u + (this.u >= 0 ? var1 : -var1);
      if (this.u * var4 < 0) {
         this.u = 0;
      }
   }

   public final void a(int var1, boolean var2, boolean var3, int var4) {
      if (var4 == 2139062143 || Math.abs(this.t) <= var4) {
         if (var2) {
            if ((super.drawFlags & 1) == 0) {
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
         } else if ((super.drawFlags & 1) == 0) {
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
      if (Game.c(this)) {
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
                     Game.b(this);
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
                  if (!Game.W) {
                     Game.r = 11;
                     if (Game.s * Game.r / Game.p > (Game.r << 4) - Game.n) {
                        this.s[21] = 170 - ((Game.r << 4) - Game.n) + Game.s << 8;
                        this.s[22] = 261 - ((Game.r << 4) - Game.n) + Game.s << 8;
                     } else {
                        this.s[21] = 170 - Game.s * Game.r / Game.p + Game.s << 8;
                        this.s[22] = 261 - Game.s * Game.r / Game.p + Game.s << 8;
                     }

                     switch (this.p) {
                        case 0:
                           this.setAnim(0, 128);
                           if (this.getAnim() == 0 && this.s()) {
                              this.p = 13;
                              this.s[10] = 19;
                           }
                           break;
                        case 1:
                           int var28 = this.s[1] > 1 ? 30 : 48;
                           this.g = (this.s[21] + this.s[22]) / 2;
                           if (this.getAnim() == var28 && this.s()) {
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
                                 int var30 = this.s[1] > 1 ? 3 : 43;
                                 this.setAnim(var30, 128);
                                 this.p = 3;
                                 break;
                              case 3:
                                 int var31 = this.s[1] > 1 ? 3 : 43;
                                 int var32 = this.s[1] > 1 ? 4 : 44;
                                 if (this.getAnim() == var31 && this.s()) {
                                    this.p = 17;
                                    this.setAnim(var32, 128);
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
                                    this.s[16] = y.g - (Game.s << 8) - (y.t << 1) >> 8;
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
                           if (B.getAnim() == 57 && B.s()) {
                              Game.t();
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
                           if (this.g < Game.z[0]) {
                              this.g = Game.z[0];
                           }

                           if (this.o() == 4) {
                              Game.a(3, 3, 3);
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
                              if (Game.y != null) {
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
                           if (Game.l % 5 == 0 && this.s[24] < 512000) {
                              short[] var25;
                              (var25 = new short[2])[0] = 18;
                              var25[1] = -1;
                              Actor var26;
                              (var26 = a(58, 30, this.s[24] >> 8, 0, var25)).m();
                              var26.I = 82;
                           }

                           this.s[24] = this.s[24] + 1638;
                           if (y.t == 0 && this.s[24] < Game.z[0]) {
                              this.s[24] = Game.z[0];
                           }

                           if (Game.y != null) {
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
                  Actor var1 = this;
                  if (this.s[6] == 1) {
                     this.setAnim(this.s[0], 0);
                     this.s[6] = 0;
                     this.s[7] = 0;
                  }

                  if (super.sprite != null) {
                     super.sprite
                        .getAFrameRect(
                           GameLib.atLeastZero(this.getAnim(), 0),
                           GameLib.atLeastZero(this.o(), 0),
                           super.sprite
                                 .getFrameRectCount(super.sprite.getAFrameFrame(GameLib.atLeastZero(this.getAnim(), 0), GameLib.atLeastZero(this.o(), 0)))
                              - 1,
                           this.r,
                           super.drawFlags
                        );
                     this.r[2] = this.r[2] + this.r[0];
                     this.r[3] = this.r[3] + this.r[1];
                     this.r[0] = this.r[0] << 8;
                     this.r[2] = this.r[2] << 8;
                     this.r[1] = this.r[1] << 8;
                     this.r[3] = this.r[3] << 8;
                  }

                  int var3 = (this.r[0] + this.r[2]) / 2;
                  int var4 = (this.r[1] + this.r[3]) / 2;
                  if (a(y, this)) {
                     if (this.s[7] == 1) {
                        int var5 = super.sprite
                           .getFrameRectCount(super.sprite.getAFrameFrame(GameLib.atLeastZero(this.getAnim(), 0), GameLib.atLeastZero(this.o(), 0)));

                        for (int var6 = 0; var6 < var5; var6++) {
                           var1.w(var6);
                           if (y.u > 0 && (y.h < var1.h + var1.r[1] || y.h - y.u < var1.h + var1.r[1])) {
                              if (y.h + y.u > var1.h + var1.r[3]) {
                                 y.h = var1.h + (var1.r[1] + var1.r[3]) / 2;
                              }
                           } else if (y.u < 0 && y.h > var1.h + var1.r[3] && y.h + y.u < var1.h + var1.r[1]) {
                              y.h = var1.h + (var1.r[1] + var1.r[3]) / 2;
                           }

                           if (y.t > 0 && y.g < var1.g + var1.r[0]) {
                              if (y.g + y.t > var1.g + var1.r[2]) {
                                 y.g = var1.g + (var1.r[0] + var1.r[2]) / 2;
                              }
                           } else if (y.t < 0 && y.g > var1.g + var1.r[2] && y.g + y.t < var1.g + var1.r[0]) {
                              y.g = var1.g + (var1.r[0] + var1.r[2]) / 2;
                           }

                           if (b(y, var1)) {
                              switch (var1.s[0]) {
                                 case 1:
                                 case 3:
                                 case 5:
                                 case 7:
                                    y.g = var1.g + var3;
                                    y.h = var1.h + var4;
                                    break;
                                 case 2:
                                    y.h = var1.h + var1.r[1];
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
                                    if ((y.drawFlags & 1) == 0 && var1.s[1] < 0 || (y.drawFlags & 1) != 0 && var1.s[1] > 0) {
                                       y.I();
                                    }

                                    if (Player.ac == -1) {
                                       y.z(4096);
                                    }

                                    if (var1.s[1] > 0) {
                                       y.g = var1.g + var1.r[2] + 2560;
                                    } else if (var1.s[1] < 0) {
                                       y.g = var1.g + var1.r[0] - 2560;
                                    }
                                    break;
                                 case 17:
                                 case 58:
                                    y.g = var1.g + var1.r[2];
                                    y.h = var1.h + var1.r[1];
                                    break;
                                 case 18:
                                 case 59:
                                    y.g = var1.g + (var1.r[0] + var1.r[2]) / 2;
                                    y.h = var1.h + var1.r[1];
                                    break;
                                 case 19:
                                 case 60:
                                    y.g = var1.g + var1.r[0];
                                    y.h = var1.h + var1.r[1];
                                    break;
                                 case 21:
                                 case 62:
                                    y.g = var1.g + var1.r[0];
                                    y.h = var1.h + var1.r[3];
                                    break;
                                 case 22:
                                 case 63:
                                    y.g = var1.g + (var1.r[0] + var1.r[2]) / 2;
                                    y.h = var1.h + var1.r[1];
                                    break;
                                 case 23:
                                 case 64:
                                    y.g = var1.g + var1.r[2];
                                    y.h = var1.h + var1.r[3];
                                    break;
                                 case 32:
                                 case 33:
                                 case 34:
                                 case 35:
                                 case 36:
                                 case 37:
                                 case 38:
                                 case 39:
                                    y.g = var1.g + (var1.r[0] + var1.r[2]) / 2;
                                    y.h = var1.h + (var1.r[1] + var1.r[3]) / 2;
                              }

                              y.t = var1.s[1] << 8;
                              y.u = var1.s[2] << 8;
                              if (y.u == 0) {
                                 if (y.t > 0) {
                                    Game.r(4242);
                                 } else if (y.t < 0) {
                                    Game.r(8776);
                                 }
                              }

                              if (var1.s[5] == 16) {
                                 short var7 = 0;
                                 if (var1.s[8] == 1) {
                                    var7 = 256;
                                 }

                                 if (var1.s[9] == 1) {
                                    var7 |= 192;
                                 }

                                 y.i(var1.s[5], var7);
                                 if ((y.drawFlags & 1) != 0) {
                                    y.drawFlags ^= 1;
                                 }
                              } else {
                                 y.i(var1.s[5], 0);
                              }

                              y.setAnim(var1.s[3], 6);
                              var1.setAnim(var1.s[4], 4096);
                              var1.s[7] = 0;
                              Player.ac = -1;
                              Game.a(1, -1, false);
                              if (y.F != null && y.F.l == 45) {
                                 y.F.setAnim(2, 0);
                                 y.F.p = 8;
                                 Player.O();
                                 y.F = null;
                              }
                              break;
                           }
                        }
                     }
                  } else {
                     this.s[7] = 1;
                  }

                  if (var1.ad && var1.getAnim() != var1.s[0]) {
                     var1.setAnim(var1.s[0], 0);
                  }

                  return;
               case 65538:
                  this.I();
                  return;
               case 65539:
                  switch (this.p) {
                     case 0:
                        this.setAnim(4, 128);
                        if (this.getAnim() != 4 || !this.s()) {
                           return;
                        }

                        this.s[1] = 8;
                        this.p = 13;
                        this.s[10] = 1;
                        this.g = 62464;
                        this.h = 11520;
                        super.drawFlags |= 1073741824;
                        super.drawFlags |= Integer.MIN_VALUE;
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
                              if ((super.drawFlags & 1) == 0) {
                                 if (this.g <= Game.z[2]) {
                                    break label571;
                                 }

                                 super.drawFlags ^= 1;
                              } else if (this.g < Game.z[0]) {
                                 super.drawFlags ^= 1;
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
                                 if ((super.drawFlags & 1) == 0) {
                                    super.drawFlags ^= 1;
                                 }

                                 this.t = -2560;
                              } else {
                                 if (this.g >= this.s[7] - 3840) {
                                    this.t = 0;
                                    this.u = 0;
                                    this.g = this.s[7];
                                    this.h = this.s[8];
                                    this.p = 3;
                                    this.setAnim(5, 128);
                                    return;
                                 }

                                 if ((super.drawFlags & 1) != 0) {
                                    super.drawFlags ^= 1;
                                 }

                                 this.t = 2560;
                              }

                              return;
                           case 3:
                              if (this.getAnim() == 5 && this.s()) {
                                 this.p = 4;
                                 this.setAnim(6, 0);
                                 this.s[20] = 1;
                                 this.s[5] = this.s[7];
                                 this.s[6] = this.s[8] + 13056;
                                 if (y.g < this.g) {
                                    this.s[29] = 0;
                                 } else {
                                    this.s[29] = 1;
                                 }

                                 if (this.s[29] == 0) {
                                    this.s[16] = Game.y.r[0] >> 8;
                                    this.s[17] = (Game.y.r[1] >> 8) + 178 - 60;
                                    if (this.s[25] == 1) {
                                       this.s[17] = (Game.y.r[1] >> 8) + 178 - 48;
                                    }

                                    this.s[18] = -1;
                                    this.s[19] = -1;
                                 } else {
                                    this.s[16] = Game.y.r[2] >> 8;
                                    this.s[17] = (Game.y.r[1] >> 8) + 178 - 60;
                                    if (this.s[25] == 1) {
                                       this.s[17] = (Game.y.r[1] >> 8) + 178 - 48;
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
                                       if (this.s[17] == (Game.y.r[1] >> 8) + 178) {
                                          this.s[20] = 2;
                                       }
                                       break;
                                    case 2:
                                       if (this.s[29] == 0) {
                                          this.s[16] = this.s[16] + 10;
                                          if (this.s[16] >= (Game.y.r[0] >> 8) + Game.y.s[5] * 3 / 4) {
                                             this.p = 5;
                                          }
                                       } else {
                                          this.s[16] = this.s[16] - 10;
                                          if (this.s[16] <= (Game.y.r[0] >> 8) + Game.y.s[5] / 4) {
                                             this.p = 5;
                                          }
                                       }
                                 }
                              } else if (this.s[25] == 1) {
                                 switch (this.s[20]) {
                                    case 1:
                                       if (this.s[29] == 0) {
                                          this.s[16] = this.s[16] + 10;
                                          if (this.s[16] >= (Game.y.r[0] >> 8) + 48) {
                                             this.s[20] = 2;
                                          }
                                       } else if (this.s[29] == 1) {
                                          this.s[16] = this.s[16] - 10;
                                          if (this.s[16] <= (Game.y.r[2] >> 8) - 42) {
                                             this.s[20] = 2;
                                          }
                                       }
                                       break;
                                    case 2:
                                       this.s[17] = this.s[17] + 6;
                                       if (this.s[17] >= (Game.y.r[1] >> 8) + 178) {
                                          this.s[20] = 3;
                                       }
                                       break;
                                    case 3:
                                       if (this.s[29] == 0) {
                                          this.s[16] = this.s[16] + 10;
                                          if (this.s[16] >= (Game.y.r[0] + Game.y.r[2] >> 8) / 2) {
                                             this.s[20] = 4;
                                             this.s[18] = Game.y.r[2] >> 8;
                                             this.s[19] = (Game.y.r[1] >> 8) + 178 - 48;
                                          }
                                       } else if (this.s[29] == 1) {
                                          this.s[16] = this.s[16] - 10;
                                          if (this.s[16] <= (Game.y.r[0] + Game.y.r[2] >> 8) / 2) {
                                             this.s[20] = 4;
                                             this.s[18] = Game.y.r[0] >> 8;
                                             this.s[19] = (Game.y.r[1] >> 8) + 178 - 48;
                                          }
                                       }
                                       break;
                                    case 4:
                                       if (this.s[29] == 0) {
                                          this.s[18] = this.s[18] - 10;
                                          if (this.s[18] <= (Game.y.r[2] >> 8) - 48) {
                                             this.s[20] = 5;
                                          }

                                          if (this.s[16] <= (Game.y.r[0] + Game.y.r[2] >> 8) / 2 + 20) {
                                             if (this.s[16] != -1) {
                                                this.s[16] = this.s[16] + 10;
                                             }
                                          } else {
                                             this.s[16] = -1;
                                          }
                                       } else if (this.s[29] == 1) {
                                          this.s[18] = this.s[18] + 10;
                                          if (this.s[18] >= (Game.y.r[0] >> 8) + 42) {
                                             this.s[20] = 5;
                                          }

                                          if (this.s[16] >= (Game.y.r[0] + Game.y.r[2] >> 8) / 2 - 20) {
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
                                       if (this.s[19] >= (Game.y.r[1] >> 8) + 178) {
                                          this.s[20] = 6;
                                       }
                                       break;
                                    case 6:
                                       if (this.s[29] == 0) {
                                          this.s[18] = this.s[18] - 10;
                                          if (this.s[18] <= (Game.y.r[0] + Game.y.r[2] >> 8) / 2 - 48) {
                                             this.p = 5;
                                          }
                                       } else if (this.s[29] == 1) {
                                          this.s[18] = this.s[18] + 10;
                                          if (this.s[18] >= (Game.y.r[0] + Game.y.r[2] >> 8) / 2 + 42) {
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
                           this.setAnim(7, 128);
                           this.p = 7;
                        } else {
                           this.h = this.h + this.u;
                           this.g = this.g + this.t;
                           int var16 = y.g - this.g;
                           int var17 = y.h - this.h;
                           if (var16 > 0 && (super.drawFlags & 1) != 0 || var16 < 0 && (super.drawFlags & 1) == 0) {
                              super.drawFlags ^= 1;
                           }

                           if (var16 != 0 || var17 != 0) {
                              this.t = var16 * 1536 / c(var16, var17);
                              this.u = var17 * 1536 / c(var16, var17);
                           }

                           if (this.h > Game.y.r[1] + 12800) {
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
                              if (this.getAnim() == 7 && this.s()) {
                                 this.p = 8;
                                 this.setAnim(8, 128);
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
                                 this.setAnim(9, 128);
                                 this.t = 0;
                                 this.u = 0;
                                 return;
                              }

                              return;
                           case 9:
                              if (a(this, y) && y.getAnim() != 6 && this.getAnim() == 26) {
                                 y.a(this, 0);
                              }

                              if (this.getAnim() == 26 && this.s[1] >= 0 && a(this, y) && y.getAnim() == 6) {
                                 this.a(y, 0);
                              }

                              if ((this.getAnim() == 26 && this.s[13] <= 0 || this.getAnim() == 12 && this.s()) && this.s[1] >= 0) {
                                 this.p = 11;
                                 this.setAnim(2, 128);
                                 this.t = 0;
                                 this.u = -2048;
                              }

                              if (this.s[1] <= 0) {
                                 this.p = 12;
                                 this.setAnim(13, 128);
                              }

                              if (this.getAnim() == 26) {
                                 this.s[13]--;
                                 return;
                              }

                              return;
                           case 10:
                              if (a(this, y)) {
                                 y.a(this, 0);
                              }

                              if (this.getAnim() == 9 && this.s()) {
                                 this.p = 9;
                                 this.setAnim(26, 0);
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

                              if (this.h <= Game.y.r[1] + 11520) {
                                 this.p = 13;
                                 this.s[10] = 27;
                              }

                              return;
                           default:
                              return;
                        }
                     case 12:
                        if (this.getAnim() == 13 && this.s()) {
                           Game.t();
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
                              int var10 = this.t;
                              if (this.g + this.r[2] < 0) {
                                 this.h = 66048;
                                 this.g = -25600;
                                 this.p = 16;
                                 this.s[12] = 15;
                                 this.setAnim(11, 0);
                                 this.t = -(var10 - 512);
                                 if ((super.drawFlags & 1) != 0) {
                                    super.drawFlags ^= 1;
                                 }

                                 this.u = 0;
                              } else if (this.g > 204800) {
                                 this.h = 66048;
                                 this.g = 230400;
                                 this.p = 16;
                                 this.s[12] = 15;
                                 this.setAnim(11, 0);
                                 this.t = -(var10 + 512);
                                 if ((super.drawFlags & 1) == 0) {
                                    super.drawFlags ^= 1;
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

                        if (Game.y != null) {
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
                        Actor var19 = this;
                        switch (this.p) {
                           case 35:
                              Actor var20 = this;
                              this.h = this.h + this.u;
                              this.g = this.g + this.t;
                              if (this.g > y.g + 3840) {
                                 if ((super.drawFlags & 1) == 0) {
                                    super.drawFlags ^= 1;
                                 }

                                 this.t = -2560;
                              } else if (this.g < y.g - 3840) {
                                 if ((super.drawFlags & 1) != 0) {
                                    super.drawFlags ^= 1;
                                 }

                                 this.t = 2560;
                              } else {
                                 this.g = y.g;
                                 this.setAnim(5, 128);
                              }

                              if (this.getAnim() == 5) {
                                 this.g = y.g;
                                 if (this.s()) {
                                    this.p = 36;
                                    ae = new int[8];
                                    (af = new boolean[7])[0] = true;
                                    af[6] = true;

                                    for (int var21 = 0; var21 < 8; var21++) {
                                       ae[var21] = var20.g;
                                    }

                                    var20.s[28] = 0;
                                    ae[7] = var20.h + 3840;
                                    var20.setAnim(31, 0);
                                    var20.s[12] = 0;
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

                              for (int var22 = 0; var22 < 7; var22++) {
                                 if (af[var22]) {
                                    if (var22 != 0 && var22 != 6 && var19.s[11] % 38 >= 0 && var19.s[11] % 38 <= 18) {
                                       return;
                                    }

                                    if (ae[var22] > y.g + y.r[0] && ae[var22] < y.g + y.r[2]) {
                                       y.a(var19, 0);
                                       var19.p = 38;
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

                              for (int var23 = 1; var23 < 6; var23++) {
                                 if (var23 % 2 == 0) {
                                    af[var23] = true;
                                 } else {
                                    af[var23] = false;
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
      if (super.sprite != null || this.l == 43 || this.l == 47 || this.l == 57) {
         if ((super.drawFlags & 8388608) == 0) {
            if ((super.drawFlags & 262144) == 0) {
               if (this.l != 55 || !Game.W) {
                  if ((this.l != 65543 || this.s[2] != 1 || Game.l % 2 != 1 || this.s[3] < y.s[22] * 3 / 5)
                     && (this.l != 65542 || this.getAnim() != 9 && this.getAnim() != 7 || Game.l % 2 != 1)) {
                     if (this.l == 42) {
                        Graphics var1 = GameLib.graphics;
                        Actor var2 = this;
                        int var3 = (this.g >> 8) - Game.s;
                        int var4 = (this.h >> 8) - (Game.t - Game.m);
                        int var5 = this.s[6];
                        int var6 = 2304 * GameLib.cos(var5 >> 8) >> 8;
                        int var7 = 2304 * GameLib.sin(var5 >> 8) >> 8;
                        int var8 = this.s[3] - 1;
                        int var9 = var3 << 8;
                        int var10 = var4 << 8;
                        super.sprite.setPalette(this.s[4]);
                        super.sprite
                           .paintAFrame(
                              var1, this.s[0], (Game.k != 13 ? 1 : Game.l) % super.sprite.getAFrameCount(this.s[0]), var3, var4, super.drawFlags, 0, 0
                           );
                        var10 += 2304;

                        for (int var11 = 1; var11 <= var8; var11++) {
                           var2.sprite.paintAFrame(var1, 1, 0, var9 >> 8, var10 >> 8, 0, 0, 0);
                           int var12;
                           var9 = (var12 = var9 + var6) - (var6 * GameLib.sin((var11 - 1 << 7) / var8) >> 10);
                           int var13;
                           var10 = (var13 = var10 + var7) + (var7 * GameLib.sin((var11 - 1 << 7) / var8) >> 10);
                        }
                     } else {
                        int var14 = (this.g >> 8) - Entity.getScrollX(1);
                        int var15 = (this.h >> 8) - (Entity.getScrollY(1) - Game.m);
                        if (this.l != 65543 || this.s[5] != 1) {
                           this.setPosition(var14, var15);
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

                           if (super.sprite != null) {
                              super.sprite.paintAFrame(GameLib.graphics, 2, 0, this.s[8], this.s[9], 0, 0, 0);
                           }

                           int var17 = this.s[7] % 10;
                           int var18 = this.s[7] / 10;
                           if (Game.E[22] != null) {
                              Game.E[22].paintAFrame(GameLib.graphics, var17 + 12, 0, this.s[8] + 9, this.s[9] + 13, 0, 0, 0);
                              Game.E[22].paintAFrame(GameLib.graphics, var18 + 12, 0, this.s[8] - 9, this.s[9] + 13, 0, 0, 0);
                           }

                           if (this.s[15] == 1) {
                              this.s[13] = this.s[13] + 2;
                              if (this.s[13] >= 100) {
                                 this.s[13] = 100;
                              }

                              byte var19 = 0;
                              if (this.s[14] > 2) {
                                 var19 = 1;
                              }

                              int var20 = 0;
                              if (this.s[13] >= 100) {
                                 var20 = y.posX - this.s[12] >> 2;
                              }

                              super.sprite.paintAFrame(GameLib.graphics, 3, var19, this.s[12] + var20, this.s[13], 0, 0, 0);
                              this.s[14]++;
                              if (this.s[14] >= 6) {
                                 this.s[14] = 0;
                              }
                           }
                        }

                        if (this.l != 48 || this.p != 0 && this.p != 3) {
                           if (this.l == 196608 && z != null && z.p != 0) {
                              int var22 = (z.g >> 8) - Entity.getScrollX(1);
                              int var23 = (z.h >> 8) - (Entity.getScrollY(1) - Game.m);
                              z.setPosition(var22, var23);
                              int var25;
                              if ((var25 = t(GameLib.atan2(Math.abs(y.g - z.g), Math.abs(z.h - y.h)))) > 6) {
                                 var25 = 6;
                              }

                              int var26 = y.g < z.g ? 1 : -1;
                              if (z.getAnim() == 10) {
                                 var25 = 7;
                                 var26 = (y.drawFlags & 1) == 0 ? 1 : -1;
                              }

                              int var27 = y.posX + (y.r[2] - y.r[0] >> 8);
                              if ((super.drawFlags & 1) != 0) {
                                 var27 = y.posX - (y.r[2] - y.r[0] >> 8);
                              }

                              int var28 = y.posY - (y.r[3] - y.r[1] >> 8);
                              GameLib.graphics.setColor(1613039);
                              GameLib.fillTriangle(
                                 var27 + var26 * am[var25][0],
                                 var28 + am[var25][1],
                                 z.posX + var26 * an[var25 << 1][0],
                                 z.posY + an[var25 << 1][1],
                                 z.posX + var26 * an[(var25 << 1) + 1][0],
                                 z.posY + an[(var25 << 1) + 1][1]
                              );
                              GameLib.graphics.setColor(8421504);
                              GameLib.fillTriangle(
                                 var27 + var26 * am[var25][0],
                                 var28 + am[var25][1],
                                 z.posX + var26 * ao[var25 << 1][0],
                                 z.posY + ao[var25 << 1][1],
                                 z.posX + var26 * ao[(var25 << 1) + 1][0],
                                 z.posY + ao[(var25 << 1) + 1][1]
                              );
                           }

                           if (this.l == 61
                              && (
                                 A.p == 23 || A.p == 24 || A.p == 25 || A.p == 26 || A.p == 14 || A.p == 15 || A.p == 16 || A.p == 29 || A.p == 30 || A.p == 31
                              )) {
                              Game.E[30].paintAFrame(GameLib.graphics, 34, 0, (A.s[21] >> 8) - Game.s + 63, 175, 0, 0, 0);
                           }

                           this.paint();
                           if (this.l == 45 && this.p == 4) {
                              int var29 = (this.s[0] - this.s[3] / 2 + 1) / 3;
                              Game.F[0].drawString(GameLib.graphics, "" + var29, super.posX - 5, super.posY - 45, 0);
                           } else if (this.l == 65542 && (this.p == 256 || this.p == 512) && this.s[18] >= 1) {
                              Game.F[0].drawString(GameLib.graphics, "" + this.s[18], super.posX - 5, (this.r[1] >> 8) + super.posY - 20, 0);
                           } else if (this.l == 65539 && this.p == 4) {
                              if (this.s[16] != -1) {
                                 GameLib.setColor(16711680);
                                 GameLib.drawLine((this.s[5] >> 8) - Game.s, (this.s[6] >> 8) - Game.t, this.s[16] - Game.s, this.s[17] - Game.t);
                                 GameLib.drawLine((this.s[5] >> 8) - Game.s + 1, (this.s[6] >> 8) - Game.t, this.s[16] - Game.s + 1, this.s[17] - Game.t);
                              }

                              if (this.s[25] == 0) {
                                 Game.E[14].paintAFrame(GameLib.graphics, 28, Game.l % 3, this.s[16] - Game.s, this.s[17] - Game.t, 0, 0, 0);
                              } else if (this.s[25] == 1) {
                                 Game.E[14].paintAFrame(GameLib.graphics, 27, Game.l % 3, this.s[16] - Game.s, this.s[17] - Game.t, 0, 0, 0);
                              }

                              if (this.s[25] == 1 && this.s[18] != -1) {
                                 GameLib.setColor(16711680);
                                 GameLib.drawLine((this.s[5] >> 8) - Game.s, (this.s[6] >> 8) - Game.t, this.s[18] - Game.s, this.s[19] - Game.t);
                                 GameLib.drawLine((this.s[5] >> 8) - Game.s + 1, (this.s[6] >> 8) - Game.t, this.s[18] - Game.s + 1, this.s[19] - Game.t);
                                 Game.E[14].paintAFrame(GameLib.graphics, 27, Game.l % 3, this.s[18] - Game.s, this.s[19] - Game.t, 0, 0, 0);
                              }
                           } else if (this.l == 65539 && this.p == 16 && y.h <= 45568) {
                              if (this.s[12] >= 0) {
                                 int var30 = this.g < 0 ? 10 : 230;
                                 Game.E[22].paintAFrame(GameLib.graphics, 35, this.s[12], var30, 140, 0, 0, 0);
                              }
                           } else if (this.l == 65539 && (this.p == 7 || this.p == 8 || this.p == 9 || this.p == 11 || this.p == 10 || this.p == 6)) {
                              if (this.p == 9) {
                                 Game.E[22].paintAFrame(GameLib.graphics, 32, this.s[11] % 4, super.posX, super.posY - 20, 0, 0, 0);
                              }

                              Game.E[14].paintAFrame(GameLib.graphics, 15, this.s[11] % 18, super.posX, this.p == 6 ? super.posY : 50, 0, 0, 0);
                              this.s[11]++;
                           }

                           if (this.l == 65539 && (this.p == 36 || this.p == 38)) {
                              for (int var31 = 0; var31 < 7; var31++) {
                                 Game.E[14].paintAFrame(GameLib.graphics, 16, Game.l % 3, (ae[var31] >> 8) - Game.s, (ae[7] >> 8) - Game.t, 0, 0, 0);
                              }
                           }

                           if (this.l == 65539 && (this.p == 37 || this.p == 38 && y.s[17] == 50)) {
                              GameLib.setColor(16711680);
                              y.s[20] = 20000 - GameLib.frameDeltaMs;

                              for (int var32 = 0; var32 < 7; var32++) {
                                 if (af[var32]) {
                                    if (var32 != 0 && var32 != 6 && this.s[11] % 38 >= 0 && this.s[11] % 38 <= 18) {
                                       Game.E[14].paintAFrame(GameLib.graphics, 30, Game.l % 3, (ae[var32] >> 8) - Game.s, (ae[7] >> 8) - Game.t, 0, 0, 0);
                                    } else {
                                       GameLib.drawLine(
                                          (ae[var32] >> 8) - Game.s, (ae[7] >> 8) - Game.t, (ae[var32] >> 8) - Game.s, (Game.y.r[1] >> 8) + 178 - Game.t
                                       );
                                       GameLib.drawLine(
                                          (ae[var32] >> 8) - Game.s + 1,
                                          (ae[7] >> 8) - Game.t,
                                          (ae[var32] >> 8) - Game.s + 1,
                                          (Game.y.r[1] >> 8) + 178 - Game.t
                                       );
                                       Game.E[14].paintAFrame(GameLib.graphics, 30, 0, (ae[var32] >> 8) - Game.s, (ae[7] >> 8) - Game.t, 0, 0, 0);
                                       Game.E[14]
                                          .paintAFrame(GameLib.graphics, 27, Game.l % 3, (ae[var32] >> 8) - Game.s, (Game.y.r[1] >> 8) + 178 - Game.t, 0, 0, 0);
                                    }
                                 } else {
                                    Game.E[14].paintAFrame(GameLib.graphics, 16, Game.l % 3, (ae[var32] >> 8) - Game.s, (ae[7] >> 8) - Game.t, 0, 0, 0);
                                 }
                              }
                           }

                           if (this.l == 65539 && this.p == 39) {
                              for (int var33 = 0; var33 < 7; var33++) {
                                 if (Game.l % 2 != 0) {
                                    Game.E[14].paintAFrame(GameLib.graphics, 16, 0, (ae[var33] >> 8) - Game.s, (ae[7] >> 8) - Game.t, 0, 0, 0);
                                 }
                              }
                           }

                           if (this.l == 196608 && A != null && A.p == 17) {
                              Game.E[35].paintAFrame(GameLib.graphics, 0, A.s[15] % 5, A.s[16] - Game.s, A.s[17] - Game.t, 0, 0, 0);
                           }

                           if (this.l == 55 && this.p == 21) {
                              Game.E[30].paintAFrame(GameLib.graphics, 27, 0, this.s[7] - Game.s, this.s[8], 0, 0, 0);
                           }

                           if (this.l == 55 && this.p == 22) {
                              Game.E[30].paintAFrame(GameLib.graphics, 9, 0, this.s[7] - Game.s, this.s[8], this.s[25] == 0 ? 0 : 1, 0, 0);
                           }

                           if (this.l == 196608 && Game.p(Game.B) && (A.p == 17 || A.p == 4)) {
                              for (int var34 = 0; var34 < 3; var34++) {
                                 if (ae[var34 * 3] != 0) {
                                    if (ae[var34 * 3 + 2] >= 0) {
                                       Game.E[35]
                                          .paintAFrame(
                                             GameLib.graphics,
                                             1,
                                             ae[var34 * 3 + 2],
                                             ae[var34 * 3] - (Game.s << 8) >> 8,
                                             ae[var34 * 3 + 1] - (Game.t << 8) >> 8,
                                             0,
                                             0,
                                             0
                                          );
                                       ae[var34 * 3 + 2]--;
                                    } else {
                                       Game.E[35]
                                          .paintAFrame(
                                             GameLib.graphics, 2, 0, ae[var34 * 3] - (Game.s << 8) >> 8, ae[var34 * 3 + 1] - (Game.s << 8) >> 8, 0, 0, 0
                                          );
                                    }
                                 }
                              }
                           }

                           if (Game.s(1)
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
                              GameLib.graphics.setColor(16711680);
                              GameLib.graphics
                                 .drawRect(
                                    (this.r[0] + this.g >> 8) - Game.s,
                                    (this.r[1] + this.h >> 8) - (Game.t - Game.m),
                                    this.r[2] - this.r[0] >> 8,
                                    this.r[3] - this.r[1] >> 8
                                 );
                              GameLib.graphics.drawRect((this.g >> 8) - Game.s, (this.h >> 8) - (Game.t - Game.m), 1, 1);
                              if (this.l == 65545 || this.l == 65542 || this.l == 43 || this.l == 47 || this.l == 53 || this.l == 57) {
                                 GameLib.graphics.setColor(16711680);
                                 GameLib.graphics
                                    .drawRect((this.s[0] >> 8) - Game.s, (this.s[1] >> 8) - Game.t, this.s[2] - this.s[0] >> 8, this.s[3] - this.s[1] >> 8);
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
      var0.setClip(0, Game.m, Game.n, Game.o);

      for (int var1 = 0; var1 < K; var1++) {
         for (int var2 = 0; var2 < J[var1][1]; var2++) {
            g(var1, var2);
            int var3 = L >> 8;
            int var4 = N >> 8;
            int var5 = M >> 8;
            int var6 = O >> 8;
            int var7 = Game.s;
            int var8 = Game.t;
            int var9 = var3 - var7;
            int var10 = var5 - var7;
            int var11 = var4 - var8;
            int var12 = var6 - var8;
            var0.setColor(16711680);
            var0.drawLine(var9, var11 - 1 + Game.m, var10, var12 - 1 + Game.m);
            var0.setColor(16776960);
            var0.drawLine(var9, var11 + Game.m, var10, var12 + Game.m);
            var0.setColor(255);
            var0.drawLine(var9, var11 + 1 + Game.m, var10, var12 + 1 + Game.m);
         }
      }
   }

   final void q(int var1) {
      this.ad = false;
      if (super.sprite != null) {
         if (super.aframeTimer >= 0) {
            if ((super.drawFlags & 536870912) == 0) {
               if (this.getAnim() >= 0) {
                  super.aframeTimer += var1;
                  int var2;
                  if ((var2 = this.getAFrameDurationMs()) > super.aframeTimer && (super.drawFlags & 33554432) != 0) {
                     this.w();
                  }

                  while (super.aframeTimer >= var2) {
                     super.aframeTimer -= var2;
                     int var3 = this.getAFrame();
                     if ((super.drawFlags & 8192) == 0) {
                        var3++;
                     } else {
                        var3--;
                     }

                     if (var3 < this.getAFrameCount() && var3 >= 0) {
                        this.setAFrame(var3);
                        this.p();
                        if ((super.drawFlags & 33554432) != 0) {
                           this.w();
                        }
                     } else {
                        this.ad = true;
                        if ((super.drawFlags & 4096) != 0) {
                           if ((super.drawFlags & 8192) == 0) {
                              this.setAFrame(var3 - 1);
                           } else {
                              this.setAFrame(0);
                           }
                        } else {
                           if ((super.drawFlags & 8192) == 0) {
                              this.setAFrame(0);
                           } else {
                              this.setAFrame(var3 - 1);
                           }

                           this.i = 0;
                           this.j = 0;
                           this.p();
                        }

                        if ((super.drawFlags & 33554432) != 0) {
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

   final void setAnim(int var1, int var2) {
      switch (this.l) {
         case 196608:
            if ((var2 & 256) == 0 && y.D()) {
               if ((var1 == 0 || var1 == 10 || var1 == 11) && Player.x(this.getAnim()) != this.getAnim()) {
                  return;
               } else {
                  var1 = y.y(var1);
                  super.drawFlags = G[0];
               }
            }
         default:
            if (var1 != super.getAnim() || (var2 & 1) != 0) {
               this.ad = false;
               if ((var2 & 32) != 0) {
                  this.h = this.h + this.r[3];
               }

               super.setAnim(var1, -1);
               this.setAFrame(0);
               super.aframeTimer = 0;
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

               super.drawFlags &= -4097;
               if ((var2 & 128) != 0) {
                  super.drawFlags |= 4096;
               }

               super.drawFlags &= -8193;
               if ((var2 & 64) != 0) {
                  super.drawFlags |= 8192;
                  this.setAFrame(super.sprite.getAFrameCount(this.getAFrame()) - 1);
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
         Game.b(this);
         return true;
      } else {
         if ((this.v & 262144) != 0 || (this.v & 1048576) != 0 || (this.v & 2097152) != 0) {
            Actor var2 = this;
            int var3 = 0;

            boolean var10000;
            while (true) {
               if (var3 >= Game.N) {
                  var10000 = false;
                  break;
               }

               label235: {
                  Actor var4 = Game.M[var3];
                  if ((var2.v & 262144) != 0 && var4.l == 65547) {
                     if (var4.p == 0 || var4.p == 3) {
                        break label235;
                     }

                     if (var2.b(var4, false)) {
                        var4.e(var2);
                        var2.a(var4, 1);
                        var10000 = true;
                        break;
                     }
                  }

                  if ((var2.v & 1048576) != 0 && var4.l == 49) {
                     if (var2.b(var4, false)) {
                        var2.a(var4, 3);
                        var10000 = true;
                        break;
                     }

                     if (a(var4, y)) {
                        y.a(var4, 3);
                        var10000 = true;
                        break;
                     }
                  }

                  if ((var2.v & 2097152) != 0 && var4.l == 50 && var2.b(var4, false)) {
                     var2.a(var4, 4);
                     var10000 = true;
                     break;
                  }
               }

               var3++;
            }

            if (var10000) {
               return true;
            }
         }

         if ((this.v & 495) != 0) {
            boolean var16;
            label248: {
               Player var5 = y;
               int var6 = this.v;
               if ((var5.drawFlags & 8388608) == 0 && this != var5 && (this.r[1] > 0 || this.l != 45)) {
                  if (this.r[2] <= this.r[0] || this.r[3] <= this.r[1]) {
                     var16 = false;
                     break label248;
                  }

                  if (var5.r[2] <= var5.r[0] || var5.r[3] <= var5.r[1]) {
                     var16 = false;
                     break label248;
                  }

                  if (var5 != y || var5.p != 20) {
                     E.c(var5);
                     int var9 = this.b(var5, var6);
                     if (y.p == 3 && y.F == this || var9 != 0) {
                        if ((this.v & 524288) != 0) {
                           y.a(this, 0);
                           Game.a(1, -1, false);
                        }

                        switch (this.l) {
                           case 44:
                              if (y.F != this) {
                                 if (this.s[0] != 15) {
                                    this.setAnim(this.s[0] + 1, 0);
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

                     int var10;
                     int var11 = (var10 = var6 >> 5) & 511;
                     if (E.t * var5.t < 0) {
                        E.t = var5.t;
                     }

                     if (E.u * var5.u < 0) {
                        E.u = var5.u;
                     }

                     int var12;
                     if ((var12 = this.b(E, var11)) != 0) {
                        if (this.l == 65538 && this.p == 1 && (y.getAnim() == 4 || y.getAnim() == 6 || y.getAnim() == 181)) {
                           this.a(y, 0);
                           var16 = true;
                           break label248;
                        }

                        boolean var13 = (super.drawFlags & 1) == 0;
                        if ((var12 & 12) != 0 && var5.F != this) {
                           if ((this.v & 32768) == 0) {
                              y.a(0, true);
                           } else if (Math.abs(y.x()) > 1792) {
                              y.a(1792, true);
                           }

                           int var14 = 2139062143;
                           if ((var12 & 4) != 0) {
                              if (var13) {
                                 var14 = this.g + this.r[2] - y.r[0] + 512;
                              } else {
                                 var14 = this.g + this.r[0] - y.r[2] - 512;
                              }
                           }

                           if ((var12 & 8) != 0) {
                              if (!var13) {
                                 var14 = this.g + this.r[2] - y.r[0] + 512;
                              } else {
                                 var14 = this.g + this.r[0] - y.r[2] - 512;
                              }
                           }

                           if (var14 != 2139062143) {
                              E.c(y);
                              E.I = 33;
                              E.t = var14 - E.g;
                              E.u = 0;
                              E.P = -1;
                              E.w();
                              y.g = E.g;
                           }
                        }

                        if (var5 == y && (var12 & 3) != 0) {
                           int var15 = y.h + y.r[3] - (this.h + this.r[1]);
                           if ((var12 & 1) != 0 && y.F != this && (var15 <= 0 || var15 < this.u + y.u)) {
                              y.a(this, 1, 0);
                              if ((this.v & 65536) == 0) {
                                 y.u = 0;
                              }
                           }

                           if ((var12 & 2) != 0) {
                              y.h = this.h + this.r[3] - y.r[1];
                              if ((this.v & 65536) == 0) {
                                 y.u = 0;
                              }
                           }
                        }
                     }
                  }
               }

               var16 = false;
            }

            if (var16) {
               return true;
            }
         }

         return false;
      }
   }

   public final boolean u() {
      boolean var1 = false;
      if (this.H == null) {
         return false;
      } else {
         byte[] var2;
         if (((var2 = this.H[0])[0] & 16) != 0 && this.t != 0 && (this.H[0][2] != 0 || this.H[2][0] != 0)) {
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
               var1 = true;
            } else {
               var1 = this.d(true);
            }

            this.v();
         }

         byte[] var4;
         byte var5;
         if (((var5 = (var4 = this.H[1])[0]) & 16) != 0) {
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

               var1 = true;
            } else {
               var1 = this.d(false);
            }
         } else if ((var5 & 32) != 0) {
            return false;
         }

         return var1;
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
         int var1 = -1;
         int var2 = -1;
         int var3 = this.g;
         int var4 = this.h;

         for (int var5 = 0; var5 < K; var5++) {
            int var6 = r(var5);
            if ((this.l != 196608 || (var6 & 16384) != 16384) && a(var3, var4, J[var5][2], J[var5][3], J[var5][4], J[var5][5])) {
               for (int var7 = 0; var7 < J[var5][1]; var7++) {
                  if (b(var3, var4, var5, var7, this.t, this.u) && (var3 != G[0] || var4 != G[1])) {
                     var1 = var5;
                     var2 = var7;
                     break;
                  }
               }

               if (var1 >= 0) {
                  break;
               }
            }
         }

         if (var1 >= 0) {
            this.P = (short)var1;
            this.Q = (short)var2;
            this.g = G[0];
            this.h = G[1];
            this.T = (super.drawFlags & 1) == 0;
            this.a(this.P, this.Q, this.t, this.u, (super.drawFlags & 1) == 0);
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

   private void c(Actor var1) {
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

   private int b(Actor var1, int var2) {
      boolean var3 = false;
      boolean var4 = false;
      byte var5 = 0;
      if ((var2 & 7) == 0) {
         return 0;
      } else {
         var1.y(0);
         this.y(4);
         boolean var6 = (var2 & 16) != 0;
         if ((var2 & 4) == 4) {
            boolean var7;
            byte var8;
            byte var9;
            if ((super.drawFlags & 1) == 0) {
               var7 = (var1.t < 0 || this.t > 0) && var1.g >= this.g;
               var8 = 0;
               var9 = 6;
            } else {
               var7 = (var1.t > 0 || this.t < 0) && var1.g <= this.g;
               var8 = 2;
               var9 = 4;
            }

            if (var6 || var7) {
               if (var7) {
                  G[var8] = G[var8] + var1.t;
                  G[var9] = G[var9] + this.t;
               }

               if (a(G, 0, G, 4)) {
                  var5 = 4;
               }

               if (var7) {
                  G[var8] = G[var8] - var1.t;
                  G[var9] = G[var9] - this.t;
               }
            }
         }

         if ((var2 & 8) == 8) {
            boolean var10;
            byte var11;
            byte var12;
            if ((super.drawFlags & 1) == 0) {
               var10 = (var1.t > 0 || this.t < 0) && var1.g <= this.g;
               var11 = 2;
               var12 = 4;
            } else {
               var10 = (var1.t < 0 || this.t > 0) && var1.g >= this.g;
               var11 = 0;
               var12 = 6;
            }

            if (var6 || var10) {
               if (var10) {
                  G[var11] = G[var11] + var1.t;
                  G[var12] = G[var12] + this.t;
               }

               if (a(G, 0, G, 4)) {
                  var5 |= 8;
               }

               if (var10) {
                  G[var11] = G[var11] - var1.t;
                  G[var12] = G[var12] - this.t;
               }
            }
         }

         if ((var2 & 1) == 1) {
            boolean var13 = (var1.u > 0 || this.u < 0) && this.h + (this.r[1] + this.r[3]) / 2 >= var1.h + var1.r[3];
            if (var6 || var13) {
               if (var13) {
                  G[3] = G[3] + var1.u;
                  G[5] = G[5] + this.u;
               }

               if (a(G, 0, G, 4)) {
                  var5 |= 1;
               }

               if (var13) {
                  G[3] = G[3] - var1.u;
                  G[5] = G[5] - this.u;
               }
            }
         }

         if ((var2 & 2) == 2) {
            boolean var14 = (var1.u < 0 || this.u > 0) && this.h + (this.r[3] + this.r[1]) / 2 <= var1.h + var1.r[1];
            if (var6 || var14) {
               if (var14) {
                  G[1] = G[1] + var1.u;
                  G[7] = G[7] + this.u;
               }

               if (a(G, 0, G, 4)) {
                  var5 |= 2;
               }

               if (var14) {
                  G[1] = G[1] - var1.u;
                  G[7] = G[7] - this.u;
               }
            }
         }

         return var5;
      }
   }

   public final boolean b(int var1, int var2, int var3) {
      int var4 = c(var1 - this.g, var2 - this.h);
      int var5;
      if ((var5 = Math.abs(var3)) > var4) {
         var5 = var4;
      }

      if (var4 >> 8 == 0) {
         return true;
      } else if (var5 == 0) {
         return this.g == var1 && this.h == var2;
      } else {
         int var6 = var5 * (var1 - this.g >> 8) / (var4 >> 8);
         int var7 = var5 * (var2 - this.h >> 8) / (var4 >> 8);
         if (var6 == 0) {
            this.g = var1;
         }

         if (var7 == 0) {
            this.h = var2;
         }

         int var8 = var6 + this.g;
         int var9 = var7 + this.h;
         if (this.g <= var1 != var8 <= var1) {
            var8 = var1;
         }

         if (this.h <= var2 != var9 <= var2) {
            var9 = var2;
         }

         this.g = var8;
         this.h = var9;
         return var8 >> 8 == var1 >> 8 && var9 >> 8 == var2 >> 8;
      }
   }

   public final boolean a(Actor var1, boolean var2) {
      var1.y(0);
      this.y(4);
      if (var2) {
         G[3] = G[3] + var1.u;
      } else {
         G[3] = this.h + this.r[3] - 256;
      }

      return a(G, 0, G, 4);
   }

   private boolean b(Actor var1, boolean var2) {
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
      byte var1 = -1;
      byte var2 = -1;
      if (this.H != null) {
         for (int var3 = 0; var3 < 3; var3++) {
            for (int var4 = 0; var4 < 8; var4++) {
               this.H[var3][var4] = 0;
            }
         }

         if (this.r[2] > this.r[0] && this.r[3] > this.r[1]) {
            if ((this.I & 2) != 0 && this.u > 0) {
               var1 = 1;
            }

            if ((this.I & 4) != 0) {
               var2 = 2;
            }

            if (var1 >= 0 || var2 >= 0) {
               int var5 = 0;
               boolean var6 = true;
               byte var7 = 0;
               short var8 = 256;
               if (this.l == 196608 && this.p == 0 && this.u == 0) {
                  var8 = 1024;
               }

               int var9 = (this.h + this.r[3] + var8 >> 8) / 16;
               int var10 = (this.g + this.r[0] >> 8) / 16;
               int var11 = (this.g + this.r[2] + 4096 - 256 >> 8) / 16;
               if (var10 == var11 && this.r[0] != this.r[2]) {
                  var11++;
               }

               for (int var12 = var10; var12 < var11; var12++) {
                  int var13 = Game.e(var12, var9);
                  if (var5 + 1 >= 8) {
                     var5 = 1 / 0;
                  }

                  var5++;
                  if (var1 >= 0) {
                     this.H[var1][var5] = (byte)var13;
                  }

                  if (var2 >= 0) {
                     this.H[var2][var5] = (byte)var13;
                  }

                  if (var13 != 0) {
                     var6 = false;
                     if (var13 == 1) {
                        var7 |= 16;
                     } else if (var13 == 2) {
                        var7 |= 32;
                     }
                  }
               }

               int var14 = var5 | var7;
               if (var6) {
                  var14 = 0;
               }

               if (var1 >= 0) {
                  this.H[var1][0] = (byte)var14;
               }

               if (var2 >= 0) {
                  this.H[var2][0] = (byte)var14;
               }
            }

            if ((this.I & 2) != 0 && this.u < 0) {
               int var15 = 0;
               boolean var16 = true;
               byte var17 = 0;
               int var18 = (this.h + this.r[1] - 256 >> 8) / 16;
               int var19 = (this.g + this.r[0] >> 8) / 16;
               int var20 = (this.g + this.r[2] + 4096 - 256 >> 8) / 16;
               if (var19 == var20 && this.r[0] != this.r[2]) {
                  var20++;
               }

               for (int var21 = var19; var21 < var20; var21++) {
                  int var22 = Game.e(var21, var18);
                  this.H[1][++var15] = (byte)var22;
                  if (var22 != 0) {
                     var16 = false;
                     if (var22 == 1) {
                        var17 |= 16;
                     }
                  }
               }

               int var23 = var15 | var17;
               if (var16) {
                  var23 = 0;
               }

               this.H[1][0] = (byte)var23;
            }

            if ((this.I & 1) != 0 && this.t != 0) {
               int var24 = 0;
               boolean var25 = true;
               byte var26 = 0;
               int var27;
               if (this.t > 0) {
                  var27 = (this.g + this.r[2] + 256 >> 8) / 16;
               } else {
                  int var28;
                  var27 = (var28 = this.g + this.r[0] - 256 >> 8) / 16;
                  if (var28 < 0 && var27 == 0) {
                     var27 = -1;
                  }
               }

               int var29 = (this.h + this.r[1] >> 8) / 16;
               int var30 = (this.h + this.r[3] + 4096 - 256 >> 8) / 16;
               if (var29 == var30 && this.r[1] != this.r[3]) {
                  var30++;
               }

               for (int var31 = var29; var31 < var30; var31++) {
                  int var32 = Game.e(var27, var31);
                  if (var24 + 1 >= 8) {
                     var24 = 1 / 0;
                  }

                  this.H[0][++var24] = (byte)var32;
                  if (var32 != 0) {
                     var25 = false;
                     if (var32 == 1) {
                        var26 |= 16;
                     }
                  }
               }

               int var33 = var24 | var26;
               if (var25) {
                  var33 = 0;
               }

               this.H[0][0] = (byte)var33;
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
         } else if (this.P >= 0 && (super.drawFlags & 2048) != 0) {
            this.d(this.U, 0);
            this.ac = false;
            return;
         }

         if (this.t == 0 && this.u == 0 && (this.I & 4) == 0) {
            this.ac = false;
         } else {
            boolean var1 = false;
            boolean var2 = false;
            int var3 = this.t;
            int var4 = this.u;
            int var5;
            if ((var5 = Math.abs(var3)) < Math.abs(var4)) {
               var5 = Math.abs(var4);
            }

            short var6 = 3840;
            short var7 = 3840;
            int var8 = var5 / 3840;
            int var9 = this.g;
            int var10 = this.h;
            int var11 = var9;
            if (this.l == 196608) {
               if (y.L()) {
                  var8 = -1;
                  Player.ac = -1;
               } else {
                  Player.ac |= 65535;
               }

               if (var8 < 0) {
                  this.ac = false;
                  return;
               }
            }

            for (int var12 = 0; var12 < var8 + 1; var12++) {
               int var13 = var6;
               if (var3 < 0) {
                  var13 = -var6;
               }

               if (Math.abs(var3) < Math.abs(var13)) {
                  var13 = var3;
               }

               var3 -= var13;
               this.g += var13;
               int var14 = var7;
               if (var4 < 0) {
                  var14 = -var7;
               }

               if (Math.abs(var4) < Math.abs(var14)) {
                  var14 = var4;
               }

               var4 -= var14;
               this.h += var14;
               this.v();
               if (this.l == 196608) {
                  if (!y.J()) {
                     break;
                  }
               } else {
                  if ((super.drawFlags & 2048) != 0 && this.G()) {
                     break;
                  }

                  this.u();
                  if ((this.v & 1024) != 0 && y.F == this) {
                     y.g = y.g + (this.g - var9);
                     y.h = y.h + (this.h - var10);
                  }
               }

               if (this.t == 0) {
                  var3 = 0;
                  var6 = 0;
               }

               if (this.u == 0) {
                  var4 = 0;
                  var7 = 0;
               }

               if (var3 == 0 && var4 == 0) {
                  break;
               }

               var9 = this.g;
               var10 = this.h;
            }

            if (this.g != var11 && this.l == 196608) {
               E.c(this);
               E.I = 33;
               E.t = E.g - var11;
               int var15 = 256;
               if (256 > Math.abs(E.t)) {
                  var15 = Math.abs(E.t);
               }

               int var16 = E.t;
               int var17 = -(E.t < 0 ? -1 : (var16 > 0 ? 1 : 0)) * var15;
               E.g += var17;
               int var18 = E.g;
               E.u = 0;
               E.P = -1;
               E.v();
               E.u();
               if (var18 != E.g) {
                  this.g = E.g;
               }
            }

            this.ac = false;
         }
      }
   }

   public final int d(int var1, int var2) {
      int var3 = this.R;
      int var4 = this.S;
      int var5 = this.g;
      int var6 = this.h;
      int var7 = 0;
      if (var1 > 0 && this.P >= 0) {
         a(this.R, this.S, var1, this.P, this.Q, this.T);
         int var8 = G[0] - this.R;
         int var9 = G[1] - this.S;
         this.t = var8;
         this.u = var9;
         int var10 = this.t;
         int var11 = this.u;
         byte var12 = 2;
         int var13;
         if ((var13 = Math.max(Math.abs(var8), Math.abs(var9)) >> 8) > 16) {
            var12 = 8;
         } else if (var13 > 32) {
            var12 = 16;
         } else if (var13 > 64) {
            var12 = 32;
         }

         int var14 = Math.abs(var8 / var12);
         int var15 = Math.abs(var9 / var12);
         if (var14 == 0) {
            var8 = 0;
         }

         if (var15 == 0) {
            var9 = 0;
         }

         if (var14 == 0 && var15 == 0) {
            return 0;
         } else {
            while (var8 != 0 || var9 != 0) {
               int var16 = var14;
               if (var8 < 0) {
                  var16 = -var14;
               }

               if (Math.abs(var8) < Math.abs(var16)) {
                  var16 = var8;
               }

               var8 -= var16;
               this.g += var16;
               this.R += var16;
               int var17 = var15;
               if (var9 < 0) {
                  var17 = -var15;
               }

               if (Math.abs(var9) < Math.abs(var17)) {
                  var17 = var9;
               }

               var9 -= var17;
               this.h += var17;
               this.S += var17;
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
                     this.setAnim(y.y(this.getAnim()), 14);
                     super.drawFlags = G[0];
                  }

                  this.R = G[1];
                  this.S = G[2];
                  this.g = this.R;
                  this.h = this.S;
                  int var19 = var1 - c(var3 - this.R, var4 - this.S) + this.V;
                  if ((this.v & 1024) != 0 && y.F == this) {
                     y.g = y.g + (this.g - var5);
                     y.h = y.h + (this.h - var6);
                  }

                  int var20 = this.d(var19, var2);
                  this.z(2);
                  return var20;
               }

               if ((this.I & 3) != 0) {
                  this.r[3] = this.r[3] - 512;
                  this.v();
                  this.r[3] = this.r[3] + 512;
                  if (this.l == 196608) {
                     y.K();
                  }
               }

               if (var10 == this.t && var11 == this.u) {
                  if (this.l == 196608 && (this.p & -2147483648) == 0) {
                     if (y.J()) {
                        continue;
                     }
                  } else {
                     if (b(this.R, this.S, this.P, this.Q)) {
                        continue;
                     }

                     if ((var2 & 6) != 0) {
                        boolean var21 = this.T;
                        this.A(this.P);
                        this.g = this.R;
                        this.h = this.S;
                        if ((var2 & 4) != 0) {
                           this.T = var21;
                        }

                        var7 = var2;
                     } else {
                        this.z(1);
                     }
                  }
                  break;
               }

               this.g -= var16;
               this.R -= var16;
               this.h -= var17;
               this.S -= var17;
               this.U = 0;
               break;
            }

            if ((this.v & 1024) != 0 && y.F == this) {
               y.g = y.g + (this.g - var5);
               y.h = y.h + (this.h - var6);
            }

            return var7;
         }
      } else {
         return 0;
      }
   }

   public final void a(int var1, boolean var2) {
      if (this.P < 0) {
         this.t = var1;
         if (var2 && (super.drawFlags & 1) != 0 || !var2 && (super.drawFlags & 1) == 0) {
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
         boolean var6 = L < M;
         g(var1, var2);
         boolean var7 = var6 == L < M;
         if (!var5) {
            var7 = !var7;
         }

         return var7;
      } else {
         g(var1, var2);
         int var8 = L;
         int var9 = N;
         a(var8, var9, 2048, var1, var2, true);
         int var10 = G[0] - var8;
         int var11 = G[1] - var9;
         G[0] = 0;
         if (var10 == 0 && var11 == 0) {
            return true;
         } else {
            if (var10 != 0) {
               G[0] = var3 * 2048 / var10;
            } else {
               G[0] = var4 * 2048 / var11;
            }

            G[0] = Math.abs(G[0]);
            if (var3 > 0) {
               return var10 > 0;
            } else if (var3 < 0) {
               return var10 < 0;
            } else if (var4 > 0) {
               return var11 > 0;
            } else {
               return var4 < 0 ? var11 < 0 : true;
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
         int var5 = c(var3, var4);
         var6 = var0 * var4 / var5;
         var7 = var0 * var3 / var5;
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
      int var6;
      int var8;
      if (L == M) {
         var6 = L;
         int var7 = var2;
         if (N > O) {
            if (var5) {
               var7 = -var2;
            }
         } else if (!var5) {
            var7 = -var2;
         }

         var8 = var1 + var7;
      } else if (N == O) {
         int var9 = var2;
         if (L < M) {
            if (!var5) {
               var9 = -var2;
            }
         } else if (var5) {
            var9 = -var2;
         }

         var6 = var0 + var9;
         var8 = N;
      } else {
         int var10 = i(var3, var4);
         int var11 = Math.abs(var2 * (L - M) / var10);
         int var12 = Math.abs(var2 * (N - O) / var10);
         switch (e(var3, var4)) {
            case 1:
            case 3:
               if (L < M) {
                  if (!var5) {
                     var11 = -var11;
                     var12 = -var12;
                  }
               } else if (var5) {
                  var11 = -var11;
                  var12 = -var12;
               }
               break;
            case 2:
            case 4:
               if (L < M) {
                  if (var5) {
                     var12 = -var12;
                  } else {
                     var11 = -var11;
                  }
               } else if (!var5) {
                  var12 = -var12;
               } else {
                  var11 = -var11;
               }
         }

         var6 = var0 + var11;
         var8 = var1 + var12;
      }

      G[0] = var6;
      G[1] = var8;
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
         int var7 = var3;
         var3 = var5;
         var5 = var7;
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
         int var2 = var1 + var1 + 6;
         int[] var3;
         L = (var3 = J[var0])[var2];
         N = var3[var2 + 1];
         M = var3[var2 + 2];
         O = var3[var2 + 3];
      }
   }

   public static boolean b(int var0, int var1, int var2, int var3, int var4, int var5) {
      g(var2, var3);
      if (c(var0, L, M, 32768) && c(var1, N, O, 32768)) {
         int var6 = var0 + var4;
         int var7 = var1 + var5;
         int var8 = var0 + 128 >> 8;
         int var9 = var1 + 128 >> 8;
         int var10 = var6 + 128 >> 8;
         int var11 = var7 + 128 >> 8;
         L = L + 128 >> 8;
         N = N + 128 >> 8;
         M = M + 128 >> 8;
         O = O + 128 >> 8;
         if (Math.abs(N - O) <= 1 && Math.abs((var9 + var11) / 2 - N) <= 1) {
            G[0] = var10 << 8;
            G[1] = N << 8;
            return d(var10, L, M);
         } else {
            int var12 = O;
            int var13 = M;
            int var14 = N;
            int var15 = L;
            long var20 = var8 - var10;
            long var22 = var9 - var11;
            long var24 = var15 - var13;
            long var26 = var14 - var12;
            long var28 = var10 * var9 - var8 * var11;
            long var30 = var13 * var14 - var15 * var12;
            long var32 = var20 << 8;
            long var34 = var22 << 8;
            long var36 = var24 << 8;
            long var38 = var26 << 8;
            long var40 = var28 << 8;
            long var42 = var30 << 8;
            boolean var10000;
            if (var32 == 0L && var36 == 0L) {
               var10000 = false;
            } else if (var32 == 0L && var38 == 0L && d(var8, var15, var13) && d(var14, var9, var11)) {
               G[0] = var8;
               G[1] = var14;
               var10000 = true;
            } else if (var34 == 0L && var36 == 0L && d(var15, var8, var10) && d(var9, var14, var12)) {
               G[0] = var15;
               G[1] = var9;
               var10000 = true;
            } else {
               long var44 = var36 * var34 - var32 * var38;
               if (var36 * var34 == var32 * var38) {
                  var10000 = false;
               } else {
                  long var46;
                  long var52;
                  label87: {
                     var46 = var36 * var40 - var32 * var42;
                     long var48 = var40 * var44;
                     long var50 = var42 * var44;
                     if (var38 != 0L || var36 == 0L) {
                        if (var34 == 0L && var32 != 0L) {
                           var52 = (var34 * var46 - var48) / (var32 * var44);
                           break label87;
                        }

                        if (var32 != 0L) {
                           var52 = (var34 * var46 - var48) / (var32 * var44);
                           break label87;
                        }
                     }

                     var52 = (var38 * var46 - var50) / (var36 * var44);
                  }

                  G[0] = (int)(var46 / var44);
                  G[1] = (int)var52;
                  var10000 = true;
               }
            }

            if (var10000) {
               G[0] = G[0] << 8;
               G[1] = G[1] << 8;
               return a(G[0] >> 8, G[1] >> 8, var8, var9, var10, var11) && a(G[0] >> 8, G[1] >> 8, L, N, M, O);
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   public static boolean b(int var0, int var1, int var2, int var3) {
      int var4 = var3 + var3 + 6;
      int var5 = J[var2][var4];
      int var6 = J[var2][var4 + 1];
      int var7 = J[var2][var4 + 2];
      int var8 = J[var2][var4 + 3];
      return (Math.abs(var5 - var7) < 512 || d(var0, var5, var7)) && (Math.abs(var6 - var8) < 512 || d(var1, var6, var8));
   }

   public static int a(int var0, int var1, int var2, boolean var3) {
      g(var0, var1);
      int var4;
      int var5;
      int var6;
      int var7;
      if (var3) {
         var4 = L >> 8;
         var5 = M >> 8;
         var6 = N >> 8;
         var7 = O >> 8;
      } else {
         var4 = M >> 8;
         var5 = L >> 8;
         var6 = O >> 8;
         var7 = N >> 8;
      }

      int var8 = i(var0, var1) >> 8;
      if (var3) {
         var1++;
      } else {
         var1--;
      }

      if (var1 >= 0 && var1 < s(var0)) {
         g(var0, var1);
         int var9;
         int var10;
         int var11;
         int var12;
         if (var3) {
            var9 = L >> 8;
            var10 = M >> 8;
            var11 = N >> 8;
            var12 = O >> 8;
         } else {
            var9 = M >> 8;
            var10 = L >> 8;
            var11 = O >> 8;
            var12 = N >> 8;
         }

         int var13 = i(var0, var1) >> 8;
         int var14 = var5 - var4;
         int var15 = var7 - var6;
         int var16 = var9 - var4;
         int var17 = var10 - var4;
         int var18 = var11 - var6;
         int var19 = var12 - var6;
         int var20 = -var15;
         int var21 = -var18;
         int var22 = -var19;
         if (var14 < 0) {
            var14 = -var14;
            var16 = -var16;
            var17 = -var17;
         }

         if (var20 < 0) {
            var20 = -var20;
            var21 = -var21;
            var22 = -var22;
         }

         byte var23 = 1;
         if (var17 < var16) {
            var23 = -1;
         }

         int var24 = Math.abs(var14);
         int var25 = Math.abs(var20);
         int var26 = Math.abs(var17 - var16);
         int var27 = Math.abs(var22 - var21);
         return Math.abs(var2 * var24 * var26 / (var8 * var13) + var23 * var2 * var25 * var27 / (var8 * var13));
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
      int var4 = c(this.g - M >> 8, this.h - O >> 8);
      if (var3 > var4) {
         this.Q = (short)(var2 - 1);
         this.T = false;
         this.R = M;
         this.S = O;
      }
   }

   public final boolean h(int var1, int var2) {
      boolean var3 = this.T;
      boolean var4 = false;
      boolean var5 = true;
      short var9 = 512;
      int var10 = this.h;
      int var11 = this.g;
      if (var1 >= 0 && var2 >= 0) {
         G[0] = var2;
         G[1] = var11;
         G[2] = var10;
         if (!b(var11, var10, var1, var2)) {
            boolean var13 = false;
         } else {
            a(var11, var10, 512, var1, var2, var3);
            G[2] = G[1];
            G[1] = G[0];
            G[0] = this.Q;
            if (!b(G[1], G[2], var1, G[0]) && !a(G[1], G[2], var1, var2, var3, false)) {
               this.A(var1);
               G[0] = this.Q;
               G[1] = this.R;
               G[2] = this.S;
               boolean var15 = false;
            } else {
               boolean var14 = true;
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
            this.setAnim(this.s[1], 0);
            this.p = 2;
            return;
         case 2:
            if (Game.o(Game.B)) {
               this.Y++;
            }

            if (a(this, y)) {
               y.a(this, 3);
               return;
            } else if (Game.o(Game.B) && this.Y > 25) {
               this.Y = 0;
               Game.b(this);
            }
      }
   }

   private void I() {
      switch (this.p) {
         case 0:
            this.setAnim(this.s[1], 0);
            this.p = 1;
            this.v |= 262144;
            return;
         case 1:
            ((Actor)y).b(G);
            this.y(4);
            if (a(G, 0, G, 4) && (ag() || this.S())) {
               this.a(y, 0);
               return;
            }

            if (A != null && a(this, A)) {
               this.a(A, 0);
               return;
            }

            if (this.ad && this.getAnim() == this.s[1] + 1) {
               this.p = 3;
               this.setAnim(6, 0);
               if (A != null) {
                  Game.b(this);
                  return;
               }
            }
         case 2:
         default:
            break;
         case 3:
            if (!a(this.g, this.h, Game.A)) {
               this.p = 0;
            }
      }
   }

   private void J() {
      switch (this.p) {
         case 0:
            this.setAnim(this.s[1], 0);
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
                  if (a(this, y) && this.getAnim() == 1 && A.p == 25) {
                     A.p = 32;
                     this.setAnim(2, 128);
                     this.p = 2;
                     A.setAnim(10, 0);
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
                     Game.b(Game.y);
                     A.setAnim(12, 128);
                  }

                  if (A.p == 33) {
                     this.p = 1;
                  }

                  if (A.p == 32 && B.getAnim() != 56) {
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
                     this.setAnim(1, 0);
                  }
            }
         case 3:
      }
   }

   private void K() {
      switch (this.p) {
         case 1:
            this.setAnim(3, 0);
            this.u = 0;
            this.t = 2560;
            this.s[2] = 0;
            this.h = Game.y.r[1] + 11520;
            return;
         case 2:
            this.setAnim(3, 0);
            this.s[7] = (Game.y.r[0] + Game.y.r[2]) / 2;
            this.s[8] = Game.y.r[1] + 11520;
            this.h = Game.y.r[1] + 11520;
            return;
         case 6:
            this.setAnim(31, 0);
            this.s[9] = 0;
            this.s[11] = 0;
            this.h = Game.y.r[1] + 11520;
            this.t = 0;
            this.u = 0;
            return;
         case 7:
            this.setAnim(7, 128);
            this.s[9] = 0;
            return;
         case 27:
            if (this.s[25] == 0) {
               X = 0;
               if (this.s[1] == 5) {
                  this.p = 14;
                  this.t = -2560;
                  if ((super.drawFlags & 1) == 0) {
                     super.drawFlags ^= 1;
                  }

                  Game.b(Game.y);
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
            this.setAnim(3, 0);
            this.u = 0;
            this.t = 2560;
      }
   }

   private static int b(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      int var9 = var4 + var6;
      int var11 = var5 + var7;
      if (var4 > Math.max(var0, var2)) {
         return 0;
      } else if (var9 < Math.min(var0, var2)) {
         return 0;
      } else if (var5 > Math.max(var1, var3)) {
         return 0;
      } else if (var11 < Math.min(var1, var3)) {
         return 0;
      } else {
         int var12;
         int var13;
         int var14;
         int var15;
         if (var0 - var2 == 0) {
            if (var2 < var4 || var2 > var9) {
               return 0;
            }

            var12 = var2;
            var13 = var5;
            var14 = var2;
            var15 = var11;
         } else {
            int var16;
            if ((var16 = GameLib.fixedDiv(var1 - var3, var0 - var2)) == 0) {
               if (var3 < var5 || var3 > var11) {
                  return 0;
               }

               var12 = var4;
               var13 = var3;
               var14 = var9;
               var15 = var3;
            } else {
               int var17 = -GameLib.fixedMul(var16, var2) + var3;
               var12 = var4;
               if ((var13 = GameLib.fixedMul(var16, var4) + var17) < var5 || var13 > var11) {
                  var13 = var13 < var5 ? var5 : var11;
                  if ((var12 = GameLib.fixedDiv(var17 - var13, -var16)) < var4 || var12 > var9) {
                     return 0;
                  }
               }

               var14 = var9;
               if ((var15 = GameLib.fixedMul(var16, var9) + var17) < var5 || var15 > var11) {
                  var15 = var15 < var5 ? var5 : var11;
                  if ((var14 = GameLib.fixedDiv(var17 - var15, -var16)) < var4 || var14 > var9) {
                     return 0;
                  }
               }
            }
         }

         al[0][0] = var12;
         al[0][1] = var13;
         al[1][0] = var14;
         al[1][1] = var15;
         return var12 == var14 && var13 == var15 ? 1 : 2;
      }
   }

   private void L() {
      switch (this.p) {
         case 1:
            int var1 = this.s[1] > 1 ? 30 : 48;
            this.setAnim(var1, 0);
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
            this.setAnim(23, 0);
            this.t = 1024;
            this.h = 47513;
            this.u = 0;
            B.g = 38400;
            B.h = 34816;
            B.s[1] = 2;
            B.setAnim(15, 0);
            B.t = 2560;
            B.u = 0;
            return;
         case 20:
            this.s[23] = 2;
            int var3 = this.s[1] > 1 ? 7 : 45;
            this.setAnim(var3, 128);
            this.h = 35840;
            this.g = (this.s[21] + this.s[22]) / 2;
            break;
         case 27:
            if (this.s[25] == 0 && this.s[1] == 1) {
               this.p = 28;
               this.s[24] = Game.s << 8;
               Game.b(Game.y);
               this.setAnim(3, 0);
               B.p = 1;
               B.s[1] = -1;
               if (C != null) {
                  for (int var2 = 0; var2 < 2; var2++) {
                     C[var2].p = 2;
                     Game.b(C[var2]);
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

            if ((super.drawFlags & 1) != 0) {
               super.drawFlags ^= 1;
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
            if (this.getAnim() == var1 && this.ad) {
               this.p = 21;
               this.s[7] = this.g >> 8;
               this.s[8] = 107;
               return;
            }
            break;
         case 21:
            this.g = (this.s[21] + this.s[22]) / 2;
            if (this.getAnim() != var2) {
               this.s[7] = this.s[7] - 12;
               if (this.s[7] < (Game.z[0] >> 8) - 30) {
                  this.setAnim(var2, 128);
               }
            }

            if (this.getAnim() == var2 && this.ad) {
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

            if (this.s[7] >= (Game.z[0] >> 8) - 30 && this.s[7] <= (Game.z[2] >> 8) + 30) {
               break;
            }

            this.p = 23;
            this.setAnim(10, 0);
            this.g = Game.z[0] - 7680;
            this.h = this.s[1] > 1 ? 29696 : 25600;
            this.t = 3481;
            this.s[9] = 0;
            this.u = 0;
            B.s[1] = 3;
            int var5 = this.s[1] > 3 ? 15 : 37;
            if (this.s[1] <= 1) {
               var5 = 38;
            }

            B.setAnim(var5, 0);
            B.g = Game.z[0] - 30720;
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

               int var6 = y.g - this.g;
               int var7 = y.h - this.h;
               if (var6 > 0 && (super.drawFlags & 1) != 0 || var6 < 0 && (super.drawFlags & 1) == 0) {
                  super.drawFlags ^= 1;
               }

               this.t = var6 * 3481 / c(var6, var7);
               this.s[9]++;
               return;
            }

            this.setAnim(36, 128);
            if (this.getAnim() == 36 && this.ad) {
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
               this.setAnim(11, 128);
               this.t = 0;
               this.u = 0;
               Game.a(3, 3, 3);
               Game.a(1, -1, false);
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
            if (this.getAnim() == 11 && this.ad) {
               C = new Actor[2];

               for (int var10 = 0; var10 < 2; var10++) {
                  short[] var11;
                  (var11 = new short[2])[0] = (short)(var10 + 13);
                  var11[1] = (short)var10;
                  int var12 = A.g;
                  Actor var13;
                  (var13 = a(59, 30, var12 >> 8, 225, var11)).m();
                  var13.drawFlags |= 8388608;
                  var13.drawFlags |= 1073741824;
                  C[var10] = var13;
               }

               this.setAnim(12, 128);
            }

            if (this.getAnim() == 12 && this.ad) {
               this.p = 26;
               this.setAnim(10, 0);
               this.t = 0;
               this.u = -2048;
               int var15 = this.s[1] > 3 ? 15 : 37;
               if (this.s[1] <= 1) {
                  var15 = 38;
               }

               B.setAnim(var15, 0);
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

            boolean var16 = false;
            boolean var17;
            if (this.s[1] == 1 && this.s[25] == 0) {
               var17 = a(B, Game.z);
            } else {
               var17 = a(this, Game.z);
            }

            if (!var17) {
               this.p = 13;
               this.s[10] = 27;
               this.setAnim(35, 0);
               this.h = 37376;
               this.g = (this.s[21] + this.s[22]) / 2;
               if ((super.drawFlags & 1) != 0) {
                  super.drawFlags ^= 1;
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
            if (a(this, B) && B.getAnim() == 38) {
               B.setAnim(56, 128);
               a(1073741824, 7, 5, this.g >> 8, this.h >> 8, this.k + 1, 0);
            }

            if (B.getAnim() == 56) {
               Actor var18 = B;
               if (B.ad) {
                  B.setAnim(50, 0);
               }
            }

            if (this.u == 0) {
               if (this.getAnim() == 12 && this.ad) {
                  this.p = 33;
                  this.setAnim(10, 0);
                  this.u = 2048;
                  this.t = 0;
                  B.setAnim(38, 0);
                  B.u = 0;
                  B.t = 2560;
                  return;
               }

               if (a(this, y) && y.getAnim() == 6) {
                  this.setAnim(36, 128);
                  a(1073741824, 7, 5, this.g >> 8, this.h >> 8, this.k + 1, 0);
               }

               if (this.getAnim() == 36 && this.ad) {
                  this.p = 34;
                  this.setAnim(10, 0);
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

            if (!a(this, Game.z)) {
               this.p = 13;
               this.s[10] = 27;
               this.setAnim(35, 0);
               this.h = 37376;
               this.g = (this.s[21] + this.s[22]) / 2;
               if ((super.drawFlags & 1) != 0) {
                  super.drawFlags ^= 1;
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
               B.setAnim(57, 128);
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
            this.setAnim(this.s[0], 0);
            super.drawFlags &= -8388609;
            this.t = 0;
            this.u = 3481;
            this.p = 8;
            Game.a(1, -1, false);
            return;
         case 8:
            this.h = this.h + this.u;
            this.g = this.g + this.t;
            if (this.s[1] != -1) {
               if (this.h >= ae[3 * this.s[1] + 1]) {
                  this.p = 16;
                  this.setAnim(24, 128);
                  this.h = ae[3 * this.s[1] + 1];
                  a(49, 21, 0, this.g >> 8, this.h >> 8, 30, 0);
                  return;
               }
            } else {
               this.v();
               if (this.u()) {
                  this.p = 16;
                  this.setAnim(24, 128);
                  this.t = 0;
                  this.u = 0;
                  a(49, 21, 0, this.g >> 8, this.h >> 8, 30, 0);
                  return;
               }
            }
            break;
         case 16:
            if (this.getAnim() == 24 && this.ad) {
               this.p = 32;
               if (this.s[1] == -1) {
                  short[] var2;
                  (var2 = new short[3])[0] = 0;
                  var2[1] = 3;
                  var2[2] = 0;
                  return;
               }
            }
            break;
         case 32:
            if (this.s[1] == -1) {
               Game.b(this);
               return;
            }

            this.p = 64;
            super.drawFlags |= 8388608;
            this.g = 0;
            this.h = 0;
            boolean var3 = true;

            for (int var4 = 0; var4 < 3; var4++) {
               if (C[var4].p != 64) {
                  var3 = false;
                  break;
               }
            }

            if (var3) {
               A.p = 5;

               for (int var5 = 0; var5 < 3; var5++) {
                  Game.b(C[var5]);
               }

               C = null;
            }
      }
   }

   private static void O() {
      C = new Actor[3];

      for (int var0 = 0; var0 < 3; var0++) {
         short[] var1;
         (var1 = new short[2])[0] = 18;
         var1[1] = (short)var0;
         int var2 = ae[var0 * 3];
         Actor var3;
         (var3 = a(58, 30, var2 >> 8, -10, var1)).I = 4;
         var3.m();
         var3.drawFlags |= 1073741824;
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
            this.setAnim(this.s[0], 0);
            super.drawFlags &= -8388609;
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

            if (Game.y == null) {
               return;
            }

            if (!a(this, Game.y.r)) {
               this.p = 32;
               return;
            }
            break;
         case 32:
            this.p = 64;
            super.drawFlags |= 8388608;
            this.t = 0;
            this.u = 0;
            this.Y = 0;
            Game.b(this);
      }
   }

   private void Q() {
      switch (this.p) {
         case 0:
            this.p = 1;
            return;
         case 1:
            if (this.s[1] == -1) {
               super.drawFlags |= 8388608;
               return;
            }

            super.drawFlags &= -8388609;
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
                        if (this.getAnim() == 15 || this.getAnim() == 37) {
                           this.setAnim(49, 0);
                        }

                        this.u = 0;
                        this.t = 0;
                     }

                     int var1 = A.s[1] > 3 ? 15 : 37;
                     if (a(this, y) && (this.getAnim() == var1 || this.getAnim() == 49)) {
                        A.a(y, 0);
                        a(1073741824, 7, 5, this.g >> 8, (this.h >> 8) + 4, this.k + 1, 0);
                     }

                     if ((this.getAnim() == 19 || this.getAnim() == 39) && this.ad) {
                        this.setAnim(var1, 0);
                        A.setAnim(10, 0);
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
            if (this.getAnim() == 57 && this.ad) {
               A.p = 12;
            }
      }
   }

   public final void y() {
      if (B == null) {
         short[] var1;
         (var1 = new short[2])[0] = 15;
         var1[1] = -1;
         Actor var2;
         (var2 = a(60, 30, 0, 0, var1)).m();
         var2.drawFlags |= 8388608;
         var2.drawFlags |= 1073741824;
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
      return y.getAnim() == 226
         || y.getAnim() == 227
         || y.getAnim() == 228
         || y.getAnim() == 230
         || y.getAnim() == 231
         || y.getAnim() == 232
         || y.getAnim() == 233
         || y.p == 10 && y.q == 1
         || this.l == 65542 && this.p == 512;
   }

   private void T() {
      boolean var1;
      int var2;
      label278: {
         var1 = (super.drawFlags & 1) == 0;
         var2 = this.g;
         if (y.p == 10 && y.q == 1) {
            Player var5 = y;
            if ((y.drawFlags & 1) != 0 && this.g < var5.g || (var5.drawFlags & 1) == 0 && this.g > var5.g) {
               boolean var10000;
               label262: {
                  ((Actor)y).b(G);
                  this.y(4);
                  boolean var7 = (y.drawFlags & 1) == 0;
                  if ((this.v & 262144) != 0) {
                     if (GameLib.abs(this.h - y.h) > 12288) {
                        var10000 = false;
                        break label262;
                     }

                     if (var7) {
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

         boolean var18 = false;
      }

      if (!this.S() && a(this, y) && this.p != 16 && this.p != 32 && this.p != 256) {
         if ((R() || y.getAnim() == 6 || y.getAnim() == 181 || y.getAnim() == 182 || ag()) && this.getAnim() != 72) {
            this.a(y, 0);
         } else if (y.getAnim() != 180) {
            y.a(this, 0);
         }
      }

      switch (this.p) {
         case 1:
            this.setAnim(this.s[8], 6);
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
               this.setAnim(this.s[10], 0);
               this.p = 4;
               return;
            }

            int var9;
            if (((var9 = var2 + this.t) <= this.s[5] || !var1) && (var9 >= this.s[4] || var1)) {
               this.g = this.g + this.t;
               return;
            }

            this.setAnim(this.s[9], 0);
            this.p = 2;
            return;
         case 2:
            if (this.o() < this.getAFrameCount() - 1) {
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
               this.setAnim(this.s[8], 6);
               this.p = 64;
               return;
            }

            this.p = 1;
            return;
         case 4:
            if (this.o() < this.getAFrameCount() - 1) {
               return;
            }

            this.setAnim(this.s[11], 134);
            this.p = 8;
            this.s[6] = this.g;
            return;
         case 8:
            if (Math.abs(this.g - this.s[6]) < 20480 && this.getAnim() != 72 || !this.ad && this.getAnim() == 72) {
               if (var1) {
                  this.t = 1536;
               } else {
                  this.t = -1536;
               }

               int var11;
               if ((var11 = var2 + this.t) <= this.s[2] && var11 >= this.s[0]) {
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
               Game.D++;
               this.setAnim(this.s[13], 0);
               this.p = 32;
               return;
            }
            break;
         case 32:
            if (this.o() == this.getAFrameCount() - 1) {
               if (this.s[21] > 0) {
                  Game.k(0);
                  Game.l(0);
                  Game.o();
               }

               Game.b(this);
               return;
            }
            break;
         case 64:
            if (GameLib.abs(this.h - this.s[7]) <= GameLib.abs(this.u)) {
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
               this.setAnim(this.s[9], 0);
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
                     this.setAnim(this.s[13], 0);
                     this.p = 32;
                     this.s[18] = 0;
                     return;
                  }

                  if ((y.g >= this.g || !var1) && (y.g <= this.g || var1)) {
                     this.p = 1;
                     return;
                  }

                  this.setAnim(this.s[9], 0);
                  this.p = 2;
                  return;
               }

               if (this.s[15] == 10) {
                  this.s[15] = 9;
               } else if (this.s[15] == 8) {
                  this.s[15] = 7;
               }

               this.setAnim(this.s[15], 6);
               return;
            }
            break;
         case 512:
            boolean var15 = false;
            if (this.getAnim() == this.s[24] && this.o() >= 10) {
               var15 = true;
               if (this.g > y.g) {
                  this.t = 2048;
               } else {
                  this.t = -2048;
               }

               this.g = this.g + this.t;
               Game.a(3, 2, 5);
            }

            this.v |= 262144;
            if (this.ad) {
               if ((this.s[21] > 0 || !var15) && this.s[18] >= 1) {
                  this.p = 1;
                  return;
               }

               this.s[18] = 0;
               Game.D++;
               this.setAnim(this.s[13], 0);
               this.p = 32;
               return;
            }
            break;
         case 1024:
            this.p = 1;
            if (this.s[21] > 0) {
               Game.k(0);
               Game.l(0);
               Game.a(0, 4, true);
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
         this.s[3] = this.s[3] + GameLib.frameDeltaMs;
      }

      switch (this.p) {
         case 1:
            this.setAnim(this.s[0], 6);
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
               if (this.s[3] < 8 * GameLib.frameDeltaMs) {
                  return;
               }

               if (this.s[3] >= y.s[22]) {
                  Game.b(this);
                  return;
               }
            }

            if (this.s[1] == 1) {
               if (GameLib.abs(y.g - this.g) < y.s[21] && GameLib.abs(y.h - this.h) < y.s[21]) {
                  this.s[6] = 1;
               }

               if (this.s[6] == 1) {
                  int var1 = GameLib.abs(y.g - this.g) / 3;
                  int var2 = GameLib.abs(y.h - this.h) / 3;
                  if (GameLib.abs(y.g - this.g) < 2560 || GameLib.abs(y.h - this.h) < 2560) {
                     var1 = GameLib.abs(y.g - this.g);
                     var2 = GameLib.abs(y.h - this.h);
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
            if (this.o() == this.getAFrameCount() - 1) {
               Game.b(this);
               return;
            }
            break;
         case 8:
            if (this.s[1] != 1) {
               if (super.posY - this.u < 55) {
                  Game.f(this.s[0], 3000);
                  Game.b(this);
                  return;
               }

               super.posX = super.posX - this.t;
               super.posY = super.posY - this.u;
            }
      }
   }

   private static void a(short var0) {
      short[] var1;
      (var1 = new short[3])[0] = 0;
      var1[1] = var0;
      var1[2] = 10;
      Actor var2;
      (var2 = a(65543, 6, y.g >> 8, y.h >> 8, var1)).posX = y.posX;
      var2.posY = y.posY - 35;
      var2.t = var2.posX - 10 >> 2;
      var2.u = var2.posY - 55 >> 2;
      var2.s[5] = 1;
      var2.m();
   }

   private void V() {
      switch (this.p) {
         case 1:
            this.setAnim(0, 0);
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
               this.setAnim(4, 0);
               this.p = 4;
            } else if (Math.abs(this.u) == 5632 && this.s[4] == 0) {
               this.setAnim(0, 0);
               this.p = 1;
            } else if (this.s[4] == 1) {
               this.setAnim(3, 6);
            } else {
               if (this.u <= 0) {
                  if (this.u < 0) {
                     this.setAnim(2, 4);
                  }

                  return;
               }

               this.setAnim(1, 4);
            }
         case 3:
         default:
            break;
         case 4:
            if (this.o() == this.getAFrameCount() - 1) {
               Game.b(this);
            }
      }
   }

   private void e(boolean var1) {
      Actor[] var2 = new Actor[3];
      Actor[] var3 = new Actor[3];

      for (int var4 = 0; var4 < 3; var4++) {
         var2[var4] = Game.q(this.s[var4 + 3]);
      }

      for (int var5 = 0; var5 < 3; var5++) {
         var3[var5] = Game.q(this.s[var5 + 6]);
      }

      boolean var6 = false;

      for (int var7 = 0; var7 < 3; var7++) {
         if (var2[var7] != null) {
            if (!a(var2[var7].g, var2[var7].h, this.r[0], this.r[1], this.r[2], this.r[3])) {
               var6 = false;
               break;
            }

            var6 = true;
         }
      }

      if (var6) {
         switch (this.s[2]) {
            case 0:
            case 1:
               for (int var8 = 0; var8 < 3; var8++) {
                  if (var1) {
                     if (this.s[var8 + 6] >= 0) {
                        if (this.s[2] == 0) {
                           Game.u(this.s[var8 + 6]);
                        } else if (this.s[2] == 1) {
                           Game.s();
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
               Game.b(this);
               Game.q();
               return;
            case 3:
               Game.t();
         }

         if (this.s[2] != 1 && this.s[2] != 0 || var1) {
            Game.b(this);
         }
      }
   }

   private void W() {
      Actor[] var1 = new Actor[3];
      Actor[] var2 = new Actor[3];

      for (int var3 = 0; var3 < 3; var3++) {
         var1[var3] = Game.q(this.s[var3 + 1]);
      }

      boolean var4 = false;
      boolean var5 = this.s[0] < 10;
      boolean var6 = this.s[0] % 10 <= 2;
      int var7 = this.s[0] % 10;

      for (int var8 = 0; var8 < 3; var8++) {
         if (var7 != 0 && var7 != 3) {
            if (var7 != 4 && var7 != 1) {
               if ((var7 == 5 || var7 == 2) && this.s[var8 + 1] >= 0) {
                  if (var1[var8] == null || var1[var8].E()) {
                     var4 = false;
                     break;
                  }

                  var4 = true;
               }
            } else if (this.s[var8 + 1] >= 0) {
               if (var1[var8] == null || !var1[var8].E()) {
                  var4 = false;
                  break;
               }

               var4 = true;
            }
         } else if (this.s[var8 + 1] >= 0) {
            if (var1[var8] != null && !var1[var8].z()) {
               var4 = false;
               break;
            }

            var4 = true;
         }
      }

      if (var4) {
         if (var6) {
            for (int var9 = 0; var9 < 3; var9++) {
               var2[var9] = Game.q(this.s[var9 + 4]);
               if (var2[var9] != null) {
                  if (var5) {
                     var2[var9].m();
                  } else {
                     var2[var9].n();
                  }
               }
            }
         } else {
            for (int var10 = 0; var10 < 3; var10++) {
               if (this.s[var10 + 4] >= 0) {
                  if (var5) {
                     Game.u(this.s[var10 + 4]);
                     return;
                  }

                  Game.s();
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
         Game.w = 0;
      }

      if ((var1 & 4) != 0) {
         Game.u = (Game.p << 4) - Game.n;
      }

      if ((var1 & 2) != 0) {
         Game.x = 0;
      }

      if ((var1 & 8) != 0) {
         Game.v = (Game.q << 4) - Game.o;
      }
   }

   public final void a(Actor var1) {
      int var2;
      if (((var2 = this.s[2]) & 1) != 0 && var1.g < (Game.w << 8) + 6144) {
         var1.g = (Game.w << 8) + 6144;
         var1.t = 0;
      }

      if ((var2 & 4) != 0 && var1.g > (Game.u + Game.n << 8) - 6144) {
         var1.g = (Game.u + Game.n << 8) - 6144;
         var1.t = 0;
      }
   }

   private void X() {
      if (this.p == 0) {
         if (this.D()) {
            this.p = 1;
            if (Game.y != this) {
               Game.r();
            }

            Game.y = this;
            int var2;
            if (((var2 = this.s[2]) & 1) != 0) {
               Game.w = this.g >> 8;
            }

            if ((var2 & 4) != 0) {
               Game.u = (this.g >> 8) + this.s[0] - Game.n;
            }

            if ((var2 & 2) != 0) {
               Game.x = this.h >> 8;
            }

            if ((var2 & 8) != 0) {
               Game.v = (this.h >> 8) + this.s[1] - Game.o;
            }

            return;
         }
      } else if (this.p == 1 && !this.D()) {
         if (Game.y == this) {
            Game.r();
         }

         this.A();
         this.p = 0;
      }
   }

   private void Y() {
      this.setAnim(this.s[1], 0);
   }

   private void Z() {
      this.Y();
      if (Game.s * Game.r / Game.p > (Game.r << 4) - Game.n) {
         this.g = this.s[2] - ((Game.r << 4) - Game.n) + Game.s << 8;
         this.h = this.s[3] - 0 / Game.q + Game.t << 8;
      } else {
         this.g = this.s[2] - Game.s * Game.r / Game.p + Game.s << 8;
         this.h = this.s[3] - 0 / Game.q + Game.t << 8;
      }
   }

   public static Actor a(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      Actor var7;
      (var7 = a(var0, var1, var3, var4, null)).k = (byte)var5;
      var7.drawFlags |= -1073741824 | var6;
      var7.setAnim(var2, 128);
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
            this.setAnim(this.s[1], 0);
            if (a(this, y)) {
               this.setAnim(this.s[1] + 1, 128);
               this.p = 1;
               return;
            }
            break;
         case 1:
            if (this.ad) {
               this.setAnim(this.s[1] + 2, 128);
               this.p = 2;
               return;
            }
            break;
         case 2:
            if (!a(this, Game.z)) {
               this.setAnim(this.s[1], 128);
               this.p = 0;
            }
      }
   }

   private void ab() {
      int var1 = y.sprite.getAFrameCount(81);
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

      if (this.p == 0 && y.F != this && y.p != 7 && Player.v(2) && y.p != 20) {
         this.s[7] = this.s[3] - 1;
         Player var2 = y;
         int var10000;
         if (var2.h < this.h) {
            var10000 = -1;
         } else {
            int var4 = 2304 * this.s[3];
            if (var2.g > this.g + var4) {
               var10000 = -1;
            } else if (var2.g < this.g - var4) {
               var10000 = -1;
            } else if (var2.h > this.h + var4 + 10240) {
               var10000 = -1;
            } else {
               var2.y(0);
               if ((super.drawFlags & 1) != 0) {
                  G[0] = var2.g - 4096;
                  G[2] = var2.g;
               } else {
                  G[0] = var2.g;
                  G[2] = var2.g + 4096;
               }

               int var5 = 2304 * this.s[7];
               int var6 = this.s[6] >> 8;
               int var7 = var5 * GameLib.cos(var6) >> 8;
               int var8 = var5 * GameLib.sin(var6) >> 8;
               if (var7 > 0) {
                  this.r[0] = this.g - 1024;
                  this.r[2] = this.g + var7 + 1024;
               } else {
                  this.r[0] = this.g + var7 - 1024;
                  this.r[2] = this.g + 1024;
               }

               this.r[1] = this.h;
               this.r[3] = this.h + var8 + var4 - var5;
               if (!a(G, this.r)) {
                  var10000 = -1;
               } else {
                  int var9 = 2304 * GameLib.sin(var6) >> 8;
                  int var10;
                  if ((var10 = (var2.h - this.h) / var9) < 0) {
                     var10 = 0;
                  }

                  if (var10 > this.s[3] - 2) {
                     var10 = this.s[3] - 2;
                  }

                  var10000 = var10 < 0 ? -1 : var10 & 65534;
               }
            }
         }

         int var11 = var10000;
         if (var10000 >= 0) {
            this.s[7] = var11;
            y.F = this;
            this.p = 1;
            this.b(y);
            y.p = 7;
            y.setAnim(81, 0);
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
      int var1 = y.sprite.getAFrameCount(81);
      int var3 = this.s[6] / 2275 + var1 / 2;
      if (this.s[9] == 0) {
         y.c(false);
      } else {
         y.c(true);
         var3 = var1 - var3;
      }

      if (var3 < 0) {
         var3 = 0;
      } else if (var3 >= var1) {
         var3 = var1 - 1;
      }

      y.setAnim(81, 0);
      y.setAFrame(var3);
   }

   public final void b(Actor var1) {
      if (!Game.s(0)) {
         int var2 = this.s[7] * 2304;
         int var3 = this.s[6] >> 8;
         int var4 = var2 * GameLib.cos(var3) >> 8;
         int var5 = var2 * GameLib.sin(var3) >> 8;
         var1.g = this.g + var4;
         var1.h = this.h + var5;
      }
   }

   private void ac() {
      if (this.ad) {
         switch (this.getAnim() % 3) {
            case 0:
            case 2:
               this.setAnim(this.s[0], 0);
               break;
            case 1:
               this.setAnim(this.s[0] + 2, 0);
         }
      }

      switch (this.p) {
         case 0:
            this.setAnim(this.s[0], 0);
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
               this.setAnim(16, 0);
               this.p = 3;
               this.s[9] = 0;
            }

            this.t = this.u = 0;
            break;
         case 2:
            if (this.s[3] == 0) {
               this.u = 0;
               int var2 = this.g;
               if (Math.abs(Math.abs(this.g - this.s[7]) - Math.abs(this.s[6])) <= this.s[4]) {
                  this.p = 1;
                  this.g = this.s[7] + this.s[6];
                  this.s[7] = this.g;
                  this.s[6] = -this.s[6];
               } else {
                  this.g = this.g + (this.s[6] > 0 ? this.s[4] : -this.s[4]);
               }

               this.t = this.g - var2;
            } else if (this.s[3] == 1) {
               this.t = 0;
               int var3 = this.h;
               if (Math.abs(Math.abs(this.h - this.s[8]) - Math.abs(this.s[6])) <= this.s[4]) {
                  this.p = 1;
                  this.h = this.s[8] + this.s[6];
                  this.s[8] = this.h;
                  this.s[6] = -this.s[6];
               } else {
                  this.h = this.h + (this.s[6] > 0 ? this.s[4] : -this.s[4]);
               }

               this.u = this.h - var3;
            }
            break;
         case 3:
            if (this.ad || this.g < Game.z[0] + 16640 || this.g > Game.z[2] - 16640) {
               if (y.F == this) {
                  y.F = null;
               }

               a(49, 21, 0, this.g >> 8, this.h >> 8, 30, 0);
               Game.b(this);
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
            this.setAnim(1, 6);
            this.p = 2;
            return;
         case 2:
            if (a(y, this) || y.F == this) {
               this.p = 4;
               y.F = this;
               y.p = 3;
               Player.j(293872, -1);
               y.t = 0;
               y.u = 0;
               y.g = this.g;
               y.h = this.h + 4608;
               y.setAnim(160, 6);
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
            if (this.s[3] / 2 >= this.s[0] || Game.a(1038, true)) {
               this.setAnim(2, 0);
               this.p = 8;
               Player.O();
               y.F = null;
               return;
            }
            break;
         case 8:
            if (this.o() == this.getAFrameCount() - 1) {
               super.drawFlags |= 8388608;
            }

            if (this.Y++ > 20) {
               super.drawFlags &= -8388609;
               this.Y = 0;
               this.setAnim(0, 0);
               this.p = 16;
               this.g = this.s[1];
               this.h = this.s[2];
               return;
            }
            break;
         case 16:
            if (this.o() == this.getAFrameCount() - 1) {
               this.setAnim(1, 0);
               this.p = 2;
               this.s[3] = 0;
            }
      }
   }

   private void d(Actor var1) {
      this.p = 3;
      if (var1.l == 42) {
         this.p = 4;
         this.F = var1;
      }

      y.i(5, 0);
      y.setAnim(175, 0);
      this.t = this.u = 0;
      this.g = var1.g;
      this.h = var1.h;
      y.h += -7168;
      y.g = y.g + (((super.drawFlags & 1) == 0 ? 1 : -1) * 10 << 8);
      this.setAnim(10, 0);
      y.s[23] = this.s[3];
   }

   private void e(Actor var1) {
      boolean var2 = false;
      switch (this.p) {
         case 0:
            this.setAnim(0, 0);
            super.drawFlags |= 8388608;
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

               var2 = true;
            }

            if (this.t == 0 && this.u == 0 || this.t > 0 && this.g + this.r[2] + this.t >= Game.z[2] || this.t < 0 && this.g + this.r[0] + this.t <= Game.z[0]) {
               var2 = true;
            }

            if (var2) {
               this.t = -this.t;
               this.u = -this.u;
               this.p = 2;
               super.drawFlags &= -33554433;
               return;
            } else if (this.u == 0) {
               this.a(4096, false, true, 2139062143);
               return;
            } else {
               if (this.t == 0) {
                  this.a(-4096, true, 2139062143);
                  return;
               }

               int var3 = 4096 * GameLib.sin(this.s[3]) >> 8;
               int var4 = 4096 * GameLib.cos(this.s[3]) >> 8;
               this.a(Math.abs(var3), false, true, 2139062143);
               this.a(-Math.abs(var4), true, 2139062143);
               return;
            }
         case 2:
            if (var1 != null && (var1.v & 8192) != 0) {
               this.d(var1);
               return;
            } else {
               if (this.b(y.g, y.h, this.t)) {
                  this.p = 0;
                  super.drawFlags |= 8388608;
                  return;
               }

               this.a(4096, true, true, 2139062143);
               return;
            }
         case 3:
            this.setAnim(10, 0);
            this.t = this.u = 0;
            if (y.b(this.g, this.h, y.t)) {
               this.p = 0;
               super.drawFlags |= 8388608;
               y.setAnim(176, 128);
               return;
            }

            y.a(896, true, true, 3360);
            return;
         case 4:
            this.setAnim(10, 0);
            this.t = this.u = 0;
            if (y.b(this.g, this.h, y.t)) {
               if (c(y.g - this.g, y.h - this.h) <= 13516) {
                  this.F.s[7] = 0;
                  y.F = this.F;
                  this.F.p = 1;
                  this.F.b(y);
                  this.F.s[9] = (y.drawFlags & 1) == 0 ? 0 : 1;
                  this.F.s[6] = ((y.drawFlags & 1) == 0 ? -1 : 1) * (Math.abs(this.s[3]) % GameLib.ANGLE_90);
                  this.F.s[6] = this.F.s[6] << 8;
                  y.p = 7;
                  y.setAnim(81, 0);
                  this.F.C();
                  this.p = 0;
                  super.drawFlags |= 8388608;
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
      if (var0 > GameLib.ANGLE_90) {
         var1 = GameLib.ANGLE_180 - var1;
      }

      int var2;
      return (var2 = var1 * 12 / GameLib.ANGLE_90) / 2 + var2 % 2;
   }

   private void ae() {
      if (a(y, this.s)) {
         this.s[7] = 0;

         for (int var1 = 0; var1 < Game.K; var1++) {
            Actor var2;
            if ((var2 = Game.G[var1]).l == 65542 && var2.s[16] == this.m) {
               this.s[7]++;
            }
         }
      }

      switch (this.p) {
         case 0:
            this.setAnim(0, 0);
            if (!a(y, this.s)) {
               this.s[11] = 0;
               return;
            }

            this.s[11] = 1;
            this.s[6] = 0;
            if (this.s[13] != 100 && this.s[15] == 1) {
               return;
            }

            for (int var3 = 0; var3 < Game.K; var3++) {
               Actor var4;
               if ((var4 = Game.G[var3]).l == 65542 && var4.s[16] == this.m && var4.s[17] == this.s[4]) {
                  if (var4.s[17] == this.s[4]) {
                     this.s[6] = 1;
                  }

                  if (!var4.E()) {
                     if (var4.s[21] > 0 && this.s[15] == 0) {
                        this.s[15] = 1;
                        return;
                     }

                     ag = var4;
                     this.g = ag.g;
                     this.h = ag.h - 5120;
                     this.setAnim(0, 0);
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
            if (this.o() == this.getAFrameCount() - 1) {
               this.setAnim(1, 0);
               ag.m();
               boolean var5 = (ag.drawFlags & 1) == 0;
               if (y.g - ag.g < 0 && var5 || y.g - ag.g > 0 && !var5) {
                  ag.setAnim(ag.s[9], 0);
                  ag.p = 2;
               }

               this.p = 2;
               return;
            }
            break;
         case 2:
            if (this.o() == this.getAFrameCount() - 1) {
               this.p = 0;
               return;
            }
            break;
         case 3:
            this.s[13] = this.s[13] - 8;
            if (this.s[13] <= 0 || this.s[15] != 1) {
               Game.b(this);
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
               y.setAnim(80, 128);
               y.i(20, 0);
               y.F = null;
            }
      }

      switch (this.p) {
         case 0:
            this.setAnim(0, 0);
            if (a(y, this.s)) {
               this.setAnim(1, 0);
               this.p = 1;
               return;
            }
            break;
         case 1:
            if (this.ad) {
               this.setAnim(3, 6);
               this.p = 2;
               super.drawFlags |= Integer.MIN_VALUE;
               return;
            }
            break;
         case 2:
            if (a(this.g, this.h, Game.A)) {
               Game.a(1, 1, 3);
            }

            if ((super.drawFlags & 1) != 0) {
               this.t -= 1024;
            } else {
               this.t += 1024;
            }

            this.u += 768;
            if (a(this.g, this.h, Game.z)) {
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

            if (GameLib.abs(this.t) > 620) {
               this.setAnim(4, 6);
            }

            this.G();
            if (this.P >= 0 && this.Q >= 0) {
               short var2 = this.Q;
               short var3 = this.P;
               int var5 = e(var3, var2);
               boolean var6 = (super.drawFlags & 1) == 0;
               boolean var10001;
               switch (var5) {
                  case 1:
                  case 3:
                     if (!this.T) {
                        var10001 = !var6;
                        break;
                     }
                  default:
                     var10001 = var6;
                     break;
                  case 2:
                  case 4:
                     var10001 = this.T ? !var6 : var6;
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

   void a(Actor var1, int var2) {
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
            if (y.getAnim() == 6) {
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

            int var8 = this.s[1] > 3 ? 19 : 39;
            if (this.p == 30) {
               this.setAnim(32, 128);
               return;
            }

            B.setAnim(var8, 128);
            return;
         case 56:
            return;
         case 65538:
            if (var2 != 1 && var2 != 0) {
               Game.a(3, 3, 7);
               Game.m(300);
            } else {
               this.setAnim(this.s[1] + 1, 128);
               Game.a(3, 3, 7);
               Game.m(300);
               this.v &= -262145;
            }

            this.B(var2);
            return;
         case 65539:
            if (y.getAnim() == 6 && y.u > 0) {
               y.u = -y.u;
            }

            this.s[1]--;
            this.setAnim(12, 128);
            break;
         case 65542:
            if (this.p != 16 && this.p != 32 && this.p != 256 && this.getAnim() != 72) {
               if ((var2 != 0 || ag() || this.s[21] > 0) && var2 != 4) {
                  if (var2 != 1 && !ag() && this.s[8] != 33) {
                     if (var2 == 2) {
                        this.c((y.drawFlags & 1) == 0);
                        if ((this.I & 128) != 0 && this.s[18] >= 1) {
                           if (y.getAnim() == 230 && this.getAnim() != this.s[22]) {
                              this.setAnim(this.s[22], 130);
                              this.s[18]--;
                           } else if (y.getAnim() == 231 && this.getAnim() != this.s[23]) {
                              this.setAnim(this.s[23], 130);
                              this.s[18]--;
                           } else if (y.getAnim() == 232 && this.getAnim() != this.s[24]) {
                              this.setAnim(this.s[24], 130);
                              this.s[18]--;
                           } else if (this.getAnim() != this.s[15] && (y.getAnim() == 226 || y.getAnim() == 227 || y.getAnim() == 228 || y.getAnim() == 229)) {
                              this.setAnim(this.s[15], 130);
                              this.s[18]--;
                           }
                        } else if (this.s[18] >= 1) {
                           if (y.getAnim() == 226 && this.getAnim() != 9) {
                              this.setAnim(9, 130);
                              this.s[18]--;
                           } else if (y.getAnim() == 227 && this.getAnim() != 10) {
                              this.setAnim(10, 130);
                              this.s[18]--;
                           } else if (y.getAnim() == 228 && this.getAnim() != 11) {
                              this.setAnim(11, 130);
                              this.s[18]--;
                           } else if (y.getAnim() == 229 && this.getAnim() != 12) {
                              this.setAnim(12, 130);
                              this.s[18]--;
                           } else if (y.getAnim() == 232) {
                              this.s[18] = 0;
                           }
                        }

                        if (y.getAnim() != 226 && y.getAnim() != 227 && y.getAnim() != 228 && y.getAnim() != 229) {
                           y.y(0);
                        }

                        if (a(G, 0, G, 4)) {
                           boolean var4 = false;
                           int var5 = (this.h + this.r[1] - 256) / 4096;
                           if ((y.drawFlags & 1) != 0) {
                              if (this.g > G[0] + 256) {
                                 do {
                                    this.g -= 1536;
                                 } while (Game.e((this.g + this.r[0]) / 4096, var5) != 1 && this.g >= G[0] + 256);

                                 this.g += 1536;
                              }
                           } else if (this.g < G[2] - 256) {
                              do {
                                 this.g += 1536;
                              } while (Game.e((this.g + this.r[2]) / 4096, var5) != 1 && this.g <= G[2] - 256);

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
                     if (var1.s[4] >= 3
                        && this.s[8] != 33
                        && y.getAnim() != 197
                        && y.getAnim() != 199
                        && y.getAnim() != 200
                        && y.getAnim() != 201
                        && y.getAnim() != 202) {
                        this.s[18] = 0;
                        this.t = this.t + (this.t * (var1.s[4] - 3) >> 2);
                        this.u = 640;
                     } else {
                        this.s[18]--;
                     }

                     if (y.getAnim() == 197) {
                        Game.a(3, 3, 7);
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

                     this.setAnim(this.s[15], 6);
                  }
               } else {
                  this.s[18] = 0;
                  if ((var1.l != 196608 || var1.getAnim() != 6) && var2 != 4) {
                     this.t = (var1.t * 6 / 5 << 3) / 10;
                     this.u = 1280;
                     this.setAnim(this.s[14], 6);
                  } else {
                     this.t = 0;
                     this.u = 0;
                     this.setAnim(this.s[12], 134);
                  }
               }

               if (this.s[18] >= 1) {
                  this.p = 256;
               } else {
                  this.p = 16;
                  this.s[18] = 0;
               }

               if (y.getAnim() == 6) {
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
               Game.a(1, -1, false);
               return;
            }

            return;
         case 65543:
            switch (this.s[1]) {
               case 1:
                  this.setAnim(9, 0);
                  if (y.s[13] < 0) {
                     y.s[13] = 0;
                  }

                  if (this.o == 29999) {
                     y.s[13] = y.s[13] + Player.ag;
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
                  this.setAnim(4, 0);
                  a((short)5);
                  y.s[15] = y.s[15] + 30;
                  if (y.s[15] > 100) {
                     y.s[15] = 100;
                  }
                  break;
               case 4:
                  this.setAnim(1, 0);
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
                  this.setAnim(11, 0);
                  a((short)12);
                  y.s[25] = 200;
                  Game.k(0);
                  Game.l(0);
                  Game.a(0, -1, false);
                  break;
               case 16:
                  this.setAnim(7, 0);
                  a((short)16);
                  y.s[24] = 1;
                  Game.a(1, -1, false);
                  break;
               case 32:
                  this.setAnim(14, 0);
                  a((short)15);
                  Game.k(0);
                  Game.l(0);
                  Game.a(0, -1, false);
                  y.s[14]++;
                  if (y.s[14] > 99) {
                     y.s[14] = 99;
                  }
            }

            this.p = 4;
            if (this.s[1] != 1) {
               Game.C++;
               return;
            }

            return;
         case 65545:
            this.u = 3840;
            this.t = var1.t;
            this.s[4] = 1;
            this.p = 2;
            Game.D++;
            Game.a(1, -1, false);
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
         a(1073741824, 7, 5, this.g >> 8, var2 >> 8, z.k, z.drawFlags);
      } else if (ag()) {
         a(1073741824, 7, 6, this.g >> 8, var2 >> 8, this.k + 1, super.drawFlags);
      } else if (this.l == 65539) {
         a(1073741824, 7, 7, this.g >> 8, var2 >> 8, this.k + 1, super.drawFlags);
      } else {
         a(1073741824, 7, 5, this.g >> 8, var2 >> 8, this.k + 1, super.drawFlags);
      }
   }

   private static boolean ag() {
      return y.getAnim() == 197
         || y.getAnim() == 198
         || y.getAnim() == 199
         || y.getAnim() == 200
         || y.getAnim() == 201
         || y.getAnim() == 202
         || y.getAnim() == 181
         || y.getAnim() == 182;
   }

   private void ah() {
      switch (this.p) {
         case 0:
            this.setAnim(3, 0);
            if (b(y, this)) {
               this.setAnim(4, 0);
               this.p = 1;
               return;
            }
            break;
         case 1:
            if (this.ad) {
               Game.a(1, -1, false);
               Z = 1;
               y.d(this.g, this.h, 10);
               this.p = 2;
               return;
            }
            break;
         case 2:
            Game.b(this);
      }
   }

   private void ai() {
      switch (this.p) {
         case 0:
            this.setAnim(this.s[1], 0);
            if (a(this, y)) {
               this.setAnim(this.s[1] + 1, 128);
               this.p = 1;
               Game.q();
               return;
            }
            break;
         case 1:
            if (this.ad) {
               this.setAnim(this.s[1] + 2, 128);
               this.p = 2;
               Game.I[this.x][8] = (short)(this.s[1] + 2);
               aa = this.x;
               return;
            }
            break;
         case 2:
            this.setAnim(2, 0);
      }
   }

   private void aj() {
      this.p();
      int[] var1 = new int[4];
      int var2 = this.t;
      int var3 = this.u;
      switch (this.p) {
         case 0:
            if (this.s[4] == 1) {
               this.t = this.s[6];
               this.u = 0;
            } else {
               this.t = 0;
               this.u = this.s[6];
            }

            this.setAnim(0, 6);
            this.p = 1;
            break;
         case 1:
            this.g = this.g + this.t;
            this.h = this.h + this.u;
            int var4 = this.g;
            int var5 = this.h;
            var1[0] = this.g + this.r[0];
            var1[1] = this.h + this.r[1];
            var1[2] = this.g + this.r[2];
            var1[3] = this.h + this.r[3];
            if (this.s[4] == 1) {
               if (var1[0] <= this.s[0]) {
                  this.g = this.s[0] - this.r[0];
                  var2 = this.t - (var4 - this.g);
                  this.t = -this.t;
               } else if (var1[2] >= this.s[2]) {
                  this.g = this.s[2] - this.r[2];
                  var2 = this.t - (var4 - this.g);
                  this.t = -this.t;
               }
            } else if (var1[1] <= this.s[1]) {
               this.h = this.s[1] - this.r[1];
               var3 = this.u - (var5 - this.h);
               this.u = -this.u;
            } else if (var1[3] >= this.s[3]) {
               this.h = this.s[3] - this.r[3];
               var3 = this.u - (var5 - this.h);
               this.u = -this.u;
            }
      }

      if (y.F == this) {
         y.g += var2;
         y.h += var3;
         y.p();
      }

      int[] var7 = new int[4];
      int[] var8 = new int[4];
      if (this.s[4] == 1) {
         var7[0] = this.s[0];
         var7[1] = this.s[1];
         var7[2] = this.g + this.r[0];
         var7[3] = this.s[3];
         var8[0] = this.g + this.r[2];
         var8[1] = this.s[1];
         var8[2] = this.s[2];
         var8[3] = this.s[3];
         if (a(y.g, y.h - 3840, var7) && var7[2] - var7[0] <= 2560 || a(y.g, y.h - 3840, var8) && var8[2] - var8[0] <= 2560) {
            y.setAnim(80, 128);
            Game.a(1, -1, false);
            y.i(20, 0);
            y.F = null;
            return;
         }
      } else {
         var7[0] = this.s[0];
         var7[1] = this.s[1];
         var7[2] = this.s[2];
         var7[3] = this.h + this.r[1];
         var8[0] = this.s[0];
         var8[1] = this.h + this.r[3];
         var8[2] = this.s[2];
         var8[3] = this.s[3];
         if (a(y, var7) && var7[3] - var7[1] <= 7680 || a(y, var8) && var8[3] - var8[1] <= 7680) {
            y.setAnim(80, 128);
            Game.a(1, -1, false);
            y.i(20, 0);
            y.F = null;
         }
      }
   }

   static void u(int var0) {
      A.g = Game.X[var0].g;
      A.h = Game.X[var0].h;
      A.p = 13;
      A.s[10] = 1;
   }

   private void ak() {
      switch (this.p) {
         case 0:
            this.setAnim(1, 0);
            this.p = 1;
            return;
         case 1:
            if (this.ad) {
               if (Game.E[4] != null) {
                  short[] var2;
                  (var2 = new short[1])[0] = (short)(this.h >> 8);
                  a(64, 4, this.g >> 8, Game.z[1] >> 8, var2).m();
               }

               this.s[0]--;
               if (this.s[0] > 0) {
                  this.g = y.g;
                  this.h = y.h;
                  this.p = 0;
                  return;
               } else {
                  Game.b(this);
               }
            }
      }
   }

   private void al() {
      switch (this.p) {
         case 0:
            this.setAnim(99, 14);
            this.p = 1;
            return;
         case 1:
            this.h += 6144;
            if (a(this, y) || this.h >= this.s[0] << 8) {
               a(49, 21, 0, this.g >> 8, this.h >> 8, 30, 0);
               Game.b(this);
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
               this.setAnim(9, 6);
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
               this.setAnim(10, 0);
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
            if (!a(this.g, this.h, Game.z) || this.u()) {
               this.p = 4;
               return;
            }
            break;
         case 4:
            Game.b(this);
            break;
         case 5:
            return;
      }
   }

   static {
      int[] var10000 = new int[]{1, 2, 1, 2, 1, 1, 2, 2};
   }
}
