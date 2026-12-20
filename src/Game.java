import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Graphics;
import javax.microedition.rms.RecordStore;

public final class Game extends GameLib implements Constants {
   private static Display Z;
   public static int k;
   private static int aa;
   private static boolean ab;
   private static boolean ac;
   public static int frameCounter;
   private static int ad;
   static int viewOffsetY;
   static int viewWidth;
   static int o;
   static int mapWidthTiles;
   static int q;
   static int mapHeightTiles;
   static int cameraX;
   static int cameraY;
   public static int cameraMaxX;
   public static int v;
   public static int cameraMinX;
   public static int x;
   private static int ae;
   private static int af;
   static Actor y;
   static int[] updateRect = new int[4];
   static int[] nearRect = new int[4];
   private static int ag;
   public static int B = -1;
   private static int ah = -1;
   private static boolean ai;
   private static int aj;
   private static int ak;
   private static int[] al = new int[]{0, 33, 80, 100};
   private static int am = 3;
   private static int an = 3;
   private static byte[] ao = new byte[]{36, 3, 9, 7, 20, 20, 22, 25, 26, 30};
   private static long ap = -1L;
   private static int aq = -1;
   private static int ar = -1;
   private static boolean as;
   private static int at;
   private static int au;
   private static int av;
   private static int aw;
   private static int ax;
   private static int ay;
   private static boolean az;
   private static boolean aA;
   private static boolean aB;
   private static boolean aC;
   private static String aD;
   private static int aE = -1;
   private static int aF = -1;
   private static boolean aG = false;
   private static int[] aH = new int[10];
   private static int[] aI;
   private static int[] aJ = new int[20];
   private static int aK;
   private static int aL;
   private static int aM;
   private static int aN;
   private static int aO;
   private static boolean aP = false;
   private static boolean aQ = false;
   private static int aR = 0;
   private static int aS = -1;
   private static int[] aT = new int[]{14835037, 1201877, 16371768, 4249262};
   private static int[] aU = new int[]{91, 69, 152, 72, 73, 75, 77};
   private static int[] aV = new int[]{92, 93, 223, 73, 68, 77};
   private static int[] aW = new int[]{141, 142, 143, 144, 145, 146, 147, 148};
   private static int[] aX = new int[]{215, 214, 216};
   private static int[] aY = new int[]{162, 163};
   private static int[] aZ = new int[]{162, 163, 165};
   private static int[] ba = new int[]{162, 163, 165};
   private static int[][] bb = new int[][]{aY, aZ, ba};
   private static boolean bc = false;
   private static boolean bd = false;
   private static int be;
   private static int bf;
   private static String bg;
   private static int bh;
   private static boolean bi;
   private static int bj;
   private static int bk = 0;
   private static int bl = 0;
   private static int bm = 0;
   private static int bn = 0;
   private static int bo = 0;
   private static String[] bp = new String[]{"S", "A", "B", "C"};
   private static long bq = 300000L;
   private static long br = 150000L;
   public static int C = 0;
   public static int D = 0;
   private static boolean bs;
   private static int bt;
   private static boolean bu;
   private static boolean bv;
   private static int[] bw = new int[8];
   private static int[] bx = new int[40];
   private int by = 0;
   private static int bz = 0;
   private int bA = 0;
   private static String[] bB;
   private static boolean bC = true;
   private int[] bD = new int[]{189, 190, 191, 192, 193, 194, 195, 196};
   private static int bE = 0;
   private static int bF = 0;
   private static int bG = 0;
   private boolean bH;
   private static String[] bI;
   private static int bJ = 0;
   private static int bK = 0;
   private static int bL = 0;
   private static int bM = 0;
   private static boolean bN = false;
   private int bO;
   private static long bP = 0L;
   private static Actor bQ;
   private static int[][] bR = new int[][]{{-1}, {17}, {19}, {-1}, {21}, {23}, {25}, {27, 29}};
   private static int[] bS = new int[]{18, 20, 22, 24, 26, 28, 30};
   private static int bT;
   private static int bU;
   private static int bV;
   private static boolean bW;
   public static Sprite[] sprites;
   private static Sprite[] bX;
   public static Sprite[] F;
   private static Sprite bY;
   private static Sprite bZ;
   private static Sprite ca;
   private static Sprite cb;
   private static String cc;
   private static int cd;
   private static int ce;
   private static long cf;
   private boolean cg;
   private static boolean ch = false;
   private static boolean ci = false;
   private static Entity[] cj;
   private static byte[] ck;
   private static long cl;
   private static int cm;
   private static int cn = Integer.parseInt("/12".substring("/12".indexOf(47) + 1, "/12".length()));
   private static int co = Integer.parseInt("/8".substring("/8".indexOf(47) + 1, "/8".length()));
   private static int[] cp = new int[]{0, 256, 1, 1, 513, 2, 258, 514};
   private static byte[][] cq;
   public static Actor[] levelActors;
   public static Actor[] actorPool;
   private static byte[] usedActorSlot;
   public static short[][] I;
   private static byte[] cs;
   private static short[][] ct;
   private static int cu;
   public static short[][] dynamicActorParams;
   private static int cv;
   public static int levelActorCount;
   public static int dynamicActorCount;
   public static Actor[] M = new Actor[30];
   public static int N;
   private static Actor[] cw = new Actor[25];
   private static int cx;
   static int nextDynamicActorId;
   private static int[] cy;
   private static int[] cz;
   private static int cA = -1;
   private static int cB;
   private static short[] cC = new short[360];
   private static byte[] cD;
   static int P = 1;
   private static int cE = 0;
   public static int Q = 0;
   public static int R = 0;
   public static boolean S = false;
   private static boolean cF = false;
   private static int cG = 0;
   private static int cH = 0;
   private static int cI = 0;
   private static int cJ = 0;
   private static int cK = 0;
   private static int cL = 0;
   static int keysPressed;
   static int keysHeld;
   private static int cM;
   private static int cN;
   private static int[][] cO = new int[600][];
   private static int cP = 0;
   private static int cQ = 10;
   public static int[][] V;
   private static int cR;
   private static String cS = "";
   private static int[] cT = new int[32];
   private static boolean cU = false;
   private static int cV;
   private static int cW;
   private static String[] cX = new String[]{"00", "11", "99", "98", "33", "77"};
   private static byte[] cY;
   static boolean W;
   private static boolean cZ;
   private static int da;
   private static int db;
   private static int dc;
   private static int dd;
   private static int de;
   private static int df;
   private static int dg;
   private static int dh;
   private static int di;
   private static int dj;
   private static int dk;
   static Actor[] X;
   private static int[] dl;
   private static boolean dm = false;
   private static boolean dn = false;
   private static int do_ = 0;
   private static int dp = -1;
   private static int dq = -1;
   private static boolean dr = false;
   private static int ds = 0;
   private static int dt = 0;
   private static int du = 48;
   private static int dv = 7;
   private static int dw = 0;
   private static int dx = 0;
   private static int dy = 0;
   private static int dz = 0;
   private static String dA = "5 >>";
   private static String[] dB;
   private static Actor dC = null;
   private static int dD = 0;
   private static boolean dE = false;
   private static int dF;
   private static int dG;
   private static int dH;
   private static int dI;
   private static int dJ;
   static boolean Y = false;
   private static long dK = 0L;
   private static String dL;
   private static int[][] dM = new int[][]{{-1, 0}, {-1, 0}, {-1, 0}};
   private static int dN = 0;
   private static String dO = "999";
   private static int dP = 999;
   private static int dQ = 999;
   private static boolean dR = true;
   private static int dS = 999;
   private static int dT = 999;
   private static int dU = 999;
   private static boolean dV = true;
   private static boolean dW = false;
   private static boolean dX;

   public final void hideNotify() {
      Game var1 = this;
      aq = -1;

      try {
         if (ar >= 0 && Entity.isChannelPlaying(0)) {
            aq = ar;
            as = true;
            if (ar == 2 || ar == 3) {
               as = false;
            }
         }

         System.out.println("s_interruptedSoundID = " + aq);
      } catch (Exception var2) {
         aq = -1;
      }

      k(0);
      GameLib.pause();
   }

   public final void showNotify() {
      (this).resume();
      a(0, aq, as);
      r(-1);
   }

   static void o() {
      try {
         if (!Entity.isChannelPlaying(0)) {
            if (G(B)) {
               a(0, 7, true);
               return;
            }

            if (n(B)) {
               a(0, 8, true);
               return;
            }

            if (H(B)) {
               a(0, 4, true);
               return;
            }

            if (p(B)) {
               a(0, 9, true);
               return;
            }

            if (I(B)) {
               a(0, 6, true);
               return;
            }

            if (J(B)) {
               a(0, 5, true);
               return;
            }

            int var0 = B;
            if ((cp[var0] & 0xFF) == 3) {
               a(0, -1, true);
            }
         }
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   private static void v() {
      aD = "-- LOAD SOUND ENGINE --";

      try {
         System.out.println("s_snd_maxNbSoundSlot : " + Entity.soundSlotCount);
         GameLib.loadStringTable("/0");
         Entity.initSound(10);
         Entity.setSoundVolume(al[3]);
         System.out.println("s_snd_maxNbSoundSlot : " + Entity.soundSlotCount);

         for (int var0 = 0; var0 < 10; var0++) {
            if (var0 != 7 && var0 != 8 && var0 != 4 && var0 != 9 && var0 != 6 && var0 != 5 && var0 != -1) {
               Entity.loadSound("/3", var0);
            }
         }
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   static void a(int var0, int var1, boolean var2) {
      if (var1 != -1) {
         if (bs) {
            try {
               w();
               boolean var3 = false;
               if (var2) {
                  ap = System.currentTimeMillis();
               } else {
                  ap = -1L;
               }

               Entity.playSound(var0, var1, 1, 100, var1);
               ar = var1;
               return;
            } catch (Exception var5) {
               var5.printStackTrace();
            }
         }
      }
   }

   static void k(int var0) {
      if (bs) {
         Entity.stopChannel(0);
         ap = -1L;
      }
   }

   private static void w() {
      ap = -1L;
      Entity.stopAllSounds();
   }

   static void l(int var0) {
      if (bs) {
         Entity.releaseChannel(0);
      }
   }

   private static boolean v(int var0) {
      if (bs) {
         try {
            return Entity.isChannelPlaying(0);
         } catch (Exception var1) {
            return false;
         }
      } else {
         return false;
      }
   }

   private static void w(int var0) {
      aa = var0;
      ab = true;
   }

   private void x(int var1) {
      try {
         switch (k) {
            case 1:
               int var2 = var1;
               if (var2 == 0) {
                  Sprite.initImageCachePools(2);
                  Sprite.createImageCachePool(0, 40);
                  Sprite.createImageCachePool(1, 50);
                  GameLib.loadMathTables("/1", 0, 1);
                  GameLib.openPack("/1");
                  GameLib.closePack();
                  GameLib.setTextEncoding("UTF-8");
                  sprites = new Sprite[64];
                  F = new Sprite[1];
                  boolean var4 = false;
                  bs = false;
                  this.by = 0;
                  bW = false;
                  GameLib.atan2(5, 5);
               }

               if (var2 == 1) {
                  w(2);
               }
               break;
            case 2:
               int var5 = var1;
               Game var6 = this;

               try {
                  if (var5 == 0) {
                     var6.bA = 0;

                     try {
                        GameLib.loadText("/" + GameLib.getLanguageCode(0), 0);
                        short var8 = 202;
                        bB = d(GameLib.getText(202).toUpperCase());
                        GameLib.openPack("/2");
                        F[0] = a(0, 7, false, false);
                        F[0].useImageCachePool(0);
                        short[] var10 = (short[])GameLib.readPackArray(1);
                        F[0].setCharMap(var10);
                        GameLib.closePack();
                     } catch (Exception var93) {
                        var93.printStackTrace();
                     }
                  }

                  if (var5 == 1) {
                     switch (var6.bA) {
                        case 0:
                           GameLib.openPack("/5");
                           bY = a(0, 1, true, true);
                           GameLib.closePack();
                           ch = true;
                           GameLib.loadMathTables("/1", 0, 1);
                           D();
                           bs = false;
                           break;
                        case 1:
                           GameLib.openPack("/5");
                           if (ca == null) {
                              ca = a(3, 3, true, true);
                           }
                           break;
                        case 2:
                           if (bZ == null) {
                              bZ = a(2, 1, true, true);
                           }

                           GameLib.closePack();
                           break;
                        case 3:
                           v();
                     }

                     var6.bA++;
                     if (ad > 16000 && !x() && var6.bA >= 4) {
                        ax = 3;
                        aw = 0;
                        w(4);
                     }
                  }

                  if (var5 == 2) {
                     if (ad < 4000) {
                        GameLib.setColor(-1);
                        GameLib.fillRect(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
                        bY.paintFrame(
                           GameLib.graphics, 0, GameLib.getScreenWidth() - bY.getFrameWidth(0) >> 1, GameLib.getScreenHeight() - bY.getFrameHeight(0) >> 1, 0
                        );
                     } else if (ad < 8000) {
                        GameLib.setColor(-1);
                        GameLib.fillRect(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
                        bY.paintFrame(
                           GameLib.graphics, 1, GameLib.getScreenWidth() - bY.getFrameWidth(1) >> 1, GameLib.getScreenHeight() - bY.getFrameHeight(1) >> 1, 0
                        );
                     } else if (ad < 12000 && F[0] != null) {
                        GameLib.setColor(0);
                        GameLib.fillRect(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
                        int var12 = F[0].getLineHeight();

                        for (int var13 = 0; var13 < bB.length; var13++) {
                           F[0].setPalette(5);
                           F[0].drawString(GameLib.graphics, bB[var13], GameLib.getScreenWidth() >> 1, 40 + var13 * (var12 + 8), 17);
                        }
                     }

                     ch = false;
                  }

                  if (var5 == 3) {
                     bY = null;
                     bB = null;
                  }
               } catch (Exception var95) {
               }
               break;
            case 3:
               int var35 = var1;
               if (var35 == 0) {
                  b(-1, -1, false);
                  c(51, 1, false);
                  bc = true;
                  ce = 1;
                  cf = 0L;
               }

               if (var35 == 1) {
                  if (bd) {
                     bd = false;
                     if (bf == 51) {
                        if (bh == 1) {
                           boolean var37 = true;
                           bs = true;
                           an = 2;
                           am = 2;
                           a(0, 0, true);
                           C();
                        } else {
                           boolean var38 = false;
                           bs = false;
                           C();
                           an = 2;
                           am = 2;
                        }
                     }
                  }

                  if (a(16416, false)) {
                     w(6);
                  }
               }

               if (var35 == 2) {
                  if (cb != null && !bc) {
                     cb.paintAFrame(GameLib.graphics, 0, 0, 88, 110, 0, 0, 0);
                  } else {
                     cb.paintAFrame(GameLib.graphics, 1, 0, 88, 110, 0, 0, 0);
                  }

                  if (!bc && (System.currentTimeMillis() & 512L) != 0L) {
                     byte var39 = 63;
                     this.a(0, 0, GameLib.getText(63).toUpperCase(), GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() - 18, 3);
                  }
               }
               break;
            case 4:
               int var14 = var1;
               if (var14 == 0) {
                  bC = true;
                  b(-1, -1, false);
                  int var16 = aw;
                  aA = false;
                  az = true;
                  au = 0;
                  at = var16;
                  cP = 0;
                  aD = "";
                  switch (at) {
                     case 0:
                        av = 8;
                        break;
                     case 1:
                        av = 100;
                        P();
                        break;
                     case 2:
                        av = 10;
                  }

                  aB = true;
                  aC = true;
                  bE = 0;
                  k(0);
                  if (at == 1) {
                     cb = null;
                  }
               }

               if (var14 == 3) {
                  aw = 5;
               }

               if (var14 == 1) {
                  switch (0) {
                     case 0:
                        Object var17 = null;
                        break;
                     case 1:
                        Object var18 = null;
                        break;
                     case 2:
                        Object var19 = null;
                        break;
                     case 3:
                     default:
                        Object var21 = null;
                        break;
                     case 4:
                        Object var20 = null;
                  }

                  if (at == 0) {
                     switch(au) {
                         case 1:
                             GameLib.openPack("/5");
                             cb = a(1, 3, true, true);
                             bZ = a(2, 1, false, false);
                             GameLib.closePack();
                         }
                  } else if (at == 1) {
                     this.Q();
                  } else if (at == 2) {
                     O();
                  }

                  if (!aA && ++au >= av) {
                     aA = true;
                  }

                  if (aA) {
                     x();
                  }
               }

               if (var14 == 2 && aB) {
                  GameLib.setClip(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
                  if (aC && bC || GameLib.justResumed) {
                     N();
                  }

                  if (aB) {
                     int var23;
                     if ((var23 = 134 * au / av) > 134) {
                        var23 = 134;
                     }

                     if (ca == null) {
                        GameLib.setColor(16777215);
                        GameLib.drawRect(21, 192, 134, 16);
                        GameLib.setColor(9437184);
                        GameLib.fillRect(22, 193, var23 - 2, 14);
                     } else {
                        if (aw == 1 && (bC || GameLib.justResumed) && at != 0) {
                           z(11857407);
                           e(0, 18, GameLib.getScreenWidth(), 165);
                           ca.paintAFrame(GameLib.graphics, 2, 0, GameLib.getScreenWidth() >> 1, (GameLib.getScreenHeight() >> 1) - 40, 0, 0, 0);
                           ca.paintAFrame(GameLib.graphics, 3, 0, GameLib.getScreenWidth() >> 1, (GameLib.getScreenHeight() >> 1) - 10, 0, 0, 0);
                           F[0].setPalette(4);
                           Sprite var110 = F[0];
                           short var24 = 197;
                           var110.drawString(GameLib.graphics, GameLib.getText(197).toUpperCase(), GameLib.getScreenWidth() >> 1, 25, 3);
                        }

                        if (at != 0) {
                           if (aw == 1) {
                              GameLib.setColor(238075);
                           } else {
                              GameLib.setColor(0);
                           }

                           GameLib.fillRect(118, 172, 15, 8);
                           F[0].setPalette(1);
                           Sprite var111 = F[0];
                           byte var25 = 61;
                           var111.drawString(GameLib.graphics, GameLib.getText(61).toUpperCase(), (GameLib.getScreenWidth() >> 1) - 10, 176, 3);
                           F[0].drawString(GameLib.graphics, "" + au * (100 / av), (GameLib.getScreenWidth() >> 1) + 40, 176, 3);
                        }

                        if (at == 1 && (bC || GameLib.justResumed) && at != 0) {
                           switch (bE) {
                              case 0:
                                 int var27;
                                 byte var28;
                                 if (!n(B)) {
                                    var27 = GameLib.abs(GameLib.randomInt()) % 4;
                                    var28 = 0;
                                 } else {
                                    var27 = GameLib.abs(GameLib.randomInt()) % 4;
                                    var28 = 4;
                                 }

                                 int var29;
                                 cc = GameLib.getText(var29 = this.bD[var28 + var27]).toUpperCase();
                                 cc = F[0].wrapText(cc, GameLib.getScreenWidth() - 40);
                                 F[0].measureText(cc);
                                 bE = 1;
                              default:
                                 F[0].setPalette(4);
                                 F[0].drawMultilineString(GameLib.graphics, cc, GameLib.getScreenWidth() >> 1, (GameLib.getScreenHeight() >> 1) + 5 - 20, 3);
                           }
                        }

                        if (bC || GameLib.justResumed) {
                           ca.paintAFrame(GameLib.graphics, 13, 0, GameLib.getScreenWidth() >> 1, 192, 0, 0, 0);
                           bC = false;
                        }

                        GameLib.setClip(21, 184, var23, 16);
                        ca.paintAFrame(GameLib.graphics, 14, 0, GameLib.getScreenWidth() >> 1, 192, 0, 0, 0);
                        GameLib.setClip(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
                     }
                  }
               }
               break;
            case 5:
            case 8:
            case 9:
            case 12:
            case 16:
            case 17:
            case 20:
            default:
               new StringBuffer().append("State [").append(k).append("] is undefined.").toString();
               break;
            case 6:
               int var40 = var1;
               F[0].setLineSpacing(5);
               if (var40 == 0) {
                  if (bF == 1) {
                     a(0, 0, true);
                     bF = 0;
                  }

                  a(0, aU, 5);
                  if (!F()) {
                     b(91, true);
                  }

                  if ((bt & 1) == 0) {
                     b(152, true);
                  }

                  b(-1, 39, false);
                  bN = false;
                  ce = 1;
                  cf = 0L;
                  ch = true;
                  M();
                  aQ = true;
               }

               if (var40 == 3) {
                  aH[0] = aK;
                  aQ = false;
               }

               if (var40 == 1) {
                  if (s(5)) {
                     B = 7;
                     aj = 7;
                     bt = 127;
                  }

                  if (bd) {
                     bd = false;
                     cf = 0L;
                     ce = 1;
                     if (bf == 64 && bh == 1) {
                        GameLib.requestExit();
                        break;
                     }

                     if (bf == 87 && bh == 1) {
                        E();
                        B = 0;
                        C();
                        w(24);
                        break;
                     }
                  } else {
                     y();
                     if (a(49184, false)) {
                        if ((aJ[aK] & 268435455) == 69) {
                           if (F()) {
                              aO = 2;
                              c(87, 0, true);
                           } else {
                              aO = 4;
                              ax = 24;
                              B = 0;
                              aj = 0;
                           }
                        } else if ((aJ[aK] & 268435455) == 72) {
                           aO = 4;
                           ax = 7;
                           ay = 6;
                           aH[2] = 0;
                        } else if ((aJ[aK] & 268435455) == 73) {
                           aO = 4;
                           ax = 15;
                           ay = 6;
                        } else if ((aJ[aK] & 268435455) == 75) {
                           aO = 4;
                           ax = 14;
                        } else if ((aJ[aK] & 268435455) == 91) {
                           aO = 4;
                           ax = 10;
                        } else if ((aJ[aK] & 268435455) == 77) {
                           aO = 2;
                           c(64, 0, true);
                        } else if ((aJ[aK] & 268435455) == 152) {
                           aO = 4;
                           ax = 21;
                        }
                     }
                  }

                  b(true);
               }

               if (var40 == 2) {
                  if (bd && bf == 64 && bh == 1) {
                     GameLib.requestExit();
                  } else if (ch || GameLib.justResumed) {
                     N();
                     if (!bc) {
                        ca.paintAFrame(GameLib.graphics, 0, 0, GameLib.getScreenWidth() >> 1, 0, 0, 0, 0);
                        F[0].setPalette(0);
                        Sprite var109 = F[0];
                        byte var42 = 68;
                        var109.drawString(GameLib.graphics, GameLib.getText(68).toUpperCase(), GameLib.getScreenWidth() >> 1, 8, 3);
                        a(GameLib.graphics, 114);
                        ca.paintAFrame(GameLib.graphics, 1, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight(), 0, 0, 0);
                        GameLib.setClip(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
                     }

                     ch = false;
                  }
               }
               break;
            case 7:
               int var43 = var1;
               if (var43 == 0) {
                  bG = 0;
                  b(41, 39, false);
                  ch = true;
               }

               if (var43 == 3) {
                  C();
               }

               if (var43 == 1) {
                  byte var45 = 1;
                  if (ay == 11 || !F()) {
                     var45 = 0;
                  }

                  if (bd) {
                     bd = false;
                     cf = 0L;
                     ce = 1;
                     if (bf == 87 && bh == 1) {
                        E();
                        C();
                        aH[0] = 1;
                        byte var46 = 88;
                        String var47 = GameLib.getText(88).toUpperCase();
                        be = 0;
                        bf = -1;
                        bg = var47;
                        cc = F[0].wrapText(bg, 156);
                        F[0].measureText(cc);
                        bj = Sprite.getTextHeight();
                        ch = true;
                        bc = true;
                     }
                  } else {
                     if (a(1028, false)) {
                        if (--bG < 0) {
                           bG = var45;
                        }

                        ch = true;
                     }

                     if (a(2304, false)) {
                        if (++bG > var45) {
                           bG = 0;
                        }

                        ch = true;
                     }

                     if (a(65536, false)) {
                        aO = 4;
                        if ((ax = ay) == 6 && !v(0)) {
                           a(0, 0, true);
                        }
                     }

                     switch (bG) {
                        case 0:
                           if (a(8256, false) || a(4112, false) || a(49184, false)) {
                              bs = !bs;
                              ch = true;
                              if (bs) {
                                 a(1, 1, false);
                                 bF = 1;
                              } else {
                                 w();
                                 bF = 0;
                              }
                           }
                           break;
                        case 1:
                           if (a(49184, false)) {
                              aO = 2;
                              c(87, 0, true);
                              ch = true;
                           }
                     }

                     b(true);
                  }
               }

               if (var43 == 2 && (ch || GameLib.justResumed)) {
                  N();
                  if (!bc) {
                     H();
                     GameLib.setClip(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
                  }

                  ch = false;
               }
               break;
            case 10:
               int var72 = var1;
               if (var72 == 0) {
                  b(41, 39, false);
                  ce = 1;
                  cf = 0L;
                  aR = D(B);
                  aH[8] = E(B);
                  aS = D(aj);
                  z();
                  ch = true;
               }

               if (var72 == 1) {
                  this.A();
                  if (a(49184, false) && aP) {
                     B = y(aK);
                     aO = 4;
                     ax = 24;
                  }

                  if (a(65536, false)) {
                     w(6);
                  }

                  b(true);
               }

               if (var72 == 2 && (ch || GameLib.justResumed)) {
                  N();
                  B();
                  GameLib.setClip(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
                  ch = false;
               }
               break;
            case 11:
               int var48 = var1;
               if (var48 == 0) {
                  a(5, aV, 5);
                  if (bs) {
                     aJ[2] = 224;
                  }

                  b(41, 39, false);
                  w();
                  ce = 1;
                  cf = 0L;
                  ch = true;
                  aQ = true;
               }

               if (var48 == 3) {
                  if (aa == 13 || aa == 4) {
                     aK = 0;
                     bW = false;
                     aQ = false;
                  }

                  aH[5] = aK;
               }

               if (var48 == 1) {
                  if (bd) {
                     bd = false;
                     cf = 0L;
                     ce = 1;
                     if (bf == 94 && bh == 1) {
                        aw = 2;
                        ax = 6;
                        bF = 1;
                        w(4);
                        break;
                     }

                     if ((bf == 93 || bf == 95) && bh == 1) {
                        cz = null;
                        dK = 0L;
                        t(0);
                        w(13);
                        break;
                     }

                     if (bf == 64 && bh == 1) {
                        GameLib.requestExit();
                        break;
                     }
                  } else {
                     y();
                     if (a(49184, false)) {
                        if ((aJ[aK] & 268435455) == 92) {
                           r(-1);
                           dR = true;
                           dV = true;
                           w(13);
                           break;
                        }

                        if ((aJ[aK] & 268435455) == 93) {
                           aO = 2;
                           c(95, 0, true);
                        } else if ((aJ[aK] & 268435455) == 224 || (aJ[aK] & 268435455) == 223) {
                           ch = true;
                           if (bs = !bs) {
                              aJ[2] = 224;
                              a(1, 1, false);
                           } else {
                              w();
                              aJ[2] = 223;
                           }
                        } else if ((aJ[aK] & 268435455) == 73) {
                           aO = 4;
                           ax = 15;
                           ay = 11;
                        } else if ((aJ[aK] & 268435455) == 68) {
                           aO = 2;
                           c(94, 0, true);
                        } else if ((aJ[aK] & 268435455) == 77) {
                           aO = 2;
                           c(64, 0, true);
                        }
                     } else if (a(65536, false)) {
                        dR = true;
                        dV = true;
                        w(13);
                        break;
                     }

                     b(true);
                  }
               }

               if (var48 == 2) {
                  if (bd) {
                     if (bf == 64 && bh == 1) {
                        GameLib.requestExit();
                        break;
                     }

                     if (bf == 95 && bh == 1) {
                        break;
                     }
                  }

                  if (ch || GameLib.justResumed || ci) {
                     if (ch) {
                        G();
                     }

                     b(41, 39, false);
                     if (!bc) {
                        GameLib.graphics.setColor(11857407);
                        GameLib.fillRect(20, 25, GameLib.getScreenWidth() - 40, GameLib.getScreenHeight() - 51);
                        GameLib.graphics.setColor(0);
                        GameLib.fillRect(0, 0, GameLib.getScreenWidth(), 16);
                        GameLib.fillRect(0, GameLib.getScreenHeight() - 16, GameLib.getScreenWidth(), 16);
                        ca.paintAFrame(GameLib.graphics, 0, 0, GameLib.getScreenWidth() >> 1, 0, 0, 0, 0);
                        F[0].setPalette(0);
                        Sprite var108 = F[0];
                        byte var50 = 89;
                        var108.drawString(GameLib.graphics, GameLib.getText(89).toUpperCase(), GameLib.getScreenWidth() >> 1, 8, 3);
                        a(GameLib.graphics, 114);
                        GameLib.setClip(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
                     } else {
                        GameLib.graphics.setColor(0);
                        GameLib.fillRect(0, 0, GameLib.getScreenWidth(), 16);
                     }

                     ch = false;
                     ci = false;
                  }
               }
               break;
            case 13:
               int var30 = var1;

               try {
                  if (var30 == 0) {
                     bL = 0;
                     b(-2, -1, false);
                     k(0);
                     l(0);
                     aw = 5;
                  }

                  if (var30 == 1) {
                     if (frameCounter % 2 == 0) {
                        o();
                     }

                     if (W) {
                        X();
                     }

                     switch (ag) {
                        case 0:
                           c(false);
                           break;
                        case 1:
                           cameraX = dg >> 8;
                           cameraY = cameraY + L((dh >> 8) - cameraY);
                     }

                     if (!n(B) && !o(B)) {
                        cameraX = c(cameraX, cameraMinX, cameraMaxX);
                     }

                     cameraY = c(cameraY, x, v);
                     Entity.setLayerScroll(0, cameraX, cameraY);
                     Entity.setLayerScroll(1, cameraX, cameraY);
                     updateRect[0] = cameraX << 8;
                     updateRect[1] = cameraY << 8;
                     updateRect[2] = cameraX + viewWidth << 8;
                     updateRect[3] = cameraY + o << 8;
                     nearRect[0] = cameraX - viewWidth * 70 / 100 << 8;
                     nearRect[1] = cameraY - viewWidth * 70 / 100 << 8;
                     nearRect[2] = cameraX + viewWidth + viewWidth * 70 / 100 << 8;
                     nearRect[3] = cameraY + o + viewWidth * 70 / 100 << 8;
                     S();
                     int var33;
                     if ((var33 = GameLib.frameCount % P) == 0) {
                        R();
                     }

                     if (a(65536, false) || GameLib.justResumed && !bW) {
                        bW = true;
                        r(-1);
                        w(11);
                     }
                  }

                  if (var30 == 2) {
                     G();
                     System.currentTimeMillis();
                  }
               } catch (Exception var94) {
                  var94.printStackTrace();
               }
               break;
            case 14:
               this.A(var1);
               break;
            case 15:
               int var51;
               if ((var51 = var1) == 0) {
                  bJ = 0;
                  bK = 0;
                  b(41, 43, false);
                  ch = true;
               }

               if (var51 == 1) {
                  if (a(65536, false)) {
                     w(ay);
                  }

                  if (a(4112, false)) {
                     if (--bJ < 0) {
                        bJ = 3;
                     }

                     ch = true;
                  }

                  if (a(8256, false) || a(49184, false)) {
                     if (++bJ > 3) {
                        bJ = 0;
                     }

                     ch = true;
                  }

                  bK = 0;
                  if (bJ > 1) {
                     bK = 1;
                  }
               }

               if (var51 == 2 && (ch || GameLib.justResumed)) {
                  N();
                  ca.paintAFrame(GameLib.graphics, 0, 0, GameLib.getScreenWidth() >> 1, 0, 0, 0, 0);
                  F[0].setPalette(0);
                  Sprite var107 = F[0];
                  byte var52 = 73;
                  var107.drawString(GameLib.graphics, GameLib.getText(73).toUpperCase(), GameLib.getScreenWidth() >> 1, 8, 3);
                  F[0].setPalette(4);
                  int var53;
                  F[0].drawString(GameLib.graphics, GameLib.getText(var53 = 183 + bK).toUpperCase(), GameLib.getScreenWidth() >> 1, 24, 3);
                  F[0].setPalette(0);
                  int var54;
                  F[0].drawMultilineString(GameLib.graphics, GameLib.getText(var54 = 185 + bJ).toUpperCase(), GameLib.getScreenWidth() >> 1, 54, 17);
                  String var55 = "( " + (bJ + 1) + " / " + 4 + " )";
                  F[0].setPalette(4);
                  F[0].drawString(GameLib.graphics, var55, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() - 20, 17);
               }
               break;
            case 18:
               int var56 = var1;
               if (var56 == 0) {
                  b(-1, 43, false);
                  ce = 1;
                  cf = 0L;
                  if (dK >= bq) {
                     bk = 5000;
                  } else if (dK < br) {
                     bk = 10000;
                  } else {
                     bk = (int)(5000L + (dK - br) / ((bq - br) / 10L) * 500L);
                  }

                  if (Actor.player.params[13] > 120) {
                     bm = 5000;
                  } else if (Actor.player.params[13] > 100 && Actor.player.params[13] <= 120) {
                     bm = 4500;
                  } else if (Actor.player.params[13] > 90 && Actor.player.params[13] <= 100) {
                     bm = 4000;
                  } else {
                     bm = 4000 - ((90 - Actor.player.params[13]) / 10 + 1) * 500;
                  }

                  if (bm < 0) {
                     bm = 0;
                  }

                  if ((bl = C * 300 + D * 200) > 10000) {
                     bl = 10000;
                  }

                  if ((bn = bk + bl + bm) >= 17000) {
                     bo = 4;
                  } else if (bn >= 10000 && bn < 17000) {
                     bo = 3;
                  } else if (bn >= 5000 && bn < 10000) {
                     bo = 2;
                  } else {
                     bo = 1;
                  }

                  boolean var58 = false;
                  if (bo > bw[B]) {
                     bw[B] = bo;
                     var58 = true;
                  }

                  if (var58) {
                     C();
                  }

                  ch = true;
                  a(0, 2, false);
               }

               if (var56 == 1) {
                  if (a(32768, false)) {
                     this.I();
                     L();
                     bL = 1;
                  } else if (a(65536, false) && aF != -1) {
                     aw = 2;
                     ax = 6;
                     w(4);
                     bF = 1;
                     if (!bN && B == aj && aj < 7) {
                        aj++;
                        C();
                     }
                  }

                  b(true);
               }

               if (var56 == 2 && (ch || GameLib.justResumed)) {
                  G();
                  int var59 = (int)(GameLib.getScreenWidth() * cf / 300L);
                  GameLib.setClip(GameLib.getScreenWidth() - var59 >> 1, 0, var59, GameLib.getScreenHeight());
                  if (bL != 1) {
                     GameLib.graphics.setColor(0);
                     GameLib.fillRect(0, 0, GameLib.getScreenWidth(), 16);
                     GameLib.fillRect(0, GameLib.getScreenHeight() - 16, GameLib.getScreenWidth(), 16);
                     z(11857407);
                     e(0, 62, 176, 96);
                     ca.paintAFrame(GameLib.graphics, 2, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
                     ca.paintAFrame(GameLib.graphics, 3, 0, GameLib.getScreenWidth() >> 1, (GameLib.getScreenHeight() >> 1) - 20, 0, 0, 0);
                     Sprite var102 = F[0];
                     short var60 = 155;
                     var102.drawMultilineString(GameLib.graphics, GameLib.getText(155).toUpperCase(), GameLib.getScreenWidth() >> 1, 64, 3);
                     var102 = F[0];
                     short var61 = 156;
                     var102.drawString(GameLib.graphics, GameLib.getText(156).toUpperCase(), 10, 90, 4);
                     var102 = F[0];
                     short var62 = 157;
                     var102.drawString(GameLib.graphics, GameLib.getText(157).toUpperCase(), 10, 106, 4);
                     var102 = F[0];
                     short var63 = 158;
                     var102.drawString(GameLib.graphics, GameLib.getText(158).toUpperCase(), 10, 122, 4);
                     var102 = F[0];
                     short var64 = 159;
                     var102.drawString(GameLib.graphics, GameLib.getText(159).toUpperCase(), 10, 138, 4);
                     F[0].drawString(GameLib.graphics, "" + bk, (GameLib.getScreenWidth() >> 1) + 20, 90, 4);
                     F[0].drawString(GameLib.graphics, "" + bl, (GameLib.getScreenWidth() >> 1) + 20, 106, 4);
                     F[0].drawString(GameLib.graphics, "" + bm, (GameLib.getScreenWidth() >> 1) + 20, 122, 4);
                     F[0].drawString(GameLib.graphics, "" + bn, (GameLib.getScreenWidth() >> 1) + 20, 138, 4);
                     F[0].setPalette(4);
                     F[0].drawString(GameLib.graphics, "" + bp[4 - bo], (GameLib.getScreenWidth() >> 1) + 20 + 50, 138, 4);
                  }

                  GameLib.setColor(0);
                  GameLib.fillRect(0, GameLib.getScreenHeight() - 20, GameLib.getScreenWidth(), 20);
                  ch = false;
               }
               break;
            case 19:
               int var65 = var1;
               if (var65 == 0) {
                  b(-1, 39, false);
                  ce = 1;
                  cf = 0L;
                  ch = true;
                  aO = 2;
                  StringBuffer var99 = new StringBuffer();
                  short var67 = 160;
                  var99 = var99.append(GameLib.getText(160).toUpperCase()).append("       ");
                  byte var68 = 93;
                  String var101 = var99.append(GameLib.getText(93).toUpperCase()).append("? ").toString();
                  boolean var69 = false;
                  boolean var70 = false;
                  String var71 = var101;
                  be = 1;
                  bi = false;
                  bf = -1;
                  bg = var71;
                  bh = 0;
                  cc = F[0].wrapText(bg, 156);
                  F[0].measureText(cc);
                  bj = Sprite.getTextHeight();
                  ch = true;
               }

               if (var65 == 1) {
                  if (bd) {
                     bd = false;
                     cf = 0L;
                     ce = 1;
                     if (bh == 1) {
                        cz = null;
                        dK = 0L;
                        t(0);
                        w(13);
                        break;
                     }

                     if (bh == 0) {
                        aw = 2;
                        ax = 6;
                        w(4);
                        bF = 1;
                     }
                  }

                  b(true);
               }

               if (var65 == 2 && (ch || GameLib.justResumed)) {
                  G();
                  ch = false;
               }
               break;
            case 21:
               this.B(var1);
               break;
            case 22:
               C(var1);
               break;
            case 23:
               int var74 = var1;
               if (var74 == 0) {
                  a(0, aX, 5);
                  b(-1, 39, false);
                  M();
                  this.bO = a(bP);
                  if (this.bO >= 0) {
                     C();
                  }

                  ce = 1;
                  cf = 0L;
                  ch = true;
               }

               if (var74 == 1) {
                  if (bd) {
                     bd = false;
                     cf = 0L;
                     ce = 1;
                     if (bf == 95 && bh == 1) {
                        ax = 13;
                        aw = 1;
                        w(4);
                        w(4);
                        break;
                     }

                     if (bf == 94 && bh == 1) {
                        w(6);
                        bN = false;
                        break;
                     }
                  } else {
                     y();
                     if (a(49184, false)) {
                        if ((aJ[aK] & 268435455) == 214) {
                           aO = 4;
                           ax = 21;
                        } else if ((aJ[aK] & 268435455) == 215) {
                           aO = 2;
                           c(95, 0, true);
                        } else if ((aJ[aK] & 268435455) == 216) {
                           aO = 2;
                           c(94, 0, true);
                        }
                     }
                  }

                  b(true);
               }

               if (var74 == 2 && (ch || GameLib.justResumed) && (!bd || bf != 95 || bh != 1)) {
                  N();
                  if (!bc) {
                     N();
                     ca.paintAFrame(GameLib.graphics, 0, 0, GameLib.getScreenWidth() >> 1, 0, 0, 0, 0);
                     short var76 = 204;
                     if (dW) {
                        var76 = 205;
                     }

                     F[0].drawString(GameLib.graphics, GameLib.getText(var76).toUpperCase(), GameLib.getScreenWidth() >> 1, 8, 3);
                     F[0].setPalette(1);
                     StringBuffer var97 = new StringBuffer();
                     short var78 = 206;
                     String var79 = var97.append(GameLib.getText(206).toUpperCase()).append("    ").append(c(bP)).toString();
                     F[0].drawString(GameLib.graphics, var79, GameLib.getScreenWidth() >> 1, 48, 3);
                     String var82;
                     if (!dW && this.bO >= 0) {
                        var97 = new StringBuffer();
                        short var80 = 207;
                        int var81;
                        var82 = var97.append(GameLib.getText(207).toUpperCase())
                           .append("    ")
                           .append(GameLib.getText(var81 = 209 + this.bO).toUpperCase())
                           .toString();
                     } else {
                        short var83 = 222;
                        var82 = GameLib.getText(222).toUpperCase();
                     }

                     F[0].drawString(GameLib.graphics, var82, GameLib.getScreenWidth() >> 1, 78, 3);
                     a(GameLib.graphics, 152);
                     GameLib.setClip(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
                  }

                  ch = false;
               }
               break;
            case 24:
               int var84 = var1;
               if (var84 == 0) {
                  int var86;
                  cc = GameLib.getText(var86 = 171 + B).toUpperCase();
                  cc = F[0].wrapText(cc, GameLib.getScreenWidth() - 10);
                  F[0].measureText(cc);
                  cd = Sprite.getTextHeight();
                  F[0].setLineSpacing(5);
                  b(-1, -1, false);
                  au = GameLib.getScreenHeight() - 28;
                  M();
                  ch = true;
                  C();
               }

               if (var84 == 1) {
                  byte var87 = 1;
                  if (a(16416, false)) {
                     aO = 1;
                     ax = 13;
                     aw = 1;
                  } else if (a(2304, true)) {
                     var87 = 2;
                  } else if (a(1028, true)) {
                     var87 = -1;
                  }

                  if (au + cd > 28) {
                     au -= var87;
                  } else {
                     au = GameLib.getScreenHeight() - 28;
                  }

                  if (cd <= GameLib.getScreenHeight() - 56) {
                     au = GameLib.getScreenHeight() >> 1;
                  }

                  b(true);
               }

               if (var84 == 2) {
                  N();
                  if ((System.currentTimeMillis() & 512L) != 0L) {
                     byte var88 = 63;
                     this.a(0, 0, GameLib.getText(63).toUpperCase(), GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() - 18, 3);
                  }

                  ca.paintAFrame(GameLib.graphics, 0, 0, GameLib.getScreenWidth() >> 1, 0, 0, 0, 0);
                  int var89;
                  F[0].drawString(GameLib.graphics, GameLib.getText(var89 = aW[B]).toUpperCase(), GameLib.getScreenWidth() >> 1, 8, 3);
                  GameLib.setClip(0, 28, GameLib.getScreenWidth(), GameLib.getScreenHeight() - 56);
                  F[0].setPalette(4);
                  int var10001 = GameLib.getScreenHeight() - 56;
                  F[0].drawString(GameLib.graphics, cc, GameLib.getScreenWidth() >> 1, au, 3);
                  GameLib.setClip(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
               }
               break;
            case 25:
               this.F(var1);
               break;
            case 26:
               int var90;
               if ((var90 = var1) == 0) {
                  b(-1, 44, true);
                  dX = false;
                  M();
               }

               if (var90 == 1 && dX) {
                  w(14);
               }

               if (var90 == 2) {
                  GameLib.setClip(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
                  if (cb != null) {
                     cb.paintAFrame(GameLib.graphics, 1, 0, 88, 110, 0, 0, 0);
                  }

                  Sprite var10000 = F[0];
                  short var91 = 182;
                  String var92 = var10000.wrapText(GameLib.getText(182).toUpperCase(), GameLib.getScreenWidth() - 40);
                  F[0].drawMultilineString(GameLib.graphics, var92, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 3);
                  if (a(32768, false)) {
                     dX = true;
                  }
               }
         }

         U();
      } catch (Exception var96) {
      }
   }

   private static boolean x() {
      if (az && aA) {
         w(ax);
         az = false;
         ax = -1;
         return true;
      } else {
         return false;
      }
   }

   private static Sprite a(int var0, int var1, boolean var2, boolean var3) {
      return b(null, var0, var1, var2, var3);
   }

   private static Sprite a(Sprite var0, int var1, int var2, boolean var3, boolean var4) {
      return b(var0, var1, var2, var3, var4);
   }

   private static Sprite b(Sprite var0, int var1, int var2, boolean var3, boolean var4) {
      if (var0 == null) {
         var0 = new Sprite();
      }

      byte[] var5 = GameLib.readPackEntry(var1);
      var0.load(var5, 0);

      for (int var6 = 0; var2 >> var6 != 0; var6++) {
         if ((var2 >> var6 & 1) != 0) {
            if (var3) {
               var0.buildImageCache(var6, 0, -1, -1);
            } else {
               var0.useImageCachePool(1);
            }
         }
      }

      if (var3 && var4) {
         var0.freeModuleData();
      }

      return var0;
   }

   private static void b(int var0, int var1, boolean var2) {
      aE = var1;
      aF = var0;
      aG = var2;
   }

   private static void a(Graphics var0) {
      if (bz <= 0) {
         if (F[0] != null) {
            F[0].setPalette(0);
            if (aE != -1) {
               if (aE == -2) {
                  GameLib.setColor(16777215);
                  GameLib.fillTriangle(0, GameLib.getScreenHeight() - 10 + 1, 10, GameLib.getScreenHeight() - 10 + 1, 5, GameLib.getScreenHeight() - 1);
               } else {
                  if (ca != null && (k != 6 || bc)) {
                     ca.paintAFrame(var0, 4, 0, 0, GameLib.getScreenHeight(), 0, 0, 0);
                  }

                  Sprite var10000 = F[0];
                  int var1 = aE;
                  var10000.drawString(var0, GameLib.getText(aE).toUpperCase(), 4, GameLib.getScreenHeight() - 5, 36);
               }
            }

            if (aF != -1 && aF != -2) {
               if (ca != null && (k != 6 || bc)) {
                  ca.paintAFrame(var0, 5, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight(), 0, 0, 0);
               }

               Sprite var3 = F[0];
               int var2 = aF;
               var3.drawString(var0, GameLib.getText(aF).toUpperCase(), GameLib.getScreenWidth() - 4, GameLib.getScreenHeight() - 5, 40);
            }
         }
      }
   }

   private static void a(int var0, int[] var1, int var2) {
      aI = var1;
      aM = var1.length;

      for (int var3 = 0; var3 < aM; var3++) {
         aJ[var3] = var1[var3];
      }

      byte var4 = 5;
      aL = 0;
      aN = var4;
      if ((aK = var0 < 0 ? 0 : aH[var0]) > aM) {
         aK = 0;
      }

      if (aK > aN - 1) {
         aL = aK - (aN - 1);
      }
   }

   private static void b(int var0, boolean var1) {
       boolean var2 = false;
       for (int var3 = 0; var3 < aM; var3++) {
           if (aJ[var3] == var0) {
               aJ[var3] |= -2147483648;
               var2 = true;
           }
           if (var2) {
               aJ[var3] = aJ[var3 + 1];
           }
       }
       if (var2) {
           aM--;
           if (aK > aM) {
               aK = 0;
           }
           if (aK > aN - 1) {
               aL = aK - (aN - 1);
           }
       }
   }

   private static void y() {
      aP = false;

      for (int var0 = 0; var0 < aM; var0++) {
         if ((aJ[var0] & -2147483648) != Integer.MIN_VALUE) {
            aP = true;
            break;
         }
      }

      if (!aP) {
          return;
      }
      if (a(1028, false)) {
            do {
               if (--aK < aL) {
                  aL--;
               }

               if (aK < 0) {
                  aK = aM - 1;
                  aL = 0 > aM - aN ? 0 : aM - aN;
               }
            } while ((aJ[aK] & -2147483648) == Integer.MIN_VALUE);

            ch = true;
            if (k == 11) {
               ch = false;
               ci = true;
            }
         }
      if (a(2304, false)) {
            do {
               if (++aK > aL + aN - 1) {
                  aL++;
               }

               if (aK == aM) {
                  aK = 0;
                  aL = 0;
               }
            } while ((aJ[aK] & -2147483648) == Integer.MIN_VALUE);

            ch = true;
            if (k == 11) {
               ch = false;
               ci = true;
            }
         }
   }

   private static boolean b(boolean var0) {
      if (aO != 0 && ce == 0) {
         ce = -1;
      }

      if (ce > 0) {
         cf = cf + GameLib.frameDeltaMs;
         ch = true;
         if (cf > 300L) {
            cf = 300L;
            ce = 0;
            return true;
         }
      } else if (ce < 0) {
         cf = cf - GameLib.frameDeltaMs;
         ch = true;
         if (cf <= 0L) {
            cf = 0L;
            ce = 0;
            if (aO == 4) {
               w(ax);
            } else if (aO == 1) {
               w(4);
            } else if (aO == 2) {
               bc = true;
               ce = 1;
            } else if (aO == 3) {
               bc = false;
               ce = 1;
            }

            aO = 0;
            return true;
         }
      }

      return false;
   }

   private static void a(Graphics var0, int var1) {
      if (aQ) {
         bZ.paintAFrame(var0, 17, 0, GameLib.getScreenWidth() >> 1, 30, 0, 0, 0);
         bZ.paintAFrame(var0, 15, 0, GameLib.getScreenWidth() >> 1, 188, 0, 0, 0);
         if (a(2304, false)) {
            bZ.paintAFrame(var0, 16, 0, GameLib.getScreenWidth() >> 1, 188, 0, 0, 0);
         }

         if (a(1028, false)) {
            bZ.paintAFrame(var0, 18, 0, GameLib.getScreenWidth() >> 1, 30, 0, 0, 0);
         }
      }

      int var2 = var1 - ((aM < aN ? aM : aN) - 1) * 15;
      byte var3 = 0;

      for (int var4 = 0; var4 < (aM < aN ? aM : aN); var4++) {
         int var5;
         if ((var5 = (aL + var4) % aM) >= 0) {
            String var10000;
            if (aI != null) {
               var10000 = GameLib.getText(aJ[var5] & 268435455).toUpperCase();
            } else {
               StringBuffer var13 = new StringBuffer();
               boolean var7 = false;
               var10000 = var13.append(GameLib.getText(0).toUpperCase()).append(" ").append(var5 + 1).toString();
            }

            String var8 = var10000;
            F[0].measureText(var8.toUpperCase());
            byte var9 = 6;
            if (k == 10) {
               var9 = 9;
               var3 = 25;
            } else if (k == 21) {
               var9 = 19;
               var3 = 38;
            }

            byte var10 = 0;
            int var11;
            if ((aJ[var5] & -2147483648) == Integer.MIN_VALUE) {
               var11 = var9 + 2;
               F[0].setPalette(2);
            } else if (var4 + aL == aK) {
               if ((aJ[var5] & 268435455) == 70) {
                  F[0].setPalette(6);
               } else {
                  F[0].setPalette(1);
               }

               var11 = var9;
               if (frameCounter % 2 == 1 && aO != 0) {
                  var10 = 1;
               }
            } else {
               if ((aJ[var5] & 268435455) == 70) {
                  F[0].setPalette(6);
               } else {
                  F[0].setPalette(0);
               }

               var11 = var9 + 1;
            }

            ca.paintAFrame(var0, var11, var10, GameLib.getScreenWidth() >> 1, var2 - 15, 0, 0, 0);
            F[0].drawString(var0, var8.toUpperCase(), (GameLib.getScreenWidth() >> 1) - var3, var2 - 5, 3);
            if (k == 10) {
               Sprite var14 = F[0];
               short var12 = 159;
               var14.drawString(var0, GameLib.getText(159).toUpperCase(), (GameLib.getScreenWidth() >> 1) + 15, var2 - 5, 3);
               if (bw[y(var4)] != 0) {
                  if (var4 + aL != aK) {
                     F[0].setPalette(4);
                  } else {
                     F[0].setPalette(0);
                  }

                  F[0].drawString(var0, bp[4 - bw[y(var4)]], (GameLib.getScreenWidth() >> 1) + 40, var2 - 5, 3);
               }
            } else if (k == 21) {
               F[0].drawString(var0, c(bx[y(var4 + aL) * 5]), (GameLib.getScreenWidth() >> 1) + 15, var2 - 5, 3);
            }
         }

         var2 += 30;
      }
   }

   private static void z() {
      int var0 = aj;
      if (k == 21) {
         a(9, bb[aR], 5);
         var0 = ak;
      } else {
         a(8, bb[aR], 5);
      }

      for (int var1 = 0; var1 < bb[aR].length; var1++) {
         if (y(var1) > var0) {
            b(bb[aR][var1], true);
         }
      }
   }

   private void A() {
      int var1 = aS <= 2 && aS >= 0 ? aS : 2;
      if (a(4112, false)) {
         if (--aR < 0) {
            aR = var1;
         }

         if (k == 21) {
            aH[9] = 0;
         } else {
            aH[8] = 0;
         }

         z();
         ch = true;
      }

      if (a(8256, false)) {
         if (++aR > var1) {
            aR = 0;
         }

         if (k == 21) {
            aH[9] = 0;
         } else {
            aH[8] = 0;
         }

         z();
         ch = true;
      }

      y();
   }

   private static int y(int var0) {
      int var1 = 0;

      for (int var2 = 0; var2 < aR; var2++) {
         var1 += bb[var2].length;
      }

      int var3;
      return var3 = var1 + var0;
   }

   private static void B() {
      int var0 = aS <= 2 && aS >= 0 ? aS : 2;
      z(11857407);
      e(0, 58, GameLib.getScreenWidth(), 125);

      for (int var1 = 0; var1 <= var0; var1++) {
         if (var1 != aR) {
            b(var1 * 40, 38, var1);
         }
      }

      b(aR * 40, 36, aR);
      ca.paintAFrame(GameLib.graphics, 2, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
      ca.paintAFrame(GameLib.graphics, 3, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
      F[0].setPalette(0);
      int var2;
      F[0]
         .drawString(GameLib.graphics, GameLib.getText(var2 = 166 + aR).toUpperCase(), GameLib.getScreenWidth() >> 1, (GameLib.getScreenHeight() >> 1) - 46, 3);
      a(GameLib.graphics, (GameLib.getScreenHeight() >> 1) - -20);
   }

   private static void b(int var0, int var1, int var2) {
      GameLib.graphics.setColor(aT[var2]);
      GameLib.graphics.fillRect(var0 + 1, var1 + 3, 43, 17);
      ca.paintAFrame(GameLib.graphics, 12, 0, var0, var1, 0, 0, 0);
      StringBuffer var10000 = new StringBuffer();
      short var3 = 161;
      String var4 = var10000.append(GameLib.getText(161).toUpperCase()).append(var2 + 1).toString();
      F[0].setPalette(0);
      F[0].drawString(GameLib.graphics, var4, var0 + 7, var1 + 8, 0);
   }

   private static void c(int var0, int var1, boolean var2) {
      be = 1;
      bi = var2;
      bf = var0;
      bg = GameLib.getText(var0).toUpperCase();
      bh = var1;
      cc = F[0].wrapText(bg, 156);
      F[0].measureText(cc);
      bj = Sprite.getTextHeight();
      ch = true;
   }

   private static void z(int var0) {
      GameLib.graphics.setColor(var0 & 16777215);
   }

   private static void e(int var0, int var1, int var2, int var3) {
      int var4 = GameLib.getClipX();
      int var5 = GameLib.getClipY();
      int var6 = GameLib.getClipWidth();
      int var7 = GameLib.getClipHeight();
      GameLib.fillRect(
         var0 > var4 ? var0 : var4,
         var1 > var5 ? var1 : var5,
         (var0 + var2 < var4 + var6 ? var0 + var2 : var4 + var6) - (var0 > var4 ? var0 : var4),
         (var1 + var3 < var5 + var7 ? var1 + var3 : var5 + var7) - (var1 > var5 ? var1 : var5)
      );
      GameLib.setClip(var4, var5, var6, var7);
   }

   private static void C() {
      try {
         byte[] var0 = new byte[203];
         RecordStore var1 = RecordStore.openRecordStore("sn", true);
         int var2 = 0;
         var2++;
         var0[0] = (byte)(bu ? 1 : 0);
         var2++;
         var0[1] = (byte)(bv ? 1 : 0);
         var2++;
         var0[2] = (byte)(bs ? 1 : 0);
         var2++;
         var0[3] = (byte)an;
         var2++;
         var0[4] = (byte)am;
         var2++;
         var0[5] = 0;
         var2++;
         var0[6] = (byte)(ai ? 1 : 0);
         var2++;
         var0[7] = (byte)B;
         var2++;
         var0[8] = (byte)aj;
         var2++;
         var0[9] = (byte)bt;

         for (int var3 = 0; var3 < 8; var3++) {
            var0[var2++] = (byte)bw[var3];
            var0[var2++] = (byte)(bw[var3] >> 8 & 0xFF);
            var0[var2++] = (byte)(bw[var3] >> 16 & 0xFF);
            var0[var2++] = (byte)(bw[var3] >> 24);
         }

         for (int var4 = 0; var4 < 40; var4++) {
            var0[var2++] = (byte)bx[var4];
            var0[var2++] = (byte)(bx[var4] >> 8 & 0xFF);
            var0[var2++] = (byte)(bx[var4] >> 16 & 0xFF);
            var0[var2++] = (byte)(bx[var4] >> 24);
         }

         var0[var2] = (byte)ah;
         var1.setRecord(1, var0, 0, 203);
      } catch (Exception var6) {
         var6.printStackTrace();
      }
   }

   private static void D() {
      try {
         byte[] var0 = new byte[203];
         RecordStore var1;
         if ((var1 = RecordStore.openRecordStore("sn", true)) != null && var1.getNumRecords() > 0) {
            var1.getRecord(1, var0, 0);
            int var2 = 0;
            var2++;
            bu = (var0[0] & 255) != 0;
            var2++;
            bv = (var0[1] & 255) != 0;
            var2++;
            bs = (var0[2] & 255) != 0;
            var2++;
            an = var0[3];
            var2++;
            am = var0[4];
            var2++;
            var2++;
            ai = (var0[6] & 255) != 0;
            var2++;
            B = var0[7];
            var2++;
            aj = var0[8] & 255;
            var2++;
            bt = var0[9] & 255;

            for (int var3 = 0; var3 < 8; var3++) {
               bw[var3] = (var0[var2++] & 255) + ((var0[var2++] & 255) << 8) + ((var0[var2++] & 255) << 16) + ((var0[var2++] & 255) << 24);
            }

            for (int var4 = 0; var4 < 40; var4++) {
               bx[var4] = (var0[var2++] & 255) + ((var0[var2++] & 255) << 8) + ((var0[var2++] & 255) << 16) + ((var0[var2++] & 255) << 24);
            }

            ah = var0[var2] & 255;
         } else {
            var1.addRecord(var0, 0, 203);
         }

         var1.closeRecordStore();
      } catch (Exception var6) {
         var6.printStackTrace();
      }
   }

   private static void E() {
      B = -1;
      aj = 0;
      ah = -1;
      ak = 0;
      aR = 0;
      ai = false;

      for (int var0 = 0; var0 < bw.length; var0++) {
         bw[var0] = 0;
      }

      for (int var1 = 0; var1 < bx.length; var1++) {
         bx[var1] = 0;
      }

      bt = 0;
   }

   private static boolean F() {
      if (B >= 0) {
          return true;
      } else {
          return false;
      }
   }

   private void a(int var1, int var2, String var3, int var4, int var5, int var6) {
      F[0].setPalette(0);
      F[0].drawString(GameLib.graphics, var3, var4, var5, 3);
   }

   private static void G() {
      if (bz == 0) {
         bz = 1;
      }

      if (bz++ >= 3 || bz <= 1) {
         bz = -1;
         GameLib.setClip(0, viewOffsetY, viewWidth, o);

         try {
            boolean var0 = false;

            for (int var1 = 0; var1 < cx; var1++) {
               Actor var2 = cw[var1];
               if (!var0 && var2.layer > -10) {
                  Entity.drawLayer(GameLib.graphics, 0, 16, 0);
                  Entity.drawLayer(GameLib.graphics, 0, 16, 1);
                  var0 = true;
               }

               var2.r();
            }

            if (!var0) {
               Entity.drawLayer(GameLib.graphics, 0, 16, 1);
            }

            if (s(1)) {
               int var3 = cameraY;
               int var4 = cameraX;
               int var5 = cameraX / 16;
               int var6 = (var3 + viewOffsetY) / 16;
               int var7 = (var4 + viewWidth) / 16;
               int var8 = (var3 + o + viewOffsetY) / 16;
               int var9 = (var5 << 4) - var4;

               for (int var10 = var5; var10 <= var7; var10++) {
                  int var11 = (var6 << 4) - var3;

                  for (int var12 = var6; var12 <= var8; var12++) {
                     int var13 = var11;
                     int var15 = e((var9 + cameraX) / 16, (var13 + cameraY) / 16);
                     GameLib.graphics.setColor(1613039);
                     GameLib.graphics.drawRect(var9, var13, 16, 16);
                     GameLib.graphics.drawString("" + var15, var9 + 8, var13 + 8, 0);
                     var11 += 16;
                  }

                  var9 += 16;
               }
            }
         } catch (Exception var45) {
            var45.printStackTrace();
         }

         if (s(1)) {
            Actor.a(GameLib.graphics);
         }

         GameLib.setClip(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
         if (!dr && k == 13) {
            bZ.paintAFrame(GameLib.graphics, 14, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
            if (dR) {
               GameLib.setColor(0);
               GameLib.fillRect(0, 0, GameLib.getScreenWidth(), viewOffsetY);
               GameLib.fillRect(0, viewOffsetY + o, GameLib.getScreenWidth(), GameLib.getScreenHeight() - viewOffsetY - o);
               if (Actor.A != null) {
                  bZ.paintAFrame(GameLib.graphics, 5, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
               } else {
                  bZ.paintAFrame(GameLib.graphics, 0, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
               }

               dR = false;
            }

            if (k == 13) {
               dK = dK + GameLib.frameDeltaMs;
            }

            if (dK > 599000L) {
               dK = 599000L;
            }

            dL = b(dK);
            GameLib.setColor(5524879);
            GameLib.fillRect(70, 7, 45, 8);
            F[0].drawString(GameLib.graphics, dL, 70, 7, 0);
            if (dQ != Actor.player.params[14] || dV) {
               GameLib.setColor(5524879);
               GameLib.fillRect(30, 5, 5, 8);
               F[0].drawString(GameLib.graphics, "" + Actor.player.params[14], 30, 5, 0);
               dQ = Actor.player.params[14];
            }

            int var17 = Math.abs(Actor.player.velX >> 8);
            int var18 = Math.abs(Actor.player.velY >> 8);
            int var19 = var17 * var17 + var18 * var18;
            if (Actor.A == null) {
               int var20;
               if ((var20 = var19 * 125 / 484) != dN || dV) {
                  bZ.paintAFrame(GameLib.graphics, 10, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
                  GameLib.graphics.setClip(38, 213, var20, 5);
                  bZ.paintAFrame(GameLib.graphics, 1, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
                  dN = var20;
               }
            } else if ((dU = var19 * 80 / 484) != dN || dV) {
               bZ.paintAFrame(GameLib.graphics, 13, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
               GameLib.graphics.setClip(38, 213, dU, 5);
               bZ.paintAFrame(GameLib.graphics, 8, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
               dN = dU;
            }

            if (Actor.player.params[13] >= 999) {
               Actor.player.params[13] = 999;
            }

            int[] var21;
            (var21 = new int[3])[0] = Actor.player.params[13] % 10;
            var21[1] = Actor.player.params[13] / 10 % 10;
            var21[2] = Actor.player.params[13] / 100;
            String var22 = "" + var21[2] + var21[1] + var21[0];
            if (!dO.equals(var22) || dV) {
               GameLib.graphics.setClip(17, GameLib.getScreenHeight() - 9, 25, 8);
               bZ.paintAFrame(GameLib.graphics, 11, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
               F[0].setPalette(0);
               F[0].drawString(GameLib.graphics, var22, 21, 212, 0);
               dO = var22;
            }

            if (Actor.A != null) {
               dU = 37 * Actor.A.params[1] / 8;
               if (B == 7 && o(B)) {
                  dU = 37 * Actor.A.params[1] / 6;
               }

               if (dU != dS || dV) {
                  GameLib.graphics.setClip(90, 207, 45, 5);
                  bZ.paintAFrame(GameLib.graphics, 5, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
                  GameLib.graphics.setClip(90 + (37 - dU), 207, 47, 5);
                  bZ.paintAFrame(GameLib.graphics, 6, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
                  dS = dU;
               }

               if ((dU = 37 * Actor.player.params[15] / 100) != dT || dV) {
                  GameLib.graphics.setClip(42, 207, 45, 5);
                  bZ.paintAFrame(GameLib.graphics, 5, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
                  GameLib.graphics.setClip(42, 207, dU, 5);
                  bZ.paintAFrame(GameLib.graphics, 7, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
                  dT = dU;
                  dV = false;
               }
            } else if ((dU = 122 * Actor.player.params[15] / 100) != dP || dV) {
               GameLib.graphics.setClip(42, GameLib.getScreenHeight() - 13, 125, 5);
               bZ.paintAFrame(GameLib.graphics, 12, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
               GameLib.graphics.setClip(42, GameLib.getScreenHeight() - 13, dU, 5);
               bZ.paintAFrame(GameLib.graphics, 2, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
               dP = dU;
               dV = false;
            }

            int var23 = 53 * Actor.player.params[20] / 20000;
            if (Actor.player.params[20] < 20000) {
               GameLib.graphics.setClip(0, 18, 55, 31);
               bZ.paintAFrame(GameLib.graphics, 3, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
               GameLib.graphics.setClip(0, 18, var23, 31);
               bZ.paintAFrame(GameLib.graphics, 4, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
            }
         }

         if (cI < cJ) {
            cG = cG == cK ? -cK : cK;
            cH = cH == cL ? -cL : cL;
            cI = cI + GameLib.frameDeltaMs;
         } else {
            cJ = 0;
            cG = 0;
            cH = 0;
         }

         if (dI != 0) {
            int var24 = dJ;
            Graphics var25 = GameLib.graphics;
            byte var26 = 21;
            Graphics var28 = GameLib.graphics;
            GameLib.graphics.setClip(0, viewOffsetY, viewWidth, o);
            if (var24 != 0) {
               if (var24 == 100) {
                  int var29 = o;
                  int var30 = viewWidth;
                  int var31 = viewOffsetY;
                  byte var32 = 0;
                  byte var33 = 21;
                  GameLib.graphics.setColor(var33);
                  GameLib.fillRect(var32, var31, var30, var29);
               } else {
                  int var34 = o;
                  int var35 = viewWidth;
                  int var36 = viewOffsetY;
                  byte var37 = 0;
                  byte var39 = 21;
                  GameLib.graphics.setClip(0, viewOffsetY, viewWidth, o);
                  z(var24 * 255 / 100 << 24 | var39 & 16777215);
                  e(var37, var36, var35, var34);
               }
            }
         }

         switch (dG) {
            case 0:
            default:
               break;
            case 1:
            case 4:
               b(-1, 154, true);
               GameLib.graphics.setColor(0);
               GameLib.graphics.setClip(0, 0, viewWidth, GameLib.getScreenHeight());
               GameLib.graphics.fillRect(0, 0, viewWidth, dH << 1);
               GameLib.graphics.fillRect(0, GameLib.getScreenHeight() - dH, viewWidth, dH << 1);
               break;
            case 2:
            case 5:
               if (dF > 0) {
                  dF--;
               } else {
                  dG = 0;
               }

               GameLib.graphics.setColor(0);
               GameLib.graphics.setClip(0, viewOffsetY, viewWidth, o);
               GameLib.graphics.fillRect(0, viewOffsetY, viewWidth, dF);
               GameLib.graphics.fillRect(0, viewOffsetY + o - dF, viewWidth, dF);
               break;
            case 3:
            case 6:
               if (dF < dH) {
                  dF++;
               } else {
                  dG = 1;
               }

               GameLib.graphics.setColor(0);
               GameLib.graphics.setClip(0, viewOffsetY, viewWidth, o);
               GameLib.graphics.fillRect(0, viewOffsetY, viewWidth, dF);
               GameLib.graphics.fillRect(0, viewOffsetY + o - dF, viewWidth, dF);
         }

         if (dr) {
            if (W && dr && (dD >= 16 || dp < 3) && !dE) {
               if (ds > 0 && dt > 0 && dy == 0) {
                  ds = ds + dw;
                  dt = dt + dx;
                  du += 18;
                  dv += 4;
               } else {
                  ds = 0;
                  dt = 0;
                  du = 176;
                  dv = 41;
               }
            } else if (dC != null) {
               dC.xFixed = dC.xFixed + dC.velX;
               dC.yFixed = dC.yFixed + dC.velY;
               dD++;
               if (dE) {
                  dC.c(true);
               }

               dC.setAnim(0, 6);
            }

            if (dD >= 16 && dE) {
               if (dC != null) {
                  b(dC);
                  dC = null;
               }

               dn = false;
               dr = false;
               df = 0;
            } else if ((dD >= 16 || dp < 3) && !dE) {
               int var10001 = dt + 3;
               int var40 = dv;
               int var41 = du;
               int var42 = var10001;
               int var43 = ds;
               GameLib.setClip(ds, var42, var41, var40);
               a(GameLib.graphics, var43, var42, var41, var40, 255);
               a(GameLib.graphics, var43 + 1, var42 + 1, var41 - 3, var40 - 3, 0);
               a(GameLib.graphics, var43 + 2, var42 + 2, var41 - 5, var40 - 5, 16777215);
               if (ds == 0 && dt == 0) {
                  int var44 = F[0].getLineSpacing();
                  F[0].setLineSpacing(var44 + 2);
                  F[0].setPalette(1);
                  F[0].drawString(GameLib.graphics, dB[dy], var43 + 6, var42 + 8, 20);
                  F[0].setLineSpacing(var44);
               }

               if (frameCounter % 4 > 1) {
                  F[0].drawString(GameLib.graphics, dA, var43 + var41 - 3, var42 + var40 - 3, 40);
               }

               GameLib.setClip(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
            }

            dR = true;
            dV = true;
            if (k != 13) {
               return;
            }

            bZ.paintAFrame(GameLib.graphics, 14, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
         }
      }
   }

   private static void H() {
      ca.paintAFrame(GameLib.graphics, 0, 0, GameLib.getScreenWidth() >> 1, 0, 0, 0, 0);
      F[0].setPalette(0);
      Sprite var10000 = F[0];
      byte var0 = 72;
      var10000.drawString(GameLib.graphics, GameLib.getText(72).toUpperCase(), GameLib.getScreenWidth() >> 1, 8, 3);
      F[0].setPalette(4);
      var10000 = F[0];
      byte var1 = 52;
      var10000.drawString(GameLib.graphics, GameLib.getText(52).toUpperCase(), GameLib.getScreenWidth() >> 1, Constants.a[0], 3);

      for (int var2 = 0; var2 <= 1; var2++) {
         String var3 = null;
         if (var2 == 0) {
            if (!bs) {
               StringBuffer var10 = new StringBuffer();
               byte var4 = 52;
               StringBuffer var11 = var10.append(GameLib.getText(52).toUpperCase()).append("  < ");
               byte var5 = 60;
               var3 = var11.append(GameLib.getText(60).toUpperCase()).append(" >").toString();
            } else {
               StringBuffer var12 = new StringBuffer();
               byte var6 = 52;
               StringBuffer var13 = var12.append(GameLib.getText(52).toUpperCase()).append("  < ");
               byte var7 = 59;
               var3 = var13.append(GameLib.getText(59).toUpperCase()).append(" >").toString();
            }
         } else if (var2 == 1) {
            byte var8 = 85;
            var3 = GameLib.getText(85).toUpperCase();
            if (ay == 11 || !F()) {
               if (!F()) {
                  bG = 0;
               }

               return;
            }
         }

         F[0].setPalette(0);
         if (var2 == bG) {
            F[0].setPalette(1);
         }

         F[0].drawString(GameLib.graphics, var3, GameLib.getScreenWidth() >> 1, Constants.b[var2], 3);
      }
   }

   public static void m(int var0) {
   }

   private static String[] d(String var0) {
      String[] var1 = new String[200];
      String var2 = "\n";
      var0.length();
      String var3 = var0;
      int var4 = 0;

      for (int var5 = 0; var5 < 200; var5++) {
         int var6;
         if ((var6 = var3.indexOf(var2)) == -1) {
            var1[var4++] = var3;
            break;
         }

         String var7 = var3.substring(0, var6);
         var3 = var3.substring(var6 + 1);
         var1[var4++] = var7;
      }

      String[] var8 = new String[var4];

      for (int var9 = 0; var9 < var4; var9++) {
         var8[var9] = var1[var9];
      }

      return var8;
   }

   private void A(int var1) {
      if (var1 == 0) {
         short var2 = 136;
         String var10000 = cc = GameLib.getText(136).toUpperCase();
         String var3 = GameLib.midlet.getAppProperty("MIDlet-Version");
         String[] var5 = new String[]{var3};
         String var6 = var10000;
         String var7 = "";
         if (var6.indexOf(37) < 0) {
            var10000 = var6;
         } else {
            int var9 = 0;
            int var21 = 0;

            do {
               if ((var21 = var6.indexOf(37, var21)) >= 0 && var21 != var6.length() - 1) {
                  if (var6.charAt(var21 + 1) != 's') {
                     new StringBuffer().append("Invalid string format pattern '").append(var6).append("'").toString();
                  }

                  int var11;
                  if ((var11 = var6.charAt(var21 + 2) - '0') >= 0 && var11 <= 9) {
                     String var12 = var7 + var6.substring(var9, var21);
                     var7 = var12 + var5[var11];
                     var21 = var9 = var21 + 3;
                  } else {
                     var21++;
                  }
               } else {
                  var7 = var7 + var6.substring(var9);
                  var21 = -1;
               }
            } while (var21 >= 0);

            var10000 = var7;
         }

         cc = var10000;
         bI = d(var10000);
         dX = false;
         if (false) {
            b(-1, 43, false);
         } else {
            b(41, -1, false);
         }

         F[0].measureText(cc);
         cd = Sprite.getTextHeight();
         F[0].setLineSpacing(5);
         au = GameLib.getScreenHeight() - 28;
         ch = true;
         this.bH = false;
      }

      if (var1 == 1) {
         boolean var13 = false;
         byte var14 = 2;
         if (a(65536, false) && !dX) {
            aO = 4;
            ax = 6;
            if (!v(0)) {
               a(0, 0, true);
            }

            w(6);
            bI = null;
         } else if (a(2304, true)) {
            var14 = 4;
         } else if (a(1028, true)) {
            var14 = -2;
         } else if (dX && a(32768, false)) {
            this.bH = true;
         }

         if (au + cd + 400 > 28) {
            au -= var14;
         } else {
            au = GameLib.getScreenHeight() - 28;
         }

         b(true);
      }

      if (var1 == 2) {
         if (ch || GameLib.justResumed) {
            GameLib.setClip(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
            GameLib.setColor(0);
            GameLib.fillRect(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
         }

         if (this.bH) {
            GameLib.setClip(0, 28, GameLib.getScreenWidth(), GameLib.getScreenHeight() - 56);
            GameLib.fillRect(0, 28, GameLib.getScreenWidth(), GameLib.getScreenHeight() - 56);
            short var15 = 225;
            cc = GameLib.getText(225).toUpperCase();
            cc = F[0].wrapText(cc, GameLib.getScreenWidth() - 40);
            F[0].measureText(cc);
            cd = Sprite.getTextHeight();
            F[0].setPalette(0);
            F[0].drawMultilineString(GameLib.graphics, cc, GameLib.getScreenWidth() >> 1, (GameLib.getScreenHeight() - cd >> 1) - 5, 3);
            short var16 = 226;
            cc = GameLib.getText(226).toUpperCase();
            cc = F[0].wrapText(cc, GameLib.getScreenWidth() - 40);
            F[0].measureText(cc);
            cd = Sprite.getTextHeight();
            F[0].setPalette(0);
            F[0].drawMultilineString(GameLib.graphics, cc, GameLib.getScreenWidth() >> 1, (GameLib.getScreenHeight() + cd >> 1) + 5, 3);
            GameLib.setClip(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
            return;
         }

         if (ch || GameLib.justResumed) {
            Sprite var23 = F[0];
            byte var17 = 75;
            var23.drawString(GameLib.graphics, GameLib.getText(75).toUpperCase(), GameLib.getScreenWidth() >> 1, 8, 3);
         }

         GameLib.setClip(0, 28, GameLib.getScreenWidth(), GameLib.getScreenHeight() - 56);
         GameLib.fillRect(0, 28, GameLib.getScreenWidth(), GameLib.getScreenHeight() - 56);
         int var18 = F[0].getLineSpacing();
         int var19 = F[0].getLineHeight();
         if (bI != null) {
            for (int var20 = 0; var20 < bI.length; var20++) {
               if (au + var20 * (var19 + var18) <= GameLib.getScreenHeight() - 28 && au + var20 * (var19 + var18) >= 28) {
                  F[0].setPalette(0);
                  F[0].drawString(GameLib.graphics, bI[var20], GameLib.getScreenWidth() >> 1, au + var20 * (var19 + var18), 17);
               }
            }
         }

         GameLib.setClip(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
         ch = false;
      }
   }

   private void I() {
      if (bM != 2 && bR[B][0] > 0 && (bt >> (bR[B][0] - 17 >> 1) & 1) == 0) {
         bM = 2;
         J();
         return;
      } else if (B >= aW.length - 1) {
         bM = 0;
         J();
         return;
      } else {
         B++;
         int var1 = 0;

         for (int var2 = 0; var2 <= aR; var2++) {
            var1 += bb[var2].length;
         }

         if (B >= var1) {
            aR++;
         }

         int var3 = B;

         for (int var4 = 0; var4 < aR; var4++) {
            var3 -= bb[var4].length;
         }

         if ((bb[aR][var3] & -2147483648) == Integer.MIN_VALUE) {
            B++;
         }

         if (B > aW.length - 1) {
            bM = 0;
            J();
         } else {
            bM = 1;
            J();
         }
      }
   }

   private static void J() {
      switch (bM) {
         case 0:
            aw = 2;
            ax = 26;
            w(4);
            return;
         case 1:
            aO = 4;
            ax = 24;
         default:
            return;
         case 2:
            aO = 4;
            ax = 25;
      }
   }

   private void B(int var1) {
      if (var1 == 0) {
         b(41, 39, false);
         ce = 1;
         cf = 0L;
         bN = true;

         for (int var2 = 0; var2 <= aj; var2++) {
            if (bR[var2][0] >= 0) {
               if ((bt >> (bR[var2][0] - 17) / 2 & 1) == 0) {
                  break;
               }

               ak = var2;
            }
         }

         if (ah < 0) {
            ah = 0;
         }

         if (ak < ah) {
            ah = ak;
         }

         aR = D(ah);
         aH[9] = E(ah);
         aS = D(ak);
         z();
         ch = true;
      }

      if (var1 == 1) {
         this.A();
         if (a(49184, false) && aP) {
            B = ah = y(aK);
            aO = 4;
            ax = 22;
         }

         if (a(65536, false)) {
            w(6);
            bN = false;
         }

         b(true);
      }

      if (var1 == 2 && (ch || GameLib.justResumed)) {
         N();
         B();
         GameLib.setClip(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
         ch = false;
      }
   }

   private static void C(int var0) {
      if (var0 == 0) {
         b(41, 43, false);
         M();
         ch = true;
      }

      if (var0 == 1) {
         if (a(49184, false)) {
            aO = 1;
            ax = 13;
            aw = 1;
         } else if (a(65536, false)) {
            aO = 4;
            ax = 21;
         }

         b(true);
      }

      if (var0 == 2 && (ch || GameLib.justResumed)) {
         N();
         ca.paintAFrame(GameLib.graphics, 0, 0, GameLib.getScreenWidth() >> 1, 0, 0, 0, 0);
         int var1;
         F[0].drawString(GameLib.graphics, GameLib.getText(var1 = aW[ah]).toUpperCase(), GameLib.getScreenWidth() >> 1, 8, 3);
         int var2 = 48;
         F[0].setPalette(4);
         Sprite var10000 = F[0];
         short var3 = 208;
         var10000.drawString(GameLib.graphics, GameLib.getText(208).toUpperCase(), GameLib.getScreenWidth() >> 1, 48, 3);
         var2 += 30;

         for (int var4 = 0; var4 < 5; var4++) {
            F[0].setPalette(1);
            int var5;
            F[0].drawString(GameLib.graphics, GameLib.getText(var5 = var4 + 209).toUpperCase(), (GameLib.getScreenWidth() >> 1) - 38, var2, 3);
            F[0].drawString(GameLib.graphics, c(bx[ah * 5 + var4]), (GameLib.getScreenWidth() >> 1) + 30, var2, 3);
            var2 += 20;
         }

         ch = false;
      }
   }

   private static int a(long var0) {
      if (var0 <= 0L) {
         return -1;
      } else {
         int[] var2 = new int[5];
         int var3 = -1;
         int var4 = 0;

         for (int var5 = 0; var5 < 5; var5++) {
            if ((bx[ah * 5 + var4] > var0 || bx[ah * 5 + var4] <= 0) && var3 < 0) {
               var2[var5] = (int)var0;
               var3 = var5;
            } else {
               var2[var5] = bx[ah * 5 + var4];
               var4++;
            }
         }

         for (int var6 = 0; var6 < 5; var6++) {
            bx[ah * 5 + var6] = var2[var6];
         }

         return var3;
      }
   }

   private static int D(int var0) {
      int var1 = 0;
      int var2 = var0;

      for (int var3 = 0; var3 < 3; var3++) {
         if ((var2 -= bb[var3].length) >= 0) {
             var1++;
         } else {
            return var1;
         }

      }

      return 3;
   }

   private static int E(int var0) {
      int var1 = var0;

      for (int var2 = 0; var2 < aR; var2++) {
         var1 -= bb[var2].length;
      }

      return var1;
   }

   private void F(int var1) {
      try {
         if (var1 == 0) {
            M();
            b(-1, 43, false);
            if (bQ == null) {
               bQ = new Actor();
               GameLib.openPack("/7");
               bQ.sprite = a(6, 511, true, true);
               GameLib.closePack();
            }

            bT = 3;
            ch = true;
         }

         if (var1 == 3) {
            bQ = null;
         }

         if (var1 == 1) {
            if (a(32768, false) && bT != 2 && bT != 4) {
               for (int var2 = 0; var2 < bR[B].length; var2++) {
                  if ((bt >> (bR[B][var2] - 17 >> 1) & 1) == 0) {
                     bt = bt | 1 << (bR[B][var2] - 17 >> 1);
                  }
               }

               bT = 2;
               return;
            }

            if (a(65536, false) && aF != -1) {
               aw = 2;
               ax = 6;
               w(4);
               cb = null;
               bF = 1;
               if (!bN && B == aj && aj < 7) {
                  aj++;
                  C();
               }
            }

            switch(bT) {
                case 3:
                    for (int var3 = 0; var3 < bR[B].length; var3++) {
                        if ((bt >> (bR[B][var3] - 17 >> 1) & 1) == 0) {
                            bT = 0;
                            bQ.setAnim(bR[B][var3] + 1, 0);
                            bU = bR[B][var3] + 1;
                            return;
                        }
                    }
                    bT = 2;
                    break;
                case 0:
                    if (bQ.o() == bQ.getAFrameCount() - 1) {
                        bQ.setAnim(bU, 0);
                        bT = 1;
                        for (int var4 = 0; var4 < bS.length; var4++) {
                            bV = 28 + var4 * 20;
                            if (bS[var4] == bU) {
                                break;
                            }
                        }
                    }
                    break;
                case 1:
                    if (bQ.o() == bQ.getAFrameCount() - 1) {
                        bt = bt | 1 << (bU - 1 - 17 >> 1);
                        bT = 3;
                    }
                    break;
                case 2:
                    if (a(32768, false)) {
                        bT = 4;
                        b(-1, 43, false);
                    }
                    break;
                case 4:
                    if (a(32768, false)) {
                        this.I();
                    }
                }

            bQ.q(GameLib.frameDeltaMs);
            b(true);
         }

         if (var1 == 2) {
            N();
            z(11857407);
            e(0, 58, GameLib.getScreenWidth(), 125);
            ca.paintAFrame(GameLib.graphics, 2, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
            ca.paintAFrame(GameLib.graphics, 3, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
            F[0].setPalette(4);
            Sprite var10000 = F[0];
            short var5 = 198;
            var10000.drawString(GameLib.graphics, GameLib.getText(198).toUpperCase(), GameLib.getScreenWidth() >> 1, 65, 3);
            if (bT != 4) {
               for (int var6 = 0; var6 < bS.length; var6++) {
                  int var7 = 28 + var6 * 20;
                  if ((bt >> var6 & 1) == 0) {
                     bQ.sprite.paintAFrame(GameLib.graphics, 31, 0, var7, 146, 0, 0, 0);
                  } else {
                     bQ.sprite.paintAFrame(GameLib.graphics, bS[var6], 0, var7, 146, 0, 0, 0);
                  }
               }
            }

            if (bT == 0) {
               bQ.setPosition(GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1);
               bQ.paint();
               return;
            }

            if (bT == 1) {
               bQ.setPosition(bV, 146);
               bQ.paint();
               return;
            }

            if (bT == 2) {
               var10000 = F[0];
               short var8 = 199;
               var10000.drawString(
                  GameLib.graphics, GameLib.getText(199).toUpperCase(), GameLib.getScreenWidth() >> 1, (GameLib.getScreenHeight() >> 1) - 10, 3
               );
               return;
            }

            if (bT == 4) {
               var10000 = F[0];
               short var9 = 221;
               var10000.drawString(GameLib.graphics, GameLib.getText(221).toUpperCase(), GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 3);
            }
         }
      } catch (Exception var11) {
         var11.printStackTrace();
      }
   }

   Game(Object var1, Object var2) {
      super(var1, var2);
      int[] var10000 = new int[]{167, 168, 169, 170, 242, 243, 244, 245};
      this.bH = false;
      this.bO = -1;
      this.cg = false;
      GameLib.setKeyMapping(false, 50, 8);
      GameLib.setKeyMapping(false, 52, 10);
      GameLib.setKeyMapping(false, 54, 12);
      GameLib.setKeyMapping(false, 56, 14);
      GameLib.setKeyMapping(false, 53, 11);
      Z = Display.getDisplay(GloftSOUN.instance);
      aa = -1;
      ab = false;
      ac = true;
      frameCounter = 0;
      ad = 0;
      k = 1;
   }

   final void onFrame() {
      keysHeld = ~keysPressed & cM;
      keysPressed = cM;
      if (k == 13) {
         if (dn && W && (dD >= 16 || dC == null) && a(16416, false)) {
            if (++dy >= dz) {
               df = 0;
               dn = false;
               dr = false;
            }

            cM &= -16417;
         }

         if (Player.ae > 0) {
            Player.ae--;
         }

         if (Player.ae != 0) {
            keysPressed = keysPressed & ~Player.ad;
            keysHeld = keysHeld & ~Player.ad;
         }
      }

      if (ac) {
         ac = false;
         frameCounter = 0;
         ad = 0;
         this.x(0);
      }

      if (bc) {
         if (be == 1 && !bd && (a(2304, false) || a(1028, false))) {
            bh = (bh + 1) % 2;
            ch = true;
         }

         if (a(49184, false)) {
            aO = 3;
            bd = true;
         }

         if (be == 1 && bi && a(65536, false)) {
            bd = true;
            aO = 3;
            bh = 2;
         }

         if (GameLib.justResumed) {
            bh = 0;
            ch = true;
         }

         b(true);
         if (ch) {
            this.x(2);
            ch = false;
            if (bc) {
               Graphics var2 = GameLib.graphics;
               int var3 = GameLib.getScreenWidth();
               GameLib.setClip(GameLib.getScreenWidth() - var3 >> 1, 0, var3, GameLib.getScreenHeight());
               boolean var4 = false;
               int var5 = bj + 32;
               if (be == 0) {
                  z(11857407);
                  e(0, 110 - (var5 >> 1), 176, var5);
                  GameLib.setColor(11857407);
                  GameLib.drawRect(0, 110 - (var5 >> 1), 176, var5);
                  F[0].drawMultilineString(var2, cc, GameLib.getScreenWidth() >> 1, 110, 3);
               } else if (be == 1) {
                  var5 += 92;
                  z(11857407);
                  e(0, 110 - (var5 >> 1), 176, var5);
                  GameLib.setColor(11857407);
                  GameLib.drawRect(0, 110 - (var5 >> 1), 176, var5);
                  ca.paintAFrame(var2, 2, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenWidth() + 12 >> 1, 0, 0, 0);
                  ca.paintAFrame(var2, 3, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenWidth() + 12 >> 1, 0, 0, 0);
                  F[0].setPalette(4);
                  int var6 = 110 - (var5 >> 1) + 16 + (bj >> 1);
                  F[0].drawMultilineString(var2, cc, GameLib.getScreenWidth() >> 1, var6 + 10, 17);
                  int var7 = var6 + ((bj >> 1) + 16 + 30 - 10);
                  Sprite var10000 = F[0];
                  byte var8 = 45;
                  var10000.measureText(GameLib.getText(45).toUpperCase());
                  byte var9 = 0;
                  byte var10 = 0;
                  if (aO == 3 && frameCounter % 2 == 1) {
                     if (bh == 1) {
                        var9 = 1;
                     } else {
                        var10 = 1;
                     }
                  }

                  ca.paintAFrame(var2, bh == 1 ? 15 : 16, var9, GameLib.getScreenWidth() >> 1, var7, 0, 0, 0);
                  F[0].setPalette(bh == 1 ? 1 : 0);
                  var10000 = F[0];
                  byte var11 = 45;
                  var10000.drawString(var2, GameLib.getText(45).toUpperCase(), GameLib.getScreenWidth() >> 1, var7 + 1, 3);
                  var7 += 30;
                  ca.paintAFrame(var2, bh == 0 ? 15 : 16, var10, GameLib.getScreenWidth() >> 1, var7, 0, 0, 0);
                  F[0].setPalette(bh == 0 ? 1 : 0);
                  var10000 = F[0];
                  byte var12 = 46;
                  var10000.drawString(var2, GameLib.getText(46).toUpperCase(), GameLib.getScreenWidth() >> 1, var7 + 1, 3);
               }

               if (k == 11 || k == 19) {
                  GameLib.graphics.setColor(0);
                  GameLib.fillRect(0, GameLib.getScreenHeight() - 16, GameLib.getScreenWidth(), 16);
                  GameLib.fillRect(0, 0, GameLib.getScreenWidth(), 16);
               }

               Graphics var13 = GameLib.graphics;
               int var14 = aE;
               int var15 = aF;
               boolean var16 = aG;
               if (be == 1) {
                  if (bi) {
                     b(41, 39, true);
                  } else {
                     b(-1, 39, true);
                  }
               } else {
                  b(-1, 40, true);
               }

               a(var13);
               b(var15, var14, var16);
            }
         }

         if (!bc) {
            keysPressed = 0;
            keysHeld = 0;
            cM = 0;
            this.x(1);
         }
      } else {
         this.x(1);
         if (!bc) {
            this.x(2);
            a(GameLib.graphics);
         }
      }

      if (ab) {
         this.x(3);
         ab = false;
         ac = true;
         k = aa;
         aa = -1;
      }

      frameCounter++;
      ad = ad + GameLib.frameDeltaMs;

      try {
         Entity.updateSound();
         if (ap != -1L && System.currentTimeMillis() - ap > ao[ar] * 1000) {
            l(0);
            Thread.currentThread();
            Thread.sleep(10L);
            a(0, ar, true);
         }
      } catch (Exception var18) {
         var18.printStackTrace();
      }

      if (cN != 0) {
         cM = 0;
      }

      cN = 0;
   }

   private static void K() {
      if (sprites == null) {
         sprites = new Sprite[64];

         for (int var0 = 0; var0 < sprites.length; var0++) {
            sprites[var0] = new Sprite();
         }
         return;
      } else {
         for (int var1 = 0; var1 < sprites.length; var1++) {
            sprites[var1] = null;
            sprites[var1] = new Sprite();
         }
      }
   }

   private static void L() {
      V();
      Sprite.clearImageCachePool1(1);
      bX = null;
      sprites = null;
      Entity.clearLayer(0);
      Entity.clearLayer(1);
      Actor.clearStaticActors();
      Player.j();
      r();
      bk = 0;
      bl = 0;
      bm = 0;
      C = 0;
      D = 0;
      bn = 0;
      Y = false;
      dR = true;
      dV = true;
   }

   private static void M() {
      if (cb == null) {
         GameLib.openPack("/5");
         cb = a(1, 3, true, true);
         GameLib.closePack();
      }
   }

   private static void N() {
      if (cb != null && aw != 0) {
         cb.paintAFrame(GameLib.graphics, 1, 0, 88, 110, 0, 0, 0);
         return;
      } else {
         GameLib.setColor(0);
         GameLib.fillRect(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
      }
   }

   private static void O() {
      if (au == 1) {
         ck = null;
         s();
         cY = null;
         cz = null;
         cB = 0;
         cy = null;
         return;
      } else if (au == 2) {
         L();
         return;
      } else if (au == 3) {
         K();
         return;
      } else {
         if (au == 4) {
            Entity.clearLayer(0);
            Entity.clearLayer(1);
            bX = null;
         }
      }
   }

   private static void P() {
      for (au = 0; au <= 10; au++) {
         O();
      }

      au = 0;
   }

   private static boolean G(int var0) {
      if ((cp[var0] & 0xFF) == 0 && !n(var0)) {
          return true;
      } else {
          return false;
      }
   }

   private static boolean H(int var0) {
      if ((cp[var0] & 1) != 0 && o(var0)) {
          return true;
      } else {
          return false;
      }
   }

   static boolean n(int var0) {
      if ((cp[var0] & 256) != 0) {
          return true;
      } else {
          return false;
      }
   }

   private static boolean I(int var0) {
      if ((cp[var0] & 0xFF) == 1) {
          return true;
      } else {
          return false;
      }
   }

   private static boolean J(int var0) {
      if ((cp[var0] & 0xFF) == 2) {
          return true;
      } else {
          return false;
      }
   }

   static boolean o(int var0) {
      if ((cp[var0] & 512) != 0) {
          return true;
      } else {
          return false;
      }
   }

   static boolean p(int var0) {
      if ((cp[var0] & 2) != 0 && (cp[var0] & 512) != 0) {
          return true;
      } else {
          return false;
      }
   }

   private void Q() {
      if (au == 1) {
         K();
         cl = 34361835528L;
         if (!bN && aj < B) {
            aj = B;
         }

         C();
         Sprite.clearImageCachePool1(1);
         if (n(B)) {
            Sprite.createImageCachePool(1, 25);
            return;
         } else {
            Sprite.createImageCachePool(1, 50);
            return;
         }
      } else if (au == 2) {
         GameLib.openPack("/3");

         for (int var1 = 0; var1 < 10; var1++) {
            if (var1 == 7 || var1 == 8 || var1 == 4 || var1 == 9 || var1 == 6 || var1 == 5 || var1 == -1) {
               try {
                  Entity.unloadSound(var1);
               } catch (Exception var7) {
                  var7.printStackTrace();
               }
            }
         }

         try {
            if (G(B)) {
               Entity.loadSound("/3", 7);
            } else if (n(B)) {
               Entity.loadSound("/3", 8);
            } else if (H(B)) {
               Entity.loadSound("/3", 4);
            } else if (p(B)) {
               Entity.loadSound("/3", 9);
            } else if (I(B)) {
               Entity.loadSound("/3", 6);
            } else if (J(B)) {
               Entity.loadSound("/3", 5);
            }
         } catch (Exception var6) {
            var6.printStackTrace();
         }

         GameLib.closePack();
         return;
      } else if (au == 7) {
         aD = "OPEN Level PACK --";
         GameLib.openPack("/" + (cn + B));
         Actor.K = 0;
         return;
      } else if (au == 10) {
         a(ck = GameLib.readPackEntry(8));
         T();
         return;
      } else if (au == 11) {
         cY = GameLib.readPackEntry(9);
         return;
      } else if (au == 12) {
         aD = "CLOSE Level PACK --";
         GameLib.closePack();
         return;
      } else if (au == 13) {
         aD = "OPEN SPRITES PACK --";
         GameLib.openPack("/7");
         cm = 0;
         return;
      } else if (au >= 20 && au < 84) {
         aD = "SPRITES --" + cm;
         if ((cl & 1L << cm) == 0L || cm >= 42) {
            sprites[cm] = null;
         } else if (cm == 0 || cm == 6 || cm == 4 || cm == 7 || cm == 19) {
            sprites[cm] = a(sprites[cm], cm, 1, true, true);
         } else if (cm == 12) {
            sprites[cm] = a(sprites[cm], cm, 3, true, true);
         } else if (cm == 14) {
            sprites[cm] = a(sprites[cm], cm, 15, true, true);
         } else if (cm == 13) {
            sprites[cm] = b(sprites[cm], cm, 1, false, false);
         } else if (cm != 24) {
            if (cm == 1 || cm == 11 || cm == 23 || cm == 31 || cm == 32 || cm == 33) {
               sprites[cm] = a(sprites[cm], cm, n(B) ? 2 : 1, false, false);
               sprites[cm].setPalette(n(B) ? 1 : 0);
            } else if (cm == 4) {
               if (n(B)) {
                  sprites[cm] = a(sprites[cm], cm, 1, false, false);
               } else {
                  sprites[cm] = a(sprites[cm], cm, 1, false, false);
               }
            } else if (cm == 15) {
               sprites[cm] = a(sprites[cm], cm, 3, false, false);
            } else {
               sprites[cm] = a(sprites[cm], cm, 1, false, false);
            }
         }

         cm++;
         return;
      } else if (au == 84) {
         aD = "CLOSE SPRITES PACK --";
         GameLib.closePack();
         return;
      } else if (au == 98) {
         c(true);
         Y = false;
         dR = true;
         dV = true;
         dr = false;
         dG = 0;
         K(0);
         return;
      } else if (au == 99) {
         cE = 0;
         dK = 0L;
         Player.O();
         q();
         bz = 0;
         return;
      } else if (au == 87) {
         (bX = new Sprite[2])[1] = new Sprite();
         bX[0] = new Sprite();
         return;
      } else if (au == 88) {
         aD = "Open TileSet PACK --";
         int var4 = B;
         int var5 = cp[var4] & 0xFF;
         GameLib.openPack("/" + (co + var5));
         return;
      } else {
         if (au != 89) {
            if (au == 90) {
               bX[1] = a(1, n(B) ? 2 : 1, true, true);
               bX[1].setPalette(n(B) ? 1 : 0);
               bX[0] = a(0, n(B) ? 2 : 1, true, true);
               bX[0].setPalette(n(B) ? 1 : 0);
               return;
            }

            if (au == 91) {
               aD = "Close TileSet PACK --";
               GameLib.closePack();
               return;
            }

            if (au == 92) {
               aD = "OPEN Level PACK --";
               GameLib.openPack("/" + (cn + B));
               return;
            }

            if (au == 93) {
               viewWidth = GameLib.getScreenWidth();
               o = GameLib.getScreenHeight() - 32;
               viewOffsetY = 16;
               cj = new Entity[3];
               Entity.initTilemap(viewWidth, o, 16, 16);
               (cq = new byte[6][])[0] = GameLib.readPackEntry(0);
               cq[1] = GameLib.readPackEntry(1);
               cq[2] = GameLib.readPackEntry(2);
               cq[3] = GameLib.readPackEntry(3);
               cq[4] = GameLib.readPackEntry(4);
               cq[5] = GameLib.readPackEntry(5);
               cD = GameLib.readPackEntry(7);
               return;
            }

            if (au == 94) {
               GameLib.closePack();
               GameLib.gc();
               return;
            }

            if (au == 95) {
               cj[0] = new Entity();
               Entity.loadLayer(0, cq[0], cq[1], cq[2], bX[0], 0, 16, 1, 1);
               Entity.setLayerScroll(0, 0, 0);
               cj[1] = new Entity();
               Entity.loadLayer(1, cq[3], cq[4], cq[5], bX[1], 0, 16, 0, 0);
               Entity.setLayerScroll(1, 0, 0);
               mapWidthTiles = Entity.getLayerWidth(1) / 16;
               q = Entity.getLayerHeight(1) / 16;
               cameraMaxX = (mapWidthTiles << 4) - viewWidth;
               v = (q << 4) - o;
               cq = null;
               return;
            }

            if (au == 97) {
               aD = "CLOSE Level PACK --";
               return;
            }

            aD = "load Idle";
         }
      }
   }

   static void addLevelActor(Actor var0) {
      if (levelActorCount < 40) {
         levelActors[levelActorCount] = var0;
         usedActorSlot[var0.poolIndex] = (byte)levelActorCount;
         levelActorCount++;
         return;
      } else {
         System.out.println("Actors number overstep MAX_LEVEL_ACTOR!");
      }
   }

   private static void e(Actor var0) {
      if (N < 29) {
         M[N] = var0;
         N++;
         return;
      } else {
         System.out.println("Active Actors number overstep MAX_ACTIVE_ACTOR!");
      }
   }

   static void b(Actor var0) {
      if (var0 != null) {
         if (var0.uniqueId != -1 && cB < cC.length) {
            cC[cB++] = (short)var0.uniqueId;
         }

         short[][] var1 = I;
         if (var0.uniqueId > 20000) {
            var1 = dynamicActorParams;
         }

         var0.drawFlags |= 262144;
         if (var0.dynamicSlot != -1 && var1[var0.dynamicSlot] != null) {
            var1[var0.dynamicSlot][0] = (short)(var1[var0.dynamicSlot][0] | 4);
         }

         f(var0);
         if (var0.uniqueId > 20000) {
            if (var0.dynamicSlot != -1) {
               var1[var0.dynamicSlot] = null;
            }

            dynamicActorCount--;
         }

         if (var0.type == 40 && var0.state == 1 && y == var0) {
            y.state = 0;
            y = null;
            var0.A();
         }
      }
   }

   private static void f(Actor var0) {
      if (var0 != null) {
         short[][] var1 = I;
         if (var0.uniqueId > 20000) {
            var1 = dynamicActorParams;
         }

         byte var2;
         if ((var2 = usedActorSlot[var0.poolIndex]) >= 0) {
            levelActors[var2] = levelActors[levelActorCount - 1];
            if (var0.dynamicSlot != -1 && var1[var0.dynamicSlot] != null) {
               var1[var0.dynamicSlot][0] = (short)(var1[var0.dynamicSlot][0] & -3);
            }

            usedActorSlot[levelActors[var2].poolIndex] = var2;
            usedActorSlot[var0.poolIndex] = -1;
            levelActors[levelActorCount - 1] = null;
            levelActorCount--;
            if (var0 == Actor.A) {
               Actor.A = null;
            }

            if (var0 == Actor.B) {
               Actor.B = null;
            }
         }
      }
   }

   private static void R() {
      int var0 = levelActorCount;

      for (int var1 = 0; var1 < var0; var1++) {
         if (var1 >= levelActorCount) {
            levelActors[var1] = null;
         } else {
            Actor var2;
            if ((var2 = levelActors[var1]) == null) {
               System.out.println(" error ");
            }

            if (var2 != y
               && var2 != Actor.A
               && var2 != Actor.B
               && var2 != Actor.z
               && var2 != Actor.D
               && var2.type != 60
               && var2.type != 58
               && var2.type != 55
               && var2.type != 59
               && var2.type != 1073741824
               && var2.type != 49
               && (var2.type != 37 || var2.params[2] != 3)
               && (var2.type != 65543 || var2.params[2] != 1)
               && (var2.type != 45 || var2.Y <= 0)) {
               if (Actor.C != null) {
                  boolean var3 = false;

                  for (int var4 = 0; var4 < Actor.C.length; var4++) {
                     if (var2 == Actor.C[var4]) {
                        var3 = true;
                        break;
                     }
                  }

                  if (var3) {
                     continue;
                  }
               }

               int var5 = var2.xFixed;
               if (Actor.player.xFixed - var5 > viewWidth + 16 << 8 || Actor.player.xFixed - var5 < -(viewWidth + 16 << 8)) {
                  f(var2);
               }
            }
         }
      }
   }

   private static void a(byte[] var0) {
      try {
         levelActors = new Actor[50];
         actorPool = new Actor[40];
         usedActorSlot = new byte[40];
         ct = new short[10][];

         for (int var1 = 0; var1 < 40; var1++) {
            if (var1 == 0) {
               actorPool[var1] = new Player();
            } else {
               actorPool[var1] = new Actor();
            }

            usedActorSlot[var1] = -1;
         }

         V = new int[cQ][];
         I = new short[360][];
         cs = new byte[360];
         dynamicActorParams = new short[30][];
         cR = 0;
         nextDynamicActorId = 0;
         levelActorCount = 0;
         cv = 0;
         dynamicActorCount = 0;
         Actor.aa = -1;
         short var2 = 0;
         cO = null;
         cP = 0;

         while (var2 < var0.length) {
            int var3;
            short[] var4 = new short[(var3 = var0[var2++] & 255) + 2];

            for (int var5 = 2; var5 < var3 + 2; var5++) {
               short var6 = (short)(var2 + 1);
               int var10002 = var0[var2] & 255;
               var2 = (short)(var6 + 1);
               var4[var5] = (short)(var10002 | (var0[var6] & 255) << 8);
            }

            var4[1] = (short)(nextDynamicActorId++);
            var4[0] = 0;
            if (var4[2] != 106) {
               I[cv++] = var4;
            }

            short var7;
            if ((var7 = var4[2]) == 19 || var7 == 0) {
               a(-1, var4);
            } else if (var7 == 17) {
               a(-1, var4);
               var4[1] = -1;
            } else if (var7 == 100 || var7 == 101 || var7 == 105) {
               var4[0] = (short)(var4[0] | 4);
               a(-1, var4);
               var4[1] = -1;
            } else if (var7 == 106) {
               ct[cu++] = var4;
            } else if (var7 == 20) {
               var4[4] = (short)(var4[4] + (var4[8] + var4[10]) / 2);
               var4[5] = (short)(var4[5] + (var4[9] + var4[11]) / 2);
               cl |= 1L << var7;
            } else {
               if (var7 == 6 && var4.length > 7 && var4[10] > 0) {
                  int var11 = cv - 1;
                  short var12 = var4[10];
                  var4[10] = 0;

                  for (int var13 = 0; var13 < var12; var13++) {
                     short[] var14 = new short[var4.length];
                     short var15 = var4[4];
                     short var16 = var4[5];
                     short var17 = var4[11];
                     short var18 = var4[12];
                     System.arraycopy(var4, 0, var14, 0, var14.length);
                     var14[4] = (short)(var15 + (var13 + 1) * var17);
                     var14[5] = (short)(var16 + (var13 + 1) * var18);
                     var14[1] = (short)(nextDynamicActorId++);
                     I[cv++] = var14;
                  }

                  I[var11][10] = 0;
               }

               if (var7 < 64) {
                  cl |= 1L << var7;
               }
            }
         }
      } catch (Exception var20) {
         var20.printStackTrace();
      }
   }

   static byte findFreeActorSlot() {
      for (byte var0 = 0; var0 < usedActorSlot.length; var0++) {
         if (usedActorSlot[var0] == -1) {
            return var0;
         }
      }

      System.out.println(" get available act error ");

      for (int var1 = 0; var1 < usedActorSlot.length; var1++) {
         System.out
            .println(
               " used_actor ["
                  + var1
                  + "]= "
                  + usedActorSlot[var1]
                  + "  actor_pool["
                  + usedActorSlot[var1]
                  + "].type = "
                  + actorPool[usedActorSlot[var1]].type
                  + " id "
                  + actorPool[usedActorSlot[var1]].actorId
            );
      }

      return -1;
   }

   private static Actor a(int var0, short[] var1) {
      var1[0] = (short)(var1[0] | 2);
      int var2 = 2;
      var2++;
      short var3 = var1[2];
      var2++;
      short var4 = var1[3];
      var2++;
      short var5 = var1[4];
      var2++;
      short var6 = var1[5];
      var2++;
      short var7 = var1[6];
      short[] var8 = new short[var1.length - 5 - 2];

      for (int var9 = 0; var9 < var8.length; var9++) {
         var8[var9] = var1[var2++];
      }

      Actor var10 = null;
      if (var3 == 106 && var0 != -1) {
         var1[0] = (short)(var1[0] & -3);
         return null;
      } else {
         if ((var1[0] & 4) == 0) {
            byte var11 = findFreeActorSlot();
            if (var3 == 19 || var3 == 0) {
               var11 = 0;
            }

            if (var11 != -1) {
               (var10 = actorPool[var11]).resetActor();
               var10.poolIndex = var11;
               var10.dynamicSlot = (short)var0;
               var10.uniqueId = var1[1];
            }
         }

         if (var10 == null && (var1[0] & 4) == 0) {
            System.out.println(" error no available actor");
            var10 = new Actor();
         }

         switch (var3) {
            case 0:
            case 19:
               (Actor.player = (Player)var10).a(196608, var5, var6, var8[0] != 0, var3);
               break;
            case 1:
            case 37:
               Actor.initActor(var10, 65537, var3, var5, var6, var8);
               break;
            case 2:
            case 3:
            case 21:
            case 29:
            case 35:
            case 41:
            case 42:
            case 43:
            case 44:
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
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
            case 69:
            case 70:
            case 71:
            case 72:
            case 73:
            case 74:
            case 75:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 83:
            case 84:
            case 85:
            case 86:
            case 87:
            case 88:
            case 89:
            case 90:
            case 91:
            case 92:
            case 93:
            case 94:
            case 95:
            case 96:
            case 97:
            case 98:
            case 99:
            default:
               return null;
            case 4:
               Actor.initActor(var10, 65542, var3, var5, var6, var8);
               break;
            case 5:
            case 7:
            case 8:
            case 15:
            case 16:
            case 18:
            case 22:
            case 23:
            case 24:
            case 32:
            case 33:
               if (var3 == 7 && var8[1] == 3) {
                  Actor.initActor(var10, 52, var3, var5, var6, var8);
               } else {
                  Actor.initActor(var10, Integer.MIN_VALUE, var3, var5, var6, var8);
               }

               if (var3 == 5 && var8[1] == 2) {
                  var10.flags |= 524704;
               }
               break;
            case 6:
               Actor.initActor(var10, 65543, var3, var5, var6, var8);
               if (var10.params[7] > 0) {
                  for (int var14 = 0; var14 < var10.params[7]; var14++) {
                     short[] var15;
                     (var15 = new short[6])[0] = (short)(var10.drawFlags & 1);
                     var15[1] = (short)var10.params[0];
                     var15[2] = var10.layer;
                     Actor var16;
                     (var16 = Actor.createDynamicActor(
                           65543, 6, (var10.xFixed >> 8) + (var14 + 1) * var10.params[8], (var10.yFixed >> 8) + (var14 + 1) * var10.params[9], var15
                        ))
                        .drawFlags = var10.drawFlags;
                     var16.p(var7);
                  }

                  I[var10.dynamicSlot][10] = 0;
               }
               break;
            case 9:
               Actor.initActor(var10, 41, var3, var5, var6, var8);
               break;
            case 10:
               Actor.initActor(var10, 42, var3, var5, var6, var8);
               break;
            case 11:
               if (var8[1] != 20 && var8[1] != 21) {
                  Actor.initActor(var10, 65538, var3, var5, var6, var8);
                  var10.flags |= 495;
               } else {
                  Actor.initActor(var10, Integer.MIN_VALUE, var3, var5, var6, var8);
                  var10.flags |= 270336;
               }
               break;
            case 12:
               Actor.initActor(var10, 44, var3, var5, var6, var8);
               break;
            case 13:
               Actor.initActor(var10, 45, var3, var5, var6, var8);
               break;
            case 14:
               Actor.A = Actor.initActor(var10, 65539, var3, var5, var6, var8);
               break;
            case 17:
               Actor.initActor(var10, 65547, var3, var5, var6, var8);
               break;
            case 20:
               Actor.initActor(var10, 48, var3, var5, var6, var8);
               break;
            case 25:
               Actor.initActor(var10, 50, var3, var5, var6, var8);
               break;
            case 26:
               Actor.initActor(var10, 51, var3, var5, var6, var8);
               break;
            case 27:
               Actor.initActor(var10, 53, var3, var5, var6, var8);
               var10.flags |= 480;
               break;
            case 28:
               Actor.initActor(var10, 54, var3, var5, var6, var8);
               break;
            case 30:
               if (var8[1] == 25) {
                  Actor.initActor(var10, 61, var3, var5, var6, var8);
               } else {
                  (Actor.A = Actor.initActor(var10, 55, var3, var5, var6, var8)).y();
               }
               break;
            case 31:
               Actor.initActor(var10, 56, var3, var5, var6, var8);
               break;
            case 34:
               Actor.initActor(var10, 62, var3, var5, var6, var8);
               break;
            case 36:
               Actor.initActor(var10, Integer.MIN_VALUE, var3, var5, var6, var8);
               var10.flags |= 524704;
               break;
            case 38:
               Actor.initActor(var10, 65545, var3, var5, var6, var8);
               break;
            case 39:
               Actor.initActor(var10, 65548, var3, var5, var6, var8);
               break;
            case 40:
               Actor.initActor(var10, Integer.MIN_VALUE, var3, var5, var6, var8);
               var10.flags |= 270336;
               break;
            case 100:
               a(new int[]{var4, 0, var7 & '\uffff', var5, var6, var8[0]});
               return null;
            case 101:
               a(new int[]{var4, 1, var7 & '\uffff', var5, var6, var8[0]});
               return null;
            case 102:
               Actor.initActor(var10, 37, -1, var5, var6, var8);
               break;
            case 103:
               Actor.initActor(var10, 38, -1, var5, var6, var8);
               break;
            case 104:
               Actor.initActor(var10, 39, -1, var5, var6, var8);
               break;
            case 105:
               V[cR] = new int[4];
               V[cR][0] = (var5 + 8) / 16 << 4 << 8;
               V[cR][1] = (var6 + 8) / 16 << 4 << 8;
               V[cR][2] = (var5 + var8[0] + 8) / 16 << 4 << 8;
               V[cR][3] = (var6 + var8[1] + 8) / 16 << 4 << 8;
               cR++;
               return null;
            case 106:
               Actor.initActor(var10, 40, var3, var5, var6, var8);
         }

         var10.p(var7);
         var10.actorId = (short)var4;
         Actor var17 = var10;
         if (var3 < sprites.length) {
            var17.sprite = sprites[var3];
            cl |= 1L << var3;
         }

         return var10;
      }
   }

   private static void K(int var0) {
      for (int var1 = 0; var1 < cv - 1; var1++) {
         for (int var2 = var1; var2 < cv; var2++) {
            if (I[var1][4] > I[var2][4]) {
               short[] var3 = I[var1];
               I[var1] = I[var2];
               I[var2] = var3;
            }
         }
      }
   }

   static int e(int var0, int var1) {
      if (var0 >= 0 && var0 < mapWidthTiles && var1 >= 0 && var1 < q) {
         int var2 = var0 + var1 * mapWidthTiles;

         try {
            int var3 = var2 % 4 << 1;
            return (cD[var2 / 4] & 3 << var3) >> var3;
         } catch (Exception var5) {
            var5.printStackTrace();
            return 0;
         }
      } else {
         return 1;
      }
   }

   private static void a(Actor[] var0, Actor var1, int var2, int var3) {
      if (var2 >= 0 && var2 < var0.length) {
         for (int var4 = var3; var4 > var2; var4--) {
            var0[var4] = var0[var4 - 1];
         }

         var0[var2] = var1;
      }
   }

   public static Actor q(int var0) {
      if (var0 < 0) {
         return null;
      } else {
         for (int var1 = 0; var1 < levelActorCount; var1++) {
            Actor var2;
            if ((var2 = levelActors[var1]) != null && var2.actorId == var0) {
               return var2;
            }
         }

         return null;
      }
   }

   private static void g(Actor var0) {
      if (cx >= 24) {
         System.out.println("out of index: s_actorDrawList!");
         return;
      } else {
         for (int var1 = 0; var1 < cx; var1++) {
            Actor var2 = cw[var1];
            if (var0.layer == var2.layer ? var0.xFixed >= var2.xFixed : var0.layer < var2.layer) {
               a(cw, var0, var1, cx);
               cx++;
               return;
            }
         }

         a(cw, var0, cx, cx);
         cx++;
      }
   }

   public static boolean c(Actor var0) {
      if ((var0.drawFlags & 262144) != 0) {
         return false;
      } else if (var0.visibilityFlags == 0) {
         return false;
      } else {
         if ((var0.drawFlags & 1073741824) != 0) {
             return true;
         } else {
             if ((var0.drawFlags & 2097152) != 0 && ((var0.visibilityFlags & 2) != 0 || (var0.drawFlags & 4194304) != 0)) {
                 return true;
             } else {
                 return false;
             }
         }
      }
   }

   private static boolean h(Actor var0) {
       if ((var0.drawFlags & 262144) != 0) {
           return false;
       } else if (var0.visibilityFlags == 0) {
           return false;
       } else if ((var0.drawFlags & -2147483648) != 0) {
           return true;
       } else {
           if (!((var0.drawFlags & 2097152) == 0 && var0.type != 44 || (var0.visibilityFlags & 1) == 0 && (var0.drawFlags & 4194304) == 0)) {
               return true;
           } else {
               if (var0.type == 65547) {
                   return true;
               } else {
                   return false;
               }
           }
       }
   }

   private static void S() {
      try {
         cx = 0;
         N = 0;
         if (W) {
            if (cZ && a(32768, true)) {
               W();
               r(-1);
            } else {
               for (int var0 = 39; var0 >= 0; var0--) {
                  Actor var1;
                  if ((var1 = X[var0]) != null) {
                     var1.updateVisibility();
                     if (h(var1)) {
                        g(var1);
                     }
                  }
               }
            }
         }

         int var2;
         if ((var2 = GameLib.frameCount % P) == 0) {
            if (cu > 0) {
               for (int var3 = 0; var3 < cu; var3++) {
                  short[] var4;
                  if ((var4 = ct[var3]) != null) {
                     int var5 = var4[4] << 8;
                     int var6 = var4[5] << 8;
                     int var7 = var4[7] << 8;
                     int var8 = var4[8] << 8;
                     if (Actor.player.xFixed < var5 + var7
                        && Actor.player.xFixed > var5
                        && Actor.player.yFixed < var6 + var8
                        && Actor.player.yFixed > var6
                        && (var4[0] & 4) == 0
                        && (var4[0] & 2) == 0) {
                        a(-1, var4);
                     }
                  }
               }
            }

            int var10 = cv;
            short[][] var11 = I;
            int var12 = 0;
            int var13 = var10 - 1;
            int var14 = var10 >> 1;
            int var15 = 0;
            int var16 = -1;
            Object var17 = null;

            label345:
            do {
               var15++;
               short[] var18;
               if ((var18 = var11[var14]) != null) {
                  if (var16 != -1) {
                     int var20 = var18[4] << 8;
                     int var21 = var18[5] << 8;
                     boolean var22 = var20 - Actor.player.xFixed > -(viewWidth << 8);
                     if (Actor.D != null) {
                        int var23 = Actor.player.xFixed - (viewWidth << 8);
                        var22 = var20 > (Actor.D.params[0] < var23 ? Actor.D.params[0] : var23);
                     }

                     while (var22) {
                        if (var18[2] != 106
                           && var21 - Actor.player.yFixed > -(o << 8)
                           && var21 - Actor.player.yFixed < o << 8
                           && (var18[0] & 4) == 0
                           && (var18[0] & 2) == 0) {
                           a(var14, var18);
                           Object var24 = null;
                        }

                        if (--var14 < 0) {
                           break;
                        }

                        if ((var18 = var11[var14]) != null) {
                           var20 = var18[4] << 8;
                           var21 = var18[5] << 8;
                        }

                        var22 = var20 - Actor.player.xFixed > -(viewWidth << 8);
                        if (Actor.D != null) {
                           int var25 = Actor.player.xFixed - (viewWidth << 8);
                           var22 = var20 > (Actor.D.params[0] < var25 ? Actor.D.params[0] : var25);
                        }
                     }

                     int var26 = var16;
                     short[] var27;
                     int var28 = (var27 = var11[var26])[4] << 8;
                     int var29 = var27[5] << 8;
                     boolean var30 = var28 - Actor.player.xFixed < viewWidth << 8;
                     if (Actor.D != null) {
                        int var31 = Actor.player.xFixed + (viewWidth << 8);
                        var30 = var28 < (Actor.D.params[2] > var31 ? Actor.D.params[2] : var31);
                     }

                     while (var30) {
                        if (var27[2] != 106
                           && var29 - Actor.player.yFixed > -(o << 8)
                           && var29 - Actor.player.yFixed < o << 8
                           && (var27[0] & 4) == 0
                           && (var27[0] & 2) == 0) {
                           a(var26, var27);
                           Object var32 = null;
                        }

                        if (++var26 > var10 - 1) {
                           break label345;
                        }

                        if ((var27 = var11[var26]) != null) {
                           var28 = var27[4] << 8;
                           var29 = var27[5] << 8;
                        }

                        var30 = var28 - Actor.player.xFixed < viewWidth << 8;
                        if (Actor.D != null) {
                           int var33 = Actor.player.xFixed + (viewWidth << 8);
                           var30 = var28 < (Actor.D.params[2] > var33 ? Actor.D.params[2] : var33);
                        }
                     }
                     break;
                  }

                  int var19 = var18[4] << 8;
                  if (Actor.player.xFixed - var19 > viewWidth << 8) {
                     var14 = ((var12 = var14) + var13) / 2;
                  } else if (Actor.player.xFixed - var19 < -(viewWidth << 8)) {
                     var13 = var14;
                     var14 = (var12 + var13) / 2;
                  } else {
                     var16 = var14;
                  }
               } else {
                  var14++;
               }
            } while (var15 < var10);

            if (dynamicActorCount > 0) {
               for (int var34 = 0; var34 < 30; var34++) {
                  short[] var35;
                  if ((var35 = dynamicActorParams[var34]) != null) {
                     int var36 = var35[4] << 8;
                     int var37 = var35[5] << 8;
                     if (var36 - Actor.player.xFixed < viewWidth << 8
                        && var37 - Actor.player.yFixed > -(o << 8)
                        && var37 - Actor.player.yFixed < o << 8
                        && (var35[0] & 4) == 0
                        && (var35[0] & 2) == 0) {
                        a(var34, var35);
                     }
                  }
               }
            }

            g(Actor.player);
            e(Actor.player);

            for (int var38 = 0; var38 < levelActorCount; var38++) {
               Actor var39;
               if ((var39 = levelActors[var38]) != null && var39 != Actor.player) {
                  var39.updateVisibility();
                  if (var39.type == 1073741824 || var39.type == 49 || var39.type == 58 || var39.type == 37 && var39.params[2] == 3) {
                     var39.visibilityFlags |= 1;
                     var39.visibilityFlags |= 2;
                  }

                  if (h(var39)) {
                     g(var39);
                  }

                  if ((var39.drawFlags & 262144) == 0
                     && (
                        c(var39)
                           || var39 == Actor.A
                           || var39 == y
                           || var39 == Actor.B
                           || var39.type == 40
                           || var39.type == 65543 && var39.params[2] == 1
                           || var39.type == 45 && var39.Y > 0
                     )) {
                     if (var39 == Actor.A
                        || var39 == y
                        || var39 == Actor.B
                        || var39.type == 40
                        || var39.type == 65543 && var39.params[2] == 1
                        || var39.type == 45 && var39.Y > 0) {
                        var39.visibilityFlags |= 2;
                     }

                     e(var39);
                  }
               }
            }
         }

         for (int var40 = 0; var40 < N; var40++) {
            Actor var41;
            if ((var41 = M[var40]).type != Integer.MIN_VALUE) {
               var41.q();
            }
         }

         for (int var42 = 0; var42 < N; var42++) {
            Actor var43;
            if ((var43 = M[var42]).type == Integer.MIN_VALUE) {
               var43.q();
            }
         }

         for (int var44 = 0; var44 < N; var44++) {
            if ((M[var44] != Actor.player || M[var44].state != 7) && M[var44].type != 42 && M[var44].type != 43 && M[var44].type != 47 && M[var44].type != 57) {
               M[var44].q(GameLib.frameDeltaMs);
            }
         }

         switch (dI) {
            case 2:
               if (dJ < 60) {
                  dJ++;
                  break;
               } else {
                  dI = 1;
               }
            default:
               return;
            case 3:
               if (dJ > 0) {
                  dJ--;
               } else {
                  dI = 0;
               }
         }
      } catch (Exception var46) {
         var46.printStackTrace();
      }
   }

   private static int c(int var0, int var1, int var2) {
      return Math.min(Math.max(var0, var1), var2);
   }

   private static int L(int var0) {
      byte var1;
      if (var0 > 0) {
         var1 = 1;
      } else if (var0 == 0) {
         var1 = 0;
      } else {
         var1 = -1;
      }

      int var2;
      if ((var2 = var0 * var1) > 44) {
         var2 = 22;
      } else if (var2 >= 22) {
         var2 = 16;
      } else if (var2 >= 6) {
         var2 = var2 * 70 / 100 + 1;
      } else if (var2 > 1) {
         var2 = 1;
      }

      return var2 * var1;
   }

   private static void c(boolean var0) {
      byte var1 = 32;
      boolean var2 = false;
      int var3 = Actor.player.yFixed;
      int var4;
      if (Q == 0) {
         Q = 0;
         if (Actor.z != null && Actor.z.state != 0 && GameLib.abs(Actor.player.xFixed - Actor.z.xFixed) > GameLib.getScreenWidth() / 5 << 8) {
            var4 = Actor.player.xFixed / 5 + (Actor.z.xFixed << 2) / 5;
            var3 = (Actor.player.yFixed >> 1) + (Actor.z.yFixed >> 1);
         } else {
            var4 = Actor.player.xFixed;
         }
      } else {
         a(0, 3, 4);
         if ((R = R + GameLib.frameDeltaMs) > 3 * GameLib.frameDeltaMs) {
            if (Q - Actor.player.xFixed < 0) {
               Q = Q + Actor.player.velX + 6656;
            }

            if (Q - Actor.player.xFixed > 0) {
               Q = Q + Actor.player.velX - 6656;
            }
         }

         var4 = Actor.player.xFixed;
         if (Math.abs(Q - Actor.player.xFixed) <= 6656 && R > 3 * GameLib.frameDeltaMs) {
            Q = 0;
         }
      }

      boolean var5 = true;
      short var6 = 16416;
      if ((16416 & keysPressed) == 0) {
         S = false;
      }

      int var7;
      if (Actor.player.state == 2) {
         if (Actor.player.params[0] < 0) {
            var1 = -32;
         }

         var7 = var1 * Actor.player.U / 5120;
      } else {
         if ((Actor.player.drawFlags & 1) != 0) {
            var1 = -32;
         }

         var7 = var1 * Math.abs(Actor.player.velX) / 5120;
      }

      if (cE != var7) {
         if (cE < var7) {
            cE += 4;
         }

         if (cE > var7) {
            cE -= 4;
         }

         if (Math.abs(cE - var7) <= 4) {
            cE = var7;
         }
      }

      int var8 = (var4 >> 8) - (viewWidth >> 1) + cE + cG;
      int var9 = (var3 >> 8) - (o << 1) / 3 + cH;
      if (n(B) && (Actor.player.getAnim() == 239 || Actor.player.getAnim() == 240)) {
         var9 += Actor.player.bbox[3] - Actor.player.bbox[1] >> 8;
      }

      if ((
            n(B)
               || o(B) && Actor.A != null && Actor.A.state != 15 && Actor.A.state != 14 && Actor.A.state != 16 && Actor.A.state != 19 && Actor.A.state != 28
               || Actor.X-- > 0
         )
         && !var0) {
         int var10 = c(var8, cameraMinX, cameraMaxX);
         cameraX = cameraX + L(var10 - cameraX);
         int var11 = c(var9, x, v);
         cameraY = cameraY + L(var11 - cameraY);
      } else {
         cameraX = var8;
         cameraY = var9;
      }

      if (cameraX > cameraMaxX) {
         cameraX = cameraMaxX;
      }

      if (cameraY > v) {
         cameraY = v;
      }

      if (cameraX < cameraMinX) {
         cameraX = cameraMinX;
      }

      if (cameraY < x) {
         cameraY = x;
      }
   }

   public static void a(int var0, int var1, int var2) {
      cI = 0;
      cJ = var2 * GameLib.frameDeltaMs;
      cK = var0;
      cL = var1;
   }

   protected final void keyPressed(int var1) {
      cM = cM | M(var1);
   }

   protected final void keyRepeated(int var1) {
   }

   protected final void keyReleased(int var1) {
      cT[cW] = var1 - 48;
      if (var1 == 35) {
         cU = true;
      }

      if (++cW >= cT.length) {
         cW = 0;
      }

      int var3 = M(var1);
      if ((keysPressed & var3) != 0) {
         cM &= ~var3;
         return;
      } else {
         cN |= var3;
      }
   }

   private static int M(int var0) {
      if (var0 < 0) {
         var0 = -var0;
      }

      switch(var0) {
          case 49:
              return 2;
          case 50:
              return 4;
          case 51:
              return 8;
          case 52:
              return 16;
          case 53:
              return 32;
          case 54:
              return 64;
          case 55:
              return 128;
          case 56:
              return 256;
          case 57:
              return 512;
          case 42:
              return 262144;
          case 48:
              return 1;
          case 35:
              return 524288;
          case -1:
          case 1:
              return 1024;
          case -2:
          case 2:
              return 2048;
          case -3:
          case 3:
              return 4096;
          case -4:
          case 4:
              return 8192;
          case -5:
          case 5:
              return 16384;
          case -6:
          case 6:
              return 32768;
          case -7:
          case 7:
              return 65536;
          case 0:
          case 8:
          case 9:
          case 10:
          case 11:
          case 12:
          case 13:
          case 14:
          case 15:
          case 16:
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
          case 36:
          case 37:
          case 38:
          case 39:
          case 40:
          case 41:
          case 43:
          case 44:
          case 45:
          case 46:
          case 47:
          default:
              return 0;
          }
   }

   public static boolean a(boolean var0) {
      if (keysHeld != 0) {
          return true;
      } else {
          return false;
      }
   }

   public static boolean a(int var0, boolean var1) {
      if (var1) {
          if ((var0 & keysPressed) != 0) {
              return true;
          } else {
              return false;
          }
      } else {
          if ((var0 & keysHeld) != 0) {
              return true;
          } else {
              return false;
          }
      }
   }

   public static void r(int var0) {
      keysPressed &= ~var0;
      keysHeld &= ~var0;
      cM &= ~var0;
   }

   private static void a(int[] var0) {
      if (cO == null) {
         cO = new int[600][];
         cP = 0;
      }

      if (cP < cO.length) {
         cO[cP++] = var0;
         return;
      } else {
         System.out.println("_segment_raw_data out of index!! ");
      }
   }

   private static void T() {
      for (int var0 = 0; var0 < cP; var0++) {
         if (cO[var0][5] != -1) {
            int var1 = -1;

            for (int var2 = 0; var2 < cP; var2++) {
               if (cO[var2][0] == cO[var0][5]) {
                  var1 = var2;
                  break;
               }
            }

            cO[var0][5] = var1;
         }
      }

      for (int var3 = 0; var3 < cP; var3++) {
         if (cO[var3][1] == 0) {
            int var4 = 0;
            boolean var5 = false;

            for (int var6 = var3; cO[var6][5] != -1; var6 = cO[var6][5]) {
               var4++;
            }

            int var8 = 6 + (var4 << 1) + (var4 - 1) + (var4 - 1);
            Actor.J[Actor.K] = new int[var8];
            int[] var9;
            (var9 = Actor.J[Actor.K])[0] = cO[var3][2];
            var9[1] = var4 - 1;
            int var10 = 6;
            int var11 = cO[var3][5];

            for (int var12 = 0; var12 < var4; var12++) {
               var9[var10++] = cO[var11][3] << 8;
               var9[var10++] = cO[var11][4] << 8;
               var11 = cO[var11][5];
            }

            for (int var13 = cO[var3][5]; var13 != -1 && cO[var13][5] != -1; var13 = cO[var13][5]) {
               int var14;
               if ((var14 = cO[var13][5]) != -1) {
                  int var15 = cO[var13][3];
                  int var16 = cO[var13][4];
                  int var17 = cO[var14][3];
                  int var18 = cO[var14][4];
                  var9[var10++] = Actor.approxDistance(var15 - var17, var16 - var18) << 8;
               }
            }

            int var19;
            if ((var19 = cO[var3][5]) != -1) {
               while (cO[var19][5] != -1) {
                  var9[var10++] = cO[var19][2];
                  var19 = cO[var19][5];
               }

               int var20 = Actor.K;
               int[] var21;
               (var21 = Actor.J[var20])[2] = Integer.MAX_VALUE;
               var21[3] = Integer.MAX_VALUE;
               var21[4] = 0;
               var21[5] = 0;
               int var22 = Actor.s(var20);

               for (byte var23 = 6; var23 < (var22 << 1) + 2 + 6; var23 += 2) {
                  int var24 = var21[var23];
                  int var25 = var21[var23 + 1];
                  if (var24 < var21[2]) {
                     var21[2] = var24;
                  }

                  if (var24 > var21[4]) {
                     var21[4] = var24;
                  }

                  if (var25 < var21[3]) {
                     var21[3] = var25;
                  }

                  if (var25 > var21[5]) {
                     var21[5] = var25;
                  }
               }

               var21[2] -= 12288;
               var21[4] += 12288;
               var21[3] -= 12288;
               var21[5] += 12288;
               Actor.K++;
            }
         }
      }

      cO = null;
      cP = 0;
   }

   static final int d(Actor var0) {
      for (int var1 = 0; var1 < cR; var1++) {
         if (Actor.pointInRect(var0.xFixed, var0.yFixed, V[var1])) {
            return var1;
         }
      }

      return -1;
   }

   private static void U() {
      if (cU) {
         cS = "";

         for (int var0 = 0; var0 < cW - 1; var0++) {
            cS = cS + Integer.toString(cT[var0]);
         }

         cW = 0;
         cU = false;
      }

      for (int var1 = 0; var1 < cX.length; var1++) {
         if (cS.equals(cX[var1])) {
            cV ^= 1 << var1;
            cS = "";
         }
      }

      if (s(2)) {
         Graphics var2 = GameLib.graphics;
         GameLib.graphics.setColor(0);
         var2.fillRect(0, 0, viewWidth, 24);
         var2.setColor(16711680);
         int var3 = Math.max(1, GameLib.frameDeltaMs);
         var2.drawString("fps: " + (1000 / var3 + (1000 % var3 >= var3 / 2 ? 1 : 0)), 2, 2, 0);
      }

      if (s(3)) {
         Graphics var4 = GameLib.graphics;
         long var5 = Runtime.getRuntime().totalMemory() / 1024L;
         long var7 = Runtime.getRuntime().freeMemory() / 1024L;
         var4.drawString("U:" + (var5 - var7) + " T:" + var5 + " F:" + var7, viewWidth - 2, 2, 24);
      }
   }

   public static final boolean s(int var0) {
      if ((cV & 1 << var0) != 0) {
          return true;
      } else {
          return false;
      }
   }

   public static void q() {
      cA = B;
      cz = Actor.player.saveState();

      for (int var0 = 0; var0 < 360; var0++) {
         if (I[var0] != null && (I[var0][0] & 4) != 0) {
            cs[var0] = 1;
         }
      }

      cy = null;
      (cy = new int[9])[0] = ag;
      cy[1] = cameraX;
      cy[2] = cameraY;
      cy[3] = ae;
      cy[4] = af;
      cy[6] = cameraMaxX;
      cy[8] = v;
      cy[5] = cameraMinX;
      cy[7] = x;
      a(1, -1, false);
   }

   static void r() {
      if (y != null) {
         y.state = 0;
         y.A();
         y = null;
      }

      Q = 0;
   }

   private static void V() {
      M = new Actor[30];
      N = 0;
      cw = new Actor[25];
      cx = 0;
      levelActors = null;
      levelActorCount = 0;
      I = null;
      cs = null;
      cv = 0;
      actorPool = null;
      usedActorSlot = null;
      cu = 0;
      ct = null;
   }

   static void t(int var0) {
      dR = true;
      dV = true;
      if (W) {
         W();
      }

      if (var0 == 0) {
         V();
         r();
         Actor.clearStaticActors();
         a(ck);
         K(0);
         q();
         bz = 0;
      } else if (var0 == 1) {
         int var1 = levelActorCount;

         while (levelActors[var1 - 1] != Actor.player) {
            try {
               if (levelActors[var1 - 1] == Actor.z) {
                  var1--;
               } else {
                  f(levelActors[var1 - 1]);
                  var1--;
               }
            } catch (Exception var7) {
               var7.printStackTrace();
               break;
            }
         }

         y = null;
         Actor.D = null;
         if (cA == B) {
            if (Actor.player != null && cz != null) {
               Actor.player.loadState(cz);
               Actor.player.params[20] = 20000;
               Actor.player.state = 0;
               Actor.player.q = 0;
               Actor.player.setAnim(0, 0);
               Actor.player.H = new byte[3][8];
            }

            if (Actor.aa != -1) {
               I[Actor.aa][8] = 0;
            }

            for (int var3 = 0; var3 < 360; var3++) {
               short[] var4;
               if (I[var3] != null && ((var4 = I[var3])[0] & 4) != 0 && cs[var3] == 0) {
                  var4[0] = (short)(var4[0] & -5);
               }
            }

            for (int var5 = 0; var5 < 10; var5++) {
               if (ct[var5] != null) {
                  short[] var6;
                  (var6 = ct[var5])[0] = 0;
               }
            }

            if (cy == null) {
               System.out.println("error _savedParam = null");
            } else {
               ag = cy[0];
               cameraX = cy[1];
               cameraY = cy[2];
               ae = cy[3];
               af = cy[4];
               cameraMaxX = cy[6];
               v = cy[8];
               cameraMinX = cy[5];
               x = cy[7];
            }
         }
      }

      S();
      Player.O();
      c(true);
      P = 1;
      k(0);
      l(0);
   }

   static boolean u(int var0) {
      String var1 = "StartTask(" + var0 + ")";
      System.out.println(var1);
      if (!W) {
         W = true;
         dm = false;
      }

      if (var0 < 0) {
         da = -1;
         di = 0;
         dj = 0;
         dk = 0;
         return false;
      } else {
         da = 0;
         db = 1;

         for (dc = GameLib.readShortLE(cY, db); da < var0; dc = GameLib.readShortLE(cY, db)) {
            da++;
            db = db + 2 + dc;
         }

         db += 2;
         String var2 = "TaskLength: " + dc + " bytes";
         System.out.println(var2);
         dc = dc + db;
         dd = db;
         de = 0;
         df = 0;
         di = 0;
         dj = 0;
         dk = 0;
         X = new Actor[40];
         dl = new int[32];
         dg = cameraX << 8;
         dh = cameraY << 8;
         cZ = false;
         return true;
      }
   }

   static void s() {
      if (!W) {
          return;
      }
      String var0 = "StopTask()";
      System.out.println(var0);
      W = false;
      dR = true;
      dV = true;
      X = null;
      dl = null;
      cZ = false;
      ag = 0;
   }

   private static void W() {
      dm = true;

      do {
         dR = true;
         dV = true;
         X();

         for (int var0 = 39; var0 >= 0; var0--) {
            Actor var1;
            if ((var1 = X[var0]) != null) {
               var1.q(GameLib.frameDeltaMs);
            }
         }
      } while (dd < dc && de != 0);

      if (dm && dC != null) {
         b(dC);
         dC = null;
      }

      s();
   }

   private static void X() {
      if (dd == dc && df == 0) {
         s();
         return;
      } else {
         if (dk > 0) {
            dg = ((dk - 1) * dg + di) / dk;
            dh = ((dk - 1) * dh + dj) / dk;
            dk--;
         }

         for (int var0 = 0; var0 < 40; var0++) {
            Actor var1;
            if ((var1 = X[var0]) != null && (var1.drawFlags & 536870912) == 0) {
               var1.q(GameLib.frameDeltaMs);
               var1.B();
               if ((var1.drawFlags & 134217728) != 0 && var1.s()) {
                  var1.w();
                  var1.i = 0;
                  var1.j = 0;
               }
            }
         }

         do {
            if (dn && df <= 0 && dr && !dm) {
               df = do_;
            }

            if (df > 0) {
               df--;
               return;
            }

            if (dn) {
               dn = false;
               dr = false;
            }

            if (dd >= dc) {
               return;
            }

            int var2 = dd;
            byte var3 = cY[dd++];
            de++;
            switch (var3) {
               case 11:
                  short var4 = GameLib.readShortLE(cY, dd);
                  dd += 2;
                  short var5 = GameLib.readShortLE(cY, dd);
                  dd += 2;
                  int var6 = cY[dd++] & 255;
                  String var7 = "Camera.MoveTo(" + var4 + ", " + var5 + ", " + var6 + ");";
                  System.out.println(var7);
                  di = var4 << 8;
                  dj = var5 << 8;
                  if (var6 == 0) {
                     dg = di;
                     dh = dj;
                  }

                  dk = var6;
                  break;
               case 12:
               case 13:
               case 14:
               case 15:
               case 16:
               case 17:
               case 18:
               case 19:
               case 20:
               case 28:
               case 32:
               case 34:
               case 35:
               case 36:
               case 37:
               case 38:
               case 39:
               case 40:
               case 44:
               case 45:
               default:
                  String var65 = "ERROR !!! (Instr: " + de + ",  OpCodePos: " + dd + "/" + dc + ")";
                  System.out.println(var65);
                  break;
               case 21:
                  int var8 = cY[dd++] & 255;
                  int var9 = cY[dd++] & 255;
                  int var10 = cY[dd++] & 255;
                  short var11 = GameLib.readShortLE(cY, dd);
                  dd += 2;
                  short var12 = GameLib.readShortLE(cY, dd);
                  dd += 2;
                  int var13 = cY[dd++] & 255;
                  String var14 = "Sprite[" + var8 + "].New(" + var9 + ", " + var10 + ", " + var11 + ", " + var12 + ", " + var13 + ");";
                  System.out.println(var14);
                  X[var8] = new Actor(var10, var11, var12, var13);
                  break;
               case 22:
                  int var15 = cY[dd++] & 255;
                  String var16 = "Sprite[" + var15 + "].Delete();";
                  System.out.println(var16);
                  X[var15] = null;
                  break;
               case 23:
                  int var17 = cY[dd++] & 255;
                  int var18 = GameLib.readIntLE(cY, dd);
                  dd += 4;
                  String var19 = "Sprite[" + var17 + "].AddFlags(0x" + Integer.toHexString(var18) + ");";
                  System.out.println(var19);
                  X[var17].drawFlags |= var18;
                  break;
               case 24:
                  int var20 = cY[dd++] & 255;
                  int var21 = GameLib.readIntLE(cY, dd);
                  dd += 4;
                  String var22 = "Sprite[" + var20 + "].RemoveFlags(0x" + Integer.toHexString(var21) + ");";
                  System.out.println(var22);
                  X[var20].drawFlags &= ~var21;
                  break;
               case 25:
                  int var23 = cY[dd++] & 255;
                  int var24;
                  if ((var24 = cY[dd++] & 255) == 255) {
                     var24 = -1;
                  }

                  int var25;
                  if ((var25 = cY[dd++] & 255) == 255) {
                     var25 = -1;
                  }

                  String var26 = "Sprite[" + var23 + "].SetModule(" + var24 + ", " + var25 + ");";
                  System.out.println(var26);
                  if (var24 < 0 && var25 < 0) {
                     X[var23].aframeTimer = 0;
                  } else {
                     X[var23].setAnim(var24, 0);
                     X[var23].setAFrame(var25);
                     X[var23].aframeTimer = -1;
                  }
                  break;
               case 26:
                  int var27 = cY[dd++] & 255;
                  int var28 = cY[dd++] & 255;
                  String var29 = "Sprite[" + var27 + "].SetAnim(" + var28 + ");";
                  System.out.println(var29);
                  X[var27].setAnim(var28, 0);
                  break;
               case 27:
                  int var30 = cY[dd++] & 255;
                  int var31 = cY[dd++] & 255;
                  int var32 = cY[dd++] & 255;
                  String var33 = "Sprite[" + var30 + "].SetAnimEx(" + var31 + ", " + var32 + ");";
                  System.out.println(var33);
                  X[var30].setAnim(var31 + dl[var32], 0);
                  break;
               case 29:
                  int var34 = cY[dd++] & 255;
                  String var35 = "Sprite[" + var34 + "].ApplyAnimOff();";
                  System.out.println(var35);
                  X[var34].w();
                  break;
               case 30:
                  int var36 = cY[dd++] & 255;
                  short var37 = GameLib.readShortLE(cY, dd);
                  dd += 2;
                  short var38 = GameLib.readShortLE(cY, dd);
                  dd += 2;
                  String var39 = "Sprite[" + var36 + "].SetPos(" + var37 + ", " + var38 + ");";
                  System.out.println(var39);
                  X[var36].xFixed = var37 << 8;
                  X[var36].yFixed = var38 << 8;
                  break;
               case 31:
                  int var62 = cY[dd++] & 255;
                  short var63 = GameLib.readShortLE(cY, dd);
                  dd += 2;
                  short var64 = GameLib.readShortLE(cY, dd);
                  dd += 2;
                  if (X[var62].params == null) {
                     X[var62].params = new int[2];
                  }

                  X[var62].params[0] = var63 << 8;
                  X[var62].params[1] = var64 << 8;
                  break;
               case 33:
                  int var40 = cY[dd++] & 255;
                  int var41 = cY[dd++] & 255;
                  String var42 = "Sprite[" + var40 + "].SetPalette(" + var41 + ");";
                  System.out.println(var42);
                  X[var40].q = var41;
                  break;
               case 41:
                  int var43 = cY[dd++] & 255;
                  String var44 = "WaitEndAnim(" + var43 + ");";
                  System.out.println(var44);
                  if (!X[var43].s() && !dm) {
                     dd = var2;
                     de--;
                     return;
                  }
                  break;
               case 42:
                  int var45 = cY[dd++] & 255;
                  String var46 = "Wait(" + var45 + ");";
                  System.out.println(var46);
                  df = var45;
                  break;
               case 43:
                  int var47 = cY[dd++] & 255;
                  int var48 = cY[dd++] & 255;
                  String var49 = "Event(" + var47 + ", " + var48 + ");";
                  System.out.println(var49);
                  String var52 = "TriggerEvent(" + var47 + ", " + var48 + ")...";
                  System.out.println(var52);
                  if (var47 == 0) {
                     switch (var48) {
                        case 0:
                           Player.ad = 0;
                           Player.ae = 0;
                           break;
                        case 1:
                           Player.ad = 294910;
                           Player.ae = -1;
                           r(-1);
                           Actor.player.a(0, true);
                           break;
                        case 2:
                           Actor.player.drawFlags &= -8388609;
                           break;
                        case 3:
                           Actor.player.drawFlags |= 8388608;
                           Actor.player.velX = 0;
                           Actor.player.velY = 0;
                           break;
                        case 4:
                           Player.ad = 0;
                           Actor.player.drawFlags &= -8388609;
                           break;
                        case 5:
                           Actor.player.M();
                           break;
                        case 6:
                           Actor.player.N();
                     }
                  } else if (var47 == 4) {
                     switch (var48) {
                        case 0:
                           dG = 0;
                           dH = 0;
                           dF = 0;
                           break;
                        case 1:
                           dH = 70;
                           dG = 1;
                           dF = 70;
                           break;
                        case 2:
                           dH = 70;
                           dG = 2;
                           break;
                        case 3:
                           dH = 70;
                           dG = 3;
                           break;
                        case 4:
                           dH = 16;
                           dG = 4;
                           dF = 16;
                           break;
                        case 5:
                           dH = 16;
                           dG = 5;
                           break;
                        case 6:
                           dH = 16;
                           dG = 3;
                     }
                  } else if (var47 == 3) {
                     b(-1, -1, true);
                     dV = true;
                     dR = true;
                     Actor var54;
                     if ((var54 = q(var48)) != null) {
                        var54.m();
                     }
                  } else if (var47 == 6) {
                     Actor var56;
                     if ((var56 = q(var48)) != null) {
                        var56.n();
                     }
                  } else if (var47 == 12) {
                     dI = 1;
                     dJ = 80;
                  } else if (var47 == 13) {
                     dI = 3;
                  } else if (var47 == 14) {
                     dI = 2;
                  } else if (var47 == 2) {
                     ag = var48;
                     cE = 0;
                     dR = true;
                     dV = true;
                  } else if (var47 == 10) {
                     Player.A(var48);
                  } else if (var47 == 21) {
                     Actor.u(var48);
                  } else if (var47 == 19) {
                     if (var48 == 0) {
                        cZ = false;
                        b(-1, -1, true);
                     } else if (var48 == 1) {
                        cZ = true;
                        b(-1, 154, true);
                     }
                  } else if (var47 == 18) {
                     if (var48 == 0) {
                        Actor.player.params[19] = 1;
                     } else if (var48 == 1) {
                        Actor.player.params[19] = 0;
                     }
                  } else if (var47 == 7) {
                     Actor var58;
                     if ((var58 = q(var48)) != null) {
                        b(var58);
                     }
                  } else if (var47 == 20) {
                     if (var48 == 0) {
                        Y = false;
                     } else if (var48 == 1) {
                        dV = true;
                        dR = true;
                        Y = true;
                     }
                  } else if (var47 == 22) {
                     a(0, 3, var48);
                  } else if (var47 == 23) {
                     Actor.player.w(var48);
                  } else if (var47 == 24) {
                     g(1, var48);
                  } else if (var47 == 25) {
                     g(2, var48);
                  } else if (var47 == 31) {
                     g(3, var48);
                  } else if (var47 == 26) {
                     df = var48;
                     do_ = var48;
                     dn = true;
                  } else if (var47 == 27) {
                     if (dC != null) {
                        dE = true;
                        dC.velX = -dC.velX;
                        dC.velY = -dC.velY;
                        dD = 0;
                        df = do_;
                        dn = true;
                        dr = true;
                     } else {
                        dr = false;
                     }
                  }
                  break;
               case 46:
                  int var59 = cY[dd++] & 255;
                  int var60 = cY[dd++] & 255;
                  String var61 = "SetAnimBase(" + var59 + ", " + var60 + ");";
                  System.out.println(var61);
                  dl[var59] = var60;
            }
         } while (dd != dc);

         String var66 = "--- END ---";
         System.out.println(var66);
      }
   }

   private static void g(int var0, int var1) {
      dp = var0;
      dq = var1;
      dr = true;
      dE = false;
      if (dp < 3 && X[dp] != null) {
         ds = (X[dp].xFixed >> 8) - Entity.getScrollX(1);
         dt = (X[dp].yFixed >> 8) - (Entity.getScrollY(1) - viewOffsetY) - 7;
         if (ds > 88) {
            ds -= 48;
         }
      } else if (dp == 3) {
         if (dC == null) {
            (dC = Actor.createDynamicActor(68, 41, Actor.player.xFixed >> 8, (Actor.player.yFixed >> 8) - 20, null)).velX = 512;
            dC.velY = -512;
            dC.layer = Actor.player.layer;
            dC.drawFlags |= -1073741824;
            dC.setAnim(1, 6);
            dD = 0;
         } else {
            dD = 16;
         }

         ds = (dC.xFixed >> 8) - Entity.getScrollX(1);
         dt = (dC.yFixed >> 8) - (Entity.getScrollY(1) - viewOffsetY) - 7;
         if (ds > 88) {
            ds -= 48;
         }
      }

      dw = (0 - ds) / 7;
      dx = (0 - dt) / 7;
      du = 48;
      dv = 7;
      int var2 = dq;
      StringBuffer var10000 = new StringBuffer().append("\\4");
      short var3 = 217;
      String var5 = var10000.append(GameLib.getText(217).toUpperCase()).append(" \\1").append(GameLib.getText(var2).toUpperCase()).toString();
      if (dp == 1 && (Player.ab & 1) != 0) {
         var10000 = new StringBuffer().append("\\4");
         short var6 = 218;
         var5 = var10000.append(GameLib.getText(218).toUpperCase()).append(" \\1").append(GameLib.getText(var2).toUpperCase()).toString();
      } else if (dp == 2) {
         var10000 = new StringBuffer().append("\\4");
         short var8 = 220;
         var5 = var10000.append(GameLib.getText(220).toUpperCase()).append(" \\1").append(GameLib.getText(var2).toUpperCase()).toString();
      } else if (dp == 3) {
         var10000 = new StringBuffer().append("\\4");
         short var10 = 219;
         var5 = var10000.append(GameLib.getText(219).toUpperCase()).append(" \\1").append(GameLib.getText(var2).toUpperCase()).toString();
      }

      cc = var5;
      cc = F[0].wrapText(cc, GameLib.getScreenWidth() - 10);
      int var12 = 0;
      int var21 = 0;
      int var14 = 0;

      do {
         var14++;
         if ((var21 = cc.indexOf(10, var21)) >= 0 && var21 != cc.length() - 1) {
            var21++;
         } else {
            var21 = -1;
         }
      } while (var21 >= 0);

      int var15;
      String[] var16 = new String[var15 = (var14 >> 1) + var14 % 2];

      for (int var17 = 0; var17 < var15; var17++) {
         var16[var17] = "";
      }

      int var22 = 0;

      for (int var19 = 0; var19 < var15; var19++) {
         int var20 = 0;

         do {
            var20++;
            if ((var22 = cc.indexOf(10, var22)) >= 0 && var22 != cc.length() - 1) {
               var16[var19] = var16[var19] + cc.substring(var12, var22) + '\n';
               var12 = ++var22;
            } else {
               var22 = cc.length();
               var16[var19] = var16[var19] + cc.substring(var12, var22);
               var20 = 2;
            }
         } while (var20 >= 2);
      }

      dB = var16;
      dy = 0;
      dz = dB.length;
   }

   private static void a(Graphics var0, int var1, int var2, int var3, int var4, int var5) {
      boolean var6 = false;
      int var7 = var5;
      boolean var8 = false;
      int var9 = var0.getColor();

      for (int var10 = 0; var10 < var4; var10++) {
         byte var11 = 0;
         if (var10 == 0 || var10 == var4 - 1) {
            var11 = 5;
         }

         if (var10 == 1 || var10 == var4 - 2) {
            var11 = 3;
         }

         if (var10 == 2 || var10 == var4 - 3) {
            var11 = 2;
         }

         if (var10 == 3 || var10 == var4 - 4) {
            var11 = 1;
         }

         if (var10 == 4 || var10 == var4 - 5) {
            var11 = 1;
         }

         if (var10 == 0) {
            var0.setColor(var7);
            var0.drawLine(var1 + var11, var2, var1 + var3 - var11, var2);
         } else if (var10 == var4 - 1) {
            var0.setColor(var7);
            var0.drawLine(var1 + var11, var2 + var10, var1 + var3 - var11, var2 + var10);
         } else {
            var0.setColor(var7);
            var0.drawLine(var1 + var11, var2 + var10, var1 + var11 + 1, var2 + var10);
            var0.drawLine(var1 + var11 + 2, var2 + var10, var1 + var3 - var11 - 2, var2 + var10);
            var0.setColor(var7);
            var0.drawLine(var1 + var3 - var11 - 1, var2 + var10, var1 + var3 - var11, var2 + var10);
         }
      }

      var0.setColor(var9);
   }

   static void f(int var0, int var1) {
      int[][] var2 = new int[][]{{-1, 0}, {-1, 0}, {-1, 0}};
      int var3 = 0;

      for (int var4 = 0; var4 < dM.length; var4++) {
         if (dM[var4][0] != -1) {
            var2[var3] = dM[var4];
            var3++;
         }
      }

      dM = var2;
      if (var3 != dM.length) {
         dM[var3][0] = var0;
         dM[var3][1] = 3000;
         return;
      } else {
         int var5 = 0;

         for (int var6 = 1; var6 < dM.length; var6++) {
            var2[var5] = dM[var6];
            var5++;
         }

         var2[var5][0] = var0;
         var2[var5][1] = 3000;
         dM = var2;
      }
   }

   private static String b(long var0) {
      long var2 = var0 / 1000L / 60L;
      long var4 = var0 / 1000L - var2 * 60L;
      long var6 = (var0 - var4 * 1000L - var2 * 60L * 1000L) / 10L;
      String var8;
      if (var4 < 10L) {
         var8 = "0" + var4;
      } else {
         var8 = "" + var4;
      }

      return var2 + " : " + var8 + " : " + var6;
   }

   private static String c(long var0) {
      String var2 = "--  :  --  :  --";
      if (var0 <= 0L) {
          return var2;
      } else {
          return b(var0);
      }
   }

   static void t() {
      dW = false;
      bP = dK;
      if (bN) {
         aw = 2;
         ax = 23;
         w(4);
         return;
      } else {
         k(0);
         l(0);
         w(18);
      }
   }

   static void u() {
      dW = true;
      bP = 0L;
      if (bN) {
         aw = 2;
         ax = 23;
         w(4);
         return;
      } else {
         k(0);
         l(0);
         a(0, 3, false);
         w(19);
      }
   }

   static {
      int[] var10000 = new int[]{91, 69, 152, 72, 73, 75, 77};
   }
}
