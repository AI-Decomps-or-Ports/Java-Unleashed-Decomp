import javax.microedition.lcdui.Graphics;

public class Actor extends Entity {
   int xFixed;
   int yFixed;
   int i;
   int j;
   byte layer;
   int type;
   short actorId = 999;
   int visibilityFlags;
   int uniqueId = -1;
   int state;
   int q;
   private int ab = 1;
   int[] bbox;
   int[] params;
   private boolean ac;
   int velX;
   int velY;
   int flags;
   byte poolIndex = -1;
   short dynamicSlot = -1;
   private boolean ad;
   static Player player;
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
   private static int[] tempRect = new int[4];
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

   public final void resetActor() {
      this.reset();
      this.xFixed = 0;
      this.yFixed = 0;
      this.i = 0;
      this.j = 0;
      this.layer = 0;
      this.type = 0;
      this.actorId = 999;
      this.visibilityFlags = 0;
      this.uniqueId = -1;
      this.state = 0;
      this.q = 0;
      this.ab = 1;
      this.bbox = null;
      this.params = null;
      this.ac = false;
      this.velX = 0;
      this.velY = 0;
      this.flags = 0;
      this.poolIndex = -1;
      this.dynamicSlot = -1;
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

   static void clearStaticActors() {
      player = null;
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

   final int[] saveState() {
      int var1 = this.params != null ? this.params.length : 0;
      int[] var2;
      (var2 = new int[var1 + 11])[0] = this.uniqueId;
      var2[1] = this.xFixed;
      var2[2] = this.yFixed;
      var2[3] = this.i;
      var2[4] = this.j;
      var2[5] = super.drawFlags;
      var2[6] = this.state;
      if (this.type == 40) {
         var2[6] = 0;
      }

      var2[7] = this.q;
      var2[9] = this.getAnim();
      var2[10] = this.getAFrame();

      for (int var3 = 0; var3 < var1; var3++) {
         var2[var3 + 11] = this.params[var3];
      }

      return var2;
   }

   final void loadState(int[] var1) {
      this.xFixed = var1[1];
      this.yFixed = var1[2];
      this.i = var1[3];
      this.j = var1[4];
      super.drawFlags = var1[5];
      this.state = var1[6];
      this.q = var1[7];
      this.setAnim(var1[9], 0);
      int var2 = this.params != null ? this.params.length : 0;

      for (int var3 = 0; var3 < var2; var3++) {
         this.params[var3] = var1[var3 + 11];
      }
   }

   final void updateVisibility() {
      this.visibilityFlags = 0;
      if (player.xFixed - this.xFixed <= Game.viewWidth << 8 && player.xFixed - this.xFixed >= -(Game.viewWidth << 8)) {
         if (this.type == 44 && this.state == 0) {
            this.setAnim(this.params[0], 0);
         }

         if (this.type != 37
            && this.type != 38
            && this.type != 40
            && this.type != 39
            && this.type != 43
            && this.type != 57
            && this.type != 47
            && this.type != 48) {
            if (super.sprite != null) {
               try {
                  super.sprite
                     .getAFrameRect(
                        GameLib.atLeastZero(this.getAnim(), 0),
                        GameLib.atLeastZero(this.o(), 0),
                        super.sprite.getFrameRectCount(super.sprite.getAFrameFrame(GameLib.atLeastZero(this.getAnim(), 0), GameLib.atLeastZero(this.o(), 0)))
                           - 1,
                        tempRect,
                        super.drawFlags
                     );
                  tempRect[2] = tempRect[2] + tempRect[0];
                  tempRect[3] = tempRect[3] + tempRect[1];
                  tempRect[0] = this.xFixed + (tempRect[0] << 8);
                  tempRect[2] = this.xFixed + (tempRect[2] << 8);
                  tempRect[1] = this.yFixed + (tempRect[1] << 8);
                  tempRect[3] = this.yFixed + (tempRect[3] << 8);
               } catch (Exception var4) {
                  System.out.println("error in screen test act id = " + this.actorId);
                  var4.printStackTrace();
               }
            }
         } else {
            int[] var1 = this.p();

            for (int var2 = 0; var2 < tempRect.length; var2++) {
               tempRect[var2] = var1[var2];
            }
         }

         if (rectsOverlap(tempRect, Game.updateRect)) {
            this.visibilityFlags |= 1;
         }

         if (pointInRect(this.xFixed, this.yFixed, Game.nearRect)) {
            this.visibilityFlags |= 2;
         }

         if ((this.type == 47 || this.type == 43 || this.type == 57 || this.type == 48 || this.type == 40) && rectsOverlap(tempRect, Game.nearRect)) {
            this.visibilityFlags |= 2;
            if (this.type == 43 || this.type == 57) {
               this.visibilityFlags |= 1;
            }
         }
      }
   }

   public static boolean n(int var0) {
      if (var0 == 1) {
          return true;
      } else {
          return false;
      }
   }

   public static boolean o(int var0) {
      if (var0 == 0) {
          return true;
      } else {
          return false;
      }
   }

   static final boolean pointInRect(int var0, int var1, int var2, int var3, int var4, int var5) {
      if (between(var0, var2, var4) && between(var1, var3, var5)) {
          return true;
      } else {
          return false;
      }
   }

   public static final boolean pointInRect(int var0, int var1, int[] var2) {
      if (between(var0, var2[0], var2[2]) && between(var1, var2[1], var2[3])) {
          return true;
      } else {
          return false;
      }
   }

   private static boolean rectsOverlap(int[] var0, int[] var1) {
       if (!(var0[0] <= var1[2] && var0[2] >= var1[0] && var0[1] <= var1[3] && var0[3] >= var1[1])) {
           return false;
       } else {
           return true;
       }
   }

   static final boolean rectsOverlap(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
       if (!(var0 <= var6 && var2 >= var4 && var1 <= var7 && var3 >= var5)) {
           return false;
       } else {
           return true;
       }
   }

   private static boolean movingActorsOverlap(Actor var0, Actor var1) {
      int var2 = 0;
      int var3 = 0;
      int var4 = 0;
      int var5 = 0;
      int var6 = 0;
      int var7 = 0;
      int var8 = 0;
      int var9 = 0;
      if (var0.velX >= 0) {
         var3 = var0.velX;
      } else {
         var2 = var0.velX;
      }

      if (var0.velY >= 0) {
         var5 = var0.velY;
      } else {
         var4 = var0.velY;
      }

      if (var1.velX >= 0) {
         var7 = var1.velX;
      } else {
         var6 = var1.velX;
      }

      if (var1.velY >= 0) {
         var9 = var1.velY;
      } else {
         var8 = var1.velY;
      }

      return rectsOverlap(
         var0.bbox[0] + var0.xFixed + var2,
         var0.bbox[1] + var0.yFixed + var4,
         var0.bbox[2] + var0.xFixed + var3,
         var0.bbox[3] + var0.yFixed + var5,
         var1.bbox[0] + var1.xFixed + var6,
         var1.bbox[1] + var1.yFixed + var8,
         var1.bbox[2] + var1.xFixed + var7,
         var1.bbox[3] + var1.yFixed + var9
      );
   }

   private static boolean actorOverlapsRect(Actor var0, int[] var1) {
      return rectsOverlap(
         var0.bbox[0] + var0.xFixed, var0.bbox[1] + var0.yFixed, var0.bbox[2] + var0.xFixed, var0.bbox[3] + var0.yFixed, var1[0], var1[1], var1[2], var1[3]
      );
   }

   private static boolean actorOriginInside(Actor var0, Actor var1) {
      return pointInRect(
         var0.xFixed, var0.yFixed, var1.xFixed + var1.bbox[0], var1.yFixed + var1.bbox[1], var1.xFixed + var1.bbox[2], var1.yFixed + var1.bbox[3]
      );
   }

   private boolean containsPlayer() {
      return pointInRect(player.xFixed, player.yFixed, this.bbox);
   }

   private static boolean a(int[] var0, int var1, int[] var2, int var3) {
      if (var0[0] <= var2[6] && var2[4] <= var0[2] && var0[1] <= var2[7] && var2[5] <= var0[3]) {
          return true;
      } else {
          return false;
      }
   }

   private static boolean between(int var0, int var1, int var2) {
      if (var1 < var2) {
          if (var0 >= var1 && var0 <= var2) {
              return true;
          } else {
              return false;
          }
      } else {
          if (var0 >= var2 && var0 <= var1) {
              return true;
          } else {
              return false;
          }
      }
   }

   private static boolean betweenWithMargin(int var0, int var1, int var2, int var3) {
      if (var1 < var2) {
          if (var0 >= var1 - var3 && var0 <= var2 + var3) {
              return true;
          } else {
              return false;
          }
      } else {
          if (var0 >= var2 - var3 && var0 <= var1 + var3) {
              return true;
          } else {
              return false;
          }
      }
   }

   public static final int approxDistance(int var0, int var1) {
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

   public boolean isPressingForward(boolean var1) {
      int var2 = var1 ? Game.keysPressed : Game.keysHeld;
      if ((super.drawFlags & 1) == 0) {
          if ((var2 & 4242) != 0) {
              return true;
          } else {
              return false;
          }
      } else {
          if ((var2 & 8776) != 0) {
              return true;
          } else {
              return false;
          }
      }
   }

   public boolean isPressingBackward(boolean var1) {
      int var2 = var1 ? Game.keysPressed : Game.keysHeld;
      if ((super.drawFlags & 1) != 0) {
          if ((var2 & 4242) != 0) {
              return true;
          } else {
              return false;
          }
      } else {
          if ((var2 & 8776) != 0) {
              return true;
          } else {
              return false;
          }
      }
   }

   Actor() {
      this.bbox = new int[4];
      if ((this.type & 2097152) == 0) {
         super.drawFlags = 33554432;
         this.I = 123;
         this.flags |= Integer.MIN_VALUE;
      }
   }

   static Actor createDynamicActor(int var0, int var1, int var2, int var3, short[] var4) {
      try {
         int var5 = -1;
         short[] var6 = null;
         if (var4 != null) {
            (var6 = new short[var4.length + 5 + 2])[0] = 2;
            var6[1] = (short)(20000 + (short)(Game.nextDynamicActorId++));
            var6[2] = (short)var1;
            var6[3] = var6[1];
            var6[4] = (short)var2;
            var6[5] = (short)var3;
            var6[6] = 1;

            for (int var7 = 7; var7 < var6.length; var7++) {
               var6[var7] = var4[var7 - 5 - 2];
            }

            for (int var8 = 0; var8 < 30; var8++) {
               if (Game.dynamicActorParams[var8] == null) {
                  Game.dynamicActorParams[var8] = var6;
                  var5 = var8;
                  Game.dynamicActorCount++;
                  break;
               }
            }

            if (var5 == -1) {
               System.out.println(" dynamic actor out of range 30");
            }
         }

         byte var9;
         if ((var9 = Game.findFreeActorSlot()) == -1) {
            System.out.println(" error when createDynamicActor no available actor can get");
            return null;
         } else {
            Actor var10;
            (var10 = Game.actorPool[var9]).resetActor();
            var10.poolIndex = var9;
            var10.dynamicSlot = (short)var5;
            var10.xFixed = var2 << 8;
            var10.yFixed = var3 << 8;
            var10.sprite = getSprite(var1);
            var10.type = var0;
            var10.bbox = new int[4];
            if (var6 != null) {
               var10.uniqueId = var6[1];
            }

            var10.initFromParams(var4);
            Game.addLevelActor(var10);
            return var10;
         }
      } catch (Exception var11) {
         System.out.println(" err in create dynamic actor");
         return null;
      }
   }

   static Actor initActor(Actor var0, int var1, int var2, int var3, int var4, short[] var5) {
      var0.xFixed = var3 << 8;
      var0.yFixed = var4 << 8;
      var0.sprite = getSprite(var2);
      var0.type = var1;
      var0.bbox = new int[4];
      var0.initFromParams(var5);
      Game.addLevelActor(var0);
      return var0;
   }

   Actor(int var1, int var2, int var3, int var4) {
      this.bbox = new int[4];
      this.xFixed = var2 << 8;
      this.yFixed = var3 << 8;
      this.layer = (byte)var4;
      this.type = 99;
      super.sprite = getSprite(var1);
      super.drawFlags = -2147483616;
   }

   private void initFromParams(short[] var1) {
      int[] var2 = null;
      if (var1 != null) {
         var2 = new int[var1.length];

         for (int var3 = 0; var3 < var1.length; var3++) {
            var2[var3] = var1[var3];
         }
      }

      switch (this.type) {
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
            switch (this.type) {
               case Integer.MIN_VALUE:
               case 41:
               case 51:
               case 62:
                  this.v(var4[0]);
                  this.params = var4;
                  this.layer = (byte)this.params[2];
                  if (this.type != 51) {
                     return;
                  }

                  if (this.params[1] != 0) {
                     this.state = 2;
                     return;
                  }

                  this.state = 0;
                  break;
               case 37:
               case 38:
               case 39:
               case 40:
                  this.params = var4;
                  this.p();
                  return;
               case 42:
                  int[] var10 = var4;
                  Actor var11 = this;
                  this.params = new int[11];

                  for (int var12 = 0; var12 < var10.length; var12++) {
                     var11.params[var12] = var10[var12];
                  }

                  var11.layer = (byte)var10[2];
                  var11.params[9] = var10[5];
                  var11.params[7] = var11.params[3] - 1;
                  this.flags |= 270336;
                  return;
               case 44:
                  this.params = new int[10];

                  for (int var13 = 0; var13 < var4.length; var13++) {
                     var5.params[var13] = var4[var13];
                  }

                  var5.params[4] = var5.params[4] << 8;
                  var5.params[6] = var5.params[6] << 8;
                  var5.params[7] = var5.xFixed;
                  var5.params[8] = var5.yFixed;
                  var5.layer = 9;
                  var5.flags |= 1;
                  if (var5.params[0] == 15) {
                     var5.drawFlags |= 1073741824;
                  }

                  return;
               case 45:
                  this.state = 1;
                  this.params = new int[4];
                  this.params[0] = var4[1];
                  this.params[1] = this.xFixed;
                  this.params[2] = this.yFixed;
                  this.params[3] = 0;
                  this.layer = (byte)var4[2];
                  this.flags |= 1;
                  return;
               case 48:
                  this.state = 0;
                  this.params = new int[16];
                  this.params[0] = this.xFixed - ((var4[1] << 8) + (var4[3] << 8)) / 2;
                  this.params[1] = this.yFixed - ((var4[2] << 8) + (var4[4] << 8)) / 2;
                  this.params[2] = this.params[0] + (var4[3] << 8);
                  this.params[3] = this.params[1] + (var4[4] << 8);
                  this.params[4] = 1;
                  this.params[6] = 0;
                  this.params[5] = var4[5];
                  this.params[8] = 88;
                  this.params[9] = 39;
                  this.params[10] = 0;
                  this.params[11] = 0;
                  this.params[12] = 88;
                  this.params[13] = 0;
                  this.params[14] = 0;
                  this.params[15] = 0;
                  this.layer = (byte)var4[6];
                  D = this;
                  return;
               case 50:
                  this.state = 0;
                  this.params = new int[4];
                  this.params[0] = this.xFixed + (var4[1] << 8);
                  this.params[1] = this.yFixed + (var4[2] << 8);
                  this.params[2] = this.params[0] + (var4[3] << 8);
                  this.params[3] = this.params[1] + (var4[4] << 8);
                  this.layer = (byte)var4[5];
                  this.I = 115;
                  super.drawFlags |= 1073741824;
                  return;
               case 52:
                  this.state = 0;
                  this.v(var4[0]);
                  this.params = var4;
                  this.layer = (byte)this.params[2];
                  return;
               case 53:
                  this.state = 0;
                  this.params = new int[7];
                  this.params[0] = this.xFixed + (var4[1] << 8);
                  this.params[1] = this.yFixed + (var4[2] << 8);
                  this.params[2] = this.params[0] + (var4[3] << 8);
                  this.params[3] = this.params[1] + (var4[4] << 8);
                  this.params[4] = var4[5];
                  this.params[5] = var4[6];
                  if (this.params[5] == 0) {
                     this.params[6] = -(var4[7] << 8);
                  } else {
                     this.params[6] = var4[7] << 8;
                  }

                  this.layer = (byte)var4[8];
                  return;
               case 54:
                  this.v(var4[0]);
                  this.params = new int[var4.length];
                  System.arraycopy(var4, 0, this.params, 0, var4.length);
                  this.state = 0;
                  return;
               case 55:
                  this.state = 0;
                  this.params = new int[30];
                  this.params[0] = var4[1];
                  this.layer = 19;
                  this.I = 82;
                  super.drawFlags |= 1073741824;
                  super.drawFlags |= Integer.MIN_VALUE;
                  this.params[1] = 6;
                  this.params[25] = 0;
                  return;
               case 56:
                  this.v(var4[0]);
                  this.params = new int[var4.length];
                  System.arraycopy(var4, 0, this.params, 0, var4.length);
                  this.layer = (byte)var4[2];
                  this.state = 0;
                  super.drawFlags |= 1073741824;
                  return;
               case 58:
               case 59:
               case 65540:
                  this.state = 1;
                  this.params = new int[var4.length];
                  System.arraycopy(var4, 0, this.params, 0, var4.length);
                  return;
               case 60:
                  this.state = 0;
                  this.params = new int[var4.length];
                  System.arraycopy(var4, 0, this.params, 0, var4.length);
                  return;
               case 61:
                  this.v(var4[0]);
                  this.params = new int[4];
                  System.arraycopy(var4, 0, this.params, 0, var4.length);
                  this.layer = -10;
                  this.params[2] = this.xFixed >> 8;
                  this.params[3] = this.yFixed >> 8;
                  return;
               case 63:
                  this.state = 0;
                  this.params = new int[1];
                  this.params[0] = var4[0];
                  this.layer = 30;
                  return;
               case 64:
                  this.state = 0;
                  this.params = new int[1];
                  this.params[0] = var4[0];
                  this.layer = 30;
                  return;
               case 65:
                  this.I = 115;
                  break;
               case 65537:
                  this.params = new int[10];
                  this.params[0] = var4[1];
                  this.params[1] = var4[2] * 95 / 100;
                  this.params[2] = var4[3] * 95 / 100;
                  this.params[8] = var4[5];
                  this.params[9] = var4[6];
                  this.v(var4[0]);
                  if ((this.params[0] < 0 || this.params[0] > 7)
                     && (this.params[0] < 16 || this.params[0] > 23)
                     && (this.params[0] < 57 || this.params[0] > 64)
                     && this.params[0] != 54
                     && this.params[0] != 55) {
                     if (this.params[0] >= 32 && this.params[0] <= 39) {
                        this.params[3] = 60 + (this.params[0] - 32);
                        if (this.params[2] > 0) {
                           this.params[3] = 66;
                        }

                        if (this.params[1] < 0) {
                           this.params[3] = 64;
                        }

                        this.params[4] = this.params[0];
                        this.params[5] = 16;
                     } else if (this.params[0] >= 40 && this.params[0] <= 47) {
                        this.params[3] = 4;
                        this.params[4] = this.params[0];
                        this.params[5] = 0;
                     }
                  } else {
                     if (this.params[0] >= 0 && this.params[0] <= 7) {
                        this.params[3] = 52 + this.params[0];
                     } else if (this.params[0] >= 16 && this.params[0] <= 23) {
                        this.params[3] = 52 + (this.params[0] - 16);
                     } else if (this.params[0] >= 57 && this.params[0] <= 64) {
                        this.params[3] = 52 + (this.params[0] - 57);
                     } else if (this.params[0] == 54 || this.params[0] == 55) {
                        this.params[3] = 54;
                     }

                     if (this.params[0] != 54 && this.params[0] != 55) {
                        this.params[4] = this.params[0] + 8;
                     } else {
                        this.params[4] = this.params[0];
                     }

                     this.params[5] = 16;
                     if (this.params[0] == 16 || this.params[0] == 20) {
                        this.params[3] = 4;
                        this.params[5] = 0;
                     }
                  }

                  this.params[6] = 1;
                  this.layer = (byte)var4[4];
                  return;
               case 65538:
                  this.v(var4[0]);
                  this.params = new int[var4.length];
                  System.arraycopy(var4, 0, this.params, 0, var4.length);
                  this.state = 0;
                  super.drawFlags |= 1073741824;
                  this.flags |= 262144;
                  return;
               case 65539:
                  this.state = 0;
                  this.params = new int[30];
                  this.params[0] = var4[1];
                  this.layer = 19;
                  this.I = 82;
                  this.params[25] = 0;
                  return;
               case 65542:
                  this.state = 1024;
                  this.v(var4[0]);
                  this.params = new int[25];
                  this.params[0] = this.xFixed + (var4[2] << 8);
                  this.params[1] = this.yFixed + (var4[3] << 8);
                  this.params[2] = this.params[0] + (var4[4] << 8);
                  this.params[3] = this.params[1] + (var4[5] << 8);
                  int var8 = this.params[0] + 12288;
                  int var9 = this.params[2] - 12288;
                  if (var8 < var9) {
                     this.params[4] = var8;
                     this.params[5] = var9;
                  } else {
                     this.params[4] = this.params[0];
                     this.params[5] = this.params[2];
                  }

                  this.params[6] = 0;
                  this.params[7] = this.yFixed;
                  this.params[16] = var4[7];
                  this.params[17] = var4[8];
                  this.params[18] = var4[9];
                  this.params[21] = 0;
                  switch (var4[1]) {
                     case 0:
                        this.params[8] = 0;
                        this.params[9] = 1;
                        this.params[10] = 2;
                        this.params[11] = 3;
                        this.params[12] = 4;
                        this.params[13] = 5;
                        this.params[14] = 6;
                        this.params[15] = 8;
                        this.params[22] = 13;
                        this.params[23] = 14;
                        this.params[24] = 15;
                     default:
                        if (this.params[18] > 3) {
                           this.I |= 128;
                        }

                        this.layer = (byte)var4[6];
                        this.flags |= 2359296;
                        return;
                  }
               case 65543:
                  this.state = 1;
                  this.v(var4[0]);
                  this.params = new int[10];
                  this.params[0] = var4[1];
                  this.params[1] = 0;
                  this.params[2] = 0;
                  this.params[3] = 0;
                  this.params[4] = 256;
                  this.params[5] = 0;
                  this.params[6] = 0;
                  if (var4.length > 3) {
                     this.params[7] = var4[3];
                     this.params[8] = var4[4];
                     this.params[9] = var4[5];
                  }

                  this.layer = (byte)var4[2];
                  return;
               case 65545:
                  this.state = 1;
                  this.v(var4[0]);
                  this.params = new int[5];
                  this.params[0] = this.xFixed + (var4[2] << 8);
                  this.params[1] = this.yFixed + (var4[3] << 8);
                  this.params[2] = this.params[0] + (var4[4] << 8);
                  this.params[3] = this.params[1] + (var4[5] << 8);
                  this.params[4] = 0;
                  this.layer = (byte)var4[6];
                  return;
               case 65547:
                  super.drawFlags |= 1082130432;
                  z = this;
                  this.params = new int[5];
                  System.arraycopy(var4, 0, this.params, 0, var4.length);
                  this.layer = 21;
                  return;
               case 65548:
                  this.state = 1024;
                  this.v(var4[0]);
                  this.params = new int[25];
                  this.params[0] = this.xFixed + (var4[2] << 8);
                  this.params[1] = this.yFixed + (var4[3] << 8);
                  this.params[2] = this.params[0] + (var4[4] << 8);
                  this.params[3] = this.params[1] + (var4[5] << 8);
                  int var6 = this.params[0] + 12288;
                  int var7 = this.params[2] - 12288;
                  if (var6 < var7) {
                     this.params[4] = var6;
                     this.params[5] = var7;
                  } else {
                     this.params[4] = this.params[0];
                     this.params[5] = this.params[2];
                  }

                  this.params[6] = 0;
                  this.params[7] = this.yFixed;
                  this.params[16] = var4[7];
                  this.params[17] = var4[8];
                  this.params[18] = var4[9];
                  this.params[21] = 0;
                  switch (var4[1]) {
                     case 0:
                        this.params[8] = 0;
                        this.params[9] = 1;
                        this.params[10] = 2;
                        this.params[11] = 3;
                        this.params[12] = 4;
                        this.params[13] = 5;
                        this.params[14] = 8;
                        this.params[15] = 10;
                     default:
                        if (this.params[18] > 3) {
                           this.I |= 128;
                        }

                        this.layer = (byte)var4[6];
                        this.flags |= 2359296;
                        this.type = 65542;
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
         return;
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
      if (this.type == 40 && this.state == 1 && Game.y == this) {
         Game.y.state = 0;
         Game.y = null;
         this.A();
      }
   }

   private boolean E() {
      if ((super.drawFlags & 2097152) != 0) {
          return true;
      } else {
          return false;
      }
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
         return;
      } else {
         super.drawFlags &= -2;
      }
   }

   public final int o() {
      int var1;
      if ((var1 = this.getAFrame()) >= this.getAFrameCount()) {
          return this.getAFrameCount() - 1;
      } else {
          return var1;
      }
   }

   private void F() {
      if (!(this.getAnim() >= 0 && this.o() >= 0)) {
          return;
      }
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

   final int[] p() {
      if (this.type == 37 || this.type == 38) {
         this.bbox[0] = this.xFixed;
         this.bbox[1] = this.yFixed;
         this.bbox[2] = this.xFixed + (this.params[0] << 8);
         this.bbox[3] = this.yFixed + (this.params[1] << 8);
      } else if (this.type == 40) {
         this.bbox[0] = this.xFixed + (this.params[3] << 8);
         this.bbox[1] = this.yFixed + (this.params[4] << 8);
         this.bbox[2] = this.bbox[0] + (this.params[5] << 8);
         this.bbox[3] = this.bbox[1] + (this.params[6] << 8);
      } else if (this.type == 39) {
         this.bbox[0] = this.xFixed;
         this.bbox[1] = this.yFixed;
         this.bbox[2] = this.xFixed + 4096;
         this.bbox[3] = this.yFixed + 4096;
      } else if (this.type == 43 || this.type == 47 || this.type == 57 || this.type == 48) {
         this.bbox[0] = this.params[0];
         this.bbox[1] = this.params[1];
         this.bbox[2] = this.params[2];
         this.bbox[3] = this.params[3];
      } else if (super.sprite != null) {
         this.F();
         if (this.type != 196608
            && this.type != 44
            && this.type != 45
            && this.type != 65543
            && this.type != 65538
            && this.type != 65539
            && this.type != 53
            && this.type != 54
            && this.type != 65542
            && this.type != 55
            && this.type != 60
            && (this.flags & 524288) == 0) {
            super.sprite
               .getAFrameRect(
                  GameLib.atLeastZero(this.getAnim(), 0),
                  GameLib.atLeastZero(this.o(), 0),
                  super.sprite.getFrameRectCount(super.sprite.getAFrameFrame(GameLib.atLeastZero(this.getAnim(), 0), GameLib.atLeastZero(this.o(), 0))) - 1,
                  this.bbox,
                  super.drawFlags
               );
            this.bbox[2] = this.bbox[2] + this.bbox[0];
            this.bbox[3] = this.bbox[3] + this.bbox[1];
         } else {
            super.sprite.getAFrameRect(GameLib.atLeastZero(this.getAnim(), 0), GameLib.atLeastZero(this.o(), 0), 0, this.bbox, super.drawFlags);
            this.bbox[2] = this.bbox[2] + this.bbox[0];
            this.bbox[3] = this.bbox[3] + this.bbox[1];
            this.bbox[0] = this.bbox[0] - -(this.i >> 8);
            this.bbox[2] = this.bbox[2] - -(this.i >> 8);
            this.bbox[1] = this.bbox[1] - -(this.j >> 8);
            this.bbox[3] = this.bbox[3] - -(this.j >> 8);
         }

         this.bbox[0] = this.bbox[0] << 8;
         this.bbox[2] = this.bbox[2] << 8;
         this.bbox[1] = this.bbox[1] << 8;
         this.bbox[3] = this.bbox[3] << 8;
      }

      return this.bbox;
   }

   private void w(int var1) {
      if (super.sprite != null) {
         this.F();
         super.sprite.getAFrameRect(GameLib.atLeastZero(this.getAnim(), 0), GameLib.atLeastZero(this.o(), 0), var1, this.bbox, super.drawFlags);
         this.bbox[2] = this.bbox[2] + this.bbox[0];
         this.bbox[3] = this.bbox[3] + this.bbox[1];
         this.bbox[0] = this.bbox[0] - -(this.i >> 8);
         this.bbox[2] = this.bbox[2] - -(this.i >> 8);
         this.bbox[1] = this.bbox[1] - -(this.j >> 8);
         this.bbox[3] = this.bbox[3] - -(this.j >> 8);
         this.bbox[0] = this.bbox[0] << 8;
         this.bbox[2] = this.bbox[2] << 8;
         this.bbox[1] = this.bbox[1] << 8;
         this.bbox[3] = this.bbox[3] << 8;
      }
   }

   private void b(int[] var1) {
      if (super.sprite != null) {
         super.sprite.getAFrameBounds(var1, GameLib.atLeastZero(this.getAnim(), 0), GameLib.atLeastZero(this.o(), 0), 0, 0, super.drawFlags);
         var1[0] = this.xFixed + (var1[0] << 8);
         var1[2] = this.xFixed + (var1[2] << 8);
         var1[1] = this.yFixed + (var1[1] << 8);
         var1[3] = this.yFixed + (var1[3] << 8);
      }
   }

   private static Sprite getSprite(int var0) {
       if (!(var0 >= 0 && var0 <= 100)) {
           return null;
       } else {
           return Game.sprites[var0];
       }
   }

   private void a(int var1, boolean var2, int var3) {
      int var4 = this.velY;
      this.velY = this.velY + (this.velY >= 0 ? var1 : -var1);
      if (this.velY * var4 < 0) {
         this.velY = 0;
      }
   }

   public final void a(int var1, boolean var2, boolean var3, int var4) {
      if (!(var4 == 2139062143 || Math.abs(this.velX) <= var4)) {
          return;
      }
      if (var2) {
            if ((super.drawFlags & 1) == 0) {
               this.velX += var1;
               if (var3 && this.velX < 0) {
                  this.velX = 0;
               }
            } else {
               this.velX -= var1;
               if (var3 && this.velX > 0) {
                  this.velX = 0;
               }
            }
         } else if ((super.drawFlags & 1) == 0) {
            this.velX -= var1;
            if (var3 && this.velX < 0) {
               this.velX = 0;
            }
         } else {
            this.velX += var1;
            if (var3 && this.velX > 0) {
               this.velX = 0;
            }
         }
      if (var4 != 2139062143) {
            if (this.velX > var4) {
               this.velX = var4;
            }

            if (this.velX < -var4) {
               this.velX = -var4;
            }
         }
   }

   void q() {
      if (Game.c(this)) {
         if (!this.t()) {
            switch (this.type) {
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
                  Actor var34;
                  if ((var34 = this).s()) {
                     Game.b(var34);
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
                  Actor var24 = this;
                  if (!Game.W) {
                     Game.mapHeightTiles = 11;
                     if (Game.cameraX * Game.mapHeightTiles / Game.mapWidthTiles > (Game.mapHeightTiles << 4) - Game.viewWidth) {
                        var24.params[21] = 170 - ((Game.mapHeightTiles << 4) - Game.viewWidth) + Game.cameraX << 8;
                        var24.params[22] = 261 - ((Game.mapHeightTiles << 4) - Game.viewWidth) + Game.cameraX << 8;
                     } else {
                        var24.params[21] = 170 - Game.cameraX * Game.mapHeightTiles / Game.mapWidthTiles + Game.cameraX << 8;
                        var24.params[22] = 261 - Game.cameraX * Game.mapHeightTiles / Game.mapWidthTiles + Game.cameraX << 8;
                     }

                     switch(var24.state) {
                         case 1:
                             Actor var27;
                             int var28 = (var27 = var24).params[1] > 1 ? 30 : 48;
                             var27.xFixed = (var27.params[21] + var27.params[22]) / 2;
                             if (var27.getAnim() == var28 && var27.s()) {
                                 var27.state = 13;
                                 var27.params[10] = 2;
                             }
                             break;
                         case 2:
                         case 3:
                         case 4:
                         case 5:
                         case 17:
                             Actor var29;
                             (var29 = var24).xFixed = (var29.params[21] + var29.params[22]) / 2;
                             switch(var29.state) {
                                 case 2:
                                     int var30 = var29.params[1] > 1 ? 3 : 43;
                                     var29.setAnim(var30, 128);
                                     var29.state = 3;
                                     break;
                                 case 3:
                                     int var31 = var29.params[1] > 1 ? 3 : 43;
                                     int var32 = var29.params[1] > 1 ? 4 : 44;
                                     if (var29.getAnim() == var31 && var29.s()) {
                                         var29.state = 17;
                                         var29.setAnim(var32, 128);
                                         var29.params[15] = 0;
                                         ae = new int[9];
                                     }
                                 case 4:
                                 default:
                                     break;
                                 case 5:
                                     var29.state = 13;
                                     var29.params[10] = 27;
                                     break;
                                 case 17:
                                     if (var29.params[15] <= 24) {
                                         var29.params[16] = player.xFixed - (Game.cameraX << 8) - (player.velX << 1) >> 8;
                                         var29.params[17] = player.yFixed - 6400 >> 8;
                                         if (var29.params[15] % 8 == 0 && var29.params[15] != 0) {
                                             ae[(var29.params[15] / 8 - 1) * 3] = player.xFixed;
                                             ae[(var29.params[15] / 8 - 1) * 3 + 1] = player.yFixed;
                                             ae[(var29.params[15] / 8 - 1) * 3 + 2] = 9;
                                         }
                                         var29.params[15]++;
                                     } else {
                                         var29.state = 4;
                                         var29.params[15] = 0;
                                         O();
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
                             var24.M();
                             break;
                         case 19:
                             if (var24.o() != 1 && var24.o() != 2 && var24.o() != 3 && var24.o() != 4) {
                                 var24.velX += 512;
                                 if (var24.velX > 2867) {
                                     var24.velX = 2867;
                                 }
                             } else {
                                 var24.velX = 0;
                             }
                             var24.yFixed = var24.yFixed + var24.velY;
                             var24.xFixed = var24.xFixed + var24.velX;
                             if (var24.xFixed < Game.updateRect[0]) {
                                 var24.xFixed = Game.updateRect[0];
                             }
                             if (var24.o() == 4) {
                                 Game.a(3, 3, 3);
                             }
                             if (movingActorsOverlap(var24, player)) {
                                 player.a(var24, 5);
                             }
                             if (var24.xFixed >= 205824) {
                                 var24.xFixed = 205824;
                                 var24.velY = 0;
                                 var24.velX = 0;
                                 B.xFixed = 205824;
                                 B.velX = 0;
                                 if (Game.y != null) {
                                     var24.state = 13;
                                     var24.params[10] = 1;
                                 }
                             }
                             break;
                         case 0:
                             var24.setAnim(0, 128);
                             if (var24.getAnim() == 0 && var24.s()) {
                                 var24.state = 13;
                                 var24.params[10] = 19;
                             }
                             break;
                         case 12:
                             if (B.getAnim() == 57 && B.s()) {
                                 Game.t();
                             }
                             break;
                         case 13:
                             var24.state = var24.params[10];
                             var24.L();
                             break;
                         case 28:
                             var24.xFixed = (var24.params[21] + var24.params[22]) / 2;
                             var24.yFixed = 35840;
                             if (Game.frameCounter % 5 == 0 && var24.params[24] < 512000) {
                                 short[] var25;
                                 (var25 = new short[2])[0] = 18;
                                 var25[1] = -1;
                                 Actor var26;
                                 (var26 = createDynamicActor(58, 30, var24.params[24] >> 8, 0, var25)).m();
                                 var26.I = 82;
                             }
                             var24.params[24] = var24.params[24] + 1638;
                             if (player.velX == 0 && var24.params[24] < Game.updateRect[0]) {
                                 var24.params[24] = Game.updateRect[0];
                             }
                             if (Game.y != null) {
                                 var24.state = 13;
                                 var24.params[10] = 1;
                             }
                         }

                     (var24).layer = 19;
                     B.layer = 19;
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
                  Actor var1;
                  if ((var1 = this).params[6] == 1) {
                     var1.setAnim(var1.params[0], 0);
                     var1.params[6] = 0;
                     var1.params[7] = 0;
                  }

                  Actor var2;
                  if ((var2 = var1).sprite != null) {
                     var2.sprite
                        .getAFrameRect(
                           GameLib.atLeastZero(var2.getAnim(), 0),
                           GameLib.atLeastZero(var2.o(), 0),
                           var2.sprite.getFrameRectCount(var2.sprite.getAFrameFrame(GameLib.atLeastZero(var2.getAnim(), 0), GameLib.atLeastZero(var2.o(), 0)))
                              - 1,
                           var2.bbox,
                           var2.drawFlags
                        );
                     var2.bbox[2] = var2.bbox[2] + var2.bbox[0];
                     var2.bbox[3] = var2.bbox[3] + var2.bbox[1];
                     var2.bbox[0] = var2.bbox[0] << 8;
                     var2.bbox[2] = var2.bbox[2] << 8;
                     var2.bbox[1] = var2.bbox[1] << 8;
                     var2.bbox[3] = var2.bbox[3] << 8;
                  }

                  int var3 = (var1.bbox[0] + var1.bbox[2]) / 2;
                  int var4 = (var1.bbox[1] + var1.bbox[3]) / 2;
                  if (movingActorsOverlap(player, var1)) {
                     if (var1.params[7] == 1) {
                        int var5 = var1.sprite
                           .getFrameRectCount(var1.sprite.getAFrameFrame(GameLib.atLeastZero(var1.getAnim(), 0), GameLib.atLeastZero(var1.o(), 0)));

                        for (int var6 = 0; var6 < var5; var6++) {
                           var1.w(var6);
                           if (player.velY > 0 && (player.yFixed < var1.yFixed + var1.bbox[1] || player.yFixed - player.velY < var1.yFixed + var1.bbox[1])) {
                              if (player.yFixed + player.velY > var1.yFixed + var1.bbox[3]) {
                                 player.yFixed = var1.yFixed + (var1.bbox[1] + var1.bbox[3]) / 2;
                              }
                           } else if (player.velY < 0 && player.yFixed > var1.yFixed + var1.bbox[3] && player.yFixed + player.velY < var1.yFixed + var1.bbox[1]
                              )
                            {
                              player.yFixed = var1.yFixed + (var1.bbox[1] + var1.bbox[3]) / 2;
                           }

                           if (player.velX > 0 && player.xFixed < var1.xFixed + var1.bbox[0]) {
                              if (player.xFixed + player.velX > var1.xFixed + var1.bbox[2]) {
                                 player.xFixed = var1.xFixed + (var1.bbox[0] + var1.bbox[2]) / 2;
                              }
                           } else if (player.velX < 0 && player.xFixed > var1.xFixed + var1.bbox[2] && player.xFixed + player.velX < var1.xFixed + var1.bbox[0]
                              )
                            {
                              player.xFixed = var1.xFixed + (var1.bbox[0] + var1.bbox[2]) / 2;
                           }

                           if (actorOriginInside(player, var1)) {
                              switch(var1.params[0]) {
                                  case 16:
                                  case 20:
                                  case 40:
                                  case 44:
                                  case 57:
                                  case 61:
                                      if ((player.drawFlags & 1) == 0 && var1.params[1] < 0 || (player.drawFlags & 1) != 0 && var1.params[1] > 0) {
                                          player.I();
                                      }
                                      if (Player.ac == -1) {
                                          player.z(4096);
                                      }
                                      if (var1.params[1] > 0) {
                                          player.xFixed = var1.xFixed + var1.bbox[2] + 2560;
                                      } else if (var1.params[1] < 0) {
                                          player.xFixed = var1.xFixed + var1.bbox[0] - 2560;
                                      }
                                      break;
                                  case 1:
                                  case 3:
                                  case 5:
                                  case 7:
                                      player.xFixed = var1.xFixed + var3;
                                      player.yFixed = var1.yFixed + var4;
                                      break;
                                  case 2:
                                      player.yFixed = var1.yFixed + var1.bbox[1];
                                      break;
                                  case 17:
                                  case 58:
                                      player.xFixed = var1.xFixed + var1.bbox[2];
                                      player.yFixed = var1.yFixed + var1.bbox[1];
                                      break;
                                  case 18:
                                  case 59:
                                      player.xFixed = var1.xFixed + (var1.bbox[0] + var1.bbox[2]) / 2;
                                      player.yFixed = var1.yFixed + var1.bbox[1];
                                      break;
                                  case 19:
                                  case 60:
                                      player.xFixed = var1.xFixed + var1.bbox[0];
                                      player.yFixed = var1.yFixed + var1.bbox[1];
                                      break;
                                  case 21:
                                  case 62:
                                      player.xFixed = var1.xFixed + var1.bbox[0];
                                      player.yFixed = var1.yFixed + var1.bbox[3];
                                      break;
                                  case 22:
                                  case 63:
                                      player.xFixed = var1.xFixed + (var1.bbox[0] + var1.bbox[2]) / 2;
                                      player.yFixed = var1.yFixed + var1.bbox[1];
                                      break;
                                  case 23:
                                  case 64:
                                      player.xFixed = var1.xFixed + var1.bbox[2];
                                      player.yFixed = var1.yFixed + var1.bbox[3];
                                      break;
                                  case 32:
                                  case 33:
                                  case 34:
                                  case 35:
                                  case 36:
                                  case 37:
                                  case 38:
                                  case 39:
                                      player.xFixed = var1.xFixed + (var1.bbox[0] + var1.bbox[2]) / 2;
                                      player.yFixed = var1.yFixed + (var1.bbox[1] + var1.bbox[3]) / 2;
                                  }

                              player.velX = var1.params[1] << 8;
                              player.velY = var1.params[2] << 8;
                              if (player.velY == 0) {
                                 if (player.velX > 0) {
                                    Game.r(4242);
                                 } else if (player.velX < 0) {
                                    Game.r(8776);
                                 }
                              }

                              if (var1.params[5] == 16) {
                                 short var7 = 0;
                                 if (var1.params[8] == 1) {
                                    var7 = 256;
                                 }

                                 if (var1.params[9] == 1) {
                                    var7 |= 192;
                                 }

                                 player.i(var1.params[5], var7);
                                 if ((player.drawFlags & 1) != 0) {
                                    player.drawFlags ^= 1;
                                 }
                              } else {
                                 player.i(var1.params[5], 0);
                              }

                              player.setAnim(var1.params[3], 6);
                              var1.setAnim(var1.params[4], 4096);
                              var1.params[7] = 0;
                              Player.ac = -1;
                              Game.a(1, -1, false);
                              if (player.F != null && player.F.type == 45) {
                                 player.F.setAnim(2, 0);
                                 player.F.state = 8;
                                 Player.O();
                                 player.F = null;
                              }
                              break;
                           }
                        }
                     }
                  } else {
                     var1.params[7] = 1;
                  }

                  if (var1.ad && var1.getAnim() != var1.params[0]) {
                     var1.setAnim(var1.params[0], 0);
                  }

                  return;
               case 65538:
                  this.I();
                  return;
               case 65539:
                  Actor var8;
                  switch((var8 = this).state) {
                      case 2:
                      case 3:
                      case 4:
                      case 5:
                          Actor var12;
                          switch((var12 = var8).state) {
                              case 2:
                                  Actor var13;
                                  Actor var35 = var13 = var12;
                                  var35.yFixed = var35.yFixed + var13.velY;
                                  var13.xFixed = var13.xFixed + var13.velX;
                                  if (var13.xFixed > var13.params[7] + 3840) {
                                      if ((var13.drawFlags & 1) == 0) {
                                          var13.drawFlags ^= 1;
                                      }
                                      var13.velX = -2560;
                                  } else {
                                      if (var13.xFixed >= var13.params[7] - 3840) {
                                          var13.velX = 0;
                                          var13.velY = 0;
                                          var13.xFixed = var13.params[7];
                                          var13.yFixed = var13.params[8];
                                          var13.state = 3;
                                          var13.setAnim(5, 128);
                                          return;
                                      }
                                      if ((var13.drawFlags & 1) != 0) {
                                          var13.drawFlags ^= 1;
                                      }
                                      var13.velX = 2560;
                                  }
                                  return;
                              case 3:
                                  if (var12.getAnim() == 5 && var12.s()) {
                                      var12.state = 4;
                                      var12.setAnim(6, 0);
                                      var12.params[20] = 1;
                                      var12.params[5] = var12.params[7];
                                      var12.params[6] = var12.params[8] + 13056;
                                      if (player.xFixed < var12.xFixed) {
                                          var12.params[29] = 0;
                                      } else {
                                          var12.params[29] = 1;
                                      }
                                      if (var12.params[29] == 0) {
                                          var12.params[16] = Game.y.bbox[0] >> 8;
                                          var12.params[17] = (Game.y.bbox[1] >> 8) + 178 - 60;
                                          if (var12.params[25] == 1) {
                                              var12.params[17] = (Game.y.bbox[1] >> 8) + 178 - 48;
                                          }
                                          var12.params[18] = -1;
                                          var12.params[19] = -1;
                                      } else {
                                          var12.params[16] = Game.y.bbox[2] >> 8;
                                          var12.params[17] = (Game.y.bbox[1] >> 8) + 178 - 60;
                                          if (var12.params[25] == 1) {
                                              var12.params[17] = (Game.y.bbox[1] >> 8) + 178 - 48;
                                          }
                                          var12.params[18] = -1;
                                          var12.params[19] = -1;
                                      }
                                      return;
                                  }
                                  return;
                              case 4:
                                  Actor var14;
                                  if ((var14 = var12).params[25] == 0) {
                                      switch(var14.params[20]) {
                                          case 1:
                                              var14.params[17] = var14.params[17] + 6;
                                              if (var14.params[17] == (Game.y.bbox[1] >> 8) + 178) {
                                                  var14.params[20] = 2;
                                              }
                                              break;
                                          case 2:
                                              if (var14.params[29] == 0) {
                                                  var14.params[16] = var14.params[16] + 10;
                                                  if (var14.params[16] >= (Game.y.bbox[0] >> 8) + Game.y.params[5] * 3 / 4) {
                                                      var14.state = 5;
                                                  }
                                              } else {
                                                  var14.params[16] = var14.params[16] - 10;
                                                  if (var14.params[16] <= (Game.y.bbox[0] >> 8) + Game.y.params[5] / 4) {
                                                      var14.state = 5;
                                                  }
                                              }
                                          }
                                  } else if (var14.params[25] == 1) {
                                      switch(var14.params[20]) {
                                          case 1:
                                              if (var14.params[29] == 0) {
                                                  var14.params[16] = var14.params[16] + 10;
                                                  if (var14.params[16] >= (Game.y.bbox[0] >> 8) + 48) {
                                                      var14.params[20] = 2;
                                                  }
                                              } else if (var14.params[29] == 1) {
                                                  var14.params[16] = var14.params[16] - 10;
                                                  if (var14.params[16] <= (Game.y.bbox[2] >> 8) - 42) {
                                                      var14.params[20] = 2;
                                                  }
                                              }
                                              break;
                                          case 2:
                                              var14.params[17] = var14.params[17] + 6;
                                              if (var14.params[17] >= (Game.y.bbox[1] >> 8) + 178) {
                                                  var14.params[20] = 3;
                                              }
                                              break;
                                          case 3:
                                              if (var14.params[29] == 0) {
                                                  var14.params[16] = var14.params[16] + 10;
                                                  if (var14.params[16] >= (Game.y.bbox[0] + Game.y.bbox[2] >> 8) / 2) {
                                                      var14.params[20] = 4;
                                                      var14.params[18] = Game.y.bbox[2] >> 8;
                                                      var14.params[19] = (Game.y.bbox[1] >> 8) + 178 - 48;
                                                  }
                                              } else if (var14.params[29] == 1) {
                                                  var14.params[16] = var14.params[16] - 10;
                                                  if (var14.params[16] <= (Game.y.bbox[0] + Game.y.bbox[2] >> 8) / 2) {
                                                      var14.params[20] = 4;
                                                      var14.params[18] = Game.y.bbox[0] >> 8;
                                                      var14.params[19] = (Game.y.bbox[1] >> 8) + 178 - 48;
                                                  }
                                              }
                                              break;
                                          case 4:
                                              if (var14.params[29] == 0) {
                                                  var14.params[18] = var14.params[18] - 10;
                                                  if (var14.params[18] <= (Game.y.bbox[2] >> 8) - 48) {
                                                      var14.params[20] = 5;
                                                  }
                                                  if (var14.params[16] <= (Game.y.bbox[0] + Game.y.bbox[2] >> 8) / 2 + 20) {
                                                      if (var14.params[16] != -1) {
                                                          var14.params[16] = var14.params[16] + 10;
                                                      }
                                                  } else {
                                                      var14.params[16] = -1;
                                                  }
                                              } else if (var14.params[29] == 1) {
                                                  var14.params[18] = var14.params[18] + 10;
                                                  if (var14.params[18] >= (Game.y.bbox[0] >> 8) + 42) {
                                                      var14.params[20] = 5;
                                                  }
                                                  if (var14.params[16] >= (Game.y.bbox[0] + Game.y.bbox[2] >> 8) / 2 - 20) {
                                                      if (var14.params[16] != -1) {
                                                          var14.params[16] = var14.params[16] - 10;
                                                      }
                                                  } else {
                                                      var14.params[16] = -1;
                                                  }
                                              }
                                              break;
                                          case 5:
                                              var14.params[19] = var14.params[19] + 6;
                                              if (var14.params[19] >= (Game.y.bbox[1] >> 8) + 178) {
                                                  var14.params[20] = 6;
                                              }
                                              break;
                                          case 6:
                                              if (var14.params[29] == 0) {
                                                  var14.params[18] = var14.params[18] - 10;
                                                  if (var14.params[18] <= (Game.y.bbox[0] + Game.y.bbox[2] >> 8) / 2 - 48) {
                                                      var14.state = 5;
                                                  }
                                              } else if (var14.params[29] == 1) {
                                                  var14.params[18] = var14.params[18] + 10;
                                                  if (var14.params[18] >= (Game.y.bbox[0] + Game.y.bbox[2] >> 8) / 2 + 42) {
                                                      var14.state = 5;
                                                  }
                                              }
                                          }
                                  }
                                  if (var12.params[16] != -1 && b(var12.params[5], var12.params[6], var12.params[16] << 8, var12.params[17] << 8, player.xFixed + player.bbox[0], player.yFixed + player.bbox[1], player.bbox[2] - player.bbox[0], player.bbox[3] - player.bbox[1]) != 0) {
                                      player.a(var12, 0);
                                      return;
                                  }
                                  if (var12.params[18] != -1 && b(var12.params[5], var12.params[6], var12.params[18] << 8, var12.params[19] << 8, player.xFixed + player.bbox[0], player.yFixed + player.bbox[1], player.bbox[2] - player.bbox[0], player.bbox[3] - player.bbox[1]) != 0) {
                                      player.a(var12, 0);
                                      return;
                                  }
                                  return;
                              case 5:
                                  var12.state = 13;
                                  var12.params[10] = 27;
                                  return;
                              default:
                                  return;
                              }
                      case 6:
                          Actor var15;
                          if ((var15 = var8).params[9] >= 40) {
                              var15.setAnim(7, 128);
                              var15.state = 7;
                          } else {
                              var15.yFixed = var15.yFixed + var15.velY;
                              var15.xFixed = var15.xFixed + var15.velX;
                              int var16 = player.xFixed - var15.xFixed;
                              int var17 = player.yFixed - var15.yFixed;
                              if (var16 > 0 && (var15.drawFlags & 1) != 0 || var16 < 0 && (var15.drawFlags & 1) == 0) {
                                  var15.drawFlags ^= 1;
                              }
                              if (var16 != 0 || var17 != 0) {
                                  var15.velX = var16 * 1536 / approxDistance(var16, var17);
                                  var15.velY = var17 * 1536 / approxDistance(var16, var17);
                              }
                              if (var15.yFixed > Game.y.bbox[1] + 12800) {
                                  var15.velY = 0;
                              }
                          }
                          var15.params[9]++;
                          return;
                      case 0:
                          var8.setAnim(4, 128);
                          if (var8.getAnim() != 4 || !var8.s()) {
                              return;
                          }
                          var8.params[1] = 8;
                          var8.state = 13;
                          var8.params[10] = 1;
                          var8.xFixed = 62464;
                          var8.yFixed = 11520;
                          var8.drawFlags |= 1073741824;
                          var8.drawFlags |= Integer.MIN_VALUE;
                          return;
                      case 1:
                          Actor var11;
                          if ((var11 = var8).params[2] < 60) {
                              var11.yFixed = var11.yFixed - var11.velY;
                              var11.xFixed = var11.xFixed + var11.velX;
                              if (player.velX == 0) {
                                  var11.velX = 2560;
                              } else {
                                  var11.velX = 4096;
                              }
                              label571: {
                                  if ((var11.drawFlags & 1) == 0) {
                                      if (var11.xFixed <= Game.updateRect[2]) {
                                          break label571;
                                      }
                                      var11.drawFlags ^= 1;
                                  } else if (var11.xFixed < Game.updateRect[0]) {
                                      var11.drawFlags ^= 1;
                                      break label571;
                                  }
                                  var11.velX = -var11.velX;
                              }
                              var11.params[2]++;
                              return;
                          }
                          var11.params[2] = 0;
                          var11.state = 13;
                          var11.params[10] = 2;
                          return;
                      case 7:
                      case 8:
                      case 9:
                      case 10:
                      case 11:
                          Actor var18;
                          switch((var18 = var8).state) {
                              case 7:
                                  if (var18.getAnim() == 7 && var18.s()) {
                                      var18.state = 8;
                                      var18.setAnim(8, 128);
                                      var18.velX = 0;
                                      var18.velY = 2048;
                                      return;
                                  }
                                  return;
                              case 8:
                                  var18.yFixed = var18.yFixed + var18.velY;
                                  var18.xFixed = var18.xFixed + var18.velX;
                                  var18.p();
                                  if (movingActorsOverlap(var18, player)) {
                                      player.a(var18, 0);
                                  }
                                  var18.v();
                                  if (var18.u()) {
                                      var18.state = 10;
                                      var18.setAnim(9, 128);
                                      var18.velX = 0;
                                      var18.velY = 0;
                                      return;
                                  }
                                  return;
                              case 9:
                                  if (movingActorsOverlap(var18, player) && player.getAnim() != 6 && var18.getAnim() == 26) {
                                      player.a(var18, 0);
                                  }
                                  if (var18.getAnim() == 26 && var18.params[1] >= 0 && movingActorsOverlap(var18, player) && player.getAnim() == 6) {
                                      var18.a(player, 0);
                                  }
                                  if ((var18.getAnim() == 26 && var18.params[13] <= 0 || var18.getAnim() == 12 && var18.s()) && var18.params[1] >= 0) {
                                      var18.state = 11;
                                      var18.setAnim(2, 128);
                                      var18.velX = 0;
                                      var18.velY = -2048;
                                  }
                                  if (var18.params[1] <= 0) {
                                      var18.state = 12;
                                      var18.setAnim(13, 128);
                                  }
                                  if (var18.getAnim() == 26) {
                                      var18.params[13]--;
                                      return;
                                  }
                                  return;
                              case 10:
                                  if (movingActorsOverlap(var18, player)) {
                                      player.a(var18, 0);
                                  }
                                  if (var18.getAnim() == 9 && var18.s()) {
                                      var18.state = 9;
                                      var18.setAnim(26, 0);
                                      var18.params[13] = 80;
                                      return;
                                  }
                                  return;
                              case 11:
                                  var18.yFixed = var18.yFixed + var18.velY;
                                  var18.xFixed = var18.xFixed + var18.velX;
                                  if (movingActorsOverlap(var18, player)) {
                                      player.velX = -player.velX;
                                  }
                                  if (var18.yFixed <= Game.y.bbox[1] + 11520) {
                                      var18.state = 13;
                                      var18.params[10] = 27;
                                  }
                                  return;
                              default:
                                  return;
                              }
                      case 12:
                          if (var8.getAnim() == 13 && var8.s()) {
                              Game.t();
                          }
                          return;
                      case 13:
                          var8.state = var8.params[10];
                          var8.K();
                          return;
                      case 14:
                      case 15:
                      case 16:
                          Actor var9;
                          switch((var9 = var8).state) {
                              case 13:
                                  var9.state = var9.params[10];
                                  var9.K();
                                  break;
                              case 14:
                                  var9.yFixed = var9.yFixed + var9.velY;
                                  var9.xFixed = var9.xFixed + var9.velX;
                                  int var10 = var9.velX;
                                  if (var9.xFixed + var9.bbox[2] < 0) {
                                      var9.yFixed = 66048;
                                      var9.xFixed = -25600;
                                      var9.state = 16;
                                      var9.params[12] = 15;
                                      var9.setAnim(11, 0);
                                      var9.velX = -(var10 - 512);
                                      if ((var9.drawFlags & 1) != 0) {
                                          var9.drawFlags ^= 1;
                                      }
                                      var9.velY = 0;
                                  } else if (var9.xFixed > 204800) {
                                      var9.yFixed = 66048;
                                      var9.xFixed = 230400;
                                      var9.state = 16;
                                      var9.params[12] = 15;
                                      var9.setAnim(11, 0);
                                      var9.velX = -(var10 + 512);
                                      if ((var9.drawFlags & 1) == 0) {
                                          var9.drawFlags ^= 1;
                                      }
                                      var9.velY = 0;
                                  }
                                  break;
                              case 15:
                                  var9.yFixed = var9.yFixed + var9.velY;
                                  var9.xFixed = var9.xFixed + var9.velX;
                                  var9.p();
                                  if (movingActorsOverlap(var9, player)) {
                                      player.a(var9, 0);
                                  }
                                  if (var9.xFixed + var9.bbox[0] < 0 && var9.velX < 0) {
                                      var9.state = 14;
                                  } else if (var9.xFixed > 204800 && var9.velX > 0) {
                                      var9.state = 14;
                                  }
                                  break;
                              case 16:
                                  if (var9.params[12] >= 0) {
                                      var9.params[12]--;
                                  } else {
                                      var9.state = 15;
                                  }
                              }
                          if (Game.y != null) {
                              var8.state = 13;
                              var8.params[10] = 1;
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
                          Actor var19;
                          switch((var19 = var8).state) {
                              case 35:
                                  Actor var20;
                                  Actor var10000 = var20 = var19;
                                  var10000.yFixed = var10000.yFixed + var20.velY;
                                  var20.xFixed = var20.xFixed + var20.velX;
                                  if (var20.xFixed > player.xFixed + 3840) {
                                      if ((var20.drawFlags & 1) == 0) {
                                          var20.drawFlags ^= 1;
                                      }
                                      var20.velX = -2560;
                                  } else if (var20.xFixed < player.xFixed - 3840) {
                                      if ((var20.drawFlags & 1) != 0) {
                                          var20.drawFlags ^= 1;
                                      }
                                      var20.velX = 2560;
                                  } else {
                                      var20.xFixed = player.xFixed;
                                      var20.setAnim(5, 128);
                                  }
                                  if (var20.getAnim() == 5) {
                                      var20.xFixed = player.xFixed;
                                      if (var20.s()) {
                                          var20.state = 36;
                                          ae = new int[8];
                                          (af = new boolean[7])[0] = true;
                                          af[6] = true;
                                          for (int var21 = 0; var21 < 8; var21++) {
                                              ae[var21] = var20.xFixed;
                                          }
                                          var20.params[28] = 0;
                                          ae[7] = var20.yFixed + 3840;
                                          var20.setAnim(31, 0);
                                          var20.params[12] = 0;
                                          return;
                                      }
                                  }
                                  return;
                              case 36:
                                  var19.params[28] = var19.params[28] + 512;
                                  ae[7] = ae[7] + 768;
                                  ae[0] = player.xFixed - var19.params[28] * 3;
                                  ae[1] = player.xFixed - (var19.params[28] << 1);
                                  ae[2] = player.xFixed - var19.params[28];
                                  ae[3] = player.xFixed;
                                  ae[4] = player.xFixed + var19.params[28];
                                  ae[5] = player.xFixed + (var19.params[28] << 1);
                                  ae[6] = player.xFixed + var19.params[28] * 3;
                                  if (var19.params[28] >= 7680) {
                                      var19.state = 37;
                                      var19.params[11] = 0;
                                      System.arraycopy(ak[0], 0, af, 1, 5);
                                      return;
                                  }
                                  return;
                              case 37:
                                  if (var19.params[11] < 190) {
                                      if (var19.params[11] % 38 == 0) {
                                          System.arraycopy(ak[var19.params[11] / 38], 0, af, 1, 5);
                                      }
                                      var19.params[11]++;
                                  } else {
                                      var19.state = 39;
                                  }
                                  for (int var22 = 0; var22 < 7; var22++) {
                                      if (af[var22]) {
                                          if (var22 != 0 && var22 != 6 && var19.params[11] % 38 >= 0 && var19.params[11] % 38 <= 18) {
                                              return;
                                          }
                                          if (ae[var22] > player.xFixed + player.bbox[0] && ae[var22] < player.xFixed + player.bbox[2]) {
                                              player.a(var19, 0);
                                              var19.state = 38;
                                          }
                                      }
                                  }
                                  return;
                              case 38:
                                  if (player.params[17] > 0) {
                                      ae[0] = player.xFixed - var19.params[28] * 3;
                                      ae[1] = player.xFixed - (var19.params[28] << 1);
                                      ae[2] = player.xFixed - var19.params[28];
                                      ae[3] = player.xFixed;
                                      ae[4] = player.xFixed + var19.params[28];
                                      ae[5] = player.xFixed + (var19.params[28] << 1);
                                      ae[6] = player.xFixed + var19.params[28] * 3;
                                      return;
                                  }
                                  var19.state = 37;
                                  var19.params[11] = 0;
                                  for (int var23 = 1; var23 < 6; var23++) {
                                      if (var23 % 2 == 0) {
                                          af[var23] = true;
                                      } else {
                                          af[var23] = false;
                                      }
                                  }
                                  return;
                              case 39:
                                  if (var19.params[12] < 20) {
                                      var19.params[12]++;
                                      return;
                                  }
                                  var19.state = 13;
                                  var19.params[10] = 27;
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
      if (super.sprite != null || this.type == 43 || this.type == 47 || this.type == 57) {
         if ((super.drawFlags & 8388608) == 0) {
            if ((super.drawFlags & 262144) == 0) {
               if (this.type != 55 || !Game.W) {
                  if ((this.type != 65543 || this.params[2] != 1 || Game.frameCounter % 2 != 1 || this.params[3] < player.params[22] * 3 / 5)
                     && (this.type != 65542 || this.getAnim() != 9 && this.getAnim() != 7 || Game.frameCounter % 2 != 1)) {
                     if (this.type == 42) {
                        Graphics var1 = GameLib.graphics;
                        Actor var2 = this;
                        int var3 = (this.xFixed >> 8) - Game.cameraX;
                        int var4 = (this.yFixed >> 8) - (Game.cameraY - Game.viewOffsetY);
                        int var5 = this.params[6];
                        int var6 = 2304 * GameLib.cos(var5 >> 8) >> 8;
                        int var7 = 2304 * GameLib.sin(var5 >> 8) >> 8;
                        int var8 = this.params[3] - 1;
                        int var9 = var3 << 8;
                        int var10 = var4 << 8;
                        super.sprite.setPalette(this.params[4]);
                        super.sprite
                           .paintAFrame(
                              var1,
                              this.params[0],
                              (Game.k != 13 ? 1 : Game.frameCounter) % super.sprite.getAFrameCount(this.params[0]),
                              var3,
                              var4,
                              super.drawFlags,
                              0,
                              0
                           );
                        var10 = var10 + 2304;

                        for (int var11 = 1; var11 <= var8; var11++) {
                           var2.sprite.paintAFrame(var1, 1, 0, var9 >> 8, var10 >> 8, 0, 0, 0);
                           int var12;
                           var9 = (var12 = var9 + var6) - (var6 * GameLib.sin((var11 - 1 << 7) / var8) >> 10);
                           int var13;
                           var10 = (var13 = var10 + var7) + (var7 * GameLib.sin((var11 - 1 << 7) / var8) >> 10);
                        }
                     } else {
                        int var14 = (this.xFixed >> 8) - Entity.getScrollX(1);
                        int var15 = (this.yFixed >> 8) - (Entity.getScrollY(1) - Game.viewOffsetY);
                        if (this.type != 65543 || this.params[5] != 1) {
                           this.setPosition(var14, var15);
                        }

                        if (this.type == 48 && this.params[11] == 1) {
                           Actor var16;
                           if ((var16 = this).params[10] <= 30) {
                              var16.params[10]++;
                           } else {
                              var16.params[8] = var16.params[8];
                              var16.params[9] = var16.params[9] + -2;
                              if (var16.params[8] >= 88) {
                                 var16.params[8] = 88;
                              }

                              if (var16.params[9] <= 30) {
                                 var16.params[9] = 30;
                              }
                           }

                           if (var16.sprite != null) {
                              var16.sprite.paintAFrame(GameLib.graphics, 2, 0, var16.params[8], var16.params[9], 0, 0, 0);
                           }

                           int var17 = var16.params[7] % 10;
                           int var18 = var16.params[7] / 10;
                           if (Game.sprites[22] != null) {
                              Game.sprites[22].paintAFrame(GameLib.graphics, var17 + 12, 0, var16.params[8] + 9, var16.params[9] + 13, 0, 0, 0);
                              Game.sprites[22].paintAFrame(GameLib.graphics, var18 + 12, 0, var16.params[8] - 9, var16.params[9] + 13, 0, 0, 0);
                           }

                           if (var16.params[15] == 1) {
                              var16.params[13] = var16.params[13] + 2;
                              if (var16.params[13] >= 100) {
                                 var16.params[13] = 100;
                              }

                              byte var19 = 0;
                              if (var16.params[14] > 2) {
                                 var19 = 1;
                              }

                              int var20 = 0;
                              if (var16.params[13] >= 100) {
                                 var20 = player.posX - var16.params[12] >> 2;
                              }

                              var16.sprite.paintAFrame(GameLib.graphics, 3, var19, var16.params[12] + var20, var16.params[13], 0, 0, 0);
                              var16.params[14]++;
                              if (var16.params[14] >= 6) {
                                 var16.params[14] = 0;
                              }
                           }
                        }

                        if (this.type != 48 || this.state != 0 && this.state != 3) {
                           if (this.type == 196608 && z != null && z.state != 0) {
                              Actor var21 = this;
                              int var22 = (z.xFixed >> 8) - Entity.getScrollX(1);
                              int var23 = (z.yFixed >> 8) - (Entity.getScrollY(1) - Game.viewOffsetY);
                              z.setPosition(var22, var23);
                              int var25;
                              if ((var25 = t(GameLib.atan2(Math.abs(player.xFixed - z.xFixed), Math.abs(z.yFixed - player.yFixed)))) > 6) {
                                 var25 = 6;
                              }

                              int var26 = player.xFixed < z.xFixed ? 1 : -1;
                              if (z.getAnim() == 10) {
                                 var25 = 7;
                                 var26 = (player.drawFlags & 1) == 0 ? 1 : -1;
                              }

                              int var27 = player.posX + (player.bbox[2] - player.bbox[0] >> 8);
                              if ((var21.drawFlags & 1) != 0) {
                                 var27 = player.posX - (player.bbox[2] - player.bbox[0] >> 8);
                              }

                              int var28 = player.posY - (player.bbox[3] - player.bbox[1] >> 8);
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

                           if (this.type == 61
                              && (
                                 A.state == 23
                                    || A.state == 24
                                    || A.state == 25
                                    || A.state == 26
                                    || A.state == 14
                                    || A.state == 15
                                    || A.state == 16
                                    || A.state == 29
                                    || A.state == 30
                                    || A.state == 31
                              )) {
                              Game.sprites[30].paintAFrame(GameLib.graphics, 34, 0, (A.params[21] >> 8) - Game.cameraX + 63, 175, 0, 0, 0);
                           }

                           this.paint();
                           if (this.type == 45 && this.state == 4) {
                              int var29 = (this.params[0] - this.params[3] / 2 + 1) / 3;
                              Game.F[0].drawString(GameLib.graphics, "" + var29, super.posX - 5, super.posY - 45, 0);
                           } else if (this.type == 65542 && (this.state == 256 || this.state == 512) && this.params[18] >= 1) {
                              Game.F[0].drawString(GameLib.graphics, "" + this.params[18], super.posX - 5, (this.bbox[1] >> 8) + super.posY - 20, 0);
                           } else if (this.type == 65539 && this.state == 4) {
                              if (this.params[16] != -1) {
                                 GameLib.setColor(16711680);
                                 GameLib.drawLine(
                                    (this.params[5] >> 8) - Game.cameraX,
                                    (this.params[6] >> 8) - Game.cameraY,
                                    this.params[16] - Game.cameraX,
                                    this.params[17] - Game.cameraY
                                 );
                                 GameLib.drawLine(
                                    (this.params[5] >> 8) - Game.cameraX + 1,
                                    (this.params[6] >> 8) - Game.cameraY,
                                    this.params[16] - Game.cameraX + 1,
                                    this.params[17] - Game.cameraY
                                 );
                              }

                              if (this.params[25] == 0) {
                                 Game.sprites[14]
                                    .paintAFrame(
                                       GameLib.graphics, 28, Game.frameCounter % 3, this.params[16] - Game.cameraX, this.params[17] - Game.cameraY, 0, 0, 0
                                    );
                              } else if (this.params[25] == 1) {
                                 Game.sprites[14]
                                    .paintAFrame(
                                       GameLib.graphics, 27, Game.frameCounter % 3, this.params[16] - Game.cameraX, this.params[17] - Game.cameraY, 0, 0, 0
                                    );
                              }

                              if (this.params[25] == 1 && this.params[18] != -1) {
                                 GameLib.setColor(16711680);
                                 GameLib.drawLine(
                                    (this.params[5] >> 8) - Game.cameraX,
                                    (this.params[6] >> 8) - Game.cameraY,
                                    this.params[18] - Game.cameraX,
                                    this.params[19] - Game.cameraY
                                 );
                                 GameLib.drawLine(
                                    (this.params[5] >> 8) - Game.cameraX + 1,
                                    (this.params[6] >> 8) - Game.cameraY,
                                    this.params[18] - Game.cameraX + 1,
                                    this.params[19] - Game.cameraY
                                 );
                                 Game.sprites[14]
                                    .paintAFrame(
                                       GameLib.graphics, 27, Game.frameCounter % 3, this.params[18] - Game.cameraX, this.params[19] - Game.cameraY, 0, 0, 0
                                    );
                              }
                           } else if (this.type == 65539 && this.state == 16 && player.yFixed <= 45568) {
                              if (this.params[12] >= 0) {
                                 int var30 = this.xFixed < 0 ? 10 : 230;
                                 Game.sprites[22].paintAFrame(GameLib.graphics, 35, this.params[12], var30, 140, 0, 0, 0);
                              }
                           } else if (this.type == 65539
                              && (this.state == 7 || this.state == 8 || this.state == 9 || this.state == 11 || this.state == 10 || this.state == 6)) {
                              if (this.state == 9) {
                                 Game.sprites[22].paintAFrame(GameLib.graphics, 32, this.params[11] % 4, super.posX, super.posY - 20, 0, 0, 0);
                              }

                              Game.sprites[14].paintAFrame(GameLib.graphics, 15, this.params[11] % 18, super.posX, this.state == 6 ? super.posY : 50, 0, 0, 0);
                              this.params[11]++;
                           }

                           if (this.type == 65539 && (this.state == 36 || this.state == 38)) {
                              for (int var31 = 0; var31 < 7; var31++) {
                                 Game.sprites[14]
                                    .paintAFrame(
                                       GameLib.graphics, 16, Game.frameCounter % 3, (ae[var31] >> 8) - Game.cameraX, (ae[7] >> 8) - Game.cameraY, 0, 0, 0
                                    );
                              }
                           }

                           if (this.type == 65539 && (this.state == 37 || this.state == 38 && player.params[17] == 50)) {
                              GameLib.setColor(16711680);
                              player.params[20] = 20000 - GameLib.frameDeltaMs;

                              for (int var32 = 0; var32 < 7; var32++) {
                                 if (af[var32]) {
                                    if (var32 != 0 && var32 != 6 && this.params[11] % 38 >= 0 && this.params[11] % 38 <= 18) {
                                       Game.sprites[14]
                                          .paintAFrame(
                                             GameLib.graphics, 30, Game.frameCounter % 3, (ae[var32] >> 8) - Game.cameraX, (ae[7] >> 8) - Game.cameraY, 0, 0, 0
                                          );
                                    } else {
                                       GameLib.drawLine(
                                          (ae[var32] >> 8) - Game.cameraX,
                                          (ae[7] >> 8) - Game.cameraY,
                                          (ae[var32] >> 8) - Game.cameraX,
                                          (Game.y.bbox[1] >> 8) + 178 - Game.cameraY
                                       );
                                       GameLib.drawLine(
                                          (ae[var32] >> 8) - Game.cameraX + 1,
                                          (ae[7] >> 8) - Game.cameraY,
                                          (ae[var32] >> 8) - Game.cameraX + 1,
                                          (Game.y.bbox[1] >> 8) + 178 - Game.cameraY
                                       );
                                       Game.sprites[14]
                                          .paintAFrame(GameLib.graphics, 30, 0, (ae[var32] >> 8) - Game.cameraX, (ae[7] >> 8) - Game.cameraY, 0, 0, 0);
                                       Game.sprites[14]
                                          .paintAFrame(
                                             GameLib.graphics,
                                             27,
                                             Game.frameCounter % 3,
                                             (ae[var32] >> 8) - Game.cameraX,
                                             (Game.y.bbox[1] >> 8) + 178 - Game.cameraY,
                                             0,
                                             0,
                                             0
                                          );
                                    }
                                 } else {
                                    Game.sprites[14]
                                       .paintAFrame(
                                          GameLib.graphics, 16, Game.frameCounter % 3, (ae[var32] >> 8) - Game.cameraX, (ae[7] >> 8) - Game.cameraY, 0, 0, 0
                                       );
                                 }
                              }
                           }

                           if (this.type == 65539 && this.state == 39) {
                              for (int var33 = 0; var33 < 7; var33++) {
                                 if (Game.frameCounter % 2 != 0) {
                                    Game.sprites[14]
                                       .paintAFrame(GameLib.graphics, 16, 0, (ae[var33] >> 8) - Game.cameraX, (ae[7] >> 8) - Game.cameraY, 0, 0, 0);
                                 }
                              }
                           }

                           if (this.type == 196608 && A != null && A.state == 17) {
                              Game.sprites[35]
                                 .paintAFrame(GameLib.graphics, 0, A.params[15] % 5, A.params[16] - Game.cameraX, A.params[17] - Game.cameraY, 0, 0, 0);
                           }

                           if (this.type == 55 && this.state == 21) {
                              Game.sprites[30].paintAFrame(GameLib.graphics, 27, 0, this.params[7] - Game.cameraX, this.params[8], 0, 0, 0);
                           }

                           if (this.type == 55 && this.state == 22) {
                              Game.sprites[30]
                                 .paintAFrame(GameLib.graphics, 9, 0, this.params[7] - Game.cameraX, this.params[8], this.params[25] == 0 ? 0 : 1, 0, 0);
                           }

                           if (this.type == 196608 && Game.p(Game.B) && (A.state == 17 || A.state == 4)) {
                              for (int var34 = 0; var34 < 3; var34++) {
                                 if (ae[var34 * 3] != 0) {
                                    if (ae[var34 * 3 + 2] >= 0) {
                                       Game.sprites[35]
                                          .paintAFrame(
                                             GameLib.graphics,
                                             1,
                                             ae[var34 * 3 + 2],
                                             ae[var34 * 3] - (Game.cameraX << 8) >> 8,
                                             ae[var34 * 3 + 1] - (Game.cameraY << 8) >> 8,
                                             0,
                                             0,
                                             0
                                          );
                                       ae[var34 * 3 + 2]--;
                                    } else {
                                       Game.sprites[35]
                                          .paintAFrame(
                                             GameLib.graphics,
                                             2,
                                             0,
                                             ae[var34 * 3] - (Game.cameraX << 8) >> 8,
                                             ae[var34 * 3 + 1] - (Game.cameraX << 8) >> 8,
                                             0,
                                             0,
                                             0
                                          );
                                    }
                                 }
                              }
                           }

                           if (Game.s(1)
                              && (
                                 this.type == 196608
                                    || this.type == 65545
                                    || this.type == 65542
                                    || this.type == 65543
                                    || this.type == 41
                                    || this.type == 43
                                    || this.type == 57
                                    || this.type == 44
                                    || this.type == 47
                                    || this.type == 49
                                    || this.type == 65538
                                    || this.type == 53
                                    || this.type == 55
                                    || this.type == 60
                              )) {
                              this.p();
                              GameLib.graphics.setColor(16711680);
                              GameLib.graphics
                                 .drawRect(
                                    (this.bbox[0] + this.xFixed >> 8) - Game.cameraX,
                                    (this.bbox[1] + this.yFixed >> 8) - (Game.cameraY - Game.viewOffsetY),
                                    this.bbox[2] - this.bbox[0] >> 8,
                                    this.bbox[3] - this.bbox[1] >> 8
                                 );
                              GameLib.graphics.drawRect((this.xFixed >> 8) - Game.cameraX, (this.yFixed >> 8) - (Game.cameraY - Game.viewOffsetY), 1, 1);
                              if (this.type == 65545 || this.type == 65542 || this.type == 43 || this.type == 47 || this.type == 53 || this.type == 57) {
                                 GameLib.graphics.setColor(16711680);
                                 GameLib.graphics
                                    .drawRect(
                                       (this.params[0] >> 8) - Game.cameraX,
                                       (this.params[1] >> 8) - Game.cameraY,
                                       this.params[2] - this.params[0] >> 8,
                                       this.params[3] - this.params[1] >> 8
                                    );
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
      var0.setClip(0, Game.viewOffsetY, Game.viewWidth, Game.o);

      for (int var1 = 0; var1 < K; var1++) {
         for (int var2 = 0; var2 < J[var1][1]; var2++) {
            g(var1, var2);
            int var3 = L >> 8;
            int var4 = N >> 8;
            int var5 = M >> 8;
            int var6 = O >> 8;
            int var7 = Game.cameraX;
            int var8 = Game.cameraY;
            int var9 = var3 - var7;
            int var10 = var5 - var7;
            int var11 = var4 - var8;
            int var12 = var6 - var8;
            var0.setColor(16711680);
            var0.drawLine(var9, var11 - 1 + Game.viewOffsetY, var10, var12 - 1 + Game.viewOffsetY);
            var0.setColor(16776960);
            var0.drawLine(var9, var11 + Game.viewOffsetY, var10, var12 + Game.viewOffsetY);
            var0.setColor(255);
            var0.drawLine(var9, var11 + 1 + Game.viewOffsetY, var10, var12 + 1 + Game.viewOffsetY);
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

                  if ((this.flags & 16384) != 0 && player.F == this && player.state == 3) {
                     player.yFixed = this.yFixed + this.bbox[1] - 256;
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
      switch (this.type) {
         case 196608:
            if ((var2 & 256) == 0 && player.D()) {
               if ((var1 == 0 || var1 == 10 || var1 == 11) && Player.x(this.getAnim()) != this.getAnim()) {
                  return;
               } else {
                  var1 = player.y(var1);
                  super.drawFlags = G[0];
               }
            }
         default:
            if (var1 != super.getAnim() || (var2 & 1) != 0) {
               this.ad = false;
               if ((var2 & 32) != 0) {
                  this.yFixed = this.yFixed + this.bbox[3];
               }

               super.setAnim(var1, -1);
               this.setAFrame(0);
               super.aframeTimer = 0;
               this.i = 0;
               this.j = 0;
               if ((var2 & 2) == 0) {
                  this.velX = 0;
               }

               if ((var2 & 4) == 0) {
                  this.velY = 0;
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
               this.yFixed = this.yFixed + this.bbox[3];
            }

            if ((this.flags & 16384) != 0 && player.F == this && player.state == 3) {
               player.yFixed = this.yFixed + this.bbox[1] - 256;
            }
      }
   }

   public final boolean t() {
      if ((this.flags & 1073741824) != 0 && (this).ad) {
         Game.b(this);
         return true;
      } else {
         if ((this.flags & 262144) != 0 || (this.flags & 1048576) != 0 || (this.flags & 2097152) != 0) {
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
                  if ((var2.flags & 262144) != 0 && var4.type == 65547) {
                     if (var4.state == 0 || var4.state == 3) {
                        break label235;
                     }

                     if (var2.b(var4, false)) {
                        var4.e(var2);
                        var2.a(var4, 1);
                        var10000 = true;
                        break;
                     }
                  }

                  if ((var2.flags & 1048576) != 0 && var4.type == 49) {
                     if (var2.b(var4, false)) {
                        var2.a(var4, 3);
                        var10000 = true;
                        break;
                     }

                     if (movingActorsOverlap(var4, player)) {
                        player.a(var4, 3);
                        var10000 = true;
                        break;
                     }
                  }

                  if ((var2.flags & 2097152) != 0 && var4.type == 50 && var2.b(var4, false)) {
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

         if ((this.flags & 495) != 0) {
            boolean var16;
            label248: {
               Player var5 = player;
               int var6 = this.flags;
               if ((var5.drawFlags & 8388608) == 0 && this != var5 && (this.bbox[1] > 0 || this.type != 45)) {
                  if (this.bbox[2] <= this.bbox[0] || this.bbox[3] <= this.bbox[1]) {
                     var16 = false;
                     break label248;
                  }

                  if (var5.bbox[2] <= var5.bbox[0] || var5.bbox[3] <= var5.bbox[1]) {
                     var16 = false;
                     break label248;
                  }

                  if (var5 != player || var5.state != 20) {
                     E.c(var5);
                     int var9 = this.b(var5, var6);
                     if (player.state == 3 && player.F == this || var9 != 0) {
                        if ((this.flags & 524288) != 0) {
                           player.a(this, 0);
                           Game.a(1, -1, false);
                        }

                        switch (this.type) {
                           case 44:
                              if (player.F != this) {
                                 if (this.params[0] != 15) {
                                    this.setAnim(this.params[0] + 1, 0);
                                 }

                                 player.F = this;
                                 player.a(this, 1, 0);
                              }
                              break;
                           case 45:
                              player.F = this;
                              player.xFixed = this.xFixed;
                              player.a(this, 1, 0);
                              break;
                           case 47:
                              if (player.F != this) {
                                 player.F = this;
                                 player.a(this, 1, 0);
                              }
                              break;
                           case 55:
                              if (player.F != this) {
                                 player.F = this;
                                 player.a(this, 1, 0);
                              }
                        }
                     }

                     int var10;
                     int var11 = (var10 = var6 >> 5) & 511;
                     if (E.velX * var5.velX < 0) {
                        E.velX = var5.velX;
                     }

                     if (E.velY * var5.velY < 0) {
                        E.velY = var5.velY;
                     }

                     int var12;
                     if ((var12 = this.b(E, var11)) != 0) {
                        if (this.type == 65538 && this.state == 1 && (player.getAnim() == 4 || player.getAnim() == 6 || player.getAnim() == 181)) {
                           this.a(player, 0);
                           var16 = true;
                           break label248;
                        }

                        boolean var13 = (super.drawFlags & 1) == 0;
                        if ((var12 & 12) != 0 && var5.F != this) {
                           if ((this.flags & 32768) == 0) {
                              player.a(0, true);
                           } else if (Math.abs(player.x()) > 1792) {
                              player.a(1792, true);
                           }

                           int var14 = 2139062143;
                           if ((var12 & 4) != 0) {
                              if (var13) {
                                 var14 = this.xFixed + this.bbox[2] - player.bbox[0] + 512;
                              } else {
                                 var14 = this.xFixed + this.bbox[0] - player.bbox[2] - 512;
                              }
                           }

                           if ((var12 & 8) != 0) {
                              if (!var13) {
                                 var14 = this.xFixed + this.bbox[2] - player.bbox[0] + 512;
                              } else {
                                 var14 = this.xFixed + this.bbox[0] - player.bbox[2] - 512;
                              }
                           }

                           if (var14 != 2139062143) {
                              E.c(player);
                              E.I = 33;
                              E.velX = var14 - E.xFixed;
                              E.velY = 0;
                              E.P = -1;
                              E.w();
                              player.xFixed = E.xFixed;
                           }
                        }

                        if (var5 == player && (var12 & 3) != 0) {
                           int var15 = player.yFixed + player.bbox[3] - (this.yFixed + this.bbox[1]);
                           if ((var12 & 1) != 0 && player.F != this && (var15 <= 0 || var15 < this.velY + player.velY)) {
                              player.a(this, 1, 0);
                              if ((this.flags & 65536) == 0) {
                                 player.velY = 0;
                              }
                           }

                           if ((var12 & 2) != 0) {
                              player.yFixed = this.yFixed + this.bbox[3] - player.bbox[1];
                              if ((this.flags & 65536) == 0) {
                                 player.velY = 0;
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
         if (((var2 = this.H[0])[0] & 16) != 0 && this.velX != 0 && (this.H[0][2] != 0 || this.H[2][0] != 0)) {
            if ((this.I & 32) != 0) {
               if (this.velX > 0) {
                  if (this.velX >= 4096) {
                     this.xFixed = ((this.xFixed + this.bbox[2] + 256 >> 8) / 16 << 8 << 4) - 256 - this.bbox[2] - (this.velX - 4096 >> 2);
                  } else {
                     this.xFixed = ((this.xFixed + this.bbox[2] + 256 >> 8) / 16 << 8 << 4) - 256 - this.bbox[2] - 768;
                  }
               } else {
                  this.xFixed = ((this.xFixed + this.bbox[0] - 256 + 4096 >> 8) / 16 << 8 << 4) + 256 - this.bbox[0];
               }
            }

            if ((this.I & 8) != 0) {
               this.velX = 0;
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
               if (this.velY > 0) {
                  this.yFixed = ((this.yFixed + this.bbox[3] + 256 >> 8) / 16 << 8 << 4) - 256 - this.bbox[3];
               } else {
                  this.yFixed = ((this.yFixed + this.bbox[1] - 256 + 4096 >> 8) / 16 << 8 << 4) + 256 - this.bbox[1];
               }
            }

            if ((this.I & 16) != 0) {
               if (this.type == 65543) {
                  if (this.params[2] == 1 && this.velY > 0) {
                     this.velY = -(this.velY - (this.velY >> 1));
                  } else {
                     this.velY = 0;
                  }
               } else {
                  this.velY = 0;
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
         if (this.type == 196608 && var1 && (this.state == 0 || this.state == 3 || player.D())) {
            this.velX = 0;
         }

         ai = false;
         return true;
      }
   }

   private boolean G() {
      if (this.velY == 0 && this.velX == 0) {
         return false;
      } else {
         int var1 = -1;
         int var2 = -1;
         int var3 = this.xFixed;
         int var4 = this.yFixed;

         for (int var5 = 0; var5 < K; var5++) {
            int var6 = r(var5);
            if ((this.type != 196608 || (var6 & 16384) != 16384) && pointInRect(var3, var4, J[var5][2], J[var5][3], J[var5][4], J[var5][5])) {
               for (int var7 = 0; var7 < J[var5][1]; var7++) {
                  if (b(var3, var4, var5, var7, this.velX, this.velY) && (var3 != G[0] || var4 != G[1])) {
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
            this.xFixed = G[0];
            this.yFixed = G[1];
            this.T = (super.drawFlags & 1) == 0;
            this.a(this.P, this.Q, this.velX, this.velY, (super.drawFlags & 1) == 0);
            this.U = G[0];
            this.R = this.xFixed;
            this.S = this.yFixed;
            this.z(0);
            this.velY = 0;
            this.velX = 0;
            if (this.type == 65543 && this.params[2] == 1) {
               this.params[4] = 0;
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
      this.xFixed = var1.xFixed;
      this.yFixed = var1.yFixed;
      this.velX = var1.velX;
      this.velY = var1.velY;

      for (int var2 = 0; var2 < 4; var2++) {
         this.bbox[var2] = var1.bbox[var2];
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
               var7 = (var1.velX < 0 || this.velX > 0) && var1.xFixed >= this.xFixed;
               var8 = 0;
               var9 = 6;
            } else {
               var7 = (var1.velX > 0 || this.velX < 0) && var1.xFixed <= this.xFixed;
               var8 = 2;
               var9 = 4;
            }

            if (var6 || var7) {
               if (var7) {
                  G[var8] = G[var8] + var1.velX;
                  G[var9] = G[var9] + this.velX;
               }

               if (a(G, 0, G, 4)) {
                  var5 = 4;
               }

               if (var7) {
                  G[var8] = G[var8] - var1.velX;
                  G[var9] = G[var9] - this.velX;
               }
            }
         }

         if ((var2 & 8) == 8) {
            boolean var10;
            byte var11;
            byte var12;
            if ((super.drawFlags & 1) == 0) {
               var10 = (var1.velX > 0 || this.velX < 0) && var1.xFixed <= this.xFixed;
               var11 = 2;
               var12 = 4;
            } else {
               var10 = (var1.velX < 0 || this.velX > 0) && var1.xFixed >= this.xFixed;
               var11 = 0;
               var12 = 6;
            }

            if (var6 || var10) {
               if (var10) {
                  G[var11] = G[var11] + var1.velX;
                  G[var12] = G[var12] + this.velX;
               }

               if (a(G, 0, G, 4)) {
                  var5 |= 8;
               }

               if (var10) {
                  G[var11] = G[var11] - var1.velX;
                  G[var12] = G[var12] - this.velX;
               }
            }
         }

         if ((var2 & 1) == 1) {
            boolean var13 = (var1.velY > 0 || this.velY < 0) && this.yFixed + (this.bbox[1] + this.bbox[3]) / 2 >= var1.yFixed + var1.bbox[3];
            if (var6 || var13) {
               if (var13) {
                  G[3] = G[3] + var1.velY;
                  G[5] = G[5] + this.velY;
               }

               if (a(G, 0, G, 4)) {
                  var5 |= 1;
               }

               if (var13) {
                  G[3] = G[3] - var1.velY;
                  G[5] = G[5] - this.velY;
               }
            }
         }

         if ((var2 & 2) == 2) {
            boolean var14 = (var1.velY < 0 || this.velY > 0) && this.yFixed + (this.bbox[3] + this.bbox[1]) / 2 <= var1.yFixed + var1.bbox[1];
            if (var6 || var14) {
               if (var14) {
                  G[1] = G[1] + var1.velY;
                  G[7] = G[7] + this.velY;
               }

               if (a(G, 0, G, 4)) {
                  var5 |= 2;
               }

               if (var14) {
                  G[1] = G[1] - var1.velY;
                  G[7] = G[7] - this.velY;
               }
            }
         }

         return var5;
      }
   }

   public final boolean b(int var1, int var2, int var3) {
      int var4 = approxDistance(var1 - this.xFixed, var2 - this.yFixed);
      int var5;
      if ((var5 = Math.abs(var3)) > var4) {
         var5 = var4;
      }

      if (var4 >> 8 == 0) {
         return true;
      } else if (var5 == 0) {
         if (this.xFixed == var1 && this.yFixed == var2) {
             return true;
         } else {
             return false;
         }
      } else {
         int var6 = var5 * (var1 - this.xFixed >> 8) / (var4 >> 8);
         int var7 = var5 * (var2 - this.yFixed >> 8) / (var4 >> 8);
         if (var6 == 0) {
            this.xFixed = var1;
         }

         if (var7 == 0) {
            this.yFixed = var2;
         }

         int var8 = var6 + this.xFixed;
         int var9 = var7 + this.yFixed;
         if (this.xFixed <= var1 != var8 <= var1) {
            var8 = var1;
         }

         if (this.yFixed <= var2 != var9 <= var2) {
            var9 = var2;
         }

         this.xFixed = var8;
         this.yFixed = var9;
         if (var8 >> 8 == var1 >> 8 && var9 >> 8 == var2 >> 8) {
             return true;
         } else {
             return false;
         }
      }
   }

   public final boolean a(Actor var1, boolean var2) {
      var1.y(0);
      this.y(4);
      if (var2) {
         G[3] = G[3] + var1.velY;
      } else {
         G[3] = this.yFixed + this.bbox[3] - 256;
      }

      return a(G, 0, G, 4);
   }

   private boolean b(Actor var1, boolean var2) {
      var1.y(0);
      this.y(4);
      return a(G, 0, G, 4);
   }

   private void y(int var1) {
      if (this.type == 47) {
         G[var1] = this.bbox[0];
         G[var1 + 1] = this.bbox[1];
         G[var1 + 2] = this.bbox[2];
         G[var1 + 3] = this.bbox[3];
         return;
      } else {
         G[var1] = this.xFixed + this.bbox[0];
         G[var1 + 1] = this.yFixed + this.bbox[1];
         G[var1 + 2] = this.xFixed + this.bbox[2];
         G[var1 + 3] = this.yFixed + this.bbox[3];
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

         if (this.bbox[2] > this.bbox[0] && this.bbox[3] > this.bbox[1]) {
            if ((this.I & 2) != 0 && this.velY > 0) {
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
               if (this.type == 196608 && this.state == 0 && this.velY == 0) {
                  var8 = 1024;
               }

               int var9 = (this.yFixed + this.bbox[3] + var8 >> 8) / 16;
               int var10 = (this.xFixed + this.bbox[0] >> 8) / 16;
               int var11 = (this.xFixed + this.bbox[2] + 4096 - 256 >> 8) / 16;
               if (var10 == var11 && this.bbox[0] != this.bbox[2]) {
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

            if ((this.I & 2) != 0 && this.velY < 0) {
               int var15 = 0;
               boolean var16 = true;
               byte var17 = 0;
               int var18 = (this.yFixed + this.bbox[1] - 256 >> 8) / 16;
               int var19 = (this.xFixed + this.bbox[0] >> 8) / 16;
               int var20 = (this.xFixed + this.bbox[2] + 4096 - 256 >> 8) / 16;
               if (var19 == var20 && this.bbox[0] != this.bbox[2]) {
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

            if ((this.I & 1) != 0 && this.velX != 0) {
               int var24 = 0;
               boolean var25 = true;
               byte var26 = 0;
               int var27;
               if (this.velX > 0) {
                  var27 = (this.xFixed + this.bbox[2] + 256 >> 8) / 16;
               } else {
                  int var28;
                  var27 = (var28 = this.xFixed + this.bbox[0] - 256 >> 8) / 16;
                  if (var28 < 0 && var27 == 0) {
                     var27 = -1;
                  }
               }

               int var29 = (this.yFixed + this.bbox[1] >> 8) / 16;
               int var30 = (this.yFixed + this.bbox[3] + 4096 - 256 >> 8) / 16;
               if (var29 == var30 && this.bbox[1] != this.bbox[3]) {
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
         if (this.type == 196608) {
            if (player.D()) {
               player.G();
               this.ac = false;
               return;
            }

            if (player.state == 5 || player.state == 16 && (player.q & 2048) != 0) {
               this.ac = false;
               return;
            }
         } else if (this.P >= 0 && (super.drawFlags & 2048) != 0) {
            this.d(this.U, 0);
            this.ac = false;
            return;
         }

         if (this.velX == 0 && this.velY == 0 && (this.I & 4) == 0) {
            this.ac = false;
         } else {
            boolean var1 = false;
            boolean var2 = false;
            int var3 = this.velX;
            int var4 = this.velY;
            int var5;
            if ((var5 = Math.abs(var3)) < Math.abs(var4)) {
               var5 = Math.abs(var4);
            }

            short var6 = 3840;
            short var7 = 3840;
            int var8 = var5 / 3840;
            int var9 = this.xFixed;
            int var10 = this.yFixed;
            int var11 = var9;
            if (this.type == 196608) {
               if (player.L()) {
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
               this.xFixed += var13;
               int var14 = var7;
               if (var4 < 0) {
                  var14 = -var7;
               }

               if (Math.abs(var4) < Math.abs(var14)) {
                  var14 = var4;
               }

               var4 -= var14;
               this.yFixed += var14;
               this.v();
               if (this.type == 196608) {
                  if (!player.J()) {
                     break;
                  }
               } else {
                  if ((super.drawFlags & 2048) != 0 && this.G()) {
                     break;
                  }

                  this.u();
                  if ((this.flags & 1024) != 0 && player.F == this) {
                     player.xFixed = player.xFixed + (this.xFixed - var9);
                     player.yFixed = player.yFixed + (this.yFixed - var10);
                  }
               }

               if (this.velX == 0) {
                  var3 = 0;
                  var6 = 0;
               }

               if (this.velY == 0) {
                  var4 = 0;
                  var7 = 0;
               }

               if (var3 == 0 && var4 == 0) {
                  break;
               }

               var9 = this.xFixed;
               var10 = this.yFixed;
            }

            if (this.xFixed != var11 && this.type == 196608) {
               E.c(this);
               E.I = 33;
               E.velX = E.xFixed - var11;
               int var15 = 256;
               if (256 > Math.abs(E.velX)) {
                  var15 = Math.abs(E.velX);
               }

               int var16 = E.velX;
               int var17 = -(E.velX < 0 ? -1 : (var16 > 0 ? 1 : 0)) * var15;
               E.xFixed += var17;
               int var18 = E.xFixed;
               E.velY = 0;
               E.P = -1;
               E.v();
               E.u();
               if (var18 != E.xFixed) {
                  this.xFixed = E.xFixed;
               }
            }

            this.ac = false;
         }
      }
   }

   public final int d(int var1, int var2) {
      int var3 = this.R;
      int var4 = this.S;
      int var5 = this.xFixed;
      int var6 = this.yFixed;
      int var7 = 0;
      if (var1 > 0 && this.P >= 0) {
         a(this.R, this.S, var1, this.P, this.Q, this.T);
         int var8 = G[0] - this.R;
         int var9 = G[1] - this.S;
         this.velX = var8;
         this.velY = var9;
         int var10 = this.velX;
         int var11 = this.velY;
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
               this.xFixed += var16;
               this.R += var16;
               int var17 = var15;
               if (var9 < 0) {
                  var17 = -var15;
               }

               if (Math.abs(var9) < Math.abs(var17)) {
                  var17 = var9;
               }

               var9 -= var17;
               this.yFixed += var17;
               this.S += var17;
               if (a(this.R, this.S, this.P, this.Q, this.T, (var2 & 1) != 0)) {
                  if (this.type != 196608 || !player.E() && !player.F()) {
                     this.U = a(this.P, this.Q, this.U, this.T);
                  }

                  if (this.U < 0) {
                     this.U = -this.U;
                  }

                  this.Q = (short)G[0];
                  if (this.type == 196608) {
                     if ((this.state & -2147483648) == 0) {
                        if ((r(this.P) & 15) == 1 && (f(this.P, this.Q) & 4096) == 0) {
                           player.i(2, this.q);
                        } else {
                           player.i(1, this.q);
                        }
                     }

                     player.H();
                     this.setAnim(player.y(this.getAnim()), 14);
                     super.drawFlags = G[0];
                  }

                  this.R = G[1];
                  this.S = G[2];
                  this.xFixed = this.R;
                  this.yFixed = this.S;
                  int var19 = var1 - approxDistance(var3 - this.R, var4 - this.S) + this.V;
                  if ((this.flags & 1024) != 0 && player.F == this) {
                     player.xFixed = player.xFixed + (this.xFixed - var5);
                     player.yFixed = player.yFixed + (this.yFixed - var6);
                  }

                  int var20 = this.d(var19, var2);
                  this.z(2);
                  return var20;
               }

               if ((this.I & 3) != 0) {
                  this.bbox[3] = this.bbox[3] - 512;
                  this.v();
                  this.bbox[3] = this.bbox[3] + 512;
                  if (this.type == 196608) {
                     player.K();
                  }
               }

               if (var10 == this.velX && var11 == this.velY) {
                  if (this.type == 196608 && (this.state & -2147483648) == 0) {
                     if (player.J()) {
                        continue;
                     }
                  } else {
                     if (b(this.R, this.S, this.P, this.Q)) {
                        continue;
                     }

                     if ((var2 & 6) != 0) {
                        boolean var21 = this.T;
                        this.A(this.P);
                        this.xFixed = this.R;
                        this.yFixed = this.S;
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

               this.xFixed -= var16;
               this.R -= var16;
               this.yFixed -= var17;
               this.S -= var17;
               this.U = 0;
               break;
            }

            if ((this.flags & 1024) != 0 && player.F == this) {
               player.xFixed = player.xFixed + (this.xFixed - var5);
               player.yFixed = player.yFixed + (this.yFixed - var6);
            }

            return var7;
         }
      } else {
         return 0;
      }
   }

   public final void a(int var1, boolean var2) {
      if (this.P < 0) {
         this.velX = var1;
         if (var2 && (super.drawFlags & 1) != 0 || !var2 && (super.drawFlags & 1) == 0) {
            this.velX = -var1;
            return;
         }
      } else {
         this.U = var1;
      }
   }

   public final int x() {
      if (this.P < 0) {
         return this.velX;
      } else {
         if (this.T) {
             return this.U;
         } else {
             return -this.U;
         }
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
               if (var10 > 0) {
                   return true;
               } else {
                   return false;
               }
            } else if (var3 < 0) {
               if (var10 < 0) {
                   return true;
               } else {
                   return false;
               }
            } else if (var4 > 0) {
               if (var11 > 0) {
                   return true;
               } else {
                   return false;
               }
            } else {
               if (var4 < 0) {
                   if (var11 < 0) {
                       return true;
                   } else {
                       return false;
                   }
               } else {
                   return true;
               }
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
         int var5 = approxDistance(var3, var4);
         var6 = var0 * var4 / var5;
         var7 = var0 * var3 / var5;
         if (var3 != 0 && var4 != 0) {
            switch(e(var1, var2)) {
                case 3:
                    var6 = -var6;
                case 4:
                default:
                    break label33;
                case 2:
                    var6 = -var6;
                    break;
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
               var7 = -var7;
            }
         } else if (!var5) {
            var7 = -var7;
         }

         var8 = var1 + var7;
      } else if (N == O) {
         int var9 = var2;
         if (L < M) {
            if (!var5) {
               var9 = -var9;
            }
         } else if (var5) {
            var9 = -var9;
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
         if ((f(var0, var1) & 32768) != 0) {
             return 4;
         } else {
             return 2;
         }
      } else {
         if ((f(var0, var1) & 32768) != 0) {
             return 3;
         } else {
             return 1;
         }
      }
   }

   public static int r(int var0) {
      if (var0 < 0) {
          return 0;
      } else {
          return J[var0][0];
      }
   }

   public static int s(int var0) {
      if (var0 < 0) {
      }

      return J[var0][1];
   }

   public static int f(int var0, int var1) {
      if ((r(var0) & 32768) == 0) {
         return 0;
      } else {
         int[] var10000 = J[var0];
         int var2 = var1;
         return var10000[var2 + 6 + 3 * J[var0][1] + 2];
      }
   }

   private static int i(int var0, int var1) {
      int[] var10000 = J[var0];
      int var2 = var1;
      return var10000[var2 + 6 + 2 * J[var0][1] + 2];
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
      if (betweenWithMargin(var0, L, M, 32768) && betweenWithMargin(var1, N, O, 32768)) {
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
            return between(var10, L, M);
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
            } else if (var32 == 0L && var38 == 0L && between(var8, var15, var13) && between(var14, var9, var11)) {
               G[0] = var8;
               G[1] = var14;
               var10000 = true;
            } else if (var34 == 0L && var36 == 0L && between(var15, var8, var10) && between(var9, var14, var12)) {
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
               if (pointInRect(G[0] >> 8, G[1] >> 8, var8, var9, var10, var11) && pointInRect(G[0] >> 8, G[1] >> 8, L, N, M, O)) {
                   return true;
               } else {
                   return false;
               }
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
      if ((Math.abs(var5 - var7) < 512 || between(var0, var5, var7)) && (Math.abs(var6 - var8) < 512 || between(var1, var6, var8))) {
          return true;
      } else {
          return false;
      }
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
      int var3 = approxDistance(this.xFixed - L >> 8, this.yFixed - N >> 8);
      this.Q = 0;
      this.T = true;
      this.R = L;
      this.S = N;
      g(var1, var2 - 1);
      int var4 = approxDistance(this.xFixed - M >> 8, this.yFixed - O >> 8);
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
      int var10 = this.yFixed;
      int var11 = this.xFixed;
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

      if (G[2] < this.yFixed) {
         var3 = !var3;
      }

      return var3;
   }

   private void H() {
      switch (this.state) {
         case 0:
            this.setAnim(this.params[1], 0);
            this.state = 2;
            return;
         case 2:
            if (Game.o(Game.B)) {
               this.Y++;
            }

            if (movingActorsOverlap(this, player)) {
               player.a(this, 3);
               return;
            } else if (Game.o(Game.B) && this.Y > 25) {
               this.Y = 0;
               Game.b(this);
            }
      }
   }

   private void I() {
      switch(this.state) {
          case 0:
              this.setAnim(this.params[1], 0);
              this.state = 1;
              this.flags |= 262144;
              return;
          case 1:
              ((Actor) player).b(G);
              this.y(4);
              if (a(G, 0, G, 4) && (ag() || this.S())) {
                  this.a(player, 0);
                  return;
              }
              if (A != null && movingActorsOverlap(this, A)) {
                  this.a(A, 0);
                  return;
              }
              if ((this).ad && this.getAnim() == this.params[1] + 1) {
                  this.state = 3;
                  this.setAnim(6, 0);
                  if (A != null) {
                      Game.b(this);
                      return;
                  }
              }
              break;
          case 3:
              if (!pointInRect(this.xFixed, this.yFixed, Game.nearRect)) {
                  this.state = 0;
              }
          }
   }

   private void J() {
      switch (this.state) {
         case 0:
            this.setAnim(this.params[1], 0);
            this.state = 1;
            return;
         case 1:
            switch (this.params[1]) {
               case 0:
                  if (A.state != 32) {
                     return;
                  }

                  this.state = 2;
                  A.velY = -3072;
                  if (A.xFixed >= this.xFixed - 3840 && A.xFixed <= this.xFixed + 3840) {
                     A.velX = 0;
                  } else {
                     A.velX = (this.xFixed - A.xFixed) * A.velY / (this.yFixed - A.yFixed);
                  }

                  A.flags &= -386;
                  return;
               case 1:
                  if (movingActorsOverlap(this, player) && this.getAnim() == 1 && A.state == 25) {
                     A.state = 32;
                     this.setAnim(2, 128);
                     this.state = 2;
                     A.setAnim(10, 0);
                  }

                  return;
               default:
                  return;
            }
         case 2:
            switch (this.params[1]) {
               case 0:
                  if (A.state == 32 && movingActorsOverlap(this, A) && A.velY != 0) {
                     A.velX = 0;
                     A.velY = 0;
                     Game.b(Game.y);
                     A.setAnim(12, 128);
                  }

                  if (A.state == 33) {
                     this.state = 1;
                  }

                  if (A.state == 32 && B.getAnim() != 56) {
                     if (B.xFixed < this.xFixed - 2560) {
                        B.xFixed += 1280;
                     }

                     if (B.xFixed > this.xFixed + 2560) {
                        B.xFixed -= 1280;
                        return;
                     }
                  }
                  break;
               case 1:
                  if (A.state == 33) {
                     this.state = 1;
                     this.setAnim(1, 0);
                  }
            }
         case 3:
      }
   }

   private void K() {
      switch (this.state) {
         case 1:
            this.setAnim(3, 0);
            this.velY = 0;
            this.velX = 2560;
            this.params[2] = 0;
            this.yFixed = Game.y.bbox[1] + 11520;
            return;
         case 2:
            this.setAnim(3, 0);
            this.params[7] = (Game.y.bbox[0] + Game.y.bbox[2]) / 2;
            this.params[8] = Game.y.bbox[1] + 11520;
            this.yFixed = Game.y.bbox[1] + 11520;
            return;
         case 6:
            this.setAnim(31, 0);
            this.params[9] = 0;
            this.params[11] = 0;
            this.yFixed = Game.y.bbox[1] + 11520;
            this.velX = 0;
            this.velY = 0;
            return;
         case 7:
            this.setAnim(7, 128);
            this.params[9] = 0;
            return;
         case 27:
            if (this.params[25] == 0) {
               X = 0;
               if (this.params[1] == 5) {
                  this.state = 14;
                  this.velX = -2560;
                  if ((super.drawFlags & 1) == 0) {
                     super.drawFlags ^= 1;
                  }

                  Game.b(Game.y);
                  this.params[25] = 1;
                  this.params[23] = 0;
                  X = 10;
                  return;
               }
            }

            this.params[23]++;
            this.state = 13;
            int var1;
            switch (var1 = aj[this.params[23] % aj.length]) {
               case 0:
                  this.params[10] = 1;
                  return;
               case 1:
                  this.params[10] = 6;
                  return;
               case 2:
                  if (this.params[25] == 0) {
                     this.params[10] = 1;
                     return;
                  } else if (this.params[25] == 1) {
                     this.params[10] = 35;
                  }
            }
         default:
            return;
         case 35:
            this.setAnim(3, 0);
            this.velY = 0;
            this.velX = 2560;
      }
   }

   private static int b(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      int var8 = var4;
      int var9 = var4 + var6;
      int var10 = var5;
      int var11 = var5 + var7;
      if (var8 > Math.max(var0, var2)) {
         return 0;
      } else if (var9 < Math.min(var0, var2)) {
         return 0;
      } else if (var10 > Math.max(var1, var3)) {
         return 0;
      } else if (var11 < Math.min(var1, var3)) {
         return 0;
      } else {
         int var12;
         int var13;
         int var14;
         int var15;
         if (var0 - var2 == 0) {
            if (var2 < var8 || var2 > var9) {
               return 0;
            }

            var12 = var2;
            var13 = var10;
            var14 = var2;
            var15 = var11;
         } else {
            int var16;
            if ((var16 = GameLib.fixedDiv(var1 - var3, var0 - var2)) == 0) {
               if (var3 < var10 || var3 > var11) {
                  return 0;
               }

               var12 = var8;
               var13 = var3;
               var14 = var9;
               var15 = var3;
            } else {
               int var17 = -GameLib.fixedMul(var16, var2) + var3;
               var12 = var8;
               if ((var13 = GameLib.fixedMul(var16, var12) + var17) < var10 || var13 > var11) {
                  var13 = var13 < var10 ? var10 : var11;
                  if ((var12 = GameLib.fixedDiv(var17 - var13, -var16)) < var8 || var12 > var9) {
                     return 0;
                  }
               }

               var14 = var9;
               if ((var15 = GameLib.fixedMul(var16, var14) + var17) < var10 || var15 > var11) {
                  var15 = var15 < var10 ? var10 : var11;
                  if ((var14 = GameLib.fixedDiv(var17 - var15, -var16)) < var8 || var14 > var9) {
                     return 0;
                  }
               }
            }
         }

         al[0][0] = var12;
         al[0][1] = var13;
         al[1][0] = var14;
         al[1][1] = var15;
         if (var12 == var14 && var13 == var15) {
             return 1;
         } else {
             return 2;
         }
      }
   }

   private void L() {
      switch (this.state) {
         case 1:
            int var1 = this.params[1] > 1 ? 30 : 48;
            this.setAnim(var1, 0);
            this.velY = 0;
            this.velX = 0;
            this.params[2] = 0;
            this.yFixed = 35840;
            this.xFixed = (this.params[21] + this.params[22]) / 2;
            B.state = 1;
            B.params[1] = -1;
            this.params[23] = 1;
            return;
         case 2:
            this.params[23] = 1;
            return;
         case 19:
            this.setAnim(23, 0);
            this.velX = 1024;
            this.yFixed = 47513;
            this.velY = 0;
            B.xFixed = 38400;
            B.yFixed = 34816;
            B.params[1] = 2;
            B.setAnim(15, 0);
            B.velX = 2560;
            B.velY = 0;
            return;
         case 20:
            this.params[23] = 2;
            int var3 = this.params[1] > 1 ? 7 : 45;
            this.setAnim(var3, 128);
            this.yFixed = 35840;
            this.xFixed = (this.params[21] + this.params[22]) / 2;
            break;
         case 27:
            if (this.params[25] == 0 && this.params[1] == 1) {
               this.state = 28;
               this.params[24] = Game.cameraX << 8;
               Game.b(Game.y);
               this.setAnim(3, 0);
               B.state = 1;
               B.params[1] = -1;
               if (C != null) {
                  for (int var2 = 0; var2 < 2; var2++) {
                     C[var2].state = 2;
                     Game.b(C[var2]);
                  }

                  C = null;
               }

               this.flags &= -386;
               this.params[25] = 1;
               this.params[26] = 0;
               return;
            }

            if (this.params[23] == 1) {
               this.state = 13;
               this.params[10] = 20;
            } else if (this.params[23] == 2) {
               this.state = 13;
               this.params[10] = 1;
            }

            if ((super.drawFlags & 1) != 0) {
               super.drawFlags ^= 1;
               return;
            }
      }
   }

   private void M() {
      int var1 = this.params[1] > 1 ? 7 : 45;
      int var2 = this.params[1] > 1 ? 8 : 46;
      switch(this.state) {
          case 20:
              this.xFixed = (this.params[21] + this.params[22]) / 2;
              if (this.getAnim() == var1 && (this).ad) {
                  this.state = 21;
                  this.params[7] = this.xFixed >> 8;
                  this.params[8] = 107;
                  return;
              }
              break;
          case 21:
              this.xFixed = (this.params[21] + this.params[22]) / 2;
              if (this.getAnim() != var2) {
                  this.params[7] = this.params[7] - 12;
                  if (this.params[7] < (Game.updateRect[0] >> 8) - 30) {
                      this.setAnim(var2, 128);
                  }
              }
              if (this.getAnim() == var2 && (this).ad) {
                  this.state = 22;
                  if (this.params[25] == 0) {
                      this.params[7] = (this.xFixed >> 8) - 27;
                  } else {
                      this.params[7] = (this.xFixed >> 8) + 27;
                  }
                  this.params[8] = 116;
                  return;
              }
              break;
          case 22:
              this.xFixed = (this.params[21] + this.params[22]) / 2;
              if (this.params[25] == 0) {
                  this.params[7] = this.params[7] - 12;
              } else {
                  this.params[7] = this.params[7] + 12;
              }
              if (this.params[7] >= (Game.updateRect[0] >> 8) - 30 && this.params[7] <= (Game.updateRect[2] >> 8) + 30) {
                  break;
              }
              this.state = 23;
              this.setAnim(10, 0);
              this.xFixed = Game.updateRect[0] - 7680;
              this.yFixed = this.params[1] > 1 ? 29696 : 25600;
              this.velX = 3481;
              this.params[9] = 0;
              this.velY = 0;
              B.params[1] = 3;
              int var5 = this.params[1] > 3 ? 15 : 37;
              if (this.params[1] <= 1) {
                  var5 = 38;
              }
              B.setAnim(var5, 0);
              B.xFixed = Game.updateRect[0] - 30720;
              int var10001 = this.params[1];
              boolean var10002 = true;
              B.yFixed = 30720;
              B.velX = 1280;
              B.velY = 0;
              return;
          case 23:
              if (this.params[9] < 40) {
                  this.yFixed = this.yFixed + this.velY;
                  this.xFixed = this.xFixed + this.velX;
                  if (this.xFixed >= 753920) {
                      this.xFixed = 753920;
                  }
                  int var6 = player.xFixed - this.xFixed;
                  int var7 = player.yFixed - this.yFixed;
                  if (var6 > 0 && (super.drawFlags & 1) != 0 || var6 < 0 && (super.drawFlags & 1) == 0) {
                      super.drawFlags ^= 1;
                  }
                  this.velX = var6 * 3481 / approxDistance(var6, var7);
                  this.params[9]++;
                  return;
              }
              this.setAnim(36, 128);
              if (this.getAnim() == 36 && (this).ad) {
                  this.params[9] = 0;
                  this.state = 24;
                  this.velX = 0;
                  this.velY = 3481;
                  this.flags |= 385;
                  return;
              }
              break;
          case 24:
              this.yFixed = this.yFixed + this.velY;
              this.xFixed = this.xFixed + this.velX;
              if (movingActorsOverlap(this, player)) {
                  player.a(this, 0);
              }
              this.v();
              if (this.u()) {
                  this.state = 25;
                  this.setAnim(11, 128);
                  this.velX = 0;
                  this.velY = 0;
                  Game.a(3, 3, 3);
                  Game.a(1, -1, false);
                  if (this.params[1] > 1) {
                      if (B.xFixed < this.xFixed - 17920) {
                          B.velX = (this.xFixed - 17920 - B.xFixed << 9) / (this.params[1] > 1 ? 29696 : 25600 - B.yFixed);
                          return;
                      }
                      if (B.xFixed > this.xFixed + 17920) {
                          B.velX = (B.xFixed - (this.xFixed + 17920) << 9) / (this.params[1] > 1 ? 29696 : 25600 - B.yFixed);
                          return;
                      }
                      B.velX = 0;
                      return;
                  }
              }
              break;
          case 25:
              if (this.getAnim() == 11 && (this).ad) {
                  C = new Actor[2];
                  for (int var10 = 0; var10 < 2; var10++) {
                      short[] var11;
                      (var11 = new short[2])[0] = (short) (var10 + 13);
                      var11[1] = (short) var10;
                      int var12 = A.xFixed;
                      Actor var13;
                      (var13 = createDynamicActor(59, 30, var12 >> 8, 225, var11)).m();
                      var13.drawFlags |= 8388608;
                      var13.drawFlags |= 1073741824;
                      C[var10] = var13;
                  }
                  this.setAnim(12, 128);
              }
              if (this.getAnim() == 12 && (this).ad) {
                  this.state = 26;
                  this.setAnim(10, 0);
                  this.velX = 0;
                  this.velY = -2048;
                  int var15 = this.params[1] > 3 ? 15 : 37;
                  if (this.params[1] <= 1) {
                      var15 = 38;
                  }
                  B.setAnim(var15, 0);
                  B.velX = 2560;
                  B.velY = 0;
                  this.flags &= -386;
                  player.F = null;
                  return;
              }
              break;
          case 26:
              if (this.params[1] != 1 || this.params[25] != 0) {
                  this.xFixed = this.xFixed + this.velX;
                  this.yFixed = this.yFixed + this.velY;
              }
              B.xFixed = B.xFixed + B.velX;
              B.yFixed = B.yFixed + B.velY;
              if (this.yFixed <= 12800) {
                  this.velX = 2560;
                  this.velY = 0;
              }
              boolean var16 = false;
              boolean var17;
              if (this.params[1] == 1 && this.params[25] == 0) {
                  var17 = actorOverlapsRect(B, Game.updateRect);
              } else {
                  var17 = actorOverlapsRect(this, Game.updateRect);
              }
              if (!var17) {
                  this.state = 13;
                  this.params[10] = 27;
                  this.setAnim(35, 0);
                  this.yFixed = 37376;
                  this.xFixed = (this.params[21] + this.params[22]) / 2;
                  if ((super.drawFlags & 1) != 0) {
                      super.drawFlags ^= 1;
                      return;
                  }
              }
              break;
          case 32:
              this.xFixed = this.xFixed + this.velX;
              this.yFixed = this.yFixed + this.velY;
              if (movingActorsOverlap(this, B) && B.getAnim() == 38) {
                  B.setAnim(56, 128);
                  a(1073741824, 7, 5, this.xFixed >> 8, this.yFixed >> 8, this.layer + 1, 0);
              }
              if (B.getAnim() == 56) {
                  Actor var18 = B;
                  if (B.ad) {
                      B.setAnim(50, 0);
                  }
              }
              if (this.velY == 0) {
                  if (this.getAnim() == 12 && (this).ad) {
                      this.state = 33;
                      this.setAnim(10, 0);
                      this.velY = 2048;
                      this.velX = 0;
                      B.setAnim(38, 0);
                      B.velY = 0;
                      B.velX = 2560;
                      return;
                  }
                  if (movingActorsOverlap(this, player) && player.getAnim() == 6) {
                      this.setAnim(36, 128);
                      a(1073741824, 7, 5, this.xFixed >> 8, this.yFixed >> 8, this.layer + 1, 0);
                  }
                  if (this.getAnim() == 36 && (this).ad) {
                      this.state = 34;
                      this.setAnim(10, 0);
                      this.velX = 0;
                      this.velY = 0;
                      return;
                  }
              }
              break;
          case 33:
              this.xFixed = this.xFixed + this.velX;
              this.yFixed = this.yFixed + this.velY;
              B.xFixed = B.xFixed + B.velX;
              B.yFixed = B.yFixed + B.velY;
              if (this.yFixed >= 12800) {
                  this.velX = 2560;
                  this.velY = 0;
              }
              if (!actorOverlapsRect(this, Game.updateRect)) {
                  this.state = 13;
                  this.params[10] = 27;
                  this.setAnim(35, 0);
                  this.yFixed = 37376;
                  this.xFixed = (this.params[21] + this.params[22]) / 2;
                  if ((super.drawFlags & 1) != 0) {
                      super.drawFlags ^= 1;
                      return;
                  }
              }
              break;
          case 34:
              this.xFixed = this.xFixed + this.velX;
              this.yFixed = this.yFixed + this.velY;
              this.velY += 1024;
              if (movingActorsOverlap(this, B)) {
                  B.state = 5;
                  B.setAnim(57, 128);
                  a(49, 21, 0, B.xFixed >> 8, B.yFixed >> 8, 30, 0);
              }
              this.v();
              if (this.u()) {
                  this.velX = 0;
                  this.velY = 0;
              }
          }
   }

   private void N() {
      if (movingActorsOverlap(this, player)) {
         player.a(this, 0);
      }

      switch (this.state) {
         case 1:
            if (this.params[1] != -1) {
               this.state = 2;
               return;
            }

            this.state = 4;
            return;
         case 2:
            if (A.state == 4) {
               this.state = 4;
               return;
            }
            break;
         case 4:
            this.setAnim(this.params[0], 0);
            super.drawFlags &= -8388609;
            this.velX = 0;
            this.velY = 3481;
            this.state = 8;
            Game.a(1, -1, false);
            return;
         case 8:
            this.yFixed = this.yFixed + this.velY;
            this.xFixed = this.xFixed + this.velX;
            if (this.params[1] != -1) {
               if (this.yFixed >= ae[3 * this.params[1] + 1]) {
                  this.state = 16;
                  this.setAnim(24, 128);
                  this.yFixed = ae[3 * this.params[1] + 1];
                  a(49, 21, 0, this.xFixed >> 8, this.yFixed >> 8, 30, 0);
                  return;
               }
            } else {
               this.v();
               if (this.u()) {
                  this.state = 16;
                  this.setAnim(24, 128);
                  this.velX = 0;
                  this.velY = 0;
                  a(49, 21, 0, this.xFixed >> 8, this.yFixed >> 8, 30, 0);
                  return;
               }
            }
            break;
         case 16:
            if (this.getAnim() == 24 && (this).ad) {
               this.state = 32;
               if (this.params[1] == -1) {
                  short[] var2;
                  (var2 = new short[3])[0] = 0;
                  var2[1] = 3;
                  var2[2] = 0;
                  return;
               }
            }
            break;
         case 32:
            if (this.params[1] == -1) {
               Game.b(this);
               return;
            }

            this.state = 64;
            super.drawFlags |= 8388608;
            this.xFixed = 0;
            this.yFixed = 0;
            boolean var3 = true;

            for (int var4 = 0; var4 < 3; var4++) {
               if (C[var4].state != 64) {
                  var3 = false;
                  break;
               }
            }

            if (var3) {
               A.state = 5;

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
         (var3 = createDynamicActor(58, 30, var2 >> 8, -10, var1)).I = 4;
         var3.m();
         var3.drawFlags |= 1073741824;
         C[var0] = var3;
      }
   }

   private void P() {
      switch (this.state) {
         case 1:
            this.state = 2;
            return;
         case 2:
            if (A.state == 25) {
               this.state = 4;
               return;
            }
            break;
         case 4:
            this.setAnim(this.params[0], 0);
            super.drawFlags &= -8388609;
            this.velX = 3072 * (this.params[1] == 0 ? 1 : -1);
            this.velY = 0;
            this.state = 8;
            return;
         case 8:
            this.yFixed = this.yFixed + this.velY;
            this.xFixed = this.xFixed + this.velX;
            if (movingActorsOverlap(this, player)) {
               player.a(this, 0);
            }

            if (this.Y++ > 15) {
               this.state = 32;
               return;
            }

            if (Game.y == null) {
               return;
            }

            if (!actorOverlapsRect(this, Game.y.bbox)) {
               this.state = 32;
               return;
            }
            break;
         case 32:
            this.state = 64;
            super.drawFlags |= 8388608;
            this.velX = 0;
            this.velY = 0;
            this.Y = 0;
            Game.b(this);
      }
   }

   private void Q() {
      switch(this.state) {
          case 0:
              this.state = 1;
              return;
          case 1:
              if (this.params[1] == -1) {
                  super.drawFlags |= 8388608;
                  return;
              }
              super.drawFlags &= -8388609;
              this.state = this.params[1];
              this.params[1] = -1;
              return;
          case 2:
              this.xFixed = A.xFixed;
              return;
          case 3:
              switch(A.state) {
                  case 23:
                      this.xFixed = this.xFixed + this.velX;
                      if (this.xFixed < A.xFixed - 12800) {
                          this.velX = 1280;
                      } else if (this.xFixed > A.xFixed + 12800) {
                          this.velX += -1280;
                      } else {
                          this.velX = (A.xFixed - this.xFixed) * 1280 / 12800;
                      }
                  case 24:
                      break;
                  case 25:
                      if (A.params[25] == 0) {
                          if (this.yFixed < 29696) {
                              this.yFixed += 512;
                              this.xFixed = this.xFixed + this.velX;
                          } else {
                              this.yFixed = 29696;
                              if (this.getAnim() == 15 || this.getAnim() == 37) {
                                  this.setAnim(49, 0);
                              }
                              this.velY = 0;
                              this.velX = 0;
                          }
                          int var1 = A.params[1] > 3 ? 15 : 37;
                          if (movingActorsOverlap(this, player) && (this.getAnim() == var1 || this.getAnim() == 49)) {
                              A.a(player, 0);
                              a(1073741824, 7, 5, this.xFixed >> 8, (this.yFixed >> 8) + 4, this.layer + 1, 0);
                          }
                          if ((this.getAnim() == 19 || this.getAnim() == 39) && (this).ad) {
                              this.setAnim(var1, 0);
                              A.setAnim(10, 0);
                              A.state = 26;
                              A.flags &= -386;
                              player.F = null;
                              this.velX = 2560;
                              this.velY = 0;
                              A.velX = 0;
                              A.velY = -2048;
                              this.state = 4;
                              break;
                          }
                      } else if (movingActorsOverlap(this, player)) {
                          if (player.xFixed + player.bbox[0] < this.xFixed + this.bbox[0] || player.xFixed + player.bbox[2] > this.xFixed + this.bbox[2]) {
                              player.velX = -player.velX;
                              if (player.xFixed + player.bbox[0] < this.xFixed + this.bbox[0]) {
                                  player.xFixed = this.xFixed + this.bbox[0] - player.bbox[2];
                              }
                              if (player.xFixed + player.bbox[2] > this.xFixed + this.bbox[2]) {
                                  player.xFixed = this.xFixed + this.bbox[2] - player.bbox[0];
                                  break;
                              }
                          } else {
                              player.velY = -player.velY;
                              player.yFixed = this.yFixed + this.bbox[3] - player.bbox[1];
                          }
                          return;
                      }
                      return;
                  default:
                      return;
                  }
              break;
          case 5:
              if (this.getAnim() == 57 && (this).ad) {
                  A.state = 12;
              }
          }
   }

   public final void y() {
      if (B != null) {
          return;
      }
      short[] var1;
      (var1 = new short[2])[0] = 15;
      var1[1] = -1;
      Actor var2;
      (var2 = createDynamicActor(60, 30, 0, 0, var1)).m();
      var2.drawFlags |= 8388608;
      var2.drawFlags |= 1073741824;
      this.layer = 19;
      B = var2;
   }

   private static boolean R() {
      if (player.D()) {
         if (player.U >= 5824) {
            return true;
         }
      } else if (Math.abs(player.velX) > 5824) {
         return true;
      }

      return false;
   }

   private boolean S() {
      if (player.getAnim() == 226
         || player.getAnim() == 227
         || player.getAnim() == 228
         || player.getAnim() == 230
         || player.getAnim() == 231
         || player.getAnim() == 232
         || player.getAnim() == 233
         || player.state == 10 && player.q == 1
         || this.type == 65542 && this.state == 512) {
             return true;
         } else {
             return false;
         }
   }

   private void T() {
      boolean var1;
      int var2;
      label278: {
         var1 = (super.drawFlags & 1) == 0;
         var2 = this.xFixed;
         if (player.state == 10 && player.q == 1) {
            Player var5 = player;
            if ((player.drawFlags & 1) != 0 && this.xFixed < var5.xFixed || (var5.drawFlags & 1) == 0 && this.xFixed > var5.xFixed) {
               boolean var10000;
               label262: {
                  ((Actor)player).b(G);
                  this.y(4);
                  boolean var7 = (player.drawFlags & 1) == 0;
                  if ((this.flags & 262144) != 0) {
                     if (GameLib.abs(this.yFixed - player.yFixed) > 12288) {
                        var10000 = false;
                        break label262;
                     }

                     if (var7) {
                        if (this.xFixed < player.xFixed) {
                           var10000 = false;
                           break label262;
                        }
                     } else if (this.xFixed > player.xFixed) {
                        var10000 = false;
                        break label262;
                     }

                     if (approxDistance(player.xFixed - this.xFixed, player.yFixed - this.yFixed) > 16384) {
                        var10000 = false;
                        break label262;
                     }
                  }

                  var10000 = true;
               }

               if (var10000) {
                  this.a(player, 2);
                  var10000 = true;
                  break label278;
               }
            }
         }

         boolean var18 = false;
      }

      if (!this.S() && movingActorsOverlap(this, player) && this.state != 16 && this.state != 32 && this.state != 256) {
         if ((R() || player.getAnim() == 6 || player.getAnim() == 181 || player.getAnim() == 182 || ag()) && this.getAnim() != 72) {
            this.a(player, 0);
         } else if (player.getAnim() != 180) {
            player.a(this, 0);
         }
      }

      switch(this.state) {
          case 1024:
              this.state = 1;
              if (this.params[21] > 0) {
                  Game.k(0);
                  Game.l(0);
                  Game.a(0, 4, true);
                  return;
              }
              break;
          case 1:
              this.setAnim(this.params[8], 6);
              this.flags |= 262144;
              if (var1) {
                  this.velX = 512;
              } else {
                  this.velX = -512;
              }
              if (actorOverlapsRect(player, this.params) && (player.xFixed - var2 < 0 && !var1 || player.xFixed - var2 > 0 && var1) && Math.abs(player.xFixed - var2) <= 20480 && player.params[17] <= 0 && this.xFixed < this.params[2] && this.xFixed > this.params[0]) {
                  this.setAnim(this.params[10], 0);
                  this.state = 4;
                  return;
              }
              int var9;
              if (((var9 = var2 + this.velX) <= this.params[5] || !var1) && (var9 >= this.params[4] || var1)) {
                  this.xFixed = this.xFixed + this.velX;
                  return;
              }
              this.setAnim(this.params[9], 0);
              this.state = 2;
              return;
          case 2:
              if (this.o() < this.getAFrameCount() - 1) {
                  return;
              }
              if (var1) {
                  this.velX = -512;
                  this.c(true);
              } else {
                  this.velX = 512;
                  this.c(false);
              }
              if (this.yFixed != this.params[7]) {
                  this.velX = this.params[6] - this.xFixed >> 4;
                  this.velY = this.params[7] - this.yFixed >> 4;
                  this.setAnim(this.params[8], 6);
                  this.state = 64;
                  return;
              }
              this.state = 1;
              return;
          case 4:
              if (this.o() < this.getAFrameCount() - 1) {
                  return;
              }
              this.setAnim(this.params[11], 134);
              this.state = 8;
              this.params[6] = this.xFixed;
              return;
          case 8:
              if (Math.abs(this.xFixed - this.params[6]) < 20480 && this.getAnim() != 72 || !this.ad && this.getAnim() == 72) {
                  if (var1) {
                      this.velX = 1536;
                  } else {
                      this.velX = -1536;
                  }
                  int var11;
                  if ((var11 = var2 + this.velX) <= this.params[2] && var11 >= this.params[0]) {
                      this.xFixed = this.xFixed + this.velX;
                      return;
                  }
                  this.velX = 0;
                  this.state = 1;
                  return;
              }
              this.state = 1;
              return;
          case 16:
              this.xFixed = this.xFixed + this.velX;
              this.yFixed = this.yFixed - this.velY;
              if (this.ad) {
                  Game.D++;
                  this.setAnim(this.params[13], 0);
                  this.state = 32;
                  return;
              }
              break;
          case 32:
              if (this.o() == this.getAFrameCount() - 1) {
                  if (this.params[21] > 0) {
                      Game.k(0);
                      Game.l(0);
                      Game.o();
                  }
                  Game.b(this);
                  return;
              }
              break;
          case 64:
              if (GameLib.abs(this.yFixed - this.params[7]) <= GameLib.abs(this.velY)) {
                  this.xFixed = this.params[6];
                  this.yFixed = this.params[7];
                  this.state = 1;
                  return;
              }
              this.xFixed = this.xFixed + this.velX;
              this.yFixed = this.yFixed + this.velY;
              return;
          case 128:
              if (this.ad) {
                  this.setAnim(this.params[9], 0);
                  this.state = 2;
                  return;
              }
              break;
          case 256:
              if (this.params[15] != 10 && this.params[15] != 8) {
                  this.xFixed = this.xFixed + this.velX;
                  this.yFixed = this.yFixed - this.velY;
              }
              if (this.ad) {
                  if (this.params[15] != 10 && this.params[15] != 8) {
                      this.flags |= 262144;
                      if (this.params[18] < 1) {
                          this.setAnim(this.params[13], 0);
                          this.state = 32;
                          this.params[18] = 0;
                          return;
                      }
                      if ((player.xFixed >= this.xFixed || !var1) && (player.xFixed <= this.xFixed || var1)) {
                          this.state = 1;
                          return;
                      }
                      this.setAnim(this.params[9], 0);
                      this.state = 2;
                      return;
                  }
                  if (this.params[15] == 10) {
                      this.params[15] = 9;
                  } else if (this.params[15] == 8) {
                      this.params[15] = 7;
                  }
                  this.setAnim(this.params[15], 6);
                  return;
              }
              break;
          case 512:
              boolean var15 = false;
              if (this.getAnim() == this.params[24] && this.o() >= 10) {
                  var15 = true;
                  if (this.xFixed > player.xFixed) {
                      this.velX = 2048;
                  } else {
                      this.velX = -2048;
                  }
                  this.xFixed = this.xFixed + this.velX;
                  Game.a(3, 2, 5);
              }
              this.flags |= 262144;
              if (this.ad) {
                  if ((this.params[21] > 0 || !var15) && this.params[18] >= 1) {
                      this.state = 1;
                      return;
                  }
                  this.params[18] = 0;
                  Game.D++;
                  this.setAnim(this.params[13], 0);
                  this.state = 32;
                  return;
              }
              break;
          case 2048:
              if (this.ad) {
                  this.state = 1;
              }
          }
   }

   private void U() {
      if (this.params[2] == 1) {
         this.params[3] = this.params[3] + GameLib.frameDeltaMs;
      }

      switch(this.state) {
          case 1:
              this.setAnim(this.params[0], 6);
              switch(this.params[0]) {
                  case 0:
                      this.params[1] = 4;
                      this.state = 2;
                      return;
                  case 2:
                  case 5:
                  case 12:
                  case 15:
                  case 16:
                      this.state = 8;
                  case 1:
                  case 4:
                  case 7:
                  case 9:
                  case 11:
                  case 14:
                  default:
                      return;
                  case 3:
                      this.params[1] = 2;
                      this.state = 2;
                      return;
                  case 6:
                      this.params[1] = 16;
                      this.state = 2;
                      return;
                  case 8:
                      this.params[1] = 1;
                      this.state = 2;
                      return;
                  case 10:
                      this.params[1] = 8;
                      this.state = 2;
                      return;
                  case 13:
                      this.params[1] = 32;
                      this.state = 2;
                      return;
                  }
          case 2:
              this.w(0);
              if (this.params[2] == 1) {
                  this.xFixed = this.xFixed + this.velX;
                  this.yFixed = this.yFixed + this.velY;
                  this.velY = this.velY + this.params[4];
                  this.velX = this.velX - (this.velX >> 4);
                  this.G();
                  this.v();
                  this.u();
                  if (this.params[3] < 8 * GameLib.frameDeltaMs) {
                      return;
                  }
                  if (this.params[3] >= player.params[22]) {
                      Game.b(this);
                      return;
                  }
              }
              if (this.params[1] == 1) {
                  if (GameLib.abs(player.xFixed - this.xFixed) < player.params[21] && GameLib.abs(player.yFixed - this.yFixed) < player.params[21]) {
                      this.params[6] = 1;
                  }
                  if (this.params[6] == 1) {
                      int var1 = GameLib.abs(player.xFixed - this.xFixed) / 3;
                      int var2 = GameLib.abs(player.yFixed - this.yFixed) / 3;
                      if (GameLib.abs(player.xFixed - this.xFixed) < 2560 || GameLib.abs(player.yFixed - this.yFixed) < 2560) {
                          var1 = GameLib.abs(player.xFixed - this.xFixed);
                          var2 = GameLib.abs(player.yFixed - this.yFixed);
                      }
                      if (player.xFixed < this.xFixed) {
                          var1 = -var1;
                      }
                      if (player.yFixed < this.yFixed) {
                          var2 = -var2;
                      }
                      this.xFixed += var1;
                      this.yFixed += var2;
                  }
              }
              if (movingActorsOverlap(player, this)) {
                  this.a(player, 0);
                  return;
              }
              break;
          case 4:
              if (this.o() == this.getAFrameCount() - 1) {
                  Game.b(this);
                  return;
              }
              break;
          case 8:
              if (this.params[1] != 1) {
                  if (super.posY - this.velY < 55) {
                      Game.f(this.params[0], 3000);
                      Game.b(this);
                      return;
                  }
                  super.posX = super.posX - this.velX;
                  super.posY = super.posY - this.velY;
              }
          }
   }

   private static void a(short var0) {
      short[] var1;
      (var1 = new short[3])[0] = 0;
      var1[1] = var0;
      var1[2] = 10;
      Actor var2;
      (var2 = createDynamicActor(65543, 6, player.xFixed >> 8, player.yFixed >> 8, var1)).posX = player.posX;
      var2.posY = player.posY - 35;
      var2.velX = var2.posX - 10 >> 2;
      var2.velY = var2.posY - 55 >> 2;
      var2.params[5] = 1;
      var2.m();
   }

   private void V() {
      switch(this.state) {
          case 1:
              this.setAnim(0, 0);
              this.p();
              player.p();
              if (this.bbox != null && player.bbox != null) {
                  if (R()) {
                      if (movingActorsOverlap(this, player)) {
                          this.a(player, 0);
                          return;
                      }
                  } else if (actorOverlapsRect(player, this.params)) {
                      this.velY = 5120;
                      this.velX = 0;
                      this.params[4] = 0;
                      this.state = 2;
                      return;
                  }
              }
              break;
          case 2:
              Actor var1;
              Actor var10000 = var1 = this;
              var10000.yFixed = var10000.yFixed - var1.velY;
              var1.xFixed = var1.xFixed + var1.velX;
              var1.velY -= 512;
              if (var1.velY < 0 && var1.params[4] == 1) {
                  var1.setAnim(4, 0);
                  var1.state = 4;
              } else if (Math.abs(var1.velY) == 5632 && var1.params[4] == 0) {
                  var1.setAnim(0, 0);
                  var1.state = 1;
              } else if (var1.params[4] == 1) {
                  var1.setAnim(3, 6);
              } else {
                  if (var1.velY <= 0) {
                      if (var1.velY < 0) {
                          var1.setAnim(2, 4);
                      }
                      return;
                  }
                  var1.setAnim(1, 4);
              }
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
         var2[var4] = Game.q(this.params[var4 + 3]);
      }

      for (int var5 = 0; var5 < 3; var5++) {
         var3[var5] = Game.q(this.params[var5 + 6]);
      }

      boolean var6 = false;

      for (int var7 = 0; var7 < 3; var7++) {
         if (var2[var7] != null) {
            if (!pointInRect(var2[var7].xFixed, var2[var7].yFixed, this.bbox[0], this.bbox[1], this.bbox[2], this.bbox[3])) {
               var6 = false;
               break;
            }

            var6 = true;
         }
      }

      if (var6) {
         switch (this.params[2]) {
            case 0:
            case 1:
               for (int var8 = 0; var8 < 3; var8++) {
                  if (var1) {
                     if (this.params[var8 + 6] >= 0) {
                        if (this.params[2] == 0) {
                           Game.u(this.params[var8 + 6]);
                        } else if (this.params[2] == 1) {
                           Game.s();
                        }
                        break;
                     }
                  } else if (var3[var8] != null) {
                     if (this.params[2] == 0) {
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

         if (this.params[2] != 1 && this.params[2] != 0 || var1) {
            Game.b(this);
         }
      }
   }

   private void W() {
      Actor[] var1 = new Actor[3];
      Actor[] var2 = new Actor[3];

      for (int var3 = 0; var3 < 3; var3++) {
         var1[var3] = Game.q(this.params[var3 + 1]);
      }

      boolean var4 = false;
      boolean var5 = this.params[0] < 10;
      boolean var6 = this.params[0] % 10 <= 2;
      int var7 = this.params[0] % 10;

      for (int var8 = 0; var8 < 3; var8++) {
         if (var7 != 0 && var7 != 3) {
            if (var7 != 4 && var7 != 1) {
               if ((var7 == 5 || var7 == 2) && this.params[var8 + 1] >= 0) {
                  if (var1[var8] == null || var1[var8].E()) {
                     var4 = false;
                     break;
                  }

                  var4 = true;
               }
            } else if (this.params[var8 + 1] >= 0) {
               if (var1[var8] == null || !var1[var8].E()) {
                  var4 = false;
                  break;
               }

               var4 = true;
            }
         } else if (this.params[var8 + 1] >= 0) {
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
               var2[var9] = Game.q(this.params[var9 + 4]);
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
               if (this.params[var10 + 4] >= 0) {
                  if (var5) {
                     Game.u(this.params[var10 + 4]);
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
      if (this.ab <= 0) {
          return true;
      } else {
          return false;
      }
   }

   public final void A() {
      int var1;
      if (((var1 = this.params[2]) & 1) != 0) {
         Game.cameraMinX = 0;
      }

      if ((var1 & 4) != 0) {
         Game.cameraMaxX = (Game.mapWidthTiles << 4) - Game.viewWidth;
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
      if (((var2 = this.params[2]) & 1) != 0 && var1.xFixed < (Game.cameraMinX << 8) + 6144) {
         var1.xFixed = (Game.cameraMinX << 8) + 6144;
         var1.velX = 0;
      }

      if ((var2 & 4) != 0 && var1.xFixed > (Game.cameraMaxX + Game.viewWidth << 8) - 6144) {
         var1.xFixed = (Game.cameraMaxX + Game.viewWidth << 8) - 6144;
         var1.velX = 0;
      }
   }

   private void X() {
      if (this.state == 0) {
         if (this.containsPlayer()) {
            this.state = 1;
            if (Game.y != this) {
               Game.r();
            }

            Game.y = this;
            Actor var1;
            int var2;
            if (((var2 = (var1 = this).params[2]) & 1) != 0) {
               Game.cameraMinX = var1.xFixed >> 8;
            }

            if ((var2 & 4) != 0) {
               Game.cameraMaxX = (var1.xFixed >> 8) + var1.params[0] - Game.viewWidth;
            }

            if ((var2 & 2) != 0) {
               Game.x = var1.yFixed >> 8;
            }

            if ((var2 & 8) != 0) {
               Game.v = (var1.yFixed >> 8) + var1.params[1] - Game.o;
            }

            return;
         }
      } else if (this.state == 1 && !this.containsPlayer()) {
         if (Game.y == this) {
            Game.r();
         }

         this.A();
         this.state = 0;
         return;
      }
   }

   private void Y() {
      this.setAnim(this.params[1], 0);
   }

   private void Z() {
      this.Y();
      if (Game.cameraX * Game.mapHeightTiles / Game.mapWidthTiles > (Game.mapHeightTiles << 4) - Game.viewWidth) {
         this.xFixed = this.params[2] - ((Game.mapHeightTiles << 4) - Game.viewWidth) + Game.cameraX << 8;
         this.yFixed = this.params[3] - 0 / Game.q + Game.cameraY << 8;
         return;
      } else {
         this.xFixed = this.params[2] - Game.cameraX * Game.mapHeightTiles / Game.mapWidthTiles + Game.cameraX << 8;
         this.yFixed = this.params[3] - 0 / Game.q + Game.cameraY << 8;
      }
   }

   public static Actor a(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      Actor var7;
      (var7 = createDynamicActor(var0, var1, var3, var4, null)).layer = (byte)var5;
      var7.drawFlags |= -1073741824 | var6;
      var7.setAnim(var2, 128);
      return var7;
   }

   public final void B() {
      if (this.params != null && (this.params[0] != 0 || this.params[1] != 0)) {
         this.xFixed = this.xFixed + this.params[0];
         this.yFixed = this.yFixed + this.params[1];
         this.p();
      }
   }

   private void aa() {
      switch (this.state) {
         case 0:
            this.setAnim(this.params[1], 0);
            if (movingActorsOverlap(this, player)) {
               this.setAnim(this.params[1] + 1, 128);
               this.state = 1;
               return;
            }
            break;
         case 1:
            if ((this).ad) {
               this.setAnim(this.params[1] + 2, 128);
               this.state = 2;
               return;
            }
            break;
         case 2:
            if (!actorOverlapsRect(this, Game.updateRect)) {
               this.setAnim(this.params[1], 128);
               this.state = 0;
            }
      }
   }

   private void ab() {
      int var1 = player.sprite.getAFrameCount(81);
      if (this.params[9] == 0) {
         this.params[8] = 2275;
      } else {
         this.params[8] = -2275;
      }

      this.params[6] = this.params[6] + this.params[8];
      if (this.params[6] < -2275 * (var1 / 2)) {
         this.params[9] = 0;
         this.params[6] = -2275 * (var1 / 2);
      } else if (this.params[6] > 2275 * (var1 / 2)) {
         this.params[9] = 1;
         this.params[6] = 2275 * (var1 / 2);
      }

      if (this.state == 0 && player.F != this && player.state != 7 && Player.v(2) && player.state != 20) {
         this.params[7] = this.params[3] - 1;
         Player var2 = player;
         int var10000;
         if (var2.yFixed < this.yFixed) {
            var10000 = -1;
         } else {
            int var4 = 2304 * this.params[3];
            if (var2.xFixed > this.xFixed + var4) {
               var10000 = -1;
            } else if (var2.xFixed < this.xFixed - var4) {
               var10000 = -1;
            } else if (var2.yFixed > this.yFixed + var4 + 10240) {
               var10000 = -1;
            } else {
               var2.y(0);
               if ((super.drawFlags & 1) != 0) {
                  G[0] = var2.xFixed - 4096;
                  G[2] = var2.xFixed;
               } else {
                  G[0] = var2.xFixed;
                  G[2] = var2.xFixed + 4096;
               }

               int var5 = 2304 * this.params[7];
               int var6 = this.params[6] >> 8;
               int var7 = var5 * GameLib.cos(var6) >> 8;
               int var8 = var5 * GameLib.sin(var6) >> 8;
               if (var7 > 0) {
                  this.bbox[0] = this.xFixed - 1024;
                  this.bbox[2] = this.xFixed + var7 + 1024;
               } else {
                  this.bbox[0] = this.xFixed + var7 - 1024;
                  this.bbox[2] = this.xFixed + 1024;
               }

               this.bbox[1] = this.yFixed;
               this.bbox[3] = this.yFixed + var8 + var4 - var5;
               if (!rectsOverlap(G, this.bbox)) {
                  var10000 = -1;
               } else {
                  int var9 = 2304 * GameLib.sin(var6) >> 8;
                  int var10;
                  if ((var10 = (var2.yFixed - this.yFixed) / var9) < 0) {
                     var10 = 0;
                  }

                  if (var10 > this.params[3] - 2) {
                     var10 = this.params[3] - 2;
                  }

                  var10000 = var10 < 0 ? -1 : var10 & 65534;
               }
            }
         }

         int var11 = var10000;
         if (var10000 >= 0) {
            this.params[7] = var11;
            player.F = this;
            this.state = 1;
            this.b(player);
            player.state = 7;
            player.setAnim(81, 0);
            this.C();
            return;
         }
      } else {
         if (this.state == 1) {
            if (this.params[7] < this.params[3] - 1) {
               this.params[7]++;
            }

            this.b(player);
            this.C();
            return;
         }

         if (this.state == 2) {
            this.params[10]++;
            if (this.params[10] > 5) {
               this.params[10] = 0;
               this.state = 0;
            }
         }
      }
   }

   final void C() {
      int var1 = player.sprite.getAFrameCount(81);
      int var3 = this.params[6] / 2275 + var1 / 2;
      if (this.params[9] == 0) {
         player.c(false);
      } else {
         player.c(true);
         var3 = var1 - var3;
      }

      if (var3 < 0) {
         var3 = 0;
      } else if (var3 >= var1) {
         var3 = var1 - 1;
      }

      player.setAnim(81, 0);
      player.setAFrame(var3);
   }

   public final void b(Actor var1) {
      if (Game.s(0)) {
          return;
      }
      int var2 = this.params[7] * 2304;
      int var3 = this.params[6] >> 8;
      int var4 = var2 * GameLib.cos(var3) >> 8;
      int var5 = var2 * GameLib.sin(var3) >> 8;
      var1.xFixed = this.xFixed + var4;
      var1.yFixed = this.yFixed + var5;
   }

   private void ac() {
      if ((this).ad) {
         switch (this.getAnim() % 3) {
            case 0:
            case 2:
               this.setAnim(this.params[0], 0);
               break;
            case 1:
               this.setAnim(this.params[0] + 2, 0);
         }
      }

      switch (this.state) {
         case 0:
            this.setAnim(this.params[0], 0);
            this.state = 1;
            break;
         case 1:
            if (this.params[0] != 15 && this.params[0] != 21) {
               this.params[9]++;
               if (this.params[9] > this.params[5]) {
                  this.state = 2;
                  this.params[9] = 0;
               }
            } else if (player.F == this) {
               this.setAnim(16, 0);
               this.state = 3;
               this.params[9] = 0;
            }

            this.velX = this.velY = 0;
            break;
         case 2:
            if (this.params[3] == 0) {
               this.velY = 0;
               int var2 = this.xFixed;
               if (Math.abs(Math.abs(this.xFixed - this.params[7]) - Math.abs(this.params[6])) <= this.params[4]) {
                  this.state = 1;
                  this.xFixed = this.params[7] + this.params[6];
                  this.params[7] = this.xFixed;
                  this.params[6] = -this.params[6];
               } else {
                  this.xFixed = this.xFixed + (this.params[6] > 0 ? this.params[4] : -this.params[4]);
               }

               this.velX = this.xFixed - var2;
            } else if (this.params[3] == 1) {
               this.velX = 0;
               int var3 = this.yFixed;
               if (Math.abs(Math.abs(this.yFixed - this.params[8]) - Math.abs(this.params[6])) <= this.params[4]) {
                  this.state = 1;
                  this.yFixed = this.params[8] + this.params[6];
                  this.params[8] = this.yFixed;
                  this.params[6] = -this.params[6];
               } else {
                  this.yFixed = this.yFixed + (this.params[6] > 0 ? this.params[4] : -this.params[4]);
               }

               this.velY = this.yFixed - var3;
            }
            break;
         case 3:
            if ((this).ad || this.xFixed < Game.updateRect[0] + 16640 || this.xFixed > Game.updateRect[2] - 16640) {
               if (player.F == this) {
                  player.F = null;
               }

               a(49, 21, 0, this.xFixed >> 8, this.yFixed >> 8, 30, 0);
               Game.b(this);
            }
      }

      if (player.F == this) {
         player.xFixed = player.xFixed + this.velX;
         player.yFixed = player.yFixed + this.velY;
         player.p();
      }
   }

   private void ad() {
      switch (this.state) {
         case 1:
            this.setAnim(1, 6);
            this.state = 2;
            return;
         case 2:
            if (movingActorsOverlap(player, this) || player.F == this) {
               this.state = 4;
               player.F = this;
               player.state = 3;
               Player.j(293872, -1);
               player.velX = 0;
               player.velY = 0;
               player.xFixed = this.xFixed;
               player.yFixed = this.yFixed + 4608;
               player.setAnim(160, 6);
               return;
            }
            break;
         case 4:
            if (A == null) {
               this.yFixed -= 2048;
               player.yFixed -= 2048;
            }

            this.params[3]++;
            player.params[20] = 20000;
            if (this.params[3] / 2 >= this.params[0] || Game.a(1038, true)) {
               this.setAnim(2, 0);
               this.state = 8;
               Player.O();
               player.F = null;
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
               this.state = 16;
               this.xFixed = this.params[1];
               this.yFixed = this.params[2];
               return;
            }
            break;
         case 16:
            if (this.o() == this.getAFrameCount() - 1) {
               this.setAnim(1, 0);
               this.state = 2;
               this.params[3] = 0;
            }
      }
   }

   private void d(Actor var1) {
      this.state = 3;
      if (var1.type == 42) {
         this.state = 4;
         this.F = var1;
      }

      player.i(5, 0);
      player.setAnim(175, 0);
      this.velX = this.velY = 0;
      this.xFixed = var1.xFixed;
      this.yFixed = var1.yFixed;
      player.yFixed += -7168;
      player.xFixed = player.xFixed + (((super.drawFlags & 1) == 0 ? 1 : -1) * 10 << 8);
      this.setAnim(10, 0);
      player.params[23] = this.params[3];
   }

   private void e(Actor var1) {
      boolean var2 = false;
      switch (this.state) {
         case 0:
            this.setAnim(0, 0);
            super.drawFlags |= 8388608;
            return;
         case 1:
            if (var1 != null) {
               if ((var1.flags & 8192) != 0) {
                  this.d(var1);
                  return;
               }

               if (var1.type == 47) {
                  if (this.velX > 0) {
                     this.xFixed = var1.bbox[0];
                  } else {
                     this.xFixed = var1.bbox[2];
                  }
               } else if (this.velX > 0) {
                  this.xFixed = var1.xFixed + var1.bbox[0];
               } else {
                  this.xFixed = var1.xFixed + var1.bbox[2];
               }

               var2 = true;
            }

            if (this.velX == 0 && this.velY == 0
               || this.velX > 0 && this.xFixed + this.bbox[2] + this.velX >= Game.updateRect[2]
               || this.velX < 0 && this.xFixed + this.bbox[0] + this.velX <= Game.updateRect[0]) {
               var2 = true;
            }

            if (var2) {
               this.velX = -this.velX;
               this.velY = -this.velY;
               this.state = 2;
               super.drawFlags &= -33554433;
               return;
            } else if (this.velY == 0) {
               this.a(4096, false, true, 2139062143);
               return;
            } else {
               if (this.velX == 0) {
                  this.a(-4096, true, 2139062143);
                  return;
               }

               int var3 = 4096 * GameLib.sin(this.params[3]) >> 8;
               int var4 = 4096 * GameLib.cos(this.params[3]) >> 8;
               this.a(Math.abs(var3), false, true, 2139062143);
               this.a(-Math.abs(var4), true, 2139062143);
               return;
            }
         case 2:
            if (var1 != null && (var1.flags & 8192) != 0) {
               this.d(var1);
               return;
            } else {
               if (this.b(player.xFixed, player.yFixed, this.velX)) {
                  this.state = 0;
                  super.drawFlags |= 8388608;
                  return;
               }

               this.a(4096, true, true, 2139062143);
               return;
            }
         case 3:
            this.setAnim(10, 0);
            this.velX = this.velY = 0;
            if (player.b(this.xFixed, this.yFixed, player.velX)) {
               this.state = 0;
               super.drawFlags |= 8388608;
               player.setAnim(176, 128);
               return;
            }

            player.a(896, true, true, 3360);
            return;
         case 4:
            this.setAnim(10, 0);
            this.velX = this.velY = 0;
            if (player.b(this.xFixed, this.yFixed, player.velX)) {
               if (approxDistance(player.xFixed - this.xFixed, player.yFixed - this.yFixed) <= 13516) {
                  this.F.params[7] = 0;
                  player.F = this.F;
                  this.F.state = 1;
                  this.F.b(player);
                  this.F.params[9] = (player.drawFlags & 1) == 0 ? 0 : 1;
                  this.F.params[6] = ((player.drawFlags & 1) == 0 ? -1 : 1) * (Math.abs(this.params[3]) % GameLib.ANGLE_90);
                  this.F.params[6] = this.F.params[6] << 8;
                  player.state = 7;
                  player.setAnim(81, 0);
                  this.F.C();
                  this.state = 0;
                  super.drawFlags |= 8388608;
                  this.F = null;
                  return;
               }
            } else {
               player.a(896, true, true, 3360);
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
      if (actorOverlapsRect(player, this.params)) {
         this.params[7] = 0;

         for (int var1 = 0; var1 < Game.levelActorCount; var1++) {
            Actor var2;
            if ((var2 = Game.levelActors[var1]).type == 65542 && var2.params[16] == this.actorId) {
               this.params[7]++;
            }
         }
      }

      switch (this.state) {
         case 0:
            this.setAnim(0, 0);
            if (!actorOverlapsRect(player, this.params)) {
               this.params[11] = 0;
               return;
            }

            this.params[11] = 1;
            this.params[6] = 0;
            if (this.params[13] != 100 && this.params[15] == 1) {
               return;
            }

            for (int var3 = 0; var3 < Game.levelActorCount; var3++) {
               Actor var4;
               if ((var4 = Game.levelActors[var3]).type == 65542 && var4.params[16] == this.actorId && var4.params[17] == this.params[4]) {
                  if (var4.params[17] == this.params[4]) {
                     this.params[6] = 1;
                  }

                  if (!var4.E()) {
                     if (var4.params[21] > 0 && this.params[15] == 0) {
                        this.params[15] = 1;
                        return;
                     }

                     ag = var4;
                     this.xFixed = ag.xFixed;
                     this.yFixed = ag.yFixed - 5120;
                     this.setAnim(0, 0);
                     this.state = 1;
                     return;
                  }
               }
            }

            if (this.params[6] == 0) {
               this.params[4]++;
            }

            if (this.params[4] > this.params[5]) {
               this.state = 3;
               return;
            }
            break;
         case 1:
            if (this.o() == this.getAFrameCount() - 1) {
               this.setAnim(1, 0);
               ag.m();
               boolean var5 = (ag.drawFlags & 1) == 0;
               if (player.xFixed - ag.xFixed < 0 && var5 || player.xFixed - ag.xFixed > 0 && !var5) {
                  ag.setAnim(ag.params[9], 0);
                  ag.state = 2;
               }

               this.state = 2;
               return;
            }
            break;
         case 2:
            if (this.o() == this.getAFrameCount() - 1) {
               this.state = 0;
               return;
            }
            break;
         case 3:
            this.params[13] = this.params[13] - 8;
            if (this.params[13] <= 0 || this.params[15] != 1) {
               Game.b(this);
               ag = null;
               D = null;
            }
      }
   }

   private void af() {
      switch (this.state) {
         case 0:
            if (movingActorsOverlap(player, this)) {
               player.a(this, 0);
            }
            break;
         case 1:
         case 2:
            if (movingActorsOverlap(player, this)) {
               player.setAnim(80, 128);
               player.i(20, 0);
               player.F = null;
            }
      }

      switch (this.state) {
         case 0:
            this.setAnim(0, 0);
            if (actorOverlapsRect(player, this.params)) {
               this.setAnim(1, 0);
               this.state = 1;
               return;
            }
            break;
         case 1:
            if ((this).ad) {
               this.setAnim(3, 6);
               this.state = 2;
               super.drawFlags |= Integer.MIN_VALUE;
               return;
            }
            break;
         case 2:
            if (pointInRect(this.xFixed, this.yFixed, Game.nearRect)) {
               Game.a(1, 1, 3);
            }

            if ((super.drawFlags & 1) != 0) {
               this.velX -= 1024;
            } else {
               this.velX += 1024;
            }

            this.velY += 768;
            if (pointInRect(this.xFixed, this.yFixed, Game.updateRect)) {
               if (this.velX > 1241) {
                  this.velX = 1241;
               } else if (this.velX < -1241) {
                  this.velX = -1241;
               }
            } else if (this.velX > 3226) {
               this.velX = 3226;
            } else if (this.velX < -3226) {
               this.velX = -3226;
            }

            if (GameLib.abs(this.velX) > 620) {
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
               this.xFixed = this.xFixed + this.velX;
               this.yFixed = this.yFixed + this.velY;
            }

            this.v();
            this.u();
      }
   }

   void a(Actor var1, int var2) {
      switch(this.type) {
          case 65543:
              Actor var3;
              switch((var3 = this).params[1]) {
                  case 1:
                      var3.setAnim(9, 0);
                      if (player.params[13] < 0) {
                          player.params[13] = 0;
                      }
                      if (var3.uniqueId == 29999) {
                          player.params[13] = player.params[13] + Player.ag;
                      } else if (var3.uniqueId == 29998) {
                          player.params[13] = player.params[13] + 5;
                      } else {
                          player.params[13]++;
                      }
                      if (player.params[13] > 999) {
                          player.params[13] = 999;
                      }
                      player.params[15]++;
                      if (player.params[15] > 100) {
                          player.params[15] = 100;
                      }
                      break;
                  case 2:
                      var3.setAnim(4, 0);
                      a((short) 5);
                      player.params[15] = player.params[15] + 30;
                      if (player.params[15] > 100) {
                          player.params[15] = 100;
                      }
                      break;
                  case 4:
                      var3.setAnim(1, 0);
                      a((short) 2);
                      if (player.params[13] < 0) {
                          player.params[13] = 0;
                      }
                      player.params[13] = player.params[13] + 5;
                      if (player.params[13] > 999) {
                          player.params[13] = 999;
                      }
                      player.params[15] = player.params[15] + 5;
                      if (player.params[15] > 100) {
                          player.params[15] = 100;
                      }
                      break;
                  case 8:
                      var3.setAnim(11, 0);
                      a((short) 12);
                      player.params[25] = 200;
                      Game.k(0);
                      Game.l(0);
                      Game.a(0, -1, false);
                      break;
                  case 16:
                      var3.setAnim(7, 0);
                      a((short) 16);
                      player.params[24] = 1;
                      Game.a(1, -1, false);
                      break;
                  case 32:
                      var3.setAnim(14, 0);
                      a((short) 15);
                      Game.k(0);
                      Game.l(0);
                      Game.a(0, -1, false);
                      player.params[14]++;
                      if (player.params[14] > 99) {
                          player.params[14] = 99;
                      }
                  }
              var3.state = 4;
              if (this.params[1] != 1) {
                  Game.C++;
                  return;
              }
              return;
          case 65542:
              if (this.state != 16 && this.state != 32 && this.state != 256 && this.getAnim() != 72) {
                  if ((var2 != 0 || ag() || this.params[21] > 0) && var2 != 4) {
                      if (var2 != 1 && !ag() && this.params[8] != 33) {
                          if (var2 == 2) {
                              this.c((player.drawFlags & 1) == 0);
                              if ((this.I & 128) != 0 && this.params[18] >= 1) {
                                  if (player.getAnim() == 230 && this.getAnim() != this.params[22]) {
                                      this.setAnim(this.params[22], 130);
                                      this.params[18]--;
                                  } else if (player.getAnim() == 231 && this.getAnim() != this.params[23]) {
                                      this.setAnim(this.params[23], 130);
                                      this.params[18]--;
                                  } else if (player.getAnim() == 232 && this.getAnim() != this.params[24]) {
                                      this.setAnim(this.params[24], 130);
                                      this.params[18]--;
                                  } else if (this.getAnim() != this.params[15] && (player.getAnim() == 226 || player.getAnim() == 227 || player.getAnim() == 228 || player.getAnim() == 229)) {
                                      this.setAnim(this.params[15], 130);
                                      this.params[18]--;
                                  }
                              } else if (this.params[18] >= 1) {
                                  if (player.getAnim() == 226 && this.getAnim() != 9) {
                                      this.setAnim(9, 130);
                                      this.params[18]--;
                                  } else if (player.getAnim() == 227 && this.getAnim() != 10) {
                                      this.setAnim(10, 130);
                                      this.params[18]--;
                                  } else if (player.getAnim() == 228 && this.getAnim() != 11) {
                                      this.setAnim(11, 130);
                                      this.params[18]--;
                                  } else if (player.getAnim() == 229 && this.getAnim() != 12) {
                                      this.setAnim(12, 130);
                                      this.params[18]--;
                                  } else if (player.getAnim() == 232) {
                                      this.params[18] = 0;
                                  }
                              }
                              if (player.getAnim() != 226 && player.getAnim() != 227 && player.getAnim() != 228 && player.getAnim() != 229) {
                                  player.y(0);
                              }
                              if (a(G, 0, G, 4)) {
                                  boolean var4 = false;
                                  int var5 = (this.yFixed + this.bbox[1] - 256) / 4096;
                                  if ((player.drawFlags & 1) != 0) {
                                      if (this.xFixed > G[0] + 256) {
                                          do {
                                              this.xFixed -= 1536;
                                          } while (Game.e((this.xFixed + this.bbox[0]) / 4096, var5) != 1 && this.xFixed >= G[0] + 256);
                                          this.xFixed += 1536;
                                      }
                                  } else if (this.xFixed < G[2] - 256) {
                                      do {
                                          this.xFixed += 1536;
                                      } while (Game.e((this.xFixed + this.bbox[2]) / 4096, var5) != 1 && this.xFixed <= G[2] - 256);
                                      this.xFixed -= 1536;
                                  }
                              }
                              this.state = 512;
                              return;
                          }
                      } else {
                          if (this.xFixed > var1.xFixed) {
                              this.velX = 2048;
                          } else {
                              this.velX = -2048;
                          }
                          this.velY = 0;
                          if (var1.params[4] >= 3 && this.params[8] != 33 && player.getAnim() != 197 && player.getAnim() != 199 && player.getAnim() != 200 && player.getAnim() != 201 && player.getAnim() != 202) {
                              this.params[18] = 0;
                              this.velX = this.velX + (this.velX * (var1.params[4] - 3) >> 2);
                              this.velY = 640;
                          } else {
                              this.params[18]--;
                          }
                          if (player.getAnim() == 197) {
                              Game.a(3, 3, 7);
                              if (this.params[15] == 9) {
                                  this.params[15] = 10;
                              } else if (this.params[15] == 7) {
                                  this.params[15] = 8;
                              }
                          } else if (this.params[15] == 10) {
                              this.params[15] = 9;
                          } else if (this.params[15] == 8) {
                              this.params[15] = 7;
                          }
                          this.setAnim(this.params[15], 6);
                      }
                  } else {
                      this.params[18] = 0;
                      if ((var1.type != 196608 || var1.getAnim() != 6) && var2 != 4) {
                          this.velX = (var1.velX * 6 / 5 << 3) / 10;
                          this.velY = 1280;
                          this.setAnim(this.params[14], 6);
                      } else {
                          this.velX = 0;
                          this.velY = 0;
                          this.setAnim(this.params[12], 134);
                      }
                  }
                  if (this.params[18] >= 1) {
                      this.state = 256;
                  } else {
                      this.state = 16;
                      this.params[18] = 0;
                  }
                  if (player.getAnim() == 6) {
                      if ((player.q & 2048) != 0) {
                          player.q &= -2049;
                          player.velX = (-player.params[11] + player.xFixed) / 2;
                          player.velY = -player.params[12] + player.yFixed;
                      }
                      if (player.velY > 0) {
                          player.velY = -player.velY;
                      }
                  }
                  this.B(var2);
                  Game.a(1, -1, false);
                  return;
              }
              return;
          case 65545:
              this.velY = 3840;
              this.velX = var1.velX;
              this.params[4] = 1;
              this.state = 2;
              Game.D++;
              Game.a(1, -1, false);
              return;
          case 65538:
              if (var2 != 1 && var2 != 0) {
                  Game.a(3, 3, 7);
                  Game.m(300);
              } else {
                  this.setAnim(this.params[1] + 1, 128);
                  Game.a(3, 3, 7);
                  Game.m(300);
                  this.flags &= -262145;
              }
              this.B(var2);
              return;
          case 56:
              return;
          case 65539:
              if (player.getAnim() == 6 && player.velY > 0) {
                  player.velY = -player.velY;
              }
              this.params[1]--;
              this.setAnim(12, 128);
              break;
          case 55:
              if (player.getAnim() == 6) {
                  label323: {
                      if (this.state == 30) {
                          if (player.velY <= 0) {
                              break label323;
                          }
                      } else if (player.xFixed + player.bbox[0] < B.xFixed + B.bbox[0] || player.xFixed + player.bbox[2] > B.xFixed + B.bbox[2]) {
                          player.velX = -player.velX;
                          break label323;
                      }
                      player.velY = -player.velY;
                  }
                  this.params[1]--;
              }
              int var8 = this.params[1] > 3 ? 19 : 39;
              if (this.state == 30) {
                  this.setAnim(32, 128);
                  return;
              }
              B.setAnim(var8, 128);
              return;
          case 47:
              this.params[12]--;
              if (this.params[12] >= 1) {
                  this.state = 16;
              } else {
                  this.state = 2;
                  this.params[12] = 0;
              }
              break;
          default:
              return;
          }

      this.B(var2);
   }

   private void B(int var1) {
      int var2 = this.yFixed;
      if (this.type == 47) {
         var2 = var2 + 33280;
      }

      if (var1 == 1) {
         a(1073741824, 7, 5, this.xFixed >> 8, var2 >> 8, z.layer, z.drawFlags);
         return;
      } else if (ag()) {
         a(1073741824, 7, 6, this.xFixed >> 8, var2 >> 8, this.layer + 1, super.drawFlags);
         return;
      } else if (this.type == 65539) {
         a(1073741824, 7, 7, this.xFixed >> 8, var2 >> 8, this.layer + 1, super.drawFlags);
         return;
      } else {
         a(1073741824, 7, 5, this.xFixed >> 8, var2 >> 8, this.layer + 1, super.drawFlags);
      }
   }

   private static boolean ag() {
      if (player.getAnim() == 197
         || player.getAnim() == 198
         || player.getAnim() == 199
         || player.getAnim() == 200
         || player.getAnim() == 201
         || player.getAnim() == 202
         || player.getAnim() == 181
         || player.getAnim() == 182) {
             return true;
         } else {
             return false;
         }
   }

   private void ah() {
      switch (this.state) {
         case 0:
            this.setAnim(3, 0);
            if (actorOriginInside(player, this)) {
               this.setAnim(4, 0);
               this.state = 1;
               return;
            }
            break;
         case 1:
            if ((this).ad) {
               Game.a(1, -1, false);
               Z = 1;
               player.d(this.xFixed, this.yFixed, 10);
               this.state = 2;
               return;
            }
            break;
         case 2:
            Game.b(this);
      }
   }

   private void ai() {
      switch (this.state) {
         case 0:
            this.setAnim(this.params[1], 0);
            if (movingActorsOverlap(this, player)) {
               this.setAnim(this.params[1] + 1, 128);
               this.state = 1;
               Game.q();
               return;
            }
            break;
         case 1:
            if ((this).ad) {
               this.setAnim(this.params[1] + 2, 128);
               this.state = 2;
               Game.I[this.dynamicSlot][8] = (short)(this.params[1] + 2);
               aa = this.dynamicSlot;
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
      int var2 = this.velX;
      int var3 = this.velY;
      switch (this.state) {
         case 0:
            if (this.params[4] == 1) {
               this.velX = this.params[6];
               this.velY = 0;
            } else {
               this.velX = 0;
               this.velY = this.params[6];
            }

            this.setAnim(0, 6);
            this.state = 1;
            break;
         case 1:
            this.xFixed = this.xFixed + this.velX;
            this.yFixed = this.yFixed + this.velY;
            int var4 = this.xFixed;
            int var5 = this.yFixed;
            var1[0] = this.xFixed + this.bbox[0];
            var1[1] = this.yFixed + this.bbox[1];
            var1[2] = this.xFixed + this.bbox[2];
            var1[3] = this.yFixed + this.bbox[3];
            if (this.params[4] == 1) {
               if (var1[0] <= this.params[0]) {
                  this.xFixed = this.params[0] - this.bbox[0];
                  var2 = this.velX - (var4 - this.xFixed);
                  this.velX = -this.velX;
               } else if (var1[2] >= this.params[2]) {
                  this.xFixed = this.params[2] - this.bbox[2];
                  var2 = this.velX - (var4 - this.xFixed);
                  this.velX = -this.velX;
               }
            } else if (var1[1] <= this.params[1]) {
               this.yFixed = this.params[1] - this.bbox[1];
               var3 = this.velY - (var5 - this.yFixed);
               this.velY = -this.velY;
            } else if (var1[3] >= this.params[3]) {
               this.yFixed = this.params[3] - this.bbox[3];
               var3 = this.velY - (var5 - this.yFixed);
               this.velY = -this.velY;
            }
      }

      if (player.F == this) {
         player.xFixed += var2;
         player.yFixed += var3;
         player.p();
      }

      Actor var6 = this;
      int[] var7 = new int[4];
      int[] var8 = new int[4];
      if (var6.params[4] == 1) {
         var7[0] = var6.params[0];
         var7[1] = var6.params[1];
         var7[2] = var6.xFixed + var6.bbox[0];
         var7[3] = var6.params[3];
         var8[0] = var6.xFixed + var6.bbox[2];
         var8[1] = var6.params[1];
         var8[2] = var6.params[2];
         var8[3] = var6.params[3];
         if (pointInRect(player.xFixed, player.yFixed - 3840, var7) && var7[2] - var7[0] <= 2560
            || pointInRect(player.xFixed, player.yFixed - 3840, var8) && var8[2] - var8[0] <= 2560) {
            player.setAnim(80, 128);
            Game.a(1, -1, false);
            player.i(20, 0);
            player.F = null;
            return;
         }
      } else {
         var7[0] = var6.params[0];
         var7[1] = var6.params[1];
         var7[2] = var6.params[2];
         var7[3] = var6.yFixed + var6.bbox[1];
         var8[0] = var6.params[0];
         var8[1] = var6.yFixed + var6.bbox[3];
         var8[2] = var6.params[2];
         var8[3] = var6.params[3];
         if (actorOverlapsRect(player, var7) && var7[3] - var7[1] <= 7680 || actorOverlapsRect(player, var8) && var8[3] - var8[1] <= 7680) {
            player.setAnim(80, 128);
            Game.a(1, -1, false);
            player.i(20, 0);
            player.F = null;
         }
      }
   }

   static void u(int var0) {
      A.xFixed = Game.X[var0].xFixed;
      A.yFixed = Game.X[var0].yFixed;
      A.state = 13;
      A.params[10] = 1;
   }

   private void ak() {
      switch (this.state) {
         case 0:
            this.setAnim(1, 0);
            this.state = 1;
            return;
         case 1:
            if ((this).ad) {
               if (Game.sprites[4] != null) {
                  short[] var2;
                  (var2 = new short[1])[0] = (short)(this.yFixed >> 8);
                  createDynamicActor(64, 4, this.xFixed >> 8, Game.updateRect[1] >> 8, var2).m();
               }

               this.params[0]--;
               if (this.params[0] > 0) {
                  this.xFixed = player.xFixed;
                  this.yFixed = player.yFixed;
                  this.state = 0;
                  return;
               } else {
                  Game.b(this);
               }
            }
      }
   }

   private void al() {
      switch (this.state) {
         case 0:
            this.setAnim(99, 14);
            this.state = 1;
            return;
         case 1:
            this.yFixed += 6144;
            if (movingActorsOverlap(this, player) || this.yFixed >= this.params[0] << 8) {
               a(49, 21, 0, this.xFixed >> 8, this.yFixed >> 8, 30, 0);
               Game.b(this);
            }
      }
   }

   private void am() {
      if (movingActorsOverlap(this, player)) {
         player.a(this, 0);
      }

      this.v();
      switch(this.state) {
          case 3:
              this.xFixed = this.xFixed + this.velX;
              if (!pointInRect(this.xFixed, this.yFixed, Game.updateRect) || this.u()) {
                  this.state = 4;
                  return;
              }
              break;
          case 0:
              if ((this).ad) {
                  this.setAnim(9, 6);
                  this.state = 1;
                  this.velY = 3840;
                  return;
              }
              break;
          case 1:
              this.xFixed = this.xFixed + this.velX;
              this.yFixed = this.yFixed - this.velY;
              this.velY -= 768;
              if (this.u()) {
                  this.setAnim(10, 0);
                  this.state = 2;
                  return;
              }
              break;
          case 2:
              if ((this).ad) {
                  this.state = 4;
                  return;
              }
              break;
          case 5:
              return;
          case 4:
              Game.b(this);
              break;
          }
   }

   static {
      int[] var10000 = new int[]{1, 2, 1, 2, 1, 1, 2, 2};
   }
}
