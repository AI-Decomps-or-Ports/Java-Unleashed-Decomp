import java.io.ByteArrayInputStream;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.media.Manager;
import javax.microedition.media.control.VolumeControl;

class Entity implements Runnable {
   int posX;
   int posY;
   int drawFlags;
   Sprite sprite;
   private int anim;
   private int aframe;
   public int aframeTimer;
   private boolean animDirty;
   private static int frameTimeUnitMs = 40;
   // ORIGINAL BEHAVIOR: set in the static initializer, not a compile-time constant, so reads stay field reads.
   private static final int SOUND_CHANNELS;
   static {
       SOUND_CHANNELS = 2;
   }
   
   private static int soundVolume;
   static int soundSlotCount;
   private static boolean soundEnabled;
   private static byte[][] soundData;
   private static int[] soundFormat;
   private static javax.microedition.media.Player[] channelPlayer;
   private static int[] channelSound;
   private static int[] channelPriority;
   private static int[] channelState;
   private static int[] channelVolume;
   private static int[] channelLoops;
   private static int[] soundQueue;
   private static int[] soundQueueHead;
   private static int[] soundQueueLength;
   private static boolean tilemapReady = false;
   private static int LAYER_COUNT = 4;
   private static int[] tilemapParams;
   private static int[][] layerInfo;
   private static byte[][][] layerData;
   private static Image[][] layerBuffer;
   private static Graphics[][] layerBufferGraphics;
   private static Sprite[] layerTileset;

   Entity() {
      this.reset();
   }

   final void reset() {
      this.posX = 0;
      this.posY = 0;
      this.anim = -1;
      this.aframe = 0;
      this.sprite = null;
      this.drawFlags = 0;
      this.aframeTimer = 0;
      this.animDirty = true;
   }

   final void setPosition(int var1, int var2) {
      this.posX = var1;
      this.posY = var2;
   }

   final void setAnim(int var1) {
      this.setAnim(var1, -1);
   }

   void setAnim(int var1, int var2) {
      if (this.animDirty || var1 != this.anim) {
         this.anim = var1;
         this.setAFrame(0);
         this.animDirty = false;
      }
   }

   final int getAnim() {
      return this.anim;
   }

   final int setAFrame(int var1) {
      if (this.anim < 0) {
         return -1;
      } else {
         int var2 = this.getAFrameCount();

         while (var1 > var2) {
            var1 -= var2;
         }

         this.aframe = var1;
         this.aframeTimer = 0;
         return var1;
      }
   }

   final int getAFrame() {
      return this.aframe;
   }

   final int getAFrameCount() {
      if (this.anim >= 0) {
          return this.sprite.getAFrameCount(this.anim);
      } else {
          return -1;
      }
   }

   final int getAFrameDurationMs() {
      if (this.anim >= 0) {
          return this.sprite.getAFrameTime(this.anim, this.aframe) * frameTimeUnitMs;
      } else {
          return 0;
      }
   }

   final void paint() {
      if (this.anim < 0) {
          return;
      }
      this.sprite.paintAFrame(GameLib.graphics, this.anim, this.aframe, this.posX, this.posY, this.drawFlags, 0, 0);
   }

   private static int wrapQueueIndex(int var0) {
      while (var0 >= 7) {
         var0 -= 7;
      }

      while (var0 < 0) {
         var0 += 7;
      }

      return var0;
   }

   private static int soundQueueSlot(int var0, int var1) {
      return var0 * 7 * 5 + var1 * 5;
   }

   private static int soundQueueValue(int var0, int var1) {
      return soundQueue[soundQueueSlot(var0, soundQueueHead[var0]) + var1];
   }

   private static void queueSoundCommand(int var0, int var1, int var2, int var3, int var4, int var5) {
      if (!soundEnabled) {
          return;
      }
      int var6 = soundQueueHead[var0];
      int var7 = soundQueueLength[var0];
      int var8 = wrapQueueIndex(var6 + var7);
      for (int var9 = 0; var9 < var7; var9++) {
            int var10 = wrapQueueIndex(var8 - var9 - 1);
            int var11 = soundQueueSlot(var0, var10);
            if (soundQueue[var11] == var1 && (var1 != 3 && var1 != 1 || soundQueue[var11 + 2] >= var3)) {
               soundQueue[var11] = 0;
            }
         }
      int var12 = soundQueueSlot(var0, var8);
      soundQueue[var12] = var1;
      soundQueue[var12 + 1] = var2;
      soundQueue[var12 + 2] = var3;
      soundQueue[var12 + 3] = var4;
      soundQueue[var12 + 4] = var5;
      soundQueueLength[var0]++;
   }

   static void initSound(int var0) {
      channelPlayer = new javax.microedition.media.Player[SOUND_CHANNELS];
      channelSound = new int[SOUND_CHANNELS];
      channelPriority = new int[SOUND_CHANNELS];
      channelState = new int[SOUND_CHANNELS];
      channelVolume = new int[SOUND_CHANNELS];
      channelLoops = new int[SOUND_CHANNELS];
      soundQueue = new int[SOUND_CHANNELS * 7 * 5];
      soundQueueHead = new int[SOUND_CHANNELS];
      soundQueueLength = new int[SOUND_CHANNELS];

      for (int var1 = 0; var1 < SOUND_CHANNELS; var1++) {
         channelSound[var1] = -1;
         soundQueueHead[var1] = 0;
         soundQueueLength[var1] = 0;
      }

      soundData = new byte[soundSlotCount = 10][];
      soundFormat = new int[soundSlotCount];
      soundVolume = 100;
      soundEnabled = true;
   }

   static void loadSound(String var0, int var1) {
      loadSoundFromPack(var0, var1, true);
   }

   /** Loads sound {@code index} from pack {@code packName}. Inlined by the original's optimizer. */
   private static void loadSoundFromPack(String packName, int index, boolean option) {
      ignoreOption(option);
      if (soundEnabled && index >= 0) {
         GameLib.openPack(packName);
         byte[] data = GameLib.readPackEntry(index);
         setSoundData(data, GameLib.packEntryFlags, index, true);
      }
   }

   /** Stores a loaded sound and its format in slot {@code index}. Inlined by the original's optimizer. */
   private static void setSoundData(byte[] data, int format, int index, boolean option) {
      ignoreOption(option);
      if (soundEnabled) {
         soundData[index] = data;
         soundFormat[index] = format;
      }
   }

   /**
    * MATCHING AID (not original code): does nothing. Gameloft's optimizer kept the unused
    * parameters here, but our ProGuard replay would delete them; passing them to this method keeps
    * them, so the bytecode matches. Behavior is unaffected and the optimizer removes the call.
    */
   private static void ignoreOption(boolean option) {
   }

   static void unloadSound(int var0) {
      if (!soundEnabled) {
          return;
      }
      if (var0 < 0) {
          return;
      }
      soundData[var0] = null;
      GameLib.gc();
   }

   static final void releaseChannel(int var0) {
      queueSoundCommand(var0, 2, -1, -1, -1, -1);
   }

   static void playSound(int var0, int var1, int var2, int var3, int var4) {
      if (var1 < 0) {
          return;
      }
      queueSoundCommand(var0, 3, var1, var4, 100, 1);
   }

   // Matches the retail bytecode in the 1-pass ProGuard replay: the retail game keeps the
   // command value 4 in a local that is never read, a leftover of the optimizer inlining
   // queueChannelCommand in its last pass, and a single pass reproduces that leftover.
   static final void stopChannel(int var0) {
      queueChannelCommand(var0, 4);
   }

   /** Queues sound command {@code command} for {@code channel} with no arguments. Inlined by the original's optimizer. */
   private static void queueChannelCommand(int channel, int command) {
      queueSoundCommand(channel, command, -1, -1, -1, -1);
   }

   private static void prepareChannel(int var0) throws Exception {
      int var1 = soundQueueValue(var0, 1);
      int var2 = soundQueueValue(var0, 2);
      if (!(channelState[var0] != 2 || channelPriority[var0] >= var2)) {
          return;
      }
      if (!(channelSound[var0] != var1 || channelState[var0] == 0)) {
          return;
      }
      releasePlayer(var0);
      channelPlayer[var0] = Manager.createPlayer(new ByteArrayInputStream(soundData[var1]), GameLib.getString(soundFormat[var1]));
      if (channelPlayer[var0] == null) {
          return;
      }
      channelPlayer[var0].realize();
      channelPlayer[var0].prefetch();
      channelState[var0] = 1;
      channelSound[var0] = var1;
   }

   static void setSoundVolume(int var0) {
       if (!soundEnabled) {
           return;
       }
       soundVolume = var0;
       try {
           for (int var1 = 0; var1 < SOUND_CHANNELS; var1++) {
               if (channelPlayer[var1] != null && channelPlayer[var1] != null) {
                   ((VolumeControl) channelPlayer[var1].getControl("VolumeControl")).setLevel(channelVolume[var1] * soundVolume * 100 / 10000);
               }
           }
           return;
       } catch (Exception var2) {
       }
   }

   static void updateSound() {
      if (soundEnabled) {
         for (int var0 = 0; var0 < SOUND_CHANNELS; var0++) {
            if (soundQueueLength[var0] > 0 && channelState[var0] == 2) {
               boolean var1;
               try {
                  var1 = isChannelPlaying(var0);
               } catch (Exception var13) {
                  var1 = false;
               }

               if (!var1) {
                  channelState[var0] = 1;
               }
            }

            while (soundQueueLength[var0] > 0) {
               try {
                  switch (soundQueueValue(var0, 0)) {
                     case 1:
                        prepareChannel(var0);
                        break;
                     case 2:
                        releasePlayer(var0);
                        break;
                     case 3:
                        startQueuedSound(var0);
                        break;
                     case 4:
                        stopQueuedSound(var0);
                        break;
                     case 5:
                        pauseQueuedSound(var0);
                        break;
                     case 6:
                        resumeQueuedSound(var0);
                  }
               } catch (Exception var12) {
               }

               popSoundQueue(var0);
            }
         }
      }
   }

   /** Starts the sound at the head of {@code channel}'s queue. Inlined by the original's optimizer. */
   private static void startQueuedSound(int channel) throws Exception {
      prepareChannel(channel);
      if (channelState[channel] != 1 || channelPlayer[channel] == null) {
         return;
      }

      int sound = soundQueueValue(channel, 1);
      int priority = soundQueueValue(channel, 2);
      int loops = soundQueueValue(channel, 4);
      int volume = soundQueueValue(channel, 3);
      if (loops == 0) {
         channelPlayer[channel].setLoopCount(-1);
      } else {
         channelPlayer[channel].setLoopCount(loops);
      }

      ((VolumeControl)channelPlayer[channel].getControl("VolumeControl")).setLevel(volume * soundVolume * 100 / 10000);
      channelPlayer[channel].start();
      channelState[channel] = 2;
      channelVolume[channel] = volume;
      channelLoops[channel] = loops;
      channelPriority[channel] = priority;
      channelSound[channel] = sound;
   }

   /** Stops {@code channel} and releases its player. Inlined by the original's optimizer. */
   private static void stopQueuedSound(int channel) throws Exception {
      if (channelPlayer[channel] != null) {
         channelPlayer[channel].stop();
         channelState[channel] = 1;
         releasePlayer(channel);
      }
   }

   /** Pauses {@code channel} if it is playing. Inlined by the original's optimizer. */
   private static void pauseQueuedSound(int channel) throws Exception {
      if (channelState[channel] == 2 && channelPlayer[channel] != null) {
         channelPlayer[channel].stop();
         channelState[channel] = 3;
      }
   }

   /** Resumes {@code channel} if it is paused. Inlined by the original's optimizer. */
   private static void resumeQueuedSound(int channel) throws Exception {
      if (channelState[channel] == 3 && channelPlayer[channel] != null) {
         channelPlayer[channel].start();
         channelState[channel] = 2;
      }
   }

   /** Drops the command at the head of {@code channel}'s queue. Inlined by the original's optimizer. */
   private static void popSoundQueue(int channel) {
      soundQueueHead[channel] = wrapQueueIndex(soundQueueHead[channel] + 1);
      soundQueueLength[channel]--;
   }

   public void run() {
   }

   protected static boolean isChannelPlaying(int var0) {
       if (!soundEnabled) {
           return false;
       } else {
           if (channelPlayer[var0] == null) {
               return false;
           } else {
               if (channelPlayer[var0].getState() != 400) {
                   return false;
               } else {
                   return true;
               }
           }
       }
   }

   private static void releasePlayer(int var0) throws Exception {
      if (!soundEnabled) {
          return;
      }
      if (channelPlayer[var0] != null) {
            channelPlayer[var0].stop();
            channelPlayer[var0].deallocate();
            channelPlayer[var0].close();
            channelPlayer[var0] = null;
            GameLib.gc();
         }
      channelState[var0] = 0;
   }

   static void stopAllSounds() {
      for (int var0 = 0; var0 < SOUND_CHANNELS; var0++) {
         stopChannel(var0);
      }

      updateSound();
   }

   static void initTilemap(int var0, int var1, int var2, int var3) {
      tilemapParams = new int[8];
      layerInfo = new int[LAYER_COUNT][15];
      layerData = new byte[LAYER_COUNT][2][];
      layerBuffer = new Image[LAYER_COUNT][1];
      layerBufferGraphics = new Graphics[LAYER_COUNT][1];
      layerTileset = new Sprite[LAYER_COUNT];
      tilemapParams[0] = var0;
      tilemapParams[1] = var1;
      tilemapParams[2] = 16;
      tilemapParams[4] = 0;
      tilemapParams[5] = 16;
      tilemapParams[7] = 0;
      tilemapReady = true;
   }

   private static final boolean hasLayerFlag(int var0, int var1) {
      if ((layerInfo[var0][14] & var1) != 0) {
          return true;
      } else {
          return false;
      }
   }

   private static final void setLayerFlag(int var0, int var1, boolean var2) {
       if (var2) {
           layerInfo[var0][14] |= var1;
           return;
       } else {
           layerInfo[var0][14] &= ~var1;
       }
   }

   static void loadLayer(int var0, byte[] var1, byte[] var2, byte[] var3, Sprite var4, int var5, int var6, int var7, int var8) {
      if (!tilemapReady) {
          return;
      }
      resetLayer(var0, false);
      layerData[var0][0] = var2;
      layerData[var0][1] = var3;
      layerInfo[var0][2] = GameLib.readShortLE(var1, 0);
      layerInfo[var0][3] = GameLib.readShortLE(var1, 2);
      layerInfo[var0][4] = layerInfo[var0][2] * tilemapParams[2];
      layerInfo[var0][5] = layerInfo[var0][3] * tilemapParams[5];
      layerTileset[var0] = var4;
      try {
            int var9 = tilemapParams[0] % tilemapParams[2];
            int var10 = 1 + (var9 != 0 ? 1 : 0);
            layerInfo[var0][6] = tilemapParams[0] - var9 + var10 * tilemapParams[2];
            int var11 = tilemapParams[1] % tilemapParams[5];
            int var12 = 1 + (var11 != 0 ? 1 : 0);
            layerInfo[var0][7] = tilemapParams[1] - var11 + var12 * tilemapParams[5];
            if (0 == var0) {
               if (layerBuffer[var0][0] == null
                  || layerBuffer[var0][0].getWidth() != layerInfo[var0][6]
                  || layerBuffer[var0][0].getHeight() != layerInfo[var0][7]) {
                  layerBuffer[var0][0] = Image.createImage(layerInfo[var0][6], layerInfo[var0][7]);
                  layerBufferGraphics[var0][0] = layerBuffer[var0][0].getGraphics();
               }
            } else {
               layerBuffer[var0][0] = layerBuffer[0][0];
               layerBufferGraphics[var0][0] = layerBufferGraphics[0][0];
            }

            setLayerFlag(var0, 4, true);
         } catch (Exception var13) {
         }
      layerInfo[var0][8] = -1;
      layerInfo[var0][9] = -1;
      layerInfo[var0][10] = -1;
      layerInfo[var0][11] = -1;
      layerInfo[var0][0] = 1;
      layerInfo[var0][1] = 1;
      layerInfo[var0][12] = 0;
      layerInfo[var0][13] = 0;
      setLayerFlag(var0, 1, var7 == 1);
      setLayerFlag(var0, 2, var8 == 1);
      setLayerFlag(var0, 8, false);
   }

   static void clearLayer(int var0) {
      resetLayer(var0, true);
   }

   private static void resetLayer(int var0, boolean var1) {
      if (!tilemapReady) {
          return;
      }
      layerInfo[var0] = new int[15];
      if (var1) {
            layerBuffer[var0] = new Image[1];
            layerBufferGraphics[var0] = new Graphics[1];
         }
      layerData[var0] = new byte[2][];
      layerTileset[var0] = null;
   }

   // ORIGINAL BEHAVIOR (not byte-identical): Everything matches except one spot:
   //   blitLayerBuffer(..., y + 0), where the retail bytecode keeps 'ILOAD y; ICONST_0; IADD'. Our
   //   ProGuard 4.2 replay folds the '+ 0' away in every source form tried (literal, local, static
   //   field, getter). Behavior is identical.
   static void drawLayer(Graphics var0, int var1, int var2, int var3) {
      if (tilemapReady) {
         int var4 = 0;
         int var5 = 0;
         int var6 = 0;
         int var7 = 0;
         if (var0 != null) {
            var4 = var0.getClipX();
            var5 = var0.getClipY();
            var6 = var0.getClipWidth();
            var7 = var0.getClipHeight();
         }

         int var8 = tilemapParams[0];
         int var9 = tilemapParams[1];
         if (var3 == -1) {
            for (int var10 = 0; var10 < LAYER_COUNT; var10++) {
               drawLayer(var0, 0, 0, var10);
            }
         } else if (layerInfo[var3][0] == 1 && layerInfo[var3][1] == 1) {
            int var13 = layerInfo[var3][12];
            int var14 = layerInfo[var3][13];
            if (hasLayerFlag(var3, 4)) {
               int var15 = var13;
               int var16 = var14;
               if (var15 < 0) {
                  var15 -= tilemapParams[2];
               }

               if (var16 < 0) {
                  var16 -= tilemapParams[5];
               }

               int var17 = var15 / tilemapParams[2];
               int var18 = var16 / tilemapParams[5];
               int var19 = var17 + layerInfo[var3][6] / tilemapParams[2] - 1;
               int var20 = var18 + layerInfo[var3][7] / tilemapParams[5] - 1;
               if (layerInfo[var3][8] != var17 || layerInfo[var3][10] != var19) {
                  int var21;
                  int var22;
                  if (layerInfo[var3][8] >= var17 && layerInfo[var3][10] >= var19) {
                     if (layerInfo[var3][8] > var19) {
                        var21 = var17;
                        var22 = var19;
                     } else {
                        var21 = var17;
                        var22 = layerInfo[var3][8] - 1;
                     }
                  } else if (layerInfo[var3][10] < var17) {
                     var21 = var17;
                     var22 = var19;
                  } else {
                     var21 = layerInfo[var3][10] + 1;
                     var22 = var19;
                  }

                  drawLayerTiles(layerBufferGraphics[var3][0], var3, var21, var18, var22 - var21, var20 - var18, 0, 0);
                  layerInfo[var3][8] = var17;
                  layerInfo[var3][10] = var19;
               }

               if (layerInfo[var3][9] != var18 || layerInfo[var3][11] != var20) {
                  int var23;
                  int var24;
                  if (layerInfo[var3][9] >= var18 && layerInfo[var3][11] >= var20) {
                     if (layerInfo[var3][9] > var20) {
                        var23 = var18;
                        var24 = var20;
                     } else {
                        var23 = var18;
                        var24 = layerInfo[var3][9] - 1;
                     }
                  } else if (layerInfo[var3][11] < var18) {
                     var23 = var18;
                     var24 = var20;
                  } else {
                     var23 = layerInfo[var3][11] + 1;
                     var24 = var20;
                  }

                  drawLayerTiles(layerBufferGraphics[var3][0], var3, var17, var23, var19 - var17, var24 - var23, 0, 0);
                  layerInfo[var3][9] = var18;
                  layerInfo[var3][11] = var20;
               }

               if (var0 != null) {
                  while (var13 < 0) {
                     var13 += layerInfo[var3][6];
                  }

                  while (var14 < 0) {
                     var14 += layerInfo[var3][7];
                  }

                  int var25 = var13 % layerInfo[var3][6];
                  int var26 = var14 % layerInfo[var3][7];
                  int var27 = (var13 + var8) % layerInfo[var3][6];
                  int var28 = (var14 + var9) % layerInfo[var3][7];
                  if (var27 > var25) {
                     if (var28 > var26) {
                        blitLayerBuffer(var0, var3, var25, var26, var8, var9, 0, var2 + 0);
                     } else {
                        blitLayerBuffer(var0, var3, var25, var26, var8, var9 - var28, 0, var2 + 0);
                        blitLayerBuffer(var0, var3, var25, 0, var8, var28, 0, var9 - var28 + var2);
                     }
                  } else if (var28 > var26) {
                     blitLayerBuffer(var0, var3, var25, var26, var8 - var27, var9, 0, var2 + 0);
                     blitLayerBuffer(var0, var3, 0, var26, var27, var9, var8 - var27, var2 + 0);
                  } else {
                     blitLayerBuffer(var0, var3, var25, var26, var8 - var27, var9 - var28, 0, var2 + 0);
                     blitLayerBuffer(var0, var3, var25, 0, var8 - var27, var28, 0, var9 - var28 + var2);
                     blitLayerBuffer(var0, var3, 0, var26, var27, var9 - var28, var8 - var27, var2 + 0);
                     blitLayerBuffer(var0, var3, 0, 0, var27, var28, var8 - var27, var9 - var28 + var2);
                  }
               }
            } else {
               int var29 = var13;
               int var30 = var14;
               if (var29 < 0) {
                  var29 -= tilemapParams[2];
               }

               if (var30 < 0) {
                  var30 -= tilemapParams[5];
               }

               int var31 = var29 / tilemapParams[2];
               int var32 = var30 / tilemapParams[5];
               int var33;
               if ((var33 = var8 / tilemapParams[2]) * tilemapParams[2] < var8) {
                  var33++;
               }

               int var34;
               if ((var34 = var9 / tilemapParams[5]) * tilemapParams[5] < var9) {
                  var34++;
               }

               int var35 = var31 * tilemapParams[2] - var13;
               int var36 = var32 * tilemapParams[5] - var14;
               drawLayerTiles(var0, var3, var31, var32, var33, var34, var35, var36 + var2);
            }

            if (var0 != null) {
               var0.setClip(var4, var5, var6, var7);
            }
         }
      }
   }

   private static void blitLayerBuffer(Graphics var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      var0.setClip(var6, var7, var4, var5);
      var0.drawImage(layerBuffer[var1][0], var6 - var2, var7 - var3, 0);
   }

   // ORIGINAL BEHAVIOR (not byte-identical): The retail bytecode decrements a loop counter as
   //   'ILOAD; DUP; ICONST_1; ISUB; ISTORE' (no IINC). javac always uses IINC for an int local,
   //   and our ProGuard turns 'x = x - 1' back into IINC; no setting tried (javac 8, ProGuard 4.0
   //   to 4.4, 1 or 3 passes) produces it. The rest of the method is fixable. Behavior is
   //   identical.
   private static void drawLayerTiles(Graphics var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      boolean var8 = hasLayerFlag(var1, 4);
      boolean var9 = hasLayerFlag(var1, 1);
      boolean var10 = hasLayerFlag(var1, 2);
      int var11 = layerInfo[var1][2];
      int var12 = layerInfo[var1][3];
      byte[] var13 = layerData[var1][0];
      byte[] var14 = layerData[var1][1];
      int var15 = tilemapParams[2];
      int var16 = tilemapParams[5];
      int var17;
      int var18;
      if (var8) {
         var17 = var2 * tilemapParams[2] % layerInfo[var1][6] + var6;
         var18 = var3 * tilemapParams[5] % layerInfo[var1][7] + var7;
         if (var17 < 0) {
            var17 += layerInfo[var1][6];
         }

         if (var18 < 0) {
            var18 += layerInfo[var1][7];
         }
      } else {
         var17 = var6;
         var18 = var7;
      }

      if (!var9) {
         if (var2 < 0) {
            var4 += var2;
            var2 = 0;
         }

         if (var2 + var4 >= var11) {
            var4 = var11 - var2;
         }
      } else {
         while (var2 < 0) {
            var2 += var11;
         }

         while (var2 >= var11) {
            var2 -= var11;
         }
      }

      if (!var10) {
         if (var3 < 0) {
            var5 += var3;
            var3 = 0;
         }

         if (var3 + var5 >= var12 && (var5 = var12 - var3) == 0) {
            return;
         }
      } else {
         while (var3 < 0) {
            var3 += var12;
         }

         while (var3 >= var12) {
            var3 -= var12;
         }
      }

      while (var5-- >= 0) {
         int var19 = var17;
         int var20 = var4;
         int var21 = var2;

         while (var20-- >= 0) {
            int var22;
            int var23;
            if ((var22 = var21 + var3 * var11) < var13.length && (var23 = var13[var22] & 255) != 255) {
               int var25;
               if (var14 == null) {
                  var25 = 0;
               } else {
                  var25 = var14[var22] & 255;
               }

               if (layerTileset[var1].getFrameCount() == 0) {
                  layerTileset[var1].paintModule(var0, var23, var19, var18, var25);
               } else {
                  int var26 = var19;
                  int var27 = var18;
                  if ((var25 & 1) != 0) {
                     var26 += tilemapParams[2];
                  }

                  if ((var25 & 2) != 0) {
                     var27 += tilemapParams[5];
                  }

                  layerTileset[var1].paintFrame(var0, var23, var26, var27, var25);
               }
            }

            if (++var21 >= var11) {
               if (!var9) {
                  break;
               }

               var21 = 0;
            }

            var19 += var15;
            if (var8 && var19 >= layerInfo[var1][6]) {
               var19 = 0;
            }
         }

         if (++var3 >= var12) {
            if (!var10) {
               break;
            }

            var3 = 0;
         }

         var18 += var16;
         if (var8 && var18 >= layerInfo[var1][7]) {
            var18 = 0;
         }
      }
   }

   /** Returns the vertical scroll to store for {@code y}, mirrored when {@code layer} has flag 8. Inlined by the original's optimizer. */
   private static int toLayerScrollY(int layer, int y) {
      return hasLayerFlag(layer, 8) ? layerInfo[layer][5] - tilemapParams[1] - y : y;
   }

   static final void setLayerScroll(int var0, int var1, int var2) {
      layerInfo[var0][12] = var1;
      layerInfo[var0][13] = toLayerScrollY(var0, var2);
      if (!hasLayerFlag(var0, 1)) {
         if (layerInfo[var0][12] < 0) {
            layerInfo[var0][12] = 0;
         } else if (layerInfo[var0][12] + tilemapParams[0] > layerInfo[var0][4]) {
            layerInfo[var0][12] = layerInfo[var0][4] - tilemapParams[0];
         }
      }

      if (!hasLayerFlag(var0, 2)) {
         if (layerInfo[var0][13] < 0) {
            layerInfo[var0][13] = 0;
            return;
         }

         if (layerInfo[var0][13] + tilemapParams[1] > layerInfo[var0][5]) {
            layerInfo[var0][13] = layerInfo[var0][5] - tilemapParams[1];
         }
      }
   }

   static final int getScrollX(int var0) {
      return layerInfo[1][12];
   }

   static final int getScrollY(int var0) {
      if (hasLayerFlag(1, 8)) {
          return layerInfo[1][5] - tilemapParams[1] - layerInfo[1][13];
      } else {
          return layerInfo[1][13];
      }
   }

   static final int getLayerWidth(int var0) {
      return layerInfo[1][4];
   }

   static final int getLayerHeight(int var0) {
      return layerInfo[1][5];
   }
}
