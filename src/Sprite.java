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
      this.loadFromBytes(var1, getDataStart(), getDefaultPaletteMask(), true, null);
   }

   /** Parses a whole sprite file starting at {@code offset}. Inlined by the original's optimizer. */
   private void loadFromBytes(byte[] data, int offset, int paletteMask, boolean loadImages, Object unused) {
      ignoreArgument(unused);
      try {
         if (data == null) {
            return;
         }

         System.gc();
         offset++;
         offset++;
         this.flags = (data[offset++] & 255) + ((data[offset++] & 255) << 8) + ((data[offset++] & 255) << 16) + ((data[offset++] & 255) << 24);
         offset = this.loadModules(offset, data);
         offset = this.loadFModules(offset, data);
         offset = this.loadFrames(offset, data);
         offset = this.loadAFrames(offset, data);
         offset = this.loadAnims(offset, data);
         if (this.moduleCount <= 0) {
            System.gc();
            return;
         }

         if ((this.flags & 16777216) != 0) {
            offset = this.loadImageData(offset, data, paletteMask, loadImages);
         }

         this.moduleRemaps = new short[16][];
         this.currentRemap = -1;
         System.gc();
      } catch (Exception var7) {
      }
   }

   /**
    * MATCHING AID (not original code): returns the constant 0. Our ProGuard replay would fold the
    * constant into the inlined code earlier than Gameloft's optimizer did; going through this
    * method keeps the original's shape. Behavior is unaffected and the optimizer removes the call.
    */
   private static int getDataStart() {
      return 0;
   }

   /**
    * MATCHING AID (not original code): returns the constant 0xFFFFFF. Our ProGuard replay would
    * fold the constant into the inlined code earlier than Gameloft's optimizer did; going through
    * this method keeps the original's shape. Behavior is unaffected and the optimizer removes the
    * call.
    */
   private static int getDefaultPaletteMask() {
      return 16777215;
   }

   /**
    * MATCHING AID (not original code): does nothing. Gameloft's optimizer kept the unused
    * parameters here, but our ProGuard replay would delete them; passing them to this method keeps
    * them, so the bytecode matches. Behavior is unaffected and the optimizer removes the call.
    */
   private static void ignoreArgument(Object argument) {
   }

   /**
    * MATCHING AID (not original code): does nothing. Gameloft's optimizer kept the unused
    * parameters here, but our ProGuard replay would delete them; passing them to this method keeps
    * them, so the bytecode matches. Behavior is unaffected and the optimizer removes the call.
    */
   private static void ignoreImageOptions(int paletteMask, boolean loadImages) {
   }

   /** Reads the module table. Inlined by the original's optimizer. */
   private int loadModules(int offset, byte[] data) {
      this.moduleCount = (short)((data[offset++] & 255) + ((data[offset++] & 255) << 8));
      if (this.moduleCount > 0) {
         if ((this.flags & 34) != 0) {
            this.moduleImageX = new short[this.moduleCount];
            this.moduleImageY = new short[this.moduleCount];
         }

         this.moduleWidth = new short[this.moduleCount];
         this.moduleHeight = new short[this.moduleCount];
         int shapeCount = 0;
         int shapeDataLength = 0;
         short[][] shapes = null;
         this.moduleType = new byte[this.moduleCount];
         this.moduleColor = new int[this.moduleCount];
         boolean hasColor = false;
         boolean hasImagePos = false;
         boolean hasSize = false;
         boolean hasLine = false;
         boolean hasQuad = false;

         for (int i = 0; i < this.moduleCount; i++) {
            hasLine = false;
            hasQuad = false;
            if ((data[offset] & 255) == 0) {
               offset++;
               this.moduleType[i] = 0;
               hasColor = false;
               hasImagePos = true;
               hasSize = true;
            } else if ((data[offset] & 255) == 255) {
               offset++;
               this.moduleType[i] = 1;
               hasColor = true;
               hasImagePos = false;
               hasSize = true;
            } else if ((data[offset] & 255) == 254) {
               offset++;
               this.moduleType[i] = 2;
               hasColor = true;
               hasImagePos = false;
               hasSize = true;
            } else if ((data[offset] & 255) == 253) {
               offset++;
               this.moduleType[i] = 5;
               hasColor = false;
               hasImagePos = false;
               hasSize = true;
            } else if ((data[offset] & 255) == 252) {
               offset++;
               this.moduleType[i] = 3;
               hasColor = true;
               hasImagePos = false;
               hasSize = true;
               hasLine = true;
            } else if ((data[offset] & 255) == 251) {
               offset++;
               this.moduleType[i] = 4;
               hasColor = true;
               hasImagePos = false;
               hasSize = true;
               hasLine = true;
            } else if ((data[offset] & 255) == 250) {
               offset++;
               this.moduleType[i] = 6;
               hasColor = true;
               hasImagePos = false;
               hasSize = false;
               hasQuad = true;
            } else if ((data[offset] & 255) == 249) {
               offset++;
               this.moduleType[i] = 7;
               hasColor = true;
               hasImagePos = false;
               hasSize = false;
               hasQuad = true;
            }

            if (hasColor) {
               this.moduleColor[i] = (data[offset++] & 255)
                  + ((data[offset++] & 255) << 8)
                  + ((data[offset++] & 255) << 16)
                  + ((data[offset++] & 255) << 24);
            }

            if (hasImagePos && (this.flags & 32) != 0) {
               this.moduleImageX[i] = (short)((data[offset++] & 255) + ((data[offset++] & 255) << 8));
               this.moduleImageY[i] = (short)((data[offset++] & 255) + ((data[offset++] & 255) << 8));
            }

            if (hasSize) {
               if ((this.flags & 16) == 0) {
                  this.moduleWidth[i] = (short)(data[offset++] & 255);
                  this.moduleHeight[i] = (short)(data[offset++] & 255);
               } else {
                  this.moduleWidth[i] = (short)((data[offset++] & 255) + ((data[offset++] & 255) << 8));
                  this.moduleHeight[i] = (short)((data[offset++] & 255) + ((data[offset++] & 255) << 8));
               }
            }

            if (hasLine) {
               if (shapes == null) {
                  shapes = new short[this.moduleCount][];
               }

               short[] line;
               (line = new short[2])[0] = (short)((data[offset++] & 255) + ((data[offset++] & 255) << 8));
               line[1] = (short)((data[offset++] & 255) + ((data[offset++] & 255) << 8));
               shapes[i] = line;
               shapeCount++;
               shapeDataLength += 2;
            }

            if (hasQuad) {
               if (shapes == null) {
                  shapes = new short[this.moduleCount][];
               }

               short[] quad;
               (quad = new short[4])[0] = (short)((data[offset++] & 255) + ((data[offset++] & 255) << 8));
               quad[1] = (short)((data[offset++] & 255) + ((data[offset++] & 255) << 8));
               quad[2] = (short)((data[offset++] & 255) + ((data[offset++] & 255) << 8));
               quad[3] = (short)((data[offset++] & 255) + ((data[offset++] & 255) << 8));
               shapes[i] = quad;
               shapeCount++;
               shapeDataLength += 4;
            }
         }

         if (shapeCount > 0) {
            this.moduleShapeData = new short[shapeDataLength];
            this.moduleShapeIndex = new short[shapeCount << 1];
            int shapeIndex = 0;
            short dataIndex = 0;

            for (short m = 0; m < this.moduleCount; m++) {
               byte length;
               if (this.moduleType[m] == 3 || this.moduleType[m] == 4) {
                  length = 2;
               } else if (this.moduleType[m] == 6 || this.moduleType[m] == 7) {
                  length = 4;
               } else {
                  length = -1;
               }

               if (length > 0) {
                  this.moduleShapeIndex[shapeIndex << 1] = m;
                  this.moduleShapeIndex[(shapeIndex << 1) + 1] = dataIndex;

                  for (int j = 0; j < length; j++) {
                     this.moduleShapeData[dataIndex] = shapes[m][j];
                     dataIndex++;
                  }

                  shapes[m] = null;
                  shapeIndex++;
               }
            }
         }
      }

      return offset;
   }

   /** Reads the frame-module table. Inlined by the original's optimizer. */
   private int loadFModules(int offset, byte[] data) {
      short count;
      if ((count = (short)((data[offset++] & 255) + ((data[offset++] & 255) << 8))) > 0) {
         this.fmoduleModule = new byte[count];
         this.fmoduleX = new byte[count];
         this.fmoduleY = new byte[count];
         this.fmoduleFlags = new byte[count];
         if ((this.flags & 16384) != 0) {
            this.fmodulePalette = new byte[count];
         }

         for (int i = 0; i < count; i++) {
            this.fmoduleModule[i] = data[offset++];
            this.fmoduleX[i] = data[offset++];
            this.fmoduleY[i] = data[offset++];
            if ((this.flags & 16384) != 0) {
               this.fmodulePalette[i] = data[offset++];
            }

            this.fmoduleFlags[i] = data[offset++];
         }
      }

      return offset;
   }

   /** Reads the frame rectangles and the frame table. Inlined by the original's optimizer. */
   private int loadFrames(int offset, byte[] data) {
      if ((this.flags & 32768) != 0) {
         short rectCount = (short)((data[offset++] & 255) + ((data[offset++] & 255) << 8));
         if ((this.flags & 1024) == 0) {
            this.frameRects = new byte[rectCount << 2];
            System.arraycopy(data, offset, this.frameRects, 0, rectCount << 2);
            offset += rectCount << 2;
         } else {
            this.frameRectsShort = new short[rectCount << 2];
            offset = readShorts(data, offset, this.frameRectsShort, 0, rectCount << 2, false);
         }
      }

      short count;
      if ((count = (short)((data[offset++] & 255) + ((data[offset++] & 255) << 8))) > 0) {
         this.frameModuleCount = new byte[count];
         this.frameFirstModule = new short[count];
         if ((this.flags & 32768) != 0) {
            this.frameFirstRect = new short[count + 1];
         }

         short rectIndex = 0;

         for (int i = 0; i < count; i++) {
            this.frameModuleCount[i] = data[offset++];
            offset++;
            this.frameFirstModule[i] = (short)((data[offset++] & 255) + ((data[offset++] & 255) << 8));
            if ((this.flags & 32768) != 0 && (this.flags & 32768) != 0) {
               this.frameFirstRect[i] = rectIndex;
               rectIndex = (short)(rectIndex + data[offset++]);
            }
         }

         if ((this.flags & 32768) != 0) {
            this.frameFirstRect[this.frameFirstRect.length - 1] = rectIndex;
         }

         if ((this.flags & 1024) == 0) {
            offset += count << 2;
         } else {
            offset += count << 3;
         }
      }

      return offset;
   }

   /** Reads the animation-frame table. Inlined by the original's optimizer. */
   private int loadAFrames(int offset, byte[] data) {
      short count;
      if ((count = (short)((data[offset++] & 255) + ((data[offset++] & 255) << 8))) > 0) {
         this.aframeFrame = new byte[count];
         this.aframeTime = new byte[count];
         this.aframeX = new byte[count];
         this.aframeY = new byte[count];
         this.aframeFlags = new byte[count];

         for (int i = 0; i < count; i++) {
            this.aframeFrame[i] = data[offset++];
            this.aframeTime[i] = data[offset++];
            this.aframeX[i] = data[offset++];
            this.aframeY[i] = data[offset++];
            this.aframeFlags[i] = data[offset++];
         }
      }

      return offset;
   }

   /** Reads the animation table. Inlined by the original's optimizer. */
   private int loadAnims(int offset, byte[] data) {
      short count;
      if ((count = (short)((data[offset++] & 255) + ((data[offset++] & 255) << 8))) > 0) {
         this.animFrameCount = new byte[count];
         this.animFirstAFrame = new short[count];

         for (int i = 0; i < count; i++) {
            this.animFrameCount[i] = data[offset++];
            offset++;
            this.animFirstAFrame[i] = (short)((data[offset++] & 255) + ((data[offset++] & 255) << 8));
         }
      }

      return offset;
   }

   /** Reads the palettes and the module pixel data. Inlined by the original's optimizer. */
   private int loadImageData(int offset, byte[] data, int paletteMask, boolean loadImages) {
      ignoreImageOptions(paletteMask, loadImages);
      if ((this.flags & 16777216) != 0 && offset < data.length) {
         short format = (short)((data[offset++] & 255) + ((data[offset++] & 255) << 8));
         this.paletteCount = data[offset++] & 255;
         this.colorsPerPalette = data[offset++] & 255;
         if (this.colorsPerPalette == 0) {
            this.colorsPerPalette = 256;
         }

         if (this.palettes == null) {
            this.palettes = new int[16][];
         }

         paletteLoop:
         for (int p = 0; p < this.paletteCount; p++) {
            this.palettes[p] = new int[this.colorsPerPalette];
            if (format == -30584) {
               for (int c = 0; ; c++) {
                  if (c >= this.colorsPerPalette) {
                     continue paletteLoop;
                  }

                  int color;
                  if ((
                        (
                              color = (data[offset++] & 255)
                                 + ((data[offset++] & 255) << 8)
                                 + ((data[offset++] & 255) << 16)
                                 + ((data[offset++] & 255) << 24)
                           )
                           & 0xFF000000
                     )
                     != -16777216) {
                     this.hasTransparency = true;
                  }

                  this.palettes[p][c] = color;
               }
            } else if (format == 17476) {
               for (int c = 0; ; c++) {
                  if (c >= this.colorsPerPalette) {
                     continue paletteLoop;
                  }

                  short color;
                  if (((color = (short)((data[offset++] & 255) + ((data[offset++] & 255) << 8))) & '\uf000') != 61440) {
                     this.hasTransparency = true;
                  }

                  this.palettes[p][c] = (color & '\uf000') << 16
                     | (color & '\uf000') << 12
                     | (color & 3840) << 12
                     | (color & 3840) << 8
                     | (color & 240) << 8
                     | (color & 240) << 4
                     | (color & 15) << 4
                     | color & 15;
               }
            } else if (format == 21781) {
               for (int c = 0; ; c++) {
                  if (c >= this.colorsPerPalette) {
                     continue paletteLoop;
                  }

                  short color = (short)((data[offset++] & 255) + ((data[offset++] & 255) << 8));
                  int alpha = -16777216;
                  if ((color & '耀') != 32768) {
                     alpha = 0;
                     this.hasTransparency = true;
                  }

                  this.palettes[p][c] = alpha | (color & 31744) << 9 | (color & 992) << 6 | (color & 31) << 3;
               }
            } else if (format == 25861) {
               for (int c = 0; c < this.colorsPerPalette; c++) {
                  short color = (short)((data[offset++] & 255) + ((data[offset++] & 255) << 8));
                  int alpha = -16777216;
                  if (color == '\uf81f') {
                     alpha = 0;
                     this.hasTransparency = true;
                  }

                  this.palettes[p][c] = alpha | (color & '\uf800') << 8 | (color & 2016) << 5 | (color & 31) << 3;
               }
            }
         }

         this.pixelFormat = (short)((data[offset++] & 255) + ((data[offset++] & 255) << 8));
         if (this.pixelFormat == 25840) {
            int rest = this.colorsPerPalette - 1;
            this.pixelMask = 1;

            for (this.bitsPerPixel = 0; rest != 0; this.bitsPerPixel++) {
               rest >>= 1;
               this.pixelMask <<= 1;
            }

            this.pixelMask--;
         }

         if (this.moduleCount > 0) {
            this.moduleDataOffset = new int[this.moduleCount];
            int total = 0;
            int start = offset;

            for (int m = 0; m < this.moduleCount; m++) {
               int size;
               if ((this.flags & 128) != 0) {
                  size = (data[offset++] & 255) + ((data[offset++] & 255) << 8) + ((data[offset++] & 255) << 16) + ((data[offset++] & 255) << 24);
               } else {
                  size = (short)((data[offset++] & 255) + ((data[offset++] & 255) << 8));
               }

               this.moduleDataOffset[m] = total;
               total += size;
               offset += size;
            }

            offset = start;
            this.moduleData = new byte[total];

            for (int m = 0; m < this.moduleCount; m++) {
               int size;
               if ((this.flags & 128) != 0) {
                  size = (data[offset++] & 255) + ((data[offset++] & 255) << 8) + ((data[offset++] & 255) << 16) + ((data[offset++] & 255) << 24);
               } else {
                  size = (short)((data[offset++] & 255) + ((data[offset++] & 255) << 8));
               }

               System.arraycopy(data, offset, this.moduleData, this.getModuleDataOffset(m), size);
               offset += size;
            }
         }
      }

      return offset;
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
      this.paintAFrameAt(null, var2, var3, getBoundsOrigin(), getBoundsOrigin(), var6);
      boundsMode = 0;
      var1[0] = boundsMinX;
      var1[1] = boundsMinY;
      var1[2] = boundsMaxX;
      var1[3] = boundsMaxY;
   }

   /** Paints frame {@code frame} of animation {@code anim} at x, y. Inlined by the original's optimizer. */
   private void paintAFrameAt(Graphics g, int anim, int frame, int x, int y, int flags) {
      this.paintAFrame(g, anim, frame, x, y, flags, 0, 0);
   }

   /**
    * MATCHING AID (not original code): returns the constant 0. Our ProGuard replay would fold the
    * constant into the inlined code earlier than Gameloft's optimizer did; going through this
    * method keeps the original's shape. Behavior is unaffected and the optimizer removes the call.
    */
   private static int getBoundsOrigin() {
      return 0;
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

   /**
    * MATCHING AID (not original code): does nothing. Gameloft's optimizer kept the unused
    * parameters here, but our ProGuard replay would delete them; passing them to this method keeps
    * them, so the bytecode matches. Behavior is unaffected and the optimizer removes the call.
    */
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

   // ORIGINAL BEHAVIOR (not byte-identical): The retail bytecode decrements counters as 'ILOAD;
   //   DUP; ICONST_1; ISUB; ISTORE' (no IINC), which no compiler or ProGuard setting tried
   //   produces (javac 8, ProGuard 4.0 to 4.4); a dead 'int color = 0' store also remains.
   //   Behavior is identical.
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

   /**
    * MATCHING AID (not original code): returns {@code width} unchanged. It keeps the font argument
    * that Gameloft's optimizer kept and our ProGuard replay would delete, so the bytecode matches.
    * Behavior is unaffected and the optimizer removes the call.
    */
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

   /** Records the segment bounds of {@code text[start, end)} split at {@code separator}; returns the segment count. Inlined by the original's optimizer. */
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
