import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class Sprite {
   private static byte[] PNG_SIGNATURE = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
   private static byte[] PNG_IHDR = new byte[]{73, 72, 68, 82};
   private static byte[] PNG_PLTE = new byte[]{80, 76, 84, 69};
   private static byte[] PNG_TRNS = new byte[]{116, 82, 78, 83};
   private static byte[] PNG_IDAT = new byte[]{73, 68, 65, 84};
   /** Chunk type "IEND"; unused, so the original's optimizer removed the field. */
   private static byte[] PNG_IEND_TYPE = new byte[]{73, 69, 78, 68};
   /** IHDR tail for 8-bit RGBA images; unused, so the original's optimizer removed the field. */
   private static byte[] PNG_IHDR_TAIL_RGBA = new byte[]{8, 6, 0, 0, 0};
   private static byte[] PNG_IHDR_TAIL = new byte[]{8, 3, 0, 0, 0};
   private static byte[] PNG_IEND = new byte[]{0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126};
   private static byte[] ZLIB_HEADER = new byte[]{120, -100, 1};
   private static int[] crcTable = new int[256];
   private int cachePool = -1;
   private static short[][] cacheSlotKeys;
   private static int[] cacheNextSlot;
   private static int[] cacheSlotCount;
   private static Sprite[][] cacheSlotOwners;
   private static int textWidth;
   private static int textHeight;
   private byte[] unusedData = null;
   private short[][] charMap;
   private short charMapBuckets;
   private int lineSpacing;
   private int lineHeight;
   private int fontTop;
   private int fontBaseline;
   private int spaceWidth;
   private boolean underlineMode = false;
   private boolean caretMode = false;
   private int[] unusedRect = new int[4];
   private static short[] lineBreaks;
   private static int substringStart = -1;
   private static int substringEnd = -1;
   private int savedPalette;
   private static int unusedI = -1;
   private static int unusedJ = -1;
   private static int boundsMode = 0;
   private static int[] pixelBuffer;
   private int moduleCount;
   private short[] moduleImageX;
   private short[] moduleImageY;
   private short[] moduleWidth;
   private short[] moduleHeight;
   private short[] moduleShapeData;
   private short[] moduleShapeIndex;
   private byte[] frameModuleCount;
   private short[] frameFirstModule;
   private byte[] frameRects;
   private short[] frameRectsShort;
   private short[] frameFirstRect;
   private byte[] fmoduleModule;
   private byte[] fmoduleX;
   private byte[] fmoduleY;
   private byte[] fmodulePalette;
   private byte[] fmoduleFlags;
   private byte[] animFrameCount;
   short[] animFirstAFrame;
   private byte[] aframeFrame;
   private byte[] aframeTime;
   byte[] aframeX;
   byte[] aframeY;
   private byte[] aframeFlags;
   private short[][] moduleRemaps;
   private int currentRemap;
   private byte[] moduleData;
   private int[] moduleDataOffset;
   private int flags;
   private int[][] palettes;
   private int paletteCount;
   private int colorsPerPalette;
   private int currentPalette;
   private boolean hasTransparency;
   private short pixelFormat;
   private int pixelMask;
   private int bitsPerPixel;
   private Image[][] imageCache;
   private static int[] FLIP_TO_TRANSFORM = new int[]{0, 2, 1, 3, 5, 7, 4, 6};
   private byte[] moduleType;
   private int[] moduleColor;
   private static int boundsMinX;
   private static int boundsMinY;
   private static int boundsMaxX;
   private static int boundsMaxY;
   private static int[] tempRect = new int[4];

   final void load(byte[] var1, int var2) {
      int var6 = 0;
      byte[] var7 = var1;
      Sprite var8 = this;
      if (var1 != null) {
         try {
            System.gc();
            var6++;
            int var10002 = ++var6;
            var6++;
            var8.flags = (var7[var10002] & 255) + ((var7[var6++] & 255) << 8) + ((var7[var6++] & 255) << 16) + ((var7[var6++] & 255) << 24);
            byte[] var9 = var7;
            Sprite var11 = var8;
            int var10 = var6 + 1;
            var8.moduleCount = (short)((var9[var6] & 255) + ((var9[var10++] & 255) << 8));
            if (var8.moduleCount > 0) {
               if ((var8.flags & 34) != 0) {
                  var8.moduleImageX = new short[var8.moduleCount];
                  var8.moduleImageY = new short[var8.moduleCount];
               }

               var8.moduleWidth = new short[var8.moduleCount];
               var8.moduleHeight = new short[var8.moduleCount];
               int var12 = 0;
               byte var13 = 0;
               short[][] var14 = null;
               var8.moduleType = new byte[var8.moduleCount];
               var8.moduleColor = new int[var8.moduleCount];
               boolean var15 = false;
               boolean var16 = false;
               boolean var17 = false;

               for (int var20 = 0; var20 < var11.moduleCount; var20++) {
                  boolean var21 = false;
                  boolean var22 = false;
                  if ((var9[var10] & 255) == 0) {
                     var10++;
                     var11.moduleType[var20] = 0;
                     var15 = false;
                     var16 = true;
                     var17 = true;
                  } else if ((var9[var10] & 255) == 255) {
                     var10++;
                     var11.moduleType[var20] = 1;
                     var15 = true;
                     var16 = false;
                     var17 = true;
                  } else if ((var9[var10] & 255) == 254) {
                     var10++;
                     var11.moduleType[var20] = 2;
                     var15 = true;
                     var16 = false;
                     var17 = true;
                  } else if ((var9[var10] & 255) == 253) {
                     var10++;
                     var11.moduleType[var20] = 5;
                     var15 = false;
                     var16 = false;
                     var17 = true;
                  } else if ((var9[var10] & 255) == 252) {
                     var10++;
                     var11.moduleType[var20] = 3;
                     var15 = true;
                     var16 = false;
                     var17 = true;
                     var21 = true;
                  } else if ((var9[var10] & 255) == 251) {
                     var10++;
                     var11.moduleType[var20] = 4;
                     var15 = true;
                     var16 = false;
                     var17 = true;
                     var21 = true;
                  } else if ((var9[var10] & 255) == 250) {
                     var10++;
                     var11.moduleType[var20] = 6;
                     var15 = true;
                     var16 = false;
                     var17 = false;
                     var22 = true;
                  } else if ((var9[var10] & 255) == 249) {
                     var10++;
                     var11.moduleType[var20] = 7;
                     var15 = true;
                     var16 = false;
                     var17 = false;
                     var22 = true;
                  }

                  if (var15) {
                     var11.moduleColor[var20] = (var9[var10++] & 255)
                        + ((var9[var10++] & 255) << 8)
                        + ((var9[var10++] & 255) << 16)
                        + ((var9[var10++] & 255) << 24);
                  }

                  if (var16 && (var11.flags & 32) != 0) {
                     var11.moduleImageX[var20] = (short)((var9[var10++] & 255) + ((var9[var10++] & 255) << 8));
                     var11.moduleImageY[var20] = (short)((var9[var10++] & 255) + ((var9[var10++] & 255) << 8));
                  }

                  if (var17) {
                     if ((var11.flags & 16) == 0) {
                        var11.moduleWidth[var20] = (short)(var9[var10++] & 255);
                        var11.moduleHeight[var20] = (short)(var9[var10++] & 255);
                     } else {
                        var11.moduleWidth[var20] = (short)((var9[var10++] & 255) + ((var9[var10++] & 255) << 8));
                        var11.moduleHeight[var20] = (short)((var9[var10++] & 255) + ((var9[var10++] & 255) << 8));
                     }
                  }

                  if (var21) {
                     if (var14 == null) {
                        var14 = new short[var11.moduleCount][];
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
                        var14 = new short[var11.moduleCount][];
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
                  var11.moduleShapeData = new short[var13];
                  var11.moduleShapeIndex = new short[var12 << 1];
                  int var25 = 0;
                  short var26 = 0;

                  for (short var27 = 0; var27 < var11.moduleCount; var27++) {
                     byte var28;
                     if (var11.moduleType[var27] == 3 || var11.moduleType[var27] == 4) {
                        var28 = 2;
                     } else if (var11.moduleType[var27] != 6 && var11.moduleType[var27] != 7) {
                        var28 = -1;
                     } else {
                        var28 = 4;
                     }

                     if (var28 > 0) {
                        var11.moduleShapeIndex[var25 << 1] = var27;
                        var11.moduleShapeIndex[(var25 << 1) + 1] = var26;

                        for (int var29 = 0; var29 < var28; var29++) {
                           var11.moduleShapeData[var26] = var14[var27][var29];
                           var26++;
                        }

                        var14[var27] = null;
                        var25++;
                     }
                  }
               }
            }

            byte[] var31 = var7;
            Sprite var33 = var8;
            int var32 = var10 + 1;
            short var34;
            if ((var34 = (short)((var31[var10] & 255) + ((var31[var32++] & 255) << 8))) > 0) {
               var8.fmoduleModule = new byte[var34];
               var8.fmoduleX = new byte[var34];
               var8.fmoduleY = new byte[var34];
               var8.fmoduleFlags = new byte[var34];
               if ((var8.flags & 16384) != 0) {
                  var8.fmodulePalette = new byte[var34];
               }

               for (int var35 = 0; var35 < var34; var35++) {
                  var33.fmoduleModule[var35] = var31[var32++];
                  var33.fmoduleX[var35] = var31[var32++];
                  var33.fmoduleY[var35] = var31[var32++];
                  if ((var33.flags & 16384) != 0) {
                     var33.fmodulePalette[var35] = var31[var32++];
                  }

                  var33.fmoduleFlags[var35] = var31[var32++];
               }
            }

            byte[] var37 = var7;
            int var38 = var32;
            Sprite var39 = var8;
            if ((var8.flags & 32768) != 0) {
               var38 = var32 + 1;
               short var40 = (short)((var37[var32] & 255) + ((var37[var38++] & 255) << 8));
               if ((var8.flags & 1024) == 0) {
                  var8.frameRects = new byte[var40 << 2];
                  System.arraycopy(var37, var38, var8.frameRects, 0, var40 << 2);
                  var38 += var40 << 2;
               } else {
                  var8.frameRectsShort = new short[var40 << 2];
                  var38 = readShorts(var37, var38, var8.frameRectsShort, 0, var40 << 2, false);
               }
            }

            short var41;
            if ((var41 = (short)((var37[var38++] & 255) + ((var37[var38++] & 255) << 8))) > 0) {
               var8.frameModuleCount = new byte[var41];
               var8.frameFirstModule = new short[var41];
               if ((var8.flags & 32768) != 0) {
                  var8.frameFirstRect = new short[var41 + 1];
               }

               short var42 = 0;

               for (int var43 = 0; var43 < var41; var43++) {
                  var39.frameModuleCount[var43] = var37[var38++];
                  int var248 = ++var38;
                  var38++;
                  var39.frameFirstModule[var43] = (short)((var37[var248] & 255) + ((var37[var38++] & 255) << 8));
                  if ((var39.flags & 32768) != 0 && (var39.flags & 32768) != 0) {
                     var39.frameFirstRect[var43] = var42;
                     var42 = (short)(var42 + var37[var38++]);
                  }
               }

               if ((var39.flags & 32768) != 0) {
                  var39.frameFirstRect[var39.frameFirstRect.length - 1] = var42;
               }

               if ((var39.flags & 1024) == 0) {
                  var38 += var41 << 2;
               } else {
                  var38 += var41 << 3;
               }
            }

            int var44 = var38;
            byte[] var45 = var7;
            Sprite var47 = var8;
            int var46 = var44 + 1;
            short var48;
            if ((var48 = (short)((var45[var44] & 255) + ((var45[var46++] & 255) << 8))) > 0) {
               var8.aframeFrame = new byte[var48];
               var8.aframeTime = new byte[var48];
               var8.aframeX = new byte[var48];
               var8.aframeY = new byte[var48];
               var8.aframeFlags = new byte[var48];

               for (int var49 = 0; var49 < var48; var49++) {
                  var47.aframeFrame[var49] = var45[var46++];
                  var47.aframeTime[var49] = var45[var46++];
                  var47.aframeX[var49] = var45[var46++];
                  var47.aframeY[var49] = var45[var46++];
                  var47.aframeFlags[var49] = var45[var46++];
               }
            }

            byte[] var51 = var7;
            Sprite var53 = var8;
            int var52 = var46 + 1;
            short var54;
            if ((var54 = (short)((var51[var46] & 255) + ((var51[var52++] & 255) << 8))) > 0) {
               var8.animFrameCount = new byte[var54];
               var8.animFirstAFrame = new short[var54];

               for (int var55 = 0; var55 < var54; var55++) {
                  var53.animFrameCount[var55] = var51[var52++];
                  int var255 = ++var52;
                  var52++;
                  var53.animFirstAFrame[var55] = (short)((var51[var255] & 255) + ((var51[var52++] & 255) << 8));
               }
            }

            if (var8.moduleCount <= 0) {
               System.gc();
            } else {
               if ((var8.flags & 16777216) != 0) {
                  byte[] var59 = var7;
                  Sprite var61 = var8;
                  if ((var8.flags & 16777216) != 0 && var52 < var7.length) {
                     int var60 = var52 + 1;
                     short var62 = (short)((var7[var52] & 255) + ((var7[var60++] & 255) << 8));
                     var8.paletteCount = var7[var60++] & 255;
                     var8.colorsPerPalette = var7[var60++] & 255;
                     if (var8.colorsPerPalette == 0) {
                        var8.colorsPerPalette = 256;
                     }

                     if (var8.palettes == null) {
                        var8.palettes = new int[16][];
                     }

                     for (int var63 = 0; var63 < var61.paletteCount; var63++) {
                        var61.palettes[var63] = new int[var61.colorsPerPalette];
                        if (var62 == -30584) {
                           for (int var64 = 0; var64 < var61.colorsPerPalette; var64++) {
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
                                 var61.hasTransparency = true;
                              }

                              var61.palettes[var63][var64] = var65;
                           }
                        } else if (var62 == 17476) {
                           for (int var66 = 0; var66 < var61.colorsPerPalette; var66++) {
                              short var67;
                              if (((var67 = (short)((var59[var60++] & 255) + ((var59[var60++] & 255) << 8))) & '\uf000') != 61440) {
                                 var61.hasTransparency = true;
                              }

                              var61.palettes[var63][var66] = (var67 & '\uf000') << 16
                                 | (var67 & '\uf000') << 12
                                 | (var67 & 3840) << 12
                                 | (var67 & 3840) << 8
                                 | (var67 & 240) << 8
                                 | (var67 & 240) << 4
                                 | (var67 & 15) << 4
                                 | var67 & 15;
                           }
                        } else if (var62 == 21781) {
                           for (int var68 = 0; var68 < var61.colorsPerPalette; var68++) {
                              short var69 = (short)((var59[var60++] & 255) + ((var59[var60++] & 255) << 8));
                              int var70 = -16777216;
                              if ((var69 & '耀') != 32768) {
                                 var70 = 0;
                                 var61.hasTransparency = true;
                              }

                              var61.palettes[var63][var68] = var70 | (var69 & 31744) << 9 | (var69 & 992) << 6 | (var69 & 31) << 3;
                           }
                        } else if (var62 == 25861) {
                           for (int var71 = 0; var71 < var61.colorsPerPalette; var71++) {
                              short var72 = (short)((var59[var60++] & 255) + ((var59[var60++] & 255) << 8));
                              int var73 = -16777216;
                              if (var72 == '\uf81f') {
                                 var73 = 0;
                                 var61.hasTransparency = true;
                              }

                              var61.palettes[var63][var71] = var73 | (var72 & '\uf800') << 8 | (var72 & 2016) << 5 | (var72 & 31) << 3;
                           }
                        }
                     }

                     var61.pixelFormat = (short)((var59[var60++] & 255) + ((var59[var60++] & 255) << 8));
                     if (var61.pixelFormat == 25840) {
                        int var74 = var61.colorsPerPalette - 1;
                        var61.pixelMask = 1;

                        for (var61.bitsPerPixel = 0; var74 != 0; var61.bitsPerPixel++) {
                           var74 >>= 1;
                           var61.pixelMask <<= 1;
                        }

                        var61.pixelMask--;
                     }

                     if (var61.moduleCount > 0) {
                        var61.moduleDataOffset = new int[var61.moduleCount];
                        int var75 = 0;
                        int var76 = var60;

                        for (int var77 = 0; var77 < var61.moduleCount; var77++) {
                           int var78;
                           if ((var61.flags & 128) != 0) {
                              var78 = (var59[var60++] & 255) + ((var59[var60++] & 255) << 8) + ((var59[var60++] & 255) << 16) + ((var59[var60++] & 255) << 24);
                           } else {
                              var78 = (short)((var59[var60++] & 255) + ((var59[var60++] & 255) << 8));
                           }

                           var61.moduleDataOffset[var77] = var75;
                           var75 += var78;
                           var60 += var78;
                        }

                        var60 = var76;
                        var61.moduleData = new byte[var75];

                        for (int var79 = 0; var79 < var61.moduleCount; var79++) {
                           int var80;
                           if ((var61.flags & 128) != 0) {
                              var80 = (var59[var60++] & 255) + ((var59[var60++] & 255) << 8) + ((var59[var60++] & 255) << 16) + ((var59[var60++] & 255) << 24);
                           } else {
                              var80 = (short)((var59[var60++] & 255) + ((var59[var60++] & 255) << 8));
                           }

                           System.arraycopy(var59, var60, var61.moduleData, var61.moduleDataOffset[var79], var80);
                           var60 += var80;
                        }
                     }
                  }
               }

               var8.moduleRemaps = new short[16][];
               var8.currentRemap = -1;
               System.gc();
            }
         } catch (Exception var83) {
         }
      }
   }

   final int getAFrameTime(int var1, int var2) {
      return this.aframeTime[this.animFirstAFrame[var1] + var2] & 0xFF;
   }

   final int getAFrameCount(int var1) {
      return this.animFrameCount[var1] & 0xFF;
   }

   private int getModuleWidth(int var1) {
      return this.moduleWidth[var1] & 65535;
   }

   private int getModuleHeight(int var1) {
      return this.moduleHeight[var1] & 65535;
   }

   final int getFrameWidth(int var1) {
      this.getFrameBounds(tempRect, var1, 0, 0, 0);
      return tempRect[2] - tempRect[0];
   }

   final int getFrameHeight(int var1) {
      this.getFrameBounds(tempRect, var1, 0, 0, 0);
      return tempRect[3] - tempRect[1];
   }

   private int getFrameFirstModuleX(int var1, int var2) {
      return this.getModuleX(this.frameFirstModule[var1]);
   }

   private int getFrame0ModuleY(int var1, int var2) {
      return this.getModuleY(this.frameFirstModule[0] + var2);
   }

   /** X offset of frame module {@code index}. Inlined by the original's optimizer. */
   private int getModuleX(int index) {
      return this.fmoduleX[index];
   }

   /** Y offset of frame module {@code index}. Inlined by the original's optimizer. */
   private int getModuleY(int index) {
      return this.fmoduleY[index];
   }

   final int getAFrameFrame(int var1, int var2) {
      int var3 = this.animFirstAFrame[var1] + var2;
      return this.aframeFrame[var3] & 0xFF | (this.aframeFlags[var3] & 192) << 2;
   }

   final void getAFrameBounds(int[] var1, int var2, int var3, int var4, int var5, int var6) {
      boundsMinX = Integer.MAX_VALUE;
      boundsMinY = Integer.MAX_VALUE;
      boundsMaxX = Integer.MIN_VALUE;
      boundsMaxY = Integer.MIN_VALUE;
      boundsMode = 1;
      int var7 = var6;
      byte var8 = 0;
      byte var9 = 0;
      this.paintAFrame(null, var2, var3, var9, var8, var7, 0, 0);
      boundsMode = 0;
      var1[0] = boundsMinX;
      var1[1] = boundsMinY;
      var1[2] = boundsMaxX;
      var1[3] = boundsMaxY;
   }

   private void getFrameBounds(int[] var1, int var2, int var3, int var4, int var5) {
      boundsMinX = Integer.MAX_VALUE;
      boundsMinY = Integer.MAX_VALUE;
      boundsMaxX = Integer.MIN_VALUE;
      boundsMaxY = Integer.MIN_VALUE;
      boundsMode = 1;
      this.paintFrame((Graphics)null, var2, 0, 0, 0);
      boundsMode = 0;
      var1[0] = boundsMinX;
      var1[1] = boundsMinY;
      var1[2] = boundsMaxX;
      var1[3] = boundsMaxY;
   }

   final int getFrameCount() {
      if (this.frameModuleCount == null) {
          return 0;
      } else {
          return this.frameModuleCount.length;
      }
   }

   final int getFrameRectCount(int var1) {
      if (this.frameFirstRect != null) {
          return this.frameFirstRect[var1 + 1] - this.frameFirstRect[var1];
      } else {
          return 0;
      }
   }

   final void getAFrameRect(int var1, int var2, int var3, int[] var4, int var5) {
      int var6 = this.animFirstAFrame[var1] + var2;
      int var8 = this.aframeFrame[var6] & 255 | (this.aframeFlags[var6] & 192) << 2;
      this.getFrameRect(var8, var3, var4, var5 ^ this.aframeFlags[var6] & 15);
   }

   /** Copies rectangle {@code rect} of frame {@code frame}, flipped by {@code flags}, into {@code out}. Inlined by the original's optimizer. */
   private void getFrameRect(int frame, int rect, int[] out, int flags) {
      if (this.frameFirstRect != null && out != null) {
         short first = this.frameFirstRect[frame];
         short end;
         int count;
         int offset;
         if ((count = (end = this.frameFirstRect[frame + 1]) - first) > 0 && rect < count) {
            offset = first + rect << 2;
            if (this.frameRects != null) {
               out[0] = this.frameRects[offset];
               out[1] = this.frameRects[offset + 1];
               out[2] = this.frameRects[offset + 2] & 255;
               out[3] = this.frameRects[offset + 3] & 255;
            }

            if ((flags & 1) != 0) {
               out[0] = -out[0] - out[2];
            }

            if ((flags & 2) != 0) {
               out[1] = -out[1] - out[3];
            }
         } else {
            out[0] = 0;
            out[1] = 0;
            out[2] = 0;
            out[3] = 0;
         }
      }
   }

   final void paintAFrame(Graphics var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      int var9 = this.animFirstAFrame[var2] + var3;
      int var11 = this.aframeFrame[var9] & 255 | (this.aframeFlags[var9] & 192) << 2;
      int var14;
      if ((var6 & 1) != 0) {
         var14 = 0 + this.getAFrameX(var9);
      } else {
         var14 = 0 - this.getAFrameX(var9);
      }

      int var19;
      if ((var6 & 2) != 0) {
         var19 = 0 + this.getAFrameY(var9);
      } else {
         var19 = 0 - this.getAFrameY(var9);
      }

      this.paintFrameAt(var1, var11, var4 - var14, var5 - var19, var6 ^ this.aframeFlags[var9] & 15, var14, var19);
   }

   /** X offset of animation frame {@code index}. Inlined by the original's optimizer. */
   private int getAFrameX(int index) {
      return this.aframeX[index];
   }

   /** Y offset of animation frame {@code index}. Inlined by the original's optimizer. */
   private int getAFrameY(int index) {
      return this.aframeY[index];
   }

   final void paintFrame(Graphics var1, int var2, int var3, int var4, int var5) {
      this.paintFrameAt(var1, var2, var3, var4, var5, 0, 0);
   }

   private void paintFrameAt(Graphics var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      int var8 = this.frameModuleCount[var2] & 255;

      for (int var9 = 0; var9 < var8; var9++) {
         this.paintFrameModule(var1, var2, var9, var3, var4, var5, var6, var7);
      }
   }

   /** Paints module {@code index} of frame {@code frame}. Inlined by the original's optimizer. */
   private void paintFrameModule(Graphics g, int frame, int index, int x, int y, int flags, int offsetX, int offsetY) {
      int fmodule = this.frameFirstModule[frame] + index;
      int fmoduleFlags = this.fmoduleFlags[fmodule] & 255;
      int module = this.fmoduleModule[fmodule] & 255;
      if ((this.flags & 16384) != 0) {
         this.currentPalette = this.fmodulePalette[fmodule] & 255;
      }

      if ((fmoduleFlags & 16) != 0) {
         if ((flags & 1) != 0) {
            x -= this.getModuleX(fmodule);
         } else {
            x += this.getModuleX(fmodule);
         }

         if ((flags & 2) != 0) {
            y -= this.getModuleY(fmodule);
         } else {
            y += this.getModuleY(fmodule);
         }
      } else {
         if ((flags & 1) != 0) {
            x -= this.getModuleX(fmodule) + this.getModuleWidth(module);
         } else {
            x += this.getModuleX(fmodule);
         }

         if ((flags & 2) != 0) {
            y -= this.getModuleY(fmodule) + this.getModuleHeight(module);
         } else {
            y += this.getModuleY(fmodule);
         }
      }

      if ((fmoduleFlags & 16) != 0) {
         this.paintFrameAt(g, module, x, y, flags ^ fmoduleFlags & 15, offsetX, offsetY);
      } else {
         this.paintModule(g, module, x, y, flags ^ fmoduleFlags & 15);
      }
   }

   final void buildImageCache(int var1, int var2, int var3, int var4) {
      if (this.imageCache == null) {
         this.imageCache = new Image[this.paletteCount][];
      }

      if (this.moduleCount == 0) {
          return;
      }
      int var5 = this.moduleCount - 1;
      if ((this.flags & 16777216) != 0) {
            if (this.imageCache[var1] == null) {
               this.imageCache[var1] = new Image[this.moduleCount];
            }

            int var6 = this.currentPalette;
            this.currentPalette = var1;
            System.gc();

            for (int var7 = 0; var7 <= var5; var7++) {
               if (this.moduleType[var7] == 0) {
                  int var8 = this.getModuleWidth(var7);
                  int var9 = this.getModuleHeight(var7);
                  int[] var10;
                  if (var8 > 0 && var9 > 0 && (var10 = this.decodeModule(var7)) != null) {
                     boolean var11 = false;
                     int var12 = var8 * var9;

                     for (int var13 = 0; var13 < var12; var13++) {
                        if ((var10[var13] & 0xFF000000) != -16777216) {
                           var11 = true;
                           break;
                        }
                     }

                     this.imageCache[var1][var7] = Image.createRGBImage(var10, var8, var9, var11);
                  }
               }
            }

            System.gc();
            this.currentPalette = var6;
         }
      System.gc();
   }

   final void freeModuleData() {
      this.moduleData = null;
      this.moduleDataOffset = null;
      System.gc();
   }

   private int findModuleShape(int var1) {
       if (this.moduleShapeIndex != null) {
           for (int var2 = 0; var2 < this.moduleShapeIndex.length; var2 += 2) {
               if (this.moduleShapeIndex[var2] == var1) {
                   return this.moduleShapeIndex[var2 + 1];
               }
           }
       }
       return -1;
   }

   final void paintModule(Graphics var1, int var2, int var3, int var4, int var5) {
      if (this.currentRemap >= 0) {
         var2 = this.moduleRemaps[this.currentRemap][var2];
      }

      if (this.moduleType[var2] != 0 && var1 != null) {
         var1.setColor(this.moduleColor[var2]);
         switch(this.moduleType[var2]) {
             case 2:
                 var1.fillRect(var3, var4, this.getModuleWidth(var2), this.getModuleHeight(var2));
                 return;
             case 1:
                 var1.drawRect(var3, var4, this.getModuleWidth(var2), this.getModuleHeight(var2));
                 return;
             case 3:
             case 4:
                 int var6;
                 if ((var6 = this.findModuleShape(var2)) != -1) {
                     short var7 = this.moduleShapeData[var6];
                     short var8 = this.moduleShapeData[var6 + 1];
                     if (this.moduleType[var2] == 3) {
                         var1.drawArc(var3, var4, this.getModuleWidth(var2), this.getModuleHeight(var2), var7, var8);
                         return;
                     }
                     var1.fillArc(var3, var4, this.getModuleWidth(var2), this.getModuleHeight(var2), var7, var8);
                     return;
                 }
                 break;
             case 6:
             case 7:
                 int var9;
                 if ((var9 = this.findModuleShape(var2)) != -1) {
                     short var10 = this.moduleShapeData[var9];
                     short var11 = this.moduleShapeData[var9 + 1];
                     short var12 = this.moduleShapeData[var9 + 2];
                     short var13 = this.moduleShapeData[var9 + 3];
                     if (this.moduleType[var2] == 6) {
                         var1.drawLine(var3, var4, var3 + var10, var4 + var11);
                         var1.drawLine(var3 + var10, var4 + var11, var3 + var12, var4 + var13);
                         var1.drawLine(var3, var4, var3 + var12, var4 + var13);
                         return;
                     }
                     var1.fillTriangle(var3, var4, var3 + var10, var4 + var11, var3 + var12, var4 + var13);
                 }
             }
         return;
      } else {
         int var14 = this.getModuleWidth(var2);
         int var15 = this.getModuleHeight(var2);
         if (boundsMode == 1) {
            if (var3 < boundsMinX) {
               boundsMinX = var3;
            }

            if (var4 < boundsMinY) {
               boundsMinY = var4;
            }

            if (var3 + var14 > boundsMaxX) {
               boundsMaxX = var3 + var14;
            }

            if (var4 + var15 > boundsMaxY) {
               boundsMaxY = var4 + var15;
            }
            return;
         }

         if (var14 <= 0 || var15 <= 0) {
            return;
         }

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
         if ((this.flags & 16777216) != 0 && (this.flags & 16777216) != 0) {
            if (this.imageCache != null && this.imageCache[this.currentPalette] != null) {
               var21 = this.imageCache[this.currentPalette][var2];
            }

            if (var21 == null) {
               int[] var22;
               if ((var22 = this.decodeModule(var2)) == null) {
                  return;
               }

               var21 = Image.createRGBImage(var22, var14, var15, this.hasTransparency);
            }

            int var23 = var21.getWidth();
            int var24 = var21.getHeight();
            this.cacheModuleImage(var2, var21);
            if (isDrawable(this, var21, var3, var4, var23, var24, FLIP_TO_TRANSFORM[var5 & 7], 0, 0)) {
               if (FLIP_TO_TRANSFORM[var5 & 7] == 0) {
                  var1.drawImage(var21, var3, var4, 0);
                  return;
               }

               var1.drawRegion(var21, 0, 0, var23, var24, FLIP_TO_TRANSFORM[var5 & 7], var3, var4, 0);
            }
         }
      }
   }

   /** Stores {@code image} as the cached image of {@code module} when an image cache pool is in use. Inlined by the original's optimizer. */
   private void cacheModuleImage(int module, Object image) {
      if (this.cachePool >= 0 && this.imageCache[this.currentPalette][module] == null) {
         int var28 = cacheNextSlot[this.cachePool];
         short var29;
         int var30 = (var29 = cacheSlotKeys[this.cachePool][var28]) >> 10;
         int var31 = var29 & 1023;
         Sprite var32;
         if (var29 >= 0 && (var32 = cacheSlotOwners[this.cachePool][var28]) != null) {
            var32.imageCache[var30][var31] = null;
         }

         short var33 = (short)((module & 1023) + (this.currentPalette << 10));
         cacheSlotKeys[this.cachePool][var28] = var33;
         cacheSlotOwners[this.cachePool][var28] = this;
         cacheNextSlot[this.cachePool] = (cacheNextSlot[this.cachePool] + 1) % cacheSlotCount[this.cachePool];
         this.imageCache[this.currentPalette][module] = (Image)image;
      }
   }

   /** Returns whether {@code image} can be drawn; the region arguments are not checked. Inlined by the original's optimizer. */
   private static boolean isDrawable(Sprite sprite, Image image, int x, int y, int width, int height, int transform, int anchorX, int anchorY) {
      ignoreRegion(sprite, x, y, width, height, transform, anchorX, anchorY);
      if (image == null) {
         return false;
      }
      return true;
   }

   /** Does nothing: the original passed these region arguments along but never read them. Inlined by the original's optimizer. */
   private static void ignoreRegion(Sprite sprite, int x, int y, int width, int height, int transform, int anchorX, int anchorY) {
   }

   public static void initImageCachePools(int var0) {
      cacheSlotKeys = new short[2][];
      cacheSlotOwners = new Sprite[2][];
      cacheNextSlot = new int[2];
      cacheSlotCount = new int[2];
   }

   public static void createImageCachePool(int var0, int var1) {
      cacheSlotCount[var0] = var1;
      cacheSlotKeys[var0] = new short[var1];
      cacheSlotOwners[var0] = new Sprite[var1];

      for (int var2 = 0; var2 < cacheSlotKeys[var0].length; var2++) {
         cacheSlotKeys[var0][var2] = -1;
      }
   }

   public static void clearImageCachePool1(int var0) {
      cacheSlotKeys[1] = null;
      cacheSlotOwners[1] = null;
      cacheNextSlot[1] = 0;
      cacheSlotCount[1] = 0;
   }

   public final void useImageCachePool(int var1) {
      this.cachePool = var1;
      if (this.imageCache == null) {
         this.imageCache = new Image[this.paletteCount][];

         for (int var2 = 0; var2 < this.paletteCount; var2++) {
            this.imageCache[var2] = new Image[this.moduleCount];
         }
      }
   }

   private int[] decodeModule(int var1) {
      if (this.moduleDataOffset == null) {
         return null;
      } else if (this.moduleData == null) {
         return null;
      } else {
         this.decodePixels(this.moduleData, this.getModuleDataOffset(var1), this.getModuleWidth(var1), this.getModuleHeight(var1));
         return pixelBuffer;
      }
   }

   /** Where module {@code index}'s pixel data starts. Inlined by the original's optimizer. */
   private int getModuleDataOffset(int index) {
      return this.moduleDataOffset[index];
   }

   private void decodePixels(byte[] var1, int var2, int var3, int var4) {
      int var5 = 0;
      int var6 = var3 * var4;
      if (pixelBuffer == null) {
         pixelBuffer = new int[3000];
      }

      if (this.palettes != null) {
         int[] var8 = this.palettes[this.currentPalette];
         if (this.pixelFormat != 25840) {
            if (this.pixelFormat == 10225) {
               while (var5 < var6) {
                  int var13;
                  if ((var13 = var1[var2++] & 255) > 127) {
                     int var14 = var1[var2++] & 255;
                     int var15 = var8[var14];
                     var13 -= 128;

                     while (var13-- > 0) {
                        pixelBuffer[var5++] = var15;
                     }
                  } else {
                     pixelBuffer[var5++] = var8[var13];
                  }
               }
            } else if (this.pixelFormat == 22258) {
               while (var5 < var6) {
                  int var16;
                  if ((var16 = var1[var2++] & 255) > 127) {
                     var16 -= 128;

                     while (var16-- > 0) {
                        pixelBuffer[var5++] = var8[var1[var2++] & 255];
                     }
                  } else {
                     int var17 = var8[var1[var2++] & 255];

                     while (var16-- > 0) {
                        pixelBuffer[var5++] = var17;
                     }
                  }
               }
            } else if (this.pixelFormat == 5632) {
               while (var5 < var6) {
                  byte var18 = var1[var2++];
                  pixelBuffer[var5++] = var8[var18 >> 4 & 15];
                  pixelBuffer[var5++] = var8[var18 & 15];
               }
            } else if (this.pixelFormat == 1024) {
               while (var5 < var6) {
                  byte var19 = var1[var2++];
                  pixelBuffer[var5++] = var8[var19 >> 6 & 3];
                  pixelBuffer[var5++] = var8[var19 >> 4 & 3];
                  pixelBuffer[var5++] = var8[var19 >> 2 & 3];
                  pixelBuffer[var5++] = var8[var19 & 3];
               }
            } else if (this.pixelFormat == 512) {
               while (var5 < var6) {
                  byte var20 = var1[var2++];
                  pixelBuffer[var5++] = var8[var20 >> 7 & 1];
                  pixelBuffer[var5++] = var8[var20 >> 6 & 1];
                  pixelBuffer[var5++] = var8[var20 >> 5 & 1];
                  pixelBuffer[var5++] = var8[var20 >> 4 & 1];
                  pixelBuffer[var5++] = var8[var20 >> 3 & 1];
                  pixelBuffer[var5++] = var8[var20 >> 2 & 1];
                  pixelBuffer[var5++] = var8[var20 >> 1 & 1];
                  pixelBuffer[var5++] = var8[var20 & 1];
               }
            } else if (this.pixelFormat == 22018) {
               while (var5 < var6) {
                  pixelBuffer[var5++] = var8[var1[var2++] & 255];
               }
            }
         } else {
            while (var5 < var6) {
               int var10 = var1[var2++] & 255;
               int var11 = var8[var10 & this.pixelMask];
               int var12 = var10 >> this.bitsPerPixel;

               while (var12-- >= 0) {
                  pixelBuffer[var5++] = var11;
               }
            }
         }
      }
   }

   static int getTextHeight() {
      return textHeight;
   }

   final void setCharMap(short[] var1) {
      this.charMapBuckets = var1[0];
      this.charMap = new short[this.charMapBuckets][];
      int var2 = 1;

      for (int var3 = 0; var3 < this.charMapBuckets; var3++) {
         this.charMap[var3] = new short[2];
         this.charMap[var3][0] = var1[var2++];
         this.charMap[var3][1] = var1[var2++];
      }

      int var4 = var2;

      while (var4 < var1.length) {
         short var5 = var1[var4++];
         short var6;
         short[] var7;
         (var7 = new short[((var6 = var1[var4++]) << 1) + 2])[0] = this.charMap[var5][0];
         var7[1] = this.charMap[var5][1];

         for (int var8 = 0; var8 < var6; var8++) {
            var7[(var8 << 1) + 2] = var1[var4++];
            var7[(var8 << 1) + 3] = var1[var4++];
         }

         this.charMap[var5] = var7;
      }

      Sprite var9;
      (var9 = this).fontTop = -var9.getFrame0ModuleY(0, 0);
      var9.fontBaseline = var9.getFrame0ModuleY(0, 1);
      Sprite var10;
      (var10 = var9).lineSpacing = var10.getFrame0ModuleY(0, 2) - var10.getFrame0ModuleY(0, 1);
      var9.lineHeight = var9.fontTop + var9.fontBaseline;
      Sprite var11;
      (var11 = var9).spaceWidth = var11.getFrameFirstModuleX(var11.getCharFrame(32), 0);
   }

   private int getCharFrame(int var1) {
       int var2 = var1 % this.charMapBuckets;
       if (this.charMap[var2][0] == var1) {
           return this.charMap[var2][1];
       } else {
           int var3 = 2;
           int var4 = this.charMap[var2].length;
           while (var3 < var4 && this.charMap[var2][var3] != var1) {
               var3 += 2;
           }
           if (var3 >= var4) {
               return 1;
           } else {
               return this.charMap[var2][var3 + 1];
           }
       }
   }

   final int getLineSpacing() {
      return this.lineSpacing;
   }

   final void setLineSpacing(int var1) {
      this.lineSpacing = var1;
   }

   final int getLineHeight() {
      return this.lineHeight;
   }

   final String wrapText(String var1, int var2) {
      String var3 = "";
      short var4 = 0;
      short[] var31 = this.computeLineBreaks(var1, var2);

      for (int var32 = 0; var32 < var31[0]; var32++) {
         if (var4 != 0 && var1.charAt(var4) != '\n') {
            var3 = var3 + "\n";
         }

         var3 = var3 + var1.substring(var4, var31[(var32 << 1) + 1]);
         var4 = var31[(var32 << 1) + 1];
      }

      return var3;
   }

   /** Fills {@code lineBreaks} with the line breaks of {@code text} and returns it. Inlined by the original's optimizer. */
   private short[] computeLineBreaks(String text, int maxWidth) {
      if (lineBreaks == null) {
         lineBreaks = new short[100];
      }

      int var8 = text.length();
      short var9 = 0;
      short var10 = 1;
      short var11 = 0;
      boolean var12 = false;
      short var13 = 0;
      boolean var14 = this.caretMode;

      for (int var15 = 0; var15 < var8; var15++) {
         text.charAt(var15);
         int var16 = 0;
      }

      for (int var17 = 0; var17 < var8; var17++) {
         char var18;
         if ((var18 = text.charAt(var17)) == ' ') {
            var9 = (short)(var9 + this.spaceWidth);
            var11 = (short)var17;
            var12 = true;
            var13 = 0;
            if (var9 > maxWidth) {
               var12 = false;

               for (int var20 = var11; var20 >= 0 && text.charAt(var20) == ' '; var9 = (short)(var9 - this.spaceWidth)) {
                  var20--;
               }

               while (var11 < var8 && text.charAt(var11) == ' ') {
                  var11++;
               }

               var17 = --var11;
               lineBreaks[var10++] = (short)(var11 + 1);
               lineBreaks[var10++] = (short)(var9 - var13);
               var9 = 0;
            }
         } else if (var18 == '\\') {
            var17++;
            if (text.charAt(var17) == '^') {
               var14 = !var14;
            }
         } else if (var18 == '\n') {
            lineBreaks[var10++] = (short)var17;
            lineBreaks[var10++] = var9;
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

               var17++;
               var24 = text.charAt(var17);
            } else {
               var24 = this.getCharFrame((short)var18);
            }

            if (var24 > this.getFrameCount()) {
               var24 = 0;
            }

            int var26 = adjustWidth(this.getFrameFirstModuleX(var24, 0), this);
            if (var14) {
               var26++;
            }

            var13 = (short)(var13 + var26);
            if ((var9 = (short)(var9 + var26)) > maxWidth && var12) {
               var12 = false;

               for (int var27 = var11; var27 >= 0 && text.charAt(var27) == ' '; var9 = (short)(var9 - this.spaceWidth)) {
                  var27--;
               }

               lineBreaks[var10++] = (short)(var11 + 1);
               lineBreaks[var10++] = (short)(var9 - var13);
               var9 = 0;
               var17 = var11;
            }
         }
      }

      if (var9 != 0) {
         lineBreaks[var10++] = (short)var8;
         lineBreaks[var10++] = var9;
      }

      lineBreaks[0] = (short)(var10 / 2);
      return lineBreaks;
   }

   final void measureText(String var1) {
      this.measureText(var1, null);
   }

   private void measureText(String var1, char[] var2) {
      if (var1 == null && var2 == null) {
         return;
      }
      {
         textWidth = 0;
         textHeight = (this).lineHeight;
         int var4 = 0;
         boolean var5 = var1 != null;
         int var6 = substringStart >= 0 ? substringStart : 0;
         int var7;
         if (var5) {
            var7 = substringEnd >= 0 ? substringEnd : var1.length();
         } else {
            var7 = substringEnd >= 0 ? substringEnd : var2.length;
         }

         boolean var8 = this.caretMode;

         for (int var9 = var6; var9 < var7; var9++) {
            char var10;
            if ((var10 = var5 ? var1.charAt(var9) : var2[var9]) == '\\') {
               var9++;
               if ((var5 ? var1.charAt(var9) : var2[var9]) == '^') {
                  var8 = !var8;
               }
            } else {
               int var14;
               if (var10 > ' ') {
                  var14 = this.getCharFrame(var10);
               } else {
                  if (var10 == ' ') {
                     var4 += (this).spaceWidth;
                     continue;
                  }

                  if (var10 == '\n') {
                     if (var4 > textWidth) {
                        textWidth = var4;
                     }

                     var4 = 0;
                     textHeight = textHeight + ((this).lineSpacing + (this).lineHeight);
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
                  var14 = var5 ? var1.charAt(var9) : var2[var9];
               }

               var4 += this.getFrameFirstModuleX(var14, 0);
               if (var8) {
                  var4++;
               }
            }
         }

         if (var4 > textWidth) {
            textWidth = var4;
         }

         if (textWidth > 0) {
            textWidth = adjustWidth(textWidth, this);
         }
      }
   }

   /** Returns a text width for {@code font}; the width is unchanged. Inlined by the original's optimizer. */
   private static int adjustWidth(int width, Sprite font) {
      return adjustWidthForFont(font, width);
   }

   /** Returns {@code width} unchanged; {@code font} adds no extra spacing. Inlined by the original's optimizer. */
   private static int adjustWidthForFont(Sprite font, int width) {
      return width;
   }

   final void drawString(Graphics var1, String var2, int var3, int var4, int var5) {
      this.drawString(var1, var2, var3, var4, var5, true);
   }

   private void drawString(Graphics var1, String var2, int var3, int var4, int var5, boolean var6) {
      this.drawText(var1, var2, null, var3, var4, var5, var6);
   }

   /** Draws {@code text} (or {@code chars} when it is null) at x, y with the given anchor. Inlined by the original's optimizer. */
   private void drawText(Graphics g, String text, char[] chars, int x, int y, int anchor, boolean keepPalette) {
      if (text != null) {
         y += this.fontTop;
         boolean isString = text != null;
         this.measureText(text, chars);
         if ((anchor & 43) != 0) {
            if ((anchor & 8) != 0) {
               x -= textWidth;
            } else if ((anchor & 1) != 0) {
               x -= textWidth >> 1;
            }

            if ((anchor & 32) != 0) {
               y -= textHeight;
            } else if ((anchor & 2) != 0) {
               y -= textHeight >> 1;
            }
         }

         int var17 = x;
         int var18 = y;
         if (keepPalette) {
            this.savedPalette = this.currentPalette;
         }

         int var19 = substringStart >= 0 ? substringStart : 0;
         int var20;
         if (isString) {
            var20 = substringEnd >= 0 ? substringEnd : text.length();
         } else {
            var20 = substringEnd >= 0 ? substringEnd : chars.length;
         }

         for (int var21 = var19; var21 < var20; var21++) {
            char var22;
            if ((var22 = isString ? text.charAt(var21) : chars[var21]) == '\\') {
               var21++;
               char var23;
               if ((var23 = isString ? text.charAt(var21) : chars[var21]) == '_') {
                  this.underlineMode = !this.underlineMode;
               } else if (var23 == '^') {
                  this.caretMode = !this.caretMode;
               } else {
                  int var24 = var23 & 255;
                  this.setPalette(var24 - 48);
               }
            } else {
               int var32;
               if (var22 > ' ') {
                  var32 = this.getCharFrame(var22);
               } else {
                  if (var22 == ' ') {
                     if (this.underlineMode) {
                        int var25 = this.getCharFrame(95);
                        int var27 = var17 + ((this).spaceWidth - this.getFrameFirstModuleX(var25, 0) >> 1);
                        this.paintFrame(g, var25, var27, var18, 0);
                     }

                     var17 += (this).spaceWidth;
                     continue;
                  }

                  if (var22 == '\n') {
                     var17 = x;
                     var18 += (this).lineSpacing + (this).lineHeight;
                     continue;
                  }

                  if (var22 == 1) {
                     var21++;
                     char var31;
                     if ((var31 = isString ? text.charAt(var21) : chars[var21]) < this.paletteCount) {
                        this.currentPalette = var31;
                     }

                     if (var31 == 255) {
                        this.currentPalette = this.savedPalette;
                     }
                     continue;
                  }

                  if (var22 != 2) {
                     continue;
                  }

                  var21++;
                  var32 = isString ? text.charAt(var21) : chars[var21];
               }

               this.paintFrame(g, var32, var17, var18, 0);
               if (this.underlineMode) {
                  int var33 = this.getCharFrame(95);
                  int var34 = var17 + (this.getFrameFirstModuleX(var32, 0) - this.getFrameFirstModuleX(var33, 0) >> 1);
                  this.paintFrame(g, var33, var34, var18, 0);
               }

               if (this.caretMode) {
                  var17++;
                  this.paintFrame(g, var32, var17, var18, 0);
               }

               var17 += adjustWidth(this.getFrameFirstModuleX(var32, 0), this);
            }
         }

         if (keepPalette) {
            this.currentPalette = this.savedPalette;
         }
      }
   }

   final void drawMultilineString(Graphics var1, String var2, int var3, int var4, int var5) {
      this.drawLines(var1, var2, var3, var4, var5, 0, var2.length());
   }

   /** Draws the lines of {@code text[start, end)} one below the other. Inlined by the original's optimizer. */
   private void drawLines(Graphics g, String text, int x, int y, int anchor, int start, int end) {
      int[] lineBounds = new int[100];
      int lineCount = findSeparators(text, start, end, '\n', lineBounds);
      int lineStep = (this).lineSpacing + (this).lineHeight;
      if ((anchor & 32) != 0) {
         y -= lineStep * (lineCount - 1);
      } else if ((anchor & 2) != 0) {
         y -= lineStep * (lineCount - 1) >> 1;
      }

      for (int i = 0; i < lineCount; i++) {
         substringStart = lineBounds[i] + 1;
         substringEnd = lineBounds[i + 1];
         this.drawString(g, text, x, y + i * lineStep, anchor, false);
      }

      substringStart = -1;
      substringEnd = -1;
   }

   /**
    * Stores {@code start - 1}, the index of each {@code separator} in {@code text[start, end)} and
    * {@code end} in {@code bounds}; returns the number of segments. Inlined by the original's optimizer.
    */
   private static int findSeparators(String text, int start, int end, char separator, int[] bounds) {
      int count = 0;
      bounds[0] = start - 1;

      for (int i = start; i < end; i++) {
         if (text.charAt(i) == separator) {
            bounds[++count] = i;
         }
      }

      bounds[++count] = end;
      return count;
   }

   final void setPalette(int var1) {
      if (var1 < this.paletteCount) {
         this.currentPalette = var1;
      }
   }

   private static int readShorts(byte[] var0, int var1, short[] var2, int var3, int var4, boolean var5) {
      for (int var6 = 0; var6 < var4; var6++) {
         var2[var6] = var5 ? var0[var1++] : (short)((var0[var1++] & 255) + ((var0[var1++] & 255) << 8));
      }

      return var1;
   }

   Sprite() {
   }
}
