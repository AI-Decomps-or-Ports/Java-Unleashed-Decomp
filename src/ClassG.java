final class ClassG extends ClassE {
   private int ah;
   private int ai;
   private int aj;
   private static int ak;
   static int ab;
   static int ac = -1;
   static int ad;
   static int ae;
   private static ClassE al;
   private static ClassE am;
   public static int af = 0;
   public static int ag = 0;
   private static int an;
   private static boolean ao;

   static boolean v(int var0) {
      return (ab & var0) != 0;
   }

   static void j() {
      ac = -1;
      ad = 0;
      al = null;
      ab = 0;
   }

   final void a(int var1, int var2, int var3, boolean var4, int var5) {
      super.r = new int[4];
      super.p = 0;
      super.q = 0;
      super.c &= -536870913;
      super.c &= -8388609;
      super.c |= 33554432;
      if (var4) {
         super.c |= 1;
      } else {
         super.c &= -2;
      }

      super.c |= -1073741824;
      super.v |= 1050624;
      super.I |= 4;
      super.I &= -9;
      super.g = var2 << 8;
      super.h = var3 << 8;
      super.k = 20;
      super.l = var1;
      super.s = new int[31];
      super.s[14] = 3;
      super.s[13] = 0;
      if (var5 == 0) {
         super.s[15] = 30;
      } else {
         super.s[15] = 60;
      }

      super.s[16] = 0;
      super.s[20] = 20000;
      super.s[21] = 7680;
      super.s[22] = 5000;
      if (ClassE.E == null) {
         ClassE.E = new ClassE();
      }

      ClassF.a(this);
      this.m();
      if (var5 == 0) {
         ab = 10;
      } else {
         ab = 5;
      }

      super.H = new byte[3][8];
   }

   public final boolean D() {
      return super.p == 1 || super.p == 2;
   }

   private boolean P() {
      return super.P < 0 ? false : this.D() && (ClassE.f(super.P, super.Q) & 512) != 0;
   }

   final boolean E() {
      return (ClassE.f(super.P, super.Q) & 256) != 0;
   }

   final boolean F() {
      int var1 = super.Q;
      if (super.T) {
         var1++;
      } else {
         var1--;
      }

      return var1 >= 0 && var1 < ClassE.s(super.P) ? (ClassE.f(super.P, var1) & 256) != 0 : false;
   }

   private boolean Q() {
      return this.D() && (ClassE.r(super.P) & 2048) != 0;
   }

   public final void G() {
      int var1 = (super.P << 16) + super.Q;
      this.d(super.U, 0);
      if (var1 == (super.P << 16) + super.Q) {
         this.b(this.y(this.b()), 14);
         super.c = ClassE.G[0];
      }
   }

   final void q() {
      this.t();
      if (super.s[17] > 0) {
         super.s[17]--;
      }

      if (super.s[25] > 0) {
         super.s[25]--;
      }

      if (super.s[30] > 0) {
         super.s[30]--;
      }

      super.s[0] = super.t;
      super.s[1] = super.u;
      super.s[11] = super.g;
      super.s[12] = super.h;
      super.R = super.g;
      super.S = super.h;
      al = null;
      if (ClassF.s(0)) {
         if (ClassF.a(4112, true)) {
            super.g -= 4096;
         }

         if (ClassF.a(8256, true)) {
            super.g += 4096;
         }

         if (ClassF.a(1028, true)) {
            super.h -= 4096;
         }

         if (ClassF.a(2304, true)) {
            super.h += 4096;
         }

         this.p();
         super.p = 0;
      } else if (super.s[10] == 1) {
         super.g = super.s[11];
         super.h = super.s[12];
      } else {
         super.k = 20;
         if ((ak & 1) != 0) {
            if (ClassF.a(8, true) && (super.c & 1) == 0 || ClassF.a(2, true) && (super.c & 1) != 0) {
               if ((super.c & 1) == 0) {
                  ClassF.T |= 8192;
               } else {
                  ClassF.T |= 4096;
               }
            } else {
               ak &= -2;
               ClassF.T &= -4097;
            }
         }

         if (super.p == 20) {
            super.c &= -33554433;
            super.s[25] = 0;
            super.s[24] = 0;
            if (this.s()) {
               if (super.s[14] > 0) {
                  int var1 = super.s[14];
                  if (ClassF.o(ClassF.B)) {
                     ClassF.t(0);
                  } else {
                     ClassF.t(1);
                  }

                  ClassE.y.s[14] = --var1;
               } else {
                  ClassF.u();
               }
            }
         } else if (!this.Y()) {
            label1019:
            switch (super.p) {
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
                  if (super.F != null && super.F.a(this, false)) {
                     this.V();
                     int var3;
                     if ((var3 = this.b()) == 180) {
                        super.u = super.t = 0;
                        if (this.s()) {
                           this.b(181, 0);
                        }
                     } else if (var3 == 181) {
                        this.b(182, 128);
                        ClassF.a(3, 3, 7);
                     } else if (var3 == 173) {
                        this.b(9, 46);
                     }
                  } else {
                     super.F = null;
                     this.i(16, 0);
                  }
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
                  switch (this.b()) {
                     case 176:
                        if (this.s()) {
                           this.i(16, 16);
                           this.b(173, 0);
                           int var31 = 1792 * ClassD.c(super.s[23]) >> 8;
                           super.t = Math.max(Math.abs(var31), 512);
                           if ((super.c & 1) != 0) {
                              super.t = -super.t;
                           }

                           super.u = -1792;
                        }
                        break label1019;
                     case 248:
                        if (this.s()) {
                           if (am.l == 42) {
                              super.F = am;
                              super.F.s[7] = 0;
                              super.F.p = 1;
                              super.F.b(this);
                              super.F.s[9] = (super.c & 1) == 0 ? 0 : 1;
                              super.F.s[6] = ((super.c & 1) == 0 ? -1 : 1)
                                 * (ClassD.h - ClassD.a(Math.abs(super.g - am.g), Math.abs(am.h - super.h)) % ClassD.h);
                              super.F.s[6] = super.F.s[6] << 8;
                              super.p = 7;
                              this.b(81, 0);
                              super.F.C();
                           } else {
                              super.g = am.g;
                              super.h = am.h;
                              super.t = 896;
                              super.s[23] = ClassD.h / 2;
                              ClassE.y.i(5, 0);
                              ClassE.y.b(176, 128);
                           }

                           am = null;
                        }
                     default:
                        break label1019;
                  }
               case 7:
                  boolean var24 = ClassF.a(1028, false);
                  boolean var25 = ClassF.a(2, false);
                  boolean var26 = ClassF.a(8, false);
                  if (super.F != null) {
                     super.F.b(this);
                  }

                  if (var24 || var25 || var26) {
                     this.i(16, 1537);
                     super.s[4] = 0;
                     super.u -= 5600;
                     if (var25) {
                        super.t -= 672;
                        super.c |= 1;
                     }

                     if (var26) {
                        super.t += 672;
                        super.c &= -2;
                     }

                     super.s[5] = var24 ? 1028 : (var25 ? 2 : 8);
                     int var27 = ClassE.y.d.a(81);
                     int var28 = super.F.s[6] / 2275;
                     int var29 = var27 / 2 - 1;
                     if (Math.abs(var28) >= var29) {
                        super.c &= -2;
                        super.t = 1792;
                        super.u = -5600;
                        if (var28 < 0) {
                           super.c |= 1;
                           super.t = -super.t;
                        }
                     }

                     if (v(4)) {
                        this.b(173, 46);
                     } else {
                        this.b(6, 46);
                     }

                     super.F.p = 2;
                     super.F = null;
                  }
                  break;
               case 10:
                  this.d(false);
                  break;
               case 11:
                  switch (this.b()) {
                     case 233:
                        if (super.t != 0) {
                           super.g = super.g + super.t;
                           super.g = super.g - super.t;
                           int var33 = am.g;
                           int var34;
                           if (super.t > 0) {
                              var34 = var33 + am.r[0];
                           } else {
                              var34 = var33 + am.r[2];
                           }

                           if (this.b(var34, am.h, 5120)) {
                              super.g = var34;
                              if (super.t > 0) {
                                 super.g = super.g - super.r[2];
                              } else {
                                 super.g = super.g - super.r[0];
                              }

                              am = null;
                              super.t = 0;
                           }
                        } else {
                           this.b(super.q, 128);
                           this.i(10, 1);
                        }
                     default:
                        break label1019;
                  }
               case 16:
                  int var5 = this.b();
                  if (super.F != null && !super.F.a(this, true)) {
                     super.F = null;
                  }

                  if (var5 == 180) {
                     super.u = super.t = 0;
                     if (this.s()) {
                        this.b(181, 0);
                        super.u = 4032;
                     }
                  } else {
                     int var6;
                     if ((var6 = ClassF.d(this)) >= 0 && (super.q & 32768) == 0) {
                        ClassE.a(1073741824, 0, 165, super.g >> 8, ClassF.V[var6][1] >> 8, 30, 0);
                     }

                     if (var6 >= 0) {
                        super.q |= 32768;
                        this.aa();
                     } else {
                        super.q &= -32769;
                        super.s[20] = 20000;
                     }

                     ClassE var7;
                     if ((super.q & 1024) != 0
                        && v(2)
                        && ClassF.a(16416, false)
                        && this.b() == 6
                        && (var7 = this.a(true, true)) != null
                        && ClassE.c(super.g - var7.g, super.h - var7.h) <= 32768) {
                        super.s[28] = var7.g;
                        super.s[29] = var7.h;
                        super.q |= 2048;
                     } else {
                        if ((super.q & 2048) != 0) {
                           if (this.b(super.s[28], super.s[29], 7168)) {
                              super.q &= -2049;
                           }

                           if (super.u == 0) {
                              this.b(9, 14);
                              super.q &= -2049;
                           }

                           if (super.u != 0) {
                              break;
                           }
                        }

                        boolean var10000;
                        label993: {
                           if (v(4) && ClassF.a(16416, true)) {
                              ClassG var10 = this;
                              ClassE var11 = null;
                              int var12 = 12288;
                              ClassE.G[0] = 12288;
                              boolean var13 = false;
                              boolean var14 = (super.c & 1) == 0;

                              for (int var15 = 0; var15 < ClassF.N; var15++) {
                                 ClassE var16;
                                 int var17;
                                 if (((var16 = ClassF.M[var15]).v & 8192) != 0
                                    && (var14 ? var16.g >= var10.g : var16.g <= var10.g)
                                    && (var17 = ClassE.c(var10.g - var16.g, var10.h - var16.h)) <= 12288
                                    && (var11 == null || var11 != null && var17 < var12)) {
                                    var12 = var17;
                                    var11 = var16;
                                    ClassE.G[0] = var17;
                                 }
                              }

                              if (var11 != null) {
                                 ClassE.y.b(248, 128);
                                 ClassE.y.i(5, 0);
                                 ClassE.y.h = var11.h + 7936;
                                 am = var11;
                                 var10000 = true;
                                 break label993;
                              }
                           }

                           var10000 = false;
                        }

                        if (!var10000) {
                           if (var5 != 180 && var5 != 181 && ClassF.a(16416, true) && v(1) && super.s[15] >= 20) {
                              super.s[15] = super.s[15] - 20;
                              this.b(180, 128);
                              super.u = super.t = 0;
                           } else if (super.u == 0 && (super.H[2][0] & 16) != 0) {
                              super.h = super.h + super.r[3];
                              if (super.p == 16) {
                                 this.i(0, 0);
                                 this.X();
                                 super.u = 0;
                              }

                              super.h = ((super.h + super.r[3] + 256) / 4096 << 12) - 256 - super.r[3];
                              if (ClassF.a(2304, true)) {
                                 this.b(15, 128);
                              }
                           } else {
                              if (((super.q & 64) == 0 || super.u > 0) && ((super.q & 128) == 0 || super.u < 0) && (super.q & 512) != 0) {
                                 if (ClassF.a(super.s[5], true) && !v(4)) {
                                    short var19 = 280;
                                    if ((super.q & 32768) != 0) {
                                       var19 = 196;
                                    }

                                    super.u -= var19;
                                    if (super.u < -5376) {
                                       super.u = -5376;
                                    }
                                 } else {
                                    super.q &= -513;
                                 }
                              }

                              if (this.b() == 173) {
                                 super.c |= 4096;
                              }

                              if ((this.a(false) || (super.c & 1) == 0 && ClassF.a(2, true) || (super.c & 1) != 0 && ClassF.a(8, true)) && this.b() != 6) {
                                 this.I();
                              }

                              int var20;
                              int var21;
                              if (this.s() && (var21 = x(var20 = this.b())) != var20) {
                                 var20--;
                                 switch (var21) {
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
                                    case 5:
                                    default:
                                       break;
                                    case 6:
                                       if (var20 < 44) {
                                          var20 = 6;
                                       }
                                 }

                                 this.b(var20, 14);
                              }

                              if (super.u >= 0
                                 && this.b() != 6
                                 && this.b() != 4
                                 && this.b() != 9
                                 && (super.q & 448) == 0
                                 && this.b() != 181
                                 && (super.q & 4) == 0) {
                                 if (this.b() == 240 || this.b() == 239) {
                                    this.b(9, 46);
                                 } else if ((super.q & 33) != 0) {
                                    this.b(8, 14);
                                 } else {
                                    this.b(9, 14);
                                 }

                                 super.c |= 4096;
                                 if ((super.c & 1) == 0 && super.t < 0 || (super.c & 1) != 0 && super.t > 0) {
                                    this.I();
                                 }
                              }
                           }
                        }
                     }
                  }
                  break;
               case 19:
                  label908: {
                     this.V();
                     if (super.u == 0 && (super.H[2][0] & 16) != 0) {
                        super.h = super.h + super.r[3];
                        super.h = ((super.h + super.r[3] + 256 >> 8) / 16 << 8 << 4) - 256 - super.r[3];
                        this.i(0, 0);
                        this.b(0, 0);
                        if (this.z()) {
                           break label908;
                        }
                     }

                     super.u += 672;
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

            switch (super.p) {
               case 0:
               case 3:
                  if (this.b() != 12 && this.b() != 13 && this.b() != 199 && this.b() != 200) {
                     if (this.B(Math.abs(super.t))) {
                        if (!C(this.b()) && v(1) && ClassF.a(16416, true)) {
                           this.U();
                        }

                        if (this.b(true)) {
                           this.a(168, true, true, this.aj);
                        } else if (this.a(true)) {
                           if (this.b() == 6) {
                              this.a(168, false, true, 4076);
                           } else {
                              if (this.b() == 2) {
                                 this.b(0, 0);
                              }

                              if (C(this.b())) {
                                 this.I();
                              } else if (this.b() != 2) {
                                 this.T();
                              }
                           }
                        } else if (super.t > 5824) {
                           this.a(112, false, true, this.aj);
                        } else if (this.b() == 6 || this.b() != 2 && this.b() != 3) {
                           this.a(168, false, true, this.aj);
                        } else {
                           this.a(294, false, true, this.aj);
                        }
                     }

                     if ((super.c & 1) != 0 && super.t > 0) {
                        super.t = 0;
                     }

                     if ((super.c & 1) == 0 && super.t < 0) {
                        super.t = 0;
                     }
                  } else if (v(2)) {
                     this.a(588, false, true, this.aj);
                  } else {
                     this.a(140, false, true, this.aj);
                  }
                  break;
               case 1:
               case 2:
                  if ((ClassE.r(super.P) & 8192) != 0) {
                     super.U = 4480;
                  } else {
                     label1063: {
                        boolean var41 = this.B(super.U);
                        if (this.E()) {
                           var41 = true;
                        }

                        if (var41) {
                           boolean var42 = (ClassE.f(super.P, super.Q) & 32768) != 0;
                           boolean var43 = false;
                           boolean var44 = false;
                           boolean var45 = (super.c & 1) == 0;
                           boolean var46 = super.s[0] > 0;
                           boolean var47 = this.b(true);
                           boolean var48 = this.a(true);
                           if (var47) {
                              var47 = super.s[0] == 0 ? true : (var45 ? var46 : !var46);
                              if (var42) {
                                 var47 = !var47;
                              }

                              var48 = !var47;
                           } else if (var48 && super.q != 2) {
                              if (super.s[0] == 0) {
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
                              ClassE.g(super.P, super.Q);
                              if (ClassE.L != ClassE.M) {
                                 boolean var49 = ClassE.L > ClassE.M;
                                 ClassE.g(super.P, 0);
                                 if (var49 != ClassE.L > ClassE.M || ClassE.L > ClassE.M) {
                                    boolean var50 = var47;
                                    var47 = var48;
                                    var48 = var50;
                                 }
                              }
                           }

                           if (!C(this.b()) && v(1) && ClassF.a(16416, true)) {
                              this.U();
                           }

                           if (var47) {
                              if ((ClassE.f(super.P, super.Q) & 2048) != 0 && !this.E()) {
                                 super.U += 448;
                              } else if ((ClassE.f(super.P, super.Q) & 512) != 0) {
                                 super.U += 290;
                              } else {
                                 super.U += 336;
                              }
                           } else if (this.D() && (ClassE.f(super.P, super.Q) & 512) == 0) {
                              if (this.b() != 13 && this.b() != 12 && this.b() != 199 && this.b() != 200) {
                                 if (var48) {
                                    if (this.b() == 6) {
                                       super.U -= 784;
                                    } else if (this.E()) {
                                       super.U -= 1008;
                                    } else if (this.Q()) {
                                       super.U -= 672;
                                    } else {
                                       if (C(this.b())) {
                                          System.out.println("turn!!!!!!!!!!!!!!!!!!");
                                          this.I();
                                          super.U = 336;
                                          break label1063;
                                       }

                                       if (!this.R()) {
                                          this.T();
                                       }
                                    }
                                 } else if (super.U > 5824) {
                                    super.U -= 112;
                                 } else if (super.q == 2) {
                                    if (!this.R()) {
                                       super.U -= 224;
                                    }
                                 } else if (!this.R()) {
                                    if (this.b() == 2 || this.b() == 3) {
                                       super.U -= 294;
                                    } else if (this.E()) {
                                       super.U -= 672;
                                    } else if (this.Q()) {
                                       super.U -= 224;
                                    } else {
                                       super.U -= 448;
                                    }
                                 }
                              } else if (v(2)) {
                                 super.U -= 588;
                              } else {
                                 super.U -= 140;
                              }
                           }

                           if (super.U < 0) {
                              super.U = 0;
                           }

                           if (super.U > this.aj) {
                              super.U = this.aj;
                           }

                           if (this.b() == 13 || this.b() == 12 || this.b() == 199 || this.b() == 200 || this.b() == 240) {
                              break label1063;
                           }

                           if (this.b() == 239) {
                              if (super.U == 0) {
                                 this.b(240, 0);
                              }
                              break label1063;
                           }
                        }

                        label827:
                        if (this.D()) {
                           if (this.b() != 0 && this.b() != 10 && this.b() != 11 && (super.U != 0 || (ClassE.f(super.P, super.Q) & 512) != 0)) {
                              int var51 = super.V;
                              if (super.u >= 0 && var51 > 0 && super.q != 2) {
                                 var51 *= 6;
                              }

                              super.U += var51;
                           }

                           if (super.U < 0) {
                              super.U = 0;
                           }

                           if (super.U > this.aj) {
                              super.U = this.aj;
                           }

                           if (super.U < 1344 || super.U < 3449 && (ClassE.r(super.P) & 4096) != 0) {
                              if ((ClassE.f(super.P, super.Q) & 512) != 0) {
                                 if (super.U == 0) {
                                    this.I();
                                    super.U += 336;
                                    break label827;
                                 }
                              } else if (((ClassE.f(super.P, super.Q) & 32768) != 0 || (ClassE.f(super.P, super.Q) & 256) != 0)
                                 && (super.u <= 0 || (ClassE.f(super.P, super.Q) & 256) != 0)) {
                                 ClassE.g(super.P, super.Q);
                                 if (Math.abs(ClassE.L - ClassE.M) << 2 > Math.abs(ClassE.N - ClassE.O)) {
                                    ClassE.c(2240, super.P, super.Q);
                                    super.t = ClassE.G[0] * 3 / 4;
                                    if (Math.abs(super.t) < 768) {
                                       super.t = ClassE.G[0];
                                    }

                                    if (this.E()) {
                                       super.t = 0;
                                    }

                                    super.u = ClassE.G[1];
                                    this.i(16, 192);
                                    super.s[4] = 0;
                                    super.g = super.g + (super.r[0] + super.r[2]) / 2;
                                    super.h = super.h + super.r[3];
                                    this.b(9, 14);
                                    super.P = -1;
                                    break label827;
                                 }
                              }
                           }

                           label793:
                           if (super.U == 0) {
                              if (super.q == 2) {
                                 super.T = !super.T;
                                 this.b(0, 0);
                              }

                              super.q = 0;
                              boolean var52 = true;
                              if (this.R()) {
                                 if (super.V < 0) {
                                    if (this.a(true)) {
                                       this.I();
                                       break label793;
                                    }

                                    super.T = !super.T;
                                    this.H();
                                    super.U = 1344;
                                    super.q = 2;
                                 } else {
                                    this.H();
                                    super.U = 896;
                                 }

                                 var52 = false;
                              } else if (this.b() != 11
                                 && this.b() != 10
                                 && this.b() != 0
                                 && this.b() != 6
                                 && this.b() != 7
                                 && this.b() != 15
                                 && this.b() != 179
                                 && this.b() != 178
                                 && this.b() != 177
                                 && this.b() != 182
                                 && (this.b() < 183 || this.b() > 196)
                                 && this.b() != 197
                                 && this.b() != 198
                                 && this.b() != 199
                                 && this.b() != 200
                                 && this.b() != 201
                                 && this.b() != 202
                                 && this.b() != 203
                                 && this.b() != 240
                                 && this.b() != 239) {
                                 if (this.S()) {
                                    this.b(this.y(10), 256);
                                 } else {
                                    this.b(0, 256);
                                 }
                              }

                              if (var52) {
                                 super.T = this.a(super.P, super.Q, 0, 0, (super.c & 1) == 0);
                              }
                           }
                        }
                     }
                  }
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
                  super.t = super.u = 0;
                  break;
               case 16:
                  label770: {
                     if ((super.q & 256) == 0) {
                        short var54 = 512;
                        short var55 = 1024;
                        short var56 = 1280;
                        if ((super.q & 32768) != 0) {
                           var54 = 409;
                           var55 = 819;
                           var56 = 1024;
                        }

                        if ((super.q & 1) != 0) {
                           super.u += var55;
                        } else if ((super.q & 2) != 0) {
                           super.u += var56;
                        } else {
                           if ((super.q & 16) != 0) {
                              super.u += var54;
                              break label770;
                           }

                           super.u += var54;
                        }
                     }

                     if ((super.q & 192) != 192) {
                        int var57 = x(this.b());
                        int var58 = 1792;
                        if (var57 == 4) {
                           var58 = 2139062143;
                        }

                        boolean var59 = (super.c & 1) == 0 && ClassF.a(8776, true);
                        boolean var60 = (super.c & 1) != 0 && ClassF.a(4242, true);
                        if (((super.q & 64) == 0 || super.u > 0) && ((super.q & 128) == 0 || super.u < 0) && var57 != 181) {
                           if (var59 || var60) {
                              short var61 = 768;
                              if ((super.q & 16384) != 0 && super.u < 0) {
                                 var61 = 128;
                              }

                              this.a(var61, true, false, 1792);
                           } else if (this.a(true)) {
                              this.a(768, false, false, var58);
                           } else if ((super.q & 516) == 0) {
                              this.a(128, false, true, var58);
                           }
                        }

                        if (super.u >= 4608) {
                           super.u = 4608;
                        }
                     }
                  }
            }

            ClassG var62 = ClassE.y;
            if (ClassE.y.s[19] == 1) {
               if (var62.g < ClassF.z[0] + 4096) {
                  var62.g = ClassF.z[0] + 4096;
               } else if (var62.g > ClassF.z[2] - 4096) {
                  var62.g = ClassF.z[2] - 4096;
               }

               if (var62.r[1] < ClassF.z[1]) {
                  var62.h = var62.h + (ClassF.z[1] - var62.r[1]);
               } else if (var62.r[3] > ClassF.z[3]) {
                  var62.h = var62.h - (var62.r[3] - ClassF.z[3]);
               }
            }

            if (ClassF.y != null && ClassF.y.p == 1) {
               ClassF.y.a(var62);
            }
         }
      }
   }

   public final void i(int var1, int var2) {
      if (super.l == 196608) {
         this.ah = super.p;
         this.ai = super.q;
      }

      super.p = var1;
      super.q = var2;
      if (super.l == 196608) {
         if (!ClassE.y.D() && (super.p & -2147483648) == 0) {
            super.I |= 112;
            super.P = -1;
         } else {
            super.I &= -113;
            if (this.P()) {
               if (super.U < 1344) {
                  super.U = 1344;
               }

               this.b(69, 14);
            } else if (this.D() && (ClassE.r(super.P) & 4096) != 0) {
               this.b(68, 14);
            } else if (this.Q()) {
               this.b(240, 0);
            } else if (this.ah == 10) {
               this.b(0, 0);
            }
         }

         if (super.p == 0) {
            ac = -1;
         }
      }
   }

   private boolean B(int var1) {
      boolean var2 = false;
      int var3;
      int var4 = var3 = this.b();
      boolean var5 = this.b(true);
      if (this.D()) {
         var4 = x(this.b());
      }

      switch (var4) {
         case 0:
         case 10:
         case 11:
            if (var1 == 0) {
               return !var2 && var3 != this.b() ? this.B(var1) : var2;
            }

            this.b(2, 14);
            break;
         case 2:
            if (var1 >= 1792) {
               this.b(3, 14);
            } else {
               var2 = true;
            }

            return !var2 && var3 != this.b() ? this.B(var1) : var2;
         case 3:
            if (var1 >= 4928) {
               this.b(4, 14);
               return !var2 && var3 != this.b() ? this.B(var1) : var2;
            } else {
               if (var1 < 1792 && !var5) {
                  this.b(2, 14);
               } else {
                  var2 = true;
               }

               return !var2 && var3 != this.b() ? this.B(var1) : var2;
            }
         case 4:
            if (var1 < 4928 && !var5) {
               this.b(3, 14);
            } else {
               var2 = true;
            }

            return !var2 && var3 != this.b() ? this.B(var1) : var2;
         case 6:
            if (var1 < 392 && !var5) {
               this.b(2, 14);
            } else {
               var2 = true;
            }

            return !var2 && var3 != this.b() ? this.B(var1) : var2;
         case 12:
         case 13:
         case 199:
         case 200:
         case 201:
         case 202:
         case 203:
            break;
         case 68:
            var2 = true;
            return !var2 && var3 != this.b() ? this.B(var1) : var2;
         case 69:
            if (var1 >= this.aj) {
               return !var2 && var3 != this.b() ? this.B(var1) : var2;
            }
            break;
         case 82:
         case 95:
         case 108:
         case 121:
         case 134:
         case 147:
            return false;
         case 182:
            return false;
         case 239:
            var2 = true;
            return !var2 && var3 != this.b() ? this.B(var1) : var2;
         case 240:
            if (var1 != 0) {
               this.b(239, 10);
               break;
            }

            return !var2 && var3 != this.b() ? this.B(var1) : var2;
         default:
            return !var2 && var3 != this.b() ? this.B(var1) : var2;
      }

      var2 = true;
      return !var2 && var3 != this.b() ? this.B(var1) : var2;
   }

   private boolean R() {
      if (super.P < 0) {
         return false;
      } else {
         int var1;
         if (((var1 = ClassE.f(super.P, super.Q)) & 32768) != 0) {
            return true;
         } else {
            ClassE.g(super.P, super.Q);
            int var2 = Math.abs(ClassE.L - ClassE.M) >> 8;
            int var3 = Math.abs(ClassE.N - ClassE.O) >> 8;
            if ((ClassE.r(super.P) & 15) != 1 || (ClassE.f(super.P, super.Q) & 4096) != 0) {
               return ClassD.a(ClassD.a(var2, var3)) >= 50;
            } else if ((var1 & 1024) == 0) {
               return this.y(2) != 2;
            } else {
               return (ClassE.N <= ClassE.O || super.g <= (ClassE.L + ClassE.M) / 2) && (ClassE.N >= ClassE.O || super.g >= (ClassE.L + ClassE.M) / 2)
                  ? var3 >= var2 / 2
                  : false;
            }
         }
      }
   }

   private boolean S() {
      if ((ClassE.f(super.P, super.Q) & 32768) != 0) {
         return true;
      } else {
         ClassE.g(super.P, super.Q);
         int var2 = Math.abs(ClassE.L - ClassE.M) >> 8;
         int var3 = Math.abs(ClassE.N - ClassE.O) >> 8;
         int var4;
         return (var4 = ClassD.a(ClassD.a(var2, var3))) > 40 && var4 < 50;
      }
   }

   private void T() {
      if (this.b() != 13 && this.b() != 12 && this.b() != 199 || this.b() != 200) {
         ClassF.a(1, -1, false);
         if (v(1) && this.a(false, false) != null) {
            this.b(200, 14);
            return;
         }

         if (this.x() >= 4928) {
            this.b(13, 14);
            return;
         }

         this.b(12, 14);
      }
   }

   private static boolean C(int var0) {
      return var0 == 199 || var0 == 201 || var0 == 202 || var0 == 203;
   }

   private void U() {
      if (!C(this.b()) && this.b() != 239 && this.b() != 13 && this.b() != 12 && this.b() != 199 && this.b() != 200) {
         this.b(199, 14);
         ClassF.a(1, -1, false);
      }
   }

   public final void w(int var1) {
      super.s[30] = var1;
   }

   public final boolean a(boolean var1) {
      return !this.D() ? super.a(var1) : !super.T && ClassF.a(8256, true) || super.T && ClassF.a(4112, true);
   }

   public final boolean b(boolean var1) {
      if (super.s[30] > 0) {
         return true;
      } else {
         return !this.D() ? super.b(var1) : super.T && ClassF.a(8256, true) || !super.T && ClassF.a(4112, true);
      }
   }

   public final void H() {
      short var1 = 512;
      if (super.p == 2) {
         var1 = 384;
      }

      if ((ClassE.f(super.P, super.Q) & 16384) != 0) {
         var1 = 2560;
      }

      if (this.E()) {
         var1 = 0;
      }

      boolean var2 = super.T;
      int var3 = var1;
      short var4 = super.Q;
      short var5 = super.P;
      ClassE.g(super.P, var4);
      int var10001;
      if (ClassE.N == ClassE.O) {
         var10001 = 0;
      } else if (ClassE.L == ClassE.M) {
         if (ClassE.N < ClassE.O ^ var2) {
            var3 = -var1;
         }

         var10001 = var3;
      } else {
         int var6 = Math.abs(ClassE.L - ClassE.M);
         int var7 = Math.abs(ClassE.N - ClassE.O);
         int var8 = ClassE.c(var6, var7);
         int var9 = var1 * (var7 >> 8) / (var8 >> 8);
         switch (ClassE.e(var5, var4)) {
            case 1:
            case 3:
               if (ClassE.L < ClassE.M ^ var2) {
                  var9 = -var9;
               }

               var10001 = var9;
               break;
            case 2:
            case 4:
               if (ClassE.L > ClassE.M ^ var2) {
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
         return var0 >= 148 && var0 <= 159 ? 4 : var0;
      }
   }

   private void V() {
      boolean var1 = ClassF.a(2304, true);
      boolean var2 = ClassF.a(128, true);
      boolean var3 = ClassF.a(512, true);
      if (this.b() < 0) {
         this.b(0, 0);
      }

      if (super.F != null && !super.F.a(this, false)) {
         super.F = null;
      }

      int var4 = this.b();
      if (ClassF.a(16416, true) && super.p != 19) {
         this.D(7168);
      }

      if (this.D()) {
         var4 = x(this.b());
      }

      boolean var10000;
      label658: {
         if (var4 == 0
            || var4 == 2
            || var4 == 3
            || var4 == 4
            || var4 == 6
            || var4 == 69
            || var4 == 10
            || var4 == 11
            || var4 == 160
            || var4 == 240
            || var4 == 239) {
            boolean var7 = this.D();
            boolean var8 = ClassF.a(1028, false);
            boolean var9 = ClassF.a(2, false);
            boolean var10 = ClassF.a(8, false);
            label591:
            if (var8 || var9 || var10) {
               if (var7) {
                  ClassE.W = ClassE.f(super.P, super.Q) & 15;
                  ac = super.P << 16 | super.Q;
                  if ((ClassE.r(super.P) & 4096) != 0) {
                     break label591;
                  }

                  if ((ClassE.f(super.P, super.Q) & 8192) != 0) {
                     super.t >>= 1;
                  }
               }

               if (var7 && (ClassE.f(super.P, super.Q) & 8192) == 0) {
                  super.s[4] = var4;
                  short var11 = super.P;
                  short var12 = super.Q;
                  if (this.E()) {
                     super.t = (super.c & 1) == 0 ? Math.abs(super.t) : -Math.abs(super.t);
                  }

                  if (v(4)) {
                     if (this.Q()) {
                        this.b(173, 46);
                        super.u = -6720;
                     } else {
                        this.b(173, 0);
                     }

                     this.i(16, 1537);
                  } else {
                     this.b(6, 256);
                     this.i(16, 1540);
                  }

                  if (!this.Q()) {
                     ClassE.c(3584, var11, var12);
                     super.t = ClassE.G[0];
                     super.u = ClassE.G[1];
                  }

                  super.s[5] = var8 ? 1028 : (var9 ? 2 : 8);
                  var10000 = true;
                  break label658;
               }

               if (var4 != 0 && var4 != 10 && var4 != 11) {
                  this.i(16, 1537);
                  super.s[4] = var4;
                  super.u = -5152;
                  if (ClassF.n(ClassF.B)) {
                     super.u = -5600;
                  }

                  super.s[5] = var8 ? 1028 : (var9 ? 2 : 8);
                  if (var4 == 4 || var4 == 6) {
                     super.u = -5152;
                  }

                  if (v(4)) {
                     if (this.Q()) {
                        super.u = 6720;
                        this.b(173, 46);
                     } else {
                        this.b(173, 14);
                     }
                  } else {
                     this.b(6, 14);
                  }

                  var10000 = true;
                  break label658;
               }

               boolean var13 = (super.c & 1) == 0;
               super.s[5] = var8 ? 1028 : (var9 ? 2 : 8);
               if (var13 && var9 || !var13 && var10) {
                  this.I();
               }

               this.i(16, 1537);
               super.u = -5152;
               if (ClassF.n(ClassF.B)) {
                  super.u = -5600;
               }

               if (var8) {
                  if (v(4)) {
                     if (this.Q()) {
                        super.u = 6720;
                        this.b(173, 46);
                     } else {
                        this.b(173, 14);
                     }
                  } else {
                     this.b(6, 4);
                  }
               } else {
                  if (v(4)) {
                     if (this.Q()) {
                        super.u = 6720;
                        this.b(173, 36);
                     } else {
                        this.b(173, 4);
                     }
                  } else {
                     this.b(6, 4);
                  }

                  super.t = 1120;
                  if (var9) {
                     super.t = -1120;
                  }
               }

               var10000 = true;
               break label658;
            }
         }

         var10000 = false;
      }

      if (var10000) {
         ClassF.a(1, -1, false);
      } else {
         if (this.D()) {
            if ((ClassE.r(super.P) & 16384) != 0) {
               this.i(16, 0);
               this.b(9, 14);
               return;
            }

            if ((ClassE.r(super.P) & 4096) != 0 && Math.abs(super.t) < 3449) {
               this.i(16, 0);
               this.b(9, 14);
               return;
            }
         }

         label642: {
            label518:
            if (v(1)) {
               if (!ClassF.a(16416, (ab & 1) == 0) || ClassE.z == null) {
                  var10000 = false;
                  break label642;
               }

               if (var4 != 0 && var4 != 2 && var4 != 10 && var4 != 11 || super.H[2][0] == 0 && super.F == null || ClassE.z.p != 0 && ClassE.z.p != 3) {
                  var10000 = false;
                  break label642;
               }

               ClassE var17 = this.a(true, false);
               if (!this.D() && var17 != null && var17.l == 65542 && ClassE.G[0] <= 21845) {
                  if (ClassE.G[0] <= 12288) {
                     this.d(true);
                     this.i(10, 1);
                     this.b(226, 0);
                  } else {
                     ClassE.y.a(var17, 4, 226);
                  }

                  var10000 = true;
                  break label642;
               }

               if (this.D() || var17 != null && (var17.v & 4202496) != 0) {
                  if (ClassE.z.p != 0) {
                     break label518;
                  }

                  if (var17 == null || (var17.v & 4202496) == 0 || super.p != 0 || Math.abs(var17.h - super.h >> 8) >= 2) {
                     this.b(178, 257);
                     var10000 = true;
                     break label642;
                  }
               }

               this.d(true);
               this.i(10, 1);
               this.b(226, 0);
            }

            var10000 = false;
         }

         if (!var10000) {
            int var18;
            if (((var18 = this.b()) == 0 || var18 == 2 || var18 == 3 || var18 == 4 || var18 == 10 || var18 == 11) && (var1 || var2 || var3)) {
               super.s[8] = var1 ? 2304 : (var2 ? 128 : 512);
               if (this.a(true) && var18 == 0) {
                  this.I();
               }

               if (v(8)) {
                  if ((var18 == 2 || var18 == 3 || var18 == 4) && this.x() != 0) {
                     this.b(6, 14);
                  } else {
                     this.b(15, 142);
                  }

                  if (var18 == 0 || var18 == 10 || var18 == 11) {
                     super.s[9] = 1;
                  }

                  return;
               }

               if (var18 != 2 && var18 != 3 && var18 != 4) {
                  this.b(15, 142);
                  return;
               }
            }

            switch (var18) {
               case 2:
                  boolean var21;
                  if (!(var21 = this.a(true) && (!this.D() || (ClassE.f(super.P, super.Q) & 512) == 0))) {
                     if (this.D()) {
                        boolean var22;
                        var21 = (var22 = super.q != 2) && super.U == 0;
                     } else {
                        var21 = super.t == 0 && !this.b(true);
                     }
                  }

                  if (var21) {
                     this.b(0, 0);
                  }
               case 6:
               default:
                  break;
               case 7:
                  ClassF.a(1, -1, false);
                  if (!ClassF.a(super.s[8], true)) {
                     if (super.s[9] == 1) {
                        this.D(4076);
                        super.s[9] = 0;
                     }

                     this.b(6, 14);
                  }
                  break;
               case 9:
                  this.b(0, 0);
               case 0:
               case 10:
               case 11:
                  if (this.D() && this.S()) {
                     this.b(this.y(10), 256);
                  } else if (!this.D() && var18 == 10) {
                     if (this.a(false)) {
                        this.b(0, 0);
                     }

                     if (this.b(false)) {
                        this.b(2, 17);
                        break;
                     }
                  }

                  if (this.b(true)) {
                     this.b(2, 0);
                     if (this.D()) {
                        super.U = 896;
                     } else {
                        this.a(896, true, true, this.aj);
                     }
                  }

                  if (this.a(true)) {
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

                     this.b(0, 0);
                  }
                  break;
               case 15:
                  if (!ClassF.a(super.s[8], true)) {
                     int var19 = this.c();
                     int var20 = super.u;
                     this.b(0, -1);
                     this.p();
                     super.u = -256;
                     this.v();
                     this.b(15, 128);
                     this.b(var19);
                     this.p();
                     super.u = var20;
                     if (super.H[1][0] == 0) {
                        this.b(0, 0);
                        if (this.D() && super.q == 2) {
                           super.q = 0;
                        }
                     }
                  } else if (this.s() && v(8)) {
                     this.b(7, 14);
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
                     this.b(9, 14);
                  }
                  break;
               case 174:
                  if (this.b() == 174 && this.s()) {
                     this.b(0, 0);
                  }
                  break;
               case 178:
                  ClassE.z.s[4] = 0;
                  if (!ClassF.a(16416, true)) {
                     int var23;
                     if ((var23 = this.ab()) == -1) {
                        this.b(197, 128);
                     } else {
                        this.b(190 + ClassE.t(var23), 128);
                     }
                  } else if (this.s()) {
                     this.b(179, 0);
                  }
                  break;
               case 179:
                  ClassE.z.s[4]++;
                  if (!ClassF.a(16416, true)) {
                     int var24;
                     if ((var24 = this.ab()) == -1) {
                        this.b(198, 128);
                     } else {
                        this.b(190 + ClassE.t(var24), 128);
                     }
                  }
                  break;
               case 182:
                  if (this.s()) {
                     this.b(0, 0);
                  }
                  break;
               case 190:
               case 191:
               case 192:
               case 193:
               case 194:
               case 195:
               case 196:
                  if (ClassF.a(16416, false) && ClassE.z.p == 1 && super.s[15] >= 5) {
                     this.b(201, 128);
                     super.s[26] = 0;
                     super.s[15] = super.s[15] - 5;
                     ClassE.z.p = 0;
                  } else if (this.s() && ClassE.z.p == 0) {
                     this.b(0, 0);
                  }
                  break;
               case 197:
               case 198:
                  super.s[26]++;
                  if (ClassF.a(16416, false) && super.s[26] <= 8 && super.s[15] >= 5) {
                     this.b(201, 128);
                     super.s[26] = 0;
                     super.s[15] = super.s[15] - 5;
                     ClassE.z.p = 0;
                  }

                  if (this.s()) {
                     this.b(0, 0);
                  }
                  break;
               case 199:
                  if (ClassF.a(16416, false)) {
                     this.b(201, 142);
                     super.s[26] = 0;
                     super.s[15] = super.s[15] - 5;
                  }

                  if (this.s()) {
                     this.b(0, 0);
                  }
                  break;
               case 201:
               case 202:
                  if (ClassF.a(16416, false) && super.s[15] >= 5) {
                     super.s[26] = 1;
                  }

                  if (this.s()) {
                     if (super.s[26] == 1) {
                        this.b(202, 14);
                        super.s[26] = 0;
                        super.s[15] = super.s[15] - 5;
                     } else {
                        this.b(203, 142);
                     }
                  }
                  break;
               case 203:
                  if (this.s()) {
                     this.b(0, 0);
                  }
                  break;
               case 240:
                  if (this.b(true)) {
                     this.b(239, 0);
                     super.U = 896;
                  }

                  if (this.a(true)) {
                     this.I();
                  }

                  if (!this.Q() || ClassF.a(2944, true)) {
                     this.i(16, 0);
                     this.b(9, 32);
                  }
            }

            if (ClassF.d(this) >= 0) {
               if (Math.abs(this.x()) < 3360) {
                  int var25 = this.x() * 90 / 100;
                  this.a(this.D() ? Math.abs(var25) : var25, (super.c & 1) == 0);
               }

               this.aa();
            } else {
               super.s[20] = 20000;
            }
         }
      }
   }

   public final void I() {
      super.c ^= 1;
      super.T = !super.T;
      this.p();
      if (this.D()) {
         this.H();
         if (super.q == 2) {
            int var1 = this.y(this.b());
            this.a(var1);
            this.p();
            super.q = 0;
            super.T = !super.T;
         }
      }
   }

   private void W() {
      if ((ClassE.r(super.P) & 8192) != 0) {
         this.b(6, 14);
         this.c(super.t < 0);
      } else {
         this.V();
      }
   }

   public final boolean J() {
      int var1 = super.g / 4096;
      int var2 = (super.h + 512) / 4096;
      if (this.D()) {
         if (ClassE.a(super.R, super.S, super.P, super.Q, super.T, false)) {
            super.U = ClassE.a(super.P, super.Q, super.U, super.T);
            if (super.U < 0) {
               super.U = -super.U;
            }

            super.Q = (short)ClassE.G[0];
            if ((super.p & -2147483648) == 0) {
               if ((ClassE.r(super.P) & 15) == 1 && (ClassE.f(super.P, super.Q) & 4096) == 0) {
                  this.i(2, super.q);
               } else {
                  this.i(1, super.q);
               }
            }

            this.H();
            super.R = ClassE.G[1];
            super.S = ClassE.G[2];
            super.g = super.R;
            super.h = super.S;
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

      switch (super.p) {
         case 1:
         case 2:
            if (super.P >= 0 && !ClassE.b(super.R, super.S, super.P, super.Q)) {
               int var3 = super.q;
               this.i(16, 0);
               super.s[4] = 0;
               super.P = -1;
               ClassE.W = -1;
               if (super.u > 0 && var3 != 2) {
                  if (super.t < 0) {
                     super.c |= 1;
                  } else {
                     super.c &= -2;
                  }
               }

               if (ClassE.n(ClassF.e(var1, var2))) {
                  this.i(0, 0);
                  super.h = (var2 << 12) - 256;
                  super.u = 0;
               }

               return false;
            }
         default:
            return true;
      }
   }

   public final boolean K() {
      if (super.p == 7) {
         return true;
      } else {
         boolean var1 = this.u();
         if (super.p == 0) {
            byte[] var2;
            if ((var2 = super.H[2])[0] == 0) {
               if (ClassF.n(ClassF.B) && x(this.b()) == 182) {
                  return false;
               }

               this.i(16, 0);
               int var4;
               if ((var4 = x(this.b())) != 6 && var4 != 7) {
                  this.b(9, 0);
               }

               return true;
            }

            short var5 = 256;
            if (super.l == 196608 && super.p == 0 && super.u == 0) {
               var5 = 1024;
            }

            super.h = ((super.h + super.r[3] + var5 >> 8) / 16 << 8 << 4) - 256 - super.r[3];
            if (v(2) && (this.b() == 2 || this.b() == 0)) {
               byte[] var7;
               int var9 = (var7 = super.H[2])[0] & 15;
               if (this.b(false)) {
                  var9 = 0;
               }

               if (var9 >= 2) {
                  boolean var10000;
                  label61: {
                     byte var12;
                     int var13;
                     if ((var13 = (var12 = var7[0]) & 15) >= 2) {
                        byte var14;
                        byte var15;
                        if ((super.c & 1) == 0) {
                           var14 = var7[var13];
                           var15 = var7[var13 - 1];
                        } else {
                           var14 = var7[1];
                           var15 = var7[2];
                        }

                        if (ClassE.o(var14) && ClassE.n(var15)) {
                           if (super.l == 196608) {
                              this.b(10, 0);
                           }

                           var10000 = true;
                           break label61;
                        }
                     }

                     var10000 = false;
                  }

                  if (var10000) {
                     this.b(10, 0);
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
      ClassE.G[0] = super.c;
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
            ClassE.g(super.P, super.Q);
            boolean var3 = (ClassE.f(super.P, super.Q) & 32768) != 0;
            boolean var4 = (ClassE.f(super.P, super.Q) & 256) != 0;
            boolean var5 = (super.c & 1) == 0;
            int var6 = Math.abs(ClassE.L - ClassE.M) >> 8;
            int var7 = Math.abs(ClassE.N - ClassE.O) >> 8;
            int var8 = 2;
            int var9 = ClassE.e(super.P, super.Q);
            if (var4) {
               boolean var11 = (ClassE.f(super.P, super.Q) & 15) == 1;
               ClassE.g(super.P, super.Q);
               int var12 = ClassE.e(super.P, super.Q);
               boolean var13 = (super.c & 1) == 0;
               int var14 = Math.abs(ClassE.N - ClassE.O);
               int var15 = Math.min(ClassE.N, ClassE.O);
               int var16 = Math.max(ClassE.N, ClassE.O);
               boolean var17 = super.u >= 0;
               boolean var18 = this.P();
               int var19 = 0;
               switch (var12) {
                  case 1:
                  case 3:
                     if (var11) {
                        if (var17) {
                           if (!var13) {
                              if (var18) {
                                 var19 = 154 + Math.abs(super.h - var15) * 6 / var14;
                              } else {
                                 var19 = 128 + Math.abs(super.h - var15) * 6 / var14;
                              }
                           } else if (var18) {
                              var19 = 148 + Math.abs(super.h - var15) * 5 / var14;
                           } else {
                              var19 = 122 + Math.abs(super.h - var15) * 5 / var14;
                           }
                        } else if (!var13) {
                           if (var18) {
                              var19 = 135 + Math.abs(super.h - var16) * 6 / var14;
                           } else {
                              var19 = 109 + Math.abs(super.h - var16) * 6 / var14;
                           }
                        } else if (var18) {
                           var19 = 141 + Math.abs(super.h - var16) * 5 / var14;
                        } else {
                           var19 = 115 + Math.abs(super.h - var16) * 5 / var14;
                        }
                     } else if (!var13) {
                        if (var18) {
                           var19 = 83 + Math.abs(super.h - var16) * 6 / var14;
                        } else {
                           var19 = 96 + Math.abs(super.h - var16) * 6 / var14;
                        }
                     } else if (var18) {
                        var19 = 89 + Math.abs(super.h - var15) * 5 / var14;
                     } else {
                        var19 = 102 + Math.abs(super.h - var15) * 5 / var14;
                     }
                     break;
                  case 2:
                  case 4:
                     if (var11) {
                        if (var17) {
                           if (var13) {
                              if (var18) {
                                 var19 = 154 + Math.abs(super.h - var15) * 6 / var14;
                              } else {
                                 var19 = 128 + Math.abs(super.h - var15) * 6 / var14;
                              }
                           } else if (var18) {
                              var19 = 148 + Math.abs(super.h - var15) * 5 / var14;
                           } else {
                              var19 = 122 + Math.abs(super.h - var15) * 5 / var14;
                           }
                        } else if (var13) {
                           if (var18) {
                              var19 = 135 + Math.abs(super.h - var16) * 6 / var14;
                           } else {
                              var19 = 109 + Math.abs(super.h - var16) * 6 / var14;
                           }
                        } else if (var18) {
                           var19 = 141 + Math.abs(super.h - var16) * 5 / var14;
                        } else {
                           var19 = 115 + Math.abs(super.h - var16) * 5 / var14;
                        }
                     } else if (var13) {
                        if (var18) {
                           var19 = 83 + Math.abs(super.h - var16) * 6 / var14;
                        } else {
                           var19 = 96 + Math.abs(super.h - var16) * 6 / var14;
                        }
                     } else if (var18) {
                        var19 = 89 + Math.abs(super.h - var15) * 5 / var14;
                     } else {
                        var19 = 102 + Math.abs(super.h - var15) * 5 / var14;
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
                  return var9 != 2 && var9 != 4 ? 10 : 11;
               } else {
                  return var9 != 2 && var9 != 4 ? 11 : 10;
               }
            }
         }
      } else {
         return var1;
      }
   }

   public final boolean L() {
      if (super.u == 0 && super.t == 0) {
         return false;
      } else if (super.p == 16 && super.u < 0 && this.b() != 6 && Math.abs(super.t) < 896) {
         return false;
      } else {
         int var1 = -1;
         int var2 = -1;
         boolean var3 = (super.c & 1) == 0;
         int var4 = super.g;
         int var5 = super.h;
         int var6 = ClassE.W;

         for (int var7 = 0; var7 < ClassE.K; var7++) {
            int var8;
            if (((var8 = ClassE.r(var7)) & 16384) != 16384 && ClassE.a(var4, var5, ClassE.J[var7][2], ClassE.J[var7][3], ClassE.J[var7][4], ClassE.J[var7][5])) {
               boolean var9 = (ClassE.r(var7) & 2048) != 0;
               if ((ClassE.r(var7) & 4096) == 0 || Math.abs(super.t / 3) >= Math.abs(super.u) && Math.abs(super.t) >= 3449) {
                  boolean var11 = (var8 & 15) == 1;

                  for (int var12 = 0; var12 < ClassE.J[var7][1]; var12++) {
                     int var13;
                     if (((var13 = ClassE.f(var7, var12)) & 32768) == 0) {
                        if (var9) {
                           ClassE.g(var7, var12);
                           if (super.u > 0
                              && ClassE.a(
                                 super.g,
                                 super.h + super.r[1],
                                 super.g,
                                 super.h + super.r[3],
                                 ClassE.L < ClassE.M ? ClassE.L : ClassE.M,
                                 ClassE.N < ClassE.O ? ClassE.N : ClassE.O,
                                 ClassE.L > ClassE.M ? ClassE.L : ClassE.M,
                                 ClassE.N > ClassE.O ? ClassE.N : ClassE.O
                              )) {
                              ClassE.G[0] = super.g;
                              ClassE.G[1] = ClassE.N;
                              var1 = var7;
                              var2 = var12;
                              break;
                           }
                        } else {
                           if ((var13 & 256) != 0) {
                              switch (ClassE.e(var7, var12)) {
                                 case 1:
                                 case 3:
                                    int var16 = Math.abs(super.g - ClassE.L) > Math.abs(super.g - ClassE.M) ? ClassE.L : ClassE.M;
                                    if (var3 && super.g > var16) {
                                       continue;
                                    }
                                    break;
                                 case 2:
                                 case 4:
                                    if (!var3) {
                                       int var15 = Math.abs(super.g - ClassE.L) > Math.abs(super.g - ClassE.M) ? ClassE.L : ClassE.M;
                                       if (super.g < var15) {
                                          continue;
                                       }
                                    }
                              }

                              if (Math.abs(super.t / 3) < Math.abs(super.u) || Math.abs(super.t) < 3017) {
                                 continue;
                              }
                           }

                           if ((!var11 || (var13 & 4096) != 0 || var6 < 0 || (ClassE.f(var7, var12) & 15) == var6 || ac >> 16 != var7)
                              && (ac < 0 || ac != (var7 << 16 | var12))
                              && ClassE.b(var4, var5, var7, var12, super.t, super.u)) {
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
            int var17 = super.p;
            ClassE.W = -1;
            super.P = (short)var1;
            super.Q = (short)var2;
            super.g = ClassE.G[0];
            super.h = ClassE.G[1];
            super.T = (super.c & 1) == 0;
            this.a(super.P, super.Q, super.t, super.u, (super.c & 1) == 0);
            super.U = ClassE.G[0];
            this.H();
            ClassE.g(var1, 0);
            if (ClassE.L > ClassE.M) {
               super.T = !super.T;
            }

            boolean var18 = ClassE.L > ClassE.M;
            ClassE.g(var1, var2);
            if (var18 != ClassE.L > ClassE.M) {
               super.T = !super.T;
            }

            boolean var19 = false;
            if ((ClassE.r(super.P) & 8192) != 0) {
               super.T = this.h(super.P, super.Q);
               var19 = true;
            }

            if (this.R()) {
               this.b(2, 0);
            }

            if ((super.p & -2147483648) == 0) {
               if ((ClassE.r(super.P) & 15) == 1 && (ClassE.f(super.P, super.Q) & 4096) == 0) {
                  this.i(2, 0);
               } else {
                  this.i(1, 0);
               }

               if (var17 == 16 && !this.R() && !var19) {
                  this.X();
               }
            }

            super.R = super.g;
            super.S = super.h;
            super.u = 0;
            if (this.P()) {
               if (super.U < 1344) {
                  super.U = 1344;
               }

               this.b(69, 14);
            } else if (this.Q()) {
               this.b(240, 0);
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

      if (x(this.b()) == 6) {
         return false;
      } else {
         if (var1 >= 4928) {
            this.b(4, 14);
         } else if (var1 >= 1792) {
            this.b(3, 14);
         } else if (var1 >= 448) {
            this.b(2, 14);
         } else {
            if (!var2) {
               return false;
            }

            this.b(0, 0);
         }

         return true;
      }
   }

   private void X() {
      int var1 = this.x();
      this.b(x(this.b()), 0);
      ClassE.W = -1;
      this.p();
      if (this.b(true) && this.b() != 182 && this.b() != 181) {
         this.b(2, 14);
         if (Math.abs(var1) < 448) {
            this.a(448, true);
            var1 = 448;
         }

         this.b(var1, false);
      } else if (!v(2) || this.b() != 9 && this.b() != 8) {
         if (this.b() != 8 && this.b() != 3 && this.b() != 4 && this.b() != 2 && this.b() != 69 && this.b() != 10 && this.b() != 11 || !this.b(var1, false)) {
            if (this.b() != 9 && this.b() != 8 && this.b() != 6) {
               if (this.b() == 181) {
                  this.b(182, 128);
                  ClassF.a(3, 3, 7);
               } else {
                  if (this.b() == 9) {
                     this.b(0, 0);
                  }

                  if (this.b() == 173) {
                     this.b(174, 128);
                  }
               }
            } else if (v(1)) {
               this.b(174, 128);
            } else {
               this.b(0, 128);
            }
         }
      } else {
         this.b(4, 14);
         this.b(var1, true);
      }
   }

   private void D(int var1) {
      if (v(2)) {
         if (var1 > this.aj) {
            this.aj = var1;
         }

         super.s[15]--;
         if (super.s[15] <= 0 && var1 == 7168) {
            ClassF.S = false;
            super.s[15] = 0;
         } else {
            int var2 = this.D() ? super.U : super.t;
            if (ClassF.Q == 0 && !ClassF.S) {
               ClassF.R = 0;
               ClassF.Q = super.g;
               ClassF.S = true;
            }

            if (Math.abs(var2) < var1) {
               if ((super.c & 1) == 0) {
                  var2 = var1;
               } else {
                  var2 = -var1;
               }
            }

            if (this.D()) {
               super.U = Math.abs(var2);
            } else {
               super.t = var2;
            }

            if (ClassF.a(16416, false)) {
               ClassE.a(1073741824, 3, 0, super.g >> 8, super.h >> 8, 30, super.c);
               ClassF.a(1, -1, false);
            }
         }
      }
   }

   public final void z(int var1) {
      if (super.p != 0 && !this.D()) {
         int var2 = this.b();
         super.h -= 4096;
         this.i(16, 0);
         this.b(9, 0);
         super.u = 16384;

         while (super.p == 16 && super.u > 0) {
            this.w();
            this.q();
         }

         this.b(var2, 0);
      }
   }

   final void M() {
      super.s[10] = 1;
   }

   final void N() {
      super.s[10] = 0;
   }

   static void A(int var0) {
      ClassE.y.g = ClassF.X[var0].g;
      ClassE.y.h = ClassF.X[var0].h;
   }

   final void a(ClassE var1, int var2) {
      if (!ClassF.s(4)) {
         if (super.F != null && super.F.l == 45) {
            super.F.b(2, 0);
            super.F.p = 8;
            O();
            ClassE.y.F = null;
         }

         if (super.s[25] > 0 && var1.l == 65542) {
            var1.a(ClassE.y, 0);
         } else if (super.p != 20) {
            if (var2 == 5) {
               this.Z();
            } else if (super.s[17] <= 0) {
               super.s[17] = 25;
               if (!this.d(super.g, super.h, 0)) {
                  super.s[18] = 1;
                  super.s[17] = 0;
                  if (this.z()) {
                     return;
                  }
               }

               super.s[22] = super.s[22] - (super.s[22] - 2000 >> 2);
               if (Math.abs(this.x()) < 2688) {
                  this.a(2688, false);
               } else {
                  this.a(2688, true);
               }

               this.b(79, 142);
               super.u = -2688;
               this.i(19, 0);
            }
         }
      }
   }

   final boolean z() {
      if (super.s[18] != 0) {
         this.b(80, 128);
         ClassF.a(1, -1, false);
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
      ClassF.P = 1;
      this.b(80, 128);
      this.i(20, 0);
      super.F = null;
      ClassF.a(1, -1, false);
   }

   public final boolean d(int var1, int var2, int var3) {
      if (super.s[24] == 1 && var3 <= 0) {
         super.s[24] = 0;
         return true;
      } else if (super.s[13] == 0 && var3 <= 0) {
         return false;
      } else {
         if (super.s[13] > 0 && ClassE.Z != 1) {
            ClassF.a(1, -1, false);
            ClassE.Z = 0;
         }

         int var4;
         if (var3 <= 0) {
            var4 = super.s[13];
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

         byte var6 = 0;

         for (int var7 = 0; var7 < var5; var7++) {
            short[] var8;
            (var8 = new short[3])[0] = 0;
            var8[1] = 8;
            var8[2] = 10;
            int var9 = 10 * ClassD.c((var6 << 8) / 360);
            int var10 = 10 * ClassD.b((var6 << 8) / 360);
            int var11;
            if (var3 <= 0) {
               var11 = var2 - 5120;
            } else {
               var11 = var2;
            }

            af = 1;
            ClassE var12 = ClassE.a(65543, 6, var1 >> 8, var11 >> 8, var8);
            if (var3 != 0) {
               var12.o = 29998;
            } else {
               var12.o = 29999;
            }

            ag = super.s[13];
            var12.s[2] = 1;
            var12.I = 123;
            var12.c |= 1073741824;
            var12.t = var9;
            if (var5 == 1) {
               var12.u = -var10;
            } else {
               var12.u = var10;
            }

            var12.m();
            var6 += 120;
         }

         if (var3 <= 0) {
            super.s[13] = 0;
         }

         return true;
      }
   }

   final void r() {
      if ((super.c & 8388608) == 0) {
         if (super.s[25] > 0) {
            super.d.i(1);
         } else {
            super.d.i(0);
         }

         if (super.s[17] % 2 == 0) {
            super.r();
            if (v(2) && ClassF.S && ClassF.a(16416, true)) {
               ClassG var1 = ClassE.y;
               ClassF.E[3].a(ClassD.a_, 0, ClassF.l % var1.d.a(0), (var1.g >> 8) - ClassF.s, (var1.h >> 8) - ClassF.t, var1.c, 0, 0);
            }
         }
      }
   }

   public final void a(ClassE var1, int var2, int var3) {
      switch (var2) {
         case 1:
            ClassE.y.X();
            super.F = var1;
            if (var1.l == 47) {
               super.h = var1.r[1] - 256;
            } else {
               super.h = var1.h + var1.r[1] - 256;
            }

            if (super.p == 19) {
               this.b(0, 0);
            }

            this.i(3, 0);
            super.u = 0;
            return;
         case 4:
            this.i(11, var3);
            this.b(233, 0);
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
      if (!ClassF.Y) {
         super.s[20] = super.s[20] - (ClassD.e << 1) / 3;
         if (super.s[20] < 0) {
            super.s[20] = 0;
            ClassF.a(1, -1, false);
            this.b(80, 128);
            this.i(20, 0);
            super.F = null;
         }
      }
   }

   private int ab() {
      al = this.a(true, false);
      int var1 = (super.c & 1) == 0 ? 0 : ClassD.i;
      if (al != null) {
         if (ClassE.c(super.g - al.g, super.h - al.h) <= 12288) {
            return -1;
         }

         var1 = ClassD.a(al.g - super.g, super.h - al.h);
      }

      int var10001 = ClassE.z.s[4];
      boolean var4 = false;
      int var5 = var10001;
      if (var5 > 6) {
         var5 = 6;
      }

      ClassE.z.b(0 + ClassE.t(var1), 0);
      int var7 = 14336 + var5 * 768;
      ClassE.z.c &= -2;
      ClassE.z.c = ClassE.z.c | super.c & 1;
      ClassE.z.t = var7 * ClassD.c(var1) >> 8;
      ClassE.z.u = -var7 * ClassD.b(var1) >> 8;
      ClassE.z.s[3] = var1;
      ClassE.z.g = super.g;
      ClassE.z.h = super.h + super.r[3];
      ClassE.z.p = 1;
      ClassE.z.c &= -8388609;
      ClassE.z.c |= 33554432;
      ClassE.z.p();
      return var1;
   }

   private ClassE a(boolean var1, boolean var2) {
      ClassE var3 = null;
      int var4 = 32768;
      ClassE.G[0] = 32768;
      boolean var5 = false;
      boolean var6 = (super.c & 1) == 0;
      if (!var1) {
         var6 = !var6;
      }

      for (int var7 = 0; var7 < ClassF.N; var7++) {
         ClassE var8;
         if (((var8 = ClassF.M[var7]).v & 262144) != 0
            && (var2 ? var8.h - super.h >= 512 : var8.h - super.h <= 512)
            && (var6 ? var8.g >= super.g : var8.g <= super.g)) {
            int var9 = ClassE.c(super.g - var8.g, super.h - var8.h);
            int var10 = -9999;
            if (ClassF.y != null) {
               if (var6) {
                  var10 = ClassE.c(super.g - ClassF.y.r[2], 0);
               } else {
                  var10 = ClassE.c(super.g - ClassF.y.r[0], 0);
               }
            }

            if (var9 <= 32768 && (var10 == -9999 || var9 <= var10) && (var3 == null || var3 != null && var9 < var4)) {
               var4 = var9;
               var3 = var8;
               ClassE.G[0] = var9;
            }
         }
      }

      return var3;
   }

   private void d(boolean var1) {
      if (super.F != null && !super.F.a(this, false)) {
         super.F = null;
         this.i(16, 0);
      } else if (var1) {
         an = 0;
         ao = false;
      } else {
         if (ClassF.a(16416, false)) {
            ao = ClassF.l - an < 6;
            an = ClassF.l;
         } else {
            if (ClassF.a(false)) {
               an = 0;
            }

            ao = false;
         }

         boolean var2 = false;
         boolean var3 = ao || ClassF.l - an < 3;
         switch (this.b()) {
            case 226:
               this.a(512, true);
               super.s[27] = 2;
               if (this.s()) {
                  if (var3) {
                     this.b(227, 0);
                  } else {
                     var2 = true;
                  }
               }
               break;
            case 227:
               this.a(512, true);
               super.s[27] = 2;
               if (this.s()) {
                  if (var3) {
                     if (this.a(true, false) != null && ClassD.f() % 2 == 0) {
                        this.b(229, 0);
                     } else {
                        this.b(228, 0);
                     }
                  } else {
                     var2 = true;
                  }
               }
               break;
            case 228:
            case 229:
               this.a(512, true);
               super.s[27] = 5;
               if (this.s()) {
                  var2 = true;
               }
               break;
            case 230:
               if (this.s()) {
                  this.ah = 0;
                  this.ai = 0;
                  if (var3) {
                     this.b(231, 0);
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
                     this.b(232, 0);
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
            this.b(0, 0);
         }
      }
   }
}
