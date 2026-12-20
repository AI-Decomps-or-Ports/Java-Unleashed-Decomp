import javax.microedition.lcdui.Graphics;

public class Actor extends Entity {
   int xFixed;
   int yFixed;
   int aframeOffsetXFixed;
   int aframeOffsetYFixed;
   byte layer;
   int type;
   short actorId = 999;
   int visibilityFlags;
   int uniqueId = -1;
   int state;
   int stateArg;
   private int ab = 1;
   int[] bbox;
   int[] params;
   private boolean isUpdatingMotion;
   int velX;
   int velY;
   int flags;
   byte poolIndex = -1;
   short dynamicSlot = -1;
   private boolean animationCompleted;
   static Player player;
   static Actor playerLinkActor;
   static Actor bossActor;
   static Actor bossAuxiliaryActor;
   static Actor[] spawnedType58Actors;
   static Actor encounterZoneActor;
   private static int[] ae;
   private static boolean[] encounterPositionEnabled;
   public static Actor collisionProbeActor;
   Actor attachedActor;
   private static Actor encounterTargetActor;
   static int[] scratchInts = new int[32];
   public byte[][] tileCollisionResults;
   public int tileCollisionFlags;
   public static int[][] pathData = new int[100][];
   public static int pathCount;
   public static int segmentStartXFixed;
   public static int segmentEndXFixed;
   public static int segmentStartYFixed;
   public static int segmentEndYFixed;
   public short pathIndex = -1;
   public short pathSegmentIndex;
   public int pathXFixed;
   public int pathYFixed;
   public boolean pathForward;
   public int pathSpeedFixed;
   public int pathSlopeAccelerationFixed;
   public static int pathSegmentTagFilter = -1;
   private static int[] tempRect = new int[4];
   private static boolean isHandlingTileCollision;
   private static final int[] bossActionPattern = new int[]{0, 1, 0, 1, 0, 2, 1, 1, 0, 1};
   static int X = 0;
   private static final boolean[][] encounterPositionPatterns = new boolean[][]{
      {true, false, true, false, true},
      {false, true, false, true, false},
      {true, true, true, false, false},
      {false, false, true, true, true},
      {true, true, false, true, true}
   };
   private static int[][] lineRectIntersectionPoints = new int[2][2];
   byte stateFrameCounter = 0;
   private static byte[][] playerLinkStartOffsets = new byte[][]{{0, -20}, {0, -18}, {1, -17}, {-1, -21}, {-1, -18}, {-2, -19}, {2, -18}, {-15, 33}};
   private static byte[][] playerLinkFirstEndOffsets = new byte[][]{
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
   private static byte[][] playerLinkSecondEndOffsets = new byte[][]{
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
   public static int suppressRingSpawnSoundFlag = 0;
   static int updatedDynamicSlot = -1;

   public final void resetActor() {
      this.reset();
      this.xFixed = 0;
      this.yFixed = 0;
      this.aframeOffsetXFixed = 0;
      this.aframeOffsetYFixed = 0;
      this.layer = 0;
      this.type = 0;
      this.actorId = 999;
      this.visibilityFlags = 0;
      this.uniqueId = -1;
      this.state = 0;
      this.stateArg = 0;
      this.ab = 1;
      this.bbox = null;
      this.params = null;
      this.isUpdatingMotion = false;
      this.velX = 0;
      this.velY = 0;
      this.flags = 0;
      this.poolIndex = -1;
      this.dynamicSlot = -1;
      this.animationCompleted = false;
      this.attachedActor = null;
      this.tileCollisionResults = null;
      this.pathIndex = -1;
      this.pathSegmentIndex = 0;
      this.pathXFixed = 0;
      this.pathYFixed = 0;
      this.pathForward = false;
      this.pathSpeedFixed = 0;
      this.pathSlopeAccelerationFixed = 0;
      this.stateFrameCounter = 0;
   }

   static void clearStaticActors() {
      player = null;
      playerLinkActor = null;
      bossActor = null;
      if (spawnedType58Actors != null) {
         for (int var0 = 0; var0 < spawnedType58Actors.length; var0++) {
            spawnedType58Actors[var0] = null;
         }
      }

      spawnedType58Actors = null;
      ae = null;
      encounterPositionEnabled = null;
      bossAuxiliaryActor = null;
      encounterZoneActor = null;
      collisionProbeActor = null;
      updatedDynamicSlot = -1;
   }

   final int[] saveState() {
      int var1 = this.params != null ? this.params.length : 0;
      int[] var2;
      (var2 = new int[var1 + 11])[0] = this.uniqueId;
      var2[1] = this.xFixed;
      var2[2] = this.yFixed;
      var2[3] = this.aframeOffsetXFixed;
      var2[4] = this.aframeOffsetYFixed;
      var2[5] = super.drawFlags;
      var2[6] = this.state;
      if (this.type == 40) {
         var2[6] = 0;
      }

      var2[7] = this.stateArg;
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
      this.aframeOffsetXFixed = var1[3];
      this.aframeOffsetYFixed = var1[4];
      super.drawFlags = var1[5];
      this.state = var1[6];
      this.stateArg = var1[7];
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
                        GameLib.atLeastZero(this.getClampedAFrame(), 0),
                        super.sprite
                              .getFrameRectCount(
                                 super.sprite.getAFrameFrame(GameLib.atLeastZero(this.getAnim(), 0), GameLib.atLeastZero(this.getClampedAFrame(), 0))
                              )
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
            int[] var1 = this.updateBoundingBox();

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

   public static boolean isCollisionCodeOne(int var0) {
      if (var0 == 1) {
          return true;
      } else {
          return false;
      }
   }

   public static boolean isCollisionCodeZero(int var0) {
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

   private static boolean rectsOverlapScratch(int[] var0, int var1, int[] var2, int var3) {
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
         this.tileCollisionFlags = 123;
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
            this.tileCollisionResults = new byte[3][8];
         default:
            if (Player.allocateCollisionResultsForNextActor == 1) {
               this.tileCollisionResults = new byte[3][8];
               Player.allocateCollisionResultsForNextActor = 0;
            }

            int[] var4 = var2;
            Actor var5 = this;
            switch (this.type) {
               case Integer.MIN_VALUE:
               case 41:
               case 51:
               case 62:
                  this.setFacingFlag(var4[0]);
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
                  this.updateBoundingBox();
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
                  encounterZoneActor = this;
                  return;
               case 50:
                  this.state = 0;
                  this.params = new int[4];
                  this.params[0] = this.xFixed + (var4[1] << 8);
                  this.params[1] = this.yFixed + (var4[2] << 8);
                  this.params[2] = this.params[0] + (var4[3] << 8);
                  this.params[3] = this.params[1] + (var4[4] << 8);
                  this.layer = (byte)var4[5];
                  this.tileCollisionFlags = 115;
                  super.drawFlags |= 1073741824;
                  return;
               case 52:
                  this.state = 0;
                  this.setFacingFlag(var4[0]);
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
                  this.setFacingFlag(var4[0]);
                  this.params = new int[var4.length];
                  System.arraycopy(var4, 0, this.params, 0, var4.length);
                  this.state = 0;
                  return;
               case 55:
                  this.state = 0;
                  this.params = new int[30];
                  this.params[0] = var4[1];
                  this.layer = 19;
                  this.tileCollisionFlags = 82;
                  super.drawFlags |= 1073741824;
                  super.drawFlags |= Integer.MIN_VALUE;
                  this.params[1] = 6;
                  this.params[25] = 0;
                  return;
               case 56:
                  this.setFacingFlag(var4[0]);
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
                  this.setFacingFlag(var4[0]);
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
                  this.tileCollisionFlags = 115;
                  break;
               case 65537:
                  this.params = new int[10];
                  this.params[0] = var4[1];
                  this.params[1] = var4[2] * 95 / 100;
                  this.params[2] = var4[3] * 95 / 100;
                  this.params[8] = var4[5];
                  this.params[9] = var4[6];
                  this.setFacingFlag(var4[0]);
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
                  this.setFacingFlag(var4[0]);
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
                  this.tileCollisionFlags = 82;
                  this.params[25] = 0;
                  return;
               case 65542:
                  this.state = 1024;
                  this.setFacingFlag(var4[0]);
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
                           this.tileCollisionFlags |= 128;
                        }

                        this.layer = (byte)var4[6];
                        this.flags |= 2359296;
                        return;
                  }
               case 65543:
                  this.state = 1;
                  this.setFacingFlag(var4[0]);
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
                  this.setFacingFlag(var4[0]);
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
                  playerLinkActor = this;
                  this.params = new int[5];
                  System.arraycopy(var4, 0, this.params, 0, var4.length);
                  this.layer = 21;
                  return;
               case 65548:
                  this.state = 1024;
                  this.setFacingFlag(var4[0]);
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
                           this.tileCollisionFlags |= 128;
                        }

                        this.layer = (byte)var4[6];
                        this.flags |= 2359296;
                        this.type = 65542;
                        return;
                  }
            }
      }
   }

   final void setActivationFlags(int var1) {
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

   final void activate() {
      super.drawFlags |= 2097152;
   }

   final void deactivate() {
      super.drawFlags &= -2097153;
      super.drawFlags &= -1073741825;
      if (this.type == 40 && this.state == 1 && Game.activeCameraRegionActor == this) {
         Game.activeCameraRegionActor.state = 0;
         Game.activeCameraRegionActor = null;
         this.resetCameraBounds();
      }
   }

   private boolean isActivated() {
      if ((super.drawFlags & 2097152) != 0) {
          return true;
      } else {
          return false;
      }
   }

   public final void setFacingFlipped(boolean var1) {
      if (var1) {
         super.drawFlags |= 1;
      } else {
         super.drawFlags &= -2;
      }

      this.updateBoundingBox();
   }

   private void setFacingFlag(int var1) {
      if (var1 == 1) {
         super.drawFlags |= 1;
         return;
      } else {
         super.drawFlags &= -2;
      }
   }

   public final int getClampedAFrame() {
      int var1;
      if ((var1 = this.getAFrame()) >= this.getAFrameCount()) {
          return this.getAFrameCount() - 1;
      } else {
          return var1;
      }
   }

   private void updateAFrameOffsets() {
      if (!(this.getAnim() >= 0 && this.getClampedAFrame() >= 0)) {
          return;
      }
      int var1 = super.sprite.animFirstAFrame[this.getAnim()] + this.getClampedAFrame();
      this.aframeOffsetXFixed = super.sprite.aframeX[var1] << 8;
      if ((super.drawFlags & 1) != 0) {
            this.aframeOffsetXFixed = -this.aframeOffsetXFixed;
         }
      this.aframeOffsetYFixed = super.sprite.aframeY[var1] << 8;
      if ((super.drawFlags & 2) != 0) {
            this.aframeOffsetYFixed = -this.aframeOffsetYFixed;
         }
   }

   final int[] updateBoundingBox() {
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
           this.updateAFrameOffsets();
           if (!(this.type != 196608 && this.type != 44 && this.type != 45 && this.type != 65543 && this.type != 65538 && this.type != 65539 && this.type != 53 && this.type != 54 && this.type != 65542 && this.type != 55 && this.type != 60 && (this.flags & 524288) == 0)) {
               super.sprite.getAFrameRect(GameLib.atLeastZero(this.getAnim(), 0), GameLib.atLeastZero(this.getClampedAFrame(), 0), 0, this.bbox, super.drawFlags);
               this.bbox[2] += this.bbox[0];
               this.bbox[3] += this.bbox[1];
               this.bbox[0] -= -(this.aframeOffsetXFixed >> 8);
               this.bbox[2] -= -(this.aframeOffsetXFixed >> 8);
               this.bbox[1] -= -(this.aframeOffsetYFixed >> 8);
               this.bbox[3] -= -(this.aframeOffsetYFixed >> 8);
           } else {
               super.sprite.getAFrameRect(GameLib.atLeastZero(this.getAnim(), 0), GameLib.atLeastZero(this.getClampedAFrame(), 0), super.sprite.getFrameRectCount(super.sprite.getAFrameFrame(GameLib.atLeastZero(this.getAnim(), 0), GameLib.atLeastZero(this.getClampedAFrame(), 0))) - 1, this.bbox, super.drawFlags);
               this.bbox[2] += this.bbox[0];
               this.bbox[3] += this.bbox[1];
           }
           this.bbox[0] <<= 8;
           this.bbox[2] <<= 8;
           this.bbox[1] <<= 8;
           this.bbox[3] <<= 8;
       }
       return this.bbox;
   }

   private void updateBoundingBoxFromRect(int var1) {
       if (super.sprite != null) {
           this.updateAFrameOffsets();
           super.sprite.getAFrameRect(GameLib.atLeastZero(this.getAnim(), 0), GameLib.atLeastZero(this.getClampedAFrame(), 0), var1, this.bbox, super.drawFlags);
           this.bbox[2] += this.bbox[0];
           this.bbox[3] += this.bbox[1];
           this.bbox[0] -= -(this.aframeOffsetXFixed >> 8);
           this.bbox[2] -= -(this.aframeOffsetXFixed >> 8);
           this.bbox[1] -= -(this.aframeOffsetYFixed >> 8);
           this.bbox[3] -= -(this.aframeOffsetYFixed >> 8);
           this.bbox[0] <<= 8;
           this.bbox[2] <<= 8;
           this.bbox[1] <<= 8;
           this.bbox[3] <<= 8;
       }
   }

   private void getWorldAFrameBounds(int[] var1) {
      if (super.sprite != null) {
         super.sprite.getAFrameBounds(var1, GameLib.atLeastZero(this.getAnim(), 0), GameLib.atLeastZero(this.getClampedAFrame(), 0), 0, 0, super.drawFlags);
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

   private void adjustVerticalVelocityMagnitude(int var1, boolean var2, int var3) {
       int var4 = this.velY;
       this.velY += (this.velY >= 0 ? var1 : -var1);
       if (this.velY * var4 < 0) {
           this.velY = 0;
       }
   }

   public final void adjustFacingRelativeVelocityX(int var1, boolean var2, boolean var3, int var4) {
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

   void updateActor() {
      if (Game.shouldUpdateActor(this)) {
         if (!this.handleActorCollisions()) {
            switch (this.type) {
               case Integer.MIN_VALUE:
                  this.setAnimationFromParams();
                  return;
               case 37:
                  this.updateRegionActorTrigger(false);
                  return;
               case 38:
                  this.updateRegionActorTrigger(true);
                  return;
               case 39:
                  this.updateActorStateTrigger();
                  return;
               case 40:
                  this.updateCameraBoundsTrigger();
                  return;
               case 41:
                  this.updateProximityAnimation();
                  return;
               case 42:
                  this.updateSwingingActor();
                  return;
               case 44:
                  this.updateMovingPlatform();
                  return;
               case 45:
                  this.ad();
                  return;
               case 48:
                  this.updateEncounterZone();
                  return;
               case 49:
               case 1073741824:
                  Actor var34;
                  if ((var34 = this).hasAnimationCompleted()) {
                     Game.removeActorPermanently(var34);
                  }

                  return;
               case 50:
                  this.updateRegionHazard();
                  return;
               case 51:
                  this.updateCheckpointTrigger();
                  break;
               case 52:
                  this.updateRingRewardPickup();
                  return;
               case 53:
                  this.updateCrushingPlatform();
                  return;
               case 54:
                  this.H();
                  return;
               case 55:
                  Actor var24 = this;
                  if (!Game.taskRunning) {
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
                             if (var27.getAnim() == var28 && var27.hasAnimationCompleted()) {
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
                                     if (var29.getAnim() == var31 && var29.hasAnimationCompleted()) {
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
                                         spawnType58Actors();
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
                             if (var24.getClampedAFrame() != 1 && var24.getClampedAFrame() != 2 && var24.getClampedAFrame() != 3 && var24.getClampedAFrame() != 4) {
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
                             if (var24.getClampedAFrame() == 4) {
                                 Game.startCameraShake(3, 3, 3);
                             }
                             if (movingActorsOverlap(var24, player)) {
                                 player.onActorInteraction(var24, 5);
                             }
                             if (var24.xFixed >= 205824) {
                                 var24.xFixed = 205824;
                                 var24.velY = 0;
                                 var24.velX = 0;
                                 bossAuxiliaryActor.xFixed = 205824;
                                 bossAuxiliaryActor.velX = 0;
                                 if (Game.activeCameraRegionActor != null) {
                                     var24.state = 13;
                                     var24.params[10] = 1;
                                 }
                             }
                             break;
                         case 0:
                             var24.setAnim(0, 128);
                             if (var24.getAnim() == 0 && var24.hasAnimationCompleted()) {
                                 var24.state = 13;
                                 var24.params[10] = 19;
                             }
                             break;
                         case 12:
                             if (bossAuxiliaryActor.getAnim() == 57 && bossAuxiliaryActor.hasAnimationCompleted()) {
                                 Game.onLevelCompleted();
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
                                 (var26 = createDynamicActor(58, 30, var24.params[24] >> 8, 0, var25)).activate();
                                 var26.tileCollisionFlags = 82;
                             }
                             var24.params[24] = var24.params[24] + 1638;
                             if (player.velX == 0 && var24.params[24] < Game.updateRect[0]) {
                                 var24.params[24] = Game.updateRect[0];
                             }
                             if (Game.activeCameraRegionActor != null) {
                                 var24.state = 13;
                                 var24.params[10] = 1;
                             }
                         }

                     (var24).layer = 19;
                     bossAuxiliaryActor.layer = 19;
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
                  this.updateParallaxPosition();
                  return;
               case 62:
                  this.J();
                  return;
               case 63:
                  this.ak();
                  return;
               case 64:
                  this.updateFallingActor();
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
                           GameLib.atLeastZero(var2.getClampedAFrame(), 0),
                           var2.sprite
                                 .getFrameRectCount(
                                    var2.sprite.getAFrameFrame(GameLib.atLeastZero(var2.getAnim(), 0), GameLib.atLeastZero(var2.getClampedAFrame(), 0))
                                 )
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
                           .getFrameRectCount(
                              var1.sprite.getAFrameFrame(GameLib.atLeastZero(var1.getAnim(), 0), GameLib.atLeastZero(var1.getClampedAFrame(), 0))
                           );

                        for (int var6 = 0; var6 < var5; var6++) {
                           var1.updateBoundingBoxFromRect(var6);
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
                                          player.reverseFacing();
                                      }
                                      if (Player.excludedPathSegmentKey == -1) {
                                          player.dropUntilGroundContact(4096);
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
                                    Game.clearKeyMask(4242);
                                 } else if (player.velX < 0) {
                                    Game.clearKeyMask(8776);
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

                                 player.setPlayerState(var1.params[5], var7);
                                 if ((player.drawFlags & 1) != 0) {
                                    player.drawFlags ^= 1;
                                 }
                              } else {
                                 player.setPlayerState(var1.params[5], 0);
                              }

                              player.setAnim(var1.params[3], 6);
                              var1.setAnim(var1.params[4], 4096);
                              var1.params[7] = 0;
                              Player.excludedPathSegmentKey = -1;
                              Game.playGameSound(1, -1, false);
                              if (player.attachedActor != null && player.attachedActor.type == 45) {
                                 player.attachedActor.setAnim(2, 0);
                                 player.attachedActor.state = 8;
                                 Player.clearInputBlock();
                                 player.attachedActor = null;
                              }
                              break;
                           }
                        }
                     }
                  } else {
                     var1.params[7] = 1;
                  }

                  if (var1.animationCompleted && var1.getAnim() != var1.params[0]) {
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
                                  if (var12.getAnim() == 5 && var12.hasAnimationCompleted()) {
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
                                          var12.params[16] = Game.activeCameraRegionActor.bbox[0] >> 8;
                                          var12.params[17] = (Game.activeCameraRegionActor.bbox[1] >> 8) + 178 - 60;
                                          if (var12.params[25] == 1) {
                                              var12.params[17] = (Game.activeCameraRegionActor.bbox[1] >> 8) + 178 - 48;
                                          }
                                          var12.params[18] = -1;
                                          var12.params[19] = -1;
                                      } else {
                                          var12.params[16] = Game.activeCameraRegionActor.bbox[2] >> 8;
                                          var12.params[17] = (Game.activeCameraRegionActor.bbox[1] >> 8) + 178 - 60;
                                          if (var12.params[25] == 1) {
                                              var12.params[17] = (Game.activeCameraRegionActor.bbox[1] >> 8) + 178 - 48;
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
                                              if (var14.params[17] == (Game.activeCameraRegionActor.bbox[1] >> 8) + 178) {
                                                  var14.params[20] = 2;
                                              }
                                              break;
                                          case 2:
                                              if (var14.params[29] == 0) {
                                                  var14.params[16] = var14.params[16] + 10;
                                                  if (var14.params[16] >= (Game.activeCameraRegionActor.bbox[0] >> 8) + Game.activeCameraRegionActor.params[5] * 3 / 4) {
                                                      var14.state = 5;
                                                  }
                                              } else {
                                                  var14.params[16] = var14.params[16] - 10;
                                                  if (var14.params[16] <= (Game.activeCameraRegionActor.bbox[0] >> 8) + Game.activeCameraRegionActor.params[5] / 4) {
                                                      var14.state = 5;
                                                  }
                                              }
                                          }
                                  } else if (var14.params[25] == 1) {
                                      switch(var14.params[20]) {
                                          case 1:
                                              if (var14.params[29] == 0) {
                                                  var14.params[16] = var14.params[16] + 10;
                                                  if (var14.params[16] >= (Game.activeCameraRegionActor.bbox[0] >> 8) + 48) {
                                                      var14.params[20] = 2;
                                                  }
                                              } else if (var14.params[29] == 1) {
                                                  var14.params[16] = var14.params[16] - 10;
                                                  if (var14.params[16] <= (Game.activeCameraRegionActor.bbox[2] >> 8) - 42) {
                                                      var14.params[20] = 2;
                                                  }
                                              }
                                              break;
                                          case 2:
                                              var14.params[17] = var14.params[17] + 6;
                                              if (var14.params[17] >= (Game.activeCameraRegionActor.bbox[1] >> 8) + 178) {
                                                  var14.params[20] = 3;
                                              }
                                              break;
                                          case 3:
                                              if (var14.params[29] == 0) {
                                                  var14.params[16] = var14.params[16] + 10;
                                                  if (var14.params[16] >= (Game.activeCameraRegionActor.bbox[0] + Game.activeCameraRegionActor.bbox[2] >> 8) / 2) {
                                                      var14.params[20] = 4;
                                                      var14.params[18] = Game.activeCameraRegionActor.bbox[2] >> 8;
                                                      var14.params[19] = (Game.activeCameraRegionActor.bbox[1] >> 8) + 178 - 48;
                                                  }
                                              } else if (var14.params[29] == 1) {
                                                  var14.params[16] = var14.params[16] - 10;
                                                  if (var14.params[16] <= (Game.activeCameraRegionActor.bbox[0] + Game.activeCameraRegionActor.bbox[2] >> 8) / 2) {
                                                      var14.params[20] = 4;
                                                      var14.params[18] = Game.activeCameraRegionActor.bbox[0] >> 8;
                                                      var14.params[19] = (Game.activeCameraRegionActor.bbox[1] >> 8) + 178 - 48;
                                                  }
                                              }
                                              break;
                                          case 4:
                                              if (var14.params[29] == 0) {
                                                  var14.params[18] = var14.params[18] - 10;
                                                  if (var14.params[18] <= (Game.activeCameraRegionActor.bbox[2] >> 8) - 48) {
                                                      var14.params[20] = 5;
                                                  }
                                                  if (var14.params[16] <= (Game.activeCameraRegionActor.bbox[0] + Game.activeCameraRegionActor.bbox[2] >> 8) / 2 + 20) {
                                                      if (var14.params[16] != -1) {
                                                          var14.params[16] = var14.params[16] + 10;
                                                      }
                                                  } else {
                                                      var14.params[16] = -1;
                                                  }
                                              } else if (var14.params[29] == 1) {
                                                  var14.params[18] = var14.params[18] + 10;
                                                  if (var14.params[18] >= (Game.activeCameraRegionActor.bbox[0] >> 8) + 42) {
                                                      var14.params[20] = 5;
                                                  }
                                                  if (var14.params[16] >= (Game.activeCameraRegionActor.bbox[0] + Game.activeCameraRegionActor.bbox[2] >> 8) / 2 - 20) {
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
                                              if (var14.params[19] >= (Game.activeCameraRegionActor.bbox[1] >> 8) + 178) {
                                                  var14.params[20] = 6;
                                              }
                                              break;
                                          case 6:
                                              if (var14.params[29] == 0) {
                                                  var14.params[18] = var14.params[18] - 10;
                                                  if (var14.params[18] <= (Game.activeCameraRegionActor.bbox[0] + Game.activeCameraRegionActor.bbox[2] >> 8) / 2 - 48) {
                                                      var14.state = 5;
                                                  }
                                              } else if (var14.params[29] == 1) {
                                                  var14.params[18] = var14.params[18] + 10;
                                                  if (var14.params[18] >= (Game.activeCameraRegionActor.bbox[0] + Game.activeCameraRegionActor.bbox[2] >> 8) / 2 + 42) {
                                                      var14.state = 5;
                                                  }
                                              }
                                          }
                                  }
                                  if (var12.params[16] != -1 && intersectLineWithRect(var12.params[5], var12.params[6], var12.params[16] << 8, var12.params[17] << 8, player.xFixed + player.bbox[0], player.yFixed + player.bbox[1], player.bbox[2] - player.bbox[0], player.bbox[3] - player.bbox[1]) != 0) {
                                      player.onActorInteraction(var12, 0);
                                      return;
                                  }
                                  if (var12.params[18] != -1 && intersectLineWithRect(var12.params[5], var12.params[6], var12.params[18] << 8, var12.params[19] << 8, player.xFixed + player.bbox[0], player.yFixed + player.bbox[1], player.bbox[2] - player.bbox[0], player.bbox[3] - player.bbox[1]) != 0) {
                                      player.onActorInteraction(var12, 0);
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
                              if (var15.yFixed > Game.activeCameraRegionActor.bbox[1] + 12800) {
                                  var15.velY = 0;
                              }
                          }
                          var15.params[9]++;
                          return;
                      case 0:
                          var8.setAnim(4, 128);
                          if (var8.getAnim() != 4 || !var8.hasAnimationCompleted()) {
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
                                  if (var18.getAnim() == 7 && var18.hasAnimationCompleted()) {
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
                                  var18.updateBoundingBox();
                                  if (movingActorsOverlap(var18, player)) {
                                      player.onActorInteraction(var18, 0);
                                  }
                                  var18.sampleTileCollisions();
                                  if (var18.resolveTileCollisions()) {
                                      var18.state = 10;
                                      var18.setAnim(9, 128);
                                      var18.velX = 0;
                                      var18.velY = 0;
                                      return;
                                  }
                                  return;
                              case 9:
                                  if (movingActorsOverlap(var18, player) && player.getAnim() != 6 && var18.getAnim() == 26) {
                                      player.onActorInteraction(var18, 0);
                                  }
                                  if (var18.getAnim() == 26 && var18.params[1] >= 0 && movingActorsOverlap(var18, player) && player.getAnim() == 6) {
                                      var18.onActorInteraction(player, 0);
                                  }
                                  if ((var18.getAnim() == 26 && var18.params[13] <= 0 || var18.getAnim() == 12 && var18.hasAnimationCompleted()) && var18.params[1] >= 0) {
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
                                      player.onActorInteraction(var18, 0);
                                  }
                                  if (var18.getAnim() == 9 && var18.hasAnimationCompleted()) {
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
                                  if (var18.yFixed <= Game.activeCameraRegionActor.bbox[1] + 11520) {
                                      var18.state = 13;
                                      var18.params[10] = 27;
                                  }
                                  return;
                              default:
                                  return;
                              }
                      case 12:
                          if (var8.getAnim() == 13 && var8.hasAnimationCompleted()) {
                              Game.onLevelCompleted();
                          }
                          return;
                      case 13:
                          var8.state = var8.params[10];
                          var8.prepareBossState();
                          return;
                      case 14:
                      case 15:
                      case 16:
                          Actor var9;
                          switch((var9 = var8).state) {
                              case 13:
                                  var9.state = var9.params[10];
                                  var9.prepareBossState();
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
                                  var9.updateBoundingBox();
                                  if (movingActorsOverlap(var9, player)) {
                                      player.onActorInteraction(var9, 0);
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
                          if (Game.activeCameraRegionActor != null) {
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
                                      if (var20.hasAnimationCompleted()) {
                                          var20.state = 36;
                                          ae = new int[8];
                                          (encounterPositionEnabled = new boolean[7])[0] = true;
                                          encounterPositionEnabled[6] = true;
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
                                      System.arraycopy(encounterPositionPatterns[0], 0, encounterPositionEnabled, 1, 5);
                                      return;
                                  }
                                  return;
                              case 37:
                                  if (var19.params[11] < 190) {
                                      if (var19.params[11] % 38 == 0) {
                                          System.arraycopy(encounterPositionPatterns[var19.params[11] / 38], 0, encounterPositionEnabled, 1, 5);
                                      }
                                      var19.params[11]++;
                                  } else {
                                      var19.state = 39;
                                  }
                                  for (int var22 = 0; var22 < 7; var22++) {
                                      if (encounterPositionEnabled[var22]) {
                                          if (var22 != 0 && var22 != 6 && var19.params[11] % 38 >= 0 && var19.params[11] % 38 <= 18) {
                                              return;
                                          }
                                          if (ae[var22] > player.xFixed + player.bbox[0] && ae[var22] < player.xFixed + player.bbox[2]) {
                                              player.onActorInteraction(var19, 0);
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
                                          encounterPositionEnabled[var23] = true;
                                      } else {
                                          encounterPositionEnabled[var23] = false;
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
                  this.updateCollectibleState();
                  return;
               case 65545:
                  this.V();
                  return;
               case 65547:
                  this.updatePlayerLinkActor(null);
                  return;
            }
         }
      }
   }

   void drawActor() {
      if (super.sprite != null || this.type == 43 || this.type == 47 || this.type == 57) {
         if ((super.drawFlags & 8388608) == 0) {
            if ((super.drawFlags & 262144) == 0) {
               if (this.type != 55 || !Game.taskRunning) {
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
                              (Game.gameState != 13 ? 1 : Game.frameCounter) % super.sprite.getAFrameCount(this.params[0]),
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
                           if (this.type == 196608 && playerLinkActor != null && playerLinkActor.state != 0) {
                              Actor var21 = this;
                              int var22 = (playerLinkActor.xFixed >> 8) - Entity.getScrollX(1);
                              int var23 = (playerLinkActor.yFixed >> 8) - (Entity.getScrollY(1) - Game.viewOffsetY);
                              playerLinkActor.setPosition(var22, var23);
                              int var25;
                              if ((
                                    var25 = getLinkAngleIndex(
                                       GameLib.atan2(Math.abs(player.xFixed - playerLinkActor.xFixed), Math.abs(playerLinkActor.yFixed - player.yFixed))
                                    )
                                 )
                                 > 6) {
                                 var25 = 6;
                              }

                              int var26 = player.xFixed < playerLinkActor.xFixed ? 1 : -1;
                              if (playerLinkActor.getAnim() == 10) {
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
                                 var27 + var26 * playerLinkStartOffsets[var25][0],
                                 var28 + playerLinkStartOffsets[var25][1],
                                 playerLinkActor.posX + var26 * playerLinkFirstEndOffsets[var25 << 1][0],
                                 playerLinkActor.posY + playerLinkFirstEndOffsets[var25 << 1][1],
                                 playerLinkActor.posX + var26 * playerLinkFirstEndOffsets[(var25 << 1) + 1][0],
                                 playerLinkActor.posY + playerLinkFirstEndOffsets[(var25 << 1) + 1][1]
                              );
                              GameLib.graphics.setColor(8421504);
                              GameLib.fillTriangle(
                                 var27 + var26 * playerLinkStartOffsets[var25][0],
                                 var28 + playerLinkStartOffsets[var25][1],
                                 playerLinkActor.posX + var26 * playerLinkSecondEndOffsets[var25 << 1][0],
                                 playerLinkActor.posY + playerLinkSecondEndOffsets[var25 << 1][1],
                                 playerLinkActor.posX + var26 * playerLinkSecondEndOffsets[(var25 << 1) + 1][0],
                                 playerLinkActor.posY + playerLinkSecondEndOffsets[(var25 << 1) + 1][1]
                              );
                           }

                           if (this.type == 61
                              && (
                                 bossActor.state == 23
                                    || bossActor.state == 24
                                    || bossActor.state == 25
                                    || bossActor.state == 26
                                    || bossActor.state == 14
                                    || bossActor.state == 15
                                    || bossActor.state == 16
                                    || bossActor.state == 29
                                    || bossActor.state == 30
                                    || bossActor.state == 31
                              )) {
                              Game.sprites[30].paintAFrame(GameLib.graphics, 34, 0, (bossActor.params[21] >> 8) - Game.cameraX + 63, 175, 0, 0, 0);
                           }

                           this.paint();
                           if (this.type == 45 && this.state == 4) {
                              int var29 = (this.params[0] - this.params[3] / 2 + 1) / 3;
                              Game.fontSprites[0].drawString(GameLib.graphics, "" + var29, super.posX - 5, super.posY - 45, 0);
                           } else if (this.type == 65542 && (this.state == 256 || this.state == 512) && this.params[18] >= 1) {
                              Game.fontSprites[0].drawString(GameLib.graphics, "" + this.params[18], super.posX - 5, (this.bbox[1] >> 8) + super.posY - 20, 0);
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
                                 if (encounterPositionEnabled[var32]) {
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
                                          (Game.activeCameraRegionActor.bbox[1] >> 8) + 178 - Game.cameraY
                                       );
                                       GameLib.drawLine(
                                          (ae[var32] >> 8) - Game.cameraX + 1,
                                          (ae[7] >> 8) - Game.cameraY,
                                          (ae[var32] >> 8) - Game.cameraX + 1,
                                          (Game.activeCameraRegionActor.bbox[1] >> 8) + 178 - Game.cameraY
                                       );
                                       Game.sprites[14]
                                          .paintAFrame(GameLib.graphics, 30, 0, (ae[var32] >> 8) - Game.cameraX, (ae[7] >> 8) - Game.cameraY, 0, 0, 0);
                                       Game.sprites[14]
                                          .paintAFrame(
                                             GameLib.graphics,
                                             27,
                                             Game.frameCounter % 3,
                                             (ae[var32] >> 8) - Game.cameraX,
                                             (Game.activeCameraRegionActor.bbox[1] >> 8) + 178 - Game.cameraY,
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

                           if (this.type == 196608 && bossActor != null && bossActor.state == 17) {
                              Game.sprites[35]
                                 .paintAFrame(
                                    GameLib.graphics,
                                    0,
                                    bossActor.params[15] % 5,
                                    bossActor.params[16] - Game.cameraX,
                                    bossActor.params[17] - Game.cameraY,
                                    0,
                                    0,
                                    0
                                 );
                           }

                           if (this.type == 55 && this.state == 21) {
                              Game.sprites[30].paintAFrame(GameLib.graphics, 27, 0, this.params[7] - Game.cameraX, this.params[8], 0, 0, 0);
                           }

                           if (this.type == 55 && this.state == 22) {
                              Game.sprites[30]
                                 .paintAFrame(GameLib.graphics, 9, 0, this.params[7] - Game.cameraX, this.params[8], this.params[25] == 0 ? 0 : 1, 0, 0);
                           }

                           if (this.type == 196608 && Game.hasStageFlag2And512(Game.levelIndex) && (bossActor.state == 17 || bossActor.state == 4)) {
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

                           if (Game.isDebugFlagSet(1)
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
                              this.updateBoundingBox();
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

   public static void drawPathSegments(Graphics var0) {
      var0.setClip(0, Game.viewOffsetY, Game.viewWidth, Game.viewHeight);

      for (int var1 = 0; var1 < pathCount; var1++) {
         for (int var2 = 0; var2 < pathData[var1][1]; var2++) {
            loadSegmentEndpoints(var1, var2);
            int var3 = segmentStartXFixed >> 8;
            int var4 = segmentStartYFixed >> 8;
            int var5 = segmentEndXFixed >> 8;
            int var6 = segmentEndYFixed >> 8;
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

   final void advanceAnimation(int var1) {
      this.animationCompleted = false;
      if (super.sprite != null) {
         if (super.aframeTimer >= 0) {
            if ((super.drawFlags & 536870912) == 0) {
               if (this.getAnim() >= 0) {
                  super.aframeTimer += var1;
                  int var2;
                  if ((var2 = this.getAFrameDurationMs()) > super.aframeTimer && (super.drawFlags & 33554432) != 0) {
                     this.moveWithCollisionChecks();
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
                        this.updateBoundingBox();
                        if ((super.drawFlags & 33554432) != 0) {
                           this.moveWithCollisionChecks();
                        }
                     } else {
                        this.animationCompleted = true;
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

                           this.aframeOffsetXFixed = 0;
                           this.aframeOffsetYFixed = 0;
                           this.updateBoundingBox();
                        }

                        if ((super.drawFlags & 33554432) != 0) {
                           this.moveWithCollisionChecks();
                        }
                     }
                  }

                  if ((this.flags & 16384) != 0 && player.attachedActor == this && player.state == 3) {
                     player.yFixed = this.yFixed + this.bbox[1] - 256;
                  }
               }
            }
         }
      }
   }

   final boolean hasAnimationCompleted() {
      return this.animationCompleted;
   }

   final void setAnim(int var1, int var2) {
      switch (this.type) {
         case 196608:
            if ((var2 & 256) == 0 && player.isFollowingPath()) {
               if ((var1 == 0 || var1 == 10 || var1 == 11) && Player.getBaseAnimationId(this.getAnim()) != this.getAnim()) {
                  return;
               } else {
                  var1 = player.selectPathAnimation(var1);
                  super.drawFlags = scratchInts[0];
               }
            }
         default:
            if (var1 != super.getAnim() || (var2 & 1) != 0) {
               this.animationCompleted = false;
               if ((var2 & 32) != 0) {
                  this.yFixed = this.yFixed + this.bbox[3];
               }

               super.setAnim(var1, -1);
               this.setAFrame(0);
               super.aframeTimer = 0;
               this.aframeOffsetXFixed = 0;
               this.aframeOffsetYFixed = 0;
               if ((var2 & 2) == 0) {
                  this.velX = 0;
               }

               if ((var2 & 4) == 0) {
                  this.velY = 0;
               }

               if ((var2 & 8) == 0) {
                  this.pathSpeedFixed = 0;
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

            this.updateBoundingBox();
            if ((var2 & 32) != 0) {
               this.yFixed = this.yFixed + this.bbox[3];
            }

            if ((this.flags & 16384) != 0 && player.attachedActor == this && player.state == 3) {
               player.yFixed = this.yFixed + this.bbox[1] - 256;
            }
      }
   }

   public final boolean handleActorCollisions() {
      if ((this.flags & 1073741824) != 0 && (this).animationCompleted) {
         Game.removeActorPermanently(this);
         return true;
      } else {
         if ((this.flags & 262144) != 0 || (this.flags & 1048576) != 0 || (this.flags & 2097152) != 0) {
            Actor var2 = this;
            int var3 = 0;

            boolean var10000;
            while (true) {
               if (var3 >= Game.activeActorCount) {
                  var10000 = false;
                  break;
               }

               label235: {
                  Actor var4 = Game.activeActors[var3];
                  if ((var2.flags & 262144) != 0 && var4.type == 65547) {
                     if (var4.state == 0 || var4.state == 3) {
                        break label235;
                     }

                     if (var2.overlapsActorBounds(var4, false)) {
                        var4.updatePlayerLinkActor(var2);
                        var2.onActorInteraction(var4, 1);
                        var10000 = true;
                        break;
                     }
                  }

                  if ((var2.flags & 1048576) != 0 && var4.type == 49) {
                     if (var2.overlapsActorBounds(var4, false)) {
                        var2.onActorInteraction(var4, 3);
                        var10000 = true;
                        break;
                     }

                     if (movingActorsOverlap(var4, player)) {
                        player.onActorInteraction(var4, 3);
                        var10000 = true;
                        break;
                     }
                  }

                  if ((var2.flags & 2097152) != 0 && var4.type == 50 && var2.overlapsActorBounds(var4, false)) {
                     var2.onActorInteraction(var4, 4);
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
                     collisionProbeActor.copyCollisionStateFrom(var5);
                     int var9 = this.getActorContactMask(var5, var6);
                     if (player.state == 3 && player.attachedActor == this || var9 != 0) {
                        if ((this.flags & 524288) != 0) {
                           player.onActorInteraction(this, 0);
                           Game.playGameSound(1, -1, false);
                        }

                        switch (this.type) {
                           case 44:
                              if (player.attachedActor != this) {
                                 if (this.params[0] != 15) {
                                    this.setAnim(this.params[0] + 1, 0);
                                 }

                                 player.attachedActor = this;
                                 player.handleActorContactMode(this, 1, 0);
                              }
                              break;
                           case 45:
                              player.attachedActor = this;
                              player.xFixed = this.xFixed;
                              player.handleActorContactMode(this, 1, 0);
                              break;
                           case 47:
                              if (player.attachedActor != this) {
                                 player.attachedActor = this;
                                 player.handleActorContactMode(this, 1, 0);
                              }
                              break;
                           case 55:
                              if (player.attachedActor != this) {
                                 player.attachedActor = this;
                                 player.handleActorContactMode(this, 1, 0);
                              }
                        }
                     }

                     int var10;
                     int var11 = (var10 = var6 >> 5) & 511;
                     if (collisionProbeActor.velX * var5.velX < 0) {
                        collisionProbeActor.velX = var5.velX;
                     }

                     if (collisionProbeActor.velY * var5.velY < 0) {
                        collisionProbeActor.velY = var5.velY;
                     }

                     int var12;
                     if ((var12 = this.getActorContactMask(collisionProbeActor, var11)) != 0) {
                        if (this.type == 65538 && this.state == 1 && (player.getAnim() == 4 || player.getAnim() == 6 || player.getAnim() == 181)) {
                           this.onActorInteraction(player, 0);
                           var16 = true;
                           break label248;
                        }

                        boolean var13 = (super.drawFlags & 1) == 0;
                        if ((var12 & 12) != 0 && var5.attachedActor != this) {
                           if ((this.flags & 32768) == 0) {
                              player.setFacingRelativeSpeed(0, true);
                           } else if (Math.abs(player.getSignedSpeed()) > 1792) {
                              player.setFacingRelativeSpeed(1792, true);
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
                              collisionProbeActor.copyCollisionStateFrom(player);
                              collisionProbeActor.tileCollisionFlags = 33;
                              collisionProbeActor.velX = var14 - collisionProbeActor.xFixed;
                              collisionProbeActor.velY = 0;
                              collisionProbeActor.pathIndex = -1;
                              collisionProbeActor.moveWithCollisionChecks();
                              player.xFixed = collisionProbeActor.xFixed;
                           }
                        }

                        if (var5 == player && (var12 & 3) != 0) {
                           int var15 = player.yFixed + player.bbox[3] - (this.yFixed + this.bbox[1]);
                           if ((var12 & 1) != 0 && player.attachedActor != this && (var15 <= 0 || var15 < this.velY + player.velY)) {
                              player.handleActorContactMode(this, 1, 0);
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

   public final boolean resolveTileCollisions() {
      boolean var1 = false;
      if (this.tileCollisionResults == null) {
         return false;
      } else {
         byte[] var2;
         if (((var2 = this.tileCollisionResults[0])[0] & 16) != 0
            && this.velX != 0
            && (this.tileCollisionResults[0][2] != 0 || this.tileCollisionResults[2][0] != 0)) {
            if ((this.tileCollisionFlags & 32) != 0) {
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

            if ((this.tileCollisionFlags & 8) != 0) {
               this.velX = 0;
               var1 = true;
            } else {
               var1 = this.handleTileCollisionCallback(true);
            }

            this.sampleTileCollisions();
         }

         byte[] var4;
         byte var5;
         if (((var5 = (var4 = this.tileCollisionResults[1])[0]) & 16) != 0) {
            if ((this.tileCollisionFlags & 64) != 0) {
               if (this.velY > 0) {
                  this.yFixed = ((this.yFixed + this.bbox[3] + 256 >> 8) / 16 << 8 << 4) - 256 - this.bbox[3];
               } else {
                  this.yFixed = ((this.yFixed + this.bbox[1] - 256 + 4096 >> 8) / 16 << 8 << 4) + 256 - this.bbox[1];
               }
            }

            if ((this.tileCollisionFlags & 16) != 0) {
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
               var1 = this.handleTileCollisionCallback(false);
            }
         } else if ((var5 & 32) != 0) {
            return false;
         }

         return var1;
      }
   }

   private boolean handleTileCollisionCallback(boolean var1) {
      if (isHandlingTileCollision) {
         return false;
      } else {
         isHandlingTileCollision = true;
         if (this.type == 196608 && var1 && (this.state == 0 || this.state == 3 || player.isFollowingPath())) {
            this.velX = 0;
         }

         isHandlingTileCollision = false;
         return true;
      }
   }

   private boolean tryAttachToPath() {
      if (this.velY == 0 && this.velX == 0) {
         return false;
      } else {
         int var1 = -1;
         int var2 = -1;
         int var3 = this.xFixed;
         int var4 = this.yFixed;

         for (int var5 = 0; var5 < pathCount; var5++) {
            int var6 = getPathFlags(var5);
            if ((this.type != 196608 || (var6 & 16384) != 16384)
               && pointInRect(var3, var4, pathData[var5][2], pathData[var5][3], pathData[var5][4], pathData[var5][5])) {
               for (int var7 = 0; var7 < pathData[var5][1]; var7++) {
                  if (findMovementSegmentIntersection(var3, var4, var5, var7, this.velX, this.velY) && (var3 != scratchInts[0] || var4 != scratchInts[1])) {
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
            this.pathIndex = (short)var1;
            this.pathSegmentIndex = (short)var2;
            this.xFixed = scratchInts[0];
            this.yFixed = scratchInts[1];
            this.pathForward = (super.drawFlags & 1) == 0;
            this.projectVelocityOntoPath(this.pathIndex, this.pathSegmentIndex, this.velX, this.velY, (super.drawFlags & 1) == 0);
            this.pathSpeedFixed = scratchInts[0];
            this.pathXFixed = this.xFixed;
            this.pathYFixed = this.yFixed;
            this.clearPathOnModeOne(0);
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

   private void copyCollisionStateFrom(Actor var1) {
      this.pathIndex = var1.pathIndex;
      this.pathSegmentIndex = var1.pathSegmentIndex;
      this.pathForward = var1.pathForward;
      this.pathXFixed = var1.pathXFixed;
      this.pathYFixed = var1.pathYFixed;
      this.xFixed = var1.xFixed;
      this.yFixed = var1.yFixed;
      this.velX = var1.velX;
      this.velY = var1.velY;

      for (int var2 = 0; var2 < 4; var2++) {
         this.bbox[var2] = var1.bbox[var2];
      }
   }

   private int getActorContactMask(Actor var1, int var2) {
       boolean var3 = false;
       boolean var4 = false;
       int var5 = 0;
       if ((var2 & 7) == 0) {
           return 0;
       } else {
           ((Actor) var1).writeWorldBoundsToScratch(0);
           this.writeWorldBoundsToScratch(4);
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
                       scratchInts[var8] += var1.velX;
                       scratchInts[var9] += this.velX;
                   }
                   if (rectsOverlapScratch(scratchInts, 0, scratchInts, 4)) {
                       var5 = 4;
                   }
                   if (var7) {
                       scratchInts[var8] -= var1.velX;
                       scratchInts[var9] -= this.velX;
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
                       scratchInts[var11] += var1.velX;
                       scratchInts[var12] += this.velX;
                   }
                   if (rectsOverlapScratch(scratchInts, 0, scratchInts, 4)) {
                       var5 |= 8;
                   }
                   if (var10) {
                       scratchInts[var11] -= var1.velX;
                       scratchInts[var12] -= this.velX;
                   }
               }
           }
           if ((var2 & 1) == 1) {
               boolean var13 = (var1.velY > 0 || this.velY < 0) && this.yFixed + (this.bbox[1] + this.bbox[3]) / 2 >= var1.yFixed + var1.bbox[3];
               if (var6 || var13) {
                   if (var13) {
                       scratchInts[3] += var1.velY;
                       scratchInts[5] += this.velY;
                   }
                   if (rectsOverlapScratch(scratchInts, 0, scratchInts, 4)) {
                       var5 |= 1;
                   }
                   if (var13) {
                       scratchInts[3] -= var1.velY;
                       scratchInts[5] -= this.velY;
                   }
               }
           }
           if ((var2 & 2) == 2) {
               boolean var14 = (var1.velY < 0 || this.velY > 0) && this.yFixed + (this.bbox[3] + this.bbox[1]) / 2 <= var1.yFixed + var1.bbox[1];
               if (var6 || var14) {
                   if (var14) {
                       scratchInts[1] += var1.velY;
                       scratchInts[7] += this.velY;
                   }
                   if (rectsOverlapScratch(scratchInts, 0, scratchInts, 4)) {
                       var5 |= 2;
                   }
                   if (var14) {
                       scratchInts[1] -= var1.velY;
                       scratchInts[7] -= this.velY;
                   }
               }
           }
           return var5;
       }
   }

   public final boolean moveTowardPosition(int var1, int var2, int var3) {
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

   public final boolean overlapsActorWithVerticalAdjustment(Actor var1, boolean var2) {
       ((Actor) var1).writeWorldBoundsToScratch(0);
       this.writeWorldBoundsToScratch(4);
       if (var2) {
           scratchInts[3] += var1.velY;
       } else {
           scratchInts[3] = this.yFixed + this.bbox[3] - 256;
       }
       return rectsOverlapScratch(scratchInts, 0, scratchInts, 4);
   }

   private boolean overlapsActorBounds(Actor var1, boolean var2) {
      ((Actor)var1).writeWorldBoundsToScratch(0);
      this.writeWorldBoundsToScratch(4);
      return rectsOverlapScratch(scratchInts, 0, scratchInts, 4);
   }

   private void writeWorldBoundsToScratch(int var1) {
      if (this.type == 47) {
         scratchInts[var1] = this.bbox[0];
         scratchInts[var1 + 1] = this.bbox[1];
         scratchInts[var1 + 2] = this.bbox[2];
         scratchInts[var1 + 3] = this.bbox[3];
         return;
      } else {
         scratchInts[var1] = this.xFixed + this.bbox[0];
         scratchInts[var1 + 1] = this.yFixed + this.bbox[1];
         scratchInts[var1 + 2] = this.xFixed + this.bbox[2];
         scratchInts[var1 + 3] = this.yFixed + this.bbox[3];
      }
   }

   public final void sampleTileCollisions() {
      byte var1 = -1;
      byte var2 = -1;
      if (this.tileCollisionResults != null) {
         for (int var3 = 0; var3 < 3; var3++) {
            for (int var4 = 0; var4 < 8; var4++) {
               this.tileCollisionResults[var3][var4] = 0;
            }
         }

         if (this.bbox[2] > this.bbox[0] && this.bbox[3] > this.bbox[1]) {
            if ((this.tileCollisionFlags & 2) != 0 && this.velY > 0) {
               var1 = 1;
            }

            if ((this.tileCollisionFlags & 4) != 0) {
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
                  int var13 = Game.getCollisionTileCode(var12, var9);
                  if (var5 + 1 >= 8) {
                     var5 = 1 / 0;
                  }

                  var5++;
                  if (var1 >= 0) {
                     this.tileCollisionResults[var1][var5] = (byte)var13;
                  }

                  if (var2 >= 0) {
                     this.tileCollisionResults[var2][var5] = (byte)var13;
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
                  this.tileCollisionResults[var1][0] = (byte)var14;
               }

               if (var2 >= 0) {
                  this.tileCollisionResults[var2][0] = (byte)var14;
               }
            }

            if ((this.tileCollisionFlags & 2) != 0 && this.velY < 0) {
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
                  int var22 = Game.getCollisionTileCode(var21, var18);
                  this.tileCollisionResults[1][++var15] = (byte)var22;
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

               this.tileCollisionResults[1][0] = (byte)var23;
            }

            if ((this.tileCollisionFlags & 1) != 0 && this.velX != 0) {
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
                  int var32 = Game.getCollisionTileCode(var27, var31);
                  if (var24 + 1 >= 8) {
                     var24 = 1 / 0;
                  }

                  this.tileCollisionResults[0][++var24] = (byte)var32;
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

               this.tileCollisionResults[0][0] = (byte)var33;
            }
         }
      }
   }

   public final void moveWithCollisionChecks() {
      if (!this.isUpdatingMotion) {
         this.isUpdatingMotion = true;
         if (this.type == 196608) {
            if (player.isFollowingPath()) {
               player.advanceAlongPath();
               this.isUpdatingMotion = false;
               return;
            }

            if (player.state == 5 || player.state == 16 && (player.stateArg & 2048) != 0) {
               this.isUpdatingMotion = false;
               return;
            }
         } else if (this.pathIndex >= 0 && (super.drawFlags & 2048) != 0) {
            this.advanceAlongPath(this.pathSpeedFixed, 0);
            this.isUpdatingMotion = false;
            return;
         }

         if (this.velX == 0 && this.velY == 0 && (this.tileCollisionFlags & 4) == 0) {
            this.isUpdatingMotion = false;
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
               if (player.tryAttachToPath()) {
                  var8 = -1;
                  Player.excludedPathSegmentKey = -1;
               } else {
                  Player.excludedPathSegmentKey |= 65535;
               }

               if (var8 < 0) {
                  this.isUpdatingMotion = false;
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
               this.sampleTileCollisions();
               if (this.type == 196608) {
                  if (!player.resolveMovementStep()) {
                     break;
                  }
               } else {
                  if ((super.drawFlags & 2048) != 0 && this.tryAttachToPath()) {
                     break;
                  }

                  this.resolveTileCollisions();
                  if ((this.flags & 1024) != 0 && player.attachedActor == this) {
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
               collisionProbeActor.copyCollisionStateFrom(this);
               collisionProbeActor.tileCollisionFlags = 33;
               collisionProbeActor.velX = collisionProbeActor.xFixed - var11;
               int var15 = 256;
               if (256 > Math.abs(collisionProbeActor.velX)) {
                  var15 = Math.abs(collisionProbeActor.velX);
               }

               int var16 = collisionProbeActor.velX;
               int var17 = -(collisionProbeActor.velX < 0 ? -1 : (var16 > 0 ? 1 : 0)) * var15;
               collisionProbeActor.xFixed += var17;
               int var18 = collisionProbeActor.xFixed;
               collisionProbeActor.velY = 0;
               collisionProbeActor.pathIndex = -1;
               collisionProbeActor.sampleTileCollisions();
               collisionProbeActor.resolveTileCollisions();
               if (var18 != collisionProbeActor.xFixed) {
                  this.xFixed = collisionProbeActor.xFixed;
               }
            }

            this.isUpdatingMotion = false;
         }
      }
   }

   public final int advanceAlongPath(int var1, int var2) {
      int var3 = this.pathXFixed;
      int var4 = this.pathYFixed;
      int var5 = this.xFixed;
      int var6 = this.yFixed;
      int var7 = 0;
      if (var1 > 0 && this.pathIndex >= 0) {
         writePositionAlongSegment(this.pathXFixed, this.pathYFixed, var1, this.pathIndex, this.pathSegmentIndex, this.pathForward);
         int var8 = scratchInts[0] - this.pathXFixed;
         int var9 = scratchInts[1] - this.pathYFixed;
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
               this.pathXFixed += var16;
               int var17 = var15;
               if (var9 < 0) {
                  var17 = -var15;
               }

               if (Math.abs(var9) < Math.abs(var17)) {
                  var17 = var9;
               }

               var9 -= var17;
               this.yFixed += var17;
               this.pathYFixed += var17;
               if (tryAdvancePathSegment(this.pathXFixed, this.pathYFixed, this.pathIndex, this.pathSegmentIndex, this.pathForward, (var2 & 1) != 0)) {
                  if (this.type != 196608 || !player.hasCurrentSegmentFlag256() && !player.hasNextSegmentFlag256()) {
                     this.pathSpeedFixed = adjustSpeedForSegmentTransition(this.pathIndex, this.pathSegmentIndex, this.pathSpeedFixed, this.pathForward);
                  }

                  if (this.pathSpeedFixed < 0) {
                     this.pathSpeedFixed = -this.pathSpeedFixed;
                  }

                  this.pathSegmentIndex = (short)scratchInts[0];
                  if (this.type == 196608) {
                     if ((this.state & -2147483648) == 0) {
                        if ((getPathFlags(this.pathIndex) & 15) == 1 && (getSegmentFlags(this.pathIndex, this.pathSegmentIndex) & 4096) == 0) {
                           player.setPlayerState(2, this.stateArg);
                        } else {
                           player.setPlayerState(1, this.stateArg);
                        }
                     }

                     player.updatePathSlopeAcceleration();
                     this.setAnim(player.selectPathAnimation(this.getAnim()), 14);
                     super.drawFlags = scratchInts[0];
                  }

                  this.pathXFixed = scratchInts[1];
                  this.pathYFixed = scratchInts[2];
                  this.xFixed = this.pathXFixed;
                  this.yFixed = this.pathYFixed;
                  int var19 = var1 - approxDistance(var3 - this.pathXFixed, var4 - this.pathYFixed) + this.pathSlopeAccelerationFixed;
                  if ((this.flags & 1024) != 0 && player.attachedActor == this) {
                     player.xFixed = player.xFixed + (this.xFixed - var5);
                     player.yFixed = player.yFixed + (this.yFixed - var6);
                  }

                  int var20 = this.advanceAlongPath(var19, var2);
                  this.clearPathOnModeOne(2);
                  return var20;
               }

               if ((this.tileCollisionFlags & 3) != 0) {
                  this.bbox[3] = this.bbox[3] - 512;
                  this.sampleTileCollisions();
                  this.bbox[3] = this.bbox[3] + 512;
                  if (this.type == 196608) {
                     player.resolveGroundContact();
                  }
               }

               if (var10 == this.velX && var11 == this.velY) {
                  if (this.type == 196608 && (this.state & -2147483648) == 0) {
                     if (player.resolveMovementStep()) {
                        continue;
                     }
                  } else {
                     if (isWithinSegmentBounds(this.pathXFixed, this.pathYFixed, this.pathIndex, this.pathSegmentIndex)) {
                        continue;
                     }

                     if ((var2 & 6) != 0) {
                        boolean var21 = this.pathForward;
                        this.attachToNearestPathEndpoint(this.pathIndex);
                        this.xFixed = this.pathXFixed;
                        this.yFixed = this.pathYFixed;
                        if ((var2 & 4) != 0) {
                           this.pathForward = var21;
                        }

                        var7 = var2;
                     } else {
                        this.clearPathOnModeOne(1);
                     }
                  }
                  break;
               }

               this.xFixed -= var16;
               this.pathXFixed -= var16;
               this.yFixed -= var17;
               this.pathYFixed -= var17;
               this.pathSpeedFixed = 0;
               break;
            }

            if ((this.flags & 1024) != 0 && player.attachedActor == this) {
               player.xFixed = player.xFixed + (this.xFixed - var5);
               player.yFixed = player.yFixed + (this.yFixed - var6);
            }

            return var7;
         }
      } else {
         return 0;
      }
   }

   public final void setFacingRelativeSpeed(int var1, boolean var2) {
      if (this.pathIndex < 0) {
         this.velX = var1;
         if (var2 && (super.drawFlags & 1) != 0 || !var2 && (super.drawFlags & 1) == 0) {
            this.velX = -var1;
            return;
         }
      } else {
         this.pathSpeedFixed = var1;
      }
   }

   public final int getSignedSpeed() {
      if (this.pathIndex < 0) {
         return this.velX;
      } else {
         if (this.pathForward) {
             return this.pathSpeedFixed;
         } else {
             return -this.pathSpeedFixed;
         }
      }
   }

   private void clearPathOnModeOne(int var1) {
      if (var1 == 1) {
         this.pathIndex = -1;
      }
   }

   public final boolean projectVelocityOntoPath(int var1, int var2, int var3, int var4, boolean var5) {
      if (var3 == 0 && var4 == 0) {
         loadSegmentEndpoints(var1, 0);
         boolean var6 = segmentStartXFixed < segmentEndXFixed;
         loadSegmentEndpoints(var1, var2);
         boolean var7 = var6 == segmentStartXFixed < segmentEndXFixed;
         if (!var5) {
            var7 = !var7;
         }

         return var7;
      } else {
         loadSegmentEndpoints(var1, var2);
         int var8 = segmentStartXFixed;
         int var9 = segmentStartYFixed;
         writePositionAlongSegment(var8, var9, 2048, var1, var2, true);
         int var10 = scratchInts[0] - var8;
         int var11 = scratchInts[1] - var9;
         scratchInts[0] = 0;
         if (var10 == 0 && var11 == 0) {
            return true;
         } else {
            if (var10 != 0) {
               scratchInts[0] = var3 * 2048 / var10;
            } else {
               scratchInts[0] = var4 * 2048 / var11;
            }

            scratchInts[0] = Math.abs(scratchInts[0]);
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

   public static void writeSegmentNormalVelocity(int var0, int var1, int var2) {
      int var6;
      int var7;
      label33: {
         loadSegmentEndpoints(var1, var2);
         int var3 = Math.abs(segmentStartXFixed - segmentEndXFixed);
         int var4 = Math.abs(segmentStartYFixed - segmentEndYFixed);
         int var5 = approxDistance(var3, var4);
         var6 = var0 * var4 / var5;
         var7 = var0 * var3 / var5;
         if (var3 != 0 && var4 != 0) {
            switch(getSegmentOrientationCode(var1, var2)) {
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

            if ((getSegmentFlags(var1, var2) & 32768) != 0) {
               break label33;
            }

            var6 = -var6;
         }

         var7 = -var7;
      }

      scratchInts[0] = var6;
      scratchInts[1] = var7;
   }

   private static void writePositionAlongSegment(int var0, int var1, int var2, int var3, int var4, boolean var5) {
      loadSegmentEndpoints(var3, var4);
      int var6;
      int var8;
      if (segmentStartXFixed == segmentEndXFixed) {
         var6 = segmentStartXFixed;
         int var7 = var2;
         if (segmentStartYFixed > segmentEndYFixed) {
            if (var5) {
               var7 = -var7;
            }
         } else if (!var5) {
            var7 = -var7;
         }

         var8 = var1 + var7;
      } else if (segmentStartYFixed == segmentEndYFixed) {
         int var9 = var2;
         if (segmentStartXFixed < segmentEndXFixed) {
            if (!var5) {
               var9 = -var9;
            }
         } else if (var5) {
            var9 = -var9;
         }

         var6 = var0 + var9;
         var8 = segmentStartYFixed;
      } else {
         int var10 = getSegmentLengthFixed(var3, var4);
         int var11 = Math.abs(var2 * (segmentStartXFixed - segmentEndXFixed) / var10);
         int var12 = Math.abs(var2 * (segmentStartYFixed - segmentEndYFixed) / var10);
         switch (getSegmentOrientationCode(var3, var4)) {
            case 1:
            case 3:
               if (segmentStartXFixed < segmentEndXFixed) {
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
               if (segmentStartXFixed < segmentEndXFixed) {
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

      scratchInts[0] = var6;
      scratchInts[1] = var8;
   }

   public static int getSegmentOrientationCode(int var0, int var1) {
      loadSegmentEndpoints(var0, var1);
      int var2 = segmentStartXFixed;
      int var3 = segmentStartYFixed;
      int var4 = segmentEndXFixed;
      int var5 = segmentEndYFixed;
      if (var2 > var4) {
         int var6 = var2;
         var2 = var4;
         var4 = var6;
         int var7 = var3;
         var3 = var5;
         var5 = var7;
      }

      if ((var2 - var4 >> 8) * (var3 - var5 >> 8) < 0) {
         if ((getSegmentFlags(var0, var1) & 32768) != 0) {
             return 4;
         } else {
             return 2;
         }
      } else {
         if ((getSegmentFlags(var0, var1) & 32768) != 0) {
             return 3;
         } else {
             return 1;
         }
      }
   }

   public static int getPathFlags(int var0) {
      if (var0 < 0) {
          return 0;
      } else {
          return pathData[var0][0];
      }
   }

   public static int getPathSegmentCount(int var0) {
      if (var0 < 0) {
      }

      return pathData[var0][1];
   }

   public static int getSegmentFlags(int var0, int var1) {
      if ((getPathFlags(var0) & 32768) == 0) {
         return 0;
      } else {
         int[] var10000 = pathData[var0];
         int var2 = var1;
         return var10000[var2 + 6 + 3 * pathData[var0][1] + 2];
      }
   }

   private static int getSegmentLengthFixed(int var0, int var1) {
      int[] var10000 = pathData[var0];
      int var2 = var1;
      return var10000[var2 + 6 + 2 * pathData[var0][1] + 2];
   }

   public static boolean tryAdvancePathSegment(int var0, int var1, int var2, int var3, boolean var4, boolean var5) {
      if (isWithinSegmentBounds(var0, var1, var2, var3)) {
         return false;
      } else {
         if (var4) {
            var3++;
         } else {
            var3--;
         }

         if (var3 < 0 || var3 >= getPathSegmentCount(var2)) {
            if (!var5) {
               return false;
            }

            if (var3 < 0) {
               var3 = getPathSegmentCount(var2) - 1;
            } else {
               var3 = 0;
            }
         }

         loadSegmentEndpoints(var2, var3);
         scratchInts[0] = var3;
         if (var4) {
            scratchInts[1] = segmentStartXFixed;
            scratchInts[2] = segmentStartYFixed;
         } else {
            scratchInts[1] = segmentEndXFixed;
            scratchInts[2] = segmentEndYFixed;
         }

         return true;
      }
   }

   public static void loadSegmentEndpoints(int var0, int var1) {
      if (var0 >= 0 && var1 >= 0) {
         int var2 = var1 + var1 + 6;
         int[] var3;
         segmentStartXFixed = (var3 = pathData[var0])[var2];
         segmentStartYFixed = var3[var2 + 1];
         segmentEndXFixed = var3[var2 + 2];
         segmentEndYFixed = var3[var2 + 3];
      }
   }

   public static boolean findMovementSegmentIntersection(int var0, int var1, int var2, int var3, int var4, int var5) {
      loadSegmentEndpoints(var2, var3);
      if (betweenWithMargin(var0, segmentStartXFixed, segmentEndXFixed, 32768) && betweenWithMargin(var1, segmentStartYFixed, segmentEndYFixed, 32768)) {
         int var6 = var0 + var4;
         int var7 = var1 + var5;
         int var8 = var0 + 128 >> 8;
         int var9 = var1 + 128 >> 8;
         int var10 = var6 + 128 >> 8;
         int var11 = var7 + 128 >> 8;
         segmentStartXFixed = segmentStartXFixed + 128 >> 8;
         segmentStartYFixed = segmentStartYFixed + 128 >> 8;
         segmentEndXFixed = segmentEndXFixed + 128 >> 8;
         segmentEndYFixed = segmentEndYFixed + 128 >> 8;
         if (Math.abs(segmentStartYFixed - segmentEndYFixed) <= 1 && Math.abs((var9 + var11) / 2 - segmentStartYFixed) <= 1) {
            scratchInts[0] = var10 << 8;
            scratchInts[1] = segmentStartYFixed << 8;
            return between(var10, segmentStartXFixed, segmentEndXFixed);
         } else {
            int var12 = segmentEndYFixed;
            int var13 = segmentEndXFixed;
            int var14 = segmentStartYFixed;
            int var15 = segmentStartXFixed;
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
               scratchInts[0] = var8;
               scratchInts[1] = var14;
               var10000 = true;
            } else if (var34 == 0L && var36 == 0L && between(var15, var8, var10) && between(var9, var14, var12)) {
               scratchInts[0] = var15;
               scratchInts[1] = var9;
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

                  scratchInts[0] = (int)(var46 / var44);
                  scratchInts[1] = (int)var52;
                  var10000 = true;
               }
            }

            if (var10000) {
               scratchInts[0] = scratchInts[0] << 8;
               scratchInts[1] = scratchInts[1] << 8;
               if (pointInRect(scratchInts[0] >> 8, scratchInts[1] >> 8, var8, var9, var10, var11)
                  && pointInRect(scratchInts[0] >> 8, scratchInts[1] >> 8, segmentStartXFixed, segmentStartYFixed, segmentEndXFixed, segmentEndYFixed)) {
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

   public static boolean isWithinSegmentBounds(int var0, int var1, int var2, int var3) {
      int var4 = var3 + var3 + 6;
      int var5 = pathData[var2][var4];
      int var6 = pathData[var2][var4 + 1];
      int var7 = pathData[var2][var4 + 2];
      int var8 = pathData[var2][var4 + 3];
      if ((Math.abs(var5 - var7) < 512 || between(var0, var5, var7)) && (Math.abs(var6 - var8) < 512 || between(var1, var6, var8))) {
          return true;
      } else {
          return false;
      }
   }

   public static int adjustSpeedForSegmentTransition(int var0, int var1, int var2, boolean var3) {
      loadSegmentEndpoints(var0, var1);
      int var4;
      int var5;
      int var6;
      int var7;
      if (var3) {
         var4 = segmentStartXFixed >> 8;
         var5 = segmentEndXFixed >> 8;
         var6 = segmentStartYFixed >> 8;
         var7 = segmentEndYFixed >> 8;
      } else {
         var4 = segmentEndXFixed >> 8;
         var5 = segmentStartXFixed >> 8;
         var6 = segmentEndYFixed >> 8;
         var7 = segmentStartYFixed >> 8;
      }

      int var8 = getSegmentLengthFixed(var0, var1) >> 8;
      if (var3) {
         var1++;
      } else {
         var1--;
      }

      if (var1 >= 0 && var1 < getPathSegmentCount(var0)) {
         loadSegmentEndpoints(var0, var1);
         int var9;
         int var10;
         int var11;
         int var12;
         if (var3) {
            var9 = segmentStartXFixed >> 8;
            var10 = segmentEndXFixed >> 8;
            var11 = segmentStartYFixed >> 8;
            var12 = segmentEndYFixed >> 8;
         } else {
            var9 = segmentEndXFixed >> 8;
            var10 = segmentStartXFixed >> 8;
            var11 = segmentEndYFixed >> 8;
            var12 = segmentStartYFixed >> 8;
         }

         int var13 = getSegmentLengthFixed(var0, var1) >> 8;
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

   private void attachToNearestPathEndpoint(int var1) {
      int var2 = getPathSegmentCount(var1);
      this.pathIndex = (short)var1;
      loadSegmentEndpoints(var1, 0);
      int var3 = approxDistance(this.xFixed - segmentStartXFixed >> 8, this.yFixed - segmentStartYFixed >> 8);
      this.pathSegmentIndex = 0;
      this.pathForward = true;
      this.pathXFixed = segmentStartXFixed;
      this.pathYFixed = segmentStartYFixed;
      loadSegmentEndpoints(var1, var2 - 1);
      int var4 = approxDistance(this.xFixed - segmentEndXFixed >> 8, this.yFixed - segmentEndYFixed >> 8);
      if (var3 > var4) {
         this.pathSegmentIndex = (short)(var2 - 1);
         this.pathForward = false;
         this.pathXFixed = segmentEndXFixed;
         this.pathYFixed = segmentEndYFixed;
      }
   }

   public final boolean getPathTraversalDirection(int var1, int var2) {
      boolean var3 = this.pathForward;
      boolean var4 = false;
      boolean var5 = true;
      short var9 = 512;
      int var10 = this.yFixed;
      int var11 = this.xFixed;
      if (var1 >= 0 && var2 >= 0) {
         scratchInts[0] = var2;
         scratchInts[1] = var11;
         scratchInts[2] = var10;
         if (!isWithinSegmentBounds(var11, var10, var1, var2)) {
            boolean var13 = false;
         } else {
            writePositionAlongSegment(var11, var10, 512, var1, var2, var3);
            scratchInts[2] = scratchInts[1];
            scratchInts[1] = scratchInts[0];
            scratchInts[0] = this.pathSegmentIndex;
            if (!isWithinSegmentBounds(scratchInts[1], scratchInts[2], var1, scratchInts[0])
               && !tryAdvancePathSegment(scratchInts[1], scratchInts[2], var1, var2, var3, false)) {
               this.attachToNearestPathEndpoint(var1);
               scratchInts[0] = this.pathSegmentIndex;
               scratchInts[1] = this.pathXFixed;
               scratchInts[2] = this.pathYFixed;
               boolean var15 = false;
            } else {
               boolean var14 = true;
            }
         }
      } else {
         boolean var10000 = false;
      }

      if (scratchInts[2] < this.yFixed) {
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
            if (Game.hasStageFlag512(Game.levelIndex)) {
               this.stateFrameCounter++;
            }

            if (movingActorsOverlap(this, player)) {
               player.onActorInteraction(this, 3);
               return;
            } else if (Game.hasStageFlag512(Game.levelIndex) && this.stateFrameCounter > 25) {
               this.stateFrameCounter = 0;
               Game.removeActorPermanently(this);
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
              ((Actor) player).getWorldAFrameBounds(scratchInts);
              this.writeWorldBoundsToScratch(4);
              if (rectsOverlapScratch(scratchInts, 0, scratchInts, 4) && (ag() || this.S())) {
                  this.onActorInteraction(player, 0);
                  return;
              }
              if (bossActor != null && movingActorsOverlap(this, bossActor)) {
                  this.onActorInteraction(bossActor, 0);
                  return;
              }
              if ((this).animationCompleted && this.getAnim() == this.params[1] + 1) {
                  this.state = 3;
                  this.setAnim(6, 0);
                  if (bossActor != null) {
                      Game.removeActorPermanently(this);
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
                  if (bossActor.state != 32) {
                     return;
                  }

                  this.state = 2;
                  bossActor.velY = -3072;
                  if (bossActor.xFixed >= this.xFixed - 3840 && bossActor.xFixed <= this.xFixed + 3840) {
                     bossActor.velX = 0;
                  } else {
                     bossActor.velX = (this.xFixed - bossActor.xFixed) * bossActor.velY / (this.yFixed - bossActor.yFixed);
                  }

                  bossActor.flags &= -386;
                  return;
               case 1:
                  if (movingActorsOverlap(this, player) && this.getAnim() == 1 && bossActor.state == 25) {
                     bossActor.state = 32;
                     this.setAnim(2, 128);
                     this.state = 2;
                     bossActor.setAnim(10, 0);
                  }

                  return;
               default:
                  return;
            }
         case 2:
            switch (this.params[1]) {
               case 0:
                  if (bossActor.state == 32 && movingActorsOverlap(this, bossActor) && bossActor.velY != 0) {
                     bossActor.velX = 0;
                     bossActor.velY = 0;
                     Game.removeActorPermanently(Game.activeCameraRegionActor);
                     bossActor.setAnim(12, 128);
                  }

                  if (bossActor.state == 33) {
                     this.state = 1;
                  }

                  if (bossActor.state == 32 && bossAuxiliaryActor.getAnim() != 56) {
                     if (bossAuxiliaryActor.xFixed < this.xFixed - 2560) {
                        bossAuxiliaryActor.xFixed += 1280;
                     }

                     if (bossAuxiliaryActor.xFixed > this.xFixed + 2560) {
                        bossAuxiliaryActor.xFixed -= 1280;
                        return;
                     }
                  }
                  break;
               case 1:
                  if (bossActor.state == 33) {
                     this.state = 1;
                     this.setAnim(1, 0);
                  }
            }
         case 3:
      }
   }

   private void prepareBossState() {
      switch (this.state) {
         case 1:
            this.setAnim(3, 0);
            this.velY = 0;
            this.velX = 2560;
            this.params[2] = 0;
            this.yFixed = Game.activeCameraRegionActor.bbox[1] + 11520;
            return;
         case 2:
            this.setAnim(3, 0);
            this.params[7] = (Game.activeCameraRegionActor.bbox[0] + Game.activeCameraRegionActor.bbox[2]) / 2;
            this.params[8] = Game.activeCameraRegionActor.bbox[1] + 11520;
            this.yFixed = Game.activeCameraRegionActor.bbox[1] + 11520;
            return;
         case 6:
            this.setAnim(31, 0);
            this.params[9] = 0;
            this.params[11] = 0;
            this.yFixed = Game.activeCameraRegionActor.bbox[1] + 11520;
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

                  Game.removeActorPermanently(Game.activeCameraRegionActor);
                  this.params[25] = 1;
                  this.params[23] = 0;
                  X = 10;
                  return;
               }
            }

            this.params[23]++;
            this.state = 13;
            int var1;
            switch (var1 = bossActionPattern[this.params[23] % bossActionPattern.length]) {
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

   private static int intersectLineWithRect(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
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

         lineRectIntersectionPoints[0][0] = var12;
         lineRectIntersectionPoints[0][1] = var13;
         lineRectIntersectionPoints[1][0] = var14;
         lineRectIntersectionPoints[1][1] = var15;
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
            bossAuxiliaryActor.state = 1;
            bossAuxiliaryActor.params[1] = -1;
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
            bossAuxiliaryActor.xFixed = 38400;
            bossAuxiliaryActor.yFixed = 34816;
            bossAuxiliaryActor.params[1] = 2;
            bossAuxiliaryActor.setAnim(15, 0);
            bossAuxiliaryActor.velX = 2560;
            bossAuxiliaryActor.velY = 0;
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
               Game.removeActorPermanently(Game.activeCameraRegionActor);
               this.setAnim(3, 0);
               bossAuxiliaryActor.state = 1;
               bossAuxiliaryActor.params[1] = -1;
               if (spawnedType58Actors != null) {
                  for (int var2 = 0; var2 < 2; var2++) {
                     spawnedType58Actors[var2].state = 2;
                     Game.removeActorPermanently(spawnedType58Actors[var2]);
                  }

                  spawnedType58Actors = null;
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
              if (this.getAnim() == var1 && (this).animationCompleted) {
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
              if (this.getAnim() == var2 && (this).animationCompleted) {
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
              bossAuxiliaryActor.params[1] = 3;
              int var5 = this.params[1] > 3 ? 15 : 37;
              if (this.params[1] <= 1) {
                  var5 = 38;
              }
              bossAuxiliaryActor.setAnim(var5, 0);
              bossAuxiliaryActor.xFixed = Game.updateRect[0] - 30720;
              int var10001 = this.params[1];
              boolean var10002 = true;
              bossAuxiliaryActor.yFixed = 30720;
              bossAuxiliaryActor.velX = 1280;
              bossAuxiliaryActor.velY = 0;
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
              if (this.getAnim() == 36 && (this).animationCompleted) {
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
                  player.onActorInteraction(this, 0);
              }
              this.sampleTileCollisions();
              if (this.resolveTileCollisions()) {
                  this.state = 25;
                  this.setAnim(11, 128);
                  this.velX = 0;
                  this.velY = 0;
                  Game.startCameraShake(3, 3, 3);
                  Game.playGameSound(1, -1, false);
                  if (this.params[1] > 1) {
                      if (bossAuxiliaryActor.xFixed < this.xFixed - 17920) {
                          bossAuxiliaryActor.velX = (this.xFixed - 17920 - bossAuxiliaryActor.xFixed << 9) / (this.params[1] > 1 ? 29696 : 25600 - bossAuxiliaryActor.yFixed);
                          return;
                      }
                      if (bossAuxiliaryActor.xFixed > this.xFixed + 17920) {
                          bossAuxiliaryActor.velX = (bossAuxiliaryActor.xFixed - (this.xFixed + 17920) << 9) / (this.params[1] > 1 ? 29696 : 25600 - bossAuxiliaryActor.yFixed);
                          return;
                      }
                      bossAuxiliaryActor.velX = 0;
                      return;
                  }
              }
              break;
          case 25:
              if (this.getAnim() == 11 && (this).animationCompleted) {
                  spawnedType58Actors = new Actor[2];
                  for (int var10 = 0; var10 < 2; var10++) {
                      short[] var11;
                      (var11 = new short[2])[0] = (short) (var10 + 13);
                      var11[1] = (short) var10;
                      int var12 = bossActor.xFixed;
                      Actor var13;
                      (var13 = createDynamicActor(59, 30, var12 >> 8, 225, var11)).activate();
                      var13.drawFlags |= 8388608;
                      var13.drawFlags |= 1073741824;
                      spawnedType58Actors[var10] = var13;
                  }
                  this.setAnim(12, 128);
              }
              if (this.getAnim() == 12 && (this).animationCompleted) {
                  this.state = 26;
                  this.setAnim(10, 0);
                  this.velX = 0;
                  this.velY = -2048;
                  int var15 = this.params[1] > 3 ? 15 : 37;
                  if (this.params[1] <= 1) {
                      var15 = 38;
                  }
                  bossAuxiliaryActor.setAnim(var15, 0);
                  bossAuxiliaryActor.velX = 2560;
                  bossAuxiliaryActor.velY = 0;
                  this.flags &= -386;
                  player.attachedActor = null;
                  return;
              }
              break;
          case 26:
              if (this.params[1] != 1 || this.params[25] != 0) {
                  this.xFixed = this.xFixed + this.velX;
                  this.yFixed = this.yFixed + this.velY;
              }
              bossAuxiliaryActor.xFixed = bossAuxiliaryActor.xFixed + bossAuxiliaryActor.velX;
              bossAuxiliaryActor.yFixed = bossAuxiliaryActor.yFixed + bossAuxiliaryActor.velY;
              if (this.yFixed <= 12800) {
                  this.velX = 2560;
                  this.velY = 0;
              }
              boolean var16 = false;
              boolean var17;
              if (this.params[1] == 1 && this.params[25] == 0) {
                  var17 = actorOverlapsRect(bossAuxiliaryActor, Game.updateRect);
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
              if (movingActorsOverlap(this, bossAuxiliaryActor) && bossAuxiliaryActor.getAnim() == 38) {
                  bossAuxiliaryActor.setAnim(56, 128);
                  spawnAnimatedActor(1073741824, 7, 5, this.xFixed >> 8, this.yFixed >> 8, this.layer + 1, 0);
              }
              if (bossAuxiliaryActor.getAnim() == 56) {
                  Actor var18 = bossAuxiliaryActor;
                  if (bossAuxiliaryActor.animationCompleted) {
                      bossAuxiliaryActor.setAnim(50, 0);
                  }
              }
              if (this.velY == 0) {
                  if (this.getAnim() == 12 && (this).animationCompleted) {
                      this.state = 33;
                      this.setAnim(10, 0);
                      this.velY = 2048;
                      this.velX = 0;
                      bossAuxiliaryActor.setAnim(38, 0);
                      bossAuxiliaryActor.velY = 0;
                      bossAuxiliaryActor.velX = 2560;
                      return;
                  }
                  if (movingActorsOverlap(this, player) && player.getAnim() == 6) {
                      this.setAnim(36, 128);
                      spawnAnimatedActor(1073741824, 7, 5, this.xFixed >> 8, this.yFixed >> 8, this.layer + 1, 0);
                  }
                  if (this.getAnim() == 36 && (this).animationCompleted) {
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
              bossAuxiliaryActor.xFixed = bossAuxiliaryActor.xFixed + bossAuxiliaryActor.velX;
              bossAuxiliaryActor.yFixed = bossAuxiliaryActor.yFixed + bossAuxiliaryActor.velY;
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
              if (movingActorsOverlap(this, bossAuxiliaryActor)) {
                  bossAuxiliaryActor.state = 5;
                  bossAuxiliaryActor.setAnim(57, 128);
                  spawnAnimatedActor(49, 21, 0, bossAuxiliaryActor.xFixed >> 8, bossAuxiliaryActor.yFixed >> 8, 30, 0);
              }
              this.sampleTileCollisions();
              if (this.resolveTileCollisions()) {
                  this.velX = 0;
                  this.velY = 0;
              }
          }
   }

   private void N() {
      if (movingActorsOverlap(this, player)) {
         player.onActorInteraction(this, 0);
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
            if (bossActor.state == 4) {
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
            Game.playGameSound(1, -1, false);
            return;
         case 8:
            this.yFixed = this.yFixed + this.velY;
            this.xFixed = this.xFixed + this.velX;
            if (this.params[1] != -1) {
               if (this.yFixed >= ae[3 * this.params[1] + 1]) {
                  this.state = 16;
                  this.setAnim(24, 128);
                  this.yFixed = ae[3 * this.params[1] + 1];
                  spawnAnimatedActor(49, 21, 0, this.xFixed >> 8, this.yFixed >> 8, 30, 0);
                  return;
               }
            } else {
               this.sampleTileCollisions();
               if (this.resolveTileCollisions()) {
                  this.state = 16;
                  this.setAnim(24, 128);
                  this.velX = 0;
                  this.velY = 0;
                  spawnAnimatedActor(49, 21, 0, this.xFixed >> 8, this.yFixed >> 8, 30, 0);
                  return;
               }
            }
            break;
         case 16:
            if (this.getAnim() == 24 && (this).animationCompleted) {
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
               Game.removeActorPermanently(this);
               return;
            }

            this.state = 64;
            super.drawFlags |= 8388608;
            this.xFixed = 0;
            this.yFixed = 0;
            boolean var3 = true;

            for (int var4 = 0; var4 < 3; var4++) {
               if (spawnedType58Actors[var4].state != 64) {
                  var3 = false;
                  break;
               }
            }

            if (var3) {
               bossActor.state = 5;

               for (int var5 = 0; var5 < 3; var5++) {
                  Game.removeActorPermanently(spawnedType58Actors[var5]);
               }

               spawnedType58Actors = null;
            }
      }
   }

   private static void spawnType58Actors() {
      spawnedType58Actors = new Actor[3];

      for (int var0 = 0; var0 < 3; var0++) {
         short[] var1;
         (var1 = new short[2])[0] = 18;
         var1[1] = (short)var0;
         int var2 = ae[var0 * 3];
         Actor var3;
         (var3 = createDynamicActor(58, 30, var2 >> 8, -10, var1)).tileCollisionFlags = 4;
         var3.activate();
         var3.drawFlags |= 1073741824;
         spawnedType58Actors[var0] = var3;
      }
   }

   private void P() {
      switch (this.state) {
         case 1:
            this.state = 2;
            return;
         case 2:
            if (bossActor.state == 25) {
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
               player.onActorInteraction(this, 0);
            }

            if (this.stateFrameCounter++ > 15) {
               this.state = 32;
               return;
            }

            if (Game.activeCameraRegionActor == null) {
               return;
            }

            if (!actorOverlapsRect(this, Game.activeCameraRegionActor.bbox)) {
               this.state = 32;
               return;
            }
            break;
         case 32:
            this.state = 64;
            super.drawFlags |= 8388608;
            this.velX = 0;
            this.velY = 0;
            this.stateFrameCounter = 0;
            Game.removeActorPermanently(this);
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
              this.xFixed = bossActor.xFixed;
              return;
          case 3:
              switch(bossActor.state) {
                  case 23:
                      this.xFixed = this.xFixed + this.velX;
                      if (this.xFixed < bossActor.xFixed - 12800) {
                          this.velX = 1280;
                      } else if (this.xFixed > bossActor.xFixed + 12800) {
                          this.velX += -1280;
                      } else {
                          this.velX = (bossActor.xFixed - this.xFixed) * 1280 / 12800;
                      }
                  case 24:
                      break;
                  case 25:
                      if (bossActor.params[25] == 0) {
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
                          int var1 = bossActor.params[1] > 3 ? 15 : 37;
                          if (movingActorsOverlap(this, player) && (this.getAnim() == var1 || this.getAnim() == 49)) {
                              bossActor.onActorInteraction(player, 0);
                              spawnAnimatedActor(1073741824, 7, 5, this.xFixed >> 8, (this.yFixed >> 8) + 4, this.layer + 1, 0);
                          }
                          if ((this.getAnim() == 19 || this.getAnim() == 39) && (this).animationCompleted) {
                              this.setAnim(var1, 0);
                              bossActor.setAnim(10, 0);
                              bossActor.state = 26;
                              bossActor.flags &= -386;
                              player.attachedActor = null;
                              this.velX = 2560;
                              this.velY = 0;
                              bossActor.velX = 0;
                              bossActor.velY = -2048;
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
              if (this.getAnim() == 57 && (this).animationCompleted) {
                  bossActor.state = 12;
              }
          }
   }

   public final void createBossAuxiliaryActor() {
      if (bossAuxiliaryActor != null) {
          return;
      }
      short[] var1;
      (var1 = new short[2])[0] = 15;
      var1[1] = -1;
      Actor var2;
      (var2 = createDynamicActor(60, 30, 0, 0, var1)).activate();
      var2.drawFlags |= 8388608;
      var2.drawFlags |= 1073741824;
      this.layer = 19;
      bossAuxiliaryActor = var2;
   }

   private static boolean isPlayerAboveSpeedThreshold() {
      if (player.isFollowingPath()) {
         if (player.pathSpeedFixed >= 5824) {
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
         || player.state == 10 && player.stateArg == 1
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
         if (player.state == 10 && player.stateArg == 1) {
            Player var5 = player;
            if ((player.drawFlags & 1) != 0 && this.xFixed < var5.xFixed || (var5.drawFlags & 1) == 0 && this.xFixed > var5.xFixed) {
               boolean var10000;
               label262: {
                  ((Actor)player).getWorldAFrameBounds(scratchInts);
                  this.writeWorldBoundsToScratch(4);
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
                  this.onActorInteraction(player, 2);
                  var10000 = true;
                  break label278;
               }
            }
         }

         boolean var18 = false;
      }

      if (!this.S() && movingActorsOverlap(this, player) && this.state != 16 && this.state != 32 && this.state != 256) {
         if ((isPlayerAboveSpeedThreshold() || player.getAnim() == 6 || player.getAnim() == 181 || player.getAnim() == 182 || ag()) && this.getAnim() != 72) {
            this.onActorInteraction(player, 0);
         } else if (player.getAnim() != 180) {
            player.onActorInteraction(this, 0);
         }
      }

      switch(this.state) {
          case 1024:
              this.state = 1;
              if (this.params[21] > 0) {
                  Game.stopPrimarySound(0);
                  Game.releasePrimarySound(0);
                  Game.playGameSound(0, 4, true);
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
              if (this.getClampedAFrame() < this.getAFrameCount() - 1) {
                  return;
              }
              if (var1) {
                  this.velX = -512;
                  this.setFacingFlipped(true);
              } else {
                  this.velX = 512;
                  this.setFacingFlipped(false);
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
              if (this.getClampedAFrame() < this.getAFrameCount() - 1) {
                  return;
              }
              this.setAnim(this.params[11], 134);
              this.state = 8;
              this.params[6] = this.xFixed;
              return;
          case 8:
              if (Math.abs(this.xFixed - this.params[6]) < 20480 && this.getAnim() != 72 || !this.animationCompleted && this.getAnim() == 72) {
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
              if (this.animationCompleted) {
                  Game.scoreCounter200++;
                  this.setAnim(this.params[13], 0);
                  this.state = 32;
                  return;
              }
              break;
          case 32:
              if (this.getClampedAFrame() == this.getAFrameCount() - 1) {
                  if (this.params[21] > 0) {
                      Game.stopPrimarySound(0);
                      Game.releasePrimarySound(0);
                      Game.ensureLevelMusic();
                  }
                  Game.removeActorPermanently(this);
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
              if (this.animationCompleted) {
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
              if (this.animationCompleted) {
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
              if (this.getAnim() == this.params[24] && this.getClampedAFrame() >= 10) {
                  var15 = true;
                  if (this.xFixed > player.xFixed) {
                      this.velX = 2048;
                  } else {
                      this.velX = -2048;
                  }
                  this.xFixed = this.xFixed + this.velX;
                  Game.startCameraShake(3, 2, 5);
              }
              this.flags |= 262144;
              if (this.animationCompleted) {
                  if ((this.params[21] > 0 || !var15) && this.params[18] >= 1) {
                      this.state = 1;
                      return;
                  }
                  this.params[18] = 0;
                  Game.scoreCounter200++;
                  this.setAnim(this.params[13], 0);
                  this.state = 32;
                  return;
              }
              break;
          case 2048:
              if (this.animationCompleted) {
                  this.state = 1;
              }
          }
   }

   private void updateCollectibleState() {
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
              this.updateBoundingBoxFromRect(0);
              if (this.params[2] == 1) {
                  this.xFixed = this.xFixed + this.velX;
                  this.yFixed = this.yFixed + this.velY;
                  this.velY = this.velY + this.params[4];
                  this.velX = this.velX - (this.velX >> 4);
                  this.tryAttachToPath();
                  this.sampleTileCollisions();
                  this.resolveTileCollisions();
                  if (this.params[3] < 8 * GameLib.frameDeltaMs) {
                      return;
                  }
                  if (this.params[3] >= player.params[22]) {
                      Game.removeActorPermanently(this);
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
                  this.onActorInteraction(player, 0);
                  return;
              }
              break;
          case 4:
              if (this.getClampedAFrame() == this.getAFrameCount() - 1) {
                  Game.removeActorPermanently(this);
                  return;
              }
              break;
          case 8:
              if (this.params[1] != 1) {
                  if (super.posY - this.velY < 55) {
                      Game.queueTimedId(this.params[0], 3000);
                      Game.removeActorPermanently(this);
                      return;
                  }
                  super.posX = super.posX - this.velX;
                  super.posY = super.posY - this.velY;
              }
          }
   }

   private static void spawnHudPickupAnimation(short var0) {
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
      var2.activate();
   }

   private void V() {
      switch(this.state) {
          case 1:
              this.setAnim(0, 0);
              this.updateBoundingBox();
              player.updateBoundingBox();
              if (this.bbox != null && player.bbox != null) {
                  if (isPlayerAboveSpeedThreshold()) {
                      if (movingActorsOverlap(this, player)) {
                          this.onActorInteraction(player, 0);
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
              if (this.getClampedAFrame() == this.getAFrameCount() - 1) {
                  Game.removeActorPermanently(this);
              }
          }
   }

   private void updateRegionActorTrigger(boolean var1) {
      Actor[] var2 = new Actor[3];
      Actor[] var3 = new Actor[3];

      for (int var4 = 0; var4 < 3; var4++) {
         var2[var4] = Game.findLevelActorById(this.params[var4 + 3]);
      }

      for (int var5 = 0; var5 < 3; var5++) {
         var3[var5] = Game.findLevelActorById(this.params[var5 + 6]);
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
                           Game.startLevelTask(this.params[var8 + 6]);
                        } else if (this.params[2] == 1) {
                           Game.stopLevelTask();
                        }
                        break;
                     }
                  } else if (var3[var8] != null) {
                     if (this.params[2] == 0) {
                        var3[var8].activate();
                     } else {
                        var3[var8].deactivate();
                     }
                  }
               }
               break;
            case 2:
               Game.removeActorPermanently(this);
               Game.saveCheckpointState();
               return;
            case 3:
               Game.onLevelCompleted();
         }

         if (this.params[2] != 1 && this.params[2] != 0 || var1) {
            Game.removeActorPermanently(this);
         }
      }
   }

   private void updateActorStateTrigger() {
      Actor[] var1 = new Actor[3];
      Actor[] var2 = new Actor[3];

      for (int var3 = 0; var3 < 3; var3++) {
         var1[var3] = Game.findLevelActorById(this.params[var3 + 1]);
      }

      boolean var4 = false;
      boolean var5 = this.params[0] < 10;
      boolean var6 = this.params[0] % 10 <= 2;
      int var7 = this.params[0] % 10;

      for (int var8 = 0; var8 < 3; var8++) {
         if (var7 != 0 && var7 != 3) {
            if (var7 != 4 && var7 != 1) {
               if ((var7 == 5 || var7 == 2) && this.params[var8 + 1] >= 0) {
                  if (var1[var8] == null || var1[var8].isActivated()) {
                     var4 = false;
                     break;
                  }

                  var4 = true;
               }
            } else if (this.params[var8 + 1] >= 0) {
               if (var1[var8] == null || !var1[var8].isActivated()) {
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
               var2[var9] = Game.findLevelActorById(this.params[var9 + 4]);
               if (var2[var9] != null) {
                  if (var5) {
                     var2[var9].activate();
                  } else {
                     var2[var9].deactivate();
                  }
               }
            }
         } else {
            for (int var10 = 0; var10 < 3; var10++) {
               if (this.params[var10 + 4] >= 0) {
                  if (var5) {
                     Game.startLevelTask(this.params[var10 + 4]);
                     return;
                  }

                  Game.stopLevelTask();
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

   public final void resetCameraBounds() {
      int var1;
      if (((var1 = this.params[2]) & 1) != 0) {
         Game.cameraMinX = 0;
      }

      if ((var1 & 4) != 0) {
         Game.cameraMaxX = (Game.mapWidthTiles << 4) - Game.viewWidth;
      }

      if ((var1 & 2) != 0) {
         Game.cameraMinY = 0;
      }

      if ((var1 & 8) != 0) {
         Game.cameraMaxY = (Game.layerHeightTiles << 4) - Game.viewHeight;
      }
   }

   public final void enforceHorizontalCameraBounds(Actor var1) {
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

   private void updateCameraBoundsTrigger() {
      if (this.state == 0) {
         if (this.containsPlayer()) {
            this.state = 1;
            if (Game.activeCameraRegionActor != this) {
               Game.clearActiveCameraRegion();
            }

            Game.activeCameraRegionActor = this;
            Actor var1;
            int var2;
            if (((var2 = (var1 = this).params[2]) & 1) != 0) {
               Game.cameraMinX = var1.xFixed >> 8;
            }

            if ((var2 & 4) != 0) {
               Game.cameraMaxX = (var1.xFixed >> 8) + var1.params[0] - Game.viewWidth;
            }

            if ((var2 & 2) != 0) {
               Game.cameraMinY = var1.yFixed >> 8;
            }

            if ((var2 & 8) != 0) {
               Game.cameraMaxY = (var1.yFixed >> 8) + var1.params[1] - Game.viewHeight;
            }

            return;
         }
      } else if (this.state == 1 && !this.containsPlayer()) {
         if (Game.activeCameraRegionActor == this) {
            Game.clearActiveCameraRegion();
         }

         this.resetCameraBounds();
         this.state = 0;
         return;
      }
   }

   private void setAnimationFromParams() {
      this.setAnim(this.params[1], 0);
   }

   private void updateParallaxPosition() {
      this.setAnimationFromParams();
      if (Game.cameraX * Game.mapHeightTiles / Game.mapWidthTiles > (Game.mapHeightTiles << 4) - Game.viewWidth) {
         this.xFixed = this.params[2] - ((Game.mapHeightTiles << 4) - Game.viewWidth) + Game.cameraX << 8;
         this.yFixed = this.params[3] - 0 / Game.layerHeightTiles + Game.cameraY << 8;
         return;
      } else {
         this.xFixed = this.params[2] - Game.cameraX * Game.mapHeightTiles / Game.mapWidthTiles + Game.cameraX << 8;
         this.yFixed = this.params[3] - 0 / Game.layerHeightTiles + Game.cameraY << 8;
      }
   }

   public static Actor spawnAnimatedActor(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      Actor var7;
      (var7 = createDynamicActor(var0, var1, var3, var4, null)).layer = (byte)var5;
      var7.drawFlags |= -1073741824 | var6;
      var7.setAnim(var2, 128);
      return var7;
   }

   public final void applyParamDisplacement() {
       if (this.params != null && (this.params[0] != 0 || this.params[1] != 0)) {
           this.xFixed += this.params[0];
           this.yFixed += this.params[1];
           this.updateBoundingBox();
       }
   }

   private void updateProximityAnimation() {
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
            if ((this).animationCompleted) {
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

   private void updateSwingingActor() {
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

      if (this.state == 0 && player.attachedActor != this && player.state != 7 && Player.hasAbilityFlag(2) && player.state != 20) {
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
               ((Actor)var2).writeWorldBoundsToScratch(0);
               if ((super.drawFlags & 1) != 0) {
                  scratchInts[0] = var2.xFixed - 4096;
                  scratchInts[2] = var2.xFixed;
               } else {
                  scratchInts[0] = var2.xFixed;
                  scratchInts[2] = var2.xFixed + 4096;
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
               if (!rectsOverlap(scratchInts, this.bbox)) {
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
            player.attachedActor = this;
            this.state = 1;
            this.positionActorAtAngle(player);
            player.state = 7;
            player.setAnim(81, 0);
            this.updateAttachedPlayerFrame();
            return;
         }
      } else {
         if (this.state == 1) {
            if (this.params[7] < this.params[3] - 1) {
               this.params[7]++;
            }

            this.positionActorAtAngle(player);
            this.updateAttachedPlayerFrame();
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

   final void updateAttachedPlayerFrame() {
      int var1 = player.sprite.getAFrameCount(81);
      int var3 = this.params[6] / 2275 + var1 / 2;
      if (this.params[9] == 0) {
         player.setFacingFlipped(false);
      } else {
         player.setFacingFlipped(true);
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

   public final void positionActorAtAngle(Actor var1) {
      if (Game.isDebugFlagSet(0)) {
          return;
      }
      int var2 = this.params[7] * 2304;
      int var3 = this.params[6] >> 8;
      int var4 = var2 * GameLib.cos(var3) >> 8;
      int var5 = var2 * GameLib.sin(var3) >> 8;
      var1.xFixed = this.xFixed + var4;
      var1.yFixed = this.yFixed + var5;
   }

   private void updateMovingPlatform() {
      if ((this).animationCompleted) {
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
            } else if (player.attachedActor == this) {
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
            if ((this).animationCompleted || this.xFixed < Game.updateRect[0] + 16640 || this.xFixed > Game.updateRect[2] - 16640) {
               if (player.attachedActor == this) {
                  player.attachedActor = null;
               }

               spawnAnimatedActor(49, 21, 0, this.xFixed >> 8, this.yFixed >> 8, 30, 0);
               Game.removeActorPermanently(this);
            }
      }

      if (player.attachedActor == this) {
         player.xFixed = player.xFixed + this.velX;
         player.yFixed = player.yFixed + this.velY;
         player.updateBoundingBox();
      }
   }

   private void ad() {
      switch (this.state) {
         case 1:
            this.setAnim(1, 6);
            this.state = 2;
            return;
         case 2:
            if (movingActorsOverlap(player, this) || player.attachedActor == this) {
               this.state = 4;
               player.attachedActor = this;
               player.state = 3;
               Player.blockInputKeys(293872, -1);
               player.velX = 0;
               player.velY = 0;
               player.xFixed = this.xFixed;
               player.yFixed = this.yFixed + 4608;
               player.setAnim(160, 6);
               return;
            }
            break;
         case 4:
            if (bossActor == null) {
               this.yFixed -= 2048;
               player.yFixed -= 2048;
            }

            this.params[3]++;
            player.params[20] = 20000;
            if (this.params[3] / 2 >= this.params[0] || Game.isKeyMaskActive(1038, true)) {
               this.setAnim(2, 0);
               this.state = 8;
               Player.clearInputBlock();
               player.attachedActor = null;
               return;
            }
            break;
         case 8:
            if (this.getClampedAFrame() == this.getAFrameCount() - 1) {
               super.drawFlags |= 8388608;
            }

            if (this.stateFrameCounter++ > 20) {
               super.drawFlags &= -8388609;
               this.stateFrameCounter = 0;
               this.setAnim(0, 0);
               this.state = 16;
               this.xFixed = this.params[1];
               this.yFixed = this.params[2];
               return;
            }
            break;
         case 16:
            if (this.getClampedAFrame() == this.getAFrameCount() - 1) {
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
         this.attachedActor = var1;
      }

      player.setPlayerState(5, 0);
      player.setAnim(175, 0);
      this.velX = this.velY = 0;
      this.xFixed = var1.xFixed;
      this.yFixed = var1.yFixed;
      player.yFixed += -7168;
      player.xFixed = player.xFixed + (((super.drawFlags & 1) == 0 ? 1 : -1) * 10 << 8);
      this.setAnim(10, 0);
      player.params[23] = this.params[3];
   }

   private void updatePlayerLinkActor(Actor var1) {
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
               this.adjustFacingRelativeVelocityX(4096, false, true, 2139062143);
               return;
            } else {
               if (this.velX == 0) {
                  this.adjustVerticalVelocityMagnitude(-4096, true, 2139062143);
                  return;
               }

               int var3 = 4096 * GameLib.sin(this.params[3]) >> 8;
               int var4 = 4096 * GameLib.cos(this.params[3]) >> 8;
               this.adjustFacingRelativeVelocityX(Math.abs(var3), false, true, 2139062143);
               this.adjustVerticalVelocityMagnitude(-Math.abs(var4), true, 2139062143);
               return;
            }
         case 2:
            if (var1 != null && (var1.flags & 8192) != 0) {
               this.d(var1);
               return;
            } else {
               if (this.moveTowardPosition(player.xFixed, player.yFixed, this.velX)) {
                  this.state = 0;
                  super.drawFlags |= 8388608;
                  return;
               }

               this.adjustFacingRelativeVelocityX(4096, true, true, 2139062143);
               return;
            }
         case 3:
            this.setAnim(10, 0);
            this.velX = this.velY = 0;
            if (player.moveTowardPosition(this.xFixed, this.yFixed, player.velX)) {
               this.state = 0;
               super.drawFlags |= 8388608;
               player.setAnim(176, 128);
               return;
            }

            player.adjustFacingRelativeVelocityX(896, true, true, 3360);
            return;
         case 4:
            this.setAnim(10, 0);
            this.velX = this.velY = 0;
            if (player.moveTowardPosition(this.xFixed, this.yFixed, player.velX)) {
               if (approxDistance(player.xFixed - this.xFixed, player.yFixed - this.yFixed) <= 13516) {
                  this.attachedActor.params[7] = 0;
                  player.attachedActor = this.attachedActor;
                  this.attachedActor.state = 1;
                  this.attachedActor.positionActorAtAngle(player);
                  this.attachedActor.params[9] = (player.drawFlags & 1) == 0 ? 0 : 1;
                  this.attachedActor.params[6] = ((player.drawFlags & 1) == 0 ? -1 : 1) * (Math.abs(this.params[3]) % GameLib.ANGLE_90);
                  this.attachedActor.params[6] = this.attachedActor.params[6] << 8;
                  player.state = 7;
                  player.setAnim(81, 0);
                  this.attachedActor.updateAttachedPlayerFrame();
                  this.state = 0;
                  super.drawFlags |= 8388608;
                  this.attachedActor = null;
                  return;
               }
            } else {
               player.adjustFacingRelativeVelocityX(896, true, true, 3360);
            }
      }
   }

   static int getLinkAngleIndex(int var0) {
      int var1 = Math.abs(var0);
      if (var0 > GameLib.ANGLE_90) {
         var1 = GameLib.ANGLE_180 - var1;
      }

      int var2;
      return (var2 = var1 * 12 / GameLib.ANGLE_90) / 2 + var2 % 2;
   }

   private void updateEncounterZone() {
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

                  if (!var4.isActivated()) {
                     if (var4.params[21] > 0 && this.params[15] == 0) {
                        this.params[15] = 1;
                        return;
                     }

                     encounterTargetActor = var4;
                     this.xFixed = encounterTargetActor.xFixed;
                     this.yFixed = encounterTargetActor.yFixed - 5120;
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
            if (this.getClampedAFrame() == this.getAFrameCount() - 1) {
               this.setAnim(1, 0);
               encounterTargetActor.activate();
               boolean var5 = (encounterTargetActor.drawFlags & 1) == 0;
               if (player.xFixed - encounterTargetActor.xFixed < 0 && var5 || player.xFixed - encounterTargetActor.xFixed > 0 && !var5) {
                  encounterTargetActor.setAnim(encounterTargetActor.params[9], 0);
                  encounterTargetActor.state = 2;
               }

               this.state = 2;
               return;
            }
            break;
         case 2:
            if (this.getClampedAFrame() == this.getAFrameCount() - 1) {
               this.state = 0;
               return;
            }
            break;
         case 3:
            this.params[13] = this.params[13] - 8;
            if (this.params[13] <= 0 || this.params[15] != 1) {
               Game.removeActorPermanently(this);
               encounterTargetActor = null;
               encounterZoneActor = null;
            }
      }
   }

   private void updateRegionHazard() {
      switch (this.state) {
         case 0:
            if (movingActorsOverlap(player, this)) {
               player.onActorInteraction(this, 0);
            }
            break;
         case 1:
         case 2:
            if (movingActorsOverlap(player, this)) {
               player.setAnim(80, 128);
               player.setPlayerState(20, 0);
               player.attachedActor = null;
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
            if ((this).animationCompleted) {
               this.setAnim(3, 6);
               this.state = 2;
               super.drawFlags |= Integer.MIN_VALUE;
               return;
            }
            break;
         case 2:
            if (pointInRect(this.xFixed, this.yFixed, Game.nearRect)) {
               Game.startCameraShake(1, 1, 3);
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

            this.tryAttachToPath();
            if (this.pathIndex >= 0 && this.pathSegmentIndex >= 0) {
               short var2 = this.pathSegmentIndex;
               short var3 = this.pathIndex;
               int var5 = getSegmentOrientationCode(var3, var2);
               boolean var6 = (super.drawFlags & 1) == 0;
               boolean var10001;
               switch (var5) {
                  case 1:
                  case 3:
                     if (!this.pathForward) {
                        var10001 = !var6;
                        break;
                     }
                  default:
                     var10001 = var6;
                     break;
                  case 2:
                  case 4:
                     var10001 = this.pathForward ? !var6 : var6;
               }

               this.pathForward = var10001;
            }

            this.setFacingFlipped(!this.pathForward);
            this.advanceAlongPath(this.pathSpeedFixed, 0);
            if (this.pathIndex == -1) {
               this.xFixed = this.xFixed + this.velX;
               this.yFixed = this.yFixed + this.velY;
            }

            this.sampleTileCollisions();
            this.resolveTileCollisions();
      }
   }

   void onActorInteraction(Actor var1, int var2) {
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
                          player.params[13] = player.params[13] + Player.scatteredRingRecoveryCount;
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
                      spawnHudPickupAnimation((short) 5);
                      player.params[15] = player.params[15] + 30;
                      if (player.params[15] > 100) {
                          player.params[15] = 100;
                      }
                      break;
                  case 4:
                      var3.setAnim(1, 0);
                      spawnHudPickupAnimation((short) 2);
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
                      spawnHudPickupAnimation((short) 12);
                      player.params[25] = 200;
                      Game.stopPrimarySound(0);
                      Game.releasePrimarySound(0);
                      Game.playGameSound(0, -1, false);
                      break;
                  case 16:
                      var3.setAnim(7, 0);
                      spawnHudPickupAnimation((short) 16);
                      player.params[24] = 1;
                      Game.playGameSound(1, -1, false);
                      break;
                  case 32:
                      var3.setAnim(14, 0);
                      spawnHudPickupAnimation((short) 15);
                      Game.stopPrimarySound(0);
                      Game.releasePrimarySound(0);
                      Game.playGameSound(0, -1, false);
                      player.params[14]++;
                      if (player.params[14] > 99) {
                          player.params[14] = 99;
                      }
                  }
              var3.state = 4;
              if (this.params[1] != 1) {
                  Game.scoreCounter300++;
                  return;
              }
              return;
          case 65542:
              if (this.state != 16 && this.state != 32 && this.state != 256 && this.getAnim() != 72) {
                  if ((var2 != 0 || ag() || this.params[21] > 0) && var2 != 4) {
                      if (var2 != 1 && !ag() && this.params[8] != 33) {
                          if (var2 == 2) {
                              this.setFacingFlipped((player.drawFlags & 1) == 0);
                              if ((this.tileCollisionFlags & 128) != 0 && this.params[18] >= 1) {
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
                                  ((Actor) player).writeWorldBoundsToScratch(0);
                              }
                              if (rectsOverlapScratch(scratchInts, 0, scratchInts, 4)) {
                                  boolean var4 = false;
                                  int var5 = (this.yFixed + this.bbox[1] - 256) / 4096;
                                  if ((player.drawFlags & 1) != 0) {
                                      if (this.xFixed > scratchInts[0] + 256) {
                                          do {
                                              this.xFixed -= 1536;
                                          } while (Game.getCollisionTileCode((this.xFixed + this.bbox[0]) / 4096, var5) != 1 && this.xFixed >= scratchInts[0] + 256);
                                          this.xFixed += 1536;
                                      }
                                  } else if (this.xFixed < scratchInts[2] - 256) {
                                      do {
                                          this.xFixed += 1536;
                                      } while (Game.getCollisionTileCode((this.xFixed + this.bbox[2]) / 4096, var5) != 1 && this.xFixed <= scratchInts[2] - 256);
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
                              Game.startCameraShake(3, 3, 7);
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
                      if ((player.stateArg & 2048) != 0) {
                          player.stateArg &= -2049;
                          player.velX = (-player.params[11] + player.xFixed) / 2;
                          player.velY = -player.params[12] + player.yFixed;
                      }
                      if (player.velY > 0) {
                          player.velY = -player.velY;
                      }
                  }
                  this.spawnContactEffect(var2);
                  Game.playGameSound(1, -1, false);
                  return;
              }
              return;
          case 65545:
              this.velY = 3840;
              this.velX = var1.velX;
              this.params[4] = 1;
              this.state = 2;
              Game.scoreCounter200++;
              Game.playGameSound(1, -1, false);
              return;
          case 65538:
              if (var2 != 1 && var2 != 0) {
                  Game.startCameraShake(3, 3, 7);
                  Game.m(300);
              } else {
                  this.setAnim(this.params[1] + 1, 128);
                  Game.startCameraShake(3, 3, 7);
                  Game.m(300);
                  this.flags &= -262145;
              }
              this.spawnContactEffect(var2);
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
                      } else if (player.xFixed + player.bbox[0] < bossAuxiliaryActor.xFixed + bossAuxiliaryActor.bbox[0] || player.xFixed + player.bbox[2] > bossAuxiliaryActor.xFixed + bossAuxiliaryActor.bbox[2]) {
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
              bossAuxiliaryActor.setAnim(var8, 128);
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

      this.spawnContactEffect(var2);
   }

   private void spawnContactEffect(int var1) {
      int var2 = this.yFixed;
      if (this.type == 47) {
         var2 = var2 + 33280;
      }

      if (var1 == 1) {
         spawnAnimatedActor(1073741824, 7, 5, this.xFixed >> 8, var2 >> 8, playerLinkActor.layer, playerLinkActor.drawFlags);
         return;
      } else if (ag()) {
         spawnAnimatedActor(1073741824, 7, 6, this.xFixed >> 8, var2 >> 8, this.layer + 1, super.drawFlags);
         return;
      } else if (this.type == 65539) {
         spawnAnimatedActor(1073741824, 7, 7, this.xFixed >> 8, var2 >> 8, this.layer + 1, super.drawFlags);
         return;
      } else {
         spawnAnimatedActor(1073741824, 7, 5, this.xFixed >> 8, var2 >> 8, this.layer + 1, super.drawFlags);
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

   private void updateRingRewardPickup() {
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
            if ((this).animationCompleted) {
               Game.playGameSound(1, -1, false);
               suppressRingSpawnSoundFlag = 1;
               player.scatterRingsOrUseProtection(this.xFixed, this.yFixed, 10);
               this.state = 2;
               return;
            }
            break;
         case 2:
            Game.removeActorPermanently(this);
      }
   }

   private void updateCheckpointTrigger() {
      switch (this.state) {
         case 0:
            this.setAnim(this.params[1], 0);
            if (movingActorsOverlap(this, player)) {
               this.setAnim(this.params[1] + 1, 128);
               this.state = 1;
               Game.saveCheckpointState();
               return;
            }
            break;
         case 1:
            if ((this).animationCompleted) {
               this.setAnim(this.params[1] + 2, 128);
               this.state = 2;
               Game.levelActorParams[this.dynamicSlot][8] = (short)(this.params[1] + 2);
               updatedDynamicSlot = this.dynamicSlot;
               return;
            }
            break;
         case 2:
            this.setAnim(2, 0);
      }
   }

   private void updateCrushingPlatform() {
      this.updateBoundingBox();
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

      if (player.attachedActor == this) {
         player.xFixed += var2;
         player.yFixed += var3;
         player.updateBoundingBox();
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
            Game.playGameSound(1, -1, false);
            player.setPlayerState(20, 0);
            player.attachedActor = null;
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
            Game.playGameSound(1, -1, false);
            player.setPlayerState(20, 0);
            player.attachedActor = null;
         }
      }
   }

   static void positionBossAtMarker(int var0) {
      bossActor.xFixed = Game.taskActors[var0].xFixed;
      bossActor.yFixed = Game.taskActors[var0].yFixed;
      bossActor.state = 13;
      bossActor.params[10] = 1;
   }

   private void ak() {
      switch (this.state) {
         case 0:
            this.setAnim(1, 0);
            this.state = 1;
            return;
         case 1:
            if ((this).animationCompleted) {
               if (Game.sprites[4] != null) {
                  short[] var2;
                  (var2 = new short[1])[0] = (short)(this.yFixed >> 8);
                  createDynamicActor(64, 4, this.xFixed >> 8, Game.updateRect[1] >> 8, var2).activate();
               }

               this.params[0]--;
               if (this.params[0] > 0) {
                  this.xFixed = player.xFixed;
                  this.yFixed = player.yFixed;
                  this.state = 0;
                  return;
               } else {
                  Game.removeActorPermanently(this);
               }
            }
      }
   }

   private void updateFallingActor() {
      switch (this.state) {
         case 0:
            this.setAnim(99, 14);
            this.state = 1;
            return;
         case 1:
            this.yFixed += 6144;
            if (movingActorsOverlap(this, player) || this.yFixed >= this.params[0] << 8) {
               spawnAnimatedActor(49, 21, 0, this.xFixed >> 8, this.yFixed >> 8, 30, 0);
               Game.removeActorPermanently(this);
            }
      }
   }

   private void am() {
      if (movingActorsOverlap(this, player)) {
         player.onActorInteraction(this, 0);
      }

      this.sampleTileCollisions();
      switch(this.state) {
          case 3:
              this.xFixed = this.xFixed + this.velX;
              if (!pointInRect(this.xFixed, this.yFixed, Game.updateRect) || this.resolveTileCollisions()) {
                  this.state = 4;
                  return;
              }
              break;
          case 0:
              if ((this).animationCompleted) {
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
              if (this.resolveTileCollisions()) {
                  this.setAnim(10, 0);
                  this.state = 2;
                  return;
              }
              break;
          case 2:
              if ((this).animationCompleted) {
                  this.state = 4;
                  return;
              }
              break;
          case 5:
              return;
          case 4:
              Game.removeActorPermanently(this);
              break;
          }
   }

   static {
      int[] var10000 = new int[]{1, 2, 1, 2, 1, 1, 2, 2};
   }
}
