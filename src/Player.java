final class Player extends Actor {
   private int ah;
   private int ai;
   private int aj;
   private static int ak;
   static int ab;
   static int ac = -1;
   static int ad;
   static int ae;
   private static Actor al;
   private static Actor am;
   public static int af = 0;
   public static int ag = 0;
   private static int an;
   private static boolean ao;

   static boolean v(int var0) {
      if ((ab & var0) != 0) {
          return true;
      } else {
          return false;
      }
   }

   static void j() {
      ac = -1;
      ad = 0;
      al = null;
      ab = 0;
   }

   final void a(int var1, int var2, int var3, boolean var4, int var5) {
      super.bbox = new int[4];
      super.state = 0;
      super.q = 0;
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
      super.I |= 4;
      super.I &= -9;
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
      if (Actor.E == null) {
         Actor.E = new Actor();
      }

      Game.addLevelActor(this);
      this.m();
      if (var5 == 0) {
         ab = 10;
      } else {
         ab = 5;
      }

      super.H = new byte[3][8];
   }

   public final boolean D() {
      if (super.state == 1 || super.state == 2) {
          return true;
      } else {
          return false;
      }
   }

   private boolean P() {
      if (super.P < 0) {
          return false;
      } else {
          if (this.D() && (Actor.f(super.P, super.Q) & 512) != 0) {
              return true;
          } else {
              return false;
          }
      }
   }

   final boolean E() {
      if ((Actor.f(super.P, super.Q) & 256) != 0) {
          return true;
      } else {
          return false;
      }
   }

   final boolean F() {
       int var1 = super.Q;
       if (super.T) {
           var1++;
       } else {
           var1--;
       }
       if (!(var1 >= 0 && var1 < Actor.s(super.P))) {
           return false;
       } else {
           if ((Actor.f(super.P, var1) & 256) != 0) {
               return true;
           } else {
               return false;
           }
       }
   }

   private boolean Q() {
      if (this.D() && (Actor.r(super.P) & 2048) != 0) {
          return true;
      } else {
          return false;
      }
   }

   public final void G() {
      int var1 = (super.P << 16) + super.Q;
      this.d(super.U, 0);
      if (var1 == (super.P << 16) + super.Q) {
         this.setAnim(this.y(this.getAnim()), 14);
         super.drawFlags = Actor.G[0];
      }
   }

   final void q() {
      this.t();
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
      super.R = super.xFixed;
      super.S = super.yFixed;
      al = null;
      if (Game.s(0)) {
         if (Game.a(4112, true)) {
            super.xFixed -= 4096;
         }

         if (Game.a(8256, true)) {
            super.xFixed += 4096;
         }

         if (Game.a(1028, true)) {
            super.yFixed -= 4096;
         }

         if (Game.a(2304, true)) {
            super.yFixed += 4096;
         }

         this.p();
         super.state = 0;
         return;
      } else if (super.params[10] == 1) {
         super.xFixed = super.params[11];
         super.yFixed = super.params[12];
         return;
      } else {
         super.layer = 20;
         if ((ak & 1) != 0) {
            if (Game.a(8, true) && (super.drawFlags & 1) == 0 || Game.a(2, true) && (super.drawFlags & 1) != 0) {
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
            if (this.s()) {
               if (super.params[14] > 0) {
                  int var1 = super.params[14];
                  if (Game.o(Game.B)) {
                     Game.t(0);
                  } else {
                     Game.t(1);
                  }

                  Actor.player.params[14] = --var1;
               } else {
                  Game.u();
               }
            }
         } else if (!this.Y()) {
            label1019:
            switch (super.state) {
               case 0:
                  this.V();
                  break;
               case 1:
                  this.W();
                  break;
               case 2:
                  this.W();
                  break;
               case 3:
                  Player var2;
                  if ((var2 = this).F != null && var2.F.a(var2, false)) {
                     var2.V();
                     int var3;
                     if ((var3 = var2.getAnim()) == 180) {
                        var2.velY = var2.velX = 0;
                        if (var2.s()) {
                           var2.setAnim(181, 0);
                        }
                     } else if (var3 == 181) {
                        var2.setAnim(182, 128);
                        Game.a(3, 3, 7);
                     } else if (var3 == 173) {
                        var2.setAnim(9, 46);
                     }
                  } else {
                     var2.F = null;
                     var2.i(16, 0);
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
                        if (var30.s()) {
                           var30.i(16, 16);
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
                        if (var30.s()) {
                           if (am.type == 42) {
                              var30.F = am;
                              var30.F.params[7] = 0;
                              var30.F.state = 1;
                              var30.F.b(var30);
                              var30.F.params[9] = (var30.drawFlags & 1) == 0 ? 0 : 1;
                              var30.F.params[6] = ((var30.drawFlags & 1) == 0 ? -1 : 1)
                                 * (GameLib.ANGLE_90 - GameLib.atan2(Math.abs(var30.xFixed - am.xFixed), Math.abs(am.yFixed - var30.yFixed)) % GameLib.ANGLE_90);
                              var30.F.params[6] = var30.F.params[6] << 8;
                              var30.state = 7;
                              var30.setAnim(81, 0);
                              var30.F.C();
                           } else {
                              var30.xFixed = am.xFixed;
                              var30.yFixed = am.yFixed;
                              var30.velX = 896;
                              var30.params[23] = GameLib.ANGLE_90 / 2;
                              Actor.player.i(5, 0);
                              Actor.player.setAnim(176, 128);
                           }

                           am = null;
                        }
                     default:
                        break label1019;
                  }
               case 7:
                  Player var23 = this;
                  boolean var24 = Game.a(1028, false);
                  boolean var25 = Game.a(2, false);
                  boolean var26 = Game.a(8, false);
                  if (var23.F != null) {
                     var23.F.b(var23);
                  }

                  if (var24 || var25 || var26) {
                     var23.i(16, 1537);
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
                     int var28 = var23.F.params[6] / 2275;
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

                     if (v(4)) {
                        var23.setAnim(173, 46);
                     } else {
                        var23.setAnim(6, 46);
                     }

                     var23.F.state = 2;
                     var23.F = null;
                  }
                  break;
               case 10:
                  this.d(false);
                  break;
               case 11:
                  Player var32;
                  switch ((var32 = this).getAnim()) {
                     case 233:
                        if (var32.velX != 0) {
                           var32.xFixed = var32.xFixed + var32.velX;
                           var32.xFixed = var32.xFixed - var32.velX;
                           int var33 = am.xFixed;
                           int var34;
                           if (var32.velX > 0) {
                              var34 = var33 + am.bbox[0];
                           } else {
                              var34 = var33 + am.bbox[2];
                           }

                           if (var32.b(var34, am.yFixed, 5120)) {
                              var32.xFixed = var34;
                              if (var32.velX > 0) {
                                 var32.xFixed = var32.xFixed - var32.bbox[2];
                              } else {
                                 var32.xFixed = var32.xFixed - var32.bbox[0];
                              }

                              am = null;
                              var32.velX = 0;
                           }
                        } else {
                           var32.setAnim(var32.q, 128);
                           var32.i(10, 1);
                        }
                     default:
                        break label1019;
                  }
               case 16:
                  Player var4;
                  int var5 = (var4 = this).getAnim();
                  if (var4.F != null && !var4.F.a(var4, true)) {
                     var4.F = null;
                  }

                  if (var5 == 180) {
                     var4.velY = var4.velX = 0;
                     if (var4.s()) {
                        var4.setAnim(181, 0);
                        var4.velY = 4032;
                     }
                  } else {
                     int var6;
                     if ((var6 = Game.d(var4)) >= 0 && (var4.q & 32768) == 0) {
                        Actor.a(1073741824, 0, 165, var4.xFixed >> 8, Game.V[var6][1] >> 8, 30, 0);
                     }

                     if (var6 >= 0) {
                        var4.q |= 32768;
                        var4.aa();
                     } else {
                        var4.q &= -32769;
                        var4.params[20] = 20000;
                     }

                     Actor var7;
                     if ((var4.q & 1024) != 0
                        && v(2)
                        && Game.a(16416, false)
                        && var4.getAnim() == 6
                        && (var7 = var4.a(true, true)) != null
                        && Actor.approxDistance(var4.xFixed - var7.xFixed, var4.yFixed - var7.yFixed) <= 32768) {
                        var4.params[28] = var7.xFixed;
                        var4.params[29] = var7.yFixed;
                        var4.q |= 2048;
                     } else {
                        if ((var4.q & 2048) != 0) {
                           if (var4.b(var4.params[28], var4.params[29], 7168)) {
                              var4.q &= -2049;
                           }

                           if (var4.velY == 0) {
                              var4.setAnim(9, 14);
                              var4.q &= -2049;
                           }

                           if (var4.velY != 0) {
                              break;
                           }
                        }

                        boolean var10000;
                        label993: {
                           Player var9 = var4;
                           if (v(4) && Game.a(16416, true)) {
                              Player var10 = var9;
                              Actor var11 = null;
                              int var12 = 12288;
                              Actor.G[0] = 12288;
                              boolean var13 = false;
                              boolean var14 = (var10.drawFlags & 1) == 0;

                              for (int var15 = 0; var15 < Game.N; var15++) {
                                 Actor var16;
                                 int var17;
                                 if (((var16 = Game.M[var15]).flags & 8192) != 0
                                    && (var14 ? var16.xFixed >= var10.xFixed : var16.xFixed <= var10.xFixed)
                                    && (var17 = Actor.approxDistance(var10.xFixed - var16.xFixed, var10.yFixed - var16.yFixed)) <= 12288
                                    && (var11 == null || var11 != null && var17 < var12)) {
                                    var12 = var17;
                                    var11 = var16;
                                    Actor.G[0] = var17;
                                 }
                              }

                              Actor var18;
                              if ((var18 = var11) != null) {
                                 Actor.player.setAnim(248, 128);
                                 Actor.player.i(5, 0);
                                 Actor.player.yFixed = var18.yFixed + 7936;
                                 am = var18;
                                 var10000 = true;
                                 break label993;
                              }
                           }

                           var10000 = false;
                        }

                        if (!var10000) {
                           if (var5 != 180 && var5 != 181 && Game.a(16416, true) && v(1) && var4.params[15] >= 20) {
                              var4.params[15] = var4.params[15] - 20;
                              var4.setAnim(180, 128);
                              var4.velY = var4.velX = 0;
                           } else if (var4.velY == 0 && (var4.H[2][0] & 16) != 0) {
                              var4.yFixed = var4.yFixed + var4.bbox[3];
                              if (var4.state == 16) {
                                 var4.i(0, 0);
                                 var4.X();
                                 var4.velY = 0;
                              }

                              var4.yFixed = ((var4.yFixed + var4.bbox[3] + 256) / 4096 << 12) - 256 - var4.bbox[3];
                              if (Game.a(2304, true)) {
                                 var4.setAnim(15, 128);
                              }
                           } else {
                              if (((var4.q & 64) == 0 || var4.velY > 0) && ((var4.q & 128) == 0 || var4.velY < 0) && (var4.q & 512) != 0) {
                                 if (Game.a(var4.params[5], true) && !v(4)) {
                                    short var19 = 280;
                                    if ((var4.q & 32768) != 0) {
                                       var19 = 196;
                                    }

                                    var4.velY -= var19;
                                    if (var4.velY < -5376) {
                                       var4.velY = -5376;
                                    }
                                 } else {
                                    var4.q &= -513;
                                 }
                              }

                              if (var4.getAnim() == 173) {
                                 var4.drawFlags |= 4096;
                              }

                              if ((
                                    var4.isPressingForward(false)
                                       || (var4.drawFlags & 1) == 0 && Game.a(2, true)
                                       || (var4.drawFlags & 1) != 0 && Game.a(8, true)
                                 )
                                 && var4.getAnim() != 6) {
                                 var4.I();
                              }

                              int var20;
                              int var21;
                              if (var4.s() && (var21 = x(var20 = var4.getAnim())) != var20) {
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
                                 && (var4.q & 448) == 0
                                 && var4.getAnim() != 181
                                 && (var4.q & 4) == 0) {
                                 if (var4.getAnim() == 240 || var4.getAnim() == 239) {
                                    var4.setAnim(9, 46);
                                 } else if ((var4.q & 33) != 0) {
                                    var4.setAnim(8, 14);
                                 } else {
                                    var4.setAnim(9, 14);
                                 }

                                 var4.drawFlags |= 4096;
                                 if ((var4.drawFlags & 1) == 0 && var4.velX < 0 || (var4.drawFlags & 1) != 0 && var4.velX > 0) {
                                    var4.I();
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
                     (var22 = this).V();
                     if (var22.velY == 0 && (var22.H[2][0] & 16) != 0) {
                        var22.yFixed = var22.yFixed + var22.bbox[3];
                        var22.yFixed = ((var22.yFixed + var22.bbox[3] + 256 >> 8) / 16 << 8 << 4) - 256 - var22.bbox[3];
                        var22.i(0, 0);
                        var22.setAnim(0, 0);
                        if (var22.z()) {
                           break label908;
                        }
                     }

                     var22.velY += 672;
                  }
            }

            if (v(2)) {
               if (this.D()) {
                  this.aj = 5824;
               } else {
                  this.aj = 5824;
               }
            } else if (this.Q()) {
               this.aj = 1344;
            } else {
               this.aj = 2482;
            }

            Player var36;
            switch ((var36 = this).state) {
               case 0:
               case 3:
                  Player var37;
                  if ((var37 = var36).getAnim() != 12 && var37.getAnim() != 13 && var37.getAnim() != 199 && var37.getAnim() != 200) {
                     if (var37.B(Math.abs(var37.velX))) {
                        if (!C(var37.getAnim()) && v(1) && Game.a(16416, true)) {
                           var37.U();
                        }

                        if (var37.isPressingBackward(true)) {
                           var37.a(168, true, true, var37.aj);
                        } else if (var37.isPressingForward(true)) {
                           if (var37.getAnim() == 6) {
                              var37.a(168, false, true, 4076);
                           } else {
                              if (var37.getAnim() == 2) {
                                 var37.setAnim(0, 0);
                              }

                              if (C(var37.getAnim())) {
                                 var37.I();
                              } else if (var37.getAnim() != 2) {
                                 var37.T();
                              }
                           }
                        } else if (var37.velX > 5824) {
                           var37.a(112, false, true, var37.aj);
                        } else if (var37.getAnim() == 6 || var37.getAnim() != 2 && var37.getAnim() != 3) {
                           var37.a(168, false, true, var37.aj);
                        } else {
                           var37.a(294, false, true, var37.aj);
                        }
                     }

                     if ((var37.drawFlags & 1) != 0 && var37.velX > 0) {
                        var37.velX = 0;
                     }

                     if ((var37.drawFlags & 1) == 0 && var37.velX < 0) {
                        var37.velX = 0;
                     }
                  } else if (v(2)) {
                     var37.a(588, false, true, var37.aj);
                  } else {
                     var37.a(140, false, true, var37.aj);
                  }
                  break;
               case 1:
               case 2:
                  Player var39;
                  if ((Actor.r((var39 = var36).P) & 8192) != 0) {
                     var39.U = 4480;
                  } else {
                     label1063: {
                        boolean var41 = var39.B(var39.U);
                        if (var39.E()) {
                           var41 = true;
                        }

                        if (var41) {
                           boolean var42 = (Actor.f(var39.P, var39.Q) & 32768) != 0;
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
                           } else if (var48 && var39.q != 2) {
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
                              Actor.g(var39.P, var39.Q);
                              if (Actor.L != Actor.M) {
                                 boolean var49 = Actor.L > Actor.M;
                                 Actor.g(var39.P, 0);
                                 if (var49 != Actor.L > Actor.M || Actor.L > Actor.M) {
                                    boolean var50 = var47;
                                    var47 = var48;
                                    var48 = var50;
                                 }
                              }
                           }

                           if (!C(var39.getAnim()) && v(1) && Game.a(16416, true)) {
                              var39.U();
                           }

                           if (var47) {
                              if ((Actor.f(var39.P, var39.Q) & 2048) != 0 && !var39.E()) {
                                 var39.U += 448;
                              } else if ((Actor.f(var39.P, var39.Q) & 512) != 0) {
                                 var39.U += 290;
                              } else {
                                 var39.U += 336;
                              }
                           } else if (var39.D() && (Actor.f(var39.P, var39.Q) & 512) == 0) {
                              if (var39.getAnim() != 13 && var39.getAnim() != 12 && var39.getAnim() != 199 && var39.getAnim() != 200) {
                                 if (var48) {
                                    if (var39.getAnim() == 6) {
                                       var39.U -= 784;
                                    } else if (var39.E()) {
                                       var39.U -= 1008;
                                    } else if (var39.Q()) {
                                       var39.U -= 672;
                                    } else {
                                       if (C(var39.getAnim())) {
                                          System.out.println("turn!!!!!!!!!!!!!!!!!!");
                                          var39.I();
                                          var39.U = 336;
                                          break label1063;
                                       }

                                       if (!var39.R()) {
                                          var39.T();
                                       }
                                    }
                                 } else if (var39.U > 5824) {
                                    var39.U -= 112;
                                 } else if (var39.q == 2) {
                                    if (!var39.R()) {
                                       var39.U -= 224;
                                    }
                                 } else if (!var39.R()) {
                                    if (var39.getAnim() == 2 || var39.getAnim() == 3) {
                                       var39.U -= 294;
                                    } else if (var39.E()) {
                                       var39.U -= 672;
                                    } else if (var39.Q()) {
                                       var39.U -= 224;
                                    } else {
                                       var39.U -= 448;
                                    }
                                 }
                              } else if (v(2)) {
                                 var39.U -= 588;
                              } else {
                                 var39.U -= 140;
                              }
                           }

                           if (var39.U < 0) {
                              var39.U = 0;
                           }

                           if (var39.U > var39.aj) {
                              var39.U = var39.aj;
                           }

                           if (var39.getAnim() == 13 || var39.getAnim() == 12 || var39.getAnim() == 199 || var39.getAnim() == 200 || var39.getAnim() == 240) {
                              break label1063;
                           }

                           if (var39.getAnim() == 239) {
                              if (var39.U == 0) {
                                 var39.setAnim(240, 0);
                              }
                              break label1063;
                           }
                        }

                        label827:
                        if (var39.D()) {
                           if (var39.getAnim() != 0
                              && var39.getAnim() != 10
                              && var39.getAnim() != 11
                              && (var39.U != 0 || (Actor.f(var39.P, var39.Q) & 512) != 0)) {
                              int var51 = var39.V;
                              if (var39.velY >= 0 && var51 > 0 && var39.q != 2) {
                                 var51 *= 6;
                              }

                              var39.U += var51;
                           }

                           if (var39.U < 0) {
                              var39.U = 0;
                           }

                           if (var39.U > var39.aj) {
                              var39.U = var39.aj;
                           }

                           if (var39.U < 1344 || var39.U < 3449 && (Actor.r(var39.P) & 4096) != 0) {
                              if ((Actor.f(var39.P, var39.Q) & 512) != 0) {
                                 if (var39.U == 0) {
                                    var39.I();
                                    var39.U += 336;
                                    break label827;
                                 }
                              } else if (((Actor.f(var39.P, var39.Q) & 32768) != 0 || (Actor.f(var39.P, var39.Q) & 256) != 0)
                                 && (var39.velY <= 0 || (Actor.f(var39.P, var39.Q) & 256) != 0)) {
                                 Actor.g(var39.P, var39.Q);
                                 if (Math.abs(Actor.L - Actor.M) << 2 > Math.abs(Actor.N - Actor.O)) {
                                    Actor.c(2240, var39.P, var39.Q);
                                    var39.velX = Actor.G[0] * 3 / 4;
                                    if (Math.abs(var39.velX) < 768) {
                                       var39.velX = Actor.G[0];
                                    }

                                    if (var39.E()) {
                                       var39.velX = 0;
                                    }

                                    var39.velY = Actor.G[1];
                                    var39.i(16, 192);
                                    var39.params[4] = 0;
                                    var39.xFixed = var39.xFixed + (var39.bbox[0] + var39.bbox[2]) / 2;
                                    var39.yFixed = var39.yFixed + var39.bbox[3];
                                    var39.setAnim(9, 14);
                                    var39.P = -1;
                                    break label827;
                                 }
                              }
                           }

                           label793:
                           if (var39.U == 0) {
                              if (var39.q == 2) {
                                 var39.T = !var39.T;
                                 var39.setAnim(0, 0);
                              }

                              var39.q = 0;
                              boolean var52 = true;
                              if (var39.R()) {
                                 if (var39.V < 0) {
                                    if (var39.isPressingForward(true)) {
                                       var39.I();
                                       break label793;
                                    }

                                    var39.T = !var39.T;
                                    var39.H();
                                    var39.U = 1344;
                                    var39.q = 2;
                                 } else {
                                    var39.H();
                                    var39.U = 896;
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
                                 if (var39.S()) {
                                    var39.setAnim(var39.y(10), 256);
                                 } else {
                                    var39.setAnim(0, 256);
                                 }
                              }

                              if (var52) {
                                 var39.T = var39.a(var39.P, var39.Q, 0, 0, (var39.drawFlags & 1) == 0);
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
                     if (((var53 = var36).q & 256) == 0) {
                        short var54 = 512;
                        short var55 = 1024;
                        short var56 = 1280;
                        if ((var53.q & 32768) != 0) {
                           var54 = 409;
                           var55 = 819;
                           var56 = 1024;
                        }

                        if ((var53.q & 1) != 0) {
                           var53.velY += var55;
                        } else if ((var53.q & 2) != 0) {
                           var53.velY += var56;
                        } else {
                           if ((var53.q & 16) != 0) {
                              var53.velY += var54;
                              break label770;
                           }

                           var53.velY += var54;
                        }
                     }

                     if ((var53.q & 192) != 192) {
                        int var57 = x(var53.getAnim());
                        int var58 = 1792;
                        if (var57 == 4) {
                           var58 = 2139062143;
                        }

                        boolean var59 = (var53.drawFlags & 1) == 0 && Game.a(8776, true);
                        boolean var60 = (var53.drawFlags & 1) != 0 && Game.a(4242, true);
                        if (((var53.q & 64) == 0 || var53.velY > 0) && ((var53.q & 128) == 0 || var53.velY < 0) && var57 != 181) {
                           if (var59 || var60) {
                              short var61 = 768;
                              if ((var53.q & 16384) != 0 && var53.velY < 0) {
                                 var61 = 128;
                              }

                              var53.a(var61, true, false, 1792);
                           } else if (var53.isPressingForward(true)) {
                              var53.a(768, false, false, var58);
                           } else if ((var53.q & 516) == 0) {
                              var53.a(128, false, true, var58);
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

            if (Game.y != null && Game.y.state == 1) {
               Game.y.a(var62);
            }
         }
      }
   }

   public final void i(int var1, int var2) {
      if (super.type == 196608) {
         this.ah = super.state;
         this.ai = super.q;
      }

      super.state = var1;
      super.q = var2;
      if (super.type == 196608) {
         if (!Actor.player.D() && (super.state & -2147483648) == 0) {
            super.I |= 112;
            super.P = -1;
         } else {
            super.I &= -113;
            if (this.P()) {
               if (super.U < 1344) {
                  super.U = 1344;
               }

               this.setAnim(69, 14);
            } else {
               Player var3;
               if ((var3 = this).D() && (Actor.r(var3.P) & 4096) != 0) {
                  this.setAnim(68, 14);
               } else if (this.Q()) {
                  this.setAnim(240, 0);
               } else if (this.ah == 10) {
                  this.setAnim(0, 0);
               }
            }
         }

         if (super.state == 0) {
            ac = -1;
         }
      }
   }

   private boolean B(int var1) {
      boolean var2 = false;
      int var3;
      int var4 = var3 = this.getAnim();
      boolean var5 = this.isPressingBackward(true);
      if (this.D()) {
         var4 = x(this.getAnim());
      }

      switch(var4) {
          case 182:
              return false;
          case 0:
          case 10:
          case 11:
              if (var1 == 0) {
                  if (!var2 && var3 != this.getAnim()) {
                      return this.B(var1);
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
                  return this.B(var1);
              } else {
                  return var2;
              }
          case 3:
              if (var1 >= 4928) {
                  this.setAnim(4, 14);
                  if (!var2 && var3 != this.getAnim()) {
                      return this.B(var1);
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
                      return this.B(var1);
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
                  return this.B(var1);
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
                  return this.B(var1);
              } else {
                  return var2;
              }
          case 68:
              var2 = true;
              if (!var2 && var3 != this.getAnim()) {
                  return this.B(var1);
              } else {
                  return var2;
              }
          case 240:
              if (var1 != 0) {
                  this.setAnim(239, 10);
                  break;
              }
              if (!var2 && var3 != this.getAnim()) {
                  return this.B(var1);
              } else {
                  return var2;
              }
          case 239:
              var2 = true;
              if (!var2 && var3 != this.getAnim()) {
                  return this.B(var1);
              } else {
                  return var2;
              }
          case 69:
              if (var1 >= this.aj) {
                  if (!var2 && var3 != this.getAnim()) {
                      return this.B(var1);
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
                  return this.B(var1);
              } else {
                  return var2;
              }
          }

      var2 = true;
      if (!var2 && var3 != this.getAnim()) {
          return this.B(var1);
      } else {
          return var2;
      }
   }

   private boolean R() {
       if (super.P < 0) {
           return false;
       } else {
           int var1;
           if (((var1 = Actor.f(super.P, super.Q)) & 32768) != 0) {
               return true;
           } else {
               Actor.g(super.P, super.Q);
               int var2 = Math.abs(Actor.L - Actor.M) >> 8;
               int var3 = Math.abs(Actor.N - Actor.O) >> 8;
               if (!((Actor.r(super.P) & 15) != 1 || (Actor.f(super.P, super.Q) & 4096) != 0))
                   if ((var1 & 1024) == 0) {
                       if (this.y(2) != 2) {
                           return true;
                       } else {
                           return false;
                       }
                   } else {
                       if (!((Actor.N <= Actor.O || super.xFixed <= (Actor.L + Actor.M) / 2) && (Actor.N >= Actor.O || super.xFixed >= (Actor.L + Actor.M) / 2))) {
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

   private boolean S() {
      if ((Actor.f(super.P, super.Q) & 32768) != 0) {
         return true;
      } else {
         Actor.g(super.P, super.Q);
         int var2 = Math.abs(Actor.L - Actor.M) >> 8;
         int var3 = Math.abs(Actor.N - Actor.O) >> 8;
         int var4;
         if ((var4 = GameLib.angleToDegrees(GameLib.atan2(var2, var3))) > 40 && var4 < 50) {
             return true;
         } else {
             return false;
         }
      }
   }

   private void T() {
      if (this.getAnim() != 13 && this.getAnim() != 12 && this.getAnim() != 199 || this.getAnim() != 200) {
         Game.a(1, -1, false);
         if (v(1) && this.a(false, false) != null) {
            this.setAnim(200, 14);
            return;
         }

         if (this.x() >= 4928) {
            this.setAnim(13, 14);
            return;
         }

         this.setAnim(12, 14);
      }
   }

   private static boolean C(int var0) {
      if (var0 == 199 || var0 == 201 || var0 == 202 || var0 == 203) {
          return true;
      } else {
          return false;
      }
   }

   private void U() {
      if (!C(this.getAnim()) && this.getAnim() != 239 && this.getAnim() != 13 && this.getAnim() != 12 && this.getAnim() != 199 && this.getAnim() != 200) {
         this.setAnim(199, 14);
         Game.a(1, -1, false);
      }
   }

   public final void w(int var1) {
      super.params[30] = var1;
   }

   public final boolean isPressingForward(boolean var1) {
       if (this.D()) {
           if (!super.T && Game.a(8256, true) || super.T && Game.a(4112, true)) {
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
           if (this.D()) {
               if (super.T && Game.a(8256, true) || !super.T && Game.a(4112, true)) {
                   return true;
               } else {
                   return false;
               }
           } else {
               return super.isPressingBackward(var1);
           }
       }
   }

   public final void H() {
      short var1 = 512;
      if (super.state == 2) {
         var1 = 384;
      }

      if ((Actor.f(super.P, super.Q) & 16384) != 0) {
         var1 = 2560;
      }

      if (this.E()) {
         var1 = 0;
      }

      boolean var2 = super.T;
      int var3 = var1;
      short var4 = super.Q;
      short var5 = super.P;
      Actor.g(super.P, var4);
      int var10001;
      if (Actor.N == Actor.O) {
         var10001 = 0;
      } else if (Actor.L == Actor.M) {
         if (Actor.N < Actor.O ^ var2) {
            var3 = -var1;
         }

         var10001 = var3;
      } else {
         int var6 = Math.abs(Actor.L - Actor.M);
         int var7 = Math.abs(Actor.N - Actor.O);
         int var8 = Actor.approxDistance(var6, var7);
         int var9 = var1 * (var7 >> 8) / (var8 >> 8);
         switch(Actor.e(var5, var4)) {
             case 2:
             case 4:
                 if (Actor.L > Actor.M ^ var2) {
                     var9 = -var9;
                 }
                 var10001 = var9;
                 break;
             case 1:
             case 3:
                 if (Actor.L < Actor.M ^ var2) {
                     var9 = -var9;
                 }
                 var10001 = var9;
                 break;
             default:
                 var10001 = var9;
             }
      }

      super.V = var10001;
   }

   public static int x(int var0) {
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

   private void V() {
      boolean var1 = Game.a(2304, true);
      boolean var2 = Game.a(128, true);
      boolean var3 = Game.a(512, true);
      if (this.getAnim() < 0) {
         this.setAnim(0, 0);
      }

      if (super.F != null && !super.F.a(this, false)) {
         super.F = null;
      }

      int var4 = this.getAnim();
      if (Game.a(16416, true) && super.state != 19) {
         this.D(7168);
      }

      if (this.D()) {
         var4 = x(this.getAnim());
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
            boolean var7 = this.D();
            boolean var8 = Game.a(1028, false);
            boolean var9 = Game.a(2, false);
            boolean var10 = Game.a(8, false);
            label591:
            if (var8 || var9 || var10) {
               if (var7) {
                  Actor.W = Actor.f(super.P, super.Q) & 15;
                  ac = super.P << 16 | super.Q;
                  if ((Actor.r(super.P) & 4096) != 0) {
                     break label591;
                  }

                  if ((Actor.f(super.P, super.Q) & 8192) != 0) {
                     super.velX >>= 1;
                  }
               }

               if (var7 && (Actor.f(super.P, super.Q) & 8192) == 0) {
                  super.params[4] = var5;
                  short var11 = super.P;
                  short var12 = super.Q;
                  if (this.E()) {
                     super.velX = (super.drawFlags & 1) == 0 ? Math.abs(super.velX) : -Math.abs(super.velX);
                  }

                  if (v(4)) {
                     if (this.Q()) {
                        this.setAnim(173, 46);
                        super.velY = -6720;
                     } else {
                        this.setAnim(173, 0);
                     }

                     this.i(16, 1537);
                  } else {
                     this.setAnim(6, 256);
                     this.i(16, 1540);
                  }

                  if (!this.Q()) {
                     Actor.c(3584, var11, var12);
                     super.velX = Actor.G[0];
                     super.velY = Actor.G[1];
                  }

                  super.params[5] = var8 ? 1028 : (var9 ? 2 : 8);
                  var10000 = true;
                  break label658;
               }

               if (var5 != 0 && var5 != 10 && var5 != 11) {
                  this.i(16, 1537);
                  super.params[4] = var5;
                  super.velY = -5152;
                  if (Game.n(Game.B)) {
                     super.velY = -5600;
                  }

                  super.params[5] = var8 ? 1028 : (var9 ? 2 : 8);
                  if (var5 == 4 || var5 == 6) {
                     super.velY = -5152;
                  }

                  if (v(4)) {
                     if (this.Q()) {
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
                  this.I();
               }

               this.i(16, 1537);
               super.velY = -5152;
               if (Game.n(Game.B)) {
                  super.velY = -5600;
               }

               if (var8) {
                  if (v(4)) {
                     if (this.Q()) {
                        super.velY = 6720;
                        this.setAnim(173, 46);
                     } else {
                        this.setAnim(173, 14);
                     }
                  } else {
                     this.setAnim(6, 4);
                  }
               } else {
                  if (v(4)) {
                     if (this.Q()) {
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
         Game.a(1, -1, false);
         return;
      } else {
         if (this.D()) {
            if ((Actor.r(super.P) & 16384) != 0) {
               this.i(16, 0);
               this.setAnim(9, 14);
               return;
            }

            if ((Actor.r(super.P) & 4096) != 0 && Math.abs(super.velX) < 3449) {
               this.i(16, 0);
               this.setAnim(9, 14);
               return;
            }
         }

         label642: {
            int var14 = var4;
            label518:
            if (v(1)) {
               if (!Game.a(16416, (ab & 1) == 0) || Actor.z == null) {
                  var10000 = false;
                  break label642;
               }

               if (var14 != 0 && var14 != 2 && var14 != 10 && var14 != 11 || super.H[2][0] == 0 && super.F == null || Actor.z.state != 0 && Actor.z.state != 3) {
                  var10000 = false;
                  break label642;
               }

               Actor var17 = this.a(true, false);
               if (!this.D() && var17 != null && var17.type == 65542 && Actor.G[0] <= 21845) {
                  if (Actor.G[0] <= 12288) {
                     this.d(true);
                     this.i(10, 1);
                     this.setAnim(226, 0);
                  } else {
                     Actor.player.a(var17, 4, 226);
                  }

                  var10000 = true;
                  break label642;
               }

               if (this.D() || var17 != null && (var17.flags & 4202496) != 0) {
                  if (Actor.z.state != 0) {
                     break label518;
                  }

                  if (var17 == null || (var17.flags & 4202496) == 0 || super.state != 0 || Math.abs(var17.yFixed - super.yFixed >> 8) >= 2) {
                     this.setAnim(178, 257);
                     var10000 = true;
                     break label642;
                  }
               }

               this.d(true);
               this.i(10, 1);
               this.setAnim(226, 0);
            }

            var10000 = false;
         }

         if (!var10000) {
            int var18;
            if (((var18 = this.getAnim()) == 0 || var18 == 2 || var18 == 3 || var18 == 4 || var18 == 10 || var18 == 11) && (var1 || var2 || var3)) {
               super.params[8] = var1 ? 2304 : (var2 ? 128 : 512);
               if (this.isPressingForward(true) && var18 == 0) {
                  this.I();
               }

               if (v(8)) {
                  if ((var18 == 2 || var18 == 3 || var18 == 4) && this.x() != 0) {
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
                  if (!(var21 = this.isPressingForward(true) && (!this.D() || (Actor.f(super.P, super.Q) & 512) == 0))) {
                     if (this.D()) {
                        boolean var22;
                        var21 = (var22 = super.q != 2) && super.U == 0;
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
                  Game.a(1, -1, false);
                  if (!Game.a(super.params[8], true)) {
                     if (super.params[9] == 1) {
                        this.D(4076);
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
                  if (this.D() && this.S()) {
                     this.setAnim(this.y(10), 256);
                  } else if (!this.D() && var18 == 10) {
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
                     if (this.D()) {
                        super.U = 896;
                     } else {
                        this.a(896, true, true, this.aj);
                     }
                  }

                  if (this.isPressingForward(true)) {
                     this.I();
                  }
                  break;
               case 12:
               case 13:
               case 200:
                  if (this.s()) {
                     if (var18 == 200) {
                        this.I();
                     }

                     this.setAnim(0, 0);
                  }
                  break;
               case 15:
                  if (!Game.a(super.params[8], true)) {
                     int var19 = this.getAFrame();
                     int var20 = super.velY;
                     this.setAnim(0, -1);
                     this.p();
                     super.velY = -256;
                     this.v();
                     this.setAnim(15, 128);
                     this.setAFrame(var19);
                     this.p();
                     super.velY = var20;
                     if (super.H[1][0] == 0) {
                        this.setAnim(0, 0);
                        if (this.D() && super.q == 2) {
                           super.q = 0;
                        }
                     }
                  } else if (this.s() && v(8)) {
                     this.setAnim(7, 14);
                  }
                  break;
               case 69:
                  if (!this.P()) {
                     this.b(this.x(), true);
                  }
                  break;
               case 78:
               case 79:
                  if (this.s()) {
                     this.setAnim(9, 14);
                  }
                  break;
               case 174:
                  if (this.getAnim() == 174 && this.s()) {
                     this.setAnim(0, 0);
                  }
                  break;
               case 178:
                  Actor.z.params[4] = 0;
                  if (!Game.a(16416, true)) {
                     int var23;
                     if ((var23 = this.ab()) == -1) {
                        this.setAnim(197, 128);
                     } else {
                        this.setAnim(190 + Actor.t(var23), 128);
                     }
                  } else if (this.s()) {
                     this.setAnim(179, 0);
                  }
                  break;
               case 179:
                  Actor.z.params[4]++;
                  if (!Game.a(16416, true)) {
                     int var24;
                     if ((var24 = this.ab()) == -1) {
                        this.setAnim(198, 128);
                     } else {
                        this.setAnim(190 + Actor.t(var24), 128);
                     }
                  }
                  break;
               case 182:
                  if (this.s()) {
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
                  if (Game.a(16416, false) && Actor.z.state == 1 && super.params[15] >= 5) {
                     this.setAnim(201, 128);
                     super.params[26] = 0;
                     super.params[15] = super.params[15] - 5;
                     Actor.z.state = 0;
                  } else if (this.s() && Actor.z.state == 0) {
                     this.setAnim(0, 0);
                  }
                  break;
               case 197:
               case 198:
                  super.params[26]++;
                  if (Game.a(16416, false) && super.params[26] <= 8 && super.params[15] >= 5) {
                     this.setAnim(201, 128);
                     super.params[26] = 0;
                     super.params[15] = super.params[15] - 5;
                     Actor.z.state = 0;
                  }

                  if (this.s()) {
                     this.setAnim(0, 0);
                  }
                  break;
               case 199:
                  if (Game.a(16416, false)) {
                     this.setAnim(201, 142);
                     super.params[26] = 0;
                     super.params[15] = super.params[15] - 5;
                  }

                  if (this.s()) {
                     this.setAnim(0, 0);
                  }
                  break;
               case 201:
               case 202:
                  if (Game.a(16416, false) && super.params[15] >= 5) {
                     super.params[26] = 1;
                  }

                  if (this.s()) {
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
                  if (this.s()) {
                     this.setAnim(0, 0);
                  }
                  break;
               case 240:
                  if (this.isPressingBackward(true)) {
                     this.setAnim(239, 0);
                     super.U = 896;
                  }

                  if (this.isPressingForward(true)) {
                     this.I();
                  }

                  if (!this.Q() || Game.a(2944, true)) {
                     this.i(16, 0);
                     this.setAnim(9, 32);
                  }
            }

            if (Game.d(this) >= 0) {
               if (Math.abs(this.x()) < 3360) {
                  int var25 = this.x() * 90 / 100;
                  this.a(this.D() ? Math.abs(var25) : var25, (super.drawFlags & 1) == 0);
               }

               this.aa();
            } else {
               super.params[20] = 20000;
            }
         }
      }
   }

   public final void I() {
      super.drawFlags ^= 1;
      super.T = !super.T;
      this.p();
      if (this.D()) {
         this.H();
         if (super.q == 2) {
            int var1 = this.y(this.getAnim());
            this.setAnim(var1);
            this.p();
            super.q = 0;
            super.T = !super.T;
         }
      }
   }

   private void W() {
      if ((Actor.r(super.P) & 8192) != 0) {
         this.setAnim(6, 14);
         this.c(super.velX < 0);
         return;
      } else {
         this.V();
      }
   }

   public final boolean J() {
      int var1 = super.xFixed / 4096;
      int var2 = (super.yFixed + 512) / 4096;
      if (this.D()) {
         if (Actor.a(super.R, super.S, super.P, super.Q, super.T, false)) {
            super.U = Actor.a(super.P, super.Q, super.U, super.T);
            if (super.U < 0) {
               super.U = -super.U;
            }

            super.Q = (short)Actor.G[0];
            if ((super.state & -2147483648) == 0) {
               if ((Actor.r(super.P) & 15) == 1 && (Actor.f(super.P, super.Q) & 4096) == 0) {
                  this.i(2, super.q);
               } else {
                  this.i(1, super.q);
               }
            }

            this.H();
            super.R = Actor.G[1];
            super.S = Actor.G[2];
            super.xFixed = super.R;
            super.yFixed = super.S;
            return false;
         }
      } else {
         if (this.K()) {
            return true;
         }

         if (this.Y()) {
            return false;
         }
      }

      switch (super.state) {
         case 1:
         case 2:
            if (super.P >= 0 && !Actor.b(super.R, super.S, super.P, super.Q)) {
               int var3 = super.q;
               this.i(16, 0);
               super.params[4] = 0;
               super.P = -1;
               Actor.W = -1;
               if (super.velY > 0 && var3 != 2) {
                  if (super.velX < 0) {
                     super.drawFlags |= 1;
                  } else {
                     super.drawFlags &= -2;
                  }
               }

               if (Actor.n(Game.e(var1, var2))) {
                  this.i(0, 0);
                  super.yFixed = (var2 << 12) - 256;
                  super.velY = 0;
               }

               return false;
            }
         default:
            return true;
      }
   }

   public final boolean K() {
      if (super.state == 7) {
         return true;
      } else {
         boolean var1 = this.u();
         if (super.state == 0) {
            byte[] var2;
            if ((var2 = super.H[2])[0] == 0) {
               if (Game.n(Game.B) && x(this.getAnim()) == 182) {
                  return false;
               }

               this.i(16, 0);
               int var4;
               if ((var4 = x(this.getAnim())) != 6 && var4 != 7) {
                  this.setAnim(9, 0);
               }

               return true;
            }

            short var5 = 256;
            if (super.type == 196608 && super.state == 0 && super.velY == 0) {
               var5 = 1024;
            }

            super.yFixed = ((super.yFixed + super.bbox[3] + var5 >> 8) / 16 << 8 << 4) - 256 - super.bbox[3];
            if (v(2) && (this.getAnim() == 2 || this.getAnim() == 0)) {
               Player var6;
               byte[] var7;
               int var9 = (var7 = (var6 = this).H[2])[0] & 15;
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

                        if (Actor.o(var14) && Actor.n(var15)) {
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

   public final int y(int var1) {
      Actor.G[0] = super.drawFlags;
      if (super.P >= 0 && super.Q >= 0) {
         int var2;
         if ((var2 = x(var1)) != 2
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
            Actor.g(super.P, super.Q);
            boolean var3 = (Actor.f(super.P, super.Q) & 32768) != 0;
            boolean var4 = (Actor.f(super.P, super.Q) & 256) != 0;
            boolean var5 = (super.drawFlags & 1) == 0;
            int var6 = Math.abs(Actor.L - Actor.M) >> 8;
            int var7 = Math.abs(Actor.N - Actor.O) >> 8;
            int var8 = 2;
            int var9 = Actor.e(super.P, super.Q);
            if (var4) {
               Player var10;
               boolean var11 = (Actor.f((var10 = this).P, var10.Q) & 15) == 1;
               Actor.g(var10.P, var10.Q);
               int var12 = Actor.e(var10.P, var10.Q);
               boolean var13 = (var10.drawFlags & 1) == 0;
               int var14 = Math.abs(Actor.N - Actor.O);
               int var15 = Math.min(Actor.N, Actor.O);
               int var16 = Math.max(Actor.N, Actor.O);
               boolean var17 = var10.velY >= 0;
               boolean var18 = var10.P();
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

   public final boolean L() {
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
         int var6 = Actor.W;

         for (int var7 = 0; var7 < Actor.K; var7++) {
            int var8;
            if (((var8 = Actor.r(var7)) & 16384) != 16384
               && Actor.pointInRect(var4, var5, Actor.J[var7][2], Actor.J[var7][3], Actor.J[var7][4], Actor.J[var7][5])) {
               boolean var9 = (Actor.r(var7) & 2048) != 0;
               if ((Actor.r(var7) & 4096) == 0 || Math.abs(super.velX / 3) >= Math.abs(super.velY) && Math.abs(super.velX) >= 3449) {
                  boolean var11 = (var8 & 15) == 1;

                  for (int var12 = 0; var12 < Actor.J[var7][1]; var12++) {
                     int var13;
                     if (((var13 = Actor.f(var7, var12)) & 32768) == 0) {
                        if (var9) {
                           Actor.g(var7, var12);
                           if (super.velY > 0
                              && Actor.rectsOverlap(
                                 super.xFixed,
                                 super.yFixed + super.bbox[1],
                                 super.xFixed,
                                 super.yFixed + super.bbox[3],
                                 Actor.L < Actor.M ? Actor.L : Actor.M,
                                 Actor.N < Actor.O ? Actor.N : Actor.O,
                                 Actor.L > Actor.M ? Actor.L : Actor.M,
                                 Actor.N > Actor.O ? Actor.N : Actor.O
                              )) {
                              Actor.G[0] = super.xFixed;
                              Actor.G[1] = Actor.N;
                              var1 = var7;
                              var2 = var12;
                              break;
                           }
                        } else {
                           if ((var13 & 256) != 0) {
                              switch (Actor.e(var7, var12)) {
                                 case 1:
                                 case 3:
                                    int var16 = Math.abs(super.xFixed - Actor.L) > Math.abs(super.xFixed - Actor.M) ? Actor.L : Actor.M;
                                    if (var3 && super.xFixed > var16) {
                                       continue;
                                    }
                                    break;
                                 case 2:
                                 case 4:
                                    if (!var3) {
                                       int var15 = Math.abs(super.xFixed - Actor.L) > Math.abs(super.xFixed - Actor.M) ? Actor.L : Actor.M;
                                       if (super.xFixed < var15) {
                                          continue;
                                       }
                                    }
                              }

                              if (Math.abs(super.velX / 3) < Math.abs(super.velY) || Math.abs(super.velX) < 3017) {
                                 continue;
                              }
                           }

                           if ((!var11 || (var13 & 4096) != 0 || var6 < 0 || (Actor.f(var7, var12) & 15) == var6 || ac >> 16 != var7)
                              && (ac < 0 || ac != (var7 << 16 | var12))
                              && Actor.b(var4, var5, var7, var12, super.velX, super.velY)) {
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
            Actor.W = -1;
            super.P = (short)var1;
            super.Q = (short)var2;
            super.xFixed = Actor.G[0];
            super.yFixed = Actor.G[1];
            super.T = (super.drawFlags & 1) == 0;
            this.a(super.P, super.Q, super.velX, super.velY, (super.drawFlags & 1) == 0);
            super.U = Actor.G[0];
            this.H();
            Actor.g(var1, 0);
            if (Actor.L > Actor.M) {
               super.T = !super.T;
            }

            boolean var18 = Actor.L > Actor.M;
            Actor.g(var1, var2);
            if (var18 != Actor.L > Actor.M) {
               super.T = !super.T;
            }

            boolean var19 = false;
            if ((Actor.r(super.P) & 8192) != 0) {
               super.T = this.h(super.P, super.Q);
               var19 = true;
            }

            if (this.R()) {
               this.setAnim(2, 0);
            }

            if ((super.state & -2147483648) == 0) {
               if ((Actor.r(super.P) & 15) == 1 && (Actor.f(super.P, super.Q) & 4096) == 0) {
                  this.i(2, 0);
               } else {
                  this.i(1, 0);
               }

               if (var17 == 16 && !this.R() && !var19) {
                  this.X();
               }
            }

            super.R = super.xFixed;
            super.S = super.yFixed;
            super.velY = 0;
            if (this.P()) {
               if (super.U < 1344) {
                  super.U = 1344;
               }

               this.setAnim(69, 14);
            } else if (this.Q()) {
               this.setAnim(240, 0);
            }

            return true;
         } else {
            return false;
         }
      }
   }

   private boolean b(int var1, boolean var2) {
      if (var1 < 0) {
         var1 = -var1;
      }

      if (x(this.getAnim()) == 6) {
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

   private void X() {
      int var1 = this.x();
      this.setAnim(x(this.getAnim()), 0);
      Actor.W = -1;
      this.p();
      if (this.isPressingBackward(true) && this.getAnim() != 182 && this.getAnim() != 181) {
         this.setAnim(2, 14);
         if (Math.abs(var1) < 448) {
            this.a(448, true);
            var1 = 448;
         }

         this.b(var1, false);
         return;
      } else if (!v(2) || this.getAnim() != 9 && this.getAnim() != 8) {
         if (this.getAnim() != 8
               && this.getAnim() != 3
               && this.getAnim() != 4
               && this.getAnim() != 2
               && this.getAnim() != 69
               && this.getAnim() != 10
               && this.getAnim() != 11
            || !this.b(var1, false)) {
            if (this.getAnim() != 9 && this.getAnim() != 8 && this.getAnim() != 6) {
               if (this.getAnim() == 181) {
                  this.setAnim(182, 128);
                  Game.a(3, 3, 7);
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
            } else if (v(1)) {
               this.setAnim(174, 128);
               return;
            } else {
               this.setAnim(0, 128);
               return;
            }
         }
      } else {
         this.setAnim(4, 14);
         this.b(var1, true);
      }
   }

   private void D(int var1) {
      if (v(2)) {
         if (var1 > this.aj) {
            this.aj = var1;
         }

         super.params[15]--;
         if (super.params[15] <= 0 && var1 == 7168) {
            Game.S = false;
            super.params[15] = 0;
         } else {
            int var2 = this.D() ? super.U : super.velX;
            if (Game.Q == 0 && !Game.S) {
               Game.R = 0;
               Game.Q = super.xFixed;
               Game.S = true;
            }

            if (Math.abs(var2) < var1) {
               if ((super.drawFlags & 1) == 0) {
                  var2 = var1;
               } else {
                  var2 = -var1;
               }
            }

            if (this.D()) {
               super.U = Math.abs(var2);
            } else {
               super.velX = var2;
            }

            if (Game.a(16416, false)) {
               Actor.a(1073741824, 3, 0, super.xFixed >> 8, super.yFixed >> 8, 30, super.drawFlags);
               Game.a(1, -1, false);
            }
         }
      }
   }

   public final void z(int var1) {
      if (!(super.state != 0 && !this.D())) {
          return;
      }
      int var2 = this.getAnim();
      super.yFixed -= 4096;
      this.i(16, 0);
      this.setAnim(9, 0);
      super.velY = 16384;
      while (super.state == 16 && super.velY > 0) {
            this.w();
            this.q();
         }
      this.setAnim(var2, 0);
   }

   final void M() {
      super.params[10] = 1;
   }

   final void N() {
      super.params[10] = 0;
   }

   static void A(int var0) {
      Actor.player.xFixed = Game.X[var0].xFixed;
      Actor.player.yFixed = Game.X[var0].yFixed;
   }

   final void a(Actor var1, int var2) {
      if (!Game.s(4)) {
         if (super.F != null && super.F.type == 45) {
            super.F.setAnim(2, 0);
            super.F.state = 8;
            O();
            Actor.player.F = null;
         }

         if (super.params[25] > 0 && var1.type == 65542) {
            var1.a(Actor.player, 0);
         } else if (super.state != 20) {
            if (var2 == 5) {
               this.Z();
            } else if (super.params[17] <= 0) {
               super.params[17] = 25;
               if (!this.d(super.xFixed, super.yFixed, 0)) {
                  super.params[18] = 1;
                  super.params[17] = 0;
                  if (this.z()) {
                     return;
                  }
               }

               super.params[22] = super.params[22] - (super.params[22] - 2000 >> 2);
               if (Math.abs(this.x()) < 2688) {
                  this.a(2688, false);
               } else {
                  this.a(2688, true);
               }

               this.setAnim(79, 142);
               super.velY = -2688;
               this.i(19, 0);
            }
         }
      }
   }

   final boolean z() {
      if (super.params[18] != 0) {
         this.setAnim(80, 128);
         Game.a(1, -1, false);
         this.i(20, 0);
         super.F = null;
         return true;
      } else {
         return false;
      }
   }

   private boolean Y() {
      if ((super.H[2][0] & 32) != 0) {
         this.Z();
         return true;
      } else {
         return false;
      }
   }

   private void Z() {
      Game.P = 1;
      this.setAnim(80, 128);
      this.i(20, 0);
      super.F = null;
      Game.a(1, -1, false);
   }

   public final boolean d(int var1, int var2, int var3) {
       if (super.params[24] == 1 && var3 <= 0) {
           super.params[24] = 0;
           return true;
       } else if (super.params[13] == 0 && var3 <= 0) {
           return false;
       } else {
           if (super.params[13] > 0 && Actor.Z != 1) {
               Game.a(1, -1, false);
               Actor.Z = 0;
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
               af = 1;
               Actor var12 = Actor.createDynamicActor(65543, 6, var1 >> 8, var11 >> 8, var8);
               if (var3 != 0) {
                   var12.uniqueId = 29998;
               } else {
                   var12.uniqueId = 29999;
               }
               ag = super.params[13];
               var12.params[2] = 1;
               var12.I = 123;
               var12.drawFlags |= 1073741824;
               var12.velX = var9;
               if (var5 == 1) {
                   var12.velY = -var10;
               } else {
                   var12.velY = var10;
               }
               var12.m();
               var6 += 120;
           }
           if (var3 <= 0) {
               super.params[13] = 0;
           }
           return true;
       }
   }

   final void r() {
      if ((super.drawFlags & 8388608) != 0) {
          return;
      }
      if (super.params[25] > 0) {
            super.sprite.setPalette(1);
         } else {
            super.sprite.setPalette(0);
         }
      if (super.params[17] % 2 == 0) {
            super.r();
            if (v(2) && Game.S && Game.a(16416, true)) {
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

   public final void a(Actor var1, int var2, int var3) {
      switch (var2) {
         case 1:
            Actor.player.X();
            super.F = var1;
            if (var1.type == 47) {
               super.yFixed = var1.bbox[1] - 256;
            } else {
               super.yFixed = var1.yFixed + var1.bbox[1] - 256;
            }

            if (super.state == 19) {
               this.setAnim(0, 0);
            }

            this.i(3, 0);
            super.velY = 0;
            return;
         case 4:
            this.i(11, var3);
            this.setAnim(233, 0);
            this.a(1, true);
            am = var1;
      }
   }

   public static void j(int var0, int var1) {
      ad = var0;
      ae = -1;
   }

   public static void O() {
      ad = 0;
      ae = 0;
   }

   private void aa() {
      if (!Game.Y) {
         super.params[20] = super.params[20] - (GameLib.frameDeltaMs << 1) / 3;
         if (super.params[20] < 0) {
            super.params[20] = 0;
            Game.a(1, -1, false);
            this.setAnim(80, 128);
            this.i(20, 0);
            super.F = null;
         }
      }
   }

   private int ab() {
      al = this.a(true, false);
      int var1 = (super.drawFlags & 1) == 0 ? 0 : GameLib.ANGLE_180;
      if (al != null) {
         if (Actor.approxDistance(super.xFixed - al.xFixed, super.yFixed - al.yFixed) <= 12288) {
            return -1;
         }

         var1 = GameLib.atan2(al.xFixed - super.xFixed, super.yFixed - al.yFixed);
      }

      int var10001 = Actor.z.params[4];
      int var3 = var1;
      boolean var4 = false;
      int var5 = var10001;
      if (var5 > 6) {
         var5 = 6;
      }

      Actor.z.setAnim(0 + Actor.t(var3), 0);
      int var7 = 14336 + var5 * 768;
      Actor.z.drawFlags &= -2;
      Actor.z.drawFlags = Actor.z.drawFlags | super.drawFlags & 1;
      Actor.z.velX = var7 * GameLib.sin(var3) >> 8;
      Actor.z.velY = -var7 * GameLib.cos(var3) >> 8;
      Actor.z.params[3] = var3;
      Actor.z.xFixed = super.xFixed;
      Actor.z.yFixed = super.yFixed + super.bbox[3];
      Actor.z.state = 1;
      Actor.z.drawFlags &= -8388609;
      Actor.z.drawFlags |= 33554432;
      Actor.z.p();
      return var1;
   }

   private Actor a(boolean var1, boolean var2) {
      Actor var3 = null;
      int var4 = 32768;
      Actor.G[0] = 32768;
      boolean var5 = false;
      boolean var6 = (super.drawFlags & 1) == 0;
      if (!var1) {
         var6 = !var6;
      }

      for (int var7 = 0; var7 < Game.N; var7++) {
         Actor var8;
         if (((var8 = Game.M[var7]).flags & 262144) != 0
            && (var2 ? var8.yFixed - super.yFixed >= 512 : var8.yFixed - super.yFixed <= 512)
            && (var6 ? var8.xFixed >= super.xFixed : var8.xFixed <= super.xFixed)) {
            int var9 = Actor.approxDistance(super.xFixed - var8.xFixed, super.yFixed - var8.yFixed);
            int var10 = -9999;
            if (Game.y != null) {
               if (var6) {
                  var10 = Actor.approxDistance(super.xFixed - Game.y.bbox[2], 0);
               } else {
                  var10 = Actor.approxDistance(super.xFixed - Game.y.bbox[0], 0);
               }
            }

            if (var9 <= 32768 && (var10 == -9999 || var9 <= var10) && (var3 == null || var3 != null && var9 < var4)) {
               var4 = var9;
               var3 = var8;
               Actor.G[0] = var9;
            }
         }
      }

      return var3;
   }

   private void d(boolean var1) {
      if (super.F != null && !super.F.a(this, false)) {
         super.F = null;
         this.i(16, 0);
         return;
      } else if (var1) {
         an = 0;
         ao = false;
         return;
      } else {
         if (Game.a(16416, false)) {
            ao = Game.frameCounter - an < 6;
            an = Game.frameCounter;
         } else {
            if (Game.a(false)) {
               an = 0;
            }

            ao = false;
         }

         boolean var2 = false;
         boolean var3 = ao || Game.frameCounter - an < 3;
         switch (this.getAnim()) {
            case 226:
               this.a(512, true);
               super.params[27] = 2;
               if (this.s()) {
                  if (var3) {
                     this.setAnim(227, 0);
                  } else {
                     var2 = true;
                  }
               }
               break;
            case 227:
               this.a(512, true);
               super.params[27] = 2;
               if (this.s()) {
                  if (var3) {
                     if (this.a(true, false) != null && GameLib.randomInt() % 2 == 0) {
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
               this.a(512, true);
               super.params[27] = 5;
               if (this.s()) {
                  var2 = true;
               }
               break;
            case 230:
               if (this.s()) {
                  this.ah = 0;
                  this.ai = 0;
                  if (var3) {
                     this.setAnim(231, 0);
                  } else {
                     var2 = true;
                  }
               }
               break;
            case 231:
               if (this.s()) {
                  this.ah = 0;
                  this.ai = 0;
                  if (var3) {
                     this.setAnim(232, 0);
                  } else {
                     var2 = true;
                  }
               }
               break;
            case 232:
               if (this.s()) {
                  this.ah = 0;
                  this.ai = 0;
                  var2 = true;
               }
         }

         if (var2) {
            an = 0;
            ao = false;
         }

         if (var2) {
            if (this.ah == 11) {
               this.ah = 0;
               this.ai = 0;
            }

            this.i(this.ah, this.ai);
            this.setAnim(0, 0);
         }
      }
   }
}
