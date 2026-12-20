import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Graphics;
import javax.microedition.rms.RecordStore;

public final class Game extends GameLib implements Constants {
   private static Display unusedDisplay;
   public static int gameState;
   private static int pendingGameState;
   private static boolean stateChangePending;
   private static boolean stateEntryPending;
   public static int frameCounter;
   private static int stateElapsedMs;
   static int viewOffsetY;
   static int viewWidth;
   static int viewHeight;
   static int mapWidthTiles;
   static int layerHeightTiles;
   static int mapHeightTiles;
   static int cameraX;
   static int cameraY;
   public static int cameraMaxX;
   public static int cameraMaxY;
   public static int cameraMinX;
   public static int cameraMinY;
   private static int ae;
   private static int af;
   static Actor activeCameraRegionActor;
   static int[] updateRect = new int[4];
   static int[] nearRect = new int[4];
   private static int cameraMode;
   public static int levelIndex = -1;
   private static int timeTrialLevelIndex = -1;
   private static boolean ai;
   private static int highestUnlockedLevel;
   private static int highestTimeTrialLevel;
   private static int[] soundVolumeLevels = new int[]{0, 33, 80, 100};
   private static int am = 3;
   private static int an = 3;
   private static byte[] musicDurationSeconds = new byte[]{36, 3, 9, 7, 20, 20, 22, 25, 26, 30};
   private static long musicLoopStartMs = -1L;
   private static int interruptedSoundId = -1;
   private static int currentSoundId = -1;
   private static boolean resumeSoundLoop;
   private static int activeLoadKind;
   private static int screenStepOrScrollY;
   private static int loadStepCount;
   private static int requestedLoadKind;
   private static int deferredGameState;
   private static int menuReturnState;
   private static boolean loadTransitionPending;
   private static boolean loadComplete;
   private static boolean drawLoadingProgress;
   private static boolean aC;
   private static String loadStatusText;
   private static int leftSoftKeyTextId = -1;
   private static int rightSoftKeyTextId = -1;
   private static boolean aG = false;
   private static int[] savedMenuSelectionIndices = new int[10];
   private static int[] menuSourceTextIds;
   private static int[] menuTextIds = new int[20];
   private static int menuSelectionIndex;
   private static int menuFirstVisibleIndex;
   private static int menuItemCount;
   private static int menuVisibleItemLimit;
   private static int pendingMenuAction;
   private static boolean hasEnabledMenuItems = false;
   private static boolean showMenuScrollArrows = false;
   private static int selectedStageGroup = 0;
   private static int maxSelectableStageGroup = -1;
   private static int[] stageTabColors = new int[]{14835037, 1201877, 16371768, 4249262};
   private static int[] mainMenuTextIds = new int[]{91, 69, 152, 72, 73, 75, 77};
   /** A second copy of the main menu's entries that nothing reads; the original's optimizer removed the field but kept its initializer. */
   private static int[] spareMainMenuTextIds = new int[]{91, 69, 152, 72, 73, 75, 77};
   private static int[] pauseMenuTextIds = new int[]{92, 93, 223, 73, 68, 77};
   private static int[] levelTitleTextIds = new int[]{141, 142, 143, 144, 145, 146, 147, 148};
   private static int[] timeTrialResultMenuTextIds = new int[]{215, 214, 216};
   private static int[] stageGroup0TextIds = new int[]{162, 163};
   private static int[] stageGroup1TextIds = new int[]{162, 163, 165};
   private static int[] stageGroup2TextIds = new int[]{162, 163, 165};
   private static int[][] stageGroupTextIds = new int[][]{stageGroup0TextIds, stageGroup1TextIds, stageGroup2TextIds};
   private static boolean dialogVisible = false;
   private static boolean dialogResultPending = false;
   private static int dialogKind;
   private static int dialogTextId;
   private static String dialogRawText;
   private static int dialogSelection;
   private static boolean dialogAllowsCancel;
   private static int dialogTextHeight;
   private static int elapsedTimeScore = 0;
   private static int actorInteractionScore = 0;
   private static int collectedItemScore = 0;
   private static int totalStageScore = 0;
   private static int stageRankIndex = 0;
   private static String[] rankLabels = new String[]{"S", "A", "B", "C"};
   private static long slowerTimeScoreThresholdMs = 300000L;
   private static long fasterTimeScoreThresholdMs = 150000L;
   public static int scoreCounter300 = 0;
   public static int scoreCounter200 = 0;
   private static boolean soundEnabled;
   private static int unlockedRewardBits;
   private static boolean bu;
   private static boolean bv;
   private static int[] bestLevelRanks = new int[8];
   private static int[] bestLevelTimesMs = new int[40];
   private int unusedStartupValue = 0;
   private static int levelDrawWarmupCounter = 0;
   private int bootLoadStep = 0;
   private static String[] startupTextLines;
   private static boolean loadingScreenDirty = true;
   private int[] loadingTipTextIds = new int[]{189, 190, 191, 192, 193, 194, 195, 196};
   private static int loadingTipState = 0;
   private static int restartMenuMusic = 0;
   private static int settingsSelectionIndex = 0;
   private boolean showAlternateAboutText;
   private static String[] creditsTextLines;
   private static int helpPageIndex = 0;
   private static int helpSectionIndex = 0;
   private static int resultsDismissedState = 0;
   private static int nextStageRoute = 0;
   private static boolean timeTrialMode = false;
   private int newTimeRankIndex;
   private static long resultTimeMs = 0L;
   private static Actor rewardDisplayActor;
   private static int[][] levelRewardAnimationIds = new int[][]{{-1}, {17}, {19}, {-1}, {21}, {23}, {25}, {27, 29}};
   private static int[] rewardSlotAnimationIds = new int[]{18, 20, 22, 24, 26, 28, 30};
   private static int rewardDisplayState;
   private static int rewardRevealAnimationId;
   private static int rewardSlotX;
   private static boolean hasAutoPaused;
   public static Sprite[] sprites;
   private static Sprite[] tilesetSprites;
   public static Sprite[] fontSprites;
   private static Sprite splashSprites;
   private static Sprite hudSprites;
   private static Sprite menuSprites;
   private static Sprite titleBackgroundSprite;
   private static String currentWrappedText;
   private static int currentTextHeight;
   private static int menuTransitionDirection;
   private static long menuTransitionElapsedMs;
   private boolean unusedInstanceFlag;
   private static boolean screenDirty = false;
   private static boolean pauseMenuDirty = false;
   private static Entity[] tileLayerEntities;
   private static byte[] levelActorData;
   private static long requiredSpriteMask;
   private static int spriteLoadIndex;
   private static int levelPackBaseId = Integer.parseInt("/12".substring("/12".indexOf(47) + 1, "/12".length()));
   private static int tilesetPackBaseId = Integer.parseInt("/8".substring("/8".indexOf(47) + 1, "/8".length()));
   private static int[] stageTypeFlags = new int[]{0, 256, 1, 1, 513, 2, 258, 514};
   private static byte[][] layerEntryPayloads;
   public static Actor[] levelActors;
   public static Actor[] actorPool;
   private static byte[] usedActorSlot;
   public static short[][] levelActorParams;
   private static byte[] savedActorRemovedFlags;
   private static short[][] regionActorParams;
   private static int regionActorCount;
   public static short[][] dynamicActorParams;
   private static int levelActorParamCount;
   public static int levelActorCount;
   public static int dynamicActorCount;
   public static Actor[] activeActors = new Actor[30];
   public static int activeActorCount;
   private static Actor[] actorDrawList = new Actor[25];
   private static int actorDrawCount;
   static int nextDynamicActorId;
   private static int[] savedCameraState;
   private static int[] savedPlayerState;
   private static int savedLevelIndex = -1;
   private static int removedActorIdCount;
   private static short[] removedActorIds = new short[360];
   private static byte[] collisionTileData;
   static int actorScanFrameInterval = 1;
   private static int cameraLeadX = 0;
   public static int cameraCatchupXFixed8 = 0;
   public static int cameraCatchupElapsedMs = 0;
   public static boolean cameraCatchupLatched = false;
   private static boolean unusedStaticFlag = false;
   private static int cameraShakeOffsetX = 0;
   private static int cameraShakeOffsetY = 0;
   private static int cameraShakeElapsedMs = 0;
   private static int cameraShakeDurationMs = 0;
   private static int cameraShakeAmplitudeX = 0;
   private static int cameraShakeAmplitudeY = 0;
   static int keysPressed;
   static int keysHeld;
   private static int rawKeyMask;
   private static int releasedBeforeFrameMask;
   private static int[][] rawPathSegmentRecords = new int[600][];
   private static int rawPathSegmentCount = 0;
   private static int regionRectCapacity = 10;
   public static int[][] levelRegionRects;
   private static int levelRegionRectCount;
   private static String debugCodeInput = "";
   private static int[] debugKeyHistory = new int[32];
   private static boolean debugCodeSubmitPending = false;
   private static int debugFlags;
   private static int debugKeyHistoryIndex;
   private static String[] debugCodeStrings = new String[]{"00", "11", "99", "98", "33", "77"};
   private static byte[] levelTaskData;
   static boolean taskRunning;
   private static boolean taskSkipEnabled;
   private static int taskScanIndex;
   private static int taskStartOffset;
   private static int taskEndOffset;
   private static int taskInstructionOffset;
   private static int taskInstructionCount;
   private static int taskWaitFrames;
   private static int taskCameraXFixed8;
   private static int taskCameraYFixed8;
   private static int taskCameraTargetXFixed8;
   private static int taskCameraTargetYFixed8;
   private static int taskCameraMoveFrames;
   static Actor[] taskActors;
   private static int[] taskAnimationBases;
   private static boolean taskFastForward = false;
   private static boolean taskDialogWaiting = false;
   private static int taskDialogWaitFrames = 0;
   private static int dialogSpeakerSlot = -1;
   private static int dialogMessageTextId = -1;
   private static boolean taskDialogVisible = false;
   private static int taskDialogX = 0;
   private static int taskDialogY = 0;
   private static int taskDialogWidth = 48;
   private static int taskDialogHeight = 7;
   private static int taskDialogStepX = 0;
   private static int taskDialogStepY = 0;
   private static int taskDialogPage = 0;
   private static int taskDialogPageCount = 0;
   private static String taskDialogContinueLabel = "5 >>";
   private static String[] taskDialogPages;
   private static Actor taskDialogActor = null;
   private static int taskDialogActorFrames = 0;
   private static boolean taskDialogActorLeaving = false;
   private static int letterboxBarHeight;
   private static int letterboxState;
   private static int letterboxTargetHeight;
   private static int screenOverlayState;
   private static int screenOverlayAmount;
   static boolean pausePlayerMeterDrain = false;
   private static long levelElapsedMs = 0L;
   private static String levelTimerText;
   private static int[][] timedIdSlots = new int[][]{{-1, 0}, {-1, 0}, {-1, 0}};
   private static int lastSpeedMeterWidth = 0;
   private static String lastHudCounterText = "999";
   private static int lastPlayerMeterWidth = 999;
   private static int lastHudParam14 = 999;
   private static boolean hudBackgroundDirty = true;
   private static int lastOtherActorMeterWidth = 999;
   private static int lastPlayerNarrowMeterWidth = 999;
   private static int hudBarWidthScratch = 999;
   private static boolean hudValuesDirty = true;
   private static boolean timeTrialFailed = false;
   private static boolean creditsAdvanceRequested;

   public final void hideNotify() {
      Game var1 = this;
      interruptedSoundId = -1;

      try {
         if (currentSoundId >= 0 && Entity.isChannelPlaying(0)) {
            interruptedSoundId = currentSoundId;
            resumeSoundLoop = true;
            if (currentSoundId == 2 || currentSoundId == 3) {
               resumeSoundLoop = false;
            }
         }

         System.out.println("s_interruptedSoundID = " + interruptedSoundId);
      } catch (Exception var2) {
         interruptedSoundId = -1;
      }

      stopPrimarySound(0);
      GameLib.pause();
   }

   public final void showNotify() {
      (this).resume();
      playGameSound(0, interruptedSoundId, resumeSoundLoop);
      clearKeyMask(-1);
   }

   static void ensureLevelMusic() {
      tryStartLevelMusic();
   }

   /** Starts the level music if needed, printing any error. Inlined by the original's optimizer. */
   private static void tryStartLevelMusic() {
      try {
         startLevelMusicIfIdle();
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   /** Starts the stage's music track when the music channel is idle. Inlined by the original's optimizer. */
   private static void startLevelMusicIfIdle() {
      if (!Entity.isChannelPlaying(0)) {
         if (isBaseTilesetStageZero(levelIndex)) {
            playGameSound(0, 7, true);
            return;
         }

         if (isAlternateModeStage(levelIndex)) {
            playGameSound(0, 8, true);
            return;
         }

         if (hasStageFlag1And512(levelIndex)) {
            playGameSound(0, 4, true);
            return;
         }

         if (hasStageFlag2And512(levelIndex)) {
            playGameSound(0, 9, true);
            return;
         }

         if (isTilesetStageOne(levelIndex)) {
            playGameSound(0, 6, true);
            return;
         }

         if (isTilesetStageTwo(levelIndex)) {
            playGameSound(0, 5, true);
            return;
         }

         if (isTilesetStageThree(levelIndex)) {
            playGameSound(0, -1, true);
         }
      }
   }

   private static void initializeSoundEngine() {
      loadStatusText = "-- LOAD SOUND ENGINE --";

      try {
         System.out.println("s_snd_maxNbSoundSlot : " + Entity.soundSlotCount);
         GameLib.loadStringTable("/0");
         Entity.initSound(10);
         Entity.setSoundVolume(soundVolumeLevels[3]);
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

   static void playGameSound(int var0, int var1, boolean var2) {
      if (var1 == -1) {
         return;
      }

      if (soundEnabled) {
         try {
            stopSoundsBeforePlay();
            if (var2) {
               musicLoopStartMs = System.currentTimeMillis();
            } else {
               musicLoopStartMs = -1L;
            }

            Entity.playSound(var0, var1, 1, 100, var1);
            currentSoundId = var1;
            return;
         } catch (Exception var5) { var5.printStackTrace(); } // one line: see the note above saveProgressRecord
      }
   }

   /**
    * Stops all game sounds before a new one starts.
    * MATCHING AID (not original code): the int result, always 0, which the caller ignores.
    * Gameloft's optimizer left a pushed-and-popped constant 0 right after this stop, but our
    * ProGuard replay would delete a plain unused constant; returning it from this method keeps it,
    * so the bytecode matches. Behavior is unaffected and the optimizer removes the call.
    */
   private static int stopSoundsBeforePlay() {
      stopGameSounds();
      return 0;
   }

   static void stopPrimarySound(int var0) {
      if (soundEnabled) {
         Entity.stopChannel(0);
         musicLoopStartMs = -1L;
      }
   }

   private static void stopGameSounds() {
      musicLoopStartMs = -1L;
      Entity.stopAllSounds();
   }

   static void releasePrimarySound(int var0) {
      if (soundEnabled) {
         Entity.releaseChannel(0);
      }
   }

   private static boolean isPrimarySoundPlaying(int var0) {
      if (soundEnabled) {
         try {
            return Entity.isChannelPlaying(0);
         } catch (Exception var1) {
            return false;
         }
      } else {
         return false;
      }
   }

   private static void requestGameState(int var0) {
      pendingGameState = var0;
      stateChangePending = true;
   }

   private void runStatePhase(int var1) {
      try {
         switch (gameState) {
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
                  fontSprites = new Sprite[1];
                  soundEnabled = false;
                  this.unusedStartupValue = 0;
                  hasAutoPaused = false;
                  GameLib.atan2(5, 5);
               }

               if (var2 == 1) {
                  requestGameState(2);
               }
               break;
            case 2:
               int var5 = var1;
               Game var6 = this;

               try {
                  if (var5 == 0) {
                     var6.bootLoadStep = 0;

                     try {
                        GameLib.loadText("/" + GameLib.getLanguageCode(0), 0);
                        startupTextLines = splitTextLines(GameLib.getText(202).toUpperCase());
                        GameLib.openPack("/2");
                        fontSprites[0] = loadSpriteFromPack(0, 7, false, false);
                        fontSprites[0].useImageCachePool(0);
                        short[] var10 = (short[])GameLib.readPackArray(1);
                        fontSprites[0].setCharMap(var10);
                        GameLib.closePack();
                     } catch (Exception var93) {
                        var93.printStackTrace();
                     }
                  }

                  if (var5 == 1) {
                     switch (var6.bootLoadStep) {
                        case 0:
                           GameLib.openPack("/5");
                           splashSprites = loadSpriteFromPack(0, 1, true, true);
                           GameLib.closePack();
                           screenDirty = true;
                           GameLib.loadMathTables("/1", 0, 1);
                           loadProgressRecord();
                           soundEnabled = false;
                           break;
                        case 1:
                           GameLib.openPack("/5");
                           if (menuSprites == null) {
                              menuSprites = loadSpriteFromPack(3, 3, true, true);
                           }
                           break;
                        case 2:
                           if (hudSprites == null) {
                              hudSprites = loadSpriteFromPack(2, 1, true, true);
                           }

                           GameLib.closePack();
                           break;
                        case 3:
                           initializeSoundEngine();
                     }

                     var6.bootLoadStep++;
                     if (stateElapsedMs > 16000 && !tryFinishLoadTransition() && var6.bootLoadStep >= 4) {
                        deferredGameState = 3;
                        requestedLoadKind = 0;
                        requestGameState(4);
                     }
                  }

                  if (var5 == 2) {
                     if (stateElapsedMs < 4000) {
                        GameLib.setColor(-1);
                        GameLib.fillRect(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
                        splashSprites.paintFrame(
                           GameLib.graphics,
                           0,
                           GameLib.getScreenWidth() - splashSprites.getFrameWidth(0) >> 1,
                           GameLib.getScreenHeight() - splashSprites.getFrameHeight(0) >> 1,
                           0
                        );
                     } else if (stateElapsedMs < 8000) {
                        GameLib.setColor(-1);
                        GameLib.fillRect(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
                        splashSprites.paintFrame(
                           GameLib.graphics,
                           1,
                           GameLib.getScreenWidth() - splashSprites.getFrameWidth(1) >> 1,
                           GameLib.getScreenHeight() - splashSprites.getFrameHeight(1) >> 1,
                           0
                        );
                     } else if (stateElapsedMs < 12000 && fontSprites[0] != null) {
                        GameLib.setColor(0);
                        GameLib.fillRect(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
                        int var12 = fontSprites[0].getLineHeight();

                        for (int var13 = 0; var13 < startupTextLines.length; var13++) {
                           fontSprites[0].setPalette(5);
                           fontSprites[0].drawString(GameLib.graphics, startupTextLines[var13], GameLib.getScreenWidth() >> 1, 40 + var13 * (var12 + 8), 17);
                        }
                     }

                     screenDirty = false;
                  }

                  if (var5 == 3) {
                     splashSprites = null;
                     startupTextLines = null;
                  }
               } catch (Exception var95) {
               }
               break;
            case 3:
               int var35 = var1;
               if (var35 == 0) {
                  setSoftKeyLabels(-1, -1, false);
                  prepareConfirmationDialog(51, 1, false);
                  dialogVisible = true;
                  menuTransitionDirection = 1;
                  menuTransitionElapsedMs = 0L;
               }

               if (var35 == 1) {
                  if (dialogResultPending) {
                     dialogResultPending = false;
                     if (dialogTextId == 51) {
                        if (dialogSelection == 1) {
                           soundEnabled = true;
                           an = 2;
                           am = 2;
                           playGameSound(0, 0, true);
                           saveProgressRecord();
                        } else {
                           soundEnabled = false;
                           saveProgressRecord();
                           an = 2;
                           am = 2;
                        }
                     }
                  }

                  if (isKeyMaskActive(16416, false)) {
                     requestGameState(6);
                  }
               }

               if (var35 == 2) {
                  if (titleBackgroundSprite != null && !dialogVisible) {
                     titleBackgroundSprite.paintAFrame(GameLib.graphics, 0, 0, 88, 110, 0, 0, 0);
                  } else {
                     titleBackgroundSprite.paintAFrame(GameLib.graphics, 1, 0, 88, 110, 0, 0, 0);
                  }

                  if (!dialogVisible && (System.currentTimeMillis() & 512L) != 0L) {
                     this.drawCenteredText(0, 0, GameLib.getText(63).toUpperCase(), GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() - 18, 3);
                  }
               }
               break;
            case 4:
               int var14 = var1;
               if (var14 == 0) {
                  loadingScreenDirty = true;
                  setSoftKeyLabels(-1, -1, false);
                  int var16 = requestedLoadKind;
                  loadComplete = false;
                  loadTransitionPending = true;
                  screenStepOrScrollY = 0;
                  activeLoadKind = var16;
                  rawPathSegmentCount = 0;
                  loadStatusText = "";
                  switch (activeLoadKind) {
                     case 0:
                        loadStepCount = 8;
                        break;
                     case 1:
                        loadStepCount = 100;
                        unloadAllLevelSteps();
                        break;
                     case 2:
                        loadStepCount = 10;
                  }

                  drawLoadingProgress = true;
                  aC = true;
                  loadingTipState = 0;
                  stopPrimarySound(0);
                  if (activeLoadKind == 1) {
                     titleBackgroundSprite = null;
                  }
               }

               if (var14 == 3) {
                  requestedLoadKind = 5;
               }

               if (var14 == 1) {
                  switch (0) {
                     case 0:
                        break;
                     case 1:
                        break;
                     case 2:
                        break;
                     case 3:
                     default:
                        break;
                     case 4:
                        
                  }

                  if (activeLoadKind == 0) {
                     switch(screenStepOrScrollY) {
                         case 1:
                             GameLib.openPack("/5");
                             titleBackgroundSprite = loadSpriteFromPack(1, 3, true, true);
                             hudSprites = loadSpriteFromPack(2, 1, false, false);
                             GameLib.closePack();
                         }
                  } else if (activeLoadKind == 1) {
                     this.loadLevelStep();
                  } else if (activeLoadKind == 2) {
                     unloadLevelStep();
                  }

                  if (!loadComplete && ++screenStepOrScrollY >= loadStepCount) {
                     loadComplete = true;
                  }

                  if (loadComplete) {
                     tryFinishLoadTransition();
                  }
               }

               if (var14 == 2 && drawLoadingProgress) {
                  GameLib.setClip(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
                  if (aC && loadingScreenDirty || GameLib.justResumed) {
                     drawMenuBackground();
                  }

                  if (drawLoadingProgress) {
                     int var23;
                     if ((var23 = 134 * screenStepOrScrollY / loadStepCount) > 134) {
                        var23 = 134;
                     }

                     if (menuSprites == null) {
                        GameLib.setColor(16777215);
                        GameLib.drawRect(21, 192, 134, 16);
                        GameLib.setColor(9437184);
                        GameLib.fillRect(22, 193, var23 - 2, 14);
                     } else {
                        if (requestedLoadKind == 1 && (loadingScreenDirty || GameLib.justResumed) && activeLoadKind != 0) {
                           setRgbColor(11857407);
                           fillClippedRect(0, 18, GameLib.getScreenWidth(), 165);
                           menuSprites.paintAFrame(GameLib.graphics, 2, 0, GameLib.getScreenWidth() >> 1, (GameLib.getScreenHeight() >> 1) - 40, 0, 0, 0);
                           menuSprites.paintAFrame(GameLib.graphics, 3, 0, GameLib.getScreenWidth() >> 1, (GameLib.getScreenHeight() >> 1) - 10, 0, 0, 0);
                           fontSprites[0].setPalette(4);
                           Sprite var110 = fontSprites[0];
                           var110.drawString(GameLib.graphics, GameLib.getText(197).toUpperCase(), GameLib.getScreenWidth() >> 1, 25, 3);
                        }

                        if (activeLoadKind != 0) {
                           if (requestedLoadKind == 1) {
                              GameLib.setColor(238075);
                           } else {
                              GameLib.setColor(0);
                           }

                           GameLib.fillRect(118, 172, 15, 8);
                           fontSprites[0].setPalette(1);
                           Sprite var111 = fontSprites[0];
                           var111.drawString(GameLib.graphics, GameLib.getText(61).toUpperCase(), (GameLib.getScreenWidth() >> 1) - 10, 176, 3);
                           fontSprites[0]
                              .drawString(GameLib.graphics, "" + screenStepOrScrollY * (100 / loadStepCount), (GameLib.getScreenWidth() >> 1) + 40, 176, 3);
                        }

                        if (activeLoadKind == 1 && (loadingScreenDirty || GameLib.justResumed) && activeLoadKind != 0) {
                           switch (loadingTipState) {
                              case 0:
                                 int var27;
                                 byte var28;
                                 if (!isAlternateModeStage(levelIndex)) {
                                    var27 = GameLib.abs(GameLib.randomInt()) % 4;
                                    var28 = 0;
                                 } else {
                                    var27 = GameLib.abs(GameLib.randomInt()) % 4;
                                    var28 = 4;
                                 }

                                 int var29;
                                 currentWrappedText = GameLib.getText(var29 = this.loadingTipTextIds[var28 + var27]).toUpperCase();
                                 currentWrappedText = fontSprites[0].wrapText(currentWrappedText, GameLib.getScreenWidth() - 40);
                                 fontSprites[0].measureText(currentWrappedText);
                                 loadingTipState = 1;
                              default:
                                 fontSprites[0].setPalette(4);
                                 fontSprites[0]
                                    .drawMultilineString(
                                       GameLib.graphics, currentWrappedText, GameLib.getScreenWidth() >> 1, (GameLib.getScreenHeight() >> 1) + 5 - 20, 3
                                    );
                           }
                        }

                        if (loadingScreenDirty || GameLib.justResumed) {
                           menuSprites.paintAFrame(GameLib.graphics, 13, 0, GameLib.getScreenWidth() >> 1, 192, 0, 0, 0);
                           loadingScreenDirty = false;
                        }

                        GameLib.setClip(21, 184, var23, 16);
                        menuSprites.paintAFrame(GameLib.graphics, 14, 0, GameLib.getScreenWidth() >> 1, 192, 0, 0, 0);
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
               new StringBuffer().append("State [").append(gameState).append("] is undefined.").toString();
               break;
            case 6:
               int var40 = var1;
               fontSprites[0].setLineSpacing(5);
               if (var40 == 0) {
                  if (restartMenuMusic == 1) {
                     playGameSound(0, 0, true);
                     restartMenuMusic = 0;
                  }

                  initializeMenuItems(0, mainMenuTextIds, 5);
                  if (!hasSavedLevel()) {
                     removeMenuItem(91, true);
                  }

                  if ((unlockedRewardBits & 1) == 0) {
                     removeMenuItem(152, true);
                  }

                  setSoftKeyLabels(-1, 39, false);
                  timeTrialMode = false;
                  menuTransitionDirection = 1;
                  menuTransitionElapsedMs = 0L;
                  screenDirty = true;
                  ensureTitleBackgroundLoaded();
                  showMenuScrollArrows = true;
               }

               if (var40 == 3) {
                  savedMenuSelectionIndices[0] = menuSelectionIndex;
                  showMenuScrollArrows = false;
               }

               if (var40 == 1) {
                  if (isDebugFlagSet(5)) {
                     levelIndex = 7;
                     highestUnlockedLevel = 7;
                     unlockedRewardBits = 127;
                  }

                  if (dialogResultPending) {
                     dialogResultPending = false;
                     menuTransitionElapsedMs = 0L;
                     menuTransitionDirection = 1;
                     if (dialogTextId == 64 && dialogSelection == 1) {
                        GameLib.requestExit();
                        break;
                     }

                     if (dialogTextId == 87 && dialogSelection == 1) {
                        resetProgress();
                        levelIndex = 0;
                        saveProgressRecord();
                        requestGameState(24);
                        break;
                     }
                  } else {
                     updateMenuSelection();
                     if (isKeyMaskActive(49184, false)) {
                        if ((menuTextIds[menuSelectionIndex] & 268435455) == 69) {
                           if (hasSavedLevel()) {
                              pendingMenuAction = 2;
                              prepareConfirmationDialog(87, 0, true);
                           } else {
                              pendingMenuAction = 4;
                              deferredGameState = 24;
                              levelIndex = 0;
                              highestUnlockedLevel = 0;
                           }
                        } else if ((menuTextIds[menuSelectionIndex] & 268435455) == 72) {
                           pendingMenuAction = 4;
                           deferredGameState = 7;
                           menuReturnState = 6;
                           savedMenuSelectionIndices[2] = 0;
                        } else if ((menuTextIds[menuSelectionIndex] & 268435455) == 73) {
                           pendingMenuAction = 4;
                           deferredGameState = 15;
                           menuReturnState = 6;
                        } else if ((menuTextIds[menuSelectionIndex] & 268435455) == 75) {
                           pendingMenuAction = 4;
                           deferredGameState = 14;
                        } else if ((menuTextIds[menuSelectionIndex] & 268435455) == 91) {
                           pendingMenuAction = 4;
                           deferredGameState = 10;
                        } else if ((menuTextIds[menuSelectionIndex] & 268435455) == 77) {
                           pendingMenuAction = 2;
                           prepareConfirmationDialog(64, 0, true);
                        } else if ((menuTextIds[menuSelectionIndex] & 268435455) == 152) {
                           pendingMenuAction = 4;
                           deferredGameState = 21;
                        }
                     }
                  }

                  updateMenuTransition(true);
               }

               if (var40 == 2) {
                  if (dialogResultPending && dialogTextId == 64 && dialogSelection == 1) {
                     GameLib.requestExit();
                  } else if (screenDirty || GameLib.justResumed) {
                     drawMenuBackground();
                     if (!dialogVisible) {
                        menuSprites.paintAFrame(GameLib.graphics, 0, 0, GameLib.getScreenWidth() >> 1, 0, 0, 0, 0);
                        fontSprites[0].setPalette(0);
                        Sprite var109 = fontSprites[0];
                        var109.drawString(GameLib.graphics, GameLib.getText(68).toUpperCase(), GameLib.getScreenWidth() >> 1, 8, 3);
                        drawMenuItems(GameLib.graphics, 114);
                        menuSprites.paintAFrame(GameLib.graphics, 1, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight(), 0, 0, 0);
                        GameLib.setClip(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
                     }

                     screenDirty = false;
                  }
               }
               break;
            case 7:
               int var43 = var1;
               if (var43 == 0) {
                  settingsSelectionIndex = 0;
                  setSoftKeyLabels(41, 39, false);
                  screenDirty = true;
               }

               if (var43 == 3) {
                  saveProgressRecord();
               }

               if (var43 == 1) {
                  byte var45 = 1;
                  if (menuReturnState == 11 || !hasSavedLevel()) {
                     var45 = 0;
                  }

                  if (dialogResultPending) {
                     dialogResultPending = false;
                     menuTransitionElapsedMs = 0L;
                     menuTransitionDirection = 1;
                     if (dialogTextId == 87 && dialogSelection == 1) {
                        resetProgress();
                        saveProgressRecord();
                        savedMenuSelectionIndices[0] = 1;
                        String var47 = GameLib.getText(88).toUpperCase();
                        dialogKind = 0;
                        dialogTextId = -1;
                        dialogRawText = var47;
                        currentWrappedText = fontSprites[0].wrapText(dialogRawText, 156);
                        fontSprites[0].measureText(currentWrappedText);
                        dialogTextHeight = Sprite.getTextHeight();
                        screenDirty = true;
                        dialogVisible = true;
                     }
                  } else {
                     if (isKeyMaskActive(1028, false)) {
                        if (--settingsSelectionIndex < 0) {
                           settingsSelectionIndex = var45;
                        }

                        screenDirty = true;
                     }

                     if (isKeyMaskActive(2304, false)) {
                        if (++settingsSelectionIndex > var45) {
                           settingsSelectionIndex = 0;
                        }

                        screenDirty = true;
                     }

                     if (isKeyMaskActive(65536, false)) {
                        pendingMenuAction = 4;
                        if ((deferredGameState = menuReturnState) == 6 && !isPrimarySoundPlaying(0)) {
                           playGameSound(0, 0, true);
                        }
                     }

                     switch (settingsSelectionIndex) {
                        case 0:
                           if (isKeyMaskActive(8256, false) || isKeyMaskActive(4112, false) || isKeyMaskActive(49184, false)) {
                              soundEnabled = !soundEnabled;
                              screenDirty = true;
                              if (soundEnabled) {
                                 playGameSound(1, 1, false);
                                 restartMenuMusic = 1;
                              } else {
                                 stopGameSounds();
                                 restartMenuMusic = 0;
                              }
                           }
                           break;
                        case 1:
                           if (isKeyMaskActive(49184, false)) {
                              pendingMenuAction = 2;
                              prepareConfirmationDialog(87, 0, true);
                              screenDirty = true;
                           }
                     }

                     updateMenuTransition(true);
                  }
               }

               if (var43 == 2 && (screenDirty || GameLib.justResumed)) {
                  drawMenuBackground();
                  if (!dialogVisible) {
                     drawSettingsMenu();
                     GameLib.setClip(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
                  }

                  screenDirty = false;
               }
               break;
            case 10:
               int var72 = var1;
               if (var72 == 0) {
                  setSoftKeyLabels(41, 39, false);
                  menuTransitionDirection = 1;
                  menuTransitionElapsedMs = 0L;
                  selectedStageGroup = getStageGroupForLevel(levelIndex);
                  savedMenuSelectionIndices[8] = getLevelRowInSelectedGroup(levelIndex);
                  maxSelectableStageGroup = getStageGroupForLevel(highestUnlockedLevel);
                  initializeStageSelectionMenu();
                  screenDirty = true;
               }

               if (var72 == 1) {
                  this.updateStageSelectionMenu();
                  if (isKeyMaskActive(49184, false) && hasEnabledMenuItems) {
                     levelIndex = getLevelIndexForGroupRow(menuSelectionIndex);
                     pendingMenuAction = 4;
                     deferredGameState = 24;
                  }

                  if (isKeyMaskActive(65536, false)) {
                     requestGameState(6);
                  }

                  updateMenuTransition(true);
               }

               if (var72 == 2 && (screenDirty || GameLib.justResumed)) {
                  drawMenuBackground();
                  drawStageSelectionMenu();
                  GameLib.setClip(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
                  screenDirty = false;
               }
               break;
            case 11:
               int var48 = var1;
               if (var48 == 0) {
                  initializeMenuItems(5, pauseMenuTextIds, 5);
                  if (soundEnabled) {
                     menuTextIds[2] = 224;
                  }

                  setSoftKeyLabels(41, 39, false);
                  stopGameSounds();
                  menuTransitionDirection = 1;
                  menuTransitionElapsedMs = 0L;
                  screenDirty = true;
                  showMenuScrollArrows = true;
               }

               if (var48 == 3) {
                  if (pendingGameState == 13 || pendingGameState == 4) {
                     menuSelectionIndex = 0;
                     hasAutoPaused = false;
                     showMenuScrollArrows = false;
                  }

                  savedMenuSelectionIndices[5] = menuSelectionIndex;
               }

               if (var48 == 1) {
                  if (dialogResultPending) {
                     dialogResultPending = false;
                     menuTransitionElapsedMs = 0L;
                     menuTransitionDirection = 1;
                     if (dialogTextId == 94 && dialogSelection == 1) {
                        requestedLoadKind = 2;
                        deferredGameState = 6;
                        restartMenuMusic = 1;
                        requestGameState(4);
                        break;
                     }

                     if ((dialogTextId == 93 || dialogTextId == 95) && dialogSelection == 1) {
                        savedPlayerState = null;
                        levelElapsedMs = 0L;
                        restartLevelState(0);
                        requestGameState(13);
                        break;
                     }

                     if (dialogTextId == 64 && dialogSelection == 1) {
                        GameLib.requestExit();
                        break;
                     }
                  } else {
                     updateMenuSelection();
                     if (isKeyMaskActive(49184, false)) {
                        if ((menuTextIds[menuSelectionIndex] & 268435455) == 92) {
                           clearKeyMask(-1);
                           hudBackgroundDirty = true;
                           hudValuesDirty = true;
                           requestGameState(13);
                           break;
                        }

                        if ((menuTextIds[menuSelectionIndex] & 268435455) == 93) {
                           pendingMenuAction = 2;
                           prepareConfirmationDialog(95, 0, true);
                        } else if ((menuTextIds[menuSelectionIndex] & 268435455) == 224 || (menuTextIds[menuSelectionIndex] & 268435455) == 223) {
                           screenDirty = true;
                           if (soundEnabled = !soundEnabled) {
                              menuTextIds[2] = 224;
                              playGameSound(1, 1, false);
                           } else {
                              stopGameSounds();
                              menuTextIds[2] = 223;
                           }
                        } else if ((menuTextIds[menuSelectionIndex] & 268435455) == 73) {
                           pendingMenuAction = 4;
                           deferredGameState = 15;
                           menuReturnState = 11;
                        } else if ((menuTextIds[menuSelectionIndex] & 268435455) == 68) {
                           pendingMenuAction = 2;
                           prepareConfirmationDialog(94, 0, true);
                        } else if ((menuTextIds[menuSelectionIndex] & 268435455) == 77) {
                           pendingMenuAction = 2;
                           prepareConfirmationDialog(64, 0, true);
                        }
                     } else if (isKeyMaskActive(65536, false)) {
                        hudBackgroundDirty = true;
                        hudValuesDirty = true;
                        requestGameState(13);
                        break;
                     }

                     updateMenuTransition(true);
                  }
               }

               if (var48 == 2) {
                  if (dialogResultPending) {
                     if (dialogTextId == 64 && dialogSelection == 1) {
                        GameLib.requestExit();
                        break;
                     }

                     if (dialogTextId == 95 && dialogSelection == 1) {
                        break;
                     }
                  }

                  if (screenDirty || GameLib.justResumed || pauseMenuDirty) {
                     if (screenDirty) {
                        drawLevelAndHud();
                     }

                     setSoftKeyLabels(41, 39, false);
                     if (!dialogVisible) {
                        GameLib.graphics.setColor(11857407);
                        GameLib.fillRect(20, 25, GameLib.getScreenWidth() - 40, GameLib.getScreenHeight() - 51);
                        GameLib.graphics.setColor(0);
                        GameLib.fillRect(0, 0, GameLib.getScreenWidth(), 16);
                        GameLib.fillRect(0, GameLib.getScreenHeight() - 16, GameLib.getScreenWidth(), 16);
                        menuSprites.paintAFrame(GameLib.graphics, 0, 0, GameLib.getScreenWidth() >> 1, 0, 0, 0, 0);
                        fontSprites[0].setPalette(0);
                        Sprite var108 = fontSprites[0];
                        var108.drawString(GameLib.graphics, GameLib.getText(89).toUpperCase(), GameLib.getScreenWidth() >> 1, 8, 3);
                        drawMenuItems(GameLib.graphics, 114);
                        GameLib.setClip(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
                     } else {
                        GameLib.graphics.setColor(0);
                        GameLib.fillRect(0, 0, GameLib.getScreenWidth(), 16);
                     }

                     screenDirty = false;
                     pauseMenuDirty = false;
                  }
               }
               break;
            case 13:
               int var30 = var1;

               try {
                  if (var30 == 0) {
                     resultsDismissedState = 0;
                     setSoftKeyLabels(-2, -1, false);
                     stopPrimarySound(0);
                     releasePrimarySound(0);
                     requestedLoadKind = 5;
                  }

                  if (var30 == 1) {
                     if (frameCounter % 2 == 0) {
                        ensureLevelMusic();
                     }

                     if (taskRunning) {
                        stepLevelTask();
                     }

                     switch (cameraMode) {
                        case 0:
                           updateFollowCamera(false);
                           break;
                        case 1:
                           cameraX = taskCameraXFixed8 >> 8;
                           cameraY = cameraY + getSmoothedCameraDelta((taskCameraYFixed8 >> 8) - cameraY);
                     }

                     if (!isAlternateModeStage(levelIndex) && !hasStageFlag512(levelIndex)) {
                        cameraX = clampInt(cameraX, cameraMinX, cameraMaxX);
                     }

                     cameraY = clampInt(cameraY, cameraMinY, cameraMaxY);
                     Entity.setLayerScroll(0, cameraX, cameraY);
                     Entity.setLayerScroll(1, cameraX, cameraY);
                     updateRect[0] = cameraX << 8;
                     updateRect[1] = cameraY << 8;
                     updateRect[2] = cameraX + viewWidth << 8;
                     updateRect[3] = cameraY + viewHeight << 8;
                     nearRect[0] = cameraX - viewWidth * 70 / 100 << 8;
                     nearRect[1] = cameraY - viewWidth * 70 / 100 << 8;
                     nearRect[2] = cameraX + viewWidth + viewWidth * 70 / 100 << 8;
                     nearRect[3] = cameraY + viewHeight + viewWidth * 70 / 100 << 8;
                     updateActorListsAndActors();
                     int var33;
                     if ((var33 = GameLib.frameCount % actorScanFrameInterval) == 0) {
                        cullDistantActors();
                     }

                     if (isKeyMaskActive(65536, false) || GameLib.justResumed && !hasAutoPaused) {
                        hasAutoPaused = true;
                        clearKeyMask(-1);
                        requestGameState(11);
                     }
                  }

                  if (var30 == 2) {
                     drawLevelAndHud();
                     System.currentTimeMillis();
                  }
               } catch (Exception var94) {
                  var94.printStackTrace();
               }
               break;
            case 14:
               this.runCreditsPhase(var1);
               break;
            case 15:
               int var51;
               if ((var51 = var1) == 0) {
                  helpPageIndex = 0;
                  helpSectionIndex = 0;
                  setSoftKeyLabels(41, 43, false);
                  screenDirty = true;
               }

               if (var51 == 1) {
                  if (isKeyMaskActive(65536, false)) {
                     requestGameState(menuReturnState);
                  }

                  if (isKeyMaskActive(4112, false)) {
                     if (--helpPageIndex < 0) {
                        helpPageIndex = 3;
                     }

                     screenDirty = true;
                  }

                  if (isKeyMaskActive(8256, false) || isKeyMaskActive(49184, false)) {
                     if (++helpPageIndex > 3) {
                        helpPageIndex = 0;
                     }

                     screenDirty = true;
                  }

                  helpSectionIndex = 0;
                  if (helpPageIndex > 1) {
                     helpSectionIndex = 1;
                  }
               }

               if (var51 == 2 && (screenDirty || GameLib.justResumed)) {
                  drawMenuBackground();
                  menuSprites.paintAFrame(GameLib.graphics, 0, 0, GameLib.getScreenWidth() >> 1, 0, 0, 0, 0);
                  fontSprites[0].setPalette(0);
                  Sprite var107 = fontSprites[0];
                  var107.drawString(GameLib.graphics, GameLib.getText(73).toUpperCase(), GameLib.getScreenWidth() >> 1, 8, 3);
                  fontSprites[0].setPalette(4);
                  int var53;
                  fontSprites[0]
                     .drawString(GameLib.graphics, GameLib.getText(var53 = 183 + helpSectionIndex).toUpperCase(), GameLib.getScreenWidth() >> 1, 24, 3);
                  fontSprites[0].setPalette(0);
                  int var54;
                  fontSprites[0]
                     .drawMultilineString(GameLib.graphics, GameLib.getText(var54 = 185 + helpPageIndex).toUpperCase(), GameLib.getScreenWidth() >> 1, 54, 17);
                  String var55 = "( " + (helpPageIndex + 1) + " / " + 4 + " )";
                  fontSprites[0].setPalette(4);
                  fontSprites[0].drawString(GameLib.graphics, var55, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() - 20, 17);
               }
               break;
            case 18:
               int var56 = var1;
               if (var56 == 0) {
                  setSoftKeyLabels(-1, 43, false);
                  menuTransitionDirection = 1;
                  menuTransitionElapsedMs = 0L;
                  if (levelElapsedMs >= slowerTimeScoreThresholdMs) {
                     elapsedTimeScore = 5000;
                  } else if (levelElapsedMs < fasterTimeScoreThresholdMs) {
                     elapsedTimeScore = 10000;
                  } else {
                     elapsedTimeScore = (int)(
                        5000L + (levelElapsedMs - fasterTimeScoreThresholdMs) / ((slowerTimeScoreThresholdMs - fasterTimeScoreThresholdMs) / 10L) * 500L
                     );
                  }

                  if (Actor.player.params[13] > 120) {
                     collectedItemScore = 5000;
                  } else if (Actor.player.params[13] > 100 && Actor.player.params[13] <= 120) {
                     collectedItemScore = 4500;
                  } else if (Actor.player.params[13] > 90 && Actor.player.params[13] <= 100) {
                     collectedItemScore = 4000;
                  } else {
                     collectedItemScore = 4000 - ((90 - Actor.player.params[13]) / 10 + 1) * 500;
                  }

                  if (collectedItemScore < 0) {
                     collectedItemScore = 0;
                  }

                  if ((actorInteractionScore = scoreCounter300 * 300 + scoreCounter200 * 200) > 10000) {
                     actorInteractionScore = 10000;
                  }

                  if ((totalStageScore = elapsedTimeScore + actorInteractionScore + collectedItemScore) >= 17000) {
                     stageRankIndex = 4;
                  } else if (totalStageScore >= 10000 && totalStageScore < 17000) {
                     stageRankIndex = 3;
                  } else if (totalStageScore >= 5000 && totalStageScore < 10000) {
                     stageRankIndex = 2;
                  } else {
                     stageRankIndex = 1;
                  }

                  boolean var58 = false;
                  if (stageRankIndex > bestLevelRanks[levelIndex]) {
                     bestLevelRanks[levelIndex] = stageRankIndex;
                     var58 = true;
                  }

                  if (var58) {
                     saveProgressRecord();
                  }

                  screenDirty = true;
                  playGameSound(0, 2, false);
               }

               if (var56 == 1) {
                  if (isKeyMaskActive(32768, false)) {
                     this.advanceStageRoute();
                     releaseLevelResources();
                     resultsDismissedState = 1;
                  } else if (isKeyMaskActive(65536, false) && rightSoftKeyTextId != -1) {
                     requestedLoadKind = 2;
                     deferredGameState = 6;
                     requestGameState(4);
                     restartMenuMusic = 1;
                     if (!timeTrialMode && levelIndex == highestUnlockedLevel && highestUnlockedLevel < 7) {
                        highestUnlockedLevel++;
                        saveProgressRecord();
                     }
                  }

                  updateMenuTransition(true);
               }

               if (var56 == 2 && (screenDirty || GameLib.justResumed)) {
                  drawLevelAndHud();
                  int var59 = (int)(GameLib.getScreenWidth() * menuTransitionElapsedMs / 300L);
                  GameLib.setClip(GameLib.getScreenWidth() - var59 >> 1, 0, var59, GameLib.getScreenHeight());
                  if (resultsDismissedState != 1) {
                     GameLib.graphics.setColor(0);
                     GameLib.fillRect(0, 0, GameLib.getScreenWidth(), 16);
                     GameLib.fillRect(0, GameLib.getScreenHeight() - 16, GameLib.getScreenWidth(), 16);
                     setRgbColor(11857407);
                     fillClippedRect(0, 62, 176, 96);
                     menuSprites.paintAFrame(GameLib.graphics, 2, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
                     menuSprites.paintAFrame(GameLib.graphics, 3, 0, GameLib.getScreenWidth() >> 1, (GameLib.getScreenHeight() >> 1) - 20, 0, 0, 0);
                     Sprite var102 = fontSprites[0];
                     var102.drawMultilineString(GameLib.graphics, GameLib.getText(155).toUpperCase(), GameLib.getScreenWidth() >> 1, 64, 3);
                     var102 = fontSprites[0];
                     var102.drawString(GameLib.graphics, GameLib.getText(156).toUpperCase(), 10, 90, 4);
                     var102 = fontSprites[0];
                     var102.drawString(GameLib.graphics, GameLib.getText(157).toUpperCase(), 10, 106, 4);
                     var102 = fontSprites[0];
                     var102.drawString(GameLib.graphics, GameLib.getText(158).toUpperCase(), 10, 122, 4);
                     var102 = fontSprites[0];
                     var102.drawString(GameLib.graphics, GameLib.getText(159).toUpperCase(), 10, 138, 4);
                     fontSprites[0].drawString(GameLib.graphics, "" + elapsedTimeScore, (GameLib.getScreenWidth() >> 1) + 20, 90, 4);
                     fontSprites[0].drawString(GameLib.graphics, "" + actorInteractionScore, (GameLib.getScreenWidth() >> 1) + 20, 106, 4);
                     fontSprites[0].drawString(GameLib.graphics, "" + collectedItemScore, (GameLib.getScreenWidth() >> 1) + 20, 122, 4);
                     fontSprites[0].drawString(GameLib.graphics, "" + totalStageScore, (GameLib.getScreenWidth() >> 1) + 20, 138, 4);
                     fontSprites[0].setPalette(4);
                     fontSprites[0].drawString(GameLib.graphics, "" + rankLabels[4 - stageRankIndex], (GameLib.getScreenWidth() >> 1) + 20 + 50, 138, 4);
                  }

                  GameLib.setColor(0);
                  GameLib.fillRect(0, GameLib.getScreenHeight() - 20, GameLib.getScreenWidth(), 20);
                  screenDirty = false;
               }
               break;
            case 19:
               int var65 = var1;
               if (var65 == 0) {
                  setSoftKeyLabels(-1, 39, false);
                  menuTransitionDirection = 1;
                  menuTransitionElapsedMs = 0L;
                  screenDirty = true;
                  pendingMenuAction = 2;
                  StringBuffer var99 = new StringBuffer();
                  var99 = var99.append(GameLib.getText(160).toUpperCase()).append("       ");
                  String var101 = var99.append(GameLib.getText(93).toUpperCase()).append("? ").toString();
                  String var71 = var101;
                  dialogKind = 1;
                  dialogAllowsCancel = false;
                  dialogTextId = -1;
                  dialogRawText = var71;
                  dialogSelection = 0;
                  currentWrappedText = fontSprites[0].wrapText(dialogRawText, 156);
                  fontSprites[0].measureText(currentWrappedText);
                  dialogTextHeight = Sprite.getTextHeight();
                  screenDirty = true;
               }

               if (var65 == 1) {
                  if (dialogResultPending) {
                     dialogResultPending = false;
                     menuTransitionElapsedMs = 0L;
                     menuTransitionDirection = 1;
                     if (dialogSelection == 1) {
                        savedPlayerState = null;
                        levelElapsedMs = 0L;
                        restartLevelState(0);
                        requestGameState(13);
                        break;
                     }

                     if (dialogSelection == 0) {
                        requestedLoadKind = 2;
                        deferredGameState = 6;
                        requestGameState(4);
                        restartMenuMusic = 1;
                     }
                  }

                  updateMenuTransition(true);
               }

               if (var65 == 2 && (screenDirty || GameLib.justResumed)) {
                  drawLevelAndHud();
                  screenDirty = false;
               }
               break;
            case 21:
               this.runTimeTrialSelectionPhase(var1);
               break;
            case 22:
               runTimeTrialRecordPhase(var1);
               break;
            case 23:
               int var74 = var1;
               if (var74 == 0) {
                  initializeMenuItems(0, timeTrialResultMenuTextIds, 5);
                  setSoftKeyLabels(-1, 39, false);
                  ensureTitleBackgroundLoaded();
                  this.newTimeRankIndex = insertBestLevelTime(resultTimeMs);
                  if (this.newTimeRankIndex >= 0) {
                     saveProgressRecord();
                  }

                  menuTransitionDirection = 1;
                  menuTransitionElapsedMs = 0L;
                  screenDirty = true;
               }

               if (var74 == 1) {
                  if (dialogResultPending) {
                     dialogResultPending = false;
                     menuTransitionElapsedMs = 0L;
                     menuTransitionDirection = 1;
                     if (dialogTextId == 95 && dialogSelection == 1) {
                        deferredGameState = 13;
                        requestedLoadKind = 1;
                        requestGameState(4);
                        requestGameState(4);
                        break;
                     }

                     if (dialogTextId == 94 && dialogSelection == 1) {
                        requestGameState(6);
                        timeTrialMode = false;
                        break;
                     }
                  } else {
                     updateMenuSelection();
                     if (isKeyMaskActive(49184, false)) {
                        if ((menuTextIds[menuSelectionIndex] & 268435455) == 214) {
                           pendingMenuAction = 4;
                           deferredGameState = 21;
                        } else if ((menuTextIds[menuSelectionIndex] & 268435455) == 215) {
                           pendingMenuAction = 2;
                           prepareConfirmationDialog(95, 0, true);
                        } else if ((menuTextIds[menuSelectionIndex] & 268435455) == 216) {
                           pendingMenuAction = 2;
                           prepareConfirmationDialog(94, 0, true);
                        }
                     }
                  }

                  updateMenuTransition(true);
               }

               if (var74 == 2 && (screenDirty || GameLib.justResumed) && (!dialogResultPending || dialogTextId != 95 || dialogSelection != 1)) {
                  drawMenuBackground();
                  if (!dialogVisible) {
                     drawMenuBackground();
                     menuSprites.paintAFrame(GameLib.graphics, 0, 0, GameLib.getScreenWidth() >> 1, 0, 0, 0, 0);
                     short var76 = 204;
                     if (timeTrialFailed) {
                        var76 = 205;
                     }

                     fontSprites[0].drawString(GameLib.graphics, GameLib.getText(var76).toUpperCase(), GameLib.getScreenWidth() >> 1, 8, 3);
                     fontSprites[0].setPalette(1);
                     StringBuffer var97 = new StringBuffer();
                     String var79 = var97.append(GameLib.getText(206).toUpperCase()).append("    ").append(formatRecordTime(resultTimeMs)).toString();
                     fontSprites[0].drawString(GameLib.graphics, var79, GameLib.getScreenWidth() >> 1, 48, 3);
                     String var82;
                     if (!timeTrialFailed && this.newTimeRankIndex >= 0) {
                        var97 = new StringBuffer();
                        int var81;
                        var82 = var97.append(GameLib.getText(207).toUpperCase())
                           .append("    ")
                           .append(GameLib.getText(var81 = 209 + this.newTimeRankIndex).toUpperCase())
                           .toString();
                     } else {
                        var82 = GameLib.getText(222).toUpperCase();
                     }

                     fontSprites[0].drawString(GameLib.graphics, var82, GameLib.getScreenWidth() >> 1, 78, 3);
                     drawMenuItems(GameLib.graphics, 152);
                     GameLib.setClip(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
                  }

                  screenDirty = false;
               }
               break;
            case 24:
               int var84 = var1;
               if (var84 == 0) {
                  int var86;
                  currentWrappedText = GameLib.getText(var86 = 171 + levelIndex).toUpperCase();
                  currentWrappedText = fontSprites[0].wrapText(currentWrappedText, GameLib.getScreenWidth() - 10);
                  fontSprites[0].measureText(currentWrappedText);
                  currentTextHeight = Sprite.getTextHeight();
                  fontSprites[0].setLineSpacing(5);
                  setSoftKeyLabels(-1, -1, false);
                  screenStepOrScrollY = GameLib.getScreenHeight() - 28;
                  ensureTitleBackgroundLoaded();
                  screenDirty = true;
                  saveProgressRecord();
               }

               if (var84 == 1) {
                  byte var87 = 1;
                  if (isKeyMaskActive(16416, false)) {
                     pendingMenuAction = 1;
                     deferredGameState = 13;
                     requestedLoadKind = 1;
                  } else if (isKeyMaskActive(2304, true)) {
                     var87 = 2;
                  } else if (isKeyMaskActive(1028, true)) {
                     var87 = -1;
                  }

                  if (screenStepOrScrollY + currentTextHeight > 28) {
                     screenStepOrScrollY -= var87;
                  } else {
                     screenStepOrScrollY = GameLib.getScreenHeight() - 28;
                  }

                  if (currentTextHeight <= GameLib.getScreenHeight() - 56) {
                     screenStepOrScrollY = GameLib.getScreenHeight() >> 1;
                  }

                  updateMenuTransition(true);
               }

               if (var84 == 2) {
                  drawMenuBackground();
                  if ((System.currentTimeMillis() & 512L) != 0L) {
                     this.drawCenteredText(0, 0, GameLib.getText(63).toUpperCase(), GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() - 18, 3);
                  }

                  menuSprites.paintAFrame(GameLib.graphics, 0, 0, GameLib.getScreenWidth() >> 1, 0, 0, 0, 0);
                  int var89;
                  fontSprites[0]
                     .drawString(GameLib.graphics, GameLib.getText(var89 = levelTitleTextIds[levelIndex]).toUpperCase(), GameLib.getScreenWidth() >> 1, 8, 3);
                  GameLib.setClip(0, 28, GameLib.getScreenWidth(), GameLib.getScreenHeight() - 56);
                  fontSprites[0].setPalette(4);
                  int var10001 = GameLib.getScreenHeight() - 56;
                  fontSprites[0].drawString(GameLib.graphics, currentWrappedText, GameLib.getScreenWidth() >> 1, screenStepOrScrollY, 3);
                  GameLib.setClip(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
               }
               break;
            case 25:
               this.runRewardDisplayPhase(var1);
               break;
            case 26:
               int var90;
               if ((var90 = var1) == 0) {
                  setSoftKeyLabels(-1, 44, true);
                  creditsAdvanceRequested = false;
                  ensureTitleBackgroundLoaded();
               }

               if (var90 == 1 && creditsAdvanceRequested) {
                  requestGameState(14);
               }

               if (var90 == 2) {
                  GameLib.setClip(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
                  if (titleBackgroundSprite != null) {
                     titleBackgroundSprite.paintAFrame(GameLib.graphics, 1, 0, 88, 110, 0, 0, 0);
                  }

                  Sprite var10000 = fontSprites[0];
                  String var92 = var10000.wrapText(GameLib.getText(182).toUpperCase(), GameLib.getScreenWidth() - 40);
                  fontSprites[0].drawMultilineString(GameLib.graphics, var92, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 3);
                  if (isKeyMaskActive(32768, false)) {
                     creditsAdvanceRequested = true;
                  }
               }
         }

         updateDebugInputAndOverlay();
      } catch (Exception var96) {
      }
   }

   private static boolean tryFinishLoadTransition() {
      if (loadTransitionPending && loadComplete) {
         requestGameState(deferredGameState);
         loadTransitionPending = false;
         deferredGameState = -1;
         return true;
      } else {
         return false;
      }
   }

   private static Sprite loadSpriteFromPack(int var0, int var1, boolean var2, boolean var3) {
      return loadSpriteFromPack(null, var0, var1, var2, var3);
   }

   private static Sprite loadSpriteFromPackInto(Sprite var0, int var1, int var2, boolean var3, boolean var4) {
      return loadSpriteFromPack(var0, var1, var2, var3, var4);
   }

   private static Sprite loadSpriteFromPack(Sprite var0, int var1, int var2, boolean var3, boolean var4) {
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

   private static void setSoftKeyLabels(int var0, int var1, boolean var2) {
      leftSoftKeyTextId = var1;
      rightSoftKeyTextId = var0;
      aG = var2;
   }

   private static void drawSoftKeyLabels(Graphics var0) {
      if (levelDrawWarmupCounter > 0) {
         return;
      }
      if (fontSprites[0] != null) {
         fontSprites[0].setPalette(0);
         if (leftSoftKeyTextId != -1) {
            if (leftSoftKeyTextId == -2) {
               GameLib.setColor(16777215);
               GameLib.fillTriangle(0, GameLib.getScreenHeight() - 10 + 1, 10, GameLib.getScreenHeight() - 10 + 1, 5, GameLib.getScreenHeight() - 1);
            } else {
               if (menuSprites != null && (gameState != 6 || dialogVisible)) {
                  menuSprites.paintAFrame(var0, 4, 0, 0, GameLib.getScreenHeight(), 0, 0, 0);
               }

               fontSprites[0].drawString(var0, GameLib.getText(leftSoftKeyTextId).toUpperCase(), 4, GameLib.getScreenHeight() - 5, 36);
            }
         }

         if (rightSoftKeyTextId != -1 && rightSoftKeyTextId != -2) {
            if (menuSprites != null && (gameState != 6 || dialogVisible)) {
               menuSprites.paintAFrame(var0, 5, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight(), 0, 0, 0);
            }

            fontSprites[0].drawString(var0, GameLib.getText(rightSoftKeyTextId).toUpperCase(), GameLib.getScreenWidth() - 4, GameLib.getScreenHeight() - 5, 40);
         }
      }
   }

   private static void initializeMenuItems(int var0, int[] var1, int var2) {
      menuSourceTextIds = var1;
      menuItemCount = var1.length;

      for (int var3 = 0; var3 < menuItemCount; var3++) {
         menuTextIds[var3] = var1[var3];
      }

      restoreMenuSelection(var0, getMenuVisibleItemLimit());
   }

   /**
    * MATCHING AID (not original code): returns the constant 5. Gameloft's optimizer kept the
    * constant visible-item-limit parameter of restoreMenuSelection, but our ProGuard replay would
    * propagate and delete it; passing it through this getter keeps it, so the bytecode matches.
    * Behavior is unaffected and the optimizer removes the call.
    */
   private static int getMenuVisibleItemLimit() {
      return 5;
   }

   /** Restores a menu's saved selection and scrolls it into view. Inlined by the original's optimizer. */
   private static void restoreMenuSelection(int menuId, int visibleLimit) {
      menuFirstVisibleIndex = 0;
      menuVisibleItemLimit = visibleLimit;
      if ((menuSelectionIndex = menuId < 0 ? 0 : savedMenuSelectionIndices[menuId]) > menuItemCount) {
         menuSelectionIndex = 0;
      }

      if (menuSelectionIndex > menuVisibleItemLimit - 1) {
         menuFirstVisibleIndex = menuSelectionIndex - (menuVisibleItemLimit - 1);
      }
   }

   private static void removeMenuItem(int var0, boolean var1) {
       boolean var2 = false;
       for (int var3 = 0; var3 < menuItemCount; var3++) {
           if (menuTextIds[var3] == var0) {
               menuTextIds[var3] |= -2147483648;
               var2 = true;
           }
           if (var2) {
               menuTextIds[var3] = menuTextIds[var3 + 1];
           }
       }
       if (var2) {
           menuItemCount--;
           if (menuSelectionIndex > menuItemCount) {
               menuSelectionIndex = 0;
           }
           if (menuSelectionIndex > menuVisibleItemLimit - 1) {
               menuFirstVisibleIndex = menuSelectionIndex - (menuVisibleItemLimit - 1);
           }
       }
   }

   private static void updateMenuSelection() {
      hasEnabledMenuItems = false;

      for (int var0 = 0; var0 < menuItemCount; var0++) {
         if ((menuTextIds[var0] & -2147483648) != Integer.MIN_VALUE) {
            hasEnabledMenuItems = true;
            break;
         }
      }

      if (!hasEnabledMenuItems) {
          return;
      }
      if (isKeyMaskActive(1028, false)) {
            do {
               if (--menuSelectionIndex < menuFirstVisibleIndex) {
                  menuFirstVisibleIndex--;
               }

               if (menuSelectionIndex < 0) {
                  menuSelectionIndex = menuItemCount - 1;
                  menuFirstVisibleIndex = 0 > menuItemCount - menuVisibleItemLimit ? 0 : menuItemCount - menuVisibleItemLimit;
               }
            } while ((menuTextIds[menuSelectionIndex] & -2147483648) == Integer.MIN_VALUE);

            screenDirty = true;
            if (gameState == 11) {
               screenDirty = false;
               pauseMenuDirty = true;
            }
         }
      if (isKeyMaskActive(2304, false)) {
            do {
               if (++menuSelectionIndex > menuFirstVisibleIndex + menuVisibleItemLimit - 1) {
                  menuFirstVisibleIndex++;
               }

               if (menuSelectionIndex == menuItemCount) {
                  menuSelectionIndex = 0;
                  menuFirstVisibleIndex = 0;
               }
            } while ((menuTextIds[menuSelectionIndex] & -2147483648) == Integer.MIN_VALUE);

            screenDirty = true;
            if (gameState == 11) {
               screenDirty = false;
               pauseMenuDirty = true;
            }
         }
   }

   private static boolean updateMenuTransition(boolean var0) {
      if (pendingMenuAction != 0 && menuTransitionDirection == 0) {
         menuTransitionDirection = -1;
      }

      if (menuTransitionDirection > 0) {
         menuTransitionElapsedMs = menuTransitionElapsedMs + GameLib.frameDeltaMs;
         screenDirty = true;
         if (menuTransitionElapsedMs > 300L) {
            menuTransitionElapsedMs = 300L;
            menuTransitionDirection = 0;
            return true;
         }
      } else if (menuTransitionDirection < 0) {
         menuTransitionElapsedMs = menuTransitionElapsedMs - GameLib.frameDeltaMs;
         screenDirty = true;
         if (menuTransitionElapsedMs <= 0L) {
            menuTransitionElapsedMs = 0L;
            menuTransitionDirection = 0;
            if (pendingMenuAction == 4) {
               requestGameState(deferredGameState);
            } else if (pendingMenuAction == 1) {
               requestGameState(4);
            } else if (pendingMenuAction == 2) {
               dialogVisible = true;
               menuTransitionDirection = 1;
            } else if (pendingMenuAction == 3) {
               dialogVisible = false;
               menuTransitionDirection = 1;
            }

            pendingMenuAction = 0;
            return true;
         }
      }

      return false;
   }

   private static void drawMenuItems(Graphics var0, int var1) {
      if (showMenuScrollArrows) {
         hudSprites.paintAFrame(var0, 17, 0, GameLib.getScreenWidth() >> 1, 30, 0, 0, 0);
         hudSprites.paintAFrame(var0, 15, 0, GameLib.getScreenWidth() >> 1, 188, 0, 0, 0);
         if (isKeyMaskActive(2304, false)) {
            hudSprites.paintAFrame(var0, 16, 0, GameLib.getScreenWidth() >> 1, 188, 0, 0, 0);
         }

         if (isKeyMaskActive(1028, false)) {
            hudSprites.paintAFrame(var0, 18, 0, GameLib.getScreenWidth() >> 1, 30, 0, 0, 0);
         }
      }

      int var2 = var1 - ((menuItemCount < menuVisibleItemLimit ? menuItemCount : menuVisibleItemLimit) - 1) * 15;
      byte var3 = 0;

      for (int var4 = 0; var4 < (menuItemCount < menuVisibleItemLimit ? menuItemCount : menuVisibleItemLimit); var4++) {
         int var5;
         if ((var5 = (menuFirstVisibleIndex + var4) % menuItemCount) >= 0) {
            String var8 = menuSourceTextIds != null
               ? GameLib.getText(menuTextIds[var5] & 268435455).toUpperCase()
               : GameLib.getText(0).toUpperCase() + " " + (var5 + 1);
            fontSprites[0].measureText(var8.toUpperCase());
            byte var9 = 6;
            if (gameState == 10) {
               var9 = 9;
               var3 = 25;
            } else if (gameState == 21) {
               var9 = 19;
               var3 = 38;
            }

            byte var10 = 0;
            int var11;
            if ((menuTextIds[var5] & -2147483648) == Integer.MIN_VALUE) {
               var11 = var9 + 2;
               fontSprites[0].setPalette(2);
            } else if (var4 + menuFirstVisibleIndex == menuSelectionIndex) {
               if ((menuTextIds[var5] & 268435455) == 70) {
                  fontSprites[0].setPalette(6);
               } else {
                  fontSprites[0].setPalette(1);
               }

               var11 = var9;
               if (frameCounter % 2 == 1 && pendingMenuAction != 0) {
                  var10 = 1;
               }
            } else {
               if ((menuTextIds[var5] & 268435455) == 70) {
                  fontSprites[0].setPalette(6);
               } else {
                  fontSprites[0].setPalette(0);
               }

               var11 = var9 + 1;
            }

            menuSprites.paintAFrame(var0, var11, var10, GameLib.getScreenWidth() >> 1, var2 - 15, 0, 0, 0);
            fontSprites[0].drawString(var0, var8.toUpperCase(), (GameLib.getScreenWidth() >> 1) - var3, var2 - 5, 3);
            if (gameState == 10) {
               fontSprites[0].drawString(var0, GameLib.getText(159).toUpperCase(), (GameLib.getScreenWidth() >> 1) + 15, var2 - 5, 3);
               if (bestLevelRanks[getLevelIndexForGroupRow(var4)] != 0) {
                  if (var4 + menuFirstVisibleIndex != menuSelectionIndex) {
                     fontSprites[0].setPalette(4);
                  } else {
                     fontSprites[0].setPalette(0);
                  }

                  fontSprites[0]
                     .drawString(var0, rankLabels[4 - bestLevelRanks[getLevelIndexForGroupRow(var4)]], (GameLib.getScreenWidth() >> 1) + 40, var2 - 5, 3);
               }
            } else if (gameState == 21) {
               fontSprites[0]
                  .drawString(
                     var0,
                     formatRecordTime(bestLevelTimesMs[getLevelIndexForGroupRow(var4 + menuFirstVisibleIndex) * 5]),
                     (GameLib.getScreenWidth() >> 1) + 15,
                     var2 - 5,
                     3
                  );
            }
         }

         var2 += 30;
      }
   }

   private static void initializeStageSelectionMenu() {
      int var0 = highestUnlockedLevel;
      if (gameState == 21) {
         initializeMenuItems(9, stageGroupTextIds[selectedStageGroup], 5);
         var0 = highestTimeTrialLevel;
      } else {
         initializeMenuItems(8, stageGroupTextIds[selectedStageGroup], 5);
      }

      for (int var1 = 0; var1 < stageGroupTextIds[selectedStageGroup].length; var1++) {
         if (getLevelIndexForGroupRow(var1) > var0) {
            removeMenuItem(stageGroupTextIds[selectedStageGroup][var1], true);
         }
      }
   }

   private void updateStageSelectionMenu() {
      int var1 = maxSelectableStageGroup > 2 || maxSelectableStageGroup < 0 ? 2 : maxSelectableStageGroup;
      if (isKeyMaskActive(4112, false)) {
         if (--selectedStageGroup < 0) {
            selectedStageGroup = var1;
         }

         if (gameState == 21) {
            savedMenuSelectionIndices[9] = 0;
         } else {
            savedMenuSelectionIndices[8] = 0;
         }

         initializeStageSelectionMenu();
         screenDirty = true;
      }

      if (isKeyMaskActive(8256, false)) {
         if (++selectedStageGroup > var1) {
            selectedStageGroup = 0;
         }

         if (gameState == 21) {
            savedMenuSelectionIndices[9] = 0;
         } else {
            savedMenuSelectionIndices[8] = 0;
         }

         initializeStageSelectionMenu();
         screenDirty = true;
      }

      updateMenuSelection();
   }

   private static int getLevelIndexForGroupRow(int var0) {
      int var1 = 0;

      for (int var2 = 0; var2 < selectedStageGroup; var2++) {
         var1 += stageGroupTextIds[var2].length;
      }

      int var3;
      return var3 = var1 + var0;
   }

   private static void drawStageSelectionMenu() {
      int var0 = maxSelectableStageGroup > 2 || maxSelectableStageGroup < 0 ? 2 : maxSelectableStageGroup;
      setRgbColor(11857407);
      fillClippedRect(0, 58, GameLib.getScreenWidth(), 125);

      for (int var1 = 0; var1 <= var0; var1++) {
         if (var1 != selectedStageGroup) {
            drawStageGroupTab(var1 * 40, 38, var1);
         }
      }

      drawStageGroupTab(selectedStageGroup * 40, 36, selectedStageGroup);
      menuSprites.paintAFrame(GameLib.graphics, 2, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
      menuSprites.paintAFrame(GameLib.graphics, 3, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
      fontSprites[0].setPalette(0);
      int var2;
      fontSprites[0]
         .drawString(
            GameLib.graphics,
            GameLib.getText(var2 = 166 + selectedStageGroup).toUpperCase(),
            GameLib.getScreenWidth() >> 1,
            (GameLib.getScreenHeight() >> 1) - 46,
            3
         );
      drawMenuItems(GameLib.graphics, (GameLib.getScreenHeight() >> 1) - -20);
   }

   private static void drawStageGroupTab(int var0, int var1, int var2) {
      GameLib.graphics.setColor(stageTabColors[var2]);
      GameLib.graphics.fillRect(var0 + 1, var1 + 3, 43, 17);
      menuSprites.paintAFrame(GameLib.graphics, 12, 0, var0, var1, 0, 0, 0);
      StringBuffer var10000 = new StringBuffer();
      String var4 = var10000.append(GameLib.getText(161).toUpperCase()).append(var2 + 1).toString();
      fontSprites[0].setPalette(0);
      fontSprites[0].drawString(GameLib.graphics, var4, var0 + 7, var1 + 8, 0);
   }

   private static void prepareConfirmationDialog(int var0, int var1, boolean var2) {
      dialogKind = 1;
      dialogAllowsCancel = var2;
      dialogTextId = var0;
      dialogRawText = GameLib.getText(var0).toUpperCase();
      dialogSelection = var1;
      currentWrappedText = fontSprites[0].wrapText(dialogRawText, 156);
      fontSprites[0].measureText(currentWrappedText);
      dialogTextHeight = Sprite.getTextHeight();
      screenDirty = true;
   }

   private static void setRgbColor(int var0) {
      GameLib.graphics.setColor(var0 & 16777215);
   }

   private static void fillClippedRect(int var0, int var1, int var2, int var3) {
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

   // Note on one-line catch clauses (here, in playGameSound, drawLevelAndHud and
   // runRewardDisplayPhase): the
   // instructions are the same either way, but with the handler body on its own line javac puts a
   // line-number entry inside the handler, and the verify tool counts that entry as a jump
   // target, so it can't tell that the handler's "dup; astore" store is never read. On one line
   // the handler compares like the original's.
   private static void saveProgressRecord() {
      try {
         byte[] var0 = new byte[203];
         RecordStore var1 = RecordStore.openRecordStore("sn", true);
         int var2 = 0;
         var0[var2++] = (byte)(bu ? 1 : 0);
         var0[var2++] = (byte)(bv ? 1 : 0);
         var0[var2++] = (byte)(soundEnabled ? 1 : 0);
         var0[var2++] = (byte)an;
         var0[var2++] = (byte)am;
         var0[var2++] = 0;
         var0[var2++] = (byte)(ai ? 1 : 0);
         var0[var2++] = (byte)levelIndex;
         var0[var2++] = (byte)highestUnlockedLevel;
         var0[var2++] = (byte)unlockedRewardBits;

         for (int var3 = 0; var3 < 8; var3++) {
            var0[var2++] = (byte)bestLevelRanks[var3];
            var0[var2++] = toByte(bestLevelRanks[var3] >> 8 & 0xFF);
            var0[var2++] = toByte(bestLevelRanks[var3] >> 16 & 0xFF);
            var0[var2++] = toByte(bestLevelRanks[var3] >> 24);
         }

         for (int var4 = 0; var4 < 40; var4++) {
            var0[var2++] = (byte)bestLevelTimesMs[var4];
            var0[var2++] = toByte(bestLevelTimesMs[var4] >> 8 & 0xFF);
            var0[var2++] = toByte(bestLevelTimesMs[var4] >> 16 & 0xFF);
            var0[var2++] = toByte(bestLevelTimesMs[var4] >> 24);
         }

         var0[var2] = (byte)timeTrialLevelIndex;
         var1.setRecord(1, var0, 0, 203);
      } catch (Exception var6) { var6.printStackTrace(); } // one line: see the note above saveProgressRecord
   }

   /** Narrows a value to a byte. Inlined by the original's optimizer. */
   private static byte toByte(int value) {
      return (byte)value;
   }

   private static void loadProgressRecord() {
      try {
         byte[] var0 = new byte[203];
         RecordStore var1;
         if ((var1 = RecordStore.openRecordStore("sn", true)) != null && var1.getNumRecords() > 0) {
            var1.getRecord(1, var0, 0);
            int var2 = 0;
            bu = (var0[var2++] & 255) == 0 ? false : true;
            bv = (var0[var2++] & 255) == 0 ? false : true;
            soundEnabled = (var0[var2++] & 255) == 0 ? false : true;
            an = var0[var2++];
            am = var0[var2++];
            var2++;
            ai = (var0[var2++] & 255) == 0 ? false : true;
            levelIndex = var0[var2++];
            highestUnlockedLevel = var0[var2++] & 255;
            unlockedRewardBits = var0[var2++] & 255;

            for (int var3 = 0; var3 < 8; var3++) {
               bestLevelRanks[var3] = (var0[var2++] & 255) + ((var0[var2++] & 255) << 8) + ((var0[var2++] & 255) << 16) + ((var0[var2++] & 255) << 24);
            }

            for (int var4 = 0; var4 < 40; var4++) {
               bestLevelTimesMs[var4] = (var0[var2++] & 255) + ((var0[var2++] & 255) << 8) + ((var0[var2++] & 255) << 16) + ((var0[var2++] & 255) << 24);
            }

            timeTrialLevelIndex = var0[var2] & 255;
         } else {
            var1.addRecord(var0, 0, 203);
         }

         var1.closeRecordStore();
      } catch (Exception var6) {
         var6.printStackTrace();
      }
   }

   private static void resetProgress() {
      levelIndex = -1;
      highestUnlockedLevel = 0;
      timeTrialLevelIndex = -1;
      highestTimeTrialLevel = 0;
      selectedStageGroup = 0;
      ai = false;

      for (int var0 = 0; var0 < bestLevelRanks.length; var0++) {
         bestLevelRanks[var0] = 0;
      }

      for (int var1 = 0; var1 < bestLevelTimesMs.length; var1++) {
         bestLevelTimesMs[var1] = 0;
      }

      unlockedRewardBits = 0;
   }

   private static boolean hasSavedLevel() {
      if (levelIndex >= 0) {
          return true;
      } else {
          return false;
      }
   }

   private void drawCenteredText(int var1, int var2, String var3, int var4, int var5, int var6) {
      fontSprites[0].setPalette(0);
      fontSprites[0].drawString(GameLib.graphics, var3, var4, var5, 3);
   }

   // "hudValuesDirty == true" below: the original compares the flag with 1 (iconst_1; if_icmpne).
   private static void drawLevelAndHud() {
      if (levelDrawWarmupCounter == 0) {
         levelDrawWarmupCounter = 1;
      }

      if (levelDrawWarmupCounter++ < 3 && levelDrawWarmupCounter > 1) {
         return;
      }

      levelDrawWarmupCounter = -1;
      GameLib.setClip(0, viewOffsetY, viewWidth, viewHeight);

      try {
         boolean var0 = false;

         for (int var1 = 0; var1 < actorDrawCount; var1++) {
            Actor var2 = actorDrawList[var1];
            if (!var0 && var2.layer > -10) {
               Entity.drawLayer(GameLib.graphics, 0, 16, 0);
               Entity.drawLayer(GameLib.graphics, 0, 16, 1);
               var0 = true;
            }

            var2.drawActor();
         }

         if (!var0) {
            Entity.drawLayer(GameLib.graphics, 0, 16, 1);
         }

         if (isDebugFlagSet(1)) {
            drawCollisionOverlay(cameraX, cameraY);
         }
      } catch (Exception var45) { var45.printStackTrace(); } // one line: see the note above saveProgressRecord

      if (isDebugFlagSet(1)) {
         Actor.drawPathSegments(GameLib.graphics);
      }

      GameLib.setClip(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
      if (!taskDialogVisible && gameState == 13) {
         hudSprites.paintAFrame(GameLib.graphics, 14, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
         if (hudBackgroundDirty) {
            GameLib.setColor(0);
            GameLib.fillRect(0, 0, GameLib.getScreenWidth(), viewOffsetY);
            GameLib.fillRect(0, viewOffsetY + viewHeight, GameLib.getScreenWidth(), GameLib.getScreenHeight() - viewOffsetY - viewHeight);
            if (Actor.bossActor != null) {
               hudSprites.paintAFrame(GameLib.graphics, 5, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
            } else {
               hudSprites.paintAFrame(GameLib.graphics, 0, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
            }

            hudBackgroundDirty = false;
         }

         if (gameState == 13) {
            levelElapsedMs = levelElapsedMs + GameLib.frameDeltaMs;
         }

         if (levelElapsedMs > 599000L) {
            levelElapsedMs = 599000L;
         }

         levelTimerText = formatElapsedTime(levelElapsedMs);
         GameLib.setColor(5524879);
         GameLib.fillRect(70, 7, 45, 8);
         fontSprites[0].drawString(GameLib.graphics, levelTimerText, 70, 7, 0);
         if (lastHudParam14 != Actor.player.params[14] || hudValuesDirty == true) {
            GameLib.setColor(5524879);
            GameLib.fillRect(30, 5, 5, 8);
            fontSprites[0].drawString(GameLib.graphics, "" + Actor.player.params[14], 30, 5, 0);
            lastHudParam14 = Actor.player.params[14];
         }

         int var17 = Math.abs(Actor.player.velX >> 8);
         int var18 = Math.abs(Actor.player.velY >> 8);
         int var19 = var17 * var17 + var18 * var18;
         int var20;
         if (Actor.bossActor == null) {
            if ((var20 = var19 * 125 / 484) != lastSpeedMeterWidth || hudValuesDirty == true) {
               hudSprites.paintAFrame(GameLib.graphics, 10, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
               GameLib.graphics.setClip(38, 213, var20, 5);
               hudSprites.paintAFrame(GameLib.graphics, 1, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
               lastSpeedMeterWidth = var20;
            }
         } else if ((hudBarWidthScratch = var19 * 80 / 484) != lastSpeedMeterWidth || hudValuesDirty == true) {
            hudSprites.paintAFrame(GameLib.graphics, 13, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
            GameLib.graphics.setClip(38, 213, hudBarWidthScratch, 5);
            hudSprites.paintAFrame(GameLib.graphics, 8, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
            lastSpeedMeterWidth = hudBarWidthScratch;
         }

         if (Actor.player.params[13] >= 999) {
            Actor.player.params[13] = 999;
         }

         int[] var21;
         (var21 = new int[3])[0] = Actor.player.params[13] % 10;
         var21[1] = Actor.player.params[13] / 10 % 10;
         var21[2] = Actor.player.params[13] / 100;
         String var22 = "" + var21[2] + var21[1] + var21[0];
         if (!lastHudCounterText.equals(var22) || hudValuesDirty == true) {
            GameLib.graphics.setClip(17, GameLib.getScreenHeight() - 9, 25, 8);
            hudSprites.paintAFrame(GameLib.graphics, 11, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
            fontSprites[0].setPalette(0);
            fontSprites[0].drawString(GameLib.graphics, var22, 21, 212, 0);
            lastHudCounterText = var22;
         }

         if (Actor.bossActor != null) {
            hudBarWidthScratch = 37 * Actor.bossActor.params[1] / 8;
            if (levelIndex == 7 && hasStageFlag512(levelIndex)) {
               hudBarWidthScratch = 37 * Actor.bossActor.params[1] / 6;
            }

            if (hudBarWidthScratch != lastOtherActorMeterWidth || hudValuesDirty == true) {
               GameLib.graphics.setClip(90, 207, 45, 5);
               hudSprites.paintAFrame(GameLib.graphics, 5, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
               GameLib.graphics.setClip(90 + (37 - hudBarWidthScratch), 207, 47, 5);
               hudSprites.paintAFrame(GameLib.graphics, 6, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
               lastOtherActorMeterWidth = hudBarWidthScratch;
            }

            if ((hudBarWidthScratch = 37 * Actor.player.params[15] / 100) != lastPlayerNarrowMeterWidth || hudValuesDirty == true) {
               GameLib.graphics.setClip(42, 207, 45, 5);
               hudSprites.paintAFrame(GameLib.graphics, 5, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
               GameLib.graphics.setClip(42, 207, hudBarWidthScratch, 5);
               hudSprites.paintAFrame(GameLib.graphics, 7, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
               lastPlayerNarrowMeterWidth = hudBarWidthScratch;
               hudValuesDirty = false;
            }
         } else if ((hudBarWidthScratch = 122 * Actor.player.params[15] / 100) != lastPlayerMeterWidth || hudValuesDirty == true) {
            GameLib.graphics.setClip(42, GameLib.getScreenHeight() - 13, 125, 5);
            hudSprites.paintAFrame(GameLib.graphics, 12, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
            GameLib.graphics.setClip(42, GameLib.getScreenHeight() - 13, hudBarWidthScratch, 5);
            hudSprites.paintAFrame(GameLib.graphics, 2, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
            lastPlayerMeterWidth = hudBarWidthScratch;
            hudValuesDirty = false;
         }

         int var23 = 53 * Actor.player.params[20] / 20000;
         if (Actor.player.params[20] < 20000) {
            GameLib.graphics.setClip(0, 18, 55, 31);
            hudSprites.paintAFrame(GameLib.graphics, 3, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
            GameLib.graphics.setClip(0, 18, var23, 31);
            hudSprites.paintAFrame(GameLib.graphics, 4, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
         }
      }

      if (cameraShakeElapsedMs < cameraShakeDurationMs) {
         cameraShakeOffsetX = cameraShakeOffsetX == cameraShakeAmplitudeX ? -cameraShakeAmplitudeX : cameraShakeAmplitudeX;
         cameraShakeOffsetY = cameraShakeOffsetY == cameraShakeAmplitudeY ? -cameraShakeAmplitudeY : cameraShakeAmplitudeY;
         cameraShakeElapsedMs = cameraShakeElapsedMs + GameLib.frameDeltaMs;
      } else {
         cameraShakeDurationMs = 0;
         cameraShakeOffsetX = 0;
         cameraShakeOffsetY = 0;
      }

      if (screenOverlayState != 0) {
         drawScreenOverlay(GameLib.graphics, screenOverlayAmount);
      }

      switch (letterboxState) {
         case 0:
            break;
         case 1:
         case 4:
            setSoftKeyLabels(-1, 154, true);
            GameLib.graphics.setColor(0);
            GameLib.graphics.setClip(0, 0, viewWidth, GameLib.getScreenHeight());
            GameLib.graphics.fillRect(0, 0, viewWidth, letterboxTargetHeight << 1);
            GameLib.graphics.fillRect(0, GameLib.getScreenHeight() - letterboxTargetHeight, viewWidth, letterboxTargetHeight << 1);
            break;
         case 3:
         case 6:
            if (letterboxBarHeight < letterboxTargetHeight) {
               letterboxBarHeight++;
            } else {
               letterboxState = 1;
            }

            GameLib.graphics.setColor(0);
            GameLib.graphics.setClip(0, viewOffsetY, viewWidth, viewHeight);
            GameLib.graphics.fillRect(0, viewOffsetY, viewWidth, letterboxBarHeight);
            GameLib.graphics.fillRect(0, viewOffsetY + viewHeight - letterboxBarHeight, viewWidth, letterboxBarHeight);
            break;
         case 2:
         case 5:
            if (letterboxBarHeight > 0) {
               letterboxBarHeight--;
            } else {
               letterboxState = 0;
            }

            GameLib.graphics.setColor(0);
            GameLib.graphics.setClip(0, viewOffsetY, viewWidth, viewHeight);
            GameLib.graphics.fillRect(0, viewOffsetY, viewWidth, letterboxBarHeight);
            GameLib.graphics.fillRect(0, viewOffsetY + viewHeight - letterboxBarHeight, viewWidth, letterboxBarHeight);
      }

      if (taskDialogVisible) {
         if (taskRunning && taskDialogVisible && (taskDialogActorFrames >= 16 || dialogSpeakerSlot < 3) && !taskDialogActorLeaving) {
            if (taskDialogX > 0 && taskDialogY > 0 && taskDialogPage == 0) {
               taskDialogX = taskDialogX + taskDialogStepX;
               taskDialogY = taskDialogY + taskDialogStepY;
               taskDialogWidth += 18;
               taskDialogHeight += 4;
            } else {
               taskDialogX = 0;
               taskDialogY = 0;
               taskDialogWidth = 176;
               taskDialogHeight = 41;
            }
         } else if (taskDialogActor != null) {
            taskDialogActor.xFixed += taskDialogActor.velX;
            taskDialogActor.yFixed += taskDialogActor.velY;
            taskDialogActorFrames++;
            if (taskDialogActorLeaving) {
               taskDialogActor.setFacingFlipped(true);
            }

            taskDialogActor.setAnim(0, 6);
         }

         if (taskDialogActorFrames >= 16 && taskDialogActorLeaving) {
            if (taskDialogActor != null) {
               removeActorPermanently(taskDialogActor);
               taskDialogActor = null;
            }

            taskDialogWaiting = false;
            taskDialogVisible = false;
            taskWaitFrames = 0;
         } else if ((taskDialogActorFrames >= 16 || dialogSpeakerSlot < 3) && !taskDialogActorLeaving) {
            drawTaskDialogPanel(taskDialogX, taskDialogY + 3, taskDialogWidth, taskDialogHeight);
         }

         hudBackgroundDirty = true;
         hudValuesDirty = true;
         if (gameState != 13) {
            return;
         }

         hudSprites.paintAFrame(GameLib.graphics, 14, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
      }
   }

   /** Draws the task dialog panel with its current page and the blinking continue label. Inlined by the original's optimizer. */
   private static void drawTaskDialogPanel(int x, int y, int width, int height) {
      GameLib.setClip(x, y, width, height);
      drawRoundedPanel(GameLib.graphics, x, y, width, height, 255);
      drawRoundedPanel(GameLib.graphics, x + 1, y + 1, width - 3, height - 3, 0);
      drawRoundedPanel(GameLib.graphics, x + 2, y + 2, width - 5, height - 5, 16777215);
      if (taskDialogX == 0 && taskDialogY == 0) {
         int lineSpacing = fontSprites[0].getLineSpacing();
         fontSprites[0].setLineSpacing(lineSpacing + 2);
         fontSprites[0].setPalette(1);
         fontSprites[0].drawString(GameLib.graphics, taskDialogPages[taskDialogPage], x + 6, y + 8, 20);
         fontSprites[0].setLineSpacing(lineSpacing);
      }

      if (frameCounter % 4 > 1) {
         fontSprites[0].drawString(GameLib.graphics, taskDialogContinueLabel, x + width - 3, y + height - 3, 40);
      }

      GameLib.setClip(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
   }

   /** Draws the screen overlay at the given strength (0-100). Inlined by the original's optimizer. */
   private static void drawScreenOverlay(Graphics g, int amount) {
      fillViewOverlay(g, amount, 21);
   }

   /** Covers the level view with a color at the given strength (0-100). Inlined by the original's optimizer. */
   private static void fillViewOverlay(Graphics g, int amount, int color) {
      g.setClip(0, viewOffsetY, viewWidth, viewHeight);
      if (amount != 0) {
         if (amount == 100) {
            fillSolidRect(color, getViewLeft(), viewOffsetY, viewWidth, viewHeight);
         } else {
            fillTranslucentRect(color, amount, getViewLeft(), viewOffsetY, viewWidth, viewHeight);
         }
      }
   }

   /**
    * MATCHING AID (not original code): returns the constant 0, the level view's left edge.
    * Gameloft's optimizer kept this 0 as a stored parameter of the two fill helpers below, but our
    * ProGuard replay would propagate a literal 0 into them; going through this getter keeps the
    * original's shape. Behavior is unaffected and the optimizer removes the call.
    */
   private static int getViewLeft() {
      return 0;
   }

   /** Fills a rectangle with a solid color. Inlined by the original's optimizer. */
   private static void fillSolidRect(int color, int x, int y, int width, int height) {
      GameLib.graphics.setColor(color);
      GameLib.fillRect(x, y, width, height);
   }

   /** Fills a rectangle of the level view with a color at the given strength (0-100). Inlined by the original's optimizer. */
   private static void fillTranslucentRect(int color, int amount, int x, int y, int width, int height) {
      GameLib.graphics.setClip(0, viewOffsetY, viewWidth, viewHeight);
      setRgbColor(amount * 255 / 100 << 24 | color & 16777215);
      fillClippedRect(x, y, width, height);
   }

   /** Draws the collision tile codes over the visible part of the level (debug view). Inlined by the original's optimizer. */
   private static void drawCollisionOverlay(int camX, int camY) {
      int firstCol = camX / 16;
      int firstRow = (camY + viewOffsetY) / 16;
      int lastCol = (camX + viewWidth) / 16;
      int lastRow = (camY + viewHeight + viewOffsetY) / 16;
      int x = (firstCol << 4) - camX;

      for (int col = firstCol; col <= lastCol; col++) {
         int y = (firstRow << 4) - camY;

         for (int row = firstRow; row <= lastRow; row++) {
            drawCollisionTile(x, y);
            y += 16;
         }

         x += 16;
      }
   }

   /** Draws one collision tile's outline and code at a screen position (debug view). Inlined by the original's optimizer. */
   private static void drawCollisionTile(int x, int y) {
      int code = getCollisionTileCode((x + cameraX) / 16, (y + cameraY) / 16);
      GameLib.graphics.setColor(1613039);
      GameLib.graphics.drawRect(x, y, 16, 16);
      GameLib.graphics.drawString("" + code, x + 8, y + 8, 0);
   }

   private static void drawSettingsMenu() {
      menuSprites.paintAFrame(GameLib.graphics, 0, 0, GameLib.getScreenWidth() >> 1, 0, 0, 0, 0);
      fontSprites[0].setPalette(0);
      fontSprites[0].drawString(GameLib.graphics, GameLib.getText(72).toUpperCase(), GameLib.getScreenWidth() >> 1, 8, 3);
      fontSprites[0].setPalette(4);
      fontSprites[0].drawString(GameLib.graphics, GameLib.getText(52).toUpperCase(), GameLib.getScreenWidth() >> 1, Constants.soundOptionLabelYPositions[0], 3);

      for (int var2 = 0; var2 <= 1; var2++) {
         String var3 = null;
         if (var2 == 0) {
            if (!soundEnabled) {
               StringBuffer var10 = new StringBuffer();
               StringBuffer var11 = var10.append(GameLib.getText(52).toUpperCase()).append("  < ");
               var3 = var11.append(GameLib.getText(60).toUpperCase()).append(" >").toString();
            } else {
               StringBuffer var12 = new StringBuffer();
               StringBuffer var13 = var12.append(GameLib.getText(52).toUpperCase()).append("  < ");
               var3 = var13.append(GameLib.getText(59).toUpperCase()).append(" >").toString();
            }
         } else if (var2 == 1) {
            var3 = GameLib.getText(85).toUpperCase();
            if (menuReturnState == 11 || !hasSavedLevel()) {
               if (!hasSavedLevel()) {
                  settingsSelectionIndex = 0;
               }

               return;
            }
         }

         fontSprites[0].setPalette(0);
         if (var2 == settingsSelectionIndex) {
            fontSprites[0].setPalette(1);
         }

         fontSprites[0].drawString(GameLib.graphics, var3, GameLib.getScreenWidth() >> 1, Constants.settingsOptionYPositions[var2], 3);
      }
   }

   public static void m(int var0) {
   }

   private static String[] splitTextLines(String var0) {
      String[] var1 = new String[200];
      String var2 = "\n";
      var0.length();
      String var3 = var0;
      int var4 = 0;

      for (int var5 = 0; var5 < 200; var5++) {
         int var6;
         if ((var6 = var3.indexOf(var2)) != -1) {
            String var7 = var3.substring(0, var6);
            var3 = var3.substring(var6 + 1);
            var1[var4++] = var7;
         } else {
            var1[var4++] = var3;
            break;
         }
      }

      String[] var8 = new String[var4];

      for (int var9 = 0; var9 < var4; var9++) {
         var8[var9] = var1[var9];
      }

      return var8;
   }

   /** Returns a text in upper case. Inlined by the original's optimizer. */
   private static String getUpperCaseText(int textId) {
      return GameLib.getText(textId).toUpperCase();
   }

   /** Fills a text's single "%s0" placeholder. Inlined by the original's optimizer. */
   private static String formatText(String pattern, String arg) {
      return formatText(pattern, new String[]{arg});
   }

   /** Replaces each "%sN" in a pattern with args[N]. Inlined by the original's optimizer. */
   private static String formatText(String pattern, String[] args) {
      String result = "";
      if (pattern.indexOf(37) < 0) {
         return pattern;
      }

      int start = 0;
      int pos = 0;

      do {
         if ((pos = pattern.indexOf(37, pos)) < 0 || pos == pattern.length() - 1) {
            result = result + pattern.substring(start);
            pos = -1;
         } else {
            if (pattern.charAt(pos + 1) != 's') {
               new StringBuffer().append("Invalid string format pattern '").append(pattern).append("'").toString();
            }

            int digit;
            if ((digit = pattern.charAt(pos + 2) - '0') >= 0 && digit <= 9) {
               result = result + pattern.substring(start, pos);
               result = result + args[digit];
               pos = start = pos + 3;
            } else {
               pos++;
            }
         }
      } while (pos >= 0);

      return result;
   }

   private void runCreditsPhase(int var1) {
      if (var1 == 0) {
         creditsTextLines = splitTextLines(
            currentWrappedText = formatText(currentWrappedText = getUpperCaseText(136), GameLib.midlet.getAppProperty("MIDlet-Version"))
         );
         creditsAdvanceRequested = false;
         if (creditsAdvanceRequested) {
            setSoftKeyLabels(-1, 43, false);
         } else {
            setSoftKeyLabels(41, -1, false);
         }

         fontSprites[0].measureText(currentWrappedText);
         currentTextHeight = Sprite.getTextHeight();
         fontSprites[0].setLineSpacing(5);
         screenStepOrScrollY = GameLib.getScreenHeight() - 28;
         screenDirty = true;
         this.showAlternateAboutText = false;
      }

      if (var1 == 1) {
         int var13 = 0; // never read: the original stores this 0 too
         byte var14 = 2;
         if (isKeyMaskActive(65536, false) && !creditsAdvanceRequested) {
            pendingMenuAction = 4;
            deferredGameState = 6;
            if (!isPrimarySoundPlaying(0)) {
               playGameSound(0, 0, true);
            }

            requestGameState(6);
            creditsTextLines = null;
         } else if (isKeyMaskActive(2304, true)) {
            var14 = 4;
         } else if (isKeyMaskActive(1028, true)) {
            var14 = -2;
         } else if (creditsAdvanceRequested && isKeyMaskActive(32768, false)) {
            this.showAlternateAboutText = true;
         }

         if (screenStepOrScrollY + currentTextHeight + 400 > 28) {
            screenStepOrScrollY -= var14;
         } else {
            screenStepOrScrollY = GameLib.getScreenHeight() - 28;
         }

         updateMenuTransition(true);
      }

      if (var1 == 2) {
         if (screenDirty || GameLib.justResumed) {
            GameLib.setClip(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
            GameLib.setColor(0);
            GameLib.fillRect(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
         }

         if (this.showAlternateAboutText) {
            GameLib.setClip(0, 28, GameLib.getScreenWidth(), GameLib.getScreenHeight() - 56);
            GameLib.fillRect(0, 28, GameLib.getScreenWidth(), GameLib.getScreenHeight() - 56);
            currentWrappedText = getUpperCaseText(225);
            currentWrappedText = fontSprites[0].wrapText(currentWrappedText, GameLib.getScreenWidth() - 40);
            fontSprites[0].measureText(currentWrappedText);
            currentTextHeight = Sprite.getTextHeight();
            fontSprites[0].setPalette(0);
            fontSprites[0]
               .drawMultilineString(
                  GameLib.graphics, currentWrappedText, GameLib.getScreenWidth() >> 1, (GameLib.getScreenHeight() - currentTextHeight >> 1) - 5, 3
               );
            currentWrappedText = getUpperCaseText(226);
            currentWrappedText = fontSprites[0].wrapText(currentWrappedText, GameLib.getScreenWidth() - 40);
            fontSprites[0].measureText(currentWrappedText);
            currentTextHeight = Sprite.getTextHeight();
            fontSprites[0].setPalette(0);
            fontSprites[0]
               .drawMultilineString(
                  GameLib.graphics, currentWrappedText, GameLib.getScreenWidth() >> 1, (GameLib.getScreenHeight() + currentTextHeight >> 1) + 5, 3
               );
            GameLib.setClip(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
            return;
         }

         if (screenDirty || GameLib.justResumed) {
            fontSprites[0].drawString(GameLib.graphics, getUpperCaseText(75), GameLib.getScreenWidth() >> 1, 8, 3);
         }

         GameLib.setClip(0, 28, GameLib.getScreenWidth(), GameLib.getScreenHeight() - 56);
         GameLib.fillRect(0, 28, GameLib.getScreenWidth(), GameLib.getScreenHeight() - 56);
         int var18 = fontSprites[0].getLineSpacing();
         int var19 = fontSprites[0].getLineHeight();
         if (creditsTextLines != null) {
            for (int var20 = 0; var20 < creditsTextLines.length; var20++) {
               if (screenStepOrScrollY + var20 * (var19 + var18) <= GameLib.getScreenHeight() - 28 && screenStepOrScrollY + var20 * (var19 + var18) >= 28) {
                  fontSprites[0].setPalette(0);
                  fontSprites[0]
                     .drawString(GameLib.graphics, creditsTextLines[var20], GameLib.getScreenWidth() >> 1, screenStepOrScrollY + var20 * (var19 + var18), 17);
               }
            }
         }

         GameLib.setClip(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
         screenDirty = false;
      }
   }

   private void advanceStageRoute() {
      if (nextStageRoute != 2
         && levelRewardAnimationIds[levelIndex][0] > 0
         && (unlockedRewardBits >> (levelRewardAnimationIds[levelIndex][0] - 17 >> 1) & 1) == 0) {
         nextStageRoute = 2;
         dispatchStageRoute();
         return;
      } else if (levelIndex >= levelTitleTextIds.length - 1) {
         nextStageRoute = 0;
         dispatchStageRoute();
         return;
      } else {
         levelIndex++;
         int var1 = 0;

         for (int var2 = 0; var2 <= selectedStageGroup; var2++) {
            var1 += stageGroupTextIds[var2].length;
         }

         if (levelIndex >= var1) {
            selectedStageGroup++;
         }

         int var3 = levelIndex;

         for (int var4 = 0; var4 < selectedStageGroup; var4++) {
            var3 -= stageGroupTextIds[var4].length;
         }

         if ((stageGroupTextIds[selectedStageGroup][var3] & -2147483648) == Integer.MIN_VALUE) {
            levelIndex++;
         }

         if (levelIndex > levelTitleTextIds.length - 1) {
            nextStageRoute = 0;
            dispatchStageRoute();
         } else {
            nextStageRoute = 1;
            dispatchStageRoute();
         }
      }
   }

   private static void dispatchStageRoute() {
      switch (nextStageRoute) {
         case 2:
            pendingMenuAction = 4;
            deferredGameState = 25;
            return;
         case 0:
            requestedLoadKind = 2;
            deferredGameState = 26;
            requestGameState(4);
            return;
         case 1:
            pendingMenuAction = 4;
            deferredGameState = 24;
      }
   }

   private void runTimeTrialSelectionPhase(int var1) {
      if (var1 == 0) {
         setSoftKeyLabels(41, 39, false);
         menuTransitionDirection = 1;
         menuTransitionElapsedMs = 0L;
         timeTrialMode = true;

         for (int var2 = 0; var2 <= highestUnlockedLevel; var2++) {
            if (levelRewardAnimationIds[var2][0] >= 0) {
               if ((unlockedRewardBits >> (levelRewardAnimationIds[var2][0] - 17) / 2 & 1) == 0) {
                  break;
               }

               highestTimeTrialLevel = var2;
            }
         }

         if (timeTrialLevelIndex < 0) {
            timeTrialLevelIndex = 0;
         }

         if (highestTimeTrialLevel < timeTrialLevelIndex) {
            timeTrialLevelIndex = highestTimeTrialLevel;
         }

         selectedStageGroup = getStageGroupForLevel(timeTrialLevelIndex);
         savedMenuSelectionIndices[9] = getLevelRowInSelectedGroup(timeTrialLevelIndex);
         maxSelectableStageGroup = getStageGroupForLevel(highestTimeTrialLevel);
         initializeStageSelectionMenu();
         screenDirty = true;
      }

      if (var1 == 1) {
         this.updateStageSelectionMenu();
         if (isKeyMaskActive(49184, false) && hasEnabledMenuItems) {
            levelIndex = timeTrialLevelIndex = getLevelIndexForGroupRow(menuSelectionIndex);
            pendingMenuAction = 4;
            deferredGameState = 22;
         }

         if (isKeyMaskActive(65536, false)) {
            requestGameState(6);
            timeTrialMode = false;
         }

         updateMenuTransition(true);
      }

      if (var1 == 2 && (screenDirty || GameLib.justResumed)) {
         drawMenuBackground();
         drawStageSelectionMenu();
         GameLib.setClip(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
         screenDirty = false;
      }
   }

   private static void runTimeTrialRecordPhase(int var0) {
      if (var0 == 0) {
         setSoftKeyLabels(41, 43, false);
         ensureTitleBackgroundLoaded();
         screenDirty = true;
      }

      if (var0 == 1) {
         if (isKeyMaskActive(49184, false)) {
            pendingMenuAction = 1;
            deferredGameState = 13;
            requestedLoadKind = 1;
         } else if (isKeyMaskActive(65536, false)) {
            pendingMenuAction = 4;
            deferredGameState = 21;
         }

         updateMenuTransition(true);
      }

      if (var0 == 2 && (screenDirty || GameLib.justResumed)) {
         drawMenuBackground();
         menuSprites.paintAFrame(GameLib.graphics, 0, 0, GameLib.getScreenWidth() >> 1, 0, 0, 0, 0);
         int var1;
         fontSprites[0]
            .drawString(GameLib.graphics, GameLib.getText(var1 = levelTitleTextIds[timeTrialLevelIndex]).toUpperCase(), GameLib.getScreenWidth() >> 1, 8, 3);
         int var2 = 48;
         fontSprites[0].setPalette(4);
         fontSprites[0].drawString(GameLib.graphics, GameLib.getText(208).toUpperCase(), GameLib.getScreenWidth() >> 1, 48, 3);
         var2 += 30;

         for (int var4 = 0; var4 < 5; var4++) {
            fontSprites[0].setPalette(1);
            int var5;
            fontSprites[0].drawString(GameLib.graphics, GameLib.getText(var5 = var4 + 209).toUpperCase(), (GameLib.getScreenWidth() >> 1) - 38, var2, 3);
            fontSprites[0]
               .drawString(GameLib.graphics, formatRecordTime(bestLevelTimesMs[timeTrialLevelIndex * 5 + var4]), (GameLib.getScreenWidth() >> 1) + 30, var2, 3);
            var2 += 20;
         }

         screenDirty = false;
      }
   }

   private static int insertBestLevelTime(long var0) {
      if (var0 <= 0L) {
         return -1;
      } else {
         int[] var2 = new int[5];
         int var3 = -1;
         int var4 = 0;

         for (int var5 = 0; var5 < 5; var5++) {
            if ((bestLevelTimesMs[timeTrialLevelIndex * 5 + var4] > var0 || bestLevelTimesMs[timeTrialLevelIndex * 5 + var4] <= 0) && var3 < 0) {
               var2[var5] = (int)var0;
               var3 = var5;
            } else {
               var2[var5] = bestLevelTimesMs[timeTrialLevelIndex * 5 + var4];
               var4++;
            }
         }

         for (int var6 = 0; var6 < 5; var6++) {
            bestLevelTimesMs[timeTrialLevelIndex * 5 + var6] = var2[var6];
         }

         return var3;
      }
   }

   private static int getStageGroupForLevel(int var0) {
      int var1 = 0;
      int var2 = var0;

      for (int var3 = 0; var3 < 3; var3++) {
         if ((var2 -= stageGroupTextIds[var3].length) >= 0) {
             var1++;
         } else {
            return var1;
         }

      }

      return 3;
   }

   private static int getLevelRowInSelectedGroup(int var0) {
      int var1 = var0;

      for (int var2 = 0; var2 < selectedStageGroup; var2++) {
         var1 -= stageGroupTextIds[var2].length;
      }

      return var1;
   }

   private void runRewardDisplayPhase(int var1) {
      try {
         if (var1 == 0) {
            ensureTitleBackgroundLoaded();
            setSoftKeyLabels(-1, 43, false);
            if (rewardDisplayActor == null) {
               rewardDisplayActor = new Actor();
               GameLib.openPack("/7");
               rewardDisplayActor.sprite = loadSpriteFromPack(6, 511, true, true);
               GameLib.closePack();
            }

            rewardDisplayState = 3;
            screenDirty = true;
         }

         if (var1 == 3) {
            rewardDisplayActor = null;
         }

         if (var1 == 1) {
            if (isKeyMaskActive(32768, false) && rewardDisplayState != 2 && rewardDisplayState != 4) {
               for (int var2 = 0; var2 < levelRewardAnimationIds[levelIndex].length; var2++) {
                  if ((unlockedRewardBits >> (levelRewardAnimationIds[levelIndex][var2] - 17 >> 1) & 1) == 0) {
                     unlockedRewardBits = unlockedRewardBits | 1 << (levelRewardAnimationIds[levelIndex][var2] - 17 >> 1);
                  }
               }

               rewardDisplayState = 2;
               return;
            }

            if (isKeyMaskActive(65536, false) && rightSoftKeyTextId != -1) {
               requestedLoadKind = 2;
               deferredGameState = 6;
               requestGameState(4);
               titleBackgroundSprite = null;
               restartMenuMusic = 1;
               if (!timeTrialMode && levelIndex == highestUnlockedLevel && highestUnlockedLevel < 7) {
                  highestUnlockedLevel++;
                  saveProgressRecord();
               }
            }

            int var4;
            switch(rewardDisplayState) {
                case 3:
                    for (int var3 = 0; var3 < levelRewardAnimationIds[levelIndex].length; var3++) {
                        if ((unlockedRewardBits >> (levelRewardAnimationIds[levelIndex][var3] - 17 >> 1) & 1) == 0) {
                            rewardDisplayState = 0;
                            rewardDisplayActor.setAnim(levelRewardAnimationIds[levelIndex][var3] + 1, 0);
                            rewardRevealAnimationId = levelRewardAnimationIds[levelIndex][var3] + 1;
                            return;
                        }
                    }
                    rewardDisplayState = 2;
                    break;
                case 0:
                    if (rewardDisplayActor.getClampedAFrame() == rewardDisplayActor.getAFrameCount() - 1) {
                        rewardDisplayActor.setAnim(rewardRevealAnimationId, 0);
                        rewardDisplayState = 1;
                        for (var4 = 0; var4 < rewardSlotAnimationIds.length; var4++) {
                            rewardSlotX = 28 + var4 * 20;
                            if (rewardSlotAnimationIds[var4] == rewardRevealAnimationId) {
                                break;
                            }
                        }
                    }
                    break;
                case 1:
                    if (rewardDisplayActor.getClampedAFrame() == rewardDisplayActor.getAFrameCount() - 1) {
                        unlockedRewardBits = unlockedRewardBits | 1 << (rewardRevealAnimationId - 1 - 17 >> 1);
                        rewardDisplayState = 3;
                    }
                    break;
                case 2:
                    if (isKeyMaskActive(32768, false)) {
                        rewardDisplayState = 4;
                        setSoftKeyLabels(-1, 43, false);
                    }
                    break;
                case 4:
                    if (isKeyMaskActive(32768, false)) {
                        this.advanceStageRoute();
                    }
                }

            rewardDisplayActor.advanceAnimation(GameLib.frameDeltaMs);
            updateMenuTransition(true);
         }

         if (var1 == 2) {
            drawMenuBackground();
            setRgbColor(11857407);
            fillClippedRect(0, 58, GameLib.getScreenWidth(), 125);
            menuSprites.paintAFrame(GameLib.graphics, 2, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
            menuSprites.paintAFrame(GameLib.graphics, 3, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 0, 0, 0);
            fontSprites[0].setPalette(4);
            fontSprites[0].drawString(GameLib.graphics, GameLib.getText(198).toUpperCase(), GameLib.getScreenWidth() >> 1, 65, 3);
            if (rewardDisplayState != 4) {
               for (int var6 = 0; var6 < rewardSlotAnimationIds.length; var6++) {
                  int var7 = 28 + var6 * 20;
                  if ((unlockedRewardBits >> var6 & 1) == 0) {
                     rewardDisplayActor.sprite.paintAFrame(GameLib.graphics, 31, 0, var7, 146, 0, 0, 0);
                  } else {
                     rewardDisplayActor.sprite.paintAFrame(GameLib.graphics, rewardSlotAnimationIds[var6], 0, var7, 146, 0, 0, 0);
                  }
               }
            }

            if (rewardDisplayState == 0) {
               rewardDisplayActor.setPosition(GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1);
               rewardDisplayActor.paint();
            } else if (rewardDisplayState == 1) {
               rewardDisplayActor.setPosition(rewardSlotX, 146);
               rewardDisplayActor.paint();
            } else if (rewardDisplayState == 2) {
               fontSprites[0].drawString(
                  GameLib.graphics, GameLib.getText(199).toUpperCase(), GameLib.getScreenWidth() >> 1, (GameLib.getScreenHeight() >> 1) - 10, 3
               );
            } else if (rewardDisplayState == 4) {
               fontSprites[0].drawString(GameLib.graphics, GameLib.getText(221).toUpperCase(), GameLib.getScreenWidth() >> 1, GameLib.getScreenHeight() >> 1, 3);
            }
         }
      } catch (Exception var11) { var11.printStackTrace(); } // one line: see the note at saveProgressRecord
   }

   Game(Object var1, Object var2) {
      super(var1, var2);
      int[] var10000 = new int[]{167, 168, 169, 170, 242, 243, 244, 245};
      this.showAlternateAboutText = false;
      this.newTimeRankIndex = -1;
      this.unusedInstanceFlag = false;
      GameLib.setKeyMapping(false, 50, 8);
      GameLib.setKeyMapping(false, 52, 10);
      GameLib.setKeyMapping(false, 54, 12);
      GameLib.setKeyMapping(false, 56, 14);
      GameLib.setKeyMapping(false, 53, 11);
      unusedDisplay = Display.getDisplay(GloftSOUN.instance);
      pendingGameState = -1;
      stateChangePending = false;
      stateEntryPending = true;
      frameCounter = 0;
      stateElapsedMs = 0;
      gameState = 1;
   }

   final void onFrame() {
      this.runFrame();
   }

   /**
    * Clips drawing to a full-height band of the given width centered on the screen.
    * MATCHING AID (not original code): the int result, always 0, which the caller ignores.
    * Gameloft's optimizer left a pushed-and-popped constant 0 right after this clip, but our
    * ProGuard replay would delete a plain unused constant; returning it from this method keeps it,
    * so the bytecode matches. Behavior is unaffected and the optimizer removes the call.
    */
   private static int clipToCenteredWidth(int width) {
      GameLib.setClip(GameLib.getScreenWidth() - width >> 1, 0, width, GameLib.getScreenHeight());
      return 0;
   }

   /** Runs one frame: input, the state machine, dialogs and frame pacing. Inlined by the original's optimizer. */
   private void runFrame() {
      keysHeld = ~keysPressed & rawKeyMask;
      keysPressed = rawKeyMask;
      if (gameState == 13) {
         if (taskDialogWaiting && taskRunning && (taskDialogActorFrames >= 16 || taskDialogActor == null) && isKeyMaskActive(16416, false)) {
            if (++taskDialogPage >= taskDialogPageCount) {
               taskWaitFrames = 0;
               taskDialogWaiting = false;
               taskDialogVisible = false;
            }

            rawKeyMask &= -16417;
         }

         if (Player.disabledKeyFramesRemaining > 0) {
            Player.disabledKeyFramesRemaining--;
         }

         if (Player.disabledKeyFramesRemaining != 0) {
            keysPressed = keysPressed & ~Player.disabledKeyMask;
            keysHeld = keysHeld & ~Player.disabledKeyMask;
         }
      }

      if (stateEntryPending) {
         stateEntryPending = false;
         frameCounter = 0;
         stateElapsedMs = 0;
         this.runStatePhase(0);
      }

      if (dialogVisible) {
         if (dialogKind == 1 && !dialogResultPending && (isKeyMaskActive(2304, false) || isKeyMaskActive(1028, false))) {
            dialogSelection = (dialogSelection + 1) % 2;
            screenDirty = true;
         }

         if (isKeyMaskActive(49184, false)) {
            pendingMenuAction = 3;
            dialogResultPending = true;
         }

         if (dialogKind == 1 && dialogAllowsCancel && isKeyMaskActive(65536, false)) {
            dialogResultPending = true;
            pendingMenuAction = 3;
            dialogSelection = 2;
         }

         if (GameLib.justResumed) {
            dialogSelection = 0;
            screenDirty = true;
         }

         updateMenuTransition(true);
         if (screenDirty) {
            this.runStatePhase(2);
            screenDirty = false;
            if (dialogVisible) {
               Graphics var2 = GameLib.graphics;
               clipToCenteredWidth(GameLib.getScreenWidth());
               int var5 = dialogTextHeight + 32;
               if (dialogKind == 0) {
                  setRgbColor(11857407);
                  fillClippedRect(0, 110 - (var5 >> 1), 176, var5);
                  GameLib.setColor(11857407);
                  GameLib.drawRect(0, 110 - (var5 >> 1), 176, var5);
                  fontSprites[0].drawMultilineString(var2, currentWrappedText, GameLib.getScreenWidth() >> 1, 110, 3);
               } else if (dialogKind == 1) {
                  var5 += 92;
                  setRgbColor(11857407);
                  fillClippedRect(0, 110 - (var5 >> 1), 176, var5);
                  GameLib.setColor(11857407);
                  GameLib.drawRect(0, 110 - (var5 >> 1), 176, var5);
                  menuSprites.paintAFrame(var2, 2, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenWidth() + 12 >> 1, 0, 0, 0);
                  menuSprites.paintAFrame(var2, 3, 0, GameLib.getScreenWidth() >> 1, GameLib.getScreenWidth() + 12 >> 1, 0, 0, 0);
                  fontSprites[0].setPalette(4);
                  int var6 = 110 - (var5 >> 1) + 16 + (dialogTextHeight >> 1);
                  fontSprites[0].drawMultilineString(var2, currentWrappedText, GameLib.getScreenWidth() >> 1, var6 + 10, 17);
                  int var7 = var6 + ((dialogTextHeight >> 1) + 16 + 30 - 10);
                  fontSprites[0].measureText(GameLib.getText(45).toUpperCase());
                  byte var9 = 0;
                  byte var10 = 0;
                  if (pendingMenuAction == 3 && frameCounter % 2 == 1) {
                     if (dialogSelection == 1) {
                        var9 = 1;
                     } else {
                        var10 = 1;
                     }
                  }

                  menuSprites.paintAFrame(var2, dialogSelection == 1 ? 15 : 16, var9, GameLib.getScreenWidth() >> 1, var7, 0, 0, 0);
                  fontSprites[0].setPalette(dialogSelection == 1 ? 1 : 0);
                  fontSprites[0].drawString(var2, GameLib.getText(45).toUpperCase(), GameLib.getScreenWidth() >> 1, var7 + 1, 3);
                  var7 += 30;
                  menuSprites.paintAFrame(var2, dialogSelection == 0 ? 15 : 16, var10, GameLib.getScreenWidth() >> 1, var7, 0, 0, 0);
                  fontSprites[0].setPalette(dialogSelection == 0 ? 1 : 0);
                  fontSprites[0].drawString(var2, GameLib.getText(46).toUpperCase(), GameLib.getScreenWidth() >> 1, var7 + 1, 3);
               }

               if (gameState == 11 || gameState == 19) {
                  GameLib.graphics.setColor(0);
                  GameLib.fillRect(0, GameLib.getScreenHeight() - 16, GameLib.getScreenWidth(), 16);
                  GameLib.fillRect(0, 0, GameLib.getScreenWidth(), 16);
               }

               Graphics var13 = GameLib.graphics;
               int var14 = leftSoftKeyTextId;
               int var15 = rightSoftKeyTextId;
               boolean var16 = aG;
               if (dialogKind == 1) {
                  if (dialogAllowsCancel) {
                     setSoftKeyLabels(41, 39, true);
                  } else {
                     setSoftKeyLabels(-1, 39, true);
                  }
               } else {
                  setSoftKeyLabels(-1, 40, true);
               }

               drawSoftKeyLabels(var13);
               setSoftKeyLabels(var15, var14, var16);
            }
         }

         if (!dialogVisible) {
            keysPressed = 0;
            keysHeld = 0;
            rawKeyMask = 0;
            this.runStatePhase(1);
         }
      } else {
         this.runStatePhase(1);
         if (!dialogVisible) {
            this.runStatePhase(2);
            drawSoftKeyLabels(GameLib.graphics);
         }
      }

      if (stateChangePending) {
         this.runStatePhase(3);
         stateChangePending = false;
         stateEntryPending = true;
         gameState = pendingGameState;
         pendingGameState = -1;
      }

      frameCounter++;
      stateElapsedMs = stateElapsedMs + GameLib.frameDeltaMs;

      try {
         Entity.updateSound();
         if (musicLoopStartMs != -1L && System.currentTimeMillis() - musicLoopStartMs > musicDurationSeconds[currentSoundId] * 1000) {
            releasePrimarySound(0);
            Thread.currentThread();
            Thread.sleep(10L);
            playGameSound(0, currentSoundId, true);
         }
      } catch (Exception var18) {
         var18.printStackTrace();
      }

      if (releasedBeforeFrameMask != 0) {
         rawKeyMask = 0;
      }

      releasedBeforeFrameMask = 0;
   }

   private static void initializeSpriteSlots() {
      int var0;
      if (sprites == null) {
         sprites = new Sprite[64];

         for (var0 = 0; var0 < sprites.length; var0++) {
            sprites[var0] = new Sprite();
         }
      } else {
         for (var0 = 0; var0 < sprites.length; var0++) {
            sprites[var0] = null;
            sprites[var0] = new Sprite();
         }
      }
   }

   private static void releaseLevelResources() {
      clearActorTables();
      Sprite.clearImageCachePool1(1);
      tilesetSprites = null;
      sprites = null;
      Entity.clearLayer(0);
      Entity.clearLayer(1);
      Actor.clearStaticActors();
      Player.resetPlayerStatics();
      clearActiveCameraRegion();
      elapsedTimeScore = 0;
      actorInteractionScore = 0;
      collectedItemScore = 0;
      scoreCounter300 = 0;
      scoreCounter200 = 0;
      totalStageScore = 0;
      pausePlayerMeterDrain = false;
      hudBackgroundDirty = true;
      hudValuesDirty = true;
   }

   private static void ensureTitleBackgroundLoaded() {
      if (titleBackgroundSprite == null) {
         GameLib.openPack("/5");
         titleBackgroundSprite = loadSpriteFromPack(1, 3, true, true);
         GameLib.closePack();
      }
   }

   private static void drawMenuBackground() {
      if (titleBackgroundSprite != null && requestedLoadKind != 0) {
         titleBackgroundSprite.paintAFrame(GameLib.graphics, 1, 0, 88, 110, 0, 0, 0);
         return;
      } else {
         GameLib.setColor(0);
         GameLib.fillRect(0, 0, GameLib.getScreenWidth(), GameLib.getScreenHeight());
      }
   }

   private static void unloadLevelStep() {
      if (screenStepOrScrollY == 1) {
         levelActorData = null;
         stopLevelTask();
         levelTaskData = null;
         savedPlayerState = null;
         removedActorIdCount = 0;
         savedCameraState = null;
         return;
      } else if (screenStepOrScrollY == 2) {
         releaseLevelResources();
         return;
      } else if (screenStepOrScrollY == 3) {
         initializeSpriteSlots();
         return;
      } else {
         if (screenStepOrScrollY == 4) {
            Entity.clearLayer(0);
            Entity.clearLayer(1);
            tilesetSprites = null;
         }
      }
   }

   private static void unloadAllLevelSteps() {
      for (screenStepOrScrollY = 0; screenStepOrScrollY <= 10; screenStepOrScrollY++) {
         unloadLevelStep();
      }

      screenStepOrScrollY = 0;
   }

   private static boolean isBaseTilesetStageZero(int var0) {
      if ((stageTypeFlags[var0] & 0xFF) == 0 && !isAlternateModeStage(var0)) {
          return true;
      } else {
          return false;
      }
   }

   private static boolean hasStageFlag1And512(int var0) {
      if ((stageTypeFlags[var0] & 1) != 0 && hasStageFlag512(var0)) {
          return true;
      } else {
          return false;
      }
   }

   static boolean isAlternateModeStage(int var0) {
      if ((stageTypeFlags[var0] & 256) != 0) {
          return true;
      } else {
          return false;
      }
   }

   private static boolean isTilesetStageOne(int var0) {
      if ((stageTypeFlags[var0] & 0xFF) == 1) {
          return true;
      } else {
          return false;
      }
   }

   private static boolean isTilesetStageTwo(int var0) {
      if ((stageTypeFlags[var0] & 0xFF) == 2) {
          return true;
      } else {
          return false;
      }
   }

   /** Tells whether a stage uses tileset 3. Inlined by the original's optimizer. */
   private static boolean isTilesetStageThree(int stage) {
      if ((stageTypeFlags[stage] & 0xFF) == 3) {
          return true;
      } else {
          return false;
      }
   }

   static boolean hasStageFlag512(int var0) {
      if ((stageTypeFlags[var0] & 512) != 0) {
          return true;
      } else {
          return false;
      }
   }

   static boolean hasStageFlag2And512(int var0) {
      if ((stageTypeFlags[var0] & 2) != 0 && (stageTypeFlags[var0] & 512) != 0) {
          return true;
      } else {
          return false;
      }
   }

   /** Unloads every level music track. Inlined by the original's optimizer. */
   private static void unloadLevelMusic() {
      for (int sound = 0; sound < 10; sound++) {
         if (sound == 7 || sound == 8 || sound == 4 || sound == 9 || sound == 6 || sound == 5 || sound == -1) {
            try {
               Entity.unloadSound(sound);
            } catch (Exception e) {
               e.printStackTrace();
            }
         }
      }
   }

   /** Loads the current stage's music track from the open sound pack. Inlined by the original's optimizer. */
   private static void loadLevelMusic() {
      try {
         if (isBaseTilesetStageZero(levelIndex)) {
            Entity.loadSound("/3", 7);
         } else if (isAlternateModeStage(levelIndex)) {
            Entity.loadSound("/3", 8);
         } else if (hasStageFlag1And512(levelIndex)) {
            Entity.loadSound("/3", 4);
         } else if (hasStageFlag2And512(levelIndex)) {
            Entity.loadSound("/3", 9);
         } else if (isTilesetStageOne(levelIndex)) {
            Entity.loadSound("/3", 6);
         } else if (isTilesetStageTwo(levelIndex)) {
            Entity.loadSound("/3", 5);
         }
      } catch (Exception e) {
         e.printStackTrace();
      }
   }

   private void loadLevelStep() {
      if (screenStepOrScrollY == 1) {
         initializeSpriteSlots();
         requiredSpriteMask = 34361835528L;
         if (!timeTrialMode && highestUnlockedLevel < levelIndex) {
            highestUnlockedLevel = levelIndex;
         }

         saveProgressRecord();
         Sprite.clearImageCachePool1(1);
         if (isAlternateModeStage(levelIndex)) {
            Sprite.createImageCachePool(1, 25);
            return;
         } else {
            Sprite.createImageCachePool(1, 50);
            return;
         }
      } else if (screenStepOrScrollY == 2) {
         GameLib.openPack("/3");
         unloadLevelMusic();
         loadLevelMusic();
         GameLib.closePack();
         return;
      } else if (screenStepOrScrollY == 7) {
         loadStatusText = "OPEN Level PACK --";
         GameLib.openPack("/" + (levelPackBaseId + levelIndex));
         Actor.pathCount = 0;
         return;
      } else if (screenStepOrScrollY == 10) {
         parseLevelActorData(levelActorData = GameLib.readPackEntry(8));
         buildPathSegments();
         return;
      } else if (screenStepOrScrollY == 11) {
         levelTaskData = GameLib.readPackEntry(9);
         return;
      } else if (screenStepOrScrollY == 12) {
         loadStatusText = "CLOSE Level PACK --";
         GameLib.closePack();
         return;
      } else if (screenStepOrScrollY == 13) {
         loadStatusText = "OPEN SPRITES PACK --";
         GameLib.openPack("/7");
         spriteLoadIndex = 0;
         return;
      } else if (screenStepOrScrollY >= 20 && screenStepOrScrollY < 84) {
         loadStatusText = "SPRITES --" + spriteLoadIndex;
         if ((requiredSpriteMask & 1L << spriteLoadIndex) != 0L && spriteLoadIndex < 42) {
            if (spriteLoadIndex == 0 || spriteLoadIndex == 6 || spriteLoadIndex == 4 || spriteLoadIndex == 7 || spriteLoadIndex == 19) {
               sprites[spriteLoadIndex] = loadSpriteFromPackInto(sprites[spriteLoadIndex], spriteLoadIndex, 1, true, true);
            } else if (spriteLoadIndex == 12) {
               sprites[spriteLoadIndex] = loadSpriteFromPackInto(sprites[spriteLoadIndex], spriteLoadIndex, 3, true, true);
            } else if (spriteLoadIndex == 14) {
               sprites[spriteLoadIndex] = loadSpriteFromPackInto(sprites[spriteLoadIndex], spriteLoadIndex, 15, true, true);
            } else if (spriteLoadIndex == 13) {
               sprites[spriteLoadIndex] = loadSpriteFromPack(sprites[spriteLoadIndex], spriteLoadIndex, 1, false, false);
            } else if (spriteLoadIndex != 24) {
               if (spriteLoadIndex == 1
                  || spriteLoadIndex == 11
                  || spriteLoadIndex == 23
                  || spriteLoadIndex == 31
                  || spriteLoadIndex == 32
                  || spriteLoadIndex == 33) {
                  sprites[spriteLoadIndex] = loadSpriteFromPackInto(
                     sprites[spriteLoadIndex], spriteLoadIndex, isAlternateModeStage(levelIndex) ? 2 : 1, false, false
                  );
                  sprites[spriteLoadIndex].setPalette(isAlternateModeStage(levelIndex) ? 1 : 0);
               } else if (spriteLoadIndex == 4) {
                  if (isAlternateModeStage(levelIndex)) {
                     sprites[spriteLoadIndex] = loadSpriteFromPackInto(sprites[spriteLoadIndex], spriteLoadIndex, 1, false, false);
                  } else {
                     sprites[spriteLoadIndex] = loadSpriteFromPackInto(sprites[spriteLoadIndex], spriteLoadIndex, 1, false, false);
                  }
               } else if (spriteLoadIndex == 15) {
                  sprites[spriteLoadIndex] = loadSpriteFromPackInto(sprites[spriteLoadIndex], spriteLoadIndex, 3, false, false);
               } else {
                  sprites[spriteLoadIndex] = loadSpriteFromPackInto(sprites[spriteLoadIndex], spriteLoadIndex, 1, false, false);
               }
            }
         } else {
            sprites[spriteLoadIndex] = null;
         }

         spriteLoadIndex++;
         return;
      } else if (screenStepOrScrollY == 84) {
         loadStatusText = "CLOSE SPRITES PACK --";
         GameLib.closePack();
         return;
      } else if (screenStepOrScrollY == 98) {
         updateFollowCamera(true);
         pausePlayerMeterDrain = false;
         hudBackgroundDirty = true;
         hudValuesDirty = true;
         taskDialogVisible = false;
         letterboxState = 0;
         sortActorParamsByX(0);
         return;
      } else if (screenStepOrScrollY == 99) {
         cameraLeadX = 0;
         levelElapsedMs = 0L;
         Player.clearInputBlock();
         saveCheckpointState();
         levelDrawWarmupCounter = 0;
         return;
      } else if (screenStepOrScrollY == 87) {
         (tilesetSprites = new Sprite[2])[1] = new Sprite();
         tilesetSprites[0] = new Sprite();
         return;
      } else if (screenStepOrScrollY == 88) {
         loadStatusText = "Open TileSet PACK --";
         int var4 = levelIndex;
         int var5 = stageTypeFlags[var4] & 0xFF;
         GameLib.openPack("/" + (tilesetPackBaseId + var5));
         return;
      } else {
         if (screenStepOrScrollY != 89) {
            if (screenStepOrScrollY == 90) {
               tilesetSprites[1] = loadSpriteFromPack(1, isAlternateModeStage(levelIndex) ? 2 : 1, true, true);
               tilesetSprites[1].setPalette(isAlternateModeStage(levelIndex) ? 1 : 0);
               tilesetSprites[0] = loadSpriteFromPack(0, isAlternateModeStage(levelIndex) ? 2 : 1, true, true);
               tilesetSprites[0].setPalette(isAlternateModeStage(levelIndex) ? 1 : 0);
               return;
            }

            if (screenStepOrScrollY == 91) {
               loadStatusText = "Close TileSet PACK --";
               GameLib.closePack();
               return;
            }

            if (screenStepOrScrollY == 92) {
               loadStatusText = "OPEN Level PACK --";
               GameLib.openPack("/" + (levelPackBaseId + levelIndex));
               return;
            }

            if (screenStepOrScrollY == 93) {
               viewWidth = GameLib.getScreenWidth();
               viewHeight = GameLib.getScreenHeight() - 32;
               viewOffsetY = 16;
               tileLayerEntities = new Entity[3];
               Entity.initTilemap(viewWidth, viewHeight, 16, 16);
               (layerEntryPayloads = new byte[6][])[0] = GameLib.readPackEntry(0);
               layerEntryPayloads[1] = GameLib.readPackEntry(1);
               layerEntryPayloads[2] = GameLib.readPackEntry(2);
               layerEntryPayloads[3] = GameLib.readPackEntry(3);
               layerEntryPayloads[4] = GameLib.readPackEntry(4);
               layerEntryPayloads[5] = GameLib.readPackEntry(5);
               collisionTileData = GameLib.readPackEntry(7);
               return;
            }

            if (screenStepOrScrollY == 94) {
               GameLib.closePack();
               GameLib.gc();
               return;
            }

            if (screenStepOrScrollY == 95) {
               tileLayerEntities[0] = new Entity();
               Entity.loadLayer(0, layerEntryPayloads[0], layerEntryPayloads[1], layerEntryPayloads[2], tilesetSprites[0], 0, 16, 1, 1);
               Entity.setLayerScroll(0, 0, 0);
               tileLayerEntities[1] = new Entity();
               Entity.loadLayer(1, layerEntryPayloads[3], layerEntryPayloads[4], layerEntryPayloads[5], tilesetSprites[1], 0, 16, 0, 0);
               Entity.setLayerScroll(1, 0, 0);
               mapWidthTiles = Entity.getLayerWidth(1) / 16;
               layerHeightTiles = Entity.getLayerHeight(1) / 16;
               cameraMaxX = (mapWidthTiles << 4) - viewWidth;
               cameraMaxY = (layerHeightTiles << 4) - viewHeight;
               layerEntryPayloads = null;
               return;
            }

            if (screenStepOrScrollY == 97) {
               loadStatusText = "CLOSE Level PACK --";
               return;
            }

            loadStatusText = "load Idle";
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

   private static void addActiveActor(Actor var0) {
      if (activeActorCount < 29) {
         activeActors[activeActorCount] = var0;
         activeActorCount++;
         return;
      } else {
         System.out.println("Active Actors number overstep MAX_ACTIVE_ACTOR!");
      }
   }

   static void removeActorPermanently(Actor var0) {
      if (var0 == null) {
         return;
      }
      if (var0.uniqueId != -1 && removedActorIdCount < removedActorIds.length) {
         removedActorIds[removedActorIdCount++] = (short)var0.uniqueId;
      }

      short[][] var1 = levelActorParams;
      if (var0.uniqueId > 20000) {
         var1 = dynamicActorParams;
      }

      var0.drawFlags |= 262144;
      if (var0.dynamicSlot != -1 && var1[var0.dynamicSlot] != null) {
         var1[var0.dynamicSlot][0] |= 4;
      }

      removeLevelActor(var0);
      if (var0.uniqueId > 20000) {
         if (var0.dynamicSlot != -1) {
            var1[var0.dynamicSlot] = null;
         }

         dynamicActorCount--;
      }

      if (var0.type == 40 && var0.state == 1 && activeCameraRegionActor == var0) {
         activeCameraRegionActor.state = 0;
         activeCameraRegionActor = null;
         var0.resetCameraBounds();
      }
   }

   private static void removeLevelActor(Actor var0) {
      if (var0 == null) {
         return;
      }
      short[][] var1 = levelActorParams;
      if (var0.uniqueId > 20000) {
         var1 = dynamicActorParams;
      }

      byte var2;
      if ((var2 = usedActorSlot[var0.poolIndex]) < 0) {
         return;
      }
      levelActors[var2] = levelActors[levelActorCount - 1];
      if (var0.dynamicSlot != -1 && var1[var0.dynamicSlot] != null) {
         var1[var0.dynamicSlot][0] &= -3;
      }

      usedActorSlot[levelActors[var2].poolIndex] = var2;
      usedActorSlot[var0.poolIndex] = -1;
      levelActors[levelActorCount - 1] = null;
      levelActorCount--;
      if (var0 == Actor.bossActor) {
         Actor.bossActor = null;
      }

      if (var0 == Actor.bossAuxiliaryActor) {
         Actor.bossAuxiliaryActor = null;
      }
   }

   private static void cullDistantActors() {
      int var0 = levelActorCount;

      for (int var1 = 0; var1 < var0; var1++) {
         if (var1 >= levelActorCount) {
            levelActors[var1] = null;
         } else {
            Actor var2;
            if ((var2 = levelActors[var1]) == null) {
               System.out.println(" error ");
            }

            if (var2 != activeCameraRegionActor
               && var2 != Actor.bossActor
               && var2 != Actor.bossAuxiliaryActor
               && var2 != Actor.playerLinkActor
               && var2 != Actor.encounterZoneActor
               && var2.type != 60
               && var2.type != 58
               && var2.type != 55
               && var2.type != 59
               && var2.type != 1073741824
               && var2.type != 49
               && (var2.type != 37 || var2.params[2] != 3)
               && (var2.type != 65543 || var2.params[2] != 1)
               && (var2.type != 45 || var2.stateFrameCounter <= 0)) {
               if (Actor.spawnedType58Actors != null) {
                  boolean var3 = false;

                  for (int var4 = 0; var4 < Actor.spawnedType58Actors.length; var4++) {
                     if (var2 == Actor.spawnedType58Actors[var4]) {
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
                  removeLevelActor(var2);
               }
            }
         }
      }
   }

   private static void parseLevelActorData(byte[] var0) {
      try {
         levelActors = new Actor[50];
         actorPool = new Actor[40];
         usedActorSlot = new byte[40];
         regionActorParams = new short[10][];

         for (int var1 = 0; var1 < 40; var1++) {
            if (var1 == 0) {
               actorPool[var1] = new Player();
            } else {
               actorPool[var1] = new Actor();
            }

            usedActorSlot[var1] = -1;
         }

         levelRegionRects = new int[regionRectCapacity][];
         levelActorParams = new short[360][];
         savedActorRemovedFlags = new byte[360];
         dynamicActorParams = new short[30][];
         levelRegionRectCount = 0;
         nextDynamicActorId = 0;
         levelActorCount = 0;
         levelActorParamCount = 0;
         dynamicActorCount = 0;
         Actor.updatedDynamicSlot = -1;
         short var2 = 0;
         rawPathSegmentRecords = null;
         rawPathSegmentCount = 0;

         int var3;
         short[] var4;
         short var7;
         while (var2 < var0.length) {
            var4 = new short[(var3 = var0[var2++] & 255) + 2];

            for (int var5 = 2; var5 < var3 + 2; var5++) {
               var4[var5] = (short)(var0[var2++] & 255 | (var0[var2++] & 255) << 8);
            }

            var4[1] = (short)(nextDynamicActorId++);
            var4[0] = 0;
            if (var4[2] != 106) {
               levelActorParams[levelActorParamCount++] = var4;
            }

            if ((var7 = var4[2]) == 19 || var7 == 0) {
               spawnLevelActor(var4);
            } else if (var7 == 17) {
               spawnLevelActor(var4);
               var4[1] = -1;
            } else if (var7 == 100 || var7 == 101 || var7 == 105) {
               var4[0] |= 4;
               spawnLevelActor(var4);
               var4[1] = -1;
            } else if (var7 == 106) {
               regionActorParams[regionActorCount++] = var4;
            } else if (var7 == 20) {
               var4[4] += (var4[8] + var4[10]) / 2;
               var4[5] += (var4[9] + var4[11]) / 2;
               requiredSpriteMask |= 1L << var7;
            } else {
               if (var7 == 6 && var4.length > 7 && var4[10] > 0) {
                  int var11 = levelActorParamCount - 1;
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
                     levelActorParams[levelActorParamCount++] = var14;
                  }

                  levelActorParams[var11][10] = 0;
               }

               if (var7 < 64) {
                  requiredSpriteMask |= 1L << var7;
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

   private static Actor instantiateLevelActor(int var0, short[] var1) {
      var1[0] |= 2;
      int var2 = 2;
      short var3 = var1[var2++];
      int var4 = var1[var2++];
      short var5 = var1[var2++];
      short var6 = var1[var2++];
      short var7 = var1[var2++];
      short[] var8 = new short[var1.length - 5 - 2];

      for (int var9 = 0; var9 < var8.length; var9++) {
         var8[var9] = var1[var2++];
      }

      Actor var10 = null;
      if (var3 == 106 && var0 != -1) {
         var1[0] &= -3;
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
               (Actor.player = (Player)var10).initPlayer(196608, var5, var6, var8[0] != 0, var3);
               break;
            case 100:
               addRawPathSegment(new int[]{var4, 0, var7 & '\uffff', var5, var6, var8[0]});
               return null;
            case 101:
               addRawPathSegment(new int[]{var4, 1, var7 & '\uffff', var5, var6, var8[0]});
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
            case 1:
            case 37:
               Actor.initActor(var10, 65537, var3, var5, var6, var8);
               break;
            case 105:
               levelRegionRects[levelRegionRectCount] = new int[4];
               levelRegionRects[levelRegionRectCount][0] = (var5 + 8) / 16 << 4 << 8;
               levelRegionRects[levelRegionRectCount][1] = (var6 + 8) / 16 << 4 << 8;
               levelRegionRects[levelRegionRectCount][2] = (var5 + var8[0] + 8) / 16 << 4 << 8;
               levelRegionRects[levelRegionRectCount][3] = (var6 + var8[1] + 8) / 16 << 4 << 8;
               levelRegionRectCount++;
               return null;
            case 106:
               Actor.initActor(var10, 40, var3, var5, var6, var8);

               break;
            case 40:
               Actor.initActor(var10, Integer.MIN_VALUE, var3, var5, var6, var8);
               var10.flags |= 270336;
               break;
            case 4:
               Actor.initActor(var10, 65542, var3, var5, var6, var8);
               break;
            case 39:
               Actor.initActor(var10, 65548, var3, var5, var6, var8);
               break;
            case 38:
               Actor.initActor(var10, 65545, var3, var5, var6, var8);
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
                     var16.setActivationFlags(var7);
                  }

                  levelActorParams[var10.dynamicSlot][10] = 0;
               }
               break;
            case 11:
               if (var8[1] == 20 || var8[1] == 21) {
                  Actor.initActor(var10, Integer.MIN_VALUE, var3, var5, var6, var8);
                  var10.flags |= 270336;
               } else {
                  Actor.initActor(var10, 65538, var3, var5, var6, var8);
                  var10.flags |= 495;
               }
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
            case 36:
               Actor.initActor(var10, Integer.MIN_VALUE, var3, var5, var6, var8);
               var10.flags |= 524704;
               break;
            case 9:
               Actor.initActor(var10, 41, var3, var5, var6, var8);
               break;
            case 10:
               Actor.initActor(var10, 42, var3, var5, var6, var8);
               break;
            case 12:
               Actor.initActor(var10, 44, var3, var5, var6, var8);
               break;
            case 13:
               Actor.initActor(var10, 45, var3, var5, var6, var8);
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
            case 27:
               Actor.initActor(var10, 53, var3, var5, var6, var8);
               var10.flags |= 480;
               break;
            case 28:
               Actor.initActor(var10, 54, var3, var5, var6, var8);
               break;
            case 34:
               Actor.initActor(var10, 62, var3, var5, var6, var8);
               break;
            case 31:
               Actor.initActor(var10, 56, var3, var5, var6, var8);
               break;
            case 14:
               Actor.bossActor = Actor.initActor(var10, 65539, var3, var5, var6, var8);
               break;
            case 30:
               if (var8[1] == 25) {
                  Actor.initActor(var10, 61, var3, var5, var6, var8);
               } else {
                  (Actor.bossActor = Actor.initActor(var10, 55, var3, var5, var6, var8)).createBossAuxiliaryActor();
               }
               break;
            case 26:
               Actor.initActor(var10, 51, var3, var5, var6, var8);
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
         }

         var10.setActivationFlags(var7);
         var10.actorId = (short)var4;
         assignActorSprite(var3, var10);
         return var10;
      }
   }

   /** Gives the actor the sprite of its type and marks that sprite as needed. Inlined by the original's optimizer. */
   private static void assignActorSprite(int type, Actor actor) {
      if (type < sprites.length) {
         actor.sprite = sprites[type];
         requiredSpriteMask |= 1L << type;
      }
   }

   private static void sortActorParamsByX(int var0) {
      for (int var1 = 0; var1 < levelActorParamCount - 1; var1++) {
         for (int var2 = var1; var2 < levelActorParamCount; var2++) {
            if (levelActorParams[var1][4] > levelActorParams[var2][4]) {
               short[] var3 = levelActorParams[var1];
               levelActorParams[var1] = levelActorParams[var2];
               levelActorParams[var2] = var3;
            }
         }
      }
   }

   static int getCollisionTileCode(int var0, int var1) {
      if (var0 < 0 || var0 >= mapWidthTiles || var1 < 0 || var1 >= layerHeightTiles) {
         return 1;
      }
      int var2 = var0 + var1 * mapWidthTiles;

      try {
         int var3 = var2 % 4 << 1;
         return (collisionTileData[var2 / 4] & 3 << var3) >> var3;
      } catch (Exception var5) {
         var5.printStackTrace();
         return 0;
      }
   }

   private static void insertActorIntoList(Actor[] var0, Actor var1, int var2, int var3) {
      if (var2 >= 0 && var2 < var0.length) {
         for (int var4 = var3; var4 > var2; var4--) {
            var0[var4] = var0[var4 - 1];
         }

         var0[var2] = var1;
      }
   }

   public static Actor findLevelActorById(int var0) {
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

   private static void insertActorInDrawOrder(Actor var0) {
      if (actorDrawCount >= 24) {
         System.out.println("out of index: s_actorDrawList!");
         return;
      } else {
         for (int var1 = 0; var1 < actorDrawCount; var1++) {
            if (isDrawnBefore(var0, actorDrawList[var1])) {
               insertActorIntoList(actorDrawList, var0, var1, actorDrawCount);
               actorDrawCount++;
               return;
            }
         }

         insertActorIntoList(actorDrawList, var0, actorDrawCount, actorDrawCount);
         actorDrawCount++;
      }
   }

   /** Whether the actor belongs in front of the listed one in draw order. Inlined by the original's optimizer. */
   private static boolean isDrawnBefore(Actor actor, Actor listed) {
      if (actor.layer == listed.layer) {
         return actor.xFixed >= listed.xFixed;
      }
      return actor.layer < listed.layer;
   }

   public static boolean shouldUpdateActor(Actor var0) {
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

   private static boolean shouldDrawActor(Actor var0) {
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

   /** Spawns the actor described by a parameter record that has no dynamic slot. Inlined by the original's optimizer. */
   private static void spawnLevelActor(short[] params) {
      instantiateLevelActor(-1, params);
   }

   /** Binary-searches the x-sorted actor records for the player's position and spawns the records in view around it. Inlined by the original's optimizer. */
   private static void scanLevelActors(short[][] params, int count) {
      int var12 = 0;
      int var13 = count - 1;
      int var14 = count >> 1;
      int var15 = 0;
      int var16 = -1;

      short[] var18 = null;

      label345:
      do {
         var15++;
         if ((var18 = params[var14]) != null) {
            if (var16 == -1) {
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
               int var20 = var18[4] << 8;
               int var21 = var18[5] << 8;
               boolean var22 = var20 - Actor.player.xFixed > -(viewWidth << 8);
               if (Actor.encounterZoneActor != null) {
                  int var23 = Actor.player.xFixed - (viewWidth << 8);
                  var22 = var20 > (Actor.encounterZoneActor.params[0] < var23 ? Actor.encounterZoneActor.params[0] : var23);
               }

               while (var22) {
                  if (var18[2] != 106
                     && var21 - Actor.player.yFixed > -(viewHeight << 8)
                     && var21 - Actor.player.yFixed < viewHeight << 8
                     && (var18[0] & 4) == 0
                     && (var18[0] & 2) == 0) {
                     Actor spawned = instantiateLevelActor(var14, var18);
                     spawned = null;
                  }

                  if (--var14 < 0) {
                     break;
                  }

                  if ((var18 = params[var14]) != null) {
                     var20 = var18[4] << 8;
                     var21 = var18[5] << 8;
                  }

                  var22 = var20 - Actor.player.xFixed > -(viewWidth << 8);
                  if (Actor.encounterZoneActor != null) {
                     int var25 = Actor.player.xFixed - (viewWidth << 8);
                     var22 = var20 > (Actor.encounterZoneActor.params[0] < var25 ? Actor.encounterZoneActor.params[0] : var25);
                  }
               }

               int var26 = var16;
               short[] var27;
               int var28 = (var27 = params[var26])[4] << 8;
               int var29 = var27[5] << 8;
               boolean var30 = var28 - Actor.player.xFixed < viewWidth << 8;
               if (Actor.encounterZoneActor != null) {
                  int var31 = Actor.player.xFixed + (viewWidth << 8);
                  var30 = var28 < (Actor.encounterZoneActor.params[2] > var31 ? Actor.encounterZoneActor.params[2] : var31);
               }

               while (var30) {
                  if (var27[2] != 106
                     && var29 - Actor.player.yFixed > -(viewHeight << 8)
                     && var29 - Actor.player.yFixed < viewHeight << 8
                     && (var27[0] & 4) == 0
                     && (var27[0] & 2) == 0) {
                     Actor spawned = instantiateLevelActor(var26, var27);
                     spawned = null;
                  }

                  if (++var26 > count - 1) {
                     break label345;
                  }

                  if ((var27 = params[var26]) != null) {
                     var28 = var27[4] << 8;
                     var29 = var27[5] << 8;
                  }

                  var30 = var28 - Actor.player.xFixed < viewWidth << 8;
                  if (Actor.encounterZoneActor != null) {
                     int var33 = Actor.player.xFixed + (viewWidth << 8);
                     var30 = var28 < (Actor.encounterZoneActor.params[2] > var33 ? Actor.encounterZoneActor.params[2] : var33);
                  }
               }
               break;
            }
         } else {
            var14++;
         }
      } while (var15 < count);
   }

   private static void updateActorListsAndActors() {
      updateActorLists();
   }

   /** Rebuilds the draw and update lists, spawning nearby actors, then updates and animates the active ones. Inlined by the original's optimizer. */
   private static void updateActorLists() {
      try {
         actorDrawCount = 0;
         activeActorCount = 0;
         if (taskRunning) {
            if (taskSkipEnabled && isKeyMaskActive(32768, true)) {
               skipLevelTask();
               clearKeyMask(-1);
            } else {
               for (int var0 = 39; var0 >= 0; var0--) {
                  Actor var1;
                  if ((var1 = taskActors[var0]) != null) {
                     var1.updateVisibility();
                     if (shouldDrawActor(var1)) {
                        insertActorInDrawOrder(var1);
                     }
                  }
               }
            }
         }

         if (GameLib.frameCount % actorScanFrameInterval == 0) {
            if (regionActorCount > 0) {
               for (int var3 = 0; var3 < regionActorCount; var3++) {
                  short[] var4;
                  if ((var4 = regionActorParams[var3]) != null) {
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
                        spawnLevelActor(var4);
                     }
                  }
               }
            }

            scanLevelActors(levelActorParams, levelActorParamCount);

            if (dynamicActorCount > 0) {
               for (int var34 = 0; var34 < 30; var34++) {
                  short[] var35;
                  if ((var35 = dynamicActorParams[var34]) != null) {
                     int var36 = var35[4] << 8;
                     int var37 = var35[5] << 8;
                     if (var36 - Actor.player.xFixed < viewWidth << 8
                        && var37 - Actor.player.yFixed > -(viewHeight << 8)
                        && var37 - Actor.player.yFixed < viewHeight << 8
                        && (var35[0] & 4) == 0
                        && (var35[0] & 2) == 0) {
                        instantiateLevelActor(var34, var35);
                     }
                  }
               }
            }

            insertActorInDrawOrder(Actor.player);
            addActiveActor(Actor.player);

            for (int var38 = 0; var38 < levelActorCount; var38++) {
               Actor var39;
               if ((var39 = levelActors[var38]) != null && var39 != Actor.player) {
                  var39.updateVisibility();
                  if (var39.type == 1073741824 || var39.type == 49 || var39.type == 58 || var39.type == 37 && var39.params[2] == 3) {
                     var39.visibilityFlags |= 1;
                     var39.visibilityFlags |= 2;
                  }

                  if (shouldDrawActor(var39)) {
                     insertActorInDrawOrder(var39);
                  }

                  if ((var39.drawFlags & 262144) == 0
                     && (
                        shouldUpdateActor(var39)
                           || var39 == Actor.bossActor
                           || var39 == activeCameraRegionActor
                           || var39 == Actor.bossAuxiliaryActor
                           || var39.type == 40
                           || var39.type == 65543 && var39.params[2] == 1
                           || var39.type == 45 && var39.stateFrameCounter > 0
                     )) {
                     if (var39 == Actor.bossActor
                        || var39 == activeCameraRegionActor
                        || var39 == Actor.bossAuxiliaryActor
                        || var39.type == 40
                        || var39.type == 65543 && var39.params[2] == 1
                        || var39.type == 45 && var39.stateFrameCounter > 0) {
                        var39.visibilityFlags |= 2;
                     }

                     addActiveActor(var39);
                  }
               }
            }
         }

         for (int var40 = 0; var40 < activeActorCount; var40++) {
            Actor var41;
            if ((var41 = activeActors[var40]).type != Integer.MIN_VALUE) {
               var41.updateActor();
            }
         }

         for (int var42 = 0; var42 < activeActorCount; var42++) {
            Actor var43;
            if ((var43 = activeActors[var42]).type == Integer.MIN_VALUE) {
               var43.updateActor();
            }
         }

         for (int var44 = 0; var44 < activeActorCount; var44++) {
            if ((activeActors[var44] != Actor.player || activeActors[var44].state != 7)
               && activeActors[var44].type != 42
               && activeActors[var44].type != 43
               && activeActors[var44].type != 47
               && activeActors[var44].type != 57) {
               activeActors[var44].advanceAnimation(GameLib.frameDeltaMs);
            }
         }

         switch (screenOverlayState) {
            case 3:
               if (screenOverlayAmount > 0) {
                  screenOverlayAmount--;
               } else {
                  screenOverlayState = 0;
               }
               break;
            case 2:
               if (screenOverlayAmount < 60) {
                  screenOverlayAmount++;
               } else {
                  screenOverlayState = 1;
               }
         }
      } catch (Exception var46) {
         var46.printStackTrace();
      }
   }

   private static int clampInt(int var0, int var1, int var2) {
      return Math.min(Math.max(var0, var1), var2);
   }

   private static int getSmoothedCameraDelta(int var0) {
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

   /**
    * MATCHING AID (not original code): does nothing for the 0 it is called with; the check only
    * stops the optimizer from dropping the argument as unused. Gameloft's optimizer kept an unused
    * constant 0 at the start of updateFollowCamera, but our ProGuard replay would delete it; passing
    * it to this method keeps it, so the bytecode matches. Behavior is unaffected and the optimizer
    * removes the call.
    */
   private static void ignoreInt(int value) {
      if (value != 0) {
         throw new IllegalArgumentException();
      }
   }

   /** Tells whether none of the keys in a mask is newly pressed (or held). Inlined by the original's optimizer. */
   private static boolean isKeyMaskUp(int mask, boolean pressed) {
      if (pressed) {
          if ((mask & keysPressed) == 0) {
              return true;
          } else {
              return false;
          }
      } else {
          if ((mask & keysHeld) == 0) {
              return true;
          } else {
              return false;
          }
      }
   }

   private static void updateFollowCamera(boolean var0) {
      byte var1 = 32;
      ignoreInt(0);
      int var3 = Actor.player.yFixed;
      int var4;
      if (cameraCatchupXFixed8 == 0) {
         cameraCatchupXFixed8 = 0;
         if (Actor.playerLinkActor != null
            && Actor.playerLinkActor.state != 0
            && GameLib.abs(Actor.player.xFixed - Actor.playerLinkActor.xFixed) > GameLib.getScreenWidth() / 5 << 8) {
            var4 = Actor.player.xFixed / 5 + (Actor.playerLinkActor.xFixed << 2) / 5;
            var3 = (Actor.player.yFixed >> 1) + (Actor.playerLinkActor.yFixed >> 1);
         } else {
            var4 = Actor.player.xFixed;
         }
      } else {
         startCameraShake(0, 3, 4);
         if ((cameraCatchupElapsedMs = cameraCatchupElapsedMs + GameLib.frameDeltaMs) > 3 * GameLib.frameDeltaMs) {
            if (cameraCatchupXFixed8 - Actor.player.xFixed < 0) {
               cameraCatchupXFixed8 = cameraCatchupXFixed8 + Actor.player.velX + 6656;
            }

            if (cameraCatchupXFixed8 - Actor.player.xFixed > 0) {
               cameraCatchupXFixed8 = cameraCatchupXFixed8 + Actor.player.velX - 6656;
            }
         }

         var4 = Actor.player.xFixed;
         if (Math.abs(cameraCatchupXFixed8 - Actor.player.xFixed) <= 6656 && cameraCatchupElapsedMs > 3 * GameLib.frameDeltaMs) {
            cameraCatchupXFixed8 = 0;
         }
      }

      if (isKeyMaskUp(16416, true)) {
         cameraCatchupLatched = false;
      }

      int var7;
      if (Actor.player.state == 2) {
         if (Actor.player.params[0] < 0) {
            var1 = -32;
         }

         var7 = var1 * Actor.player.pathSpeedFixed / 5120;
      } else {
         if ((Actor.player.drawFlags & 1) != 0) {
            var1 = -32;
         }

         var7 = var1 * Math.abs(Actor.player.velX) / 5120;
      }

      if (cameraLeadX != var7) {
         if (cameraLeadX < var7) {
            cameraLeadX += 4;
         }

         if (cameraLeadX > var7) {
            cameraLeadX -= 4;
         }

         if (Math.abs(cameraLeadX - var7) <= 4) {
            cameraLeadX = var7;
         }
      }

      int var8 = (var4 >> 8) - (viewWidth >> 1) + cameraLeadX + cameraShakeOffsetX;
      int var9 = (var3 >> 8) - (viewHeight << 1) / 3 + cameraShakeOffsetY;
      if (isAlternateModeStage(levelIndex) && (Actor.player.getAnim() == 239 || Actor.player.getAnim() == 240)) {
         var9 += Actor.player.bbox[3] - Actor.player.bbox[1] >> 8;
      }

      if ((
            isAlternateModeStage(levelIndex)
               || hasStageFlag512(levelIndex)
                  && Actor.bossActor != null
                  && Actor.bossActor.state != 15
                  && Actor.bossActor.state != 14
                  && Actor.bossActor.state != 16
                  && Actor.bossActor.state != 19
                  && Actor.bossActor.state != 28
               || Actor.X-- > 0
         )
         && !var0) {
         int var10 = clampInt(var8, cameraMinX, cameraMaxX);
         cameraX = cameraX + getSmoothedCameraDelta(var10 - cameraX);
         int var11 = clampInt(var9, cameraMinY, cameraMaxY);
         cameraY = cameraY + getSmoothedCameraDelta(var11 - cameraY);
      } else {
         cameraX = var8;
         cameraY = var9;
      }

      if (cameraX > cameraMaxX) {
         cameraX = cameraMaxX;
      }

      if (cameraY > cameraMaxY) {
         cameraY = cameraMaxY;
      }

      if (cameraX < cameraMinX) {
         cameraX = cameraMinX;
      }

      if (cameraY < cameraMinY) {
         cameraY = cameraMinY;
      }
   }

   public static void startCameraShake(int var0, int var1, int var2) {
      cameraShakeElapsedMs = 0;
      cameraShakeDurationMs = var2 * GameLib.frameDeltaMs;
      cameraShakeAmplitudeX = var0;
      cameraShakeAmplitudeY = var1;
   }

   protected final void keyPressed(int var1) {
      rawKeyMask = rawKeyMask | mapKeyCodeToMask(var1);
   }

   protected final void keyRepeated(int var1) {
   }

   protected final void keyReleased(int var1) {
      debugKeyHistory[debugKeyHistoryIndex] = var1 - 48;
      if (var1 == 35) {
         debugCodeSubmitPending = true;
      }

      if (++debugKeyHistoryIndex >= debugKeyHistory.length) {
         debugKeyHistoryIndex = 0;
      }

      int var3 = mapKeyCodeToMask(var1);
      if ((keysPressed & var3) != 0) {
         rawKeyMask &= ~var3;
         return;
      } else {
         releasedBeforeFrameMask |= var3;
      }
   }

   private static int mapKeyCodeToMask(int var0) {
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

   public static boolean hasNewKeyInput(boolean var0) {
      if (keysHeld != 0) {
          return true;
      } else {
          return false;
      }
   }

   public static boolean isKeyMaskActive(int var0, boolean var1) {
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

   public static void clearKeyMask(int var0) {
      keysPressed &= ~var0;
      keysHeld &= ~var0;
      rawKeyMask &= ~var0;
   }

   private static void addRawPathSegment(int[] var0) {
      if (rawPathSegmentRecords == null) {
         rawPathSegmentRecords = new int[600][];
         rawPathSegmentCount = 0;
      }

      if (rawPathSegmentCount < rawPathSegmentRecords.length) {
         rawPathSegmentRecords[rawPathSegmentCount++] = var0;
         return;
      } else {
         System.out.println("_segment_raw_data out of index!! ");
      }
   }

   private static void buildPathSegments() {
      for (int var0 = 0; var0 < rawPathSegmentCount; var0++) {
         if (rawPathSegmentRecords[var0][5] != -1) {
            int var1 = -1;

            for (int var2 = 0; var2 < rawPathSegmentCount; var2++) {
               if (rawPathSegmentRecords[var2][0] == rawPathSegmentRecords[var0][5]) {
                  var1 = var2;
                  break;
               }
            }

            rawPathSegmentRecords[var0][5] = var1;
         }
      }

      for (int var3 = 0; var3 < rawPathSegmentCount; var3++) {
         if (rawPathSegmentRecords[var3][1] == 0) {
            int var4 = 0;
            int var6 = 0;

            for (var6 = var3; rawPathSegmentRecords[var6][5] != -1; var6 = rawPathSegmentRecords[var6][5]) {
               var4++;
            }

            int var8 = 6 + (var4 << 1) + (var4 - 1) + (var4 - 1);
            Actor.pathData[Actor.pathCount] = new int[var8];
            int[] var9;
            (var9 = Actor.pathData[Actor.pathCount])[0] = rawPathSegmentRecords[var3][2];
            var9[1] = var4 - 1;
            int var10 = 6;
            int var11 = rawPathSegmentRecords[var3][5];

            for (int var12 = 0; var12 < var4; var12++) {
               var9[var10++] = rawPathSegmentRecords[var11][3] << 8;
               var9[var10++] = rawPathSegmentRecords[var11][4] << 8;
               var11 = rawPathSegmentRecords[var11][5];
            }

            for (int var13 = rawPathSegmentRecords[var3][5]; var13 != -1 && rawPathSegmentRecords[var13][5] != -1; var13 = rawPathSegmentRecords[var13][5]) {
               int var14;
               if ((var14 = rawPathSegmentRecords[var13][5]) != -1) {
                  int var15 = rawPathSegmentRecords[var13][3];
                  int var16 = rawPathSegmentRecords[var13][4];
                  int var17 = rawPathSegmentRecords[var14][3];
                  int var18 = rawPathSegmentRecords[var14][4];
                  var9[var10++] = Actor.approxDistance(var15 - var17, var16 - var18) << 8;
               }
            }

            int var19;
            if ((var19 = rawPathSegmentRecords[var3][5]) != -1) {
               while (rawPathSegmentRecords[var19][5] != -1) {
                  var9[var10++] = rawPathSegmentRecords[var19][2];
                  var19 = rawPathSegmentRecords[var19][5];
               }

               int var20 = Actor.pathCount;
               int[] var21;
               (var21 = Actor.pathData[var20])[2] = Integer.MAX_VALUE;
               var21[3] = Integer.MAX_VALUE;
               var21[4] = 0;
               var21[5] = 0;
               int var22 = Actor.getPathSegmentCount(var20);

               for (int var23 = 6; var23 < (var22 << 1) + 2 + 6; var23 += 2) {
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
               Actor.pathCount++;
            }
         }
      }

      rawPathSegmentRecords = null;
      rawPathSegmentCount = 0;
   }

   static final int findContainingLevelRegion(Actor var0) {
      for (int var1 = 0; var1 < levelRegionRectCount; var1++) {
         if (Actor.pointInRect(var0.xFixed, var0.yFixed, levelRegionRects[var1])) {
            return var1;
         }
      }

      return -1;
   }

   private static void updateDebugInputAndOverlay() {
      if (debugCodeSubmitPending) {
         debugCodeInput = "";

         for (int var0 = 0; var0 < debugKeyHistoryIndex - 1; var0++) {
            debugCodeInput = debugCodeInput + Integer.toString(debugKeyHistory[var0]);
         }

         debugKeyHistoryIndex = 0;
         debugCodeSubmitPending = false;
      }

      for (int var1 = 0; var1 < debugCodeStrings.length; var1++) {
         if (debugCodeInput.equals(debugCodeStrings[var1])) {
            debugFlags ^= 1 << var1;
            debugCodeInput = "";
         }
      }

      if (isDebugFlagSet(2)) {
         Graphics var2;
         (var2 = GameLib.graphics).setColor(0);
         var2.fillRect(0, 0, viewWidth, 24);
         var2.setColor(16711680);
         int var3 = Math.max(1, GameLib.frameDeltaMs);
         var2.drawString("fps: " + (1000 / var3 + (1000 % var3 >= var3 / 2 ? 1 : 0)), 2, 2, 0);
      }

      if (isDebugFlagSet(3)) {
         Graphics var4 = GameLib.graphics;
         long var5 = Runtime.getRuntime().totalMemory() / 1024L;
         long var7 = Runtime.getRuntime().freeMemory() / 1024L;
         var4.drawString("U:" + (var5 - var7) + " T:" + var5 + " F:" + var7, viewWidth - 2, 2, 24);
      }
   }

   public static final boolean isDebugFlagSet(int var0) {
      if ((debugFlags & 1 << var0) != 0) {
          return true;
      } else {
          return false;
      }
   }

   public static void saveCheckpointState() {
      savedLevelIndex = levelIndex;
      savedPlayerState = Actor.player.saveState();

      for (int var0 = 0; var0 < 360; var0++) {
         if (levelActorParams[var0] != null && (levelActorParams[var0][0] & 4) != 0) {
            savedActorRemovedFlags[var0] = 1;
         }
      }

      savedCameraState = null;
      (savedCameraState = new int[9])[0] = cameraMode;
      savedCameraState[1] = cameraX;
      savedCameraState[2] = cameraY;
      savedCameraState[3] = ae;
      savedCameraState[4] = af;
      savedCameraState[6] = cameraMaxX;
      savedCameraState[8] = cameraMaxY;
      savedCameraState[5] = cameraMinX;
      savedCameraState[7] = cameraMinY;
      playGameSound(1, -1, false);
   }

   static void clearActiveCameraRegion() {
      if (activeCameraRegionActor != null) {
         activeCameraRegionActor.state = 0;
         activeCameraRegionActor.resetCameraBounds();
         activeCameraRegionActor = null;
      }

      cameraCatchupXFixed8 = 0;
   }

   private static void clearActorTables() {
      activeActors = new Actor[30];
      activeActorCount = 0;
      actorDrawList = new Actor[25];
      actorDrawCount = 0;
      levelActors = null;
      levelActorCount = 0;
      levelActorParams = null;
      savedActorRemovedFlags = null;
      levelActorParamCount = 0;
      actorPool = null;
      usedActorSlot = null;
      regionActorCount = 0;
      regionActorParams = null;
   }

   /** Removes the level actors after the player (keeping the player's linked actor). Inlined by the original's optimizer. */
   private static void removeActorsAbovePlayer() {
      int index = levelActorCount;

      while (levelActors[index - 1] != Actor.player) {
         try {
            if (levelActors[index - 1] == Actor.playerLinkActor) {
               index--;
               continue;
            }

            removeLevelActor(levelActors[index - 1]);
            index--;
         } catch (Exception e) {
            e.printStackTrace();
            break;
         }
      }
   }

   static void restartLevelState(int var0) {
      hudBackgroundDirty = true;
      hudValuesDirty = true;
      if (taskRunning) {
         skipLevelTask();
      }

      if (var0 == 0) {
         clearActorTables();
         clearActiveCameraRegion();
         Actor.clearStaticActors();
         parseLevelActorData(levelActorData);
         sortActorParamsByX(0);
         saveCheckpointState();
         levelDrawWarmupCounter = 0;
      } else if (var0 == 1) {
         removeActorsAbovePlayer();

         activeCameraRegionActor = null;
         Actor.encounterZoneActor = null;
         if (savedLevelIndex == levelIndex) {
            if (Actor.player != null && savedPlayerState != null) {
               Actor.player.loadState(savedPlayerState);
               Actor.player.params[20] = 20000;
               Actor.player.state = 0;
               Actor.player.stateArg = 0;
               Actor.player.setAnim(0, 0);
               Actor.player.tileCollisionResults = new byte[3][8];
            }

            if (Actor.updatedDynamicSlot != -1) {
               levelActorParams[Actor.updatedDynamicSlot][8] = 0;
            }

            for (int var3 = 0; var3 < 360; var3++) {
               short[] var4;
               if (levelActorParams[var3] != null && ((var4 = levelActorParams[var3])[0] & 4) != 0 && savedActorRemovedFlags[var3] == 0) {
                  var4[0] &= -5;
               }
            }

            for (int var5 = 0; var5 < 10; var5++) {
               if (regionActorParams[var5] != null) {
                  short[] var6;
                  (var6 = regionActorParams[var5])[0] = 0;
               }
            }

            if (savedCameraState == null) {
               System.out.println("error _savedParam = null");
            } else {
               cameraMode = savedCameraState[0];
               cameraX = savedCameraState[1];
               cameraY = savedCameraState[2];
               ae = savedCameraState[3];
               af = savedCameraState[4];
               cameraMaxX = savedCameraState[6];
               cameraMaxY = savedCameraState[8];
               cameraMinX = savedCameraState[5];
               cameraMinY = savedCameraState[7];
            }
         }
      }

      updateActorListsAndActors();
      Player.clearInputBlock();
      updateFollowCamera(true);
      actorScanFrameInterval = 1;
      stopPrimarySound(0);
      releasePrimarySound(0);
   }

   static boolean startLevelTask(int var0) {
      String var1 = "StartTask(" + var0 + ")";
      System.out.println(var1);
      if (!taskRunning) {
         taskRunning = true;
         taskFastForward = false;
      }

      if (var0 < 0) {
         taskScanIndex = -1;
         taskCameraTargetXFixed8 = 0;
         taskCameraTargetYFixed8 = 0;
         taskCameraMoveFrames = 0;
         return false;
      } else {
         taskScanIndex = 0;
         taskStartOffset = 1;

         for (taskEndOffset = GameLib.readShortLE(levelTaskData, taskStartOffset);
            taskScanIndex < var0;
            taskEndOffset = GameLib.readShortLE(levelTaskData, taskStartOffset)
         ) {
            taskScanIndex++;
            taskStartOffset += 2 + taskEndOffset;
         }

         taskStartOffset += 2;
         String var2 = "TaskLength: " + taskEndOffset + " bytes";
         System.out.println(var2);
         taskEndOffset = taskEndOffset + taskStartOffset;
         taskInstructionOffset = taskStartOffset;
         taskInstructionCount = 0;
         taskWaitFrames = 0;
         taskCameraTargetXFixed8 = 0;
         taskCameraTargetYFixed8 = 0;
         taskCameraMoveFrames = 0;
         taskActors = new Actor[40];
         taskAnimationBases = new int[32];
         taskCameraXFixed8 = cameraX << 8;
         taskCameraYFixed8 = cameraY << 8;
         taskSkipEnabled = false;
         return true;
      }
   }

   static void stopLevelTask() {
      if (!taskRunning) {
          return;
      }
      String var0 = "StopTask()";
      System.out.println(var0);
      taskRunning = false;
      hudBackgroundDirty = true;
      hudValuesDirty = true;
      taskActors = null;
      taskAnimationBases = null;
      taskSkipEnabled = false;
      cameraMode = 0;
   }

   private static void skipLevelTask() {
      taskFastForward = true;

      do {
         hudBackgroundDirty = true;
         hudValuesDirty = true;
         stepLevelTask();

         for (int var0 = 39; var0 >= 0; var0--) {
            Actor var1;
            if ((var1 = taskActors[var0]) != null) {
               var1.advanceAnimation(GameLib.frameDeltaMs);
            }
         }
      } while (taskInstructionOffset < taskEndOffset && taskInstructionCount != 0);

      if (taskFastForward && taskDialogActor != null) {
         removeActorPermanently(taskDialogActor);
         taskDialogActor = null;
      }

      stopLevelTask();
   }

   /** Runs a task script event. Inlined by the original's optimizer. */
   private static void triggerTaskEvent(int group, int event) {
      String var52 = "TriggerEvent(" + group + ", " + event + ")...";
      System.out.println(var52);
      if (group == 0) {
         switch (event) {
            case 0:
               Player.disabledKeyMask = 0;
               Player.disabledKeyFramesRemaining = 0;
               break;
            case 1:
               Player.disabledKeyMask = 294910;
               Player.disabledKeyFramesRemaining = -1;
               clearKeyMask(-1);
               Actor.player.setFacingRelativeSpeed(0, true);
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
               Player.disabledKeyMask = 0;
               Actor.player.drawFlags &= -8388609;
               break;
            case 5:
               Actor.player.freezeControlUpdate();
               break;
            case 6:
               Actor.player.resumeControlUpdate();
         }
      } else if (group == 4) {
         switch (event) {
            case 0:
               letterboxState = 0;
               letterboxTargetHeight = 0;
               letterboxBarHeight = 0;
               break;
            case 4:
               letterboxTargetHeight = 16;
               letterboxState = 4;
               letterboxBarHeight = 16;
               break;
            case 1:
               letterboxTargetHeight = 70;
               letterboxState = 1;
               letterboxBarHeight = 70;
               break;
            case 5:
               letterboxTargetHeight = 16;
               letterboxState = 5;
               break;
            case 2:
               letterboxTargetHeight = 70;
               letterboxState = 2;
               break;
            case 6:
               letterboxTargetHeight = 16;
               letterboxState = 3;
               break;
            case 3:
               letterboxTargetHeight = 70;
               letterboxState = 3;
               break;
         }
      } else if (group == 3) {
         setSoftKeyLabels(-1, -1, true);
         hudValuesDirty = true;
         hudBackgroundDirty = true;
         Actor var54;
         if ((var54 = findLevelActorById(event)) != null) {
            var54.activate();
         }
      } else if (group == 6) {
         Actor var56;
         if ((var56 = findLevelActorById(event)) != null) {
            var56.deactivate();
         }
      } else if (group == 12) {
         screenOverlayState = 1;
         screenOverlayAmount = 80;
      } else if (group == 13) {
         screenOverlayState = 3;
      } else if (group == 14) {
         screenOverlayState = 2;
      } else if (group == 2) {
         cameraMode = event;
         cameraLeadX = 0;
         hudBackgroundDirty = true;
         hudValuesDirty = true;
      } else if (group == 10) {
         Player.moveToTaskActorPosition(event);
      } else if (group == 21) {
         Actor.positionBossAtMarker(event);
      } else if (group == 19) {
         if (event == 0) {
            taskSkipEnabled = false;
            setSoftKeyLabels(-1, -1, true);
         } else if (event == 1) {
            taskSkipEnabled = true;
            setSoftKeyLabels(-1, 154, true);
         }
      } else if (group == 18) {
         if (event == 0) {
            Actor.player.params[19] = 1;
         } else if (event == 1) {
            Actor.player.params[19] = 0;
         }
      } else if (group == 7) {
         Actor var58;
         if ((var58 = findLevelActorById(event)) != null) {
            removeActorPermanently(var58);
         }
      } else if (group == 20) {
         if (event == 0) {
            pausePlayerMeterDrain = false;
         } else if (event == 1) {
            hudValuesDirty = true;
            hudBackgroundDirty = true;
            pausePlayerMeterDrain = true;
         }
      } else if (group == 22) {
         startCameraShake(0, 3, event);
      } else if (group == 23) {
         Actor.player.forceBackwardInputForFrames(event);
      } else if (group == 24) {
         showTaskDialog(1, event);
      } else if (group == 25) {
         showTaskDialog(2, event);
      } else if (group == 31) {
         showTaskDialog(3, event);
      } else if (group == 26) {
         taskDialogWaitFrames = taskWaitFrames = event;
         taskDialogWaiting = true;
      } else if (group == 27) {
         if (taskDialogActor != null) {
            taskDialogActorLeaving = true;
            taskDialogActor.velX = -taskDialogActor.velX;
            taskDialogActor.velY = -taskDialogActor.velY;
            taskDialogActorFrames = 0;
            taskWaitFrames = taskDialogWaitFrames;
            taskDialogWaiting = true;
            taskDialogVisible = true;
         } else {
            taskDialogVisible = false;
         }
      }
   }

   private static void stepLevelTask() {
      if (taskInstructionOffset == taskEndOffset && taskWaitFrames == 0) {
         stopLevelTask();
         return;
      } else {
         if (taskCameraMoveFrames > 0) {
            taskCameraXFixed8 = ((taskCameraMoveFrames - 1) * taskCameraXFixed8 + taskCameraTargetXFixed8) / taskCameraMoveFrames;
            taskCameraYFixed8 = ((taskCameraMoveFrames - 1) * taskCameraYFixed8 + taskCameraTargetYFixed8) / taskCameraMoveFrames;
            taskCameraMoveFrames--;
         }

         for (int var0 = 0; var0 < 40; var0++) {
            Actor var1;
            if ((var1 = taskActors[var0]) != null && (var1.drawFlags & 536870912) == 0) {
               var1.advanceAnimation(GameLib.frameDeltaMs);
               var1.applyParamDisplacement();
               if ((var1.drawFlags & 134217728) != 0 && var1.hasAnimationCompleted()) {
                  var1.moveWithCollisionChecks();
                  var1.aframeOffsetXFixed = 0;
                  var1.aframeOffsetYFixed = 0;
               }
            }
         }

         endOfScript: {
            do {
               if (taskDialogWaiting && taskWaitFrames <= 0 && taskDialogVisible && !taskFastForward) {
                  taskWaitFrames = taskDialogWaitFrames;
               }

               if (taskWaitFrames > 0) {
                  taskWaitFrames--;
                  return;
               }

               if (taskDialogWaiting) {
                  taskDialogWaiting = false;
                  taskDialogVisible = false;
               }

               if (taskInstructionOffset >= taskEndOffset) {
                  break endOfScript;
               }

               int var2 = taskInstructionOffset;
               byte var3 = levelTaskData[taskInstructionOffset++];
               taskInstructionCount++;
               switch (var3) {
                  case 11:
                     short var4 = GameLib.readShortLE(levelTaskData, taskInstructionOffset);
                     taskInstructionOffset += 2;
                     short var5 = GameLib.readShortLE(levelTaskData, taskInstructionOffset);
                     taskInstructionOffset += 2;
                     int var6 = levelTaskData[taskInstructionOffset++] & 255;
                     String var7 = "Camera.MoveTo(" + var4 + ", " + var5 + ", " + var6 + ");";
                     System.out.println(var7);
                     taskCameraTargetXFixed8 = var4 << 8;
                     taskCameraTargetYFixed8 = var5 << 8;
                     if (var6 == 0) {
                        taskCameraXFixed8 = taskCameraTargetXFixed8;
                        taskCameraYFixed8 = taskCameraTargetYFixed8;
                     }

                     taskCameraMoveFrames = var6;
                     break;
                  case 21:
                     int var8 = levelTaskData[taskInstructionOffset++] & 255;
                     int var9 = levelTaskData[taskInstructionOffset++] & 255;
                     int var10 = levelTaskData[taskInstructionOffset++] & 255;
                     short var11 = GameLib.readShortLE(levelTaskData, taskInstructionOffset);
                     taskInstructionOffset += 2;
                     short var12 = GameLib.readShortLE(levelTaskData, taskInstructionOffset);
                     taskInstructionOffset += 2;
                     int var13 = levelTaskData[taskInstructionOffset++] & 255;
                     String var14 = "Sprite[" + var8 + "].New(" + var9 + ", " + var10 + ", " + var11 + ", " + var12 + ", " + var13 + ");";
                     System.out.println(var14);
                     taskActors[var8] = new Actor(var10, var11, var12, var13);
                     break;
                  case 22:
                     int var15 = levelTaskData[taskInstructionOffset++] & 255;
                     String var16 = "Sprite[" + var15 + "].Delete();";
                     System.out.println(var16);
                     taskActors[var15] = null;
                     break;
                  case 23:
                     int var17 = levelTaskData[taskInstructionOffset++] & 255;
                     int var18 = GameLib.readIntLE(levelTaskData, taskInstructionOffset);
                     taskInstructionOffset += 4;
                     String var19 = "Sprite[" + var17 + "].AddFlags(0x" + Integer.toHexString(var18) + ");";
                     System.out.println(var19);
                     taskActors[var17].drawFlags |= var18;
                     break;
                  case 24:
                     int var20 = levelTaskData[taskInstructionOffset++] & 255;
                     int var21 = GameLib.readIntLE(levelTaskData, taskInstructionOffset);
                     taskInstructionOffset += 4;
                     String var22 = "Sprite[" + var20 + "].RemoveFlags(0x" + Integer.toHexString(var21) + ");";
                     System.out.println(var22);
                     taskActors[var20].drawFlags &= ~var21;
                     break;
                  case 25:
                     int var23 = levelTaskData[taskInstructionOffset++] & 255;
                     int var24;
                     if ((var24 = levelTaskData[taskInstructionOffset++] & 255) == 255) {
                        var24 = -1;
                     }

                     int var25;
                     if ((var25 = levelTaskData[taskInstructionOffset++] & 255) == 255) {
                        var25 = -1;
                     }

                     String var26 = "Sprite[" + var23 + "].SetModule(" + var24 + ", " + var25 + ");";
                     System.out.println(var26);
                     if (var24 >= 0 || var25 >= 0) {
                        ((Entity)taskActors[var23]).setAnim(var24, 0);
                        taskActors[var23].setAFrame(var25);
                        taskActors[var23].aframeTimer = -1;
                     } else {
                        taskActors[var23].aframeTimer = 0;
                     }
                     break;
                  case 26:
                     int var27 = levelTaskData[taskInstructionOffset++] & 255;
                     int var28 = levelTaskData[taskInstructionOffset++] & 255;
                     String var29 = "Sprite[" + var27 + "].SetAnim(" + var28 + ");";
                     System.out.println(var29);
                     taskActors[var27].setAnim(var28, 0);
                     break;
                  case 27:
                     int var30 = levelTaskData[taskInstructionOffset++] & 255;
                     int var31 = levelTaskData[taskInstructionOffset++] & 255;
                     int var32 = levelTaskData[taskInstructionOffset++] & 255;
                     String var33 = "Sprite[" + var30 + "].SetAnimEx(" + var31 + ", " + var32 + ");";
                     System.out.println(var33);
                     taskActors[var30].setAnim(var31 + taskAnimationBases[var32], 0);
                     break;
                  case 29:
                     int var34 = levelTaskData[taskInstructionOffset++] & 255;
                     String var35 = "Sprite[" + var34 + "].ApplyAnimOff();";
                     System.out.println(var35);
                     taskActors[var34].moveWithCollisionChecks();
                     break;
                  case 30:
                     int var36 = levelTaskData[taskInstructionOffset++] & 255;
                     short var37 = GameLib.readShortLE(levelTaskData, taskInstructionOffset);
                     taskInstructionOffset += 2;
                     short var38 = GameLib.readShortLE(levelTaskData, taskInstructionOffset);
                     taskInstructionOffset += 2;
                     String var39 = "Sprite[" + var36 + "].SetPos(" + var37 + ", " + var38 + ");";
                     System.out.println(var39);
                     taskActors[var36].xFixed = var37 << 8;
                     taskActors[var36].yFixed = var38 << 8;
                     break;
                  case 33:
                     int var40 = levelTaskData[taskInstructionOffset++] & 255;
                     int var41 = levelTaskData[taskInstructionOffset++] & 255;
                     String var42 = "Sprite[" + var40 + "].SetPalette(" + var41 + ");";
                     System.out.println(var42);
                     taskActors[var40].stateArg = var41;
                     break;
                  case 41:
                     int var43 = levelTaskData[taskInstructionOffset++] & 255;
                     String var44 = "WaitEndAnim(" + var43 + ");";
                     System.out.println(var44);
                     if (!taskActors[var43].hasAnimationCompleted() && !taskFastForward) {
                        taskInstructionOffset = var2;
                        taskInstructionCount--;
                        return;
                     }
                     break;
                  case 42:
                     int var45 = levelTaskData[taskInstructionOffset++] & 255;
                     String var46 = "Wait(" + var45 + ");";
                     System.out.println(var46);
                     taskWaitFrames = var45;
                     break;
                  case 43:
                     int var47 = levelTaskData[taskInstructionOffset++] & 255;
                     int var48 = levelTaskData[taskInstructionOffset++] & 255;
                     String var49 = "Event(" + var47 + ", " + var48 + ");";
                     System.out.println(var49);
                     triggerTaskEvent(var47, var48);
                     break;
                  case 46:
                     int var59 = levelTaskData[taskInstructionOffset++] & 255;
                     int var60 = levelTaskData[taskInstructionOffset++] & 255;
                     String var61 = "SetAnimBase(" + var59 + ", " + var60 + ");";
                     System.out.println(var61);
                     taskAnimationBases[var59] = var60;
                     break;
                  case 31:
                     int var62 = levelTaskData[taskInstructionOffset++] & 255;
                     short var63 = GameLib.readShortLE(levelTaskData, taskInstructionOffset);
                     taskInstructionOffset += 2;
                     short var64 = GameLib.readShortLE(levelTaskData, taskInstructionOffset);
                     taskInstructionOffset += 2;
                     if (taskActors[var62].params == null) {
                        taskActors[var62].params = new int[2];
                     }

                     taskActors[var62].params[0] = var63 << 8;
                     taskActors[var62].params[1] = var64 << 8;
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
                     String var65 = "ERROR !!! (Instr: " + taskInstructionCount + ",  OpCodePos: " + taskInstructionOffset + "/" + taskEndOffset + ")";
                     System.out.println(var65);
                     break;
               }
            } while (taskInstructionOffset != taskEndOffset);

            String var66 = "--- END ---";
            System.out.println(var66);
            return;
         }
      }
   }

   private static void showTaskDialog(int var0, int var1) {
      dialogSpeakerSlot = var0;
      dialogMessageTextId = var1;
      taskDialogVisible = true;
      taskDialogActorLeaving = false;
      if (dialogSpeakerSlot < 3 && taskActors[dialogSpeakerSlot] != null) {
         taskDialogX = (taskActors[dialogSpeakerSlot].xFixed >> 8) - Entity.getScrollX(1);
         taskDialogY = (taskActors[dialogSpeakerSlot].yFixed >> 8) - (Entity.getScrollY(1) - viewOffsetY) - 7;
         if (taskDialogX > 88) {
            taskDialogX -= 48;
         }
      } else if (dialogSpeakerSlot == 3) {
         if (taskDialogActor == null) {
            (taskDialogActor = Actor.createDynamicActor(68, 41, Actor.player.xFixed >> 8, (Actor.player.yFixed >> 8) - 20, null)).velX = 512;
            taskDialogActor.velY = -512;
            taskDialogActor.layer = Actor.player.layer;
            taskDialogActor.drawFlags |= -1073741824;
            taskDialogActor.setAnim(1, 6);
            taskDialogActorFrames = 0;
         } else {
            taskDialogActorFrames = 16;
         }

         taskDialogX = (taskDialogActor.xFixed >> 8) - Entity.getScrollX(1);
         taskDialogY = (taskDialogActor.yFixed >> 8) - (Entity.getScrollY(1) - viewOffsetY) - 7;
         if (taskDialogX > 88) {
            taskDialogX -= 48;
         }
      }

      taskDialogStepX = (0 - taskDialogX) / 7;
      taskDialogStepY = (0 - taskDialogY) / 7;
      taskDialogWidth = 48;
      taskDialogHeight = 7;
      int var2 = dialogMessageTextId;
      String var5 = "\\4" + GameLib.getText(217).toUpperCase() + " \\1" + GameLib.getText(var2).toUpperCase();
      if (dialogSpeakerSlot == 1 && (Player.abilityFlags & 1) != 0) {
         var5 = "\\4" + GameLib.getText(218).toUpperCase() + " \\1" + GameLib.getText(var2).toUpperCase();
      } else if (dialogSpeakerSlot == 2) {
         var5 = "\\4" + GameLib.getText(220).toUpperCase() + " \\1" + GameLib.getText(var2).toUpperCase();
      } else if (dialogSpeakerSlot == 3) {
         var5 = "\\4" + GameLib.getText(219).toUpperCase() + " \\1" + GameLib.getText(var2).toUpperCase();
      }

      currentWrappedText = var5;
      currentWrappedText = fontSprites[0].wrapText(currentWrappedText, GameLib.getScreenWidth() - 10);
      int var12 = 0;
      int var21 = 0;
      int var14 = 0;

      do {
         var14++;
         if ((var21 = currentWrappedText.indexOf(10, var21)) < 0 || var21 == currentWrappedText.length() - 1) {
            var21 = -1;
         } else {
            var21++;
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
            if ((var22 = currentWrappedText.indexOf(10, var22)) < 0 || var22 == currentWrappedText.length() - 1) {
               var22 = currentWrappedText.length();
               var16[var19] += currentWrappedText.substring(var12, var22);
               var20 = 2;
            } else {
               var16[var19] += currentWrappedText.substring(var12, var22) + '\n';
               var12 = ++var22;
            }
         } while (var20 < 2);
      }

      taskDialogPages = var16;
      taskDialogPage = 0;
      taskDialogPageCount = taskDialogPages.length;
   }

   private static void drawRoundedPanel(Graphics var0, int var1, int var2, int var3, int var4, int var5) {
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

   static void queueTimedId(int var0, int var1) {
      int[][] var2 = new int[][]{{-1, 0}, {-1, 0}, {-1, 0}};
      int var3 = 0;

      for (int var4 = 0; var4 < timedIdSlots.length; var4++) {
         if (timedIdSlots[var4][0] != -1) {
            var2[var3] = timedIdSlots[var4];
            var3++;
         }
      }

      timedIdSlots = var2;
      if (var3 == timedIdSlots.length) {
         int var5 = 0;

         for (int var6 = 1; var6 < timedIdSlots.length; var6++) {
            var2[var5] = timedIdSlots[var6];
            var5++;
         }

         var2[var5][0] = var0;
         var2[var5][1] = 3000;
         timedIdSlots = var2;
      } else {
         timedIdSlots[var3][0] = var0;
         timedIdSlots[var3][1] = 3000;
      }
   }

   private static String formatElapsedTime(long var0) {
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

   private static String formatRecordTime(long var0) {
      String var2 = "--  :  --  :  --";
      if (var0 <= 0L) {
          return var2;
      } else {
          return formatElapsedTime(var0);
      }
   }

   static void onLevelCompleted() {
      timeTrialFailed = false;
      resultTimeMs = levelElapsedMs;
      if (timeTrialMode) {
         requestedLoadKind = 2;
         deferredGameState = 23;
         requestGameState(4);
         return;
      } else {
         stopPrimarySound(0);
         releasePrimarySound(0);
         requestGameState(18);
      }
   }

   static void onLevelFailed() {
      timeTrialFailed = true;
      resultTimeMs = 0L;
      if (timeTrialMode) {
         requestedLoadKind = 2;
         deferredGameState = 23;
         requestGameState(4);
         return;
      } else {
         stopPrimarySound(0);
         releasePrimarySound(0);
         playGameSound(0, 3, false);
         requestGameState(19);
      }
   }
}
