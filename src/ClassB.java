import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class ClassB {
   private static byte[] d = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
   private static byte[] e = new byte[]{73, 72, 68, 82};
   private static byte[] f = new byte[]{80, 76, 84, 69};
   private static byte[] g = new byte[]{116, 82, 78, 83};
   private static byte[] h = new byte[]{73, 68, 65, 84};
   private static byte[] i = new byte[]{8, 3, 0, 0, 0};
   private static byte[] j = new byte[]{0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126};
   private static byte[] k = new byte[]{120, -100, 1};
   private static int[] l = new int[256];
   private int m = -1;
   private static short[][] n;
   private static int[] o;
   private static int[] p;
   private static ClassB[][] q;
   private static int r;
   private static int s;
   private byte[] t = null;
   private short[][] u;
   private short v;
   private int w;
   private int x;
   private int y;
   private int z;
   private int A;
   private boolean B = false;
   private boolean C = false;
   private int[] D = new int[4];
   private static short[] E;
   private static int F = -1;
   private static int G = -1;
   private int H;
   private static int I = -1;
   private static int J = -1;
   private static int K = 0;
   private static int[] L;
   private int M;
   private short[] N;
   private short[] O;
   private short[] P;
   private short[] Q;
   private short[] R;
   private short[] S;
   private byte[] T;
   private short[] U;
   private byte[] V;
   private short[] W;
   private short[] X;
   private byte[] Y;
   private byte[] Z;
   private byte[] aa;
   private byte[] ab;
   private byte[] ac;
   private byte[] ad;
   short[] a;
   private byte[] ae;
   private byte[] af;
   byte[] b;
   byte[] c;
   private byte[] ag;
   private short[][] ah;
   private int ai;
   private byte[] aj;
   private int[] ak;
   private int al;
   private int[][] am;
   private int an;
   private int ao;
   private int ap;
   private boolean aq;
   private short ar;
   private int as;
   private int at;
   private Image[][] au;
   private static int[] av = new int[]{0, 2, 1, 3, 5, 7, 4, 6};
   private byte[] aw;
   private int[] ax;
   private static int ay;
   private static int az;
   private static int aA;
   private static int aB;
   private static int[] aC = new int[4];

   final void a(byte[] var1, int var2) {
      Object var3 = null;
      boolean var4 = true;
      int var5 = 16777215;
      int var6 = 0;
      byte[] var7 = var1;
      ClassB var8 = this;
      if (var1 != null) {
         try {
            System.gc();
            var6++;
            int var10002 = ++var6;
            var6++;
            var8.al = (var7[var10002] & 255) + ((var7[var6++] & 255) << 8) + ((var7[var6++] & 255) << 16) + ((var7[var6++] & 255) << 24);
            byte[] var9 = var7;
            ClassB var11 = var8;
            int var10 = var6 + 1;
            var8.M = (short)((var7[var6] & 255) + ((var7[var10++] & 255) << 8));
            if (var8.M > 0) {
               if ((var8.al & 34) != 0) {
                  var8.N = new short[var8.M];
                  var8.O = new short[var8.M];
               }

               var8.P = new short[var8.M];
               var8.Q = new short[var8.M];
               int var12 = 0;
               byte var13 = 0;
               short[][] var14 = null;
               var8.aw = new byte[var8.M];
               var8.ax = new int[var8.M];
               boolean var15 = false;
               boolean var16 = false;
               boolean var17 = false;
               boolean var18 = false;
               boolean var19 = false;

               for (int var20 = 0; var20 < var11.M; var20++) {
                  boolean var21 = false;
                  boolean var22 = false;
                  if ((var9[var10] & 255) == 0) {
                     var10++;
                     var11.aw[var20] = 0;
                     var15 = false;
                     var16 = true;
                     var17 = true;
                  } else if ((var9[var10] & 255) == 255) {
                     var10++;
                     var11.aw[var20] = 1;
                     var15 = true;
                     var16 = false;
                     var17 = true;
                  } else if ((var9[var10] & 255) == 254) {
                     var10++;
                     var11.aw[var20] = 2;
                     var15 = true;
                     var16 = false;
                     var17 = true;
                  } else if ((var9[var10] & 255) == 253) {
                     var10++;
                     var11.aw[var20] = 5;
                     var15 = false;
                     var16 = false;
                     var17 = true;
                  } else if ((var9[var10] & 255) == 252) {
                     var10++;
                     var11.aw[var20] = 3;
                     var15 = true;
                     var16 = false;
                     var17 = true;
                     var21 = true;
                  } else if ((var9[var10] & 255) == 251) {
                     var10++;
                     var11.aw[var20] = 4;
                     var15 = true;
                     var16 = false;
                     var17 = true;
                     var21 = true;
                  } else if ((var9[var10] & 255) == 250) {
                     var10++;
                     var11.aw[var20] = 6;
                     var15 = true;
                     var16 = false;
                     var17 = false;
                     var22 = true;
                  } else if ((var9[var10] & 255) == 249) {
                     var10++;
                     var11.aw[var20] = 7;
                     var15 = true;
                     var16 = false;
                     var17 = false;
                     var22 = true;
                  }

                  if (var15) {
                     var11.ax[var20] = (var9[var10++] & 255) + ((var9[var10++] & 255) << 8) + ((var9[var10++] & 255) << 16) + ((var9[var10++] & 255) << 24);
                  }

                  if (var16 && (var11.al & 32) != 0) {
                     var11.N[var20] = (short)((var9[var10++] & 255) + ((var9[var10++] & 255) << 8));
                     var11.O[var20] = (short)((var9[var10++] & 255) + ((var9[var10++] & 255) << 8));
                  }

                  if (var17) {
                     if ((var11.al & 16) == 0) {
                        var11.P[var20] = (short)(var9[var10++] & 255);
                        var11.Q[var20] = (short)(var9[var10++] & 255);
                     } else {
                        var11.P[var20] = (short)((var9[var10++] & 255) + ((var9[var10++] & 255) << 8));
                        var11.Q[var20] = (short)((var9[var10++] & 255) + ((var9[var10++] & 255) << 8));
                     }
                  }

                  if (var21) {
                     if (var14 == null) {
                        var14 = new short[var11.M][];
                     }

                     short[] var23;
                     (var23 = new short[2])[0] = (short)((var9[var10++] & 255) + ((var9[var10++] & 255) << 8));
                     var23[1] = (short)((var9[var10++] & 255) + ((var9[var10++] & 255) << 8));
                     var14[var20] = var23;
                     var12++;
                     var13 += 2;
                  }

                  if (var22) {
                     if (var14 == null) {
                        var14 = new short[var11.M][];
                     }

                     short[] var24;
                     (var24 = new short[4])[0] = (short)((var9[var10++] & 255) + ((var9[var10++] & 255) << 8));
                     var24[1] = (short)((var9[var10++] & 255) + ((var9[var10++] & 255) << 8));
                     var24[2] = (short)((var9[var10++] & 255) + ((var9[var10++] & 255) << 8));
                     var24[3] = (short)((var9[var10++] & 255) + ((var9[var10++] & 255) << 8));
                     var14[var20] = var24;
                     var12++;
                     var13 += 4;
                  }
               }

               if (var12 > 0) {
                  var11.R = new short[var13];
                  var11.S = new short[var12 << 1];
                  int var25 = 0;
                  short var26 = 0;

                  for (short var27 = 0; var27 < var11.M; var27++) {
                     byte var28;
                     if (var11.aw[var27] == 3 || var11.aw[var27] == 4) {
                        var28 = 2;
                     } else if (var11.aw[var27] != 6 && var11.aw[var27] != 7) {
                        var28 = -1;
                     } else {
                        var28 = 4;
                     }

                     if (var28 > 0) {
                        var11.S[var25 << 1] = var27;
                        var11.S[(var25 << 1) + 1] = var26;

                        for (int var29 = 0; var29 < var28; var29++) {
                           var11.R[var26] = var14[var27][var29];
                           var26++;
                        }

                        var14[var27] = null;
                        var25++;
                     }
                  }
               }
            }

            byte[] var31 = var7;
            ClassB var33 = var8;
            int var32 = var10 + 1;
            short var34;
            if ((var34 = (short)((var7[var10] & 255) + ((var7[var32++] & 255) << 8))) > 0) {
               var8.Y = new byte[var34];
               var8.Z = new byte[var34];
               var8.aa = new byte[var34];
               var8.ac = new byte[var34];
               if ((var8.al & 16384) != 0) {
                  var8.ab = new byte[var34];
               }

               for (int var35 = 0; var35 < var34; var35++) {
                  var33.Y[var35] = var31[var32++];
                  var33.Z[var35] = var31[var32++];
                  var33.aa[var35] = var31[var32++];
                  if ((var33.al & 16384) != 0) {
                     var33.ab[var35] = var31[var32++];
                  }

                  var33.ac[var35] = var31[var32++];
               }
            }

            byte[] var37 = var7;
            int var38 = var32;
            ClassB var39 = var8;
            if ((var8.al & 32768) != 0) {
               var38 = var32 + 1;
               short var40 = (short)((var7[var32] & 255) + ((var7[var38++] & 255) << 8));
               if ((var8.al & 1024) == 0) {
                  var8.V = new byte[var40 << 2];
                  System.arraycopy(var7, var38, var8.V, 0, var40 << 2);
                  var38 += var40 << 2;
               } else {
                  var8.W = new short[var40 << 2];
                  var38 = a(var7, var38, var8.W, 0, var40 << 2, false);
               }
            }

            short var41;
            if ((var41 = (short)((var7[var38++] & 255) + ((var7[var38++] & 255) << 8))) > 0) {
               var8.T = new byte[var41];
               var8.U = new short[var41];
               if ((var8.al & 32768) != 0) {
                  var8.X = new short[var41 + 1];
               }

               short var42 = 0;

               for (int var43 = 0; var43 < var41; var43++) {
                  var39.T[var43] = var37[var38++];
                  int var248 = ++var38;
                  var38++;
                  var39.U[var43] = (short)((var37[var248] & 255) + ((var37[var38++] & 255) << 8));
                  if ((var39.al & 32768) != 0 && (var39.al & 32768) != 0) {
                     var39.X[var43] = var42;
                     var42 = (short)(var42 + var37[var38++]);
                  }
               }

               if ((var39.al & 32768) != 0) {
                  var39.X[var39.X.length - 1] = var42;
               }

               if ((var39.al & 1024) == 0) {
                  var38 += var41 << 2;
               } else {
                  var38 += var41 << 3;
               }
            }

            byte[] var45 = var7;
            ClassB var47 = var8;
            int var46 = var38 + 1;
            short var48;
            if ((var48 = (short)((var7[var38] & 255) + ((var7[var46++] & 255) << 8))) > 0) {
               var8.ae = new byte[var48];
               var8.af = new byte[var48];
               var8.b = new byte[var48];
               var8.c = new byte[var48];
               var8.ag = new byte[var48];

               for (int var49 = 0; var49 < var48; var49++) {
                  var47.ae[var49] = var45[var46++];
                  var47.af[var49] = var45[var46++];
                  var47.b[var49] = var45[var46++];
                  var47.c[var49] = var45[var46++];
                  var47.ag[var49] = var45[var46++];
               }
            }

            byte[] var51 = var7;
            ClassB var53 = var8;
            int var52 = var46 + 1;
            short var54;
            if ((var54 = (short)((var7[var46] & 255) + ((var7[var52++] & 255) << 8))) > 0) {
               var8.ad = new byte[var54];
               var8.a = new short[var54];

               for (int var55 = 0; var55 < var54; var55++) {
                  var53.ad[var55] = var51[var52++];
                  int var255 = ++var52;
                  var52++;
                  var53.a[var55] = (short)((var51[var255] & 255) + ((var51[var52++] & 255) << 8));
               }
            }

            if (var8.M <= 0) {
               System.gc();
            } else {
               if ((var8.al & 16777216) != 0) {
                  boolean var57 = true;
                  byte[] var59 = var7;
                  ClassB var61 = var8;
                  if ((var8.al & 16777216) != 0 && var52 < var7.length) {
                     int var60 = var52 + 1;
                     short var62 = (short)((var7[var52] & 255) + ((var7[var60++] & 255) << 8));
                     var8.an = var7[var60++] & 255;
                     var8.ao = var7[var60++] & 255;
                     if (var8.ao == 0) {
                        var8.ao = 256;
                     }

                     if (var8.am == null) {
                        var8.am = new int[16][];
                     }

                     for (int var63 = 0; var63 < var61.an; var63++) {
                        var61.am[var63] = new int[var61.ao];
                        if (var62 == -30584) {
                           for (int var64 = 0; var64 < var61.ao; var64++) {
                              int var65;
                              if ((
                                    (
                                          var65 = (var59[var60++] & 255)
                                             + ((var59[var60++] & 255) << 8)
                                             + ((var59[var60++] & 255) << 16)
                                             + ((var59[var60++] & 255) << 24)
                                       )
                                       & 0xFF000000
                                 )
                                 != -16777216) {
                                 var61.aq = true;
                              }

                              var61.am[var63][var64] = var65;
                           }
                        } else if (var62 == 17476) {
                           for (int var66 = 0; var66 < var61.ao; var66++) {
                              short var67;
                              if (((var67 = (short)((var59[var60++] & 255) + ((var59[var60++] & 255) << 8))) & '\uf000') != 61440) {
                                 var61.aq = true;
                              }

                              var61.am[var63][var66] = (var67 & '\uf000') << 16
                                 | (var67 & '\uf000') << 12
                                 | (var67 & 3840) << 12
                                 | (var67 & 3840) << 8
                                 | (var67 & 240) << 8
                                 | (var67 & 240) << 4
                                 | (var67 & 15) << 4
                                 | var67 & 15;
                           }
                        } else if (var62 == 21781) {
                           for (int var68 = 0; var68 < var61.ao; var68++) {
                              short var69 = (short)((var59[var60++] & 255) + ((var59[var60++] & 255) << 8));
                              int var70 = -16777216;
                              if ((var69 & '耀') != 32768) {
                                 var70 = 0;
                                 var61.aq = true;
                              }

                              var61.am[var63][var68] = var70 | (var69 & 31744) << 9 | (var69 & 992) << 6 | (var69 & 31) << 3;
                           }
                        } else if (var62 == 25861) {
                           for (int var71 = 0; var71 < var61.ao; var71++) {
                              short var72 = (short)((var59[var60++] & 255) + ((var59[var60++] & 255) << 8));
                              int var73 = -16777216;
                              if (var72 == '\uf81f') {
                                 var73 = 0;
                                 var61.aq = true;
                              }

                              var61.am[var63][var71] = var73 | (var72 & '\uf800') << 8 | (var72 & 2016) << 5 | (var72 & 31) << 3;
                           }
                        }
                     }

                     var61.ar = (short)((var59[var60++] & 255) + ((var59[var60++] & 255) << 8));
                     if (var61.ar == 25840) {
                        int var74 = var61.ao - 1;
                        var61.as = 1;

                        for (var61.at = 0; var74 != 0; var61.at++) {
                           var74 >>= 1;
                           var61.as <<= 1;
                        }

                        var61.as--;
                     }

                     if (var61.M > 0) {
                        var61.ak = new int[var61.M];
                        int var75 = 0;
                        int var76 = var60;

                        for (int var77 = 0; var77 < var61.M; var77++) {
                           int var78;
                           if ((var61.al & 128) != 0) {
                              var78 = (var59[var60++] & 255) + ((var59[var60++] & 255) << 8) + ((var59[var60++] & 255) << 16) + ((var59[var60++] & 255) << 24);
                           } else {
                              var78 = (short)((var59[var60++] & 255) + ((var59[var60++] & 255) << 8));
                           }

                           var61.ak[var77] = var75;
                           var75 += var78;
                           var60 += var78;
                        }

                        var60 = var76;
                        var61.aj = new byte[var75];

                        for (int var79 = 0; var79 < var61.M; var79++) {
                           int var80;
                           if ((var61.al & 128) != 0) {
                              var80 = (var59[var60++] & 255) + ((var59[var60++] & 255) << 8) + ((var59[var60++] & 255) << 16) + ((var59[var60++] & 255) << 24);
                           } else {
                              var80 = (short)((var59[var60++] & 255) + ((var59[var60++] & 255) << 8));
                           }

                           System.arraycopy(var59, var60, var61.aj, var61.ak[var79], var80);
                           var60 += var80;
                        }
                     }
                  }
               }

               var8.ah = new short[16][];
               var8.ai = -1;
               System.gc();
            }
         } catch (Exception var83) {
         }
      }
   }

   final int a(int var1, int var2) {
      return this.af[this.a[var1] + var2] & 0xFF;
   }

   final int a(int var1) {
      return this.ad[var1] & 0xFF;
   }

   private int j(int var1) {
      return this.P[var1] & 65535;
   }

   private int k(int var1) {
      return this.Q[var1] & 65535;
   }

   final int b(int var1) {
      this.a(aC, var1, 0, 0, 0);
      return aC[2] - aC[0];
   }

   final int c(int var1) {
      this.a(aC, var1, 0, 0, 0);
      return aC[3] - aC[1];
   }

   private int d(int var1, int var2) {
      short var3 = this.U[var1];
      return this.Z[var3];
   }

   private int e(int var1, int var2) {
      int var3 = this.U[0] + var2;
      return this.aa[var3];
   }

   final int b(int var1, int var2) {
      int var3 = this.a[var1] + var2;
      return this.ae[var3] & 0xFF | (this.ag[var3] & 192) << 2;
   }

   final void a(int[] var1, int var2, int var3, int var4, int var5, int var6) {
      ay = Integer.MAX_VALUE;
      az = Integer.MAX_VALUE;
      aA = Integer.MIN_VALUE;
      aB = Integer.MIN_VALUE;
      K = 1;
      byte var8 = 0;
      byte var9 = 0;
      Object var12 = null;
      this.a(null, var2, var3, var9, var8, var6, 0, 0);
      K = 0;
      var1[0] = ay;
      var1[1] = az;
      var1[2] = aA;
      var1[3] = aB;
   }

   private void a(int[] var1, int var2, int var3, int var4, int var5) {
      ay = Integer.MAX_VALUE;
      az = Integer.MAX_VALUE;
      aA = Integer.MIN_VALUE;
      aB = Integer.MIN_VALUE;
      K = 1;
      this.a(null, var2, 0, 0, 0);
      K = 0;
      var1[0] = ay;
      var1[1] = az;
      var1[2] = aA;
      var1[3] = aB;
   }

   final int a() {
      return this.T == null ? 0 : this.T.length;
   }

   final int d(int var1) {
      return this.X != null ? this.X[var1 + 1] - this.X[var1] : 0;
   }

   final void a(int var1, int var2, int var3, int[] var4, int var5) {
      int var6 = this.a[var1] + var2;
      int var8 = this.ae[var6] & 255 | (this.ag[var6] & 192) << 2;
      int var9 = var5 ^ this.ag[var6] & 15;
      if (this.X != null && var4 != null) {
         short var14 = this.X[var8];
         short var15;
         int var16;
         if ((var16 = (var15 = this.X[var8 + 1]) - var14) > 0 && var3 < var16) {
            int var17 = var14 + var3 << 2;
            if (this.V != null) {
               var4[0] = this.V[var17];
               var4[1] = this.V[var17 + 1];
               var4[2] = this.V[var17 + 2] & 255;
               var4[3] = this.V[var17 + 3] & 255;
            }

            if ((var9 & 1) != 0) {
               var4[0] = -var4[0] - var4[2];
            }

            if ((var9 & 2) != 0) {
               var4[1] = -var4[1] - var4[3];
               return;
            }
         } else {
            var4[0] = 0;
            var4[1] = 0;
            var4[2] = 0;
            var4[3] = 0;
         }
      }
   }

   final void a(Graphics var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      int var9 = this.a[var2] + var3;
      int var11 = this.ae[var9] & 255 | (this.ag[var9] & 192) << 2;
      int var14;
      if ((var6 & 1) != 0) {
         var14 = 0 + this.b[var9];
      } else {
         var14 = 0 - this.b[var9];
      }

      int var19;
      if ((var6 & 2) != 0) {
         var19 = 0 + this.c[var9];
      } else {
         var19 = 0 - this.c[var9];
      }

      this.a(var1, var11, var4 - var14, var5 - var19, var6 ^ this.ag[var9] & 15, var14, var19);
   }

   final void a(Graphics var1, int var2, int var3, int var4, int var5) {
      this.a(var1, var2, var3, var4, var5, 0, 0);
   }

   private void a(Graphics var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      int var8 = this.T[var2] & 255;

      for (int var9 = 0; var9 < var8; var9++) {
         int var19 = this.U[var2] + var9;
         int var20 = this.ac[var19] & 255;
         int var21 = this.Y[var19] & 255;
         if ((this.al & 16384) != 0) {
            this.ap = this.ab[var19] & 255;
         }

         int var24;
         int var29;
         if ((var20 & 16) != 0) {
            if ((var5 & 1) != 0) {
               var24 = var3 - this.Z[var19];
            } else {
               var24 = var3 + this.Z[var19];
            }

            if ((var5 & 2) != 0) {
               var29 = var4 - this.aa[var19];
            } else {
               var29 = var4 + this.aa[var19];
            }
         } else {
            if ((var5 & 1) != 0) {
               var24 = var3 - (this.Z[var19] + this.j(var21));
            } else {
               var24 = var3 + this.Z[var19];
            }

            if ((var5 & 2) != 0) {
               var29 = var4 - (this.aa[var19] + this.k(var21));
            } else {
               var29 = var4 + this.aa[var19];
            }
         }

         if ((var20 & 16) != 0) {
            this.a(var1, var21, var24, var29, var5 ^ var20 & 15, var6, var7);
         } else {
            this.b(var1, var21, var24, var29, var5 ^ var20 & 15);
         }
      }
   }

   final void a(int var1, int var2, int var3, int var4) {
      if (this.au == null) {
         this.au = new Image[this.an][];
      }

      if (this.M != 0) {
         int var5 = this.M - 1;
         if ((this.al & 16777216) != 0) {
            if (this.au[var1] == null) {
               this.au[var1] = new Image[this.M];
            }

            int var6 = this.ap;
            this.ap = var1;
            System.gc();

            for (int var7 = 0; var7 <= var5; var7++) {
               if (this.aw[var7] == 0) {
                  int var8 = this.j(var7);
                  int var9 = this.k(var7);
                  int[] var10;
                  if (var8 > 0 && var9 > 0 && (var10 = this.m(var7)) != null) {
                     boolean var11 = false;
                     int var12 = var8 * var9;

                     for (int var13 = 0; var13 < var12; var13++) {
                        if ((var10[var13] & 0xFF000000) != -16777216) {
                           var11 = true;
                           break;
                        }
                     }

                     this.au[var1][var7] = Image.createRGBImage(var10, var8, var9, var11);
                  }
               }
            }

            System.gc();
            this.ap = var6;
         }

         System.gc();
      }
   }

   final void b() {
      this.aj = null;
      this.ak = null;
      System.gc();
   }

   private int l(int var1) {
      if (this.S != null) {
         for (byte var2 = 0; var2 < this.S.length; var2 += 2) {
            if (this.S[var2] == var1) {
               return this.S[var2 + 1];
            }
         }
      }

      return -1;
   }

   final void b(Graphics var1, int var2, int var3, int var4, int var5) {
      if (this.ai >= 0) {
         var2 = this.ah[this.ai][var2];
      }

      if (this.aw[var2] != 0 && var1 != null) {
         var1.setColor(this.ax[var2]);
         switch (this.aw[var2]) {
            case 1:
               var1.drawRect(var3, var4, this.j(var2), this.k(var2));
               return;
            case 2:
               var1.fillRect(var3, var4, this.j(var2), this.k(var2));
               return;
            case 3:
            case 4:
               int var6;
               if ((var6 = this.l(var2)) != -1) {
                  short var7 = this.R[var6];
                  short var8 = this.R[var6 + 1];
                  if (this.aw[var2] == 3) {
                     var1.drawArc(var3, var4, this.j(var2), this.k(var2), var7, var8);
                     return;
                  }

                  var1.fillArc(var3, var4, this.j(var2), this.k(var2), var7, var8);
                  return;
               }
            case 5:
            default:
               break;
            case 6:
            case 7:
               int var9;
               if ((var9 = this.l(var2)) != -1) {
                  short var10 = this.R[var9];
                  short var11 = this.R[var9 + 1];
                  short var12 = this.R[var9 + 2];
                  short var13 = this.R[var9 + 3];
                  if (this.aw[var2] == 6) {
                     var1.drawLine(var3, var4, var3 + var10, var4 + var11);
                     var1.drawLine(var3 + var10, var4 + var11, var3 + var12, var4 + var13);
                     var1.drawLine(var3, var4, var3 + var12, var4 + var13);
                     return;
                  }

                  var1.fillTriangle(var3, var4, var3 + var10, var4 + var11, var3 + var12, var4 + var13);
               }
         }
      } else {
         int var14 = this.j(var2);
         int var15 = this.k(var2);
         if (K == 1) {
            if (var3 < ay) {
               ay = var3;
            }

            if (var4 < az) {
               az = var4;
            }

            if (var3 + var14 > aA) {
               aA = var3 + var14;
            }

            if (var4 + var15 > aB) {
               aB = var4 + var15;
            }
         } else if (var14 > 0 && var15 > 0) {
            if (var1 != null) {
               int var16 = var1.getClipX();
               int var17 = var1.getClipY();
               int var18 = var1.getClipWidth();
               int var19 = var1.getClipHeight();
               if ((var5 & 4) != 0) {
                  int var20 = var14;
                  var14 = var15;
                  var15 = var20;
               }

               if (var3 + var14 < var16 || var4 + var15 < var17 || var3 >= var16 + var18 || var4 >= var17 + var19) {
                  return;
               }
            }

            Image var21 = null;
            if ((this.al & 16777216) != 0 && (this.al & 16777216) != 0) {
               if (this.au != null && this.au[this.ap] != null) {
                  var21 = this.au[this.ap][var2];
               }

               if (var21 == null) {
                  int[] var22;
                  if ((var22 = this.m(var2)) == null) {
                     return;
                  }

                  var21 = Image.createRGBImage(var22, var14, var15, this.aq);
               }

               int var23 = var21.getWidth();
               int var24 = var21.getHeight();
               if (this.m >= 0 && this.au[this.ap][var2] == null) {
                  int var28 = o[this.m];
                  short var29;
                  int var30 = (var29 = n[this.m][var28]) >> 10;
                  int var31 = var29 & 1023;
                  ClassB var32;
                  if (var29 >= 0 && (var32 = q[this.m][var28]) != null) {
                     var32.au[var30][var31] = null;
                  }

                  short var33 = (short)((var2 & 1023) + (this.ap << 10));
                  n[this.m][var28] = var33;
                  q[this.m][var28] = this;
                  o[this.m] = (o[this.m] + 1) % p[this.m];
                  this.au[this.ap][var2] = var21;
               }

               int var10006 = av[var5 & 7];
               boolean var34 = false;
               boolean var35 = false;
               if (var21 != null) {
                  if (av[var5 & 7] == 0) {
                     var1.drawImage(var21, var3, var4, 0);
                     return;
                  }

                  var1.drawRegion(var21, 0, 0, var23, var24, av[var5 & 7], var3, var4, 0);
               }
            }
         }
      }
   }

   public static void e(int var0) {
      n = new short[2][];
      q = new ClassB[2][];
      o = new int[2];
      p = new int[2];
   }

   public static void c(int var0, int var1) {
      p[var0] = var1;
      n[var0] = new short[var1];
      q[var0] = new ClassB[var1];

      for (int var2 = 0; var2 < n[var0].length; var2++) {
         n[var0][var2] = -1;
      }
   }

   public static void f(int var0) {
      n[1] = null;
      q[1] = null;
      o[1] = 0;
      p[1] = 0;
   }

   public final void g(int var1) {
      this.m = var1;
      if (this.au == null) {
         this.au = new Image[this.an][];

         for (int var2 = 0; var2 < this.an; var2++) {
            this.au[var2] = new Image[this.M];
         }
      }
   }

   private int[] m(int var1) {
      if (this.ak == null) {
         return null;
      } else if (this.aj == null) {
         return null;
      } else {
         this.a(this.aj, this.ak[var1], this.j(var1), this.k(var1));
         return L;
      }
   }

   private void a(byte[] var1, int var2, int var3, int var4) {
      int var5 = 0;
      int var6 = var3 * var4;
      if (L == null) {
         L = new int[3000];
      }

      Object var7 = null;
      if (this.am != null) {
         int[] var8 = this.am[this.ap];
         boolean var9 = false;
         if (this.ar != 25840) {
            if (this.ar == 10225) {
               while (var5 < var6) {
                  int var13;
                  if ((var13 = var1[var2++] & 255) > 127) {
                     int var14 = var1[var2++] & 255;
                     int var15 = var8[var14];
                     var13 -= 128;

                     while (var13-- > 0) {
                        L[var5++] = var15;
                     }
                  } else {
                     L[var5++] = var8[var13];
                  }
               }
            } else if (this.ar == 22258) {
               while (var5 < var6) {
                  int var16;
                  if ((var16 = var1[var2++] & 255) > 127) {
                     var16 -= 128;

                     while (var16-- > 0) {
                        L[var5++] = var8[var1[var2++] & 255];
                     }
                  } else {
                     int var17 = var8[var1[var2++] & 255];

                     while (var16-- > 0) {
                        L[var5++] = var17;
                     }
                  }
               }
            } else if (this.ar == 5632) {
               while (var5 < var6) {
                  byte var18 = var1[var2++];
                  L[var5++] = var8[var18 >> 4 & 15];
                  L[var5++] = var8[var18 & 15];
               }
            } else if (this.ar == 1024) {
               while (var5 < var6) {
                  byte var19 = var1[var2++];
                  L[var5++] = var8[var19 >> 6 & 3];
                  L[var5++] = var8[var19 >> 4 & 3];
                  L[var5++] = var8[var19 >> 2 & 3];
                  L[var5++] = var8[var19 & 3];
               }
            } else if (this.ar == 512) {
               while (var5 < var6) {
                  byte var20 = var1[var2++];
                  L[var5++] = var8[var20 >> 7 & 1];
                  L[var5++] = var8[var20 >> 6 & 1];
                  L[var5++] = var8[var20 >> 5 & 1];
                  L[var5++] = var8[var20 >> 4 & 1];
                  L[var5++] = var8[var20 >> 3 & 1];
                  L[var5++] = var8[var20 >> 2 & 1];
                  L[var5++] = var8[var20 >> 1 & 1];
                  L[var5++] = var8[var20 & 1];
               }
            } else if (this.ar == 22018) {
               while (var5 < var6) {
                  L[var5++] = var8[var1[var2++] & 255];
               }
            }
         } else {
            while (var5 < var6) {
               int var10 = var1[var2++] & 255;
               int var11 = var8[var10 & this.as];
               int var12 = var10 >> this.at;

               while (var12-- >= 0) {
                  L[var5++] = var11;
               }
            }
         }
      }
   }

   static int c() {
      return s;
   }

   final void a(short[] var1) {
      this.v = var1[0];
      this.u = new short[this.v][];
      int var2 = 1;

      for (int var3 = 0; var3 < this.v; var3++) {
         this.u[var3] = new short[2];
         this.u[var3][0] = var1[var2++];
         this.u[var3][1] = var1[var2++];
      }

      int var4 = var2;

      while (var4 < var1.length) {
         short var5 = var1[var4++];
         short var6;
         short[] var7;
         (var7 = new short[((var6 = var1[var4++]) << 1) + 2])[0] = this.u[var5][0];
         var7[1] = this.u[var5][1];

         for (int var8 = 0; var8 < var6; var8++) {
            var7[(var8 << 1) + 2] = var1[var4++];
            var7[(var8 << 1) + 3] = var1[var4++];
         }

         this.u[var5] = var7;
      }

      this.y = -this.e(0, 0);
      this.z = this.e(0, 1);
      this.w = this.e(0, 2) - this.e(0, 1);
      this.x = this.y + this.z;
      this.A = this.d(this.n(32), 0);
   }

   private int n(int var1) {
      int var2 = var1 % this.v;
      if (this.u[var2][0] == var1) {
         return this.u[var2][1];
      } else {
         byte var3 = 2;
         int var4 = this.u[var2].length;

         while (var3 < var4 && this.u[var2][var3] != var1) {
            var3 += 2;
         }

         return var3 >= var4 ? 1 : this.u[var2][var3 + 1];
      }
   }

   final int d() {
      return this.w;
   }

   final void h(int var1) {
      this.w = var1;
   }

   final int e() {
      return this.x;
   }

   final String a(String var1, int var2) {
      String var3 = "";
      short var4 = 0;
      int var5 = var2;
      String var6 = var1;
      ClassB var7 = this;
      if (E == null) {
         E = new short[100];
      }

      int var8 = var1.length();
      short var9 = 0;
      short var10 = 1;
      short var11 = 0;
      boolean var12 = false;
      short var13 = 0;
      boolean var14 = this.C;

      for (int var15 = 0; var15 < var8; var15++) {
         var6.charAt(var15);
         boolean var16 = false;
      }

      for (int var17 = 0; var17 < var8; var17++) {
         char var18;
         if ((var18 = var6.charAt(var17)) == ' ') {
            var9 = (short)(var9 + var7.A);
            var11 = (short)var17;
            var12 = true;
            var13 = 0;
            if (var9 > var5) {
               var12 = false;

               for (int var20 = var11; var20 >= 0 && var6.charAt(var20) == ' '; var9 = (short)(var9 - var7.A)) {
                  var20--;
               }

               while (var11 < var8 && var6.charAt(var11) == ' ') {
                  var11++;
               }

               var17 = --var11;
               short var22 = (short)(var10 + 1);
               E[var10] = (short)(var11 + 1);
               var10 = (short)(var22 + 1);
               E[var22] = (short)var9;
               var9 = 0;
            }
         } else if (var18 == '\\') {
            if (var6.charAt(++var17) == '^') {
               var14 = !var14;
            }
         } else if (var18 == '\n') {
            short var23 = (short)(var10 + 1);
            E[var10] = (short)var17;
            var10 = (short)(var23 + 1);
            E[var23] = var9;
            var9 = 0;
            var13 = 0;
         } else {
            int var24;
            if (var18 < ' ') {
               if (var18 == 1) {
                  var17++;
                  continue;
               }

               if (var18 != 2) {
                  continue;
               }

               var24 = var6.charAt(++var17);
            } else {
               var24 = var7.n((short)var18);
            }

            if (var24 > var7.a()) {
               var24 = 0;
            }

            int var26 = var7.d(var24, 0);
            if (var14) {
               var26++;
            }

            var13 = (short)(var13 + var26);
            if ((var9 = (short)(var9 + var26)) > var5 && var12) {
               var12 = false;

               for (int var27 = var11; var27 >= 0 && var6.charAt(var27) == ' '; var9 = (short)(var9 - var7.A)) {
                  var27--;
               }

               short var29 = (short)(var10 + 1);
               E[var10] = (short)(var11 + 1);
               var10 = (short)(var29 + 1);
               E[var29] = (short)(var9 - var13);
               var9 = 0;
               var17 = var11;
            }
         }
      }

      if (var9 != 0) {
         short var30 = (short)(var10 + 1);
         E[var10] = (short)var8;
         var10 = (short)(var30 + 1);
         E[var30] = var9;
      }

      E[0] = (short)(var10 / 2);
      short[] var31 = E;

      for (int var32 = 0; var32 < var31[0]; var32++) {
         if (var4 != 0 && var1.charAt(var4) != '\n') {
            var3 = var3 + "\n";
         }

         var3 = var3 + var1.substring(var4, var31[(var32 << 1) + 1]);
         var4 = var31[(var32 << 1) + 1];
      }

      return var3;
   }

   final void a(String var1) {
      this.a(var1, null);
   }

   private void a(String var1, char[] var2) {
      if (var1 != null || var2 != null) {
         r = 0;
         s = this.x;
         int var4 = 0;
         boolean var5 = var1 != null;
         int var6 = F >= 0 ? F : 0;
         int var7;
         if (var5) {
            var7 = G >= 0 ? G : var1.length();
         } else {
            var7 = G >= 0 ? G : var2.length;
         }

         boolean var8 = this.C;

         for (int var9 = var6; var9 < var7; var9++) {
            char var10;
            if ((var10 = var5 ? var1.charAt(var9) : var2[var9]) == '\\') {
               var9++;
               if ((var5 ? var1.charAt(var9) : var2[var9]) == '^') {
                  var8 = !var8;
               }
            } else {
               int var10000;
               if (var10 > ' ') {
                  var10000 = this.n(var10);
               } else {
                  if (var10 == ' ') {
                     var4 += this.A;
                     continue;
                  }

                  if (var10 == '\n') {
                     if (var4 > r) {
                        r = var4;
                     }

                     var4 = 0;
                     s = s + this.w + this.x;
                     continue;
                  }

                  if (var10 == 1) {
                     var9++;
                     continue;
                  }

                  if (var10 != 2) {
                     continue;
                  }

                  var9++;
                  var10000 = var5 ? var1.charAt(var9) : var2[var9];
               }

               int var14 = var10000;
               var4 += this.d(var14, 0);
               if (var8) {
                  var4++;
               }
            }
         }

         if (var4 > r) {
            r = var4;
         }

         if (r > 0) {
            r = r;
         }
      }
   }

   final void a(Graphics var1, String var2, int var3, int var4, int var5) {
      this.a(var1, var2, var3, var4, var5, true);
   }

   private void a(Graphics var1, String var2, int var3, int var4, int var5, boolean var6) {
      int var10 = var3;
      Object var11 = null;
      String var12 = var2;
      Graphics var13 = var1;
      ClassB var14 = this;
      if (var2 != null) {
         int var15 = var4 + this.y;
         boolean var16 = var2 != null;
         this.a(var2, null);
         if ((var5 & 43) != 0) {
            if ((var5 & 8) != 0) {
               var10 = var3 - r;
            } else if ((var5 & 1) != 0) {
               var10 = var3 - (r >> 1);
            }

            if ((var5 & 32) != 0) {
               var15 -= s;
            } else if ((var5 & 2) != 0) {
               var15 -= s >> 1;
            }
         }

         int var17 = var10;
         int var18 = var15;
         if (var6) {
            this.H = this.ap;
         }

         int var19 = F >= 0 ? F : 0;
         int var20;
         if (var16) {
            var20 = G >= 0 ? G : var2.length();
         } else {
            var20 = G >= 0 ? G : ((Object[])null).length;
         }

         for (int var21 = var19; var21 < var20; var21++) {
            char var22;
            if ((var22 = var16 ? var12.charAt(var21) : ((Object[])null)[var21]) == '\\') {
               var21++;
               char var23;
               if ((var23 = var16 ? var12.charAt(var21) : ((Object[])null)[var21]) == '_') {
                  var14.B = !var14.B;
               } else if (var23 == '^') {
                  var14.C = !var14.C;
               } else {
                  int var24 = var23 & 255;
                  var14.i(var24 - 48);
               }
            } else {
               int var10000;
               if (var22 > ' ') {
                  var10000 = var14.n(var22);
               } else {
                  if (var22 == ' ') {
                     if (var14.B) {
                        int var25 = var14.n(95);
                        int var27 = var17 + (var14.A - var14.d(var25, 0) >> 1);
                        var14.a(var13, var25, var27, var18, 0);
                     }

                     var17 += var14.A;
                     continue;
                  }

                  if (var22 == '\n') {
                     var17 = var10;
                     var18 += var14.w + var14.x;
                     continue;
                  }

                  if (var22 == 1) {
                     var21++;
                     char var31;
                     if ((var31 = var16 ? var12.charAt(var21) : ((Object[])null)[var21]) < var14.an) {
                        var14.ap = var31;
                     }

                     if (var31 == 255) {
                        var14.ap = var14.H;
                     }
                     continue;
                  }

                  if (var22 != 2) {
                     continue;
                  }

                  var21++;
                  var10000 = var16 ? var12.charAt(var21) : ((Object[])null)[var21];
               }

               int var32 = var10000;
               var14.a(var13, var32, var17, var18, 0);
               if (var14.B) {
                  int var33 = var14.n(95);
                  int var34 = var17 + (var14.d(var32, 0) - var14.d(var33, 0) >> 1);
                  var14.a(var13, var33, var34, var18, 0);
               }

               if (var14.C) {
                  var14.a(var13, var32, ++var17, var18, 0);
               }

               var17 += var14.d(var32, 0);
            }
         }

         if (var6) {
            var14.ap = var14.H;
         }
      }
   }

   final void b(Graphics var1, String var2, int var3, int var4, int var5) {
      int var6 = var2.length();
      boolean var7 = false;
      int var8 = var5;
      int var9 = var4;
      int var10 = var3;
      String var11 = var2;
      Graphics var12 = var1;
      ClassB var13 = this;
      int[] var14 = new int[100];
      int[] var15 = var14;
      byte var16 = 10;
      int var17 = var6;
      byte var18 = 0;
      String var19 = var2;
      int var20 = 0;
      var14[0] = var18 - 1;

      for (int var21 = var18; var21 < var17; var21++) {
         if (var19.charAt(var21) == '\n') {
            var15[++var20] = var21;
         }
      }

      var15[++var20] = var17;
      int var22 = var20;
      int var25 = this.w + this.x;
      if ((var5 & 32) != 0) {
         var9 = var4 - var25 * (var20 - 1);
      } else if ((var5 & 2) != 0) {
         var9 = var4 - (var25 * (var20 - 1) >> 1);
      }

      for (int var26 = 0; var26 < var22; var26++) {
         F = var14[var26] + 1;
         G = var14[var26 + 1];
         var13.a(var12, var11, var10, var9 + var26 * var25, var8, false);
      }

      F = -1;
      G = -1;
   }

   final void i(int var1) {
      if (var1 < this.an) {
         this.ap = var1;
      }
   }

   private static int a(byte[] var0, int var1, short[] var2, int var3, int var4, boolean var5) {
      for (int var6 = 0; var6 < var4; var6++) {
         var2[var6] = var5 ? var0[var1++] : (short)((var0[var1++] & 255) + ((var0[var1++] & 255) << 8));
      }

      return var1;
   }

   ClassB() {
   }

   static {
      byte[] var10000 = new byte[]{73, 69, 78, 68};
      var10000 = new byte[]{8, 6, 0, 0, 0};
   }
}
