final class Player extends Actor {
   private int previousState;
   private int previousStateArg;
   private int maxMoveSpeedFixed;
   private static int ak;
   static int abilityFlags;
   static int excludedPathSegmentKey = -1;
   static int disabledKeyMask;
   static int disabledKeyFramesRemaining;
   private static Actor aimTarget;
   private static Actor pendingInteractionActor;
   public static int allocateCollisionResultsForNextActor = 0;
   public static int scatteredRingRecoveryCount = 0;
   private static int lastComboPressFrame;
   private static boolean comboPressWithinWindow;

   static boolean hasAbilityFlag(int var0) {
      if ((abilityFlags & var0) != 0) {
          return true;
      } else {
          return false;
      }
   }

   static void resetPlayerStatics() {
      excludedPathSegmentKey = -1;
      disabledKeyMask = 0;
      aimTarget = null;
      abilityFlags = 0;
   }

   final void initPlayer(int var1, int var2, int var3, boolean var4, int var5) {
      super.bbox = new int[4];
      super.state = 0;
      super.stateArg = 0;
      super.drawFlags &= -536870913;
      super.drawFlags &= -8388609;
      super.drawFlags |= 33554432;
      if (var4) {
         super.drawFlags |= 1;
      } else {
         super.drawFlags &= -2;
      }

      super.drawFlags |= -1073741824;
      super.flags |= 1050624;
      super.tileCollisionFlags |= 4;
      super.tileCollisionFlags &= -9;
      super.xFixed = var2 << 8;
      super.yFixed = var3 << 8;
      super.layer = 20;
      super.type = var1;
      super.params = new int[31];
      super.params[14] = 3;
      super.params[13] = 0;
      if (var5 == 0) {
         super.params[15] = 30;
      } else {
         super.params[15] = 60;
      }

      super.params[16] = 0;
      super.params[20] = 20000;
      super.params[21] = 7680;
      super.params[22] = 5000;
      if (Actor.collisionProbeActor == null) {
         Actor.collisionProbeActor = new Actor();
      }

      Game.addLevelActor(this);
      this.activate();
      if (var5 == 0) {
         abilityFlags = 10;
      } else {
         abilityFlags = 5;
      }

      super.tileCollisionResults = new byte[3][8];
   }

   public final boolean isFollowingPath() {
      if (super.state == 1 || super.state == 2) {
          return true;
      } else {
          return false;
      }
   }

   private boolean isOnSegmentFlag512() {
      if (super.pathIndex < 0) {
          return false;
      } else {
          if (this.isFollowingPath() && (Actor.getSegmentFlags(super.pathIndex, super.pathSegmentIndex) & 512) != 0) {
              return true;
          } else {
              return false;
          }
      }
   }

   final boolean hasCurrentSegmentFlag256() {
      if ((Actor.getSegmentFlags(super.pathIndex, super.pathSegmentIndex) & 256) != 0) {
          return true;
      } else {
          return false;
      }
   }

   final boolean hasNextSegmentFlag256() {
       int var1 = super.pathSegmentIndex;
       if (super.pathForward) {
           var1++;
       } else {
           var1--;
       }
       if (!(var1 >= 0 && var1 < Actor.getPathSegmentCount(super.pathIndex))) {
           return false;
       } else {
           if ((Actor.getSegmentFlags(super.pathIndex, var1) & 256) != 0) {
               return true;
           } else {
               return false;
           }
       }
   }

   private boolean isOnPathFlag2048() {
      if (this.isFollowingPath() && (Actor.getPathFlags(super.pathIndex) & 2048) != 0) {
          return true;
      } else {
          return false;
      }
   }

   public final void advanceAlongPath() {
      int var1 = (super.pathIndex << 16) + super.pathSegmentIndex;
      this.advanceAlongPath(super.pathSpeedFixed, 0);
      if (var1 == (super.pathIndex << 16) + super.pathSegmentIndex) {
         this.setAnim(this.selectPathAnimation(this.getAnim()), 14);
         super.drawFlags = Actor.scratchInts[0];
      }
   }

   final void updateActor() {
      this.handleActorCollisions();
      if (super.params[17] > 0) {
         super.params[17]--;
      }

      if (super.params[25] > 0) {
         super.params[25]--;
      }

      if (super.params[30] > 0) {
         super.params[30]--;
      }

      super.params[0] = super.velX;
      super.params[1] = super.velY;
      super.params[11] = super.xFixed;
      super.params[12] = super.yFixed;
      super.pathXFixed = super.xFixed;
      super.pathYFixed = super.yFixed;
      aimTarget = null;
      if (Game.isDebugFlagSet(0)) {
         if (Game.isKeyMaskActive(4112, true)) {
            super.xFixed -= 4096;
         }

         if (Game.isKeyMaskActive(8256, true)) {
            super.xFixed += 4096;
         }

         if (Game.isKeyMaskActive(1028, true)) {
            super.yFixed -= 4096;
         }

         if (Game.isKeyMaskActive(2304, true)) {
            super.yFixed += 4096;
         }

         this.updateBoundingBox();
         super.state = 0;
         return;
      } else if (super.params[10] == 1) {
         super.xFixed = super.params[11];
         super.yFixed = super.params[12];
         return;
      } else {
         super.layer = 20;
         if ((ak & 1) != 0) {
            if (Game.isKeyMaskActive(8, true) && (super.drawFlags & 1) == 0 || Game.isKeyMaskActive(2, true) && (super.drawFlags & 1) != 0) {
               if ((super.drawFlags & 1) == 0) {
                  Game.keysPressed |= 8192;
               } else {
                  Game.keysPressed |= 4096;
               }
            } else {
               ak &= -2;
               Game.keysPressed &= -4097;
            }
         }

         if (super.state == 20) {
            super.drawFlags &= -33554433;
            super.params[25] = 0;
            super.params[24] = 0;
            if (this.hasAnimationCompleted()) {
               if (super.params[14] > 0) {
                  int var1 = super.params[14];
                  if (Game.hasStageFlag512(Game.levelIndex)) {
                     Game.restartLevelState(0);
                  } else {
                     Game.restartLevelState(1);
                  }

                  Actor.player.params[14] = --var1;
               } else {
                  Game.onLevelFailed();
               }
            }
         } else if (!this.checkLethalTileContact()) {
            label1019:
            switch (super.state) {
               case 0:
                  this.handleGroundControls();
                  break;
               case 1:
                  this.handlePathControls();
                  break;
               case 2:
                  this.handlePathControls();
                  break;
               case 3:
                  Player var2;
                  if ((var2 = this).attachedActor != null && var2.attachedActor.overlapsActorWithVerticalAdjustment(var2, false)) {
                     var2.handleGroundControls();
                     int var3;
                     if ((var3 = var2.getAnim()) == 180) {
                        var2.velY = var2.velX = 0;
                        if (var2.hasAnimationCompleted()) {
                           var2.setAnim(181, 0);
                        }
                     } else if (var3 == 181) {
                        var2.setAnim(182, 128);
                        Game.startCameraShake(3, 3, 7);
                     } else if (var3 == 173) {
                        var2.setAnim(9, 46);
                     }
                  } else {
                     var2.attachedActor = null;
                     var2.setPlayerState(16, 0);
                  }break;

               case 4:
               case 6:
               case 8:
               case 9:
               case 12:
               case 13:
               case 14:
               case 15:
               case 17:
               case 18:
               default:
                  break;
               case 5:
                  Player var30;
                  switch ((var30 = this).getAnim()) {
                     case 176:
                        if (var30.hasAnimationCompleted()) {
                           var30.setPlayerState(16, 16);
                           var30.setAnim(173, 0);
                           int var31 = 1792 * GameLib.sin(var30.params[23]) >> 8;
                           var30.velX = Math.max(Math.abs(var31), 512);
                           if ((var30.drawFlags & 1) != 0) {
                              var30.velX = -var30.velX;
                           }

                           var30.velY = -1792;
                        }
                        break label1019;
                     case 248:
                        if (var30.hasAnimationCompleted()) {
                           if (pendingInteractionActor.type == 42) {
                              var30.attachedActor = pendingInteractionActor;
                              var30.attachedActor.params[7] = 0;
                              var30.attachedActor.state = 1;
                              var30.attachedActor.positionActorAtAngle(var30);
                              var30.attachedActor.params[9] = (var30.drawFlags & 1) == 0 ? 0 : 1;
                              var30.attachedActor.params[6] = ((var30.drawFlags & 1) == 0 ? -1 : 1)
                                 * (
                                    GameLib.ANGLE_90
                                       - GameLib.atan2(
                                             Math.abs(var30.xFixed - pendingInteractionActor.xFixed), Math.abs(pendingInteractionActor.yFixed - var30.yFixed)
                                          )
                                          % GameLib.ANGLE_90
                                 );
                              var30.attachedActor.params[6] = var30.attachedActor.params[6] << 8;
                              var30.state = 7;
                              var30.setAnim(81, 0);
                              var30.attachedActor.updateAttachedPlayerFrame();
                           } else {
                              var30.xFixed = pendingInteractionActor.xFixed;
                              var30.yFixed = pendingInteractionActor.yFixed;
                              var30.velX = 896;
                              var30.params[23] = GameLib.ANGLE_90 / 2;
                              Actor.player.setPlayerState(5, 0);
                              Actor.player.setAnim(176, 128);
                           }

                           pendingInteractionActor = null;
                        }
                     default:
                        break label1019;
                  }
               case 7:
                  Player var23 = this;
                  boolean var24 = Game.isKeyMaskActive(1028, false);
                  boolean var25 = Game.isKeyMaskActive(2, false);
                  boolean var26 = Game.isKeyMaskActive(8, false);
                  if (var23.attachedActor != null) {
                     var23.attachedActor.positionActorAtAngle(var23);
                  }

                  if (var24 || var25 || var26) {
                     var23.setPlayerState(16, 1537);
                     var23.params[4] = 0;
                     var23.velY -= 5600;
                     if (var25) {
                        var23.velX -= 672;
                        var23.drawFlags |= 1;
                     }

                     if (var26) {
                        var23.velX += 672;
                        var23.drawFlags &= -2;
                     }

                     var23.params[5] = var24 ? 1028 : (var25 ? 2 : 8);
                     int var27 = Actor.player.sprite.getAFrameCount(81);
                     int var28 = var23.attachedActor.params[6] / 2275;
                     int var29 = var27 / 2 - 1;
                     if (Math.abs(var28) >= var29) {
                        var23.drawFlags &= -2;
                        var23.velX = 1792;
                        var23.velY = -5600;
                        if (var28 < 0) {
                           var23.drawFlags |= 1;
                           var23.velX = -var23.velX;
                        }
                     }

                     if (hasAbilityFlag(4)) {
                        var23.setAnim(173, 46);
                     } else {
                        var23.setAnim(6, 46);
                     }

                     var23.attachedActor.state = 2;
                     var23.attachedActor = null;
                  }
                  break;
               case 10:
                  this.updateComboAnimation(false);
                  break;
               case 11:
                  Player var32;
                  switch ((var32 = this).getAnim()) {
                     case 233:
                        if (var32.velX != 0) {
                           var32.xFixed = var32.xFixed + var32.velX;
                           var32.xFixed = var32.xFixed - var32.velX;
                           int var33 = pendingInteractionActor.xFixed;
                           int var34;
                           if (var32.velX > 0) {
                              var34 = var33 + pendingInteractionActor.bbox[0];
                           } else {
                              var34 = var33 + pendingInteractionActor.bbox[2];
                           }

                           if (var32.moveTowardPosition(var34, pendingInteractionActor.yFixed, 5120)) {
                              var32.xFixed = var34;
                              if (var32.velX > 0) {
                                 var32.xFixed = var32.xFixed - var32.bbox[2];
                              } else {
                                 var32.xFixed = var32.xFixed - var32.bbox[0];
                              }

                              pendingInteractionActor = null;
                              var32.velX = 0;
                           }
                        } else {
                           var32.setAnim(var32.stateArg, 128);
                           var32.setPlayerState(10, 1);
                        }
                     default:
                        break label1019;
                  }
               case 16:
                  Player var4;
                  int var5 = (var4 = this).getAnim();
                  if (var4.attachedActor != null && !var4.attachedActor.overlapsActorWithVerticalAdjustment(var4, true)) {
                     var4.attachedActor = null;
                  }

                  if (var5 == 180) {
                     var4.velY = var4.velX = 0;
                     if (var4.hasAnimationCompleted()) {
                        var4.setAnim(181, 0);
                        var4.velY = 4032;
                     }
                  } else {
                     int var6;
                     if ((var6 = Game.findContainingLevelRegion(var4)) >= 0 && (var4.stateArg & 32768) == 0) {
                        Actor.spawnAnimatedActor(1073741824, 0, 165, var4.xFixed >> 8, Game.levelRegionRects[var6][1] >> 8, 30, 0);
                     }

                     if (var6 >= 0) {
                        var4.stateArg |= 32768;
                        var4.updateTimedRegionCountdown();
                     } else {
                        var4.stateArg &= -32769;
                        var4.params[20] = 20000;
                     }

                     Actor var7;
                     if ((var4.stateArg & 1024) != 0
                        && hasAbilityFlag(2)
                        && Game.isKeyMaskActive(16416, false)
                        && var4.getAnim() == 6
                        && (var7 = var4.findNearestDirectionalTarget(true, true)) != null
                        && Actor.approxDistance(var4.xFixed - var7.xFixed, var4.yFixed - var7.yFixed) <= 32768) {
                        var4.params[28] = var7.xFixed;
                        var4.params[29] = var7.yFixed;
                        var4.stateArg |= 2048;
                     } else {
                        if ((var4.stateArg & 2048) != 0) {
                           if (var4.moveTowardPosition(var4.params[28], var4.params[29], 7168)) {
                              var4.stateArg &= -2049;
                           }

                           if (var4.velY == 0) {
                              var4.setAnim(9, 14);
                              var4.stateArg &= -2049;
                           }

                           if (var4.velY != 0) {
                              break;
                           }
                        }

                        boolean var10000;
                        label993: {
                           Player var9 = var4;
                           if (hasAbilityFlag(4) && Game.isKeyMaskActive(16416, true)) {
                              Player var10 = var9;
                              Actor var11 = null;
                              int var12 = 12288;
                              Actor.scratchInts[0] = 12288;
                              boolean var13 = false;
                              boolean var14 = (var10.drawFlags & 1) == 0;

                              for (int var15 = 0; var15 < Game.activeActorCount; var15++) {
                                 Actor var16;
                                 int var17;
                                 if (((var16 = Game.activeActors[var15]).flags & 8192) != 0
                                    && (var14 ? var16.xFixed >= var10.xFixed : var16.xFixed <= var10.xFixed)
                                    && (var17 = Actor.approxDistance(var10.xFixed - var16.xFixed, var10.yFixed - var16.yFixed)) <= 12288
                                    && (var11 == null || var11 != null && var17 < var12)) {
                                    var12 = var17;
                                    var11 = var16;
                                    Actor.scratchInts[0] = var17;
                                 }
                              }

                              Actor var18;
                              if ((var18 = var11) != null) {
                                 Actor.player.setAnim(248, 128);
                                 Actor.player.setPlayerState(5, 0);
                                 Actor.player.yFixed = var18.yFixed + 7936;
                                 pendingInteractionActor = var18;
                                 var10000 = true;
                                 break label993;
                              }
                           }

                           var10000 = false;
                        }

                        if (!var10000) {
                           if (var5 != 180 && var5 != 181 && Game.isKeyMaskActive(16416, true) && hasAbilityFlag(1) && var4.params[15] >= 20) {
                              var4.params[15] = var4.params[15] - 20;
                              var4.setAnim(180, 128);
                              var4.velY = var4.velX = 0;
                           } else if (var4.velY == 0 && (var4.tileCollisionResults[2][0] & 16) != 0) {
                              var4.yFixed = var4.yFixed + var4.bbox[3];
                              if (var4.state == 16) {
                                 var4.setPlayerState(0, 0);
                                 var4.updateLandingAnimation();
                                 var4.velY = 0;
                              }

                              var4.yFixed = ((var4.yFixed + var4.bbox[3] + 256) / 4096 << 12) - 256 - var4.bbox[3];
                              if (Game.isKeyMaskActive(2304, true)) {
                                 var4.setAnim(15, 128);
                              }
                           } else {
                              if (((var4.stateArg & 64) == 0 || var4.velY > 0) && ((var4.stateArg & 128) == 0 || var4.velY < 0) && (var4.stateArg & 512) != 0) {
                                 if (Game.isKeyMaskActive(var4.params[5], true) && !hasAbilityFlag(4)) {
                                    short var19 = 280;
                                    if ((var4.stateArg & 32768) != 0) {
                                       var19 = 196;
                                    }

                                    var4.velY -= var19;
                                    if (var4.velY < -5376) {
                                       var4.velY = -5376;
                                    }
                                 } else {
                                    var4.stateArg &= -513;
                                 }
                              }

                              if (var4.getAnim() == 173) {
                                 var4.drawFlags |= 4096;
                              }

                              if ((
                                    var4.isPressingForward(false)
                                       || (var4.drawFlags & 1) == 0 && Game.isKeyMaskActive(2, true)
                                       || (var4.drawFlags & 1) != 0 && Game.isKeyMaskActive(8, true)
                                 )
                                 && var4.getAnim() != 6) {
                                 var4.reverseFacing();
                              }

                              int var20;
                              int var21;
                              if (var4.hasAnimationCompleted() && (var21 = getBaseAnimationId(var20 = var4.getAnim())) != var20) {
                                 var20--;
                                 switch(var21) {
                                     case 2:
                                         if (var20 < 17) {
                                             var20 = 2;
                                         }
                                         break;
                                     case 3:
                                         if (var20 < 26) {
                                             var20 = 3;
                                         }
                                         break;
                                     case 4:
                                         if (var20 < 35) {
                                             var20 = 4;
                                         }
                                         break;
                                     case 6:
                                         if (var20 < 44) {
                                             var20 = 6;
                                         }
                                     }

                                 var4.setAnim(var20, 14);
                              }

                              if (var4.velY >= 0
                                 && var4.getAnim() != 6
                                 && var4.getAnim() != 4
                                 && var4.getAnim() != 9
                                 && (var4.stateArg & 448) == 0
                                 && var4.getAnim() != 181
                                 && (var4.stateArg & 4) == 0) {
                                 if (var4.getAnim() == 240 || var4.getAnim() == 239) {
                                    var4.setAnim(9, 46);
                                 } else if ((var4.stateArg & 33) != 0) {
                                    var4.setAnim(8, 14);
                                 } else {
                                    var4.setAnim(9, 14);
                                 }

                                 var4.drawFlags |= 4096;
                                 if ((var4.drawFlags & 1) == 0 && var4.velX < 0 || (var4.drawFlags & 1) != 0 && var4.velX > 0) {
                                    var4.reverseFacing();
                                 }
                              }
                           }
                        }
                     }
                  }
                  break;
               case 19:
                  label908: {
                     Player var22;
                     (var22 = this).handleGroundControls();
                     if (var22.velY == 0 && (var22.tileCollisionResults[2][0] & 16) != 0) {
                        var22.yFixed = var22.yFixed + var22.bbox[3];
                        var22.yFixed = ((var22.yFixed + var22.bbox[3] + 256 >> 8) / 16 << 8 << 4) - 256 - var22.bbox[3];
                        var22.setPlayerState(0, 0);
                        var22.setAnim(0, 0);
                        if (var22.z()) {
                           break label908;
                        }
                     }

                     var22.velY += 672;
                  }
            }

            if (hasAbilityFlag(2)) {
               if (this.isFollowingPath()) {
                  this.maxMoveSpeedFixed = 5824;
               } else {
                  this.maxMoveSpeedFixed = 5824;
               }
            } else if (this.isOnPathFlag2048()) {
               this.maxMoveSpeedFixed = 1344;
            } else {
               this.maxMoveSpeedFixed = 2482;
            }

            Player var36;
            switch ((var36 = this).state) {
               case 0:
               case 3:
                  Player var37;
                  if ((var37 = var36).getAnim() != 12 && var37.getAnim() != 13 && var37.getAnim() != 199 && var37.getAnim() != 200) {
                     if (var37.updateSpeedAnimation(Math.abs(var37.velX))) {
                        if (!isActionChainAnimation(var37.getAnim()) && hasAbilityFlag(1) && Game.isKeyMaskActive(16416, true)) {
                           var37.beginActionChain();
                        }

                        if (var37.isPressingBackward(true)) {
                           var37.adjustFacingRelativeVelocityX(168, true, true, var37.maxMoveSpeedFixed);
                        } else if (var37.isPressingForward(true)) {
                           if (var37.getAnim() == 6) {
                              var37.adjustFacingRelativeVelocityX(168, false, true, 4076);
                           } else {
                              if (var37.getAnim() == 2) {
                                 var37.setAnim(0, 0);
                              }

                              if (isActionChainAnimation(var37.getAnim())) {
                                 var37.reverseFacing();
                              } else if (var37.getAnim() != 2) {
                                 var37.beginBrakeOrTurnAnimation();
                              }
                           }
                        } else if (var37.velX > 5824) {
                           var37.adjustFacingRelativeVelocityX(112, false, true, var37.maxMoveSpeedFixed);
                        } else if (var37.getAnim() == 6 || var37.getAnim() != 2 && var37.getAnim() != 3) {
                           var37.adjustFacingRelativeVelocityX(168, false, true, var37.maxMoveSpeedFixed);
                        } else {
                           var37.adjustFacingRelativeVelocityX(294, false, true, var37.maxMoveSpeedFixed);
                        }
                     }

                     if ((var37.drawFlags & 1) != 0 && var37.velX > 0) {
                        var37.velX = 0;
                     }

                     if ((var37.drawFlags & 1) == 0 && var37.velX < 0) {
                        var37.velX = 0;
                     }
                  } else if (hasAbilityFlag(2)) {
                     var37.adjustFacingRelativeVelocityX(588, false, true, var37.maxMoveSpeedFixed);
                  } else {
                     var37.adjustFacingRelativeVelocityX(140, false, true, var37.maxMoveSpeedFixed);
                  }
                  break;
               case 1:
               case 2:
                  Player var39;
                  if ((Actor.getPathFlags((var39 = var36).pathIndex) & 8192) != 0) {
                     var39.pathSpeedFixed = 4480;
                  } else {
                     label1063: {
                        boolean var41 = var39.updateSpeedAnimation(var39.pathSpeedFixed);
                        if (var39.hasCurrentSegmentFlag256()) {
                           var41 = true;
                        }

                        if (var41) {
                           boolean var42 = (Actor.getSegmentFlags(var39.pathIndex, var39.pathSegmentIndex) & 32768) != 0;
                           boolean var43 = false;
                           boolean var44 = false;
                           boolean var45 = (var39.drawFlags & 1) == 0;
                           boolean var46 = var39.params[0] > 0;
                           boolean var47 = var39.isPressingBackward(true);
                           boolean var48 = var39.isPressingForward(true);
                           if (var47) {
                              var47 = var39.params[0] == 0 ? true : (var45 ? var46 : !var46);
                              if (var42) {
                                 var47 = !var47;
                              }

                              var48 = !var47;
                           } else if (var48 && var39.stateArg != 2) {
                              if (var39.params[0] == 0) {
                                 var47 = false;
                              } else if (var45) {
                                 var47 = !var46;
                              } else {
                                 var47 = var46;
                              }

                              if (var42) {
                                 var47 = !var47;
                              }

                              var48 = !var47;
                           }

                           if ((var47 || var48) && !var42) {
                              Actor.loadSegmentEndpoints(var39.pathIndex, var39.pathSegmentIndex);
                              if (Actor.segmentStartXFixed != Actor.segmentEndXFixed) {
                                 boolean var49 = Actor.segmentStartXFixed > Actor.segmentEndXFixed;
                                 Actor.loadSegmentEndpoints(var39.pathIndex, 0);
                                 if (var49 != Actor.segmentStartXFixed > Actor.segmentEndXFixed || Actor.segmentStartXFixed > Actor.segmentEndXFixed) {
                                    boolean var50 = var47;
                                    var47 = var48;
                                    var48 = var50;
                                 }
                              }
                           }

                           if (!isActionChainAnimation(var39.getAnim()) && hasAbilityFlag(1) && Game.isKeyMaskActive(16416, true)) {
                              var39.beginActionChain();
                           }

                           if (var47) {
                              if ((Actor.getSegmentFlags(var39.pathIndex, var39.pathSegmentIndex) & 2048) != 0 && !var39.hasCurrentSegmentFlag256()) {
                                 var39.pathSpeedFixed += 448;
                              } else if ((Actor.getSegmentFlags(var39.pathIndex, var39.pathSegmentIndex) & 512) != 0) {
                                 var39.pathSpeedFixed += 290;
                              } else {
                                 var39.pathSpeedFixed += 336;
                              }
                           } else if (var39.isFollowingPath() && (Actor.getSegmentFlags(var39.pathIndex, var39.pathSegmentIndex) & 512) == 0) {
                              if (var39.getAnim() != 13 && var39.getAnim() != 12 && var39.getAnim() != 199 && var39.getAnim() != 200) {
                                 if (var48) {
                                    if (var39.getAnim() == 6) {
                                       var39.pathSpeedFixed -= 784;
                                    } else if (var39.hasCurrentSegmentFlag256()) {
                                       var39.pathSpeedFixed -= 1008;
                                    } else if (var39.isOnPathFlag2048()) {
                                       var39.pathSpeedFixed -= 672;
                                    } else {
                                       if (isActionChainAnimation(var39.getAnim())) {
                                          System.out.println("turn!!!!!!!!!!!!!!!!!!");
                                          var39.reverseFacing();
                                          var39.pathSpeedFixed = 336;
                                          break label1063;
                                       }

                                       if (!var39.requiresSlopeMotion()) {
                                          var39.beginBrakeOrTurnAnimation();
                                       }
                                    }
                                 } else if (var39.pathSpeedFixed > 5824) {
                                    var39.pathSpeedFixed -= 112;
                                 } else if (var39.stateArg == 2) {
                                    if (!var39.requiresSlopeMotion()) {
                                       var39.pathSpeedFixed -= 224;
                                    }
                                 } else if (!var39.requiresSlopeMotion()) {
                                    if (var39.getAnim() == 2 || var39.getAnim() == 3) {
                                       var39.pathSpeedFixed -= 294;
                                    } else if (var39.hasCurrentSegmentFlag256()) {
                                       var39.pathSpeedFixed -= 672;
                                    } else if (var39.isOnPathFlag2048()) {
                                       var39.pathSpeedFixed -= 224;
                                    } else {
                                       var39.pathSpeedFixed -= 448;
                                    }
                                 }
                              } else if (hasAbilityFlag(2)) {
                                 var39.pathSpeedFixed -= 588;
                              } else {
                                 var39.pathSpeedFixed -= 140;
                              }
                           }

                           if (var39.pathSpeedFixed < 0) {
                              var39.pathSpeedFixed = 0;
                           }

                           if (var39.pathSpeedFixed > var39.maxMoveSpeedFixed) {
                              var39.pathSpeedFixed = var39.maxMoveSpeedFixed;
                           }

                           if (var39.getAnim() == 13 || var39.getAnim() == 12 || var39.getAnim() == 199 || var39.getAnim() == 200 || var39.getAnim() == 240) {
                              break label1063;
                           }

                           if (var39.getAnim() == 239) {
                              if (var39.pathSpeedFixed == 0) {
                                 var39.setAnim(240, 0);
                              }
                              break label1063;
                           }
                        }

                        label827:
                        if (var39.isFollowingPath()) {
                           if (var39.getAnim() != 0
                              && var39.getAnim() != 10
                              && var39.getAnim() != 11
                              && (var39.pathSpeedFixed != 0 || (Actor.getSegmentFlags(var39.pathIndex, var39.pathSegmentIndex) & 512) != 0)) {
                              int var51 = var39.pathSlopeAccelerationFixed;
                              if (var39.velY >= 0 && var51 > 0 && var39.stateArg != 2) {
                                 var51 *= 6;
                              }

                              var39.pathSpeedFixed += var51;
                           }

                           if (var39.pathSpeedFixed < 0) {
                              var39.pathSpeedFixed = 0;
                           }

                           if (var39.pathSpeedFixed > var39.maxMoveSpeedFixed) {
                              var39.pathSpeedFixed = var39.maxMoveSpeedFixed;
                           }

                           if (var39.pathSpeedFixed < 1344 || var39.pathSpeedFixed < 3449 && (Actor.getPathFlags(var39.pathIndex) & 4096) != 0) {
                              if ((Actor.getSegmentFlags(var39.pathIndex, var39.pathSegmentIndex) & 512) != 0) {
                                 if (var39.pathSpeedFixed == 0) {
                                    var39.reverseFacing();
                                    var39.pathSpeedFixed += 336;
                                    break label827;
                                 }
                              } else if ((
                                    (Actor.getSegmentFlags(var39.pathIndex, var39.pathSegmentIndex) & 32768) != 0
                                       || (Actor.getSegmentFlags(var39.pathIndex, var39.pathSegmentIndex) & 256) != 0
                                 )
                                 && (var39.velY <= 0 || (Actor.getSegmentFlags(var39.pathIndex, var39.pathSegmentIndex) & 256) != 0)) {
                                 Actor.loadSegmentEndpoints(var39.pathIndex, var39.pathSegmentIndex);
                                 if (Math.abs(Actor.segmentStartXFixed - Actor.segmentEndXFixed) << 2
                                    > Math.abs(Actor.segmentStartYFixed - Actor.segmentEndYFixed)) {
                                    Actor.writeSegmentNormalVelocity(2240, var39.pathIndex, var39.pathSegmentIndex);
                                    var39.velX = Actor.scratchInts[0] * 3 / 4;
                                    if (Math.abs(var39.velX) < 768) {
                                       var39.velX = Actor.scratchInts[0];
                                    }

                                    if (var39.hasCurrentSegmentFlag256()) {
                                       var39.velX = 0;
                                    }

                                    var39.velY = Actor.scratchInts[1];
                                    var39.setPlayerState(16, 192);
                                    var39.params[4] = 0;
                                    var39.xFixed = var39.xFixed + (var39.bbox[0] + var39.bbox[2]) / 2;
                                    var39.yFixed = var39.yFixed + var39.bbox[3];
                                    var39.setAnim(9, 14);
                                    var39.pathIndex = -1;
                                    break label827;
                                 }
                              }
                           }

                           label793:
                           if (var39.pathSpeedFixed == 0) {
                              if (var39.stateArg == 2) {
                                 var39.pathForward = !var39.pathForward;
                                 var39.setAnim(0, 0);
                              }

                              var39.stateArg = 0;
                              boolean var52 = true;
                              if (var39.requiresSlopeMotion()) {
                                 if (var39.pathSlopeAccelerationFixed < 0) {
                                    if (var39.isPressingForward(true)) {
                                       var39.reverseFacing();
                                       break label793;
                                    }

                                    var39.pathForward = !var39.pathForward;
                                    var39.updatePathSlopeAcceleration();
                                    var39.pathSpeedFixed = 1344;
                                    var39.stateArg = 2;
                                 } else {
                                    var39.updatePathSlopeAcceleration();
                                    var39.pathSpeedFixed = 896;
                                 }

                                 var52 = false;
                              } else if (var39.getAnim() != 11
                                 && var39.getAnim() != 10
                                 && var39.getAnim() != 0
                                 && var39.getAnim() != 6
                                 && var39.getAnim() != 7
                                 && var39.getAnim() != 15
                                 && var39.getAnim() != 179
                                 && var39.getAnim() != 178
                                 && var39.getAnim() != 177
                                 && var39.getAnim() != 182
                                 && (var39.getAnim() < 183 || var39.getAnim() > 196)
                                 && var39.getAnim() != 197
                                 && var39.getAnim() != 198
                                 && var39.getAnim() != 199
                                 && var39.getAnim() != 200
                                 && var39.getAnim() != 201
                                 && var39.getAnim() != 202
                                 && var39.getAnim() != 203
                                 && var39.getAnim() != 240
                                 && var39.getAnim() != 239) {
                                 if (var39.usesInclinedIdlePose()) {
                                    var39.setAnim(var39.selectPathAnimation(10), 256);
                                 } else {
                                    var39.setAnim(0, 256);
                                 }
                              }

                              if (var52) {
                                 var39.pathForward = var39.projectVelocityOntoPath(var39.pathIndex, var39.pathSegmentIndex, 0, 0, (var39.drawFlags & 1) == 0);
                              }
                           }
                        }
                     }
                  }break;

               case 4:
               case 5:
               case 6:
               case 8:
               case 9:
               case 10:
               case 11:
               case 12:
               case 13:
               case 14:
               case 15:
               default:
                  break;
               case 7:
                  var36.velX = var36.velY = 0;
                  break;
               case 16:
                  label770: {
                     Player var53;
                     if (((var53 = var36).stateArg & 256) == 0) {
                        short var54 = 512;
                        short var55 = 1024;
                        short var56 = 1280;
                        if ((var53.stateArg & 32768) != 0) {
                           var54 = 409;
                           var55 = 819;
                           var56 = 1024;
                        }

                        if ((var53.stateArg & 1) != 0) {
                           var53.velY += var55;
                        } else if ((var53.stateArg & 2) != 0) {
                           var53.velY += var56;
                        } else {
                           if ((var53.stateArg & 16) != 0) {
                              var53.velY += var54;
                              break label770;
                           }

                           var53.velY += var54;
                        }
                     }

                     if ((var53.stateArg & 192) != 192) {
                        int var57 = getBaseAnimationId(var53.getAnim());
                        int var58 = 1792;
                        if (var57 == 4) {
                           var58 = 2139062143;
                        }

                        boolean var59 = (var53.drawFlags & 1) == 0 && Game.isKeyMaskActive(8776, true);
                        boolean var60 = (var53.drawFlags & 1) != 0 && Game.isKeyMaskActive(4242, true);
                        if (((var53.stateArg & 64) == 0 || var53.velY > 0) && ((var53.stateArg & 128) == 0 || var53.velY < 0) && var57 != 181) {
                           if (var59 || var60) {
                              short var61 = 768;
                              if ((var53.stateArg & 16384) != 0 && var53.velY < 0) {
                                 var61 = 128;
                              }

                              var53.adjustFacingRelativeVelocityX(var61, true, false, 1792);
                           } else if (var53.isPressingForward(true)) {
                              var53.adjustFacingRelativeVelocityX(768, false, false, var58);
                           } else if ((var53.stateArg & 516) == 0) {
                              var53.adjustFacingRelativeVelocityX(128, false, true, var58);
                           }
                        }

                        if (var53.velY >= 4608) {
                           var53.velY = 4608;
                        }
                     }
                  }
            }

            Player var62 = Actor.player;
            if (Actor.player.params[19] == 1) {
               if (var62.xFixed < Game.updateRect[0] + 4096) {
                  var62.xFixed = Game.updateRect[0] + 4096;
               } else if (var62.xFixed > Game.updateRect[2] - 4096) {
                  var62.xFixed = Game.updateRect[2] - 4096;
               }

               if (var62.bbox[1] < Game.updateRect[1]) {
                  var62.yFixed = var62.yFixed + (Game.updateRect[1] - var62.bbox[1]);
               } else if (var62.bbox[3] > Game.updateRect[3]) {
                  var62.yFixed = var62.yFixed - (var62.bbox[3] - Game.updateRect[3]);
               }
            }

            if (Game.activeCameraRegionActor != null && Game.activeCameraRegionActor.state == 1) {
               Game.activeCameraRegionActor.enforceHorizontalCameraBounds(var62);
            }
         }
      }
   }

   public final void setPlayerState(int var1, int var2) {
      if (super.type == 196608) {
         this.previousState = super.state;
         this.previousStateArg = super.stateArg;
      }

      super.state = var1;
      super.stateArg = var2;
      if (super.type == 196608) {
         if (!Actor.player.isFollowingPath() && (super.state & -2147483648) == 0) {
            super.tileCollisionFlags |= 112;
            super.pathIndex = -1;
         } else {
            super.tileCollisionFlags &= -113;
            if (this.isOnSegmentFlag512()) {
               if (super.pathSpeedFixed < 1344) {
                  super.pathSpeedFixed = 1344;
               }

               this.setAnim(69, 14);
            } else {
               Player var3;
               if ((var3 = this).isFollowingPath() && (Actor.getPathFlags(var3.pathIndex) & 4096) != 0) {
                  this.setAnim(68, 14);
               } else if (this.isOnPathFlag2048()) {
                  this.setAnim(240, 0);
               } else if (this.previousState == 10) {
                  this.setAnim(0, 0);
               }
            }
         }

         if (super.state == 0) {
            excludedPathSegmentKey = -1;
         }
      }
   }

   private boolean updateSpeedAnimation(int var1) {
      boolean var2 = false;
      int var3;
      int var4 = var3 = this.getAnim();
      boolean var5 = this.isPressingBackward(true);
      if (this.isFollowingPath()) {
         var4 = getBaseAnimationId(this.getAnim());
      }

      switch(var4) {
          case 182:
              return false;
          case 0:
          case 10:
          case 11:
              if (var1 == 0) {
                  if (!var2 && var3 != this.getAnim()) {
                      return this.updateSpeedAnimation(var1);
                  } else {
                      return var2;
                  }
              }
              this.setAnim(2, 14);
              break;
          case 2:
              if (var1 >= 1792) {
                  this.setAnim(3, 14);
              } else {
                  var2 = true;
              }
              if (!var2 && var3 != this.getAnim()) {
                  return this.updateSpeedAnimation(var1);
              } else {
                  return var2;
              }
          case 3:
              if (var1 >= 4928) {
                  this.setAnim(4, 14);
                  if (!var2 && var3 != this.getAnim()) {
                      return this.updateSpeedAnimation(var1);
                  } else {
                      return var2;
                  }
              } else {
                  if (var1 < 1792 && !var5) {
                      this.setAnim(2, 14);
                  } else {
                      var2 = true;
                  }
                  if (!var2 && var3 != this.getAnim()) {
                      return this.updateSpeedAnimation(var1);
                  } else {
                      return var2;
                  }
              }
          case 6:
              if (var1 < 392 && !var5) {
                  this.setAnim(2, 14);
              } else {
                  var2 = true;
              }
              if (!var2 && var3 != this.getAnim()) {
                  return this.updateSpeedAnimation(var1);
              } else {
                  return var2;
              }
          case 4:
              if (var1 < 4928 && !var5) {
                  this.setAnim(3, 14);
              } else {
                  var2 = true;
              }
              if (!var2 && var3 != this.getAnim()) {
                  return this.updateSpeedAnimation(var1);
              } else {
                  return var2;
              }
          case 68:
              var2 = true;
              if (!var2 && var3 != this.getAnim()) {
                  return this.updateSpeedAnimation(var1);
              } else {
                  return var2;
              }
          case 240:
              if (var1 != 0) {
                  this.setAnim(239, 10);
                  break;
              }
              if (!var2 && var3 != this.getAnim()) {
                  return this.updateSpeedAnimation(var1);
              } else {
                  return var2;
              }
          case 239:
              var2 = true;
              if (!var2 && var3 != this.getAnim()) {
                  return this.updateSpeedAnimation(var1);
              } else {
                  return var2;
              }
          case 69:
              if (var1 >= this.maxMoveSpeedFixed) {
                  if (!var2 && var3 != this.getAnim()) {
                      return this.updateSpeedAnimation(var1);
                  } else {
                      return var2;
                  }
              }
              break;
          case 82:
          case 95:
          case 108:
          case 121:
          case 134:
          case 147:
              return false;
          default:
              if (!var2 && var3 != this.getAnim()) {
                  return this.updateSpeedAnimation(var1);
              } else {
                  return var2;
              }
          }

      var2 = true;
      if (!var2 && var3 != this.getAnim()) {
          return this.updateSpeedAnimation(var1);
      } else {
          return var2;
      }
   }

   private boolean requiresSlopeMotion() {
       if (super.pathIndex < 0) {
           return false;
       } else {
           int var1;
           if (((var1 = Actor.getSegmentFlags(super.pathIndex, super.pathSegmentIndex)) & 32768) != 0) {
               return true;
           } else {
               Actor.loadSegmentEndpoints(super.pathIndex, super.pathSegmentIndex);
               int var2 = Math.abs(Actor.segmentStartXFixed - Actor.segmentEndXFixed) >> 8;
               int var3 = Math.abs(Actor.segmentStartYFixed - Actor.segmentEndYFixed) >> 8;
               if (!((Actor.getPathFlags(super.pathIndex) & 15) != 1 || (Actor.getSegmentFlags(super.pathIndex, super.pathSegmentIndex) & 4096) != 0))
                   if ((var1 & 1024) == 0) {
                       if (this.selectPathAnimation(2) != 2) {
                           return true;
                       } else {
                           return false;
                       }
                   } else {
                       if (!((Actor.segmentStartYFixed <= Actor.segmentEndYFixed || super.xFixed <= (Actor.segmentStartXFixed + Actor.segmentEndXFixed) / 2) && (Actor.segmentStartYFixed >= Actor.segmentEndYFixed || super.xFixed >= (Actor.segmentStartXFixed + Actor.segmentEndXFixed) / 2))) {
                           return false;
                       } else {
                           if (var3 >= var2 / 2) {
                               return true;
                           } else {
                               return false;
                           }
                       }
                   }
               else {
                   if (GameLib.angleToDegrees(GameLib.atan2(var2, var3)) >= 50) {
                       return true;
                   } else {
                       return false;
                   }
               }
           }
       }
   }

   private boolean usesInclinedIdlePose() {
      if ((Actor.getSegmentFlags(super.pathIndex, super.pathSegmentIndex) & 32768) != 0) {
         return true;
      } else {
         Actor.loadSegmentEndpoints(super.pathIndex, super.pathSegmentIndex);
         int var2 = Math.abs(Actor.segmentStartXFixed - Actor.segmentEndXFixed) >> 8;
         int var3 = Math.abs(Actor.segmentStartYFixed - Actor.segmentEndYFixed) >> 8;
         int var4;
         if ((var4 = GameLib.angleToDegrees(GameLib.atan2(var2, var3))) > 40 && var4 < 50) {
             return true;
         } else {
             return false;
         }
      }
   }

   private void beginBrakeOrTurnAnimation() {
      if (this.getAnim() != 13 && this.getAnim() != 12 && this.getAnim() != 199 || this.getAnim() != 200) {
         Game.playGameSound(1, -1, false);
         if (hasAbilityFlag(1) && this.findNearestDirectionalTarget(false, false) != null) {
            this.setAnim(200, 14);
            return;
         }

         if (this.getSignedSpeed() >= 4928) {
            this.setAnim(13, 14);
            return;
         }

         this.setAnim(12, 14);
      }
   }

   private static boolean isActionChainAnimation(int var0) {
      if (var0 == 199 || var0 == 201 || var0 == 202 || var0 == 203) {
          return true;
      } else {
          return false;
      }
   }

   private void beginActionChain() {
      if (!isActionChainAnimation(this.getAnim())
         && this.getAnim() != 239
         && this.getAnim() != 13
         && this.getAnim() != 12
         && this.getAnim() != 199
         && this.getAnim() != 200) {
         this.setAnim(199, 14);
         Game.playGameSound(1, -1, false);
      }
   }

   public final void forceBackwardInputForFrames(int var1) {
      super.params[30] = var1;
   }

   public final boolean isPressingForward(boolean var1) {
       if (this.isFollowingPath()) {
           if (!super.pathForward && Game.isKeyMaskActive(8256, true) || super.pathForward && Game.isKeyMaskActive(4112, true)) {
               return true;
           } else {
               return false;
           }
       } else {
           return super.isPressingForward(var1);
       }
   }

   public final boolean isPressingBackward(boolean var1) {
       if (super.params[30] > 0) {
           return true;
       } else {
           if (this.isFollowingPath()) {
               if (super.pathForward && Game.isKeyMaskActive(8256, true) || !super.pathForward && Game.isKeyMaskActive(4112, true)) {
                   return true;
               } else {
                   return false;
               }
           } else {
               return super.isPressingBackward(var1);
           }
       }
   }

   public final void updatePathSlopeAcceleration() {
      short var1 = 512;
      if (super.state == 2) {
         var1 = 384;
      }

      if ((Actor.getSegmentFlags(super.pathIndex, super.pathSegmentIndex) & 16384) != 0) {
         var1 = 2560;
      }

      if (this.hasCurrentSegmentFlag256()) {
         var1 = 0;
      }

      boolean var2 = super.pathForward;
      int var3 = var1;
      short var4 = super.pathSegmentIndex;
      short var5 = super.pathIndex;
      Actor.loadSegmentEndpoints(super.pathIndex, var4);
      int var10001;
      if (Actor.segmentStartYFixed == Actor.segmentEndYFixed) {
         var10001 = 0;
      } else if (Actor.segmentStartXFixed == Actor.segmentEndXFixed) {
         if (Actor.segmentStartYFixed < Actor.segmentEndYFixed ^ var2) {
            var3 = -var1;
         }

         var10001 = var3;
      } else {
         int var6 = Math.abs(Actor.segmentStartXFixed - Actor.segmentEndXFixed);
         int var7 = Math.abs(Actor.segmentStartYFixed - Actor.segmentEndYFixed);
         int var8 = Actor.approxDistance(var6, var7);
         int var9 = var1 * (var7 >> 8) / (var8 >> 8);
         switch(Actor.getSegmentOrientationCode(var5, var4)) {
             case 2:
             case 4:
                 if (Actor.segmentStartXFixed > Actor.segmentEndXFixed ^ var2) {
                     var9 = -var9;
                 }
                 var10001 = var9;
                 break;
             case 1:
             case 3:
                 if (Actor.segmentStartXFixed < Actor.segmentEndXFixed ^ var2) {
                     var9 = -var9;
                 }
                 var10001 = var9;
                 break;
             default:
                 var10001 = var9;
             }
      }

      super.pathSlopeAccelerationFixed = var10001;
   }

   public static int getBaseAnimationId(int var0) {
      if (var0 >= 17 && var0 <= 24) {
         return 2;
      } else if (var0 >= 26 && var0 <= 33) {
         return 3;
      } else if (var0 >= 35 && var0 <= 42) {
         return 4;
      } else if (var0 >= 44 && var0 <= 51) {
         return 6;
      } else if (var0 >= 70 && var0 <= 77) {
         return 69;
      } else if (var0 >= 83 && var0 <= 94) {
         return 4;
      } else if (var0 >= 96 && var0 <= 107) {
         return 4;
      } else if (var0 >= 135 && var0 <= 146) {
         return 4;
      } else if (var0 >= 109 && var0 <= 120) {
         return 4;
      } else if (var0 >= 122 && var0 <= 133) {
         return 4;
      } else {
         if (var0 >= 148 && var0 <= 159) {
             return 4;
         } else {
             return var0;
         }
      }
   }

   private void handleGroundControls() {
      boolean var1 = Game.isKeyMaskActive(2304, true);
      boolean var2 = Game.isKeyMaskActive(128, true);
      boolean var3 = Game.isKeyMaskActive(512, true);
      if (this.getAnim() < 0) {
         this.setAnim(0, 0);
      }

      if (super.attachedActor != null && !super.attachedActor.overlapsActorWithVerticalAdjustment(this, false)) {
         super.attachedActor = null;
      }

      int var4 = this.getAnim();
      if (Game.isKeyMaskActive(16416, true) && super.state != 19) {
         this.applyMeteredSpeedBoost(7168);
      }

      if (this.isFollowingPath()) {
         var4 = getBaseAnimationId(this.getAnim());
      }

      boolean var10000;
      label658: {
         int var5 = var4;
         if (var5 == 0
            || var5 == 2
            || var5 == 3
            || var5 == 4
            || var5 == 6
            || var5 == 69
            || var5 == 10
            || var5 == 11
            || var5 == 160
            || var5 == 240
            || var5 == 239) {
            boolean var7 = this.isFollowingPath();
            boolean var8 = Game.isKeyMaskActive(1028, false);
            boolean var9 = Game.isKeyMaskActive(2, false);
            boolean var10 = Game.isKeyMaskActive(8, false);
            label591:
            if (var8 || var9 || var10) {
               if (var7) {
                  Actor.pathSegmentTagFilter = Actor.getSegmentFlags(super.pathIndex, super.pathSegmentIndex) & 15;
                  excludedPathSegmentKey = super.pathIndex << 16 | super.pathSegmentIndex;
                  if ((Actor.getPathFlags(super.pathIndex) & 4096) != 0) {
                     break label591;
                  }

                  if ((Actor.getSegmentFlags(super.pathIndex, super.pathSegmentIndex) & 8192) != 0) {
                     super.velX >>= 1;
                  }
               }

               if (var7 && (Actor.getSegmentFlags(super.pathIndex, super.pathSegmentIndex) & 8192) == 0) {
                  super.params[4] = var5;
                  short var11 = super.pathIndex;
                  short var12 = super.pathSegmentIndex;
                  if (this.hasCurrentSegmentFlag256()) {
                     super.velX = (super.drawFlags & 1) == 0 ? Math.abs(super.velX) : -Math.abs(super.velX);
                  }

                  if (hasAbilityFlag(4)) {
                     if (this.isOnPathFlag2048()) {
                        this.setAnim(173, 46);
                        super.velY = -6720;
                     } else {
                        this.setAnim(173, 0);
                     }

                     this.setPlayerState(16, 1537);
                  } else {
                     this.setAnim(6, 256);
                     this.setPlayerState(16, 1540);
                  }

                  if (!this.isOnPathFlag2048()) {
                     Actor.writeSegmentNormalVelocity(3584, var11, var12);
                     super.velX = Actor.scratchInts[0];
                     super.velY = Actor.scratchInts[1];
                  }

                  super.params[5] = var8 ? 1028 : (var9 ? 2 : 8);
                  var10000 = true;
                  break label658;
               }

               if (var5 != 0 && var5 != 10 && var5 != 11) {
                  this.setPlayerState(16, 1537);
                  super.params[4] = var5;
                  super.velY = -5152;
                  if (Game.isAlternateModeStage(Game.levelIndex)) {
                     super.velY = -5600;
                  }

                  super.params[5] = var8 ? 1028 : (var9 ? 2 : 8);
                  if (var5 == 4 || var5 == 6) {
                     super.velY = -5152;
                  }

                  if (hasAbilityFlag(4)) {
                     if (this.isOnPathFlag2048()) {
                        super.velY = 6720;
                        this.setAnim(173, 46);
                     } else {
                        this.setAnim(173, 14);
                     }
                  } else {
                     this.setAnim(6, 14);
                  }

                  var10000 = true;
                  break label658;
               }

               boolean var13 = (super.drawFlags & 1) == 0;
               super.params[5] = var8 ? 1028 : (var9 ? 2 : 8);
               if (var13 && var9 || !var13 && var10) {
                  this.reverseFacing();
               }

               this.setPlayerState(16, 1537);
               super.velY = -5152;
               if (Game.isAlternateModeStage(Game.levelIndex)) {
                  super.velY = -5600;
               }

               if (var8) {
                  if (hasAbilityFlag(4)) {
                     if (this.isOnPathFlag2048()) {
                        super.velY = 6720;
                        this.setAnim(173, 46);
                     } else {
                        this.setAnim(173, 14);
                     }
                  } else {
                     this.setAnim(6, 4);
                  }
               } else {
                  if (hasAbilityFlag(4)) {
                     if (this.isOnPathFlag2048()) {
                        super.velY = 6720;
                        this.setAnim(173, 36);
                     } else {
                        this.setAnim(173, 4);
                     }
                  } else {
                     this.setAnim(6, 4);
                  }

                  super.velX = 1120;
                  if (var9) {
                     super.velX = -1120;
                  }
               }

               var10000 = true;
               break label658;
            }
         }

         var10000 = false;
      }

      if (var10000) {
         Game.playGameSound(1, -1, false);
         return;
      } else {
         if (this.isFollowingPath()) {
            if ((Actor.getPathFlags(super.pathIndex) & 16384) != 0) {
               this.setPlayerState(16, 0);
               this.setAnim(9, 14);
               return;
            }

            if ((Actor.getPathFlags(super.pathIndex) & 4096) != 0 && Math.abs(super.velX) < 3449) {
               this.setPlayerState(16, 0);
               this.setAnim(9, 14);
               return;
            }
         }

         label642: {
            int var14 = var4;
            label518:
            if (hasAbilityFlag(1)) {
               if (!Game.isKeyMaskActive(16416, (abilityFlags & 1) == 0) || Actor.playerLinkActor == null) {
                  var10000 = false;
                  break label642;
               }

               if (var14 != 0 && var14 != 2 && var14 != 10 && var14 != 11
                  || super.tileCollisionResults[2][0] == 0 && super.attachedActor == null
                  || Actor.playerLinkActor.state != 0 && Actor.playerLinkActor.state != 3) {
                  var10000 = false;
                  break label642;
               }

               Actor var17 = this.findNearestDirectionalTarget(true, false);
               if (!this.isFollowingPath() && var17 != null && var17.type == 65542 && Actor.scratchInts[0] <= 21845) {
                  if (Actor.scratchInts[0] <= 12288) {
                     this.updateComboAnimation(true);
                     this.setPlayerState(10, 1);
                     this.setAnim(226, 0);
                  } else {
                     Actor.player.handleActorContactMode(var17, 4, 226);
                  }

                  var10000 = true;
                  break label642;
               }

               if (this.isFollowingPath() || var17 != null && (var17.flags & 4202496) != 0) {
                  if (Actor.playerLinkActor.state != 0) {
                     break label518;
                  }

                  if (var17 == null || (var17.flags & 4202496) == 0 || super.state != 0 || Math.abs(var17.yFixed - super.yFixed >> 8) >= 2) {
                     this.setAnim(178, 257);
                     var10000 = true;
                     break label642;
                  }
               }

               this.updateComboAnimation(true);
               this.setPlayerState(10, 1);
               this.setAnim(226, 0);
            }

            var10000 = false;
         }

         if (!var10000) {
            int var18;
            if (((var18 = this.getAnim()) == 0 || var18 == 2 || var18 == 3 || var18 == 4 || var18 == 10 || var18 == 11) && (var1 || var2 || var3)) {
               super.params[8] = var1 ? 2304 : (var2 ? 128 : 512);
               if (this.isPressingForward(true) && var18 == 0) {
                  this.reverseFacing();
               }

               if (hasAbilityFlag(8)) {
                  if ((var18 == 2 || var18 == 3 || var18 == 4) && this.getSignedSpeed() != 0) {
                     this.setAnim(6, 14);
                  } else {
                     this.setAnim(15, 142);
                  }

                  if (var18 == 0 || var18 == 10 || var18 == 11) {
                     super.params[9] = 1;
                  }

                  return;
               }

               if (var18 != 2 && var18 != 3 && var18 != 4) {
                  this.setAnim(15, 142);
                  return;
               }
            }

            switch (var18) {
               case 2:
                  boolean var21;
                  if (!(
                     var21 = this.isPressingForward(true)
                        && (!this.isFollowingPath() || (Actor.getSegmentFlags(super.pathIndex, super.pathSegmentIndex) & 512) == 0)
                  )) {
                     if (this.isFollowingPath()) {
                        boolean var22;
                        var21 = (var22 = super.stateArg != 2) && super.pathSpeedFixed == 0;
                     } else {
                        var21 = super.velX == 0 && !this.isPressingBackward(true);
                     }
                  }

                  if (var21) {
                     this.setAnim(0, 0);
                  }break;

               case 6:
               default:
                  break;
               case 7:
                  Game.playGameSound(1, -1, false);
                  if (!Game.isKeyMaskActive(super.params[8], true)) {
                     if (super.params[9] == 1) {
                        this.applyMeteredSpeedBoost(4076);
                        super.params[9] = 0;
                     }

                     this.setAnim(6, 14);
                  }
                  break;
               case 9:
                  this.setAnim(0, 0);
               case 0:
               case 10:
               case 11:
                  if (this.isFollowingPath() && this.usesInclinedIdlePose()) {
                     this.setAnim(this.selectPathAnimation(10), 256);
                  } else if (!this.isFollowingPath() && var18 == 10) {
                     if (this.isPressingForward(false)) {
                        this.setAnim(0, 0);
                     }

                     if (this.isPressingBackward(false)) {
                        this.setAnim(2, 17);
                        break;
                     }
                  }

                  if (this.isPressingBackward(true)) {
                     this.setAnim(2, 0);
                     if (this.isFollowingPath()) {
                        super.pathSpeedFixed = 896;
                     } else {
                        this.adjustFacingRelativeVelocityX(896, true, true, this.maxMoveSpeedFixed);
                     }
                  }

                  if (this.isPressingForward(true)) {
                     this.reverseFacing();
                  }
                  break;
               case 12:
               case 13:
               case 200:
                  if (this.hasAnimationCompleted()) {
                     if (var18 == 200) {
                        this.reverseFacing();
                     }

                     this.setAnim(0, 0);
                  }
                  break;
               case 15:
                  if (!Game.isKeyMaskActive(super.params[8], true)) {
                     int var19 = this.getAFrame();
                     int var20 = super.velY;
                     this.setAnim(0, -1);
                     this.updateBoundingBox();
                     super.velY = -256;
                     this.sampleTileCollisions();
                     this.setAnim(15, 128);
                     this.setAFrame(var19);
                     this.updateBoundingBox();
                     super.velY = var20;
                     if (super.tileCollisionResults[1][0] == 0) {
                        this.setAnim(0, 0);
                        if (this.isFollowingPath() && super.stateArg == 2) {
                           super.stateArg = 0;
                        }
                     }
                  } else if (this.hasAnimationCompleted() && hasAbilityFlag(8)) {
                     this.setAnim(7, 14);
                  }
                  break;
               case 69:
                  if (!this.isOnSegmentFlag512()) {
                     this.selectMoveAnimationBySpeed(this.getSignedSpeed(), true);
                  }
                  break;
               case 78:
               case 79:
                  if (this.hasAnimationCompleted()) {
                     this.setAnim(9, 14);
                  }
                  break;
               case 174:
                  if (this.getAnim() == 174 && this.hasAnimationCompleted()) {
                     this.setAnim(0, 0);
                  }
                  break;
               case 178:
                  Actor.playerLinkActor.params[4] = 0;
                  if (!Game.isKeyMaskActive(16416, true)) {
                     int var23;
                     if ((var23 = this.launchAimedActor()) == -1) {
                        this.setAnim(197, 128);
                     } else {
                        this.setAnim(190 + Actor.getLinkAngleIndex(var23), 128);
                     }
                  } else if (this.hasAnimationCompleted()) {
                     this.setAnim(179, 0);
                  }
                  break;
               case 179:
                  Actor.playerLinkActor.params[4]++;
                  if (!Game.isKeyMaskActive(16416, true)) {
                     int var24;
                     if ((var24 = this.launchAimedActor()) == -1) {
                        this.setAnim(198, 128);
                     } else {
                        this.setAnim(190 + Actor.getLinkAngleIndex(var24), 128);
                     }
                  }
                  break;
               case 182:
                  if (this.hasAnimationCompleted()) {
                     this.setAnim(0, 0);
                  }
                  break;
               case 190:
               case 191:
               case 192:
               case 193:
               case 194:
               case 195:
               case 196:
                  if (Game.isKeyMaskActive(16416, false) && Actor.playerLinkActor.state == 1 && super.params[15] >= 5) {
                     this.setAnim(201, 128);
                     super.params[26] = 0;
                     super.params[15] = super.params[15] - 5;
                     Actor.playerLinkActor.state = 0;
                  } else if (this.hasAnimationCompleted() && Actor.playerLinkActor.state == 0) {
                     this.setAnim(0, 0);
                  }
                  break;
               case 197:
               case 198:
                  super.params[26]++;
                  if (Game.isKeyMaskActive(16416, false) && super.params[26] <= 8 && super.params[15] >= 5) {
                     this.setAnim(201, 128);
                     super.params[26] = 0;
                     super.params[15] = super.params[15] - 5;
                     Actor.playerLinkActor.state = 0;
                  }

                  if (this.hasAnimationCompleted()) {
                     this.setAnim(0, 0);
                  }
                  break;
               case 199:
                  if (Game.isKeyMaskActive(16416, false)) {
                     this.setAnim(201, 142);
                     super.params[26] = 0;
                     super.params[15] = super.params[15] - 5;
                  }

                  if (this.hasAnimationCompleted()) {
                     this.setAnim(0, 0);
                  }
                  break;
               case 201:
               case 202:
                  if (Game.isKeyMaskActive(16416, false) && super.params[15] >= 5) {
                     super.params[26] = 1;
                  }

                  if (this.hasAnimationCompleted()) {
                     if (super.params[26] == 1) {
                        this.setAnim(202, 14);
                        super.params[26] = 0;
                        super.params[15] = super.params[15] - 5;
                     } else {
                        this.setAnim(203, 142);
                     }
                  }
                  break;
               case 203:
                  if (this.hasAnimationCompleted()) {
                     this.setAnim(0, 0);
                  }
                  break;
               case 240:
                  if (this.isPressingBackward(true)) {
                     this.setAnim(239, 0);
                     super.pathSpeedFixed = 896;
                  }

                  if (this.isPressingForward(true)) {
                     this.reverseFacing();
                  }

                  if (!this.isOnPathFlag2048() || Game.isKeyMaskActive(2944, true)) {
                     this.setPlayerState(16, 0);
                     this.setAnim(9, 32);
                  }
            }

            if (Game.findContainingLevelRegion(this) >= 0) {
               if (Math.abs(this.getSignedSpeed()) < 3360) {
                  int var25 = this.getSignedSpeed() * 90 / 100;
                  this.setFacingRelativeSpeed(this.isFollowingPath() ? Math.abs(var25) : var25, (super.drawFlags & 1) == 0);
               }

               this.updateTimedRegionCountdown();
            } else {
               super.params[20] = 20000;
            }
         }
      }
   }

   public final void reverseFacing() {
      super.drawFlags ^= 1;
      super.pathForward = !super.pathForward;
      this.updateBoundingBox();
      if (this.isFollowingPath()) {
         this.updatePathSlopeAcceleration();
         if (super.stateArg == 2) {
            int var1 = this.selectPathAnimation(this.getAnim());
            this.setAnim(var1);
            this.updateBoundingBox();
            super.stateArg = 0;
            super.pathForward = !super.pathForward;
         }
      }
   }

   private void handlePathControls() {
      if ((Actor.getPathFlags(super.pathIndex) & 8192) != 0) {
         this.setAnim(6, 14);
         this.setFacingFlipped(super.velX < 0);
         return;
      } else {
         this.handleGroundControls();
      }
   }

   public final boolean resolveMovementStep() {
      int var1 = super.xFixed / 4096;
      int var2 = (super.yFixed + 512) / 4096;
      if (this.isFollowingPath()) {
         if (Actor.tryAdvancePathSegment(super.pathXFixed, super.pathYFixed, super.pathIndex, super.pathSegmentIndex, super.pathForward, false)) {
            super.pathSpeedFixed = Actor.adjustSpeedForSegmentTransition(super.pathIndex, super.pathSegmentIndex, super.pathSpeedFixed, super.pathForward);
            if (super.pathSpeedFixed < 0) {
               super.pathSpeedFixed = -super.pathSpeedFixed;
            }

            super.pathSegmentIndex = (short)Actor.scratchInts[0];
            if ((super.state & -2147483648) == 0) {
               if ((Actor.getPathFlags(super.pathIndex) & 15) == 1 && (Actor.getSegmentFlags(super.pathIndex, super.pathSegmentIndex) & 4096) == 0) {
                  this.setPlayerState(2, super.stateArg);
               } else {
                  this.setPlayerState(1, super.stateArg);
               }
            }

            this.updatePathSlopeAcceleration();
            super.pathXFixed = Actor.scratchInts[1];
            super.pathYFixed = Actor.scratchInts[2];
            super.xFixed = super.pathXFixed;
            super.yFixed = super.pathYFixed;
            return false;
         }
      } else {
         if (this.resolveGroundContact()) {
            return true;
         }

         if (this.checkLethalTileContact()) {
            return false;
         }
      }

      switch (super.state) {
         case 1:
         case 2:
            if (super.pathIndex >= 0 && !Actor.isWithinSegmentBounds(super.pathXFixed, super.pathYFixed, super.pathIndex, super.pathSegmentIndex)) {
               int var3 = super.stateArg;
               this.setPlayerState(16, 0);
               super.params[4] = 0;
               super.pathIndex = -1;
               Actor.pathSegmentTagFilter = -1;
               if (super.velY > 0 && var3 != 2) {
                  if (super.velX < 0) {
                     super.drawFlags |= 1;
                  } else {
                     super.drawFlags &= -2;
                  }
               }

               if (Actor.isCollisionCodeOne(Game.getCollisionTileCode(var1, var2))) {
                  this.setPlayerState(0, 0);
                  super.yFixed = (var2 << 12) - 256;
                  super.velY = 0;
               }

               return false;
            }
         default:
            return true;
      }
   }

   public final boolean resolveGroundContact() {
      if (super.state == 7) {
         return true;
      } else {
         boolean var1 = this.resolveTileCollisions();
         if (super.state == 0) {
            byte[] var2;
            if ((var2 = super.tileCollisionResults[2])[0] == 0) {
               if (Game.isAlternateModeStage(Game.levelIndex) && getBaseAnimationId(this.getAnim()) == 182) {
                  return false;
               }

               this.setPlayerState(16, 0);
               int var4;
               if ((var4 = getBaseAnimationId(this.getAnim())) != 6 && var4 != 7) {
                  this.setAnim(9, 0);
               }

               return true;
            }

            short var5 = 256;
            if (super.type == 196608 && super.state == 0 && super.velY == 0) {
               var5 = 1024;
            }

            super.yFixed = ((super.yFixed + super.bbox[3] + var5 >> 8) / 16 << 8 << 4) - 256 - super.bbox[3];
            if (hasAbilityFlag(2) && (this.getAnim() == 2 || this.getAnim() == 0)) {
               Player var6;
               byte[] var7;
               int var9 = (var7 = (var6 = this).tileCollisionResults[2])[0] & 15;
               if (var6.isPressingBackward(false)) {
                  var9 = 0;
               }

               if (var9 >= 2) {
                  boolean var10000;
                  label61: {
                     byte[] var10 = var7;
                     byte var12;
                     int var13;
                     if ((var13 = (var12 = var10[0]) & 15) >= 2) {
                        byte var14;
                        byte var15;
                        if ((var6.drawFlags & 1) == 0) {
                           var14 = var10[var13];
                           var15 = var10[var13 - 1];
                        } else {
                           var14 = var10[1];
                           var15 = var10[2];
                        }

                        if (Actor.isCollisionCodeZero(var14) && Actor.isCollisionCodeOne(var15)) {
                           if (var6.type == 196608) {
                              var6.setAnim(10, 0);
                           }

                           var10000 = true;
                           break label61;
                        }
                     }

                     var10000 = false;
                  }

                  if (var10000) {
                     var6.setAnim(10, 0);
                     var10000 = true;
                     return var1;
                  }
               }

               boolean var16 = false;
            }
         }

         return var1;
      }
   }

   public final int selectPathAnimation(int var1) {
      Actor.scratchInts[0] = super.drawFlags;
      if (super.pathIndex >= 0 && super.pathSegmentIndex >= 0) {
         int var2;
         if ((var2 = getBaseAnimationId(var1)) != 2
            && var2 != 3
            && var2 != 4
            && var2 != 6
            && var2 != 69
            && var2 != 10
            && var2 != 11
            && var2 != 82
            && var2 != 95
            && var2 != 108
            && var2 != 134
            && var2 != 121
            && var2 != 147) {
            return var2;
         } else {
            Actor.loadSegmentEndpoints(super.pathIndex, super.pathSegmentIndex);
            boolean var3 = (Actor.getSegmentFlags(super.pathIndex, super.pathSegmentIndex) & 32768) != 0;
            boolean var4 = (Actor.getSegmentFlags(super.pathIndex, super.pathSegmentIndex) & 256) != 0;
            boolean var5 = (super.drawFlags & 1) == 0;
            int var6 = Math.abs(Actor.segmentStartXFixed - Actor.segmentEndXFixed) >> 8;
            int var7 = Math.abs(Actor.segmentStartYFixed - Actor.segmentEndYFixed) >> 8;
            int var8 = 2;
            int var9 = Actor.getSegmentOrientationCode(super.pathIndex, super.pathSegmentIndex);
            if (var4) {
               Player var10;
               boolean var11 = (Actor.getSegmentFlags((var10 = this).pathIndex, var10.pathSegmentIndex) & 15) == 1;
               Actor.loadSegmentEndpoints(var10.pathIndex, var10.pathSegmentIndex);
               int var12 = Actor.getSegmentOrientationCode(var10.pathIndex, var10.pathSegmentIndex);
               boolean var13 = (var10.drawFlags & 1) == 0;
               int var14 = Math.abs(Actor.segmentStartYFixed - Actor.segmentEndYFixed);
               int var15 = Math.min(Actor.segmentStartYFixed, Actor.segmentEndYFixed);
               int var16 = Math.max(Actor.segmentStartYFixed, Actor.segmentEndYFixed);
               boolean var17 = var10.velY >= 0;
               boolean var18 = var10.isOnSegmentFlag512();
               int var19 = 0;
               switch (var12) {
                  case 1:
                  case 3:
                     if (var11) {
                        if (var17) {
                           if (!var13) {
                              if (var18) {
                                 var19 = 154 + Math.abs(var10.yFixed - var15) * 6 / var14;
                              } else {
                                 var19 = 128 + Math.abs(var10.yFixed - var15) * 6 / var14;
                              }
                           } else if (var18) {
                              var19 = 148 + Math.abs(var10.yFixed - var15) * 5 / var14;
                           } else {
                              var19 = 122 + Math.abs(var10.yFixed - var15) * 5 / var14;
                           }
                        } else if (!var13) {
                           if (var18) {
                              var19 = 135 + Math.abs(var10.yFixed - var16) * 6 / var14;
                           } else {
                              var19 = 109 + Math.abs(var10.yFixed - var16) * 6 / var14;
                           }
                        } else if (var18) {
                           var19 = 141 + Math.abs(var10.yFixed - var16) * 5 / var14;
                        } else {
                           var19 = 115 + Math.abs(var10.yFixed - var16) * 5 / var14;
                        }
                     } else if (!var13) {
                        if (var18) {
                           var19 = 83 + Math.abs(var10.yFixed - var16) * 6 / var14;
                        } else {
                           var19 = 96 + Math.abs(var10.yFixed - var16) * 6 / var14;
                        }
                     } else if (var18) {
                        var19 = 89 + Math.abs(var10.yFixed - var15) * 5 / var14;
                     } else {
                        var19 = 102 + Math.abs(var10.yFixed - var15) * 5 / var14;
                     }
                     break;
                  case 2:
                  case 4:
                     if (var11) {
                        if (var17) {
                           if (var13) {
                              if (var18) {
                                 var19 = 154 + Math.abs(var10.yFixed - var15) * 6 / var14;
                              } else {
                                 var19 = 128 + Math.abs(var10.yFixed - var15) * 6 / var14;
                              }
                           } else if (var18) {
                              var19 = 148 + Math.abs(var10.yFixed - var15) * 5 / var14;
                           } else {
                              var19 = 122 + Math.abs(var10.yFixed - var15) * 5 / var14;
                           }
                        } else if (var13) {
                           if (var18) {
                              var19 = 135 + Math.abs(var10.yFixed - var16) * 6 / var14;
                           } else {
                              var19 = 109 + Math.abs(var10.yFixed - var16) * 6 / var14;
                           }
                        } else if (var18) {
                           var19 = 141 + Math.abs(var10.yFixed - var16) * 5 / var14;
                        } else {
                           var19 = 115 + Math.abs(var10.yFixed - var16) * 5 / var14;
                        }
                     } else if (var13) {
                        if (var18) {
                           var19 = 83 + Math.abs(var10.yFixed - var16) * 6 / var14;
                        } else {
                           var19 = 96 + Math.abs(var10.yFixed - var16) * 6 / var14;
                        }
                     } else if (var18) {
                        var19 = 89 + Math.abs(var10.yFixed - var15) * 5 / var14;
                     } else {
                        var19 = 102 + Math.abs(var10.yFixed - var15) * 5 / var14;
                     }
               }

               return var19;
            } else {
               if (var6 == 0) {
                  var8 = 2;
                  if (var3) {
                     var8 = 7;
                  }
               } else {
                  if (var7 <= var6) {
                     var8 = 0;
                  } else if (var7 <= var6 << 1) {
                     var8 = 1;
                  }

                  if (var8 < 0) {
                     var8 = 1 / 0;
                  }

                  switch (var9) {
                     case 1:
                     case 3:
                        if (var3) {
                           var8 += 5;
                        }

                        var8 = 9 - var8;
                        break;
                     case 2:
                     case 4:
                        if (var3) {
                           var8 += 5;
                        }
                  }
               }

               if (var2 != 10 && var2 != 11) {
                  if (var8 != 0 && var8 != 9) {
                     if (!var5) {
                        var8 = 9 - var8;
                     }

                     switch (var2) {
                        case 2:
                           return var8 + 17 - 1;
                        case 3:
                           return var8 + 26 - 1;
                        case 4:
                        case 6:
                           return var8 + 35 - 1;
                        case 69:
                           return var8 + 70 - 1;
                        default:
                           return var2;
                     }
                  } else {
                     return var2;
                  }
               } else if (var5) {
                  if (var9 != 2 && var9 != 4) {
                      return 10;
                  } else {
                      return 11;
                  }
               } else {
                  if (var9 != 2 && var9 != 4) {
                      return 11;
                  } else {
                      return 10;
                  }
               }
            }
         }
      } else {
         return var1;
      }
   }

   public final boolean tryAttachToPath() {
      if (super.velY == 0 && super.velX == 0) {
         return false;
      } else if (super.state == 16 && super.velY < 0 && this.getAnim() != 6 && Math.abs(super.velX) < 896) {
         return false;
      } else {
         int var1 = -1;
         int var2 = -1;
         boolean var3 = (super.drawFlags & 1) == 0;
         int var4 = super.xFixed;
         int var5 = super.yFixed;
         int var6 = Actor.pathSegmentTagFilter;

         for (int var7 = 0; var7 < Actor.pathCount; var7++) {
            int var8;
            if (((var8 = Actor.getPathFlags(var7)) & 16384) != 16384
               && Actor.pointInRect(var4, var5, Actor.pathData[var7][2], Actor.pathData[var7][3], Actor.pathData[var7][4], Actor.pathData[var7][5])) {
               boolean var9 = (Actor.getPathFlags(var7) & 2048) != 0;
               if ((Actor.getPathFlags(var7) & 4096) == 0 || Math.abs(super.velX / 3) >= Math.abs(super.velY) && Math.abs(super.velX) >= 3449) {
                  boolean var11 = (var8 & 15) == 1;

                  for (int var12 = 0; var12 < Actor.pathData[var7][1]; var12++) {
                     int var13;
                     if (((var13 = Actor.getSegmentFlags(var7, var12)) & 32768) == 0) {
                        if (var9) {
                           Actor.loadSegmentEndpoints(var7, var12);
                           if (super.velY > 0
                              && Actor.rectsOverlap(
                                 super.xFixed,
                                 super.yFixed + super.bbox[1],
                                 super.xFixed,
                                 super.yFixed + super.bbox[3],
                                 Actor.segmentStartXFixed < Actor.segmentEndXFixed ? Actor.segmentStartXFixed : Actor.segmentEndXFixed,
                                 Actor.segmentStartYFixed < Actor.segmentEndYFixed ? Actor.segmentStartYFixed : Actor.segmentEndYFixed,
                                 Actor.segmentStartXFixed > Actor.segmentEndXFixed ? Actor.segmentStartXFixed : Actor.segmentEndXFixed,
                                 Actor.segmentStartYFixed > Actor.segmentEndYFixed ? Actor.segmentStartYFixed : Actor.segmentEndYFixed
                              )) {
                              Actor.scratchInts[0] = super.xFixed;
                              Actor.scratchInts[1] = Actor.segmentStartYFixed;
                              var1 = var7;
                              var2 = var12;
                              break;
                           }
                        } else {
                           if ((var13 & 256) != 0) {
                              switch (Actor.getSegmentOrientationCode(var7, var12)) {
                                 case 1:
                                 case 3:
                                    int var16 = Math.abs(super.xFixed - Actor.segmentStartXFixed) > Math.abs(super.xFixed - Actor.segmentEndXFixed)
                                       ? Actor.segmentStartXFixed
                                       : Actor.segmentEndXFixed;
                                    if (var3 && super.xFixed > var16) {
                                       continue;
                                    }
                                    break;
                                 case 2:
                                 case 4:
                                    if (!var3) {
                                       int var15 = Math.abs(super.xFixed - Actor.segmentStartXFixed) > Math.abs(super.xFixed - Actor.segmentEndXFixed)
                                          ? Actor.segmentStartXFixed
                                          : Actor.segmentEndXFixed;
                                       if (super.xFixed < var15) {
                                          continue;
                                       }
                                    }
                              }

                              if (Math.abs(super.velX / 3) < Math.abs(super.velY) || Math.abs(super.velX) < 3017) {
                                 continue;
                              }
                           }

                           if ((
                                 !var11
                                    || (var13 & 4096) != 0
                                    || var6 < 0
                                    || (Actor.getSegmentFlags(var7, var12) & 15) == var6
                                    || excludedPathSegmentKey >> 16 != var7
                              )
                              && (excludedPathSegmentKey < 0 || excludedPathSegmentKey != (var7 << 16 | var12))
                              && Actor.findMovementSegmentIntersection(var4, var5, var7, var12, super.velX, super.velY)) {
                              var1 = var7;
                              var2 = var12;
                              break;
                           }
                        }
                     }
                  }

                  if (var1 >= 0) {
                     break;
                  }
               }
            }
         }

         if (var1 >= 0) {
            int var17 = super.state;
            Actor.pathSegmentTagFilter = -1;
            super.pathIndex = (short)var1;
            super.pathSegmentIndex = (short)var2;
            super.xFixed = Actor.scratchInts[0];
            super.yFixed = Actor.scratchInts[1];
            super.pathForward = (super.drawFlags & 1) == 0;
            this.projectVelocityOntoPath(super.pathIndex, super.pathSegmentIndex, super.velX, super.velY, (super.drawFlags & 1) == 0);
            super.pathSpeedFixed = Actor.scratchInts[0];
            this.updatePathSlopeAcceleration();
            Actor.loadSegmentEndpoints(var1, 0);
            if (Actor.segmentStartXFixed > Actor.segmentEndXFixed) {
               super.pathForward = !super.pathForward;
            }

            boolean var18 = Actor.segmentStartXFixed > Actor.segmentEndXFixed;
            Actor.loadSegmentEndpoints(var1, var2);
            if (var18 != Actor.segmentStartXFixed > Actor.segmentEndXFixed) {
               super.pathForward = !super.pathForward;
            }

            boolean var19 = false;
            if ((Actor.getPathFlags(super.pathIndex) & 8192) != 0) {
               super.pathForward = this.getPathTraversalDirection(super.pathIndex, super.pathSegmentIndex);
               var19 = true;
            }

            if (this.requiresSlopeMotion()) {
               this.setAnim(2, 0);
            }

            if ((super.state & -2147483648) == 0) {
               if ((Actor.getPathFlags(super.pathIndex) & 15) == 1 && (Actor.getSegmentFlags(super.pathIndex, super.pathSegmentIndex) & 4096) == 0) {
                  this.setPlayerState(2, 0);
               } else {
                  this.setPlayerState(1, 0);
               }

               if (var17 == 16 && !this.requiresSlopeMotion() && !var19) {
                  this.updateLandingAnimation();
               }
            }

            super.pathXFixed = super.xFixed;
            super.pathYFixed = super.yFixed;
            super.velY = 0;
            if (this.isOnSegmentFlag512()) {
               if (super.pathSpeedFixed < 1344) {
                  super.pathSpeedFixed = 1344;
               }

               this.setAnim(69, 14);
            } else if (this.isOnPathFlag2048()) {
               this.setAnim(240, 0);
            }

            return true;
         } else {
            return false;
         }
      }
   }

   private boolean selectMoveAnimationBySpeed(int var1, boolean var2) {
      if (var1 < 0) {
         var1 = -var1;
      }

      if (getBaseAnimationId(this.getAnim()) == 6) {
         return false;
      } else {
         if (var1 >= 4928) {
            this.setAnim(4, 14);
         } else if (var1 >= 1792) {
            this.setAnim(3, 14);
         } else if (var1 >= 448) {
            this.setAnim(2, 14);
         } else {
            if (var2) {
                this.setAnim(0, 0);
            } else {
               return false;
            }

         }

         return true;
      }
   }

   private void updateLandingAnimation() {
      int var1 = this.getSignedSpeed();
      this.setAnim(getBaseAnimationId(this.getAnim()), 0);
      Actor.pathSegmentTagFilter = -1;
      this.updateBoundingBox();
      if (this.isPressingBackward(true) && this.getAnim() != 182 && this.getAnim() != 181) {
         this.setAnim(2, 14);
         if (Math.abs(var1) < 448) {
            this.setFacingRelativeSpeed(448, true);
            var1 = 448;
         }

         this.selectMoveAnimationBySpeed(var1, false);
         return;
      } else if (!hasAbilityFlag(2) || this.getAnim() != 9 && this.getAnim() != 8) {
         if (this.getAnim() != 8
               && this.getAnim() != 3
               && this.getAnim() != 4
               && this.getAnim() != 2
               && this.getAnim() != 69
               && this.getAnim() != 10
               && this.getAnim() != 11
            || !this.selectMoveAnimationBySpeed(var1, false)) {
            if (this.getAnim() != 9 && this.getAnim() != 8 && this.getAnim() != 6) {
               if (this.getAnim() == 181) {
                  this.setAnim(182, 128);
                  Game.startCameraShake(3, 3, 7);
                  return;
               } else {
                  if (this.getAnim() == 9) {
                     this.setAnim(0, 0);
                  }

                  if (this.getAnim() == 173) {
                     this.setAnim(174, 128);
                     return;
                  }
               }
            } else if (hasAbilityFlag(1)) {
               this.setAnim(174, 128);
               return;
            } else {
               this.setAnim(0, 128);
               return;
            }
         }
      } else {
         this.setAnim(4, 14);
         this.selectMoveAnimationBySpeed(var1, true);
      }
   }

   private void applyMeteredSpeedBoost(int var1) {
      if (hasAbilityFlag(2)) {
         if (var1 > this.maxMoveSpeedFixed) {
            this.maxMoveSpeedFixed = var1;
         }

         super.params[15]--;
         if (super.params[15] <= 0 && var1 == 7168) {
            Game.cameraCatchupLatched = false;
            super.params[15] = 0;
         } else {
            int var2 = this.isFollowingPath() ? super.pathSpeedFixed : super.velX;
            if (Game.cameraCatchupXFixed8 == 0 && !Game.cameraCatchupLatched) {
               Game.cameraCatchupElapsedMs = 0;
               Game.cameraCatchupXFixed8 = super.xFixed;
               Game.cameraCatchupLatched = true;
            }

            if (Math.abs(var2) < var1) {
               if ((super.drawFlags & 1) == 0) {
                  var2 = var1;
               } else {
                  var2 = -var1;
               }
            }

            if (this.isFollowingPath()) {
               super.pathSpeedFixed = Math.abs(var2);
            } else {
               super.velX = var2;
            }

            if (Game.isKeyMaskActive(16416, false)) {
               Actor.spawnAnimatedActor(1073741824, 3, 0, super.xFixed >> 8, super.yFixed >> 8, 30, super.drawFlags);
               Game.playGameSound(1, -1, false);
            }
         }
      }
   }

   public final void dropUntilGroundContact(int var1) {
      if (!(super.state != 0 && !this.isFollowingPath())) {
          return;
      }
      int var2 = this.getAnim();
      super.yFixed -= 4096;
      this.setPlayerState(16, 0);
      this.setAnim(9, 0);
      super.velY = 16384;
      while (super.state == 16 && super.velY > 0) {
            this.moveWithCollisionChecks();
            this.updateActor();
         }
      this.setAnim(var2, 0);
   }

   final void freezeControlUpdate() {
      super.params[10] = 1;
   }

   final void resumeControlUpdate() {
      super.params[10] = 0;
   }

   static void moveToTaskActorPosition(int var0) {
      Actor.player.xFixed = Game.taskActors[var0].xFixed;
      Actor.player.yFixed = Game.taskActors[var0].yFixed;
   }

   final void onActorInteraction(Actor var1, int var2) {
      if (!Game.isDebugFlagSet(4)) {
         if (super.attachedActor != null && super.attachedActor.type == 45) {
            super.attachedActor.setAnim(2, 0);
            super.attachedActor.state = 8;
            clearInputBlock();
            Actor.player.attachedActor = null;
         }

         if (super.params[25] > 0 && var1.type == 65542) {
            var1.onActorInteraction(Actor.player, 0);
         } else if (super.state != 20) {
            if (var2 == 5) {
               this.startDeathSequence();
            } else if (super.params[17] <= 0) {
               super.params[17] = 25;
               if (!this.scatterRingsOrUseProtection(super.xFixed, super.yFixed, 0)) {
                  super.params[18] = 1;
                  super.params[17] = 0;
                  if (this.z()) {
                     return;
                  }
               }

               super.params[22] = super.params[22] - (super.params[22] - 2000 >> 2);
               if (Math.abs(this.getSignedSpeed()) < 2688) {
                  this.setFacingRelativeSpeed(2688, false);
               } else {
                  this.setFacingRelativeSpeed(2688, true);
               }

               this.setAnim(79, 142);
               super.velY = -2688;
               this.setPlayerState(19, 0);
            }
         }
      }
   }

   final boolean z() {
      if (super.params[18] != 0) {
         this.setAnim(80, 128);
         Game.playGameSound(1, -1, false);
         this.setPlayerState(20, 0);
         super.attachedActor = null;
         return true;
      } else {
         return false;
      }
   }

   private boolean checkLethalTileContact() {
      if ((super.tileCollisionResults[2][0] & 32) != 0) {
         this.startDeathSequence();
         return true;
      } else {
         return false;
      }
   }

   private void startDeathSequence() {
      Game.actorScanFrameInterval = 1;
      this.setAnim(80, 128);
      this.setPlayerState(20, 0);
      super.attachedActor = null;
      Game.playGameSound(1, -1, false);
   }

   public final boolean scatterRingsOrUseProtection(int var1, int var2, int var3) {
       if (super.params[24] == 1 && var3 <= 0) {
           super.params[24] = 0;
           return true;
       } else if (super.params[13] == 0 && var3 <= 0) {
           return false;
       } else {
           if (super.params[13] > 0 && Actor.suppressRingSpawnSoundFlag != 1) {
               Game.playGameSound(1, -1, false);
               Actor.suppressRingSpawnSoundFlag = 0;
           }
           int var4;
           if (var3 <= 0) {
               var4 = super.params[13];
           } else {
               var4 = var3;
           }
           int var5 = var4 / 5;
           if (var4 % 5 > 5) {
               var5++;
           }
           if (var5 == 0) {
               var5 = 1;
           }
           if (var5 > 3) {
               var5 = 3;
           }
           if (var3 == 0) {
               var5 = 1;
           }
           int var6 = 0;
           for (int var7 = 0; var7 < var5; var7++) {
               short[] var8;
               (var8 = new short[3])[0] = 0;
               var8[1] = 8;
               var8[2] = 10;
               int var9 = 10 * GameLib.sin((var6 << 8) / 360);
               int var10 = 10 * GameLib.cos((var6 << 8) / 360);
               int var11;
               if (var3 <= 0) {
                   var11 = var2 - 5120;
               } else {
                   var11 = var2;
               }
               allocateCollisionResultsForNextActor = 1;
               Actor var12 = Actor.createDynamicActor(65543, 6, var1 >> 8, var11 >> 8, var8);
               if (var3 != 0) {
                   var12.uniqueId = 29998;
               } else {
                   var12.uniqueId = 29999;
               }
               scatteredRingRecoveryCount = super.params[13];
               var12.params[2] = 1;
               var12.tileCollisionFlags = 123;
               var12.drawFlags |= 1073741824;
               var12.velX = var9;
               if (var5 == 1) {
                   var12.velY = -var10;
               } else {
                   var12.velY = var10;
               }
               var12.activate();
               var6 += 120;
           }
           if (var3 <= 0) {
               super.params[13] = 0;
           }
           return true;
       }
   }

   final void drawActor() {
      if ((super.drawFlags & 8388608) != 0) {
          return;
      }
      if (super.params[25] > 0) {
            super.sprite.setPalette(1);
         } else {
            super.sprite.setPalette(0);
         }
      if (super.params[17] % 2 == 0) {
            super.drawActor();
            if (hasAbilityFlag(2) && Game.cameraCatchupLatched && Game.isKeyMaskActive(16416, true)) {
               Player var1 = Actor.player;
               Game.sprites[3]
                  .paintAFrame(
                     GameLib.graphics,
                     0,
                     Game.frameCounter % var1.sprite.getAFrameCount(0),
                     (var1.xFixed >> 8) - Game.cameraX,
                     (var1.yFixed >> 8) - Game.cameraY,
                     var1.drawFlags,
                     0,
                     0
                  );
            }
         }
   }

   public final void handleActorContactMode(Actor var1, int var2, int var3) {
      switch (var2) {
         case 1:
            Actor.player.updateLandingAnimation();
            super.attachedActor = var1;
            if (var1.type == 47) {
               super.yFixed = var1.bbox[1] - 256;
            } else {
               super.yFixed = var1.yFixed + var1.bbox[1] - 256;
            }

            if (super.state == 19) {
               this.setAnim(0, 0);
            }

            this.setPlayerState(3, 0);
            super.velY = 0;
            return;
         case 4:
            this.setPlayerState(11, var3);
            this.setAnim(233, 0);
            this.setFacingRelativeSpeed(1, true);
            pendingInteractionActor = var1;
      }
   }

   public static void blockInputKeys(int var0, int var1) {
      disabledKeyMask = var0;
      disabledKeyFramesRemaining = -1;
   }

   public static void clearInputBlock() {
      disabledKeyMask = 0;
      disabledKeyFramesRemaining = 0;
   }

   private void updateTimedRegionCountdown() {
       if (Game.pausePlayerMeterDrain) {
           return;
       }
       super.params[20] -= (GameLib.frameDeltaMs << 1) / 3;
       if (super.params[20] < 0) {
           super.params[20] = 0;
           Game.playGameSound(1, -1, false);
           this.setAnim(80, 128);
           this.setPlayerState(20, 0);
           super.attachedActor = null;
       }
   }

   private int launchAimedActor() {
      aimTarget = this.findNearestDirectionalTarget(true, false);
      int var1 = (super.drawFlags & 1) == 0 ? 0 : GameLib.ANGLE_180;
      if (aimTarget != null) {
         if (Actor.approxDistance(super.xFixed - aimTarget.xFixed, super.yFixed - aimTarget.yFixed) <= 12288) {
            return -1;
         }

         var1 = GameLib.atan2(aimTarget.xFixed - super.xFixed, super.yFixed - aimTarget.yFixed);
      }

      int var10001 = Actor.playerLinkActor.params[4];
      int var3 = var1;
      boolean var4 = false;
      int var5 = var10001;
      if (var5 > 6) {
         var5 = 6;
      }

      Actor.playerLinkActor.setAnim(0 + Actor.getLinkAngleIndex(var3), 0);
      int var7 = 14336 + var5 * 768;
      Actor.playerLinkActor.drawFlags &= -2;
      Actor.playerLinkActor.drawFlags = Actor.playerLinkActor.drawFlags | super.drawFlags & 1;
      Actor.playerLinkActor.velX = var7 * GameLib.sin(var3) >> 8;
      Actor.playerLinkActor.velY = -var7 * GameLib.cos(var3) >> 8;
      Actor.playerLinkActor.params[3] = var3;
      Actor.playerLinkActor.xFixed = super.xFixed;
      Actor.playerLinkActor.yFixed = super.yFixed + super.bbox[3];
      Actor.playerLinkActor.state = 1;
      Actor.playerLinkActor.drawFlags &= -8388609;
      Actor.playerLinkActor.drawFlags |= 33554432;
      Actor.playerLinkActor.updateBoundingBox();
      return var1;
   }

   private Actor findNearestDirectionalTarget(boolean var1, boolean var2) {
      Actor var3 = null;
      int var4 = 32768;
      Actor.scratchInts[0] = 32768;
      boolean var5 = false;
      boolean var6 = (super.drawFlags & 1) == 0;
      if (!var1) {
         var6 = !var6;
      }

      for (int var7 = 0; var7 < Game.activeActorCount; var7++) {
         Actor var8;
         if (((var8 = Game.activeActors[var7]).flags & 262144) != 0
            && (var2 ? var8.yFixed - super.yFixed >= 512 : var8.yFixed - super.yFixed <= 512)
            && (var6 ? var8.xFixed >= super.xFixed : var8.xFixed <= super.xFixed)) {
            int var9 = Actor.approxDistance(super.xFixed - var8.xFixed, super.yFixed - var8.yFixed);
            int var10 = -9999;
            if (Game.activeCameraRegionActor != null) {
               if (var6) {
                  var10 = Actor.approxDistance(super.xFixed - Game.activeCameraRegionActor.bbox[2], 0);
               } else {
                  var10 = Actor.approxDistance(super.xFixed - Game.activeCameraRegionActor.bbox[0], 0);
               }
            }

            if (var9 <= 32768 && (var10 == -9999 || var9 <= var10) && (var3 == null || var3 != null && var9 < var4)) {
               var4 = var9;
               var3 = var8;
               Actor.scratchInts[0] = var9;
            }
         }
      }

      return var3;
   }

   private void updateComboAnimation(boolean var1) {
      if (super.attachedActor != null && !super.attachedActor.overlapsActorWithVerticalAdjustment(this, false)) {
         super.attachedActor = null;
         this.setPlayerState(16, 0);
         return;
      } else if (var1) {
         lastComboPressFrame = 0;
         comboPressWithinWindow = false;
         return;
      } else {
         if (Game.isKeyMaskActive(16416, false)) {
            comboPressWithinWindow = Game.frameCounter - lastComboPressFrame < 6;
            lastComboPressFrame = Game.frameCounter;
         } else {
            if (Game.hasNewKeyInput(false)) {
               lastComboPressFrame = 0;
            }

            comboPressWithinWindow = false;
         }

         boolean var2 = false;
         boolean var3 = comboPressWithinWindow || Game.frameCounter - lastComboPressFrame < 3;
         switch (this.getAnim()) {
            case 226:
               this.setFacingRelativeSpeed(512, true);
               super.params[27] = 2;
               if (this.hasAnimationCompleted()) {
                  if (var3) {
                     this.setAnim(227, 0);
                  } else {
                     var2 = true;
                  }
               }
               break;
            case 227:
               this.setFacingRelativeSpeed(512, true);
               super.params[27] = 2;
               if (this.hasAnimationCompleted()) {
                  if (var3) {
                     if (this.findNearestDirectionalTarget(true, false) != null && GameLib.randomInt() % 2 == 0) {
                        this.setAnim(229, 0);
                     } else {
                        this.setAnim(228, 0);
                     }
                  } else {
                     var2 = true;
                  }
               }
               break;
            case 228:
            case 229:
               this.setFacingRelativeSpeed(512, true);
               super.params[27] = 5;
               if (this.hasAnimationCompleted()) {
                  var2 = true;
               }
               break;
            case 230:
               if (this.hasAnimationCompleted()) {
                  this.previousState = 0;
                  this.previousStateArg = 0;
                  if (var3) {
                     this.setAnim(231, 0);
                  } else {
                     var2 = true;
                  }
               }
               break;
            case 231:
               if (this.hasAnimationCompleted()) {
                  this.previousState = 0;
                  this.previousStateArg = 0;
                  if (var3) {
                     this.setAnim(232, 0);
                  } else {
                     var2 = true;
                  }
               }
               break;
            case 232:
               if (this.hasAnimationCompleted()) {
                  this.previousState = 0;
                  this.previousStateArg = 0;
                  var2 = true;
               }
         }

         if (var2) {
            lastComboPressFrame = 0;
            comboPressWithinWindow = false;
         }

         if (var2) {
            if (this.previousState == 11) {
               this.previousState = 0;
               this.previousStateArg = 0;
            }

            this.setPlayerState(this.previousState, this.previousStateArg);
            this.setAnim(0, 0);
         }
      }
   }
}
