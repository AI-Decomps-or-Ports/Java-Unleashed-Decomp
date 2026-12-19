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
      Object var16 = null;
      boolean var17 = true;
      int var3 = 16777215;
      var2 = 0;
      var1 = var1;
      this = this;
      if (var1 != null) {
         try {
            System.gc();
            var2++;
            int var10002 = ++var2;
            var2++;
            this.al = (var1[var10002] & 255) + ((var1[var2++] & 255) << 8) + ((var1[var2++] & 255) << 16) + ((var1[var2++] & 255) << 24);
            byte[] var5 = var1;
            ClassB var27 = this;
            int var4;
            this.M = (short)((var1[var2++] & 255) + ((var1[var4++] & 255) << 8));
            if (this.M > 0) {
               if ((this.al & 34) != 0) {
                  this.N = new short[this.M];
                  this.O = new short[this.M];
               }

               this.P = new short[this.M];
               this.Q = new short[this.M];
               int var6 = 0;
               byte var7 = 0;
               short[][] var8 = null;
               this.aw = new byte[this.M];
               this.ax = new int[this.M];
               boolean var9 = false;
               boolean var10 = false;
               boolean var11 = false;
               short var12 = 0;
               boolean var13 = false;

               for (int var14 = 0; var14 < var27.M; var14++) {
                  var12 = (boolean)0;
                  var13 = false;
                  if ((var5[var4] & 255) == 0) {
                     var4++;
                     var27.aw[var14] = 0;
                     var9 = false;
                     var10 = true;
                     var11 = true;
                  } else if ((var5[var4] & 255) == 255) {
                     var4++;
                     var27.aw[var14] = 1;
                     var9 = true;
                     var10 = false;
                     var11 = true;
                  } else if ((var5[var4] & 255) == 254) {
                     var4++;
                     var27.aw[var14] = 2;
                     var9 = true;
                     var10 = false;
                     var11 = true;
                  } else if ((var5[var4] & 255) == 253) {
                     var4++;
                     var27.aw[var14] = 5;
                     var9 = false;
                     var10 = false;
                     var11 = true;
                  } else if ((var5[var4] & 255) == 252) {
                     var4++;
                     var27.aw[var14] = 3;
                     var9 = true;
                     var10 = false;
                     var11 = true;
                     var12 = (boolean)1;
                  } else if ((var5[var4] & 255) == 251) {
                     var4++;
                     var27.aw[var14] = 4;
                     var9 = true;
                     var10 = false;
                     var11 = true;
                     var12 = (boolean)1;
                  } else if ((var5[var4] & 255) == 250) {
                     var4++;
                     var27.aw[var14] = 6;
                     var9 = true;
                     var10 = false;
                     var11 = false;
                     var13 = true;
                  } else if ((var5[var4] & 255) == 249) {
                     var4++;
                     var27.aw[var14] = 7;
                     var9 = true;
                     var10 = false;
                     var11 = false;
                     var13 = true;
                  }

                  if (var9) {
                     var27.ax[var14] = (var5[var4++] & 255) + ((var5[var4++] & 255) << 8) + ((var5[var4++] & 255) << 16) + ((var5[var4++] & 255) << 24);
                  }

                  if (var10 && (var27.al & 32) != 0) {
                     var27.N[var14] = (short)((var5[var4++] & 255) + ((var5[var4++] & 255) << 8));
                     var27.O[var14] = (short)((var5[var4++] & 255) + ((var5[var4++] & 255) << 8));
                  }

                  if (var11) {
                     if ((var27.al & 16) == 0) {
                        var27.P[var14] = (short)(var5[var4++] & 255);
                        var27.Q[var14] = (short)(var5[var4++] & 255);
                     } else {
                        var27.P[var14] = (short)((var5[var4++] & 255) + ((var5[var4++] & 255) << 8));
                        var27.Q[var14] = (short)((var5[var4++] & 255) + ((var5[var4++] & 255) << 8));
                     }
                  }

                  if (var12) {
                     if (var8 == null) {
                        var8 = new short[var27.M][];
                     }

                     short[] var137;
                     (var137 = new short[2])[0] = (short)((var5[var4++] & 255) + ((var5[var4++] & 255) << 8));
                     var137[1] = (short)((var5[var4++] & 255) + ((var5[var4++] & 255) << 8));
                     var8[var14] = var137;
                     var6++;
                     var7 += 2;
                  }

                  if (var13) {
                     if (var8 == null) {
                        var8 = new short[var27.M][];
                     }

                     short[] var138;
                     (var138 = new short[4])[0] = (short)((var5[var4++] & 255) + ((var5[var4++] & 255) << 8));
                     var138[1] = (short)((var5[var4++] & 255) + ((var5[var4++] & 255) << 8));
                     var138[2] = (short)((var5[var4++] & 255) + ((var5[var4++] & 255) << 8));
                     var138[3] = (short)((var5[var4++] & 255) + ((var5[var4++] & 255) << 8));
                     var8[var14] = var138;
                     var6++;
                     var7 += 4;
                  }
               }

               if (var6 > 0) {
                  var27.R = new short[var7];
                  var27.S = new short[var6 << 1];
                  int var145 = 0;
                  var12 = 0;

                  for (short var108 = 0; var108 < var27.M; var108++) {
                     byte var102;
                     if (var27.aw[var108] == 3 || var27.aw[var108] == 4) {
                        var102 = 2;
                     } else if (var27.aw[var108] != 6 && var27.aw[var108] != 7) {
                        var102 = -1;
                     } else {
                        var102 = 4;
                     }

                     if (var102 > 0) {
                        var27.S[var145 << 1] = var108;
                        var27.S[(var145 << 1) + 1] = var12;

                        for (int var114 = 0; var114 < var102; var114++) {
                           var27.R[var12] = var8[var108][var114];
                           var12++;
                        }

                        var8[var108] = null;
                        var145++;
                     }
                  }
               }
            }

            var5 = var1;
            ClassB var28 = this;
            short var109;
            if ((var109 = (short)((var1[var4++] & 255) + ((var1[var4++] & 255) << 8))) > 0) {
               this.Y = new byte[var109];
               this.Z = new byte[var109];
               this.aa = new byte[var109];
               this.ac = new byte[var109];
               if ((this.al & 16384) != 0) {
                  this.ab = new byte[var109];
               }

               for (int var115 = 0; var115 < var109; var115++) {
                  var28.Y[var115] = var5[var4++];
                  var28.Z[var115] = var5[var4++];
                  var28.aa[var115] = var5[var4++];
                  if ((var28.al & 16384) != 0) {
                     var28.ab[var115] = var5[var4++];
                  }

                  var28.ac[var115] = var5[var4++];
               }
            }

            var5 = var1;
            var4 = var4;
            ClassB var29 = this;
            if ((this.al & 32768) != 0) {
               var109 = (short)((var1[var4++] & 255) + ((var1[var4++] & 255) << 8));
               if ((this.al & 1024) == 0) {
                  this.V = new byte[var109 << 2];
                  System.arraycopy(var1, var4, this.V, 0, var109 << 2);
                  var4 += var109 << 2;
               } else {
                  this.W = new short[var109 << 2];
                  var4 = a(var1, var4, this.W, 0, var109 << 2, false);
               }
            }

            if ((var109 = (short)((var1[var4++] & 255) + ((var1[var4++] & 255) << 8))) > 0) {
               this.T = new byte[var109];
               this.U = new short[var109];
               if ((this.al & 32768) != 0) {
                  this.X = new short[var109 + 1];
               }

               short var118 = 0;

               for (int var121 = 0; var121 < var109; var121++) {
                  var29.T[var121] = var5[var4++];
                  int var248 = ++var4;
                  var4++;
                  var29.U[var121] = (short)((var5[var248] & 255) + ((var5[var4++] & 255) << 8));
                  if ((var29.al & 32768) != 0 && (var29.al & 32768) != 0) {
                     var29.X[var121] = var118;
                     var118 = (short)(var118 + var5[var4++]);
                  }
               }

               if ((var29.al & 32768) != 0) {
                  var29.X[var29.X.length - 1] = var118;
               }

               if ((var29.al & 1024) == 0) {
                  var4 += var109 << 2;
               } else {
                  var4 += var109 << 3;
               }
            }

            var5 = var1;
            ClassB var30 = this;
            if ((var109 = (short)((var1[var4++] & 255) + ((var1[var4++] & 255) << 8))) > 0) {
               this.ae = new byte[var109];
               this.af = new byte[var109];
               this.b = new byte[var109];
               this.c = new byte[var109];
               this.ag = new byte[var109];

               for (int var116 = 0; var116 < var109; var116++) {
                  var30.ae[var116] = var5[var4++];
                  var30.af[var116] = var5[var4++];
                  var30.b[var116] = var5[var4++];
                  var30.c[var116] = var5[var4++];
                  var30.ag[var116] = var5[var4++];
               }
            }

            var5 = var1;
            ClassB var31 = this;
            if ((var109 = (short)((var1[var4++] & 255) + ((var1[var4++] & 255) << 8))) > 0) {
               this.ad = new byte[var109];
               this.a = new short[var109];

               for (int var119 = 0; var119 < var109; var119++) {
                  var31.ad[var119] = var5[var4++];
                  int var255 = ++var4;
                  var4++;
                  var31.a[var119] = (short)((var5[var255] & 255) + ((var5[var4++] & 255) << 8));
               }
            }

            if (this.M <= 0) {
               System.gc();
            } else {
               if ((this.al & 16777216) != 0) {
                  boolean var117 = true;
                  var5 = var1;
                  ClassB var32 = this;
                  if ((this.al & 16777216) != 0 && var4 < var1.length) {
                     short var120 = (short)((var1[var4++] & 255) + ((var1[var4++] & 255) << 8));
                     this.an = var1[var4++] & 255;
                     this.ao = var1[var4++] & 255;
                     if (this.ao == 0) {
                        this.ao = 256;
                     }

                     if (this.am == null) {
                        this.am = new int[16][];
                     }

                     for (int var122 = 0; var122 < var32.an; var122++) {
                        var32.am[var122] = new int[var32.ao];
                        if (var120 == -30584) {
                           for (int var128 = 0; var128 < var32.ao; var128++) {
                              int var133;
                              if ((
                                    (var133 = (var5[var4++] & 255) + ((var5[var4++] & 255) << 8) + ((var5[var4++] & 255) << 16) + ((var5[var4++] & 255) << 24))
                                       & 0xFF000000
                                 )
                                 != -16777216) {
                                 var32.aq = true;
                              }

                              var32.am[var122][var128] = var133;
                           }
                        } else if (var120 == 17476) {
                           for (int var127 = 0; var127 < var32.ao; var127++) {
                              short var132;
                              if (((var132 = (short)((var5[var4++] & 255) + ((var5[var4++] & 255) << 8))) & '\uf000') != 61440) {
                                 var32.aq = true;
                              }

                              var32.am[var122][var127] = (var132 & '\uf000') << 16
                                 | (var132 & '\uf000') << 12
                                 | (var132 & 3840) << 12
                                 | (var132 & 3840) << 8
                                 | (var132 & 240) << 8
                                 | (var132 & 240) << 4
                                 | (var132 & 15) << 4
                                 | var132 & 15;
                           }
                        } else if (var120 == 21781) {
                           for (int var126 = 0; var126 < var32.ao; var126++) {
                              short var131 = (short)((var5[var4++] & 255) + ((var5[var4++] & 255) << 8));
                              int var141 = -16777216;
                              if ((var131 & '耀') != 32768) {
                                 var141 = 0;
                                 var32.aq = true;
                              }

                              var32.am[var122][var126] = var141 | (var131 & 31744) << 9 | (var131 & 992) << 6 | (var131 & 31) << 3;
                           }
                        } else if (var120 == 25861) {
                           for (int var125 = 0; var125 < var32.ao; var125++) {
                              short var130 = (short)((var5[var4++] & 255) + ((var5[var4++] & 255) << 8));
                              int var140 = -16777216;
                              if (var130 == '\uf81f') {
                                 var140 = 0;
                                 var32.aq = true;
                              }

                              var32.am[var122][var125] = var140 | (var130 & '\uf800') << 8 | (var130 & 2016) << 5 | (var130 & 31) << 3;
                           }
                        }
                     }

                     var32.ar = (short)((var5[var4++] & 255) + ((var5[var4++] & 255) << 8));
                     if (var32.ar == 25840) {
                        int var123 = var32.ao - 1;
                        var32.as = 1;

                        for (var32.at = 0; var123 != 0; var32.at++) {
                           var123 >>= 1;
                           var32.as <<= 1;
                        }

                        var32.as--;
                     }

                     if (var32.M > 0) {
                        var32.ak = new int[var32.M];
                        int var124 = 0;
                        int var129 = var4;

                        for (int var134 = 0; var134 < var32.M; var134++) {
                           int var142;
                           if ((var32.al & 128) != 0) {
                              var142 = (var5[var4++] & 255) + ((var5[var4++] & 255) << 8) + ((var5[var4++] & 255) << 16) + ((var5[var4++] & 255) << 24);
                           } else {
                              var142 = (short)((var5[var4++] & 255) + ((var5[var4++] & 255) << 8));
                           }

                           var32.ak[var134] = var124;
                           var124 += var142;
                           var4 += var142;
                        }

                        var4 = var129;
                        var32.aj = new byte[var124];

                        for (int var135 = 0; var135 < var32.M; var135++) {
                           int var143;
                           if ((var32.al & 128) != 0) {
                              var143 = (var5[var4++] & 255) + ((var5[var4++] & 255) << 8) + ((var5[var4++] & 255) << 16) + ((var5[var4++] & 255) << 24);
                           } else {
                              var143 = (short)((var5[var4++] & 255) + ((var5[var4++] & 255) << 8));
                           }

                           System.arraycopy(var5, var4, var32.aj, var32.ak[var135], var143);
                           var4 += var143;
                        }
                     }
                  }
               }

               this.ah = new short[16][];
               this.ai = -1;
               System.gc();
            }
         } catch (Exception var15) {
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
      var1 = this.U[0] + var2;
      return this.aa[var1];
   }

   final int b(int var1, int var2) {
      var1 = this.a[var1] + var2;
      return this.ae[var1] & 0xFF | (this.ag[var1] & 192) << 2;
   }

   final void a(int[] var1, int var2, int var3, int var4, int var5, int var6) {
      ay = Integer.MAX_VALUE;
      az = Integer.MAX_VALUE;
      aA = Integer.MIN_VALUE;
      aB = Integer.MIN_VALUE;
      K = 1;
      byte var9 = 0;
      byte var8 = 0;
      Object var7 = null;
      this.a(null, var2, var3, var8, var9, var6, 0, 0);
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
      var1 = this.a[var1] + var2;
      var2 = this.ae[var1] & 255 | (this.ag[var1] & 192) << 2;
      int var13 = var5 ^ this.ag[var1] & 15;
      if (this.X != null && var4 != null) {
         int var14 = this.X[var2];
         short var8;
         if ((var8 = (var8 = this.X[var2 + 1]) - var14) > 0 && var3 < var8) {
            var14 = var14 + var3 << 2;
            if (this.V != null) {
               var4[0] = this.V[var14];
               var4[1] = this.V[var14 + 1];
               var4[2] = this.V[var14 + 2] & 255;
               var4[3] = this.V[var14 + 3] & 255;
            }

            if ((var13 & 1) != 0) {
               var4[0] = -var4[0] - var4[2];
            }

            if ((var13 & 2) != 0) {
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
      var2 = this.a[var2] + var3;
      var3 = this.ae[var2] & 255 | (this.ag[var2] & 192) << 2;
      if ((var6 & 1) != 0) {
         var7 = 0 + this.b[var2];
      } else {
         var7 = 0 - this.b[var2];
      }

      if ((var6 & 2) != 0) {
         var8 = 0 + this.c[var2];
      } else {
         var8 = 0 - this.c[var2];
      }

      this.a(var1, var3, var4 - var7, var5 - var8, var6 ^ this.ag[var2] & 15, var7, var8);
   }

   final void a(Graphics var1, int var2, int var3, int var4, int var5) {
      this.a(var1, var2, var3, var4, var5, 0, 0);
   }

   private void a(Graphics var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      int var8 = this.T[var2] & 255;

      for (int var9 = 0; var9 < var8; var9++) {
         int var12 = this.U[var2] + var9;
         int var13 = this.ac[var12] & 255;
         int var19 = this.Y[var12] & 255;
         if ((this.al & 16384) != 0) {
            this.ap = this.ab[var12] & 255;
         }

         int var14;
         int var15;
         if ((var13 & 16) != 0) {
            if ((var5 & 1) != 0) {
               var14 = var3 - this.Z[var12];
            } else {
               var14 = var3 + this.Z[var12];
            }

            if ((var5 & 2) != 0) {
               var15 = var4 - this.aa[var12];
            } else {
               var15 = var4 + this.aa[var12];
            }
         } else {
            if ((var5 & 1) != 0) {
               var14 = var3 - (this.Z[var12] + this.j(var19));
            } else {
               var14 = var3 + this.Z[var12];
            }

            if ((var5 & 2) != 0) {
               var15 = var4 - (this.aa[var12] + this.k(var19));
            } else {
               var15 = var4 + this.aa[var12];
            }
         }

         if ((var13 & 16) != 0) {
            this.a(var1, var19, var14, var15, var5 ^ var13 & 15, var6, var7);
         } else {
            this.b(var1, var19, var14, var15, var5 ^ var13 & 15);
         }
      }
   }

   final void a(int var1, int var2, int var3, int var4) {
      if (this.au == null) {
         this.au = new Image[this.an][];
      }

      if (this.M != 0) {
         var3 = this.M - 1;
         if ((this.al & 16777216) != 0) {
            if (this.au[var1] == null) {
               this.au[var1] = new Image[this.M];
            }

            var2 = this.ap;
            this.ap = var1;
            System.gc();

            for (int var13 = 0; var13 <= var3; var13++) {
               if (this.aw[var13] == 0) {
                  int var5 = this.j(var13);
                  int var6 = this.k(var13);
                  int[] var7;
                  if (var5 > 0 && var6 > 0 && (var7 = this.m(var13)) != null) {
                     boolean var8 = false;
                     int var9 = var5 * var6;

                     for (int var10 = 0; var10 < var9; var10++) {
                        if ((var7[var10] & 0xFF000000) != -16777216) {
                           var8 = true;
                           break;
                        }
                     }

                     this.au[var1][var13] = Image.createRGBImage(var7, var5, var6, var8);
                  }
               }
            }

            System.gc();
            this.ap = var2;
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
               int var18;
               if ((var18 = this.l(var2)) != -1) {
                  short var21 = this.R[var18];
                  short var23 = this.R[var18 + 1];
                  if (this.aw[var2] == 3) {
                     var1.drawArc(var3, var4, this.j(var2), this.k(var2), var21, var23);
                     return;
                  }

                  var1.fillArc(var3, var4, this.j(var2), this.k(var2), var21, var23);
                  return;
               }
            case 5:
            default:
               break;
            case 6:
            case 7:
               int var17;
               if ((var17 = this.l(var2)) != -1) {
                  short var20 = this.R[var17];
                  short var22 = this.R[var17 + 1];
                  short var25 = this.R[var17 + 2];
                  short var26 = this.R[var17 + 3];
                  if (this.aw[var2] == 6) {
                     var1.drawLine(var3, var4, var3 + var20, var4 + var22);
                     var1.drawLine(var3 + var20, var4 + var22, var3 + var25, var4 + var26);
                     var1.drawLine(var3, var4, var3 + var25, var4 + var26);
                     return;
                  }

                  var1.fillTriangle(var3, var4, var3 + var20, var4 + var22, var3 + var25, var4 + var26);
               }
         }
      } else {
         int var6 = this.j(var2);
         int var7 = this.k(var2);
         if (K == 1) {
            if (var3 < ay) {
               ay = var3;
            }

            if (var4 < az) {
               az = var4;
            }

            if (var3 + var6 > aA) {
               aA = var3 + var6;
            }

            if (var4 + var7 > aB) {
               aB = var4 + var7;
            }
         } else if (var6 > 0 && var7 > 0) {
            if (var1 != null) {
               int var8 = var1.getClipX();
               int var9 = var1.getClipY();
               int var10 = var1.getClipWidth();
               int var11 = var1.getClipHeight();
               if ((var5 & 4) != 0) {
                  int var12 = var6;
                  var6 = var7;
                  var7 = var12;
               }

               if (var3 + var6 < var8 || var4 + var7 < var9 || var3 >= var8 + var10 || var4 >= var9 + var11) {
                  return;
               }
            }

            Image var24 = null;
            if ((this.al & 16777216) != 0 && (this.al & 16777216) != 0) {
               if (this.au != null && this.au[this.ap] != null) {
                  var24 = this.au[this.ap][var2];
               }

               if (var24 == null) {
                  int[] var27;
                  if ((var27 = this.m(var2)) == null) {
                     return;
                  }

                  var24 = Image.createRGBImage(var27, var6, var7, this.aq);
               }

               var6 = var24.getWidth();
               var7 = var24.getHeight();
               if (this.m >= 0 && this.au[this.ap][var2] == null) {
                  int var28 = o[this.m];
                  short var29;
                  int var13 = (var29 = n[this.m][var28]) >> 10;
                  int var14 = var29 & 1023;
                  ClassB var30;
                  if (var29 >= 0 && (var30 = q[this.m][var28]) != null) {
                     var30.au[var13][var14] = null;
                  }

                  var29 = (short)((var2 & 1023) + (this.ap << 10));
                  n[this.m][var28] = var29;
                  q[this.m][var28] = this;
                  o[this.m] = (o[this.m] + 1) % p[this.m];
                  this.au[this.ap][var2] = var24;
               }

               int var10006 = av[var5 & 7];
               boolean var15 = false;
               boolean var32 = false;
               if (var24 != null) {
                  if (av[var5 & 7] == 0) {
                     var1.drawImage(var24, var3, var4, 0);
                     return;
                  }

                  var1.drawRegion(var24, 0, 0, var6, var7, av[var5 & 7], var3, var4, 0);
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
      var3 *= var4;
      if (L == null) {
         L = new int[3000];
      }

      Object var10 = null;
      if (this.am != null) {
         int[] var11 = this.am[this.ap];
         int var6 = 0;
         if (this.ar != 25840) {
            if (this.ar == 10225) {
               while (var5 < var3) {
                  int var32;
                  if ((var32 = var1[var2++] & 255) > 127) {
                     int var8 = var1[var2++] & 255;
                     var6 = var11[var8];
                     var32 -= 128;

                     while (var32-- > 0) {
                        L[var5++] = var6;
                     }
                  } else {
                     L[var5++] = var11[var32];
                  }
               }
            } else if (this.ar == 22258) {
               while (var5 < var3) {
                  int var30;
                  if ((var30 = var1[var2++] & 255) > 127) {
                     var30 -= 128;

                     while (var30-- > 0) {
                        L[var5++] = var11[var1[var2++] & 255];
                     }
                  } else {
                     var6 = var11[var1[var2++] & 255];

                     while (var30-- > 0) {
                        L[var5++] = var6;
                     }
                  }
               }
            } else if (this.ar == 5632) {
               while (var5 < var3) {
                  byte var29 = var1[var2++];
                  L[var5++] = var11[var29 >> 4 & 15];
                  L[var5++] = var11[var29 & 15];
               }
            } else if (this.ar == 1024) {
               while (var5 < var3) {
                  byte var28 = var1[var2++];
                  L[var5++] = var11[var28 >> 6 & 3];
                  L[var5++] = var11[var28 >> 4 & 3];
                  L[var5++] = var11[var28 >> 2 & 3];
                  L[var5++] = var11[var28 & 3];
               }
            } else if (this.ar == 512) {
               while (var5 < var3) {
                  byte var27 = var1[var2++];
                  L[var5++] = var11[var27 >> 7 & 1];
                  L[var5++] = var11[var27 >> 6 & 1];
                  L[var5++] = var11[var27 >> 5 & 1];
                  L[var5++] = var11[var27 >> 4 & 1];
                  L[var5++] = var11[var27 >> 3 & 1];
                  L[var5++] = var11[var27 >> 2 & 1];
                  L[var5++] = var11[var27 >> 1 & 1];
                  L[var5++] = var11[var27 & 1];
               }
            } else if (this.ar == 22018) {
               while (var5 < var3) {
                  L[var5++] = var11[var1[var2++] & 255];
               }
            }
         } else {
            while (var5 < var3) {
               int var7 = var1[var2++] & 255;
               var6 = var11[var7 & this.as];
               var7 >>= this.at;

               while (var7-- >= 0) {
                  L[var5++] = var6;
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

      int var9 = var2;

      while (var9 < var1.length) {
         short var8 = var1[var9++];
         short var4;
         short[] var5;
         (var5 = new short[((var4 = var1[var9++]) << 1) + 2])[0] = this.u[var8][0];
         var5[1] = this.u[var8][1];

         for (int var6 = 0; var6 < var4; var6++) {
            var5[(var6 << 1) + 2] = var1[var9++];
            var5[(var6 << 1) + 3] = var1[var9++];
         }

         this.u[var8] = var5;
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
      String var18 = var1;
      this = this;
      if (E == null) {
         E = new short[100];
      }

      int var6 = var1.length();
      short var7 = 0;
      short var8 = 1;
      short var9 = 0;
      boolean var10 = false;
      short var11 = 0;
      boolean var12 = this.C;

      for (int var13 = 0; var13 < var6; var13++) {
         var18.charAt(var13);
         boolean var14 = false;
      }

      for (int var24 = 0; var24 < var6; var24++) {
         char var26;
         if ((var26 = var18.charAt(var24)) == 32) {
            var7 = (short)(var7 + this.A);
            var9 = (short)var24;
            var10 = true;
            var11 = 0;
            if (var7 > var5) {
               var10 = false;

               for (int var29 = var9; var29 >= 0 && var18.charAt(var29) == ' '; var7 = (short)(var7 - this.A)) {
                  var29--;
               }

               while (var9 < var6 && var18.charAt(var9) == ' ') {
                  var9++;
               }

               var24 = --var9;
               E[var8++] = (short)(var9 + 1);
               E[var8++] = (short)var7;
               var7 = 0;
            }
         } else if (var26 == 92) {
            if (var18.charAt(++var24) == '^') {
               var12 = !var12;
            }
         } else if (var26 == 10) {
            E[var8++] = (short)var24;
            E[var8++] = var7;
            var7 = 0;
            var11 = 0;
         } else {
            if (var26 < 32) {
               if (var26 == 1) {
                  var24++;
                  continue;
               }

               if (var26 != 2) {
                  continue;
               }

               var26 = var18.charAt(++var24);
            } else {
               var26 = this.n((short)var26);
            }

            if (var26 > this.a()) {
               var26 = 0;
            }

            var26 = this.d(var26, 0);
            if (var12) {
               var26++;
            }

            var11 = (short)(var11 + var26);
            if ((var7 = (short)(var7 + var26)) > var5 && var10) {
               var10 = false;

               for (int var25 = var9; var25 >= 0 && var18.charAt(var25) == ' '; var7 = (short)(var7 - this.A)) {
                  var25--;
               }

               E[var8++] = (short)(var9 + 1);
               E[var8++] = (short)(var7 - var11);
               var7 = 0;
               var24 = var9;
            }
         }
      }

      if (var7 != 0) {
         E[var8++] = (short)var6;
         E[var8++] = var7;
      }

      E[0] = (short)(var8 / 2);
      short[] var17 = E;

      for (int var19 = 0; var19 < var17[0]; var19++) {
         if (var4 != 0 && var1.charAt(var4) != '\n') {
            var3 = var3 + "\n";
         }

         var3 = var3 + var1.substring(var4, var17[(var19 << 1) + 1]);
         var4 = var17[(var19 << 1) + 1];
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
         int var3 = 0;
         boolean var4 = var1 != null;
         int var5 = F >= 0 ? F : 0;
         int var6;
         if (var4) {
            var6 = G >= 0 ? G : var1.length();
         } else {
            var6 = G >= 0 ? G : var2.length;
         }

         boolean var7 = this.C;

         for (int var9 = var5; var9 < var6; var9++) {
            char var8;
            if ((var8 = var4 ? var1.charAt(var9) : var2[var9]) == 92) {
               var9++;
               if ((var4 ? var1.charAt(var9) : var2[var9]) == '^') {
                  var7 = !var7;
               }
            } else {
               int var10000;
               if (var8 > 32) {
                  var10000 = this.n(var8);
               } else {
                  if (var8 == 32) {
                     var3 += this.A;
                     continue;
                  }

                  if (var8 == 10) {
                     if (var3 > r) {
                        r = var3;
                     }

                     var3 = 0;
                     s = s + this.w + this.x;
                     continue;
                  }

                  if (var8 == 1) {
                     var9++;
                     continue;
                  }

                  if (var8 != 2) {
                     continue;
                  }

                  var9++;
                  var10000 = var4 ? var1.charAt(var9) : var2[var9];
               }

               var8 = var10000;
               var3 += this.d(var8, 0);
               if (var7) {
                  var3++;
               }
            }
         }

         if (var3 > r) {
            r = var3;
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
      var3 = var3;
      Object var13 = null;
      var2 = var2;
      var1 = var1;
      this = this;
      if (var2 != null) {
         var4 += this.y;
         boolean var7 = var2 != null;
         this.a(var2, null);
         if ((var5 & 43) != 0) {
            if ((var5 & 8) != 0) {
               var3 -= r;
            } else if ((var5 & 1) != 0) {
               var3 -= r >> 1;
            }

            if ((var5 & 32) != 0) {
               var4 -= s;
            } else if ((var5 & 2) != 0) {
               var4 -= s >> 1;
            }
         }

         var5 = var3;
         var4 = var4;
         if (var6) {
            this.H = this.ap;
         }

         int var8 = F >= 0 ? F : 0;
         int var10;
         if (var7) {
            var10 = G >= 0 ? G : var2.length();
         } else {
            var10 = G >= 0 ? G : ((Object[])null).length;
         }

         for (int var11 = var8; var11 < var10; var11++) {
            char var12;
            if ((var12 = var7 ? var2.charAt(var11) : ((Object[])null)[var11]) == 92) {
               var11++;
               char var21;
               if ((var21 = var7 ? var2.charAt(var11) : ((Object[])null)[var11]) == '_') {
                  this.B = !this.B;
               } else if (var21 == '^') {
                  this.C = !this.C;
               } else {
                  var12 = var21 & 255;
                  this.i(var12 - 48);
               }
            } else {
               int var28;
               if (var12 > 32) {
                  var28 = this.n(var12);
               } else {
                  if (var12 == 32) {
                     if (this.B) {
                        int var25 = this.n(95);
                        var8 = var5 + (this.A - this.d(var25, 0) >> 1);
                        this.a(var1, var25, var8, var4, 0);
                     }

                     var5 += this.A;
                     continue;
                  }

                  if (var12 == 10) {
                     var5 = var3;
                     var4 += this.w + this.x;
                     continue;
                  }

                  if (var12 == 1) {
                     var11++;
                     char var23;
                     if ((var23 = var7 ? var2.charAt(var11) : ((Object[])null)[var11]) < this.an) {
                        this.ap = var23;
                     }

                     if (var23 == 255) {
                        this.ap = this.H;
                     }
                     continue;
                  }

                  if (var12 != 2) {
                     continue;
                  }

                  var11++;
                  var28 = var7 ? var2.charAt(var11) : ((Object[])null)[var11];
               }

               var12 = var28;
               this.a(var1, var12, var5, var4, 0);
               if (this.B) {
                  int var9 = this.n(95);
                  var8 = var5 + (this.d(var12, 0) - this.d(var9, 0) >> 1);
                  this.a(var1, var9, var8, var4, 0);
               }

               if (this.C) {
                  this.a(var1, var12, ++var5, var4, 0);
               }

               var5 += this.d(var12, 0);
            }
         }

         if (var6) {
            this.ap = this.H;
         }
      }
   }

   final void b(Graphics var1, String var2, int var3, int var4, int var5) {
      int var6 = var2.length();
      boolean var12 = false;
      var5 = var5;
      var4 = var4;
      var3 = var3;
      String var15 = var2;
      var1 = var1;
      this = this;
      int[] var7 = new int[100];
      int[] var10 = var7;
      byte var19 = 10;
      int var9 = var6;
      int var8 = 0;
      String var20 = var2;
      int var11 = 0;
      var7[0] = var8 - 1;

      for (int var22 = var8; var22 < var9; var22++) {
         if (var20.charAt(var22) == '\n') {
            var10[++var11] = var22;
         }
      }

      var10[++var11] = var9;
      var6 = var11;
      var8 = this.w + this.x;
      if ((var5 & 32) != 0) {
         var4 -= var8 * (var11 - 1);
      } else if ((var5 & 2) != 0) {
         var4 -= var8 * (var11 - 1) >> 1;
      }

      for (int var24 = 0; var24 < var6; var24++) {
         F = var7[var24] + 1;
         G = var7[var24 + 1];
         this.a(var1, var15, var3, var4 + var24 * var8, var5, false);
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
      for (int var7 = 0; var7 < var4; var7++) {
         var2[var7] = var5 ? var0[var1++] : (short)((var0[var1++] & 255) + ((var0[var1++] & 255) << 8));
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
