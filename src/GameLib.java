import java.io.InputStream;
import java.util.Hashtable;
import java.util.Random;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.midlet.MIDlet;

public abstract class GameLib extends Canvas implements Runnable {
   public static Graphics graphics = null;
   private static Graphics paintGraphics = null;
   static boolean paused;
   private static int runState;
   private static long frameStartTime;
   private static long lastPaintTime;
   static boolean justResumed;
   private static int screenWidth = 0;
   private static int screenHeight = 0;
   private static Display display;
   private static boolean frameInProgress;
   static MIDlet midlet;
   private static int frameDurationMs = 62;
   private long lastFrameTime;
   private Image backBuffer = null;
   private Graphics backBufferGraphics = null;
   static int frameDeltaMs;
   private static long lastUpdateTime;
   private static int totalElapsedMs;
   static int frameCount;
   static GameLib instance;
   private static byte[] keysThisFrame;
   private static byte[] keysLive;
   private static int unusedMinus9999 = -9999;
   private static Hashtable keyCodeToKey;
   private static Hashtable softKeyCodeToKey;
   private static int atanTableSize = 256;
   private static Random random;
   private static int[] sinTable;
   private static int[] atanTable;
   private static int angleUnits = 256;
   // ORIGINAL BEHAVIOR: set in the static initializer, not a compile-time constant, so reads stay field reads.
   static final int ANGLE_90;
   static {
       ANGLE_90 = degreesToAngle(90);
   }
   
   // ORIGINAL BEHAVIOR: set in the static initializer, not a compile-time constant, so reads stay field reads.
   static final int ANGLE_180;
   static {
       ANGLE_180 = degreesToAngle(180);
   }
   
   private static int ANGLE_270 = degreesToAngle(270);
   private static int ANGLE_360 = degreesToAngle(360);
   private static int FIXED_PI = 804;
   private static String packName;
   private static InputStream packStream;
   private static int packPosition;
   private static short packEntryCount;
   private static int[] packEntryOffsets;
   private static short packFileCount;
   private static short[] packFileFirstEntry;
   private static int packCurrentFile;
   static int packEntryFlags;
   private static boolean packFlag;
   private static byte[] skipBuffer;
   private static byte[][] stringTable;
   private static int arrayReadCount = 0;
   private static int textCount;
   private static String textEncoding = "UTF-8";
   private static byte[] textData;
   private static int[] textOffsets;
   private static String[] textCache;
   private static String LANG_EN = "EN";
   private static String LANG_DE = "DE";
   private static String LANG_FR = "FR";
   private static String LANG_IT = "IT";
   private static String LANG_ES = "ES";
   private static String LANG_BR = "BR";
   private static String LANG_PT = "PT";
   private static String LANG_JP = "JP";
   private static String LANG_CN = "CN";
   private static String LANG_KR = "KR";
   private static String LANG_RU = "RU";
   private static String LANG_TR = "TR";
   private static String LANG_PL = "PL";
   private static String LANG_CZ = "CZ";

   abstract void onFrame();

   public GameLib(Object var1, Object var2) {
      instance = this;
      runState = -1;
      frameInProgress = true;
      midlet = (MIDlet)var1;
      display = (Display)var2;
      this.showFullScreen();
      softKeyCodeToKey = new Hashtable();
      (keyCodeToKey = new Hashtable()).put(new Integer(48), new Integer(6));
      keyCodeToKey.put(new Integer(49), new Integer(7));
      keyCodeToKey.put(new Integer(50), new Integer(1));
      keyCodeToKey.put(new Integer(51), new Integer(9));
      keyCodeToKey.put(new Integer(52), new Integer(3));
      keyCodeToKey.put(new Integer(53), new Integer(5));
      keyCodeToKey.put(new Integer(54), new Integer(4));
      keyCodeToKey.put(new Integer(55), new Integer(13));
      keyCodeToKey.put(new Integer(56), new Integer(2));
      keyCodeToKey.put(new Integer(57), new Integer(15));
      keyCodeToKey.put(new Integer(35), new Integer(17));
      keyCodeToKey.put(new Integer(42), new Integer(16));
      keyCodeToKey.put(new Integer(21), new Integer(18));
      keyCodeToKey.put(new Integer(22), new Integer(19));
      softKeyCodeToKey.put(new Integer(20), new Integer(5));
      softKeyCodeToKey.put(new Integer(1), new Integer(1));
      softKeyCodeToKey.put(new Integer(6), new Integer(2));
      softKeyCodeToKey.put(new Integer(2), new Integer(3));
      softKeyCodeToKey.put(new Integer(5), new Integer(4));
      lastUpdateTime = System.currentTimeMillis();
      this.lastFrameTime = lastUpdateTime;
   }

   protected final void startGameLoop() {
      if (runState >= 0) {
          return;
      }
      screenWidth = 176;
      screenHeight = 220;
      keysThisFrame = new byte[20];
      keysLive = new byte[20];
      long var1 = System.currentTimeMillis();
      if (random == null) {
            random = new Random(var1);
         } else {
            random.setSeed(var1);
         }
      runState = 0;
      new Thread(this).start();
   }

   protected static void pause() {
      paused = true;
   }

   protected final void resume() {
      if (paused) {
         long var1;
         frameStartTime = var1 = System.currentTimeMillis();
         lastUpdateTime = var1;
         this.lastFrameTime = var1;
         paused = false;
         this.showFullScreen();
         justResumed = true;
         this.repaint();
         if (keysThisFrame != null && keysLive != null) {
            for (int var3 = 0; var3 < 20; var3++) {
               keysThisFrame[var3] = 0;
               keysLive[var3] = 0;
            }
         }
      }
   }

   public void hideNotify() {
      paused = true;
   }

   public void showNotify() {
      this.resume();
   }

   public void sizeChanged(int var1, int var2) {
      screenWidth = var1;
      screenHeight = var2;
   }

   private void showFullScreen() {
      if (display.getCurrent() != this) {
         display.setCurrent(this);
      }

      this.setFullScreenMode(true);
   }

   protected static void requestExit() {
      runState = -1;
   }

   public void run() {
      try {
         this.showFullScreen();
         frameInProgress = false;

         while (runState >= 0) {
            if (!paused) {
               this.repaint();
               this.serviceRepaints();
               long var1 = System.currentTimeMillis();
               this.lastFrameTime = Math.min(this.lastFrameTime, var1);

               try {
                  Thread.sleep(Math.max(1L, frameDurationMs - (var1 - this.lastFrameTime)));
               } catch (Exception var5) {
               }

               this.lastFrameTime = System.currentTimeMillis();
            } else {
               this.lastFrameTime = Math.min(this.lastFrameTime, System.currentTimeMillis());

               try {
                  Thread.sleep(1L);
               } catch (Exception var4) {
               }
            }
         }
      } catch (Exception var6) {
         runState = -1;
      }

      this.shutdown();
   }

   /** Releases the input and text buffers and ends the MIDlet. Inlined by the original's optimizer. */
   private void shutdown() {
      ignoreArgument(this);
      keysThisFrame = null;
      keysLive = null;
      stringTable = null;
      System.gc();
      midlet.notifyDestroyed();
   }

   /**
    * MATCHING AID (not original code): does nothing. Gameloft's optimizer kept the unused
    * parameters here, but our ProGuard replay would delete them; passing them to this method keeps
    * them, so the bytecode matches. Behavior is unaffected and the optimizer removes the call.
    */
   private static void ignoreArgument(Object argument) {
   }

   public void paint(Graphics var1) {
      this.paintFrame(var1);
   }

   /** Runs one frame of the game loop, drawing into {@code g}. Inlined by the original's optimizer. */
   private void paintFrame(Graphics g) {
      int pauseThresholdMs = 4000;
      long var4 = System.currentTimeMillis() - lastPaintTime;
      lastPaintTime = System.currentTimeMillis();
      if (var4 > pauseThresholdMs && lastPaintTime != 0L) {
         paused = true;
         this.resume();
      }

      if (paused || frameInProgress) {
         return;
      }

      frameInProgress = true;

      for (int var6 = 0; var6 < 20; var6++) {
         keysThisFrame[var6] = keysLive[var6];
         if (keysLive[var6] != 0) {
            if (keysLive[var6] < 0) {
               keysLive[var6] = 0;
            } else if (keysLive[var6] < 126) {
               keysLive[var6]++;
               if (var6 >= 18) {
                  keysLive[var6] *= -1;
               }
            }
         }
      }

      if ((frameDeltaMs = (int)((frameStartTime = System.currentTimeMillis()) - lastUpdateTime)) < 0) {
         frameDeltaMs = 0;
      }

      if (frameDeltaMs > 1000) {
         frameDeltaMs = 1000;
      }

      lastUpdateTime = frameStartTime;
      totalElapsedMs = totalElapsedMs + frameDeltaMs;
      frameCount++;

      try {
         graphics = paintGraphics = g;
         this.onFrame();
      } catch (Exception var7) {
         runState = -1;
      }

      justResumed = false;
      frameInProgress = false;
   }

   protected void keyPressed(int var1) {
      byte var2 = keyCodeToGameKey(var1);
      if (keysLive[var2] > 0) {
          return;
      }
      if (keysLive[var2] < 0) {
            keysLive[var2] = 0;
         }
      if (keysLive[var2] < 126) {
            keysLive[var2]++;
         }
   }

   protected void keyReleased(int var1) {
      byte var2 = keyCodeToGameKey(var1);
      if (keysLive[var2] > 0) {
         keysLive[var2] *= -1;
      }
   }

   public static void setKeyMapping(boolean var0, int var1, int var2) {
      Hashtable var5 = null;
      Integer var4 = new Integer(var1);
      Integer var6;
      if ((var6 = (Integer)(var5 = keyCodeToKey).get(var4)) != null) {
         var5.remove(var4);
      }

      var5.put(var4, new Integer(var2));
   }

   private static byte keyCodeToGameKey(int var0) {
      if (var0 < 0) {
         var0 = -var0;
      }

      Integer var1 = new Integer(var0);
      Integer var2;
      if ((var2 = (Integer)keyCodeToKey.get(var1)) != null) {
         return var2.byteValue();
      } else {
         Integer var3;
         if ((var3 = (Integer)softKeyCodeToKey.get(var1)) != null) {
             return var3.byteValue();
         } else {
             return 0;
         }
      }
   }

   static void loadMathTables(String var0, int var1, int var2) {
      openPack(var0);
      sinTable = (int[])(Object) readPackArray(0);
      readPackArray(1);
      closePack();
   }

   static final int randomInt() {
      return random.nextInt();
   }

   private static int degreesToAngle(int var0) {
      return var0 * angleUnits / 360;
   }

   static int angleToDegrees(int var0) {
      return var0 * 360 >> 8;
   }

   static int cos(int var0) {
      return sin(ANGLE_90 - var0);
   }

   static int sin(int var0) {
      if (var0 < 0) {
         var0 = -var0;
      }

      int var1;
      if ((var1 = var0 & ANGLE_360 - 1) <= ANGLE_90) {
         return sinTable[var1];
      } else if (var1 < ANGLE_180) {
         int var2 = ANGLE_180 - var1;
         return -sinTable[var2];
      } else if (var1 <= ANGLE_270) {
         int var3 = var1 - ANGLE_180;
         return -sinTable[var3];
      } else {
         int var4 = ANGLE_360 - var1;
         return sinTable[var4];
      }
   }

   private static int cot(int var0) {
      int var1;
      if ((var1 = sin(var0)) == 0) {
          return Integer.MAX_VALUE;
      } else {
          return (cos(var0) << 8) / var1;
      }
   }

   private static int searchAngleByCot(int var0, int var1, int var2) {
       for (int var3 = var0; var3 < var1; var3++) {
           if (cot(var3) <= var2 && var2 < cot(var3 + 1)) {
               return var3;
           }
       }
       if (var0 == ANGLE_90 || var1 == ANGLE_90) {
           return ANGLE_90;
       } else {
           if (!(var0 != ANGLE_270 && var1 != ANGLE_270)) {
               return ANGLE_270;
           } else {
               return 0;
           }
       }
   }

   /**
    * Angle of the vector (x, y) found by searching the cotangent table: the slow path used to
    * fill {@code atanTable}. Inlined by the original's optimizer.
    */
   private static int computeAngle(int x, int y) {
      if (x > 0) {
         if (y > 0) {
            return searchAngleByCot(0, ANGLE_90, y * atanTableSize / x);
         } else if (y == 0) {
            return 0;
         } else {
            return searchAngleByCot(ANGLE_270, ANGLE_360, y * atanTableSize / x);
         }
      } else if (x == 0) {
         if (y > 0) {
            return ANGLE_90;
         } else if (y == 0) {
            return 0;
         } else {
            return ANGLE_270;
         }
      } else if (y > 0) {
         return searchAngleByCot(ANGLE_90, ANGLE_180, y * atanTableSize / x);
      } else if (y == 0) {
         return ANGLE_180;
      } else {
         return searchAngleByCot(ANGLE_180, ANGLE_270, y * atanTableSize / x);
      }
   }

   static int atan2(int var0, int var1) {
      if (atanTable == null) {
         atanTable = new int[atanTableSize + 1];

         for (int var2 = 0; var2 < atanTableSize + 1; var2++) {
            atanTable[var2] = computeAngle(atanTableSize, var2);
         }
      }

      if (var0 == 0) {
         if (var1 > 0) {
            return ANGLE_90;
         } else {
            if (var1 == 0) {
                return 0;
            } else {
                return ANGLE_270;
            }
         }
      } else if (var0 > 0) {
         if (var1 >= 0) {
            if (var0 >= var1) {
               int var5 = var1 * atanTableSize / var0;
               return atanTable[var5];
            } else {
               int var6 = var0 * atanTableSize / var1;
               return ANGLE_90 - atanTable[var6];
            }
         } else {
            int var7 = -var1;
            if (var0 >= var7) {
               int var8 = var7 * atanTableSize / var0;
               return ANGLE_360 - atanTable[var8];
            } else {
               int var9 = var0 * atanTableSize / var7;
               return ANGLE_270 + atanTable[var9];
            }
         }
      } else {
         int var10 = -var0;
         if (var1 >= 0) {
            if (var10 >= var1) {
               int var11 = var1 * atanTableSize / var10;
               return ANGLE_180 - atanTable[var11];
            } else {
               int var12 = var10 * atanTableSize / var1;
               return ANGLE_90 + atanTable[var12];
            }
         } else {
            int var13 = -var1;
            if (var10 >= var13) {
               int var14 = var13 * atanTableSize / var10;
               return ANGLE_180 + atanTable[var14];
            } else {
               int var15 = var10 * atanTableSize / var13;
               return ANGLE_270 - atanTable[var15];
            }
         }
      }
   }

   static int fixedMul(int var0, int var1) {
      return (int)((long)var0 * var1 + (atanTableSize >> 1) >> 8);
   }

   static int fixedDiv(int var0, int var1) {
      return (int)(((long)var0 << 8 << 1) / var1 + 1L) >> 1;
   }

   static final int abs(int var0) {
      return Math.abs(var0);
   }

   static final int atLeastZero(int var0, int var1) {
      return Math.max(var0, 0);
   }

   static void openPack(String var0) {
       if (!(packName == null || var0.compareTo(packName) != 0)) {
           return;
       }
       closePack();
       packStream = openResource(packName = var0);
       packEntryCount = (short) readShort();
       packFileFirstEntry = new short[packFileCount = (short) readShort()];
       for (int var1 = 0; var1 < packFileCount; var1++) {
           packFileFirstEntry[var1] = (short) readShort();
       }
       packCurrentFile = 0;
       readPackOffsets();
   }

   private static InputStream openResource(String var0) {
      String var1 = var0;
      return "".getClass().getResourceAsStream(var1);
   }

   private static void readPackOffsets() {
      int var0;
      if (packCurrentFile == packFileCount - 1) {
         var0 = packEntryCount - packFileFirstEntry[packCurrentFile];
      } else {
         var0 = packFileFirstEntry[packCurrentFile + 1] - packFileFirstEntry[packCurrentFile];
      }

      packEntryOffsets = new int[var0 + 1];

      for (int var1 = 0; var1 < var0 + 1; var1++) {
         packEntryOffsets[var1] = readByte() & 0xFF | (readByte() & 0xFF) << 8 | ((readByte() & 0xFF) << 16 | (readByte() & 0xFF) << 24);
      }
   }

   static void closePack() {
      if (packStream != null) {
         try {
            packStream.close();
         } catch (Exception var0) {
         }

         packStream = null;
      }

      packPosition = 0;
      System.gc();
   }

   private static int seekPackEntry(int var0) {
      int var1 = packFileCount - 1;

      while (var1 >= 0 && packFileFirstEntry[var1] > var0) {
         var1--;
      }

      if (packCurrentFile != var1) {
         packCurrentFile = var1;
         closePack();
         if (packCurrentFile == 0) {
            String var2 = packName;
            packName = null;
            openPack(var2);
         } else {
            packStream = openResource(packName + "." + packCurrentFile);
            readPackOffsets();
         }
      } else if (packStream == null) {
         if (packCurrentFile == 0) {
            String var3 = packName;
            packName = null;
            openPack(var3);
         } else {
            packStream = openResource(packName + "." + packCurrentFile);
         }
      }

      int var4 = var0 - packFileFirstEntry[packCurrentFile];
      int var5 = packEntryOffsets[var4];
      int var6 = packEntryOffsets[var4 + 1] - packEntryOffsets[var4];
      int var7 = var5;
      if (packPosition != var7) {
         if (packPosition > var7) {
            closePack();
            if (packCurrentFile == 0) {
               packStream = openResource(packName);
            } else {
               packStream = openResource(packName + "." + packCurrentFile);
            }
         } else {
            var7 -= packPosition;
         }

         skipBytes(var7);
      }

      packFlag = false;
      if (var6 > 0) {
         packEntryFlags = readByte() & 0xFF;
         var6--;
      }

      return var6;
   }

   static byte[] readPackEntry(int var0) {
       int var1 = seekPackEntry(var0);
       Object var2 = null;
       byte[] var3;
       readBytes(var3 = new byte[var1], 0, var3.length);
       return var3;
   }

   private static void skipBytes(int var0) {
      if (var0 == 0) {
          return;
      }
      if (skipBuffer == null) {
            skipBuffer = new byte[256];
         }
      while (var0 > 256) {
            readBytes(skipBuffer, 0, 256);
            var0 = var0 - 256;
         }
      if (var0 > 0) {
            readBytes(skipBuffer, 0, var0);
         }
   }

   private static int readByte() {
      int var0 = 0;

      try {
         var0 = packStream.read();
      } catch (Exception var1) {
      }

      packPosition++;
      return var0;
   }

   private static int readShort() {
      return readByte() & 0xFF | (readByte() & 0xFF) << 8;
   }

   private static int readBytes(byte[] var0, int var1, int var2) {
       int var3 = 0;
       int var4 = var2;
       boolean var5 = false;
       try {
           while (var4 > 0) {
               int var6 = packStream.read(var0, var3, var4);
               var4 -= var6;
               var3 += var6;
           }
       } catch (Exception var7) {
       }
       packPosition += var2;
       return var2;
   }

   static Object readPackArray(int var0) {
      seekPackEntry(var0);
      arrayReadCount = 0;
      Object var1 = readArray(packStream);
      packPosition = packPosition + arrayReadCount;
      return var1;
   }

   static void loadStringTable(String var0) {
      if (stringTable == null) {
         InputStream var1 = packStream;
         packStream = openResource(var0);
         int var2;
         stringTable = new byte[var2 = readByte()][];

         for (int var3 = 0; var3 < var2; var3++) {
            int var4 = readByte();
            stringTable[var3] = new byte[var4];
            readBytes(stringTable[var3], 0, var4);
         }

         try {
            packStream.close();
         } catch (Exception var5) {
         }

         packStream = var1;
      }
   }

   static String getString(int var0) {
      if (var0 >= stringTable.length) {
         return "";
      } else {
         try {
            return new String(stringTable[var0], "UTF-8");
         } catch (Exception var1) {
            return "";
         }
      }
   }

   static final int getScreenWidth() {
      return screenWidth;
   }

   static final int getScreenHeight() {
      return screenHeight;
   }

   static final void gc() {
      System.gc();
   }

   static final void setColor(int var0) {
      graphics.setColor(var0);
   }

   static final int getClipX() {
      return graphics.getClipX();
   }

   static final int getClipY() {
      return graphics.getClipY();
   }

   static final int getClipWidth() {
      return graphics.getClipWidth();
   }

   static final int getClipHeight() {
      return graphics.getClipHeight();
   }

   static final void setClip(int var0, int var1, int var2, int var3) {
      graphics.setClip(var0, var1, var2, var3);
   }

   static final void drawLine(int var0, int var1, int var2, int var3) {
      graphics.drawLine(var0, var1, var2, var3);
   }

   static final void fillRect(int var0, int var1, int var2, int var3) {
      graphics.fillRect(var0, var1, var2, var3);
   }

   static final void drawRect(int var0, int var1, int var2, int var3) {
      graphics.drawRect(var0, var1, var2, var3);
   }

   static final void fillTriangle(int var0, int var1, int var2, int var3, int var4, int var5) {
      graphics.fillTriangle(var0, var1, var2, var3, var4, var5);
   }

   static short readShortLE(byte[] var0, int var1) {
      return (short)(var0[var1++] & 255 | (var0[var1] & 255) << 8);
   }

   static int readIntLE(byte[] var0, int var1) {
      return var0[var1++] & 0xFF | (var0[var1++] & 0xFF) << 8 | (var0[var1++] & 0xFF) << 16 | (var0[var1] & 0xFF) << 24;
   }

   private static Object readArray(InputStream var0) {
      Object var1 = null;

      try {
         int var2;
         int var3 = (var2 = readByteCounted(var0)) >> 4;
         int var4 = var2 & 7;
         int var5;
         if ((var2 & 8) != 0) {
            var5 = readShortCounted(var0);
         } else {
            var5 = readByteCounted(var0);
         }

         switch (var4) {
            case 0:
               byte[] var6 = new byte[var5];

               for (int var7 = 0; var7 < var5; var7++) {
                  var6[var7] = (byte)readByteCounted(var0);
               }

               var1 = var6;
               break;
            case 1:
               short[] var8 = new short[var5];
               int var9;
               int var10;
               if (var3 == 0) {
                  for (var9 = 0; var9 < var5; var9++) {
                     var8[var9] = (byte)readByteCounted(var0);
                  }
               } else {
                  for (var10 = 0; var10 < var5; var10++) {
                     var8[var10] = (short)readShortCounted(var0);
                  }
               }

               var1 = var8;
               break;
            case 2:
               int[] var11 = new int[var5];
               int var12;
               int var13;
               int var14;
               if (var3 == 0) {
                  for (var12 = 0; var12 < var5; var12++) {
                     var11[var12] = (byte)readByteCounted(var0);
                  }
               } else if (var3 == 1) {
                  for (var13 = 0; var13 < var5; var13++) {
                     var11[var13] = (short)readShortCounted(var0);
                  }
               } else {
                  for (var14 = 0; var14 < var5; var14++) {
                     var11[var14] = readIntCounted(var0);
                  }
               }

               var1 = var11;
               break;
            default:
               int var15;
               Object[] var17;
               switch (var15 = var4 & 3) {
                  case 0:
                     if (var3 == 2) {
                        var17 = (Object[])(new byte[var5][]);
                     } else {
                        var17 = (Object[])(new byte[var5][][]);
                     }
                     break;
                  case 1:
                     if (var3 == 2) {
                        var17 = (Object[])(new short[var5][]);
                     } else {
                        var17 = (Object[])(new short[var5][][]);
                     }
                     break;
                  default:
                     if (var3 == 2) {
                        var17 = (Object[])(new int[var5][]);
                     } else {
                        var17 = (Object[])(new int[var5][][]);
                     }
               }

               for (int var23 = 0; var23 < var5; var23++) {
                  var17[var23] = readArray(var0);
               }

               var1 = var17;
         }
      } catch (Exception var24) {
      }

      return var1;
   }

   private static int readByteCounted(InputStream var0) throws Exception {
      int var1;
      if ((var1 = var0.read()) >= 0) {
         arrayReadCount++;
      }

      return var1;
   }

   private static int readShortCounted(InputStream var0) throws Exception {
      return readByteCounted(var0) & 0xFF | (readByteCounted(var0) & 0xFF) << 8;
   }

   private static int readIntCounted(InputStream var0) throws Exception {
      return readByteCounted(var0) & 0xFF | (readByteCounted(var0) & 0xFF) << 8 | ((readByteCounted(var0) & 0xFF) << 16 | (readByteCounted(var0) & 0xFF) << 24);
   }

   private static int readBytesCounted(InputStream var0, byte[] var1, int var2, int var3) {
       int var4 = 0;
       int var5 = var3;
       boolean var6 = false;
       try {
           while (var5 > 0) {
               int var7 = var0.read(var1, var4, var5);
               var5 -= var7;
               var4 += var7;
           }
       } catch (Exception var8) {
       }
       arrayReadCount += var3;
       return var3;
   }

   static String getLanguageCode(int var0) {
      switch(var0) {
          case 0:
              return LANG_EN;
          case 1:
              return LANG_DE;
          case 2:
              return LANG_FR;
          case 3:
              return LANG_IT;
          case 4:
              return LANG_ES;
          case 5:
              return LANG_BR;
          case 6:
              return LANG_PT;
          case 7:
              return LANG_JP;
          case 8:
              return LANG_CN;
          case 9:
              return LANG_KR;
          case 10:
              return LANG_RU;
          case 12:
              return LANG_PL;
          case 11:
              return LANG_TR;
          case 13:
              return LANG_CZ;
          default:
              return null;
          }
   }

   private static int readTextPack(InputStream var0) {
      try {
         textOffsets = new int[(textCount = readIntCounted(var0)) + 1];

         for (int var1 = 1; var1 < textCount + 1; var1++) {
            textOffsets[var1] = readIntCounted(var0);
         }

         textData = new byte[textOffsets[textCount]];
         readBytesCounted(var0, textData, 0, textData.length);
      } catch (Exception var2) {
      }

      return textData.length + (textCount + 1 << 2);
   }

   static void loadText(String var0, int var1) {
      if (textCache != null) {
         for (int var2 = 0; var2 < textCount; var2++) {
            textCache[var2] = null;
         }

         textCache = null;
      }

      textOffsets = null;
      textData = null;
      textCount = 0;
      openPack(var0);
      seekPackEntry(0);
      readTextPack(packStream);
      closePack();
   }

   static final void setTextEncoding(String var0) {
      textEncoding = var0;
   }

   static String getText(int var0) {
      try {
         int var1;
         if ((var1 = textOffsets[var0 + 1] - textOffsets[var0]) == 0) {
             return null;
         } else {
             return new String(textData, textOffsets[var0], var1, textEncoding);
         }
      } catch (Exception var2) {
         return null;
      }
   }
}
