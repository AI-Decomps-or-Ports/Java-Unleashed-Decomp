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
                  int var10 = super.s[14];
                  if (ClassF.o(ClassF.B)) {
                     ClassF.t(0);
                  } else {
                     ClassF.t(1);
                  }

                  ClassE.y.s[14] = --var10;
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
                     int var15;
                     if ((var15 = this.b()) == 180) {
                        super.u = super.t = 0;
                        if (this.s()) {
                           this.b(181, 0);
                        }
                     } else if (var15 == 181) {
                        this.b(182, 128);
                        ClassF.a(3, 3, 7);
                     } else if (var15 == 173) {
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
                           int var14 = 1792 * ClassD.c(super.s[23]) >> 8;
                           super.t = Math.max(Math.abs(var14), 512);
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
                  int var18 = ClassF.a(1028, false);
                  int var31 = ClassF.a(2, false);
                  boolean var38 = ClassF.a(8, false);
                  if (super.F != null) {
                     super.F.b(this);
                  }

                  if (var18 || var31 || var38) {
                     this.i(16, 1537);
                     super.s[4] = 0;
                     super.u -= 5600;
                     if (var31) {
                        super.t -= 672;
                        super.c |= 1;
                     }

                     if (var38) {
                        super.t += 672;
                        super.c &= -2;
                     }

                     super.s[5] = var18 ? 1028 : (var31 ? 2 : 8);
                     var18 = ClassE.y.d.a(81);
                     int var44 = super.F.s[6] / 2275;
                     var31 = var18 / 2 - 1;
                     if (Math.abs(var44) >= var31) {
                        super.c &= -2;
                        super.t = 1792;
                        super.u = -5600;
                        if (var44 < 0) {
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
                           int var12 = am.g;
                           if (super.t > 0) {
                              var12 += am.r[0];
                           } else {
                              var12 += am.r[2];
                           }

                           if (this.b(var12, am.h, 5120)) {
                              super.g = var12;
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
                  int var2 = this.b();
                  if (super.F != null && !super.F.a(this, true)) {
                     super.F = null;
                  }

                  if (var2 == 180) {
                     super.u = super.t = 0;
                     if (this.s()) {
                        this.b(181, 0);
                        super.u = 4032;
                     }
                  } else {
                     int var3;
                     if ((var3 = ClassF.d(this)) >= 0 && (super.q & 32768) == 0) {
                        ClassE.a(1073741824, 0, 165, super.g >> 8, ClassF.V[var3][1] >> 8, 30, 0);
                     }

                     if (var3 >= 0) {
                        super.q |= 32768;
                        this.aa();
                     } else {
                        super.q &= -32769;
                        super.s[20] = 20000;
                     }

                     ClassE var4;
                     if ((super.q & 1024) != 0
                        && v(2)
                        && ClassF.a(16416, false)
                        && this.b() == 6
                        && (var4 = this.a(true, true)) != null
                        && ClassE.c(super.g - var4.g, super.h - var4.h) <= 32768) {
                        super.s[28] = var4.g;
                        super.s[29] = var4.h;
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
                              ClassG var27 = this;
                              ClassE var7 = null;
                              int var5 = 12288;
                              ClassE.G[0] = 12288;
                              int var16 = 0;
                              boolean var6 = (super.c & 1) == 0;

                              for (int var8 = 0; var8 < ClassF.N; var8++) {
                                 ClassE var9;
                                 if (((var9 = ClassF.M[var8]).v & 8192) != 0
                                    && (var6 ? var9.g >= var27.g : var9.g <= var27.g)
                                    && (var16 = ClassE.c(var27.g - var9.g, var27.h - var9.h)) <= 12288
                                    && (var7 == null || var7 != null && var16 < var5)) {
                                    var5 = var16;
                                    var7 = var9;
                                    ClassE.G[0] = var16;
                                 }
                              }

                              if (var7 != null) {
                                 ClassE.y.b(248, 128);
                                 ClassE.y.i(5, 0);
                                 ClassE.y.h = var7.h + 7936;
                                 am = var7;
                                 var10000 = true;
                                 break label993;
                              }
                           }

                           var10000 = false;
                        }

                        if (!var10000) {
                           if (var2 != 180 && var2 != 181 && ClassF.a(16416, true) && v(1) && super.s[15] >= 20) {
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
                                    short var28 = 280;
                                    if ((super.q & 32768) != 0) {
                                       var28 = 196;
                                    }

                                    super.u -= var28;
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

                              int var29;
                              int var37;
                              if (this.s() && (var37 = x(var29 = this.b())) != var29) {
                                 var29--;
                                 switch (var37) {
                                    case 2:
                                       if (var29 < 17) {
                                          var29 = 2;
                                       }
                                       break;
                                    case 3:
                                       if (var29 < 26) {
                                          var29 = 3;
                                       }
                                       break;
                                    case 4:
                                       if (var29 < 35) {
                                          var29 = 4;
                                       }
                                    case 5:
                                    default:
                                       break;
                                    case 6:
                                       if (var29 < 44) {
                                          var29 = 6;
                                       }
                                 }

                                 this.b(var29, 14);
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
                        boolean var35 = this.B(super.U);
                        if (this.E()) {
                           var35 = true;
                        }

                        if (var35) {
                           boolean var41 = (ClassE.f(super.P, super.Q) & 32768) != 0;
                           boolean var23 = false;
                           boolean var46 = false;
                           var35 = (super.c & 1) == 0;
                           boolean var48 = super.s[0] > 0;
                           var23 = this.b(true);
                           var46 = this.a(true);
                           if (var23) {
                              var23 = super.s[0] == 0 ? true : (var35 ? var48 : !var48);
                              if (var41) {
                                 var23 = !var23;
                              }

                              var46 = !var23;
                           } else if (var46 && super.q != 2) {
                              if (super.s[0] == 0) {
                                 var23 = false;
                              } else if (var35) {
                                 var23 = !var48;
                              } else {
                                 var23 = var48;
                              }

                              if (var41) {
                                 var23 = !var23;
                              }

                              var46 = !var23;
                           }

                           if ((var23 || var46) && !var41) {
                              ClassE.g(super.P, super.Q);
                              if (ClassE.L != ClassE.M) {
                                 var41 = ClassE.L > ClassE.M;
                                 ClassE.g(super.P, 0);
                                 if (var41 != ClassE.L > ClassE.M || ClassE.L > ClassE.M) {
                                    var41 = var23;
                                    var23 = var46;
                                    var46 = var41;
                                 }
                              }
                           }

                           if (!C(this.b()) && v(1) && ClassF.a(16416, true)) {
                              this.U();
                           }

                           if (var23) {
                              if ((ClassE.f(super.P, super.Q) & 2048) != 0 && !this.E()) {
                                 super.U += 448;
                              } else if ((ClassE.f(super.P, super.Q) & 512) != 0) {
                                 super.U += 290;
                              } else {
                                 super.U += 336;
                              }
                           } else if (this.D() && (ClassE.f(super.P, super.Q) & 512) == 0) {
                              if (this.b() != 13 && this.b() != 12 && this.b() != 199 && this.b() != 200) {
                                 if (var46) {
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
                              int var25 = super.V;
                              if (super.u >= 0 && var25 > 0 && super.q != 2) {
                                 var25 *= 6;
                              }

                              super.U += var25;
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
                              boolean var26 = true;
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

                                 var26 = false;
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

                              if (var26) {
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
                        short var20 = 512;
                        short var33 = 1024;
                        short var39 = 1280;
                        if ((super.q & 32768) != 0) {
                           var20 = 409;
                           var33 = 819;
                           var39 = 1024;
                        }

                        if ((super.q & 1) != 0) {
                           super.u += var33;
                        } else if ((super.q & 2) != 0) {
                           super.u += var39;
                        } else {
                           if ((super.q & 16) != 0) {
                              super.u += var20;
                              break label770;
                           }

                           super.u += var20;
                        }
                     }

                     if ((super.q & 192) != 192) {
                        int var34 = x(this.b());
                        int var40 = 1792;
                        if (var34 == 4) {
                           var40 = 2139062143;
                        }

                        short var21 = (super.c & 1) == 0 && ClassF.a(8776, true);
                        boolean var45 = (super.c & 1) != 0 && ClassF.a(4242, true);
                        if (((super.q & 64) == 0 || super.u > 0) && ((super.q & 128) == 0 || super.u < 0) && var34 != 181) {
                           if (var21 || var45) {
                              var21 = 768;
                              if ((super.q & 16384) != 0 && super.u < 0) {
                                 var21 = 128;
                              }

                              this.a(var21, true, false, 1792);
                           } else if (this.a(true)) {
                              this.a(768, false, false, var40);
                           } else if ((super.q & 516) == 0) {
                              this.a(128, false, true, var40);
                           }
                        }

                        if (super.u >= 4608) {
                           super.u = 4608;
                        }
                     }
                  }
            }

            ClassG var1 = ClassE.y;
            if (ClassE.y.s[19] == 1) {
               if (var1.g < ClassF.z[0] + 4096) {
                  var1.g = ClassF.z[0] + 4096;
               } else if (var1.g > ClassF.z[2] - 4096) {
                  var1.g = ClassF.z[2] - 4096;
               }

               if (var1.r[1] < ClassF.z[1]) {
                  var1.h = var1.h + (ClassF.z[1] - var1.r[1]);
               } else if (var1.r[3] > ClassF.z[3]) {
                  var1.h = var1.h - (var1.r[3] - ClassF.z[3]);
               }
            }

            if (ClassF.y != null && ClassF.y.p == 1) {
               ClassF.y.a(var1);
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
         int var1 = Math.abs(ClassE.N - ClassE.O) >> 8;
         int var3;
         return (var3 = ClassD.a(ClassD.a(var2, var1))) > 40 && var3 < 50;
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

      boolean var3 = super.T;
      int var2 = var1;
      var1 = super.Q;
      short var6 = super.P;
      ClassE.g(super.P, var1);
      int var10;
      if (ClassE.N == ClassE.O) {
         var10 = 0;
      } else if (ClassE.L == ClassE.M) {
         if (ClassE.N < ClassE.O ^ var3) {
            var2 = -var1;
         }

         var10 = var2;
      } else {
         int var4 = Math.abs(ClassE.L - ClassE.M);
         int var5 = Math.abs(ClassE.N - ClassE.O);
         var4 = ClassE.c(var4, var5);
         var2 = var1 * (var5 >> 8) / (var4 >> 8);
         switch (ClassE.e(var6, var1)) {
            case 1:
            case 3:
               if (ClassE.L < ClassE.M ^ var3) {
                  var2 = -var2;
               }

               var10 = var2;
               break;
            case 2:
            case 4:
               if (ClassE.L > ClassE.M ^ var3) {
                  var2 = -var2;
               }

               var10 = var2;
               break;
            default:
               var10 = var2;
         }
      }

      super.V = var10;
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
      int var1 = ClassF.a(2304, true);
      int var2 = ClassF.a(128, true);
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
            short var7 = this.D();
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
                  short var19 = super.P;
                  var7 = super.Q;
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
                     ClassE.c(3584, var19, var7);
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

               boolean var6 = (super.c & 1) == 0;
               super.s[5] = var8 ? 1028 : (var9 ? 2 : 8);
               if (var6 && var9 || !var6 && var10) {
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

               ClassE var21 = this.a(true, false);
               if (!this.D() && var21 != null && var21.l == 65542 && ClassE.G[0] <= 21845) {
                  if (ClassE.G[0] <= 12288) {
                     this.d(true);
                     this.i(10, 1);
                     this.b(226, 0);
                  } else {
                     ClassE.y.a(var21, 4, 226);
                  }

                  var10000 = true;
                  break label642;
               }

               if (this.D() || var21 != null && (var21.v & 4202496) != 0) {
                  if (ClassE.z.p != 0) {
                     break label518;
                  }

                  if (var21 == null || (var21.v & 4202496) == 0 || super.p != 0 || Math.abs(var21.h - super.h >> 8) >= 2) {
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
            if (((var4 = this.b()) == 0 || var4 == 2 || var4 == 3 || var4 == 4 || var4 == 10 || var4 == 11) && (var1 || var2 || var3)) {
               super.s[8] = var1 ? 2304 : (var2 ? 128 : 512);
               if (this.a(true) && var4 == 0) {
                  this.I();
               }

               if (v(8)) {
                  if ((var4 == 2 || var4 == 3 || var4 == 4) && this.x() != 0) {
                     this.b(6, 14);
                  } else {
                     this.b(15, 142);
                  }

                  if (var4 == 0 || var4 == 10 || var4 == 11) {
                     super.s[9] = 1;
                  }

                  return;
               }

               if (var4 != 2 && var4 != 3 && var4 != 4) {
                  this.b(15, 142);
                  return;
               }
            }

            switch (var4) {
               case 2:
                  boolean var12;
                  if (!(var12 = this.a(true) && (!this.D() || (ClassE.f(super.P, super.Q) & 512) == 0))) {
                     if (this.D()) {
                        var12 = (var12 = super.q != 2) && super.U == 0;
                     } else {
                        var12 = super.t == 0 && !this.b(true);
                     }
                  }

                  if (var12) {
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
                  } else if (!this.D() && var4 == 10) {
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
                     if (var4 == 200) {
                        this.I();
                     }

                     this.b(0, 0);
                  }
                  break;
               case 15:
                  if (!ClassF.a(super.s[8], true)) {
                     var1 = this.c();
                     var2 = super.u;
                     this.b(0, -1);
                     this.p();
                     super.u = -256;
                     this.v();
                     this.b(15, 128);
                     this.b(var1);
                     this.p();
                     super.u = var2;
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
                     if ((var2 = this.ab()) == -1) {
                        this.b(197, 128);
                     } else {
                        this.b(190 + ClassE.t(var2), 128);
                     }
                  } else if (this.s()) {
                     this.b(179, 0);
                  }
                  break;
               case 179:
                  ClassE.z.s[4]++;
                  if (!ClassF.a(16416, true)) {
                     if ((var2 = this.ab()) == -1) {
                        this.b(198, 128);
                     } else {
                        this.b(190 + ClassE.t(var2), 128);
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
                  var1 = this.x() * 90 / 100;
                  this.a(this.D() ? Math.abs(var1) : var1, (super.c & 1) == 0);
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
         boolean var2 = this.u();
         if (super.p == 0) {
            byte[] var1;
            if ((var1 = super.H[2])[0] == 0) {
               if (ClassF.n(ClassF.B) && x(this.b()) == 182) {
                  return false;
               }

               this.i(16, 0);
               int var8;
               if ((var8 = x(this.b())) != 6 && var8 != 7) {
                  this.b(9, 0);
               }

               return true;
            }

            short var6 = 256;
            if (super.l == 196608 && super.p == 0 && super.u == 0) {
               var6 = 1024;
            }

            super.h = ((super.h + super.r[3] + var6 >> 8) / 16 << 8 << 4) - 256 - super.r[3];
            if (v(2) && (this.b() == 2 || this.b() == 0)) {
               int var3 = (var1 = super.H[2])[0] & 15;
               if (this.b(false)) {
                  var3 = 0;
               }

               if (var3 >= 2) {
                  boolean var10000;
                  label61: {
                     byte var5;
                     if ((var5 = (var5 = var1[0]) & 15) >= 2) {
                        byte var4;
                        byte var9;
                        if ((super.c & 1) == 0) {
                           var4 = var1[var5];
                           var9 = var1[var5 - 1];
                        } else {
                           var4 = var1[1];
                           var9 = var1[2];
                        }

                        if (ClassE.o(var4) && ClassE.n(var9)) {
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
                     return var2;
                  }
               }

               boolean var11 = false;
            }
         }

         return var2;
      }
   }

   public final int y(int var1) {
      ClassE.G[0] = super.c;
      if (super.P >= 0 && super.Q >= 0) {
         if ((var1 = x(var1)) != 2
            && var1 != 3
            && var1 != 4
            && var1 != 6
            && var1 != 69
            && var1 != 10
            && var1 != 11
            && var1 != 82
            && var1 != 95
            && var1 != 108
            && var1 != 134
            && var1 != 121
            && var1 != 147) {
            return var1;
         } else {
            ClassE.g(super.P, super.Q);
            int var2 = (ClassE.f(super.P, super.Q) & 32768) != 0;
            boolean var3 = (ClassE.f(super.P, super.Q) & 256) != 0;
            int var4 = (super.c & 1) == 0;
            int var5 = Math.abs(ClassE.L - ClassE.M) >> 8;
            int var6 = Math.abs(ClassE.N - ClassE.O) >> 8;
            int var7 = 2;
            int var8 = ClassE.e(super.P, super.Q);
            if (var3) {
               boolean var11 = (ClassE.f(super.P, super.Q) & 15) == 1;
               ClassE.g(super.P, super.Q);
               var2 = ClassE.e(super.P, super.Q);
               var3 = (super.c & 1) == 0;
               var4 = Math.abs(ClassE.N - ClassE.O);
               var5 = Math.min(ClassE.N, ClassE.O);
               var6 = Math.max(ClassE.N, ClassE.O);
               boolean var17 = super.u >= 0;
               boolean var18 = this.P();
               int var9 = 0;
               switch (var2) {
                  case 1:
                  case 3:
                     if (var11) {
                        if (var17) {
                           if (!var3) {
                              if (var18) {
                                 var9 = 154 + Math.abs(super.h - var5) * 6 / var4;
                              } else {
                                 var9 = 128 + Math.abs(super.h - var5) * 6 / var4;
                              }
                           } else if (var18) {
                              var9 = 148 + Math.abs(super.h - var5) * 5 / var4;
                           } else {
                              var9 = 122 + Math.abs(super.h - var5) * 5 / var4;
                           }
                        } else if (!var3) {
                           if (var18) {
                              var9 = 135 + Math.abs(super.h - var6) * 6 / var4;
                           } else {
                              var9 = 109 + Math.abs(super.h - var6) * 6 / var4;
                           }
                        } else if (var18) {
                           var9 = 141 + Math.abs(super.h - var6) * 5 / var4;
                        } else {
                           var9 = 115 + Math.abs(super.h - var6) * 5 / var4;
                        }
                     } else if (!var3) {
                        if (var18) {
                           var9 = 83 + Math.abs(super.h - var6) * 6 / var4;
                        } else {
                           var9 = 96 + Math.abs(super.h - var6) * 6 / var4;
                        }
                     } else if (var18) {
                        var9 = 89 + Math.abs(super.h - var5) * 5 / var4;
                     } else {
                        var9 = 102 + Math.abs(super.h - var5) * 5 / var4;
                     }
                     break;
                  case 2:
                  case 4:
                     if (var11) {
                        if (var17) {
                           if (var3) {
                              if (var18) {
                                 var9 = 154 + Math.abs(super.h - var5) * 6 / var4;
                              } else {
                                 var9 = 128 + Math.abs(super.h - var5) * 6 / var4;
                              }
                           } else if (var18) {
                              var9 = 148 + Math.abs(super.h - var5) * 5 / var4;
                           } else {
                              var9 = 122 + Math.abs(super.h - var5) * 5 / var4;
                           }
                        } else if (var3) {
                           if (var18) {
                              var9 = 135 + Math.abs(super.h - var6) * 6 / var4;
                           } else {
                              var9 = 109 + Math.abs(super.h - var6) * 6 / var4;
                           }
                        } else if (var18) {
                           var9 = 141 + Math.abs(super.h - var6) * 5 / var4;
                        } else {
                           var9 = 115 + Math.abs(super.h - var6) * 5 / var4;
                        }
                     } else if (var3) {
                        if (var18) {
                           var9 = 83 + Math.abs(super.h - var6) * 6 / var4;
                        } else {
                           var9 = 96 + Math.abs(super.h - var6) * 6 / var4;
                        }
                     } else if (var18) {
                        var9 = 89 + Math.abs(super.h - var5) * 5 / var4;
                     } else {
                        var9 = 102 + Math.abs(super.h - var5) * 5 / var4;
                     }
               }

               return var9;
            } else {
               if (var5 == 0) {
                  var7 = 2;
                  if (var2) {
                     var7 = 7;
                  }
               } else {
                  if (var6 <= var5) {
                     var7 = 0;
                  } else if (var6 <= var5 << 1) {
                     var7 = 1;
                  }

                  if (var7 < 0) {
                     var7 = 1 / 0;
                  }

                  switch (var8) {
                     case 1:
                     case 3:
                        if (var2) {
                           var7 += 5;
                        }

                        var7 = 9 - var7;
                        break;
                     case 2:
                     case 4:
                        if (var2) {
                           var7 += 5;
                        }
                  }
               }

               if (var1 != 10 && var1 != 11) {
                  if (var7 != 0 && var7 != 9) {
                     if (!var4) {
                        var7 = 9 - var7;
                     }

                     switch (var1) {
                        case 2:
                           return var7 + 17 - 1;
                        case 3:
                           return var7 + 26 - 1;
                        case 4:
                        case 6:
                           return var7 + 35 - 1;
                        case 69:
                           return var7 + 70 - 1;
                        default:
                           return var1;
                     }
                  } else {
                     return var1;
                  }
               } else if (var4) {
                  return var8 != 2 && var8 != 4 ? 10 : 11;
               } else {
                  return var8 != 2 && var8 != 4 ? 11 : 10;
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
         int var3 = -1;
         int var4 = -1;
         boolean var7 = (super.c & 1) == 0;
         int var9 = super.g;
         int var10 = super.h;
         int var8 = ClassE.W;

         for (int var1 = 0; var1 < ClassE.K; var1++) {
            int var5;
            if (((var5 = ClassE.r(var1)) & 16384) != 16384 && ClassE.a(var9, var10, ClassE.J[var1][2], ClassE.J[var1][3], ClassE.J[var1][4], ClassE.J[var1][5])
               )
             {
               boolean var6 = (ClassE.r(var1) & 2048) != 0;
               if ((ClassE.r(var1) & 4096) == 0 || Math.abs(super.t / 3) >= Math.abs(super.u) && Math.abs(super.t) >= 3449) {
                  boolean var13 = (var5 & 15) == 1;

                  for (int var2 = 0; var2 < ClassE.J[var1][1]; var2++) {
                     int var11;
                     if (((var11 = ClassE.f(var1, var2)) & 32768) == 0) {
                        if (var6) {
                           ClassE.g(var1, var2);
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
                              var3 = var1;
                              var4 = var2;
                              break;
                           }
                        } else {
                           if ((var11 & 256) != 0) {
                              switch (ClassE.e(var1, var2)) {
                                 case 1:
                                 case 3:
                                    int var15 = Math.abs(super.g - ClassE.L) > Math.abs(super.g - ClassE.M) ? ClassE.L : ClassE.M;
                                    if (var7 && super.g > var15) {
                                       continue;
                                    }
                                    break;
                                 case 2:
                                 case 4:
                                    if (!var7) {
                                       int var12 = Math.abs(super.g - ClassE.L) > Math.abs(super.g - ClassE.M) ? ClassE.L : ClassE.M;
                                       if (super.g < var12) {
                                          continue;
                                       }
                                    }
                              }

                              if (Math.abs(super.t / 3) < Math.abs(super.u) || Math.abs(super.t) < 3017) {
                                 continue;
                              }
                           }

                           if ((!var13 || (var11 & 4096) != 0 || var8 < 0 || (ClassE.f(var1, var2) & 15) == var8 || ac >> 16 != var1)
                              && (ac < 0 || ac != (var1 << 16 | var2))
                              && ClassE.b(var9, var10, var1, var2, super.t, super.u)) {
                              var3 = var1;
                              var4 = var2;
                              break;
                           }
                        }
                     }
                  }

                  if (var3 >= 0) {
                     break;
                  }
               }
            }
         }

         if (var3 >= 0) {
            int var14 = super.p;
            ClassE.W = -1;
            super.P = (short)var3;
            super.Q = (short)var4;
            super.g = ClassE.G[0];
            super.h = ClassE.G[1];
            super.T = (super.c & 1) == 0;
            this.a(super.P, super.Q, super.t, super.u, (super.c & 1) == 0);
            super.U = ClassE.G[0];
            this.H();
            ClassE.g(var3, 0);
            if (ClassE.L > ClassE.M) {
               super.T = !super.T;
            }

            boolean var16 = ClassE.L > ClassE.M;
            ClassE.g(var3, var4);
            if (var16 != ClassE.L > ClassE.M) {
               super.T = !super.T;
            }

            var16 = false;
            if ((ClassE.r(super.P) & 8192) != 0) {
               super.T = this.h(super.P, super.Q);
               var16 = true;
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

               if (var14 == 16 && !this.R() && !var16) {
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
         var1 = this.b();
         super.h -= 4096;
         this.i(16, 0);
         this.b(9, 0);
         super.u = 16384;

         while (super.p == 16 && super.u > 0) {
            this.w();
            this.q();
         }

         this.b(var1, 0);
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

         byte var11 = 0;

         for (int var6 = 0; var6 < var5; var6++) {
            short[] var7;
            (var7 = new short[3])[0] = 0;
            var7[1] = 8;
            var7[2] = 10;
            int var8 = 10 * ClassD.c((var11 << 8) / 360);
            int var9 = 10 * ClassD.b((var11 << 8) / 360);
            int var10;
            if (var3 <= 0) {
               var10 = var2 - 5120;
            } else {
               var10 = var2;
            }

            af = 1;
            ClassE var12 = ClassE.a(65543, 6, var1 >> 8, var10 >> 8, var7);
            if (var3 != 0) {
               var12.o = 29998;
            } else {
               var12.o = 29999;
            }

            ag = super.s[13];
            var12.s[2] = 1;
            var12.I = 123;
            var12.c |= 1073741824;
            var12.t = var8;
            if (var5 == 1) {
               var12.u = -var9;
            } else {
               var12.u = var9;
            }

            var12.m();
            var11 += 120;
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
               this = ClassE.y;
               ClassF.E[3].a(ClassD.a_, 0, ClassF.l % super.d.a(0), (super.g >> 8) - ClassF.s, (super.h >> 8) - ClassF.t, super.c, 0, 0);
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
      int var2 = var10001;
      if (var2 > 6) {
         var2 = 6;
      }

      ClassE.z.b(0 + ClassE.t(var1), 0);
      var2 = 14336 + var2 * 768;
      ClassE.z.c &= -2;
      ClassE.z.c = ClassE.z.c | super.c & 1;
      ClassE.z.t = var2 * ClassD.c(var1) >> 8;
      ClassE.z.u = -var2 * ClassD.b(var1) >> 8;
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
      int var5 = 0;
      boolean var6 = (super.c & 1) == 0;
      if (!var1) {
         var6 = !var6;
      }

      for (int var9 = 0; var9 < ClassF.N; var9++) {
         ClassE var7;
         if (((var7 = ClassF.M[var9]).v & 262144) != 0
            && (var2 ? var7.h - super.h >= 512 : var7.h - super.h <= 512)
            && (var6 ? var7.g >= super.g : var7.g <= super.g)) {
            var5 = ClassE.c(super.g - var7.g, super.h - var7.h);
            int var8 = -9999;
            if (ClassF.y != null) {
               if (var6) {
                  var8 = ClassE.c(super.g - ClassF.y.r[2], 0);
               } else {
                  var8 = ClassE.c(super.g - ClassF.y.r[0], 0);
               }
            }

            if (var5 <= 32768 && (var8 == -9999 || var5 <= var8) && (var3 == null || var3 != null && var5 < var4)) {
               var4 = var5;
               var3 = var7;
               ClassE.G[0] = var5;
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

         var1 = false;
         boolean var2 = ao || ClassF.l - an < 3;
         switch (this.b()) {
            case 226:
               this.a(512, true);
               super.s[27] = 2;
               if (this.s()) {
                  if (var2) {
                     this.b(227, 0);
                  } else {
                     var1 = true;
                  }
               }
               break;
            case 227:
               this.a(512, true);
               super.s[27] = 2;
               if (this.s()) {
                  if (var2) {
                     if (this.a(true, false) != null && ClassD.f() % 2 == 0) {
                        this.b(229, 0);
                     } else {
                        this.b(228, 0);
                     }
                  } else {
                     var1 = true;
                  }
               }
               break;
            case 228:
            case 229:
               this.a(512, true);
               super.s[27] = 5;
               if (this.s()) {
                  var1 = true;
               }
               break;
            case 230:
               if (this.s()) {
                  this.ah = 0;
                  this.ai = 0;
                  if (var2) {
                     this.b(231, 0);
                  } else {
                     var1 = true;
                  }
               }
               break;
            case 231:
               if (this.s()) {
                  this.ah = 0;
                  this.ai = 0;
                  if (var2) {
                     this.b(232, 0);
                  } else {
                     var1 = true;
                  }
               }
               break;
            case 232:
               if (this.s()) {
                  this.ah = 0;
                  this.ai = 0;
                  var1 = true;
               }
         }

         if (var1) {
            an = 0;
            ao = false;
         }

         if (var1) {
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
