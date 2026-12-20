# Name mapping

Generated from `mappings/names.txt` by `unleashed-tools mapping-doc`. Do not edit by hand.

Original names are the obfuscated names in the retail game; use them to find the same code
in the original `.class` files.

## Classes

| Original | Clean name |
| --- | --- |
| `a` | `Entity` |
| `b` | `Sprite` |
| `c` | `Constants` |
| `d` | `GameLib` |
| `e` | `Actor` |
| `f` | `Game` |
| `g` | `Player` |
| `GloftSOUN` | `GloftSOUN` |

## `Entity` (original `a`)

### Fields

| Original | Clean name | Type |
| --- | --- | --- |
| `a` | `posX` | `int` |
| `b` | `posY` | `int` |
| `c` | `drawFlags` | `int` |
| `d` | `sprite` | `Sprite` |
| `g` | `anim` | `int` |
| `h` | `aframe` | `int` |
| `e` | `aframeTimer` | `int` |
| `i` | `animDirty` | `boolean` |
| `j` | `frameTimeUnitMs` | `int` |
| `k` | `SOUND_CHANNELS` | `int` |
| `l` | `soundVolume` | `int` |
| `f` | `soundSlotCount` | `int` |
| `m` | `soundEnabled` | `boolean` |
| `n` | `soundData` | `byte[][]` |
| `o` | `soundMediaTypeIndex` | `int[]` |
| `p` | `channelPlayer` | `javax.microedition.media.Player[]` |
| `q` | `channelSound` | `int[]` |
| `r` | `channelPriority` | `int[]` |
| `s` | `channelState` | `int[]` |
| `t` | `channelVolume` | `int[]` |
| `u` | `channelLoops` | `int[]` |
| `v` | `soundQueue` | `int[]` |
| `w` | `soundQueueHead` | `int[]` |
| `x` | `soundQueueLength` | `int[]` |
| `y` | `tilemapReady` | `boolean` |
| `z` | `LAYER_COUNT` | `int` |
| `A` | `tilemapParams` | `int[]` |
| `B` | `layerInfo` | `int[][]` |
| `C` | `layerData` | `byte[][][]` |
| `D` | `layerBuffer` | `javax.microedition.lcdui.Image[][]` |
| `E` | `layerBufferGraphics` | `javax.microedition.lcdui.Graphics[][]` |
| `F` | `layerTileset` | `Sprite[]` |

### Methods

| Original | Clean name | Signature |
| --- | --- | --- |
| `a` | `reset` | `() void` |
| `a` | `setPosition` | `(int, int) void` |
| `a` | `setAnim` | `(int) void` |
| `b` | `setAnim` | `(int, int) void` |
| `b` | `getAnim` | `() int` |
| `b` | `setAFrame` | `(int) int` |
| `c` | `getAFrame` | `() int` |
| `d` | `getAFrameCount` | `() int` |
| `e` | `getAFrameDurationMs` | `() int` |
| `f` | `paint` | `() void` |
| `n` | `wrapQueueIndex` | `(int) int` |
| `c` | `soundQueueSlot` | `(int, int) int` |
| `d` | `soundQueueValue` | `(int, int) int` |
| `a` | `queueSoundCommand` | `(int, int, int, int, int, int) void` |
| `c` | `initSound` | `(int) void` |
| `a` | `loadSound` | `(java.lang.String, int) void` |
| `d` | `unloadSound` | `(int) void` |
| `e` | `releaseChannel` | `(int) void` |
| `a` | `playSound` | `(int, int, int, int, int) void` |
| `f` | `stopChannel` | `(int) void` |
| `o` | `prepareChannel` | `(int) void` |
| `g` | `setSoundVolume` | `(int) void` |
| `g` | `updateSound` | `() void` |
| `h` | `isChannelPlaying` | `(int) boolean` |
| `p` | `releasePlayer` | `(int) void` |
| `h` | `stopAllSounds` | `() void` |
| `a` | `initTilemap` | `(int, int, int, int) void` |
| `e` | `hasLayerFlag` | `(int, int) boolean` |
| `a` | `setLayerFlag` | `(int, int, boolean) void` |
| `a` | `loadLayer` | `(int, byte[], byte[], byte[], Sprite, int, int, int, int) void` |
| `i` | `clearLayer` | `(int) void` |
| `a` | `resetLayer` | `(int, boolean) void` |
| `a` | `drawLayer` | `(javax.microedition.lcdui.Graphics, int, int, int) void` |
| `a` | `blitLayerBuffer` | `(javax.microedition.lcdui.Graphics, int, int, int, int, int, int, int) void` |
| `b` | `drawLayerTiles` | `(javax.microedition.lcdui.Graphics, int, int, int, int, int, int, int) void` |
| `a` | `setLayerScroll` | `(int, int, int) void` |
| `j` | `getScrollX` | `(int) int` |
| `k` | `getScrollY` | `(int) int` |
| `l` | `getLayerWidth` | `(int) int` |
| `m` | `getLayerHeight` | `(int) int` |

## `Sprite` (original `b`)

### Fields

| Original | Clean name | Type |
| --- | --- | --- |
| `d` | `PNG_SIGNATURE` | `byte[]` |
| `e` | `PNG_IHDR` | `byte[]` |
| `f` | `PNG_PLTE` | `byte[]` |
| `g` | `PNG_TRNS` | `byte[]` |
| `h` | `PNG_IDAT` | `byte[]` |
| `i` | `PNG_IHDR_TAIL` | `byte[]` |
| `j` | `PNG_IEND` | `byte[]` |
| `k` | `ZLIB_HEADER` | `byte[]` |
| `l` | `crcTable` | `int[]` |
| `m` | `cachePool` | `int` |
| `n` | `cacheSlotKeys` | `short[][]` |
| `o` | `cacheNextSlot` | `int[]` |
| `p` | `cacheSlotCount` | `int[]` |
| `q` | `cacheSlotOwners` | `Sprite[][]` |
| `r` | `textWidth` | `int` |
| `s` | `textHeight` | `int` |
| `t` | `unusedData` | `byte[]` |
| `u` | `charMap` | `short[][]` |
| `v` | `charMapBuckets` | `short` |
| `w` | `lineSpacing` | `int` |
| `x` | `lineHeight` | `int` |
| `y` | `fontTop` | `int` |
| `z` | `fontBaseline` | `int` |
| `A` | `spaceWidth` | `int` |
| `B` | `underlineMode` | `boolean` |
| `C` | `boldMode` | `boolean` |
| `D` | `unusedRect` | `int[]` |
| `E` | `lineBreaks` | `short[]` |
| `F` | `substringStart` | `int` |
| `G` | `substringEnd` | `int` |
| `H` | `savedPalette` | `int` |
| `I` | `unusedI` | `int` |
| `J` | `unusedJ` | `int` |
| `K` | `boundsMode` | `int` |
| `L` | `pixelBuffer` | `int[]` |
| `M` | `moduleCount` | `int` |
| `N` | `moduleImageX` | `short[]` |
| `O` | `moduleImageY` | `short[]` |
| `P` | `moduleWidth` | `short[]` |
| `Q` | `moduleHeight` | `short[]` |
| `R` | `moduleShapeData` | `short[]` |
| `S` | `moduleShapeIndex` | `short[]` |
| `T` | `frameModuleCount` | `byte[]` |
| `U` | `frameFirstModule` | `short[]` |
| `V` | `frameRects` | `byte[]` |
| `W` | `frameRectsShort` | `short[]` |
| `X` | `frameFirstRect` | `short[]` |
| `Y` | `fmoduleModule` | `byte[]` |
| `Z` | `fmoduleX` | `byte[]` |
| `aa` | `fmoduleY` | `byte[]` |
| `ab` | `fmodulePalette` | `byte[]` |
| `ac` | `fmoduleFlags` | `byte[]` |
| `ad` | `animFrameCount` | `byte[]` |
| `a` | `animFirstAFrame` | `short[]` |
| `ae` | `aframeFrame` | `byte[]` |
| `af` | `aframeTime` | `byte[]` |
| `b` | `aframeX` | `byte[]` |
| `c` | `aframeY` | `byte[]` |
| `ag` | `aframeFlags` | `byte[]` |
| `ah` | `moduleRemaps` | `short[][]` |
| `ai` | `currentRemap` | `int` |
| `aj` | `moduleData` | `byte[]` |
| `ak` | `moduleDataOffset` | `int[]` |
| `al` | `flags` | `int` |
| `am` | `palettes` | `int[][]` |
| `an` | `paletteCount` | `int` |
| `ao` | `colorsPerPalette` | `int` |
| `ap` | `currentPalette` | `int` |
| `aq` | `hasTransparency` | `boolean` |
| `ar` | `pixelFormat` | `short` |
| `as` | `pixelMask` | `int` |
| `at` | `bitsPerPixel` | `int` |
| `au` | `imageCache` | `javax.microedition.lcdui.Image[][]` |
| `av` | `FLIP_TO_TRANSFORM` | `int[]` |
| `aw` | `moduleType` | `byte[]` |
| `ax` | `moduleColor` | `int[]` |
| `ay` | `boundsMinX` | `int` |
| `az` | `boundsMinY` | `int` |
| `aA` | `boundsMaxX` | `int` |
| `aB` | `boundsMaxY` | `int` |
| `aC` | `tempRect` | `int[]` |

### Methods

| Original | Clean name | Signature |
| --- | --- | --- |
| `a` | `load` | `(byte[], int) void` |
| `a` | `getAFrameTime` | `(int, int) int` |
| `a` | `getAFrameCount` | `(int) int` |
| `j` | `getModuleWidth` | `(int) int` |
| `k` | `getModuleHeight` | `(int) int` |
| `b` | `getFrameWidth` | `(int) int` |
| `c` | `getFrameHeight` | `(int) int` |
| `d` | `getFrameFirstModuleX` | `(int, int) int` |
| `e` | `getFrame0ModuleY` | `(int, int) int` |
| `b` | `getAFrameFrame` | `(int, int) int` |
| `a` | `getAFrameBounds` | `(int[], int, int, int, int, int) void` |
| `a` | `getFrameBounds` | `(int[], int, int, int, int) void` |
| `a` | `getFrameCount` | `() int` |
| `d` | `getFrameRectCount` | `(int) int` |
| `a` | `getAFrameRect` | `(int, int, int, int[], int) void` |
| `a` | `paintAFrame` | `(javax.microedition.lcdui.Graphics, int, int, int, int, int, int, int) void` |
| `a` | `paintFrame` | `(javax.microedition.lcdui.Graphics, int, int, int, int) void` |
| `a` | `paintFrameAt` | `(javax.microedition.lcdui.Graphics, int, int, int, int, int, int) void` |
| `a` | `buildImageCache` | `(int, int, int, int) void` |
| `b` | `freeModuleData` | `() void` |
| `l` | `findModuleShape` | `(int) int` |
| `b` | `paintModule` | `(javax.microedition.lcdui.Graphics, int, int, int, int) void` |
| `e` | `initImageCachePools` | `(int) void` |
| `c` | `createImageCachePool` | `(int, int) void` |
| `f` | `clearImageCachePool1` | `(int) void` |
| `g` | `useImageCachePool` | `(int) void` |
| `m` | `decodeModule` | `(int) int[]` |
| `a` | `decodePixels` | `(byte[], int, int, int) void` |
| `c` | `getTextHeight` | `() int` |
| `a` | `setCharMap` | `(short[]) void` |
| `n` | `getCharFrame` | `(int) int` |
| `d` | `getLineSpacing` | `() int` |
| `h` | `setLineSpacing` | `(int) void` |
| `e` | `getLineHeight` | `() int` |
| `a` | `wrapText` | `(java.lang.String, int) java.lang.String` |
| `a` | `measureText` | `(java.lang.String) void` |
| `a` | `measureText` | `(java.lang.String, char[]) void` |
| `a` | `drawString` | `(javax.microedition.lcdui.Graphics, java.lang.String, int, int, int) void` |
| `a` | `drawString` | `(javax.microedition.lcdui.Graphics, java.lang.String, int, int, int, boolean) void` |
| `b` | `drawMultilineString` | `(javax.microedition.lcdui.Graphics, java.lang.String, int, int, int) void` |
| `i` | `setPalette` | `(int) void` |
| `a` | `readShorts` | `(byte[], int, short[], int, int, boolean) int` |

## `Constants` (original `c`)

### Fields

| Original | Clean name | Type |
| --- | --- | --- |
| `a` | `soundOptionLabelYPositions` | `int[]` |
| `b` | `settingsOptionYPositions` | `int[]` |

## `GameLib` (original `d`)

### Fields

| Original | Clean name | Type |
| --- | --- | --- |
| `a_` | `graphics` | `javax.microedition.lcdui.Graphics` |
| `k` | `paintGraphics` | `javax.microedition.lcdui.Graphics` |
| `b_` | `paused` | `boolean` |
| `l` | `runState` | `int` |
| `m` | `frameStartTime` | `long` |
| `n` | `lastPaintTime` | `long` |
| `c` | `justResumed` | `boolean` |
| `o` | `screenWidth` | `int` |
| `p` | `screenHeight` | `int` |
| `q` | `display` | `javax.microedition.lcdui.Display` |
| `r` | `frameInProgress` | `boolean` |
| `d` | `midlet` | `javax.microedition.midlet.MIDlet` |
| `s` | `frameDurationMs` | `int` |
| `t` | `lastFrameTime` | `long` |
| `u` | `backBuffer` | `javax.microedition.lcdui.Image` |
| `v` | `backBufferGraphics` | `javax.microedition.lcdui.Graphics` |
| `e` | `frameDeltaMs` | `int` |
| `w` | `lastUpdateTime` | `long` |
| `x` | `totalElapsedMs` | `int` |
| `f` | `frameCount` | `int` |
| `g` | `instance` | `GameLib` |
| `y` | `keysThisFrame` | `byte[]` |
| `z` | `keysLive` | `byte[]` |
| `A` | `unusedMinus9999` | `int` |
| `B` | `keyCodeToKey` | `java.util.Hashtable` |
| `C` | `dpadKeyCodeToKey` | `java.util.Hashtable` |
| `D` | `atanTableSize` | `int` |
| `E` | `random` | `java.util.Random` |
| `F` | `sinTable` | `int[]` |
| `G` | `atanTable` | `int[]` |
| `H` | `angleUnits` | `int` |
| `h` | `ANGLE_90` | `int` |
| `i` | `ANGLE_180` | `int` |
| `I` | `ANGLE_270` | `int` |
| `J` | `ANGLE_360` | `int` |
| `K` | `FIXED_PI` | `int` |
| `L` | `packName` | `java.lang.String` |
| `M` | `packStream` | `java.io.InputStream` |
| `N` | `packPosition` | `int` |
| `O` | `packEntryCount` | `short` |
| `P` | `packEntryOffsets` | `int[]` |
| `Q` | `packFileCount` | `short` |
| `R` | `packFileFirstEntry` | `short[]` |
| `S` | `packCurrentFile` | `int` |
| `j` | `packEntryFlags` | `int` |
| `T` | `packFlag` | `boolean` |
| `U` | `skipBuffer` | `byte[]` |
| `V` | `stringTable` | `byte[][]` |
| `W` | `arrayReadCount` | `int` |
| `X` | `textCount` | `int` |
| `Y` | `textEncoding` | `java.lang.String` |
| `Z` | `textData` | `byte[]` |
| `aa` | `textOffsets` | `int[]` |
| `ab` | `textCache` | `java.lang.String[]` |
| `ac` | `LANG_EN` | `java.lang.String` |
| `ad` | `LANG_DE` | `java.lang.String` |
| `ae` | `LANG_FR` | `java.lang.String` |
| `af` | `LANG_IT` | `java.lang.String` |
| `ag` | `LANG_ES` | `java.lang.String` |
| `ah` | `LANG_BR` | `java.lang.String` |
| `ai` | `LANG_PT` | `java.lang.String` |
| `aj` | `LANG_JP` | `java.lang.String` |
| `ak` | `LANG_CN` | `java.lang.String` |
| `al` | `LANG_KR` | `java.lang.String` |
| `am` | `LANG_RU` | `java.lang.String` |
| `an` | `LANG_TR` | `java.lang.String` |
| `ao` | `LANG_PL` | `java.lang.String` |
| `ap` | `LANG_CZ` | `java.lang.String` |

### Methods

| Original | Clean name | Signature |
| --- | --- | --- |
| `a` | `onFrame` | `() void` |
| `b` | `startGameLoop` | `() void` |
| `c` | `pause` | `() void` |
| `d` | `resume` | `() void` |
| `o` | `showFullScreen` | `() void` |
| `e` | `requestExit` | `() void` |
| `a` | `setKeyMapping` | `(boolean, int, int) void` |
| `k` | `keyCodeToGameKey` | `(int) byte` |
| `a` | `loadMathTables` | `(java.lang.String, int, int) void` |
| `f` | `randomInt` | `() int` |
| `l` | `degreesToAngle` | `(int) int` |
| `a` | `angleToDegrees` | `(int) int` |
| `b` | `cos` | `(int) int` |
| `c` | `sin` | `(int) int` |
| `m` | `cot` | `(int) int` |
| `a` | `searchAngleByCot` | `(int, int, int) int` |
| `a` | `atan2` | `(int, int) int` |
| `b` | `fixedMul` | `(int, int) int` |
| `c` | `fixedDiv` | `(int, int) int` |
| `d` | `abs` | `(int) int` |
| `d` | `atLeastZero` | `(int, int) int` |
| `a` | `openPack` | `(java.lang.String) void` |
| `d` | `openResource` | `(java.lang.String) java.io.InputStream` |
| `p` | `readPackOffsets` | `() void` |
| `g` | `closePack` | `() void` |
| `n` | `seekPackEntry` | `(int) int` |
| `e` | `readPackEntry` | `(int) byte[]` |
| `o` | `skipBytes` | `(int) void` |
| `q` | `readByte` | `() int` |
| `r` | `readShort` | `() int` |
| `a` | `readBytes` | `(byte[], int, int) int` |
| `f` | `readPackArray` | `(int) java.lang.Object` |
| `b` | `loadStringTable` | `(java.lang.String) void` |
| `g` | `getString` | `(int) java.lang.String` |
| `h` | `getScreenWidth` | `() int` |
| `i` | `getScreenHeight` | `() int` |
| `j` | `gc` | `() void` |
| `h` | `setColor` | `(int) void` |
| `k` | `getClipX` | `() int` |
| `l` | `getClipY` | `() int` |
| `m` | `getClipWidth` | `() int` |
| `n` | `getClipHeight` | `() int` |
| `a` | `setClip` | `(int, int, int, int) void` |
| `b` | `drawLine` | `(int, int, int, int) void` |
| `c` | `fillRect` | `(int, int, int, int) void` |
| `d` | `drawRect` | `(int, int, int, int) void` |
| `a` | `fillTriangle` | `(int, int, int, int, int, int) void` |
| `a` | `readShortLE` | `(byte[], int) short` |
| `b` | `readIntLE` | `(byte[], int) int` |
| `a` | `readArray` | `(java.io.InputStream) java.lang.Object` |
| `b` | `readByteCounted` | `(java.io.InputStream) int` |
| `c` | `readShortCounted` | `(java.io.InputStream) int` |
| `d` | `readIntCounted` | `(java.io.InputStream) int` |
| `a` | `readBytesCounted` | `(java.io.InputStream, byte[], int, int) int` |
| `i` | `getLanguageCode` | `(int) java.lang.String` |
| `e` | `readTextPack` | `(java.io.InputStream) int` |
| `a` | `loadText` | `(java.lang.String, int) void` |
| `c` | `setTextEncoding` | `(java.lang.String) void` |
| `j` | `getText` | `(int) java.lang.String` |

## `Actor` (original `e`)

### Fields

| Original | Clean name | Type |
| --- | --- | --- |
| `g` | `xFixed` | `int` |
| `h` | `yFixed` | `int` |
| `k` | `layer` | `byte` |
| `l` | `type` | `int` |
| `m` | `actorId` | `short` |
| `n` | `visibilityFlags` | `int` |
| `o` | `uniqueId` | `int` |
| `p` | `state` | `int` |
| `r` | `bbox` | `int[]` |
| `s` | `params` | `int[]` |
| `t` | `velX` | `int` |
| `u` | `velY` | `int` |
| `v` | `flags` | `int` |
| `w` | `poolIndex` | `byte` |
| `x` | `dynamicSlot` | `short` |
| `y` | `player` | `Player` |
| `ah` | `tempRect` | `int[]` |
| `i` | `aframeOffsetXFixed` | `int` |
| `j` | `aframeOffsetYFixed` | `int` |
| `q` | `stateArg` | `int` |
| `ac` | `isUpdatingMotion` | `boolean` |
| `ad` | `animationCompleted` | `boolean` |
| `z` | `playerLinkActor` | `Actor` |
| `A` | `bossActor` | `Actor` |
| `B` | `bossAuxiliaryActor` | `Actor` |
| `C` | `bossSpawnedHazards` | `Actor[]` |
| `D` | `encounterZoneActor` | `Actor` |
| `af` | `encounterPositionEnabled` | `boolean[]` |
| `E` | `collisionProbeActor` | `Actor` |
| `F` | `attachedActor` | `Actor` |
| `ag` | `encounterTargetActor` | `Actor` |
| `G` | `scratchInts` | `int[]` |
| `H` | `tileCollisionResults` | `byte[][]` |
| `I` | `tileCollisionFlags` | `int` |
| `J` | `pathData` | `int[][]` |
| `K` | `pathCount` | `int` |
| `L` | `segmentStartXFixed` | `int` |
| `M` | `segmentEndXFixed` | `int` |
| `N` | `segmentStartYFixed` | `int` |
| `O` | `segmentEndYFixed` | `int` |
| `P` | `pathIndex` | `short` |
| `Q` | `pathSegmentIndex` | `short` |
| `R` | `pathXFixed` | `int` |
| `S` | `pathYFixed` | `int` |
| `T` | `pathForward` | `boolean` |
| `U` | `pathSpeedFixed` | `int` |
| `V` | `pathSlopeAccelerationFixed` | `int` |
| `W` | `pathSegmentTagFilter` | `int` |
| `ai` | `isHandlingTileCollision` | `boolean` |
| `aj` | `bossActionPattern` | `int[]` |
| `ak` | `encounterPositionPatterns` | `boolean[][]` |
| `al` | `lineRectIntersectionPoints` | `int[][]` |
| `Y` | `stateFrameCounter` | `byte` |
| `am` | `playerLinkStartOffsets` | `byte[][]` |
| `an` | `playerLinkFirstEndOffsets` | `byte[][]` |
| `ao` | `playerLinkSecondEndOffsets` | `byte[][]` |
| `Z` | `suppressRingSpawnSoundFlag` | `int` |
| `aa` | `updatedDynamicSlot` | `int` |
| `ae` | `bossEffectData` | `int[]` |
| `X` | `cameraSmoothingCountdown` | `int` |
| `ab` | `hitPoints` | `int` |

### Methods

| Original | Clean name | Signature |
| --- | --- | --- |
| `b` | `setAnim` | `(int, int) void` |
| `i` | `resetActor` | `() void` |
| `j` | `clearStaticActors` | `() void` |
| `k` | `saveState` | `() int[]` |
| `a` | `loadState` | `(int[]) void` |
| `l` | `updateVisibility` | `() void` |
| `a` | `pointInRect` | `(int, int, int, int, int, int) boolean` |
| `a` | `pointInRect` | `(int, int, int[]) boolean` |
| `a` | `rectsOverlap` | `(int[], int[]) boolean` |
| `a` | `rectsOverlap` | `(int, int, int, int, int, int, int, int) boolean` |
| `a` | `movingActorsOverlap` | `(Actor, Actor) boolean` |
| `a` | `actorOverlapsRect` | `(Actor, int[]) boolean` |
| `b` | `actorOriginInside` | `(Actor, Actor) boolean` |
| `D` | `containsPlayer` | `() boolean` |
| `d` | `between` | `(int, int, int) boolean` |
| `c` | `betweenWithMargin` | `(int, int, int, int) boolean` |
| `c` | `approxDistance` | `(int, int) int` |
| `a` | `isPressingAgainstFacing` | `(boolean) boolean` |
| `b` | `isPressingTowardFacing` | `(boolean) boolean` |
| `a` | `createDynamicActor` | `(int, int, int, int, short[]) Actor` |
| `a` | `initActor` | `(Actor, int, int, int, int, short[]) Actor` |
| `a` | `initFromParams` | `(short[]) void` |
| `x` | `getSprite` | `(int) Sprite` |
| `n` | `isSolidCollisionCode` | `(int) boolean` |
| `o` | `isEmptyCollisionCode` | `(int) boolean` |
| `a` | `rectsOverlapScratch` | `(int[], int, int[], int) boolean` |
| `p` | `setActivationFlags` | `(int) void` |
| `m` | `activate` | `() void` |
| `n` | `deactivate` | `() void` |
| `E` | `isActivated` | `() boolean` |
| `c` | `setFacingFlipped` | `(boolean) void` |
| `v` | `setFacingFlag` | `(int) void` |
| `o` | `getClampedAFrame` | `() int` |
| `F` | `updateAFrameOffsets` | `() void` |
| `p` | `updateBoundingBox` | `() int[]` |
| `w` | `updateBoundingBoxFromRect` | `(int) void` |
| `b` | `getWorldAFrameBounds` | `(int[]) void` |
| `a` | `adjustVerticalVelocityMagnitude` | `(int, boolean, int) void` |
| `a` | `adjustFacingRelativeVelocityX` | `(int, boolean, boolean, int) void` |
| `q` | `updateActor` | `() void` |
| `r` | `drawActor` | `() void` |
| `a` | `drawPathSegments` | `(javax.microedition.lcdui.Graphics) void` |
| `q` | `advanceAnimation` | `(int) void` |
| `s` | `hasAnimationCompleted` | `() boolean` |
| `t` | `handleActorCollisions` | `() boolean` |
| `u` | `resolveTileCollisions` | `() boolean` |
| `d` | `handleTileCollisionCallback` | `(boolean) boolean` |
| `G` | `tryAttachToPath` | `() boolean` |
| `c` | `copyCollisionStateFrom` | `(Actor) void` |
| `b` | `getActorContactMask` | `(Actor, int) int` |
| `b` | `moveTowardPosition` | `(int, int, int) boolean` |
| `a` | `overlapsActorWithVerticalAdjustment` | `(Actor, boolean) boolean` |
| `b` | `overlapsActorBounds` | `(Actor, boolean) boolean` |
| `y` | `writeWorldBoundsToScratch` | `(int) void` |
| `v` | `sampleTileCollisions` | `() void` |
| `w` | `moveWithCollisionChecks` | `() void` |
| `d` | `advanceAlongPath` | `(int, int) int` |
| `a` | `setFacingRelativeSpeed` | `(int, boolean) void` |
| `x` | `getSignedSpeed` | `() int` |
| `z` | `clearPathOnModeOne` | `(int) void` |
| `a` | `projectVelocityOntoPath` | `(int, int, int, int, boolean) boolean` |
| `c` | `writeSegmentNormalVelocity` | `(int, int, int) void` |
| `a` | `writePositionAlongSegment` | `(int, int, int, int, int, boolean) void` |
| `e` | `getSegmentOrientationCode` | `(int, int) int` |
| `r` | `getPathFlags` | `(int) int` |
| `s` | `getPathSegmentCount` | `(int) int` |
| `f` | `getSegmentFlags` | `(int, int) int` |
| `i` | `getSegmentLengthFixed` | `(int, int) int` |
| `a` | `tryAdvancePathSegment` | `(int, int, int, int, boolean, boolean) boolean` |
| `g` | `loadSegmentEndpoints` | `(int, int) void` |
| `b` | `findMovementSegmentIntersection` | `(int, int, int, int, int, int) boolean` |
| `b` | `isWithinSegmentBounds` | `(int, int, int, int) boolean` |
| `a` | `adjustSpeedForSegmentTransition` | `(int, int, int, boolean) int` |
| `A` | `attachToNearestPathEndpoint` | `(int) void` |
| `h` | `getPathTraversalDirection` | `(int, int) boolean` |
| `K` | `prepareBossState` | `() void` |
| `b` | `intersectLineWithRect` | `(int, int, int, int, int, int, int, int) int` |
| `O` | `spawnBossFallingHazards` | `() void` |
| `y` | `createBossAuxiliaryActor` | `() void` |
| `R` | `isPlayerAboveSpeedThreshold` | `() boolean` |
| `U` | `updateCollectibleState` | `() void` |
| `a` | `spawnHudPickupAnimation` | `(short) void` |
| `e` | `updateRegionActorTrigger` | `(boolean) void` |
| `W` | `updateActorStateTrigger` | `() void` |
| `A` | `resetCameraBounds` | `() void` |
| `a` | `enforceHorizontalCameraBounds` | `(Actor) void` |
| `X` | `updateCameraBoundsTrigger` | `() void` |
| `Y` | `setAnimationFromParams` | `() void` |
| `Z` | `updateParallaxPosition` | `() void` |
| `a` | `spawnAnimatedActor` | `(int, int, int, int, int, int, int) Actor` |
| `B` | `applyParamDisplacement` | `() void` |
| `aa` | `updateProximityAnimation` | `() void` |
| `ab` | `updateSwingingActor` | `() void` |
| `C` | `updateAttachedPlayerFrame` | `() void` |
| `b` | `positionActorAtAngle` | `(Actor) void` |
| `ac` | `updateMovingPlatform` | `() void` |
| `e` | `updatePlayerLinkActor` | `(Actor) void` |
| `t` | `getLinkAngleIndex` | `(int) int` |
| `ae` | `updateEncounterZone` | `() void` |
| `af` | `updateRegionHazard` | `() void` |
| `a` | `onActorInteraction` | `(Actor, int) void` |
| `B` | `spawnContactEffect` | `(int) void` |
| `ah` | `updateRingRewardPickup` | `() void` |
| `ai` | `updateCheckpointTrigger` | `() void` |
| `aj` | `updateCrushingPlatform` | `() void` |
| `u` | `positionBossAtMarker` | `(int) void` |
| `al` | `updateFallingActor` | `() void` |
| `H` | `updateTouchHazard` | `() void` |
| `I` | `updateBreakableActor` | `() void` |
| `J` | `updateEncounterSwitch` | `() void` |
| `L` | `prepareScrollingBossState` | `() void` |
| `M` | `updateScrollingBossEncounterStates` | `() void` |
| `N` | `updateEncounterFallingHazard` | `() void` |
| `P` | `updateEncounterHorizontalHazard` | `() void` |
| `Q` | `updateBossAuxiliaryActor` | `() void` |
| `S` | `isSpecialAttackOrEnemyComboHit` | `() boolean` |
| `T` | `updatePatrollingEnemy` | `() void` |
| `V` | `updateLeapingEnemy` | `() void` |
| `ad` | `updateLiftingActor` | `() void` |
| `d` | `attachPlayerLinkToActor` | `(Actor) void` |
| `ag` | `isPlayerSpecialContactAnimation` | `() boolean` |
| `ak` | `updateFallingHazardEmitter` | `() void` |
| `am` | `updateProjectile` | `() void` |
| `z` | `checkDestroyed` | `() boolean` |

## `Game` (original `f`)

### Fields

| Original | Clean name | Type |
| --- | --- | --- |
| `l` | `frameCounter` | `int` |
| `m` | `viewOffsetY` | `int` |
| `n` | `viewWidth` | `int` |
| `p` | `mapWidthTiles` | `int` |
| `r` | `mapHeightTiles` | `int` |
| `s` | `cameraX` | `int` |
| `t` | `cameraY` | `int` |
| `u` | `cameraMaxX` | `int` |
| `w` | `cameraMinX` | `int` |
| `z` | `updateRect` | `int[]` |
| `A` | `nearRect` | `int[]` |
| `E` | `sprites` | `Sprite[]` |
| `G` | `levelActors` | `Actor[]` |
| `H` | `actorPool` | `Actor[]` |
| `cr` | `usedActorSlot` | `byte[]` |
| `K` | `levelActorCount` | `int` |
| `J` | `dynamicActorParams` | `short[][]` |
| `L` | `dynamicActorCount` | `int` |
| `O` | `nextDynamicActorId` | `int` |
| `T` | `keysDown` | `int` |
| `U` | `keysNewlyPressed` | `int` |
| `Z` | `unusedDisplay` | `javax.microedition.lcdui.Display` |
| `k` | `gameState` | `int` |
| `aa` | `pendingGameState` | `int` |
| `ab` | `stateChangePending` | `boolean` |
| `ac` | `stateEntryPending` | `boolean` |
| `ad` | `stateElapsedMs` | `int` |
| `o` | `viewHeight` | `int` |
| `q` | `layerHeightTiles` | `int` |
| `v` | `cameraMaxY` | `int` |
| `x` | `cameraMinY` | `int` |
| `y` | `activeCameraRegionActor` | `Actor` |
| `ag` | `cameraMode` | `int` |
| `B` | `levelIndex` | `int` |
| `ah` | `timeTrialLevelIndex` | `int` |
| `aj` | `highestUnlockedLevel` | `int` |
| `ak` | `highestTimeTrialLevel` | `int` |
| `al` | `soundVolumeLevels` | `int[]` |
| `ao` | `musicDurationSeconds` | `byte[]` |
| `ap` | `musicLoopStartMs` | `long` |
| `aq` | `interruptedSoundId` | `int` |
| `ar` | `currentSoundId` | `int` |
| `as` | `resumeSoundLoop` | `boolean` |
| `at` | `activeLoadKind` | `int` |
| `au` | `screenStepOrScrollY` | `int` |
| `av` | `loadStepCount` | `int` |
| `aw` | `requestedLoadKind` | `int` |
| `ax` | `deferredGameState` | `int` |
| `ay` | `menuReturnState` | `int` |
| `az` | `loadTransitionPending` | `boolean` |
| `aA` | `loadComplete` | `boolean` |
| `aB` | `drawLoadingProgress` | `boolean` |
| `aD` | `loadStatusText` | `java.lang.String` |
| `aE` | `leftSoftKeyTextId` | `int` |
| `aF` | `rightSoftKeyTextId` | `int` |
| `aH` | `savedMenuSelectionIndices` | `int[]` |
| `aI` | `menuSourceTextIds` | `int[]` |
| `aJ` | `menuTextIds` | `int[]` |
| `aK` | `menuSelectionIndex` | `int` |
| `aL` | `menuFirstVisibleIndex` | `int` |
| `aM` | `menuItemCount` | `int` |
| `aN` | `menuVisibleItemLimit` | `int` |
| `aO` | `pendingMenuAction` | `int` |
| `aP` | `hasEnabledMenuItems` | `boolean` |
| `aQ` | `showMenuScrollArrows` | `boolean` |
| `aR` | `selectedStageGroup` | `int` |
| `aS` | `maxSelectableStageGroup` | `int` |
| `aT` | `stageTabColors` | `int[]` |
| `aU` | `mainMenuTextIds` | `int[]` |
| `aV` | `pauseMenuTextIds` | `int[]` |
| `aW` | `levelTitleTextIds` | `int[]` |
| `aX` | `timeTrialResultMenuTextIds` | `int[]` |
| `aY` | `stageGroup0TextIds` | `int[]` |
| `aZ` | `stageGroup1TextIds` | `int[]` |
| `ba` | `stageGroup2TextIds` | `int[]` |
| `bb` | `stageGroupTextIds` | `int[][]` |
| `bc` | `dialogVisible` | `boolean` |
| `bd` | `dialogResultPending` | `boolean` |
| `be` | `dialogKind` | `int` |
| `bf` | `dialogTextId` | `int` |
| `bg` | `dialogRawText` | `java.lang.String` |
| `bh` | `dialogSelection` | `int` |
| `bi` | `dialogAllowsCancel` | `boolean` |
| `bj` | `dialogTextHeight` | `int` |
| `bk` | `elapsedTimeScore` | `int` |
| `bl` | `actorInteractionScore` | `int` |
| `bm` | `collectedItemScore` | `int` |
| `bn` | `totalStageScore` | `int` |
| `bo` | `stageRankIndex` | `int` |
| `bp` | `rankLabels` | `java.lang.String[]` |
| `bq` | `slowerTimeScoreThresholdMs` | `long` |
| `br` | `fasterTimeScoreThresholdMs` | `long` |
| `C` | `scoredRewardPickupCount` | `int` |
| `D` | `scoredEnemyDefeatCount` | `int` |
| `bs` | `soundEnabled` | `boolean` |
| `bt` | `unlockedRewardBits` | `int` |
| `bw` | `bestLevelRanks` | `int[]` |
| `bx` | `bestLevelTimesMs` | `int[]` |
| `by` | `unusedStartupValue` | `int` |
| `bz` | `levelDrawWarmupCounter` | `int` |
| `bA` | `bootLoadStep` | `int` |
| `bB` | `startupTextLines` | `java.lang.String[]` |
| `bC` | `loadingScreenDirty` | `boolean` |
| `bD` | `loadingTipTextIds` | `int[]` |
| `bE` | `loadingTipState` | `int` |
| `bF` | `restartMenuMusic` | `int` |
| `bG` | `settingsSelectionIndex` | `int` |
| `bH` | `showAlternateAboutText` | `boolean` |
| `bI` | `creditsTextLines` | `java.lang.String[]` |
| `bJ` | `helpPageIndex` | `int` |
| `bK` | `helpSectionIndex` | `int` |
| `bL` | `resultsDismissedState` | `int` |
| `bM` | `nextStageRoute` | `int` |
| `bN` | `timeTrialMode` | `boolean` |
| `bO` | `newTimeRankIndex` | `int` |
| `bP` | `resultTimeMs` | `long` |
| `bQ` | `rewardDisplayActor` | `Actor` |
| `bR` | `levelRewardAnimationIds` | `int[][]` |
| `bS` | `rewardSlotAnimationIds` | `int[]` |
| `bT` | `rewardDisplayState` | `int` |
| `bU` | `rewardRevealAnimationId` | `int` |
| `bV` | `rewardSlotX` | `int` |
| `bW` | `hasAutoPaused` | `boolean` |
| `bX` | `tilesetSprites` | `Sprite[]` |
| `F` | `fontSprites` | `Sprite[]` |
| `bY` | `splashSprites` | `Sprite` |
| `bZ` | `hudSprites` | `Sprite` |
| `ca` | `menuSprites` | `Sprite` |
| `cb` | `titleBackgroundSprite` | `Sprite` |
| `cc` | `currentWrappedText` | `java.lang.String` |
| `cd` | `currentTextHeight` | `int` |
| `ce` | `menuTransitionDirection` | `int` |
| `cf` | `menuTransitionElapsedMs` | `long` |
| `cg` | `unusedInstanceFlag` | `boolean` |
| `ch` | `screenDirty` | `boolean` |
| `ci` | `pauseMenuDirty` | `boolean` |
| `cj` | `tileLayerEntities` | `Entity[]` |
| `ck` | `levelActorData` | `byte[]` |
| `cl` | `requiredSpriteMask` | `long` |
| `cm` | `spriteLoadIndex` | `int` |
| `cn` | `levelPackBaseId` | `int` |
| `co` | `tilesetPackBaseId` | `int` |
| `cp` | `stageTypeFlags` | `int[]` |
| `cq` | `layerEntryPayloads` | `byte[][]` |
| `I` | `levelActorParams` | `short[][]` |
| `cs` | `savedActorRemovedFlags` | `byte[]` |
| `ct` | `regionActorParams` | `short[][]` |
| `cu` | `regionActorCount` | `int` |
| `cv` | `levelActorParamCount` | `int` |
| `M` | `activeActors` | `Actor[]` |
| `N` | `activeActorCount` | `int` |
| `cw` | `actorDrawList` | `Actor[]` |
| `cx` | `actorDrawCount` | `int` |
| `cy` | `savedCameraState` | `int[]` |
| `cz` | `savedPlayerState` | `int[]` |
| `cA` | `savedLevelIndex` | `int` |
| `cB` | `removedActorIdCount` | `int` |
| `cC` | `removedActorIds` | `short[]` |
| `cD` | `collisionTileData` | `byte[]` |
| `P` | `actorScanFrameInterval` | `int` |
| `cE` | `cameraLeadX` | `int` |
| `Q` | `cameraCatchupXFixed8` | `int` |
| `R` | `cameraCatchupElapsedMs` | `int` |
| `S` | `cameraCatchupLatched` | `boolean` |
| `cF` | `unusedStaticFlag` | `boolean` |
| `cG` | `cameraShakeOffsetX` | `int` |
| `cH` | `cameraShakeOffsetY` | `int` |
| `cI` | `cameraShakeElapsedMs` | `int` |
| `cJ` | `cameraShakeDurationMs` | `int` |
| `cK` | `cameraShakeAmplitudeX` | `int` |
| `cL` | `cameraShakeAmplitudeY` | `int` |
| `cM` | `rawKeyMask` | `int` |
| `cN` | `releasedBeforeFrameMask` | `int` |
| `cO` | `rawPathSegmentRecords` | `int[][]` |
| `cP` | `rawPathSegmentCount` | `int` |
| `cQ` | `regionRectCapacity` | `int` |
| `V` | `levelRegionRects` | `int[][]` |
| `cR` | `levelRegionRectCount` | `int` |
| `cS` | `debugCodeInput` | `java.lang.String` |
| `cT` | `debugKeyHistory` | `int[]` |
| `cU` | `debugCodeSubmitPending` | `boolean` |
| `cV` | `debugFlags` | `int` |
| `cW` | `debugKeyHistoryIndex` | `int` |
| `cX` | `debugCodeStrings` | `java.lang.String[]` |
| `cY` | `levelTaskData` | `byte[]` |
| `W` | `taskRunning` | `boolean` |
| `cZ` | `taskSkipEnabled` | `boolean` |
| `da` | `taskScanIndex` | `int` |
| `db` | `taskStartOffset` | `int` |
| `dc` | `taskEndOffset` | `int` |
| `dd` | `taskInstructionOffset` | `int` |
| `de` | `taskInstructionCount` | `int` |
| `df` | `taskWaitFrames` | `int` |
| `dg` | `taskCameraXFixed8` | `int` |
| `dh` | `taskCameraYFixed8` | `int` |
| `di` | `taskCameraTargetXFixed8` | `int` |
| `dj` | `taskCameraTargetYFixed8` | `int` |
| `dk` | `taskCameraMoveFrames` | `int` |
| `X` | `taskActors` | `Actor[]` |
| `dl` | `taskAnimationBases` | `int[]` |
| `dm` | `taskFastForward` | `boolean` |
| `dn` | `taskDialogWaiting` | `boolean` |
| `do` | `taskDialogWaitFrames` | `int` |
| `dp` | `dialogSpeakerSlot` | `int` |
| `dq` | `dialogMessageTextId` | `int` |
| `dr` | `taskDialogVisible` | `boolean` |
| `ds` | `taskDialogX` | `int` |
| `dt` | `taskDialogY` | `int` |
| `du` | `taskDialogWidth` | `int` |
| `dv` | `taskDialogHeight` | `int` |
| `dw` | `taskDialogStepX` | `int` |
| `dx` | `taskDialogStepY` | `int` |
| `dy` | `taskDialogPage` | `int` |
| `dz` | `taskDialogPageCount` | `int` |
| `dA` | `taskDialogContinueLabel` | `java.lang.String` |
| `dB` | `taskDialogPages` | `java.lang.String[]` |
| `dC` | `taskDialogActor` | `Actor` |
| `dD` | `taskDialogActorFrames` | `int` |
| `dE` | `taskDialogActorLeaving` | `boolean` |
| `dF` | `letterboxBarHeight` | `int` |
| `dG` | `letterboxState` | `int` |
| `dH` | `letterboxTargetHeight` | `int` |
| `dI` | `screenOverlayState` | `int` |
| `dJ` | `screenOverlayAmount` | `int` |
| `Y` | `pausePlayerMeterDrain` | `boolean` |
| `dK` | `levelElapsedMs` | `long` |
| `dL` | `levelTimerText` | `java.lang.String` |
| `dM` | `timedIdSlots` | `int[][]` |
| `dN` | `lastSpeedMeterWidth` | `int` |
| `dO` | `lastHudCounterText` | `java.lang.String` |
| `dP` | `lastPlayerMeterWidth` | `int` |
| `dQ` | `lastHudLives` | `int` |
| `dR` | `hudBackgroundDirty` | `boolean` |
| `dS` | `lastOtherActorMeterWidth` | `int` |
| `dT` | `lastPlayerNarrowMeterWidth` | `int` |
| `dU` | `hudBarWidthScratch` | `int` |
| `dV` | `hudValuesDirty` | `boolean` |
| `dW` | `timeTrialFailed` | `boolean` |
| `dX` | `creditsAdvanceRequested` | `boolean` |
| `aC` | `showLoadingBackground` | `boolean` |
| `ae` | `checkpointCameraSlot3Value` | `int` |
| `af` | `checkpointCameraSlot4Value` | `int` |
| `ai` | `progressRecordFlagByte6` | `boolean` |
| `am` | `progressRecordValueByte4` | `int` |
| `an` | `progressRecordValueByte3` | `int` |
| `aG` | `preservedSoftKeyLabelFlag` | `boolean` |
| `bu` | `progressRecordFlagByte0` | `boolean` |
| `bv` | `progressRecordFlagByte1` | `boolean` |

### Methods

| Original | Clean name | Signature |
| --- | --- | --- |
| `a` | `onFrame` | `() void` |
| `p` | `findFreeActorSlot` | `() byte` |
| `a` | `addLevelActor` | `(Actor) void` |
| `o` | `ensureLevelMusic` | `() void` |
| `v` | `initializeSoundEngine` | `() void` |
| `a` | `playGameSound` | `(int, int, boolean) void` |
| `k` | `stopPrimarySound` | `(int) void` |
| `w` | `stopGameSounds` | `() void` |
| `l` | `releasePrimarySound` | `(int) void` |
| `v` | `isPrimarySoundPlaying` | `(int) boolean` |
| `w` | `requestGameState` | `(int) void` |
| `x` | `runStatePhase` | `(int) void` |
| `x` | `tryFinishLoadTransition` | `() boolean` |
| `a` | `loadSpriteFromPack` | `(int, int, boolean, boolean) Sprite` |
| `a` | `loadSpriteFromPackInto` | `(Sprite, int, int, boolean, boolean) Sprite` |
| `b` | `loadSpriteFromPack` | `(Sprite, int, int, boolean, boolean) Sprite` |
| `b` | `setSoftKeyLabels` | `(int, int, boolean) void` |
| `a` | `drawSoftKeyLabels` | `(javax.microedition.lcdui.Graphics) void` |
| `a` | `initializeMenuItems` | `(int, int[], int) void` |
| `b` | `removeMenuItem` | `(int, boolean) void` |
| `y` | `updateMenuSelection` | `() void` |
| `b` | `updateMenuTransition` | `(boolean) boolean` |
| `a` | `drawMenuItems` | `(javax.microedition.lcdui.Graphics, int) void` |
| `z` | `initializeStageSelectionMenu` | `() void` |
| `A` | `updateStageSelectionMenu` | `() void` |
| `y` | `getLevelIndexForGroupRow` | `(int) int` |
| `B` | `drawStageSelectionMenu` | `() void` |
| `b` | `drawStageGroupTab` | `(int, int, int) void` |
| `c` | `prepareConfirmationDialog` | `(int, int, boolean) void` |
| `z` | `setRgbColor` | `(int) void` |
| `e` | `fillClippedRect` | `(int, int, int, int) void` |
| `C` | `saveProgressRecord` | `() void` |
| `D` | `loadProgressRecord` | `() void` |
| `E` | `resetProgress` | `() void` |
| `F` | `hasSavedLevel` | `() boolean` |
| `a` | `drawCenteredText` | `(int, int, java.lang.String, int, int, int) void` |
| `G` | `drawLevelAndHud` | `() void` |
| `H` | `drawSettingsMenu` | `() void` |
| `d` | `splitTextLines` | `(java.lang.String) java.lang.String[]` |
| `A` | `runCreditsPhase` | `(int) void` |
| `I` | `advanceStageRoute` | `() void` |
| `J` | `dispatchStageRoute` | `() void` |
| `B` | `runTimeTrialSelectionPhase` | `(int) void` |
| `C` | `runTimeTrialRecordPhase` | `(int) void` |
| `a` | `insertBestLevelTime` | `(long) int` |
| `D` | `getStageGroupForLevel` | `(int) int` |
| `E` | `getLevelRowInSelectedGroup` | `(int) int` |
| `F` | `runRewardDisplayPhase` | `(int) void` |
| `K` | `initializeSpriteSlots` | `() void` |
| `L` | `releaseLevelResources` | `() void` |
| `M` | `ensureTitleBackgroundLoaded` | `() void` |
| `N` | `drawMenuBackground` | `() void` |
| `O` | `unloadLevelStep` | `() void` |
| `P` | `unloadAllLevelSteps` | `() void` |
| `G` | `isBaseTilesetStageZero` | `(int) boolean` |
| `H` | `hasStageFlag1And512` | `(int) boolean` |
| `n` | `isWerehogStage` | `(int) boolean` |
| `I` | `isTilesetStageOne` | `(int) boolean` |
| `J` | `isTilesetStageTwo` | `(int) boolean` |
| `o` | `isBossStage` | `(int) boolean` |
| `p` | `hasStageFlag2And512` | `(int) boolean` |
| `Q` | `loadLevelStep` | `() void` |
| `e` | `addActiveActor` | `(Actor) void` |
| `b` | `removeActorPermanently` | `(Actor) void` |
| `f` | `removeLevelActor` | `(Actor) void` |
| `R` | `cullDistantActors` | `() void` |
| `a` | `parseLevelActorData` | `(byte[]) void` |
| `a` | `instantiateLevelActor` | `(int, short[]) Actor` |
| `K` | `sortActorParamsByX` | `(int) void` |
| `e` | `getCollisionTileCode` | `(int, int) int` |
| `a` | `insertActorIntoList` | `(Actor[], Actor, int, int) void` |
| `q` | `findLevelActorById` | `(int) Actor` |
| `g` | `insertActorInDrawOrder` | `(Actor) void` |
| `c` | `shouldUpdateActor` | `(Actor) boolean` |
| `h` | `shouldDrawActor` | `(Actor) boolean` |
| `S` | `updateActorListsAndActors` | `() void` |
| `c` | `clampInt` | `(int, int, int) int` |
| `L` | `getSmoothedCameraDelta` | `(int) int` |
| `c` | `updateFollowCamera` | `(boolean) void` |
| `a` | `startCameraShake` | `(int, int, int) void` |
| `M` | `mapKeyCodeToMask` | `(int) int` |
| `a` | `hasNewKeyInput` | `(boolean) boolean` |
| `a` | `isKeyMaskActive` | `(int, boolean) boolean` |
| `r` | `clearKeyMask` | `(int) void` |
| `a` | `addRawPathSegment` | `(int[]) void` |
| `T` | `buildPathSegments` | `() void` |
| `d` | `findContainingLevelRegion` | `(Actor) int` |
| `U` | `updateDebugInputAndOverlay` | `() void` |
| `s` | `isDebugFlagSet` | `(int) boolean` |
| `q` | `saveCheckpointState` | `() void` |
| `r` | `clearActiveCameraRegion` | `() void` |
| `V` | `clearActorTables` | `() void` |
| `t` | `restartLevelState` | `(int) void` |
| `u` | `startLevelTask` | `(int) boolean` |
| `s` | `stopLevelTask` | `() void` |
| `W` | `skipLevelTask` | `() void` |
| `X` | `stepLevelTask` | `() void` |
| `g` | `showTaskDialog` | `(int, int) void` |
| `a` | `drawRoundedPanel` | `(javax.microedition.lcdui.Graphics, int, int, int, int, int) void` |
| `f` | `queueTimedId` | `(int, int) void` |
| `b` | `formatElapsedTime` | `(long) java.lang.String` |
| `c` | `formatRecordTime` | `(long) java.lang.String` |
| `t` | `onLevelCompleted` | `() void` |
| `u` | `onLevelFailed` | `() void` |
| `m` | `unusedBreakableHitHook` | `(int) void` |

## `Player` (original `g`)

### Fields

| Original | Clean name | Type |
| --- | --- | --- |
| `ah` | `previousState` | `int` |
| `ai` | `previousStateArg` | `int` |
| `aj` | `maxMoveSpeedFixed` | `int` |
| `ab` | `abilityFlags` | `int` |
| `ac` | `excludedPathSegmentKey` | `int` |
| `ad` | `disabledKeyMask` | `int` |
| `ae` | `disabledKeyFramesRemaining` | `int` |
| `al` | `aimTarget` | `Actor` |
| `am` | `pendingInteractionActor` | `Actor` |
| `af` | `allocateCollisionResultsForNextActor` | `int` |
| `ag` | `scatteredRingRecoveryCount` | `int` |
| `an` | `lastComboPressFrame` | `int` |
| `ao` | `comboPressWithinWindow` | `boolean` |
| `ak` | `syntheticDirectionInputFlags` | `int` |

### Methods

| Original | Clean name | Signature |
| --- | --- | --- |
| `a` | `isPressingAgainstFacing` | `(boolean) boolean` |
| `b` | `isPressingTowardFacing` | `(boolean) boolean` |
| `v` | `hasAbilityFlag` | `(int) boolean` |
| `j` | `resetPlayerStatics` | `() void` |
| `a` | `initPlayer` | `(int, int, int, boolean, int) void` |
| `D` | `isFollowingPath` | `() boolean` |
| `P` | `isOnSegmentFlag512` | `() boolean` |
| `E` | `hasCurrentSegmentFlag256` | `() boolean` |
| `F` | `hasNextSegmentFlag256` | `() boolean` |
| `Q` | `isOnPathFlag2048` | `() boolean` |
| `G` | `advanceAlongPath` | `() void` |
| `q` | `updateActor` | `() void` |
| `i` | `setPlayerState` | `(int, int) void` |
| `B` | `updateSpeedAnimation` | `(int) boolean` |
| `R` | `requiresSlopeMotion` | `() boolean` |
| `S` | `usesInclinedIdlePose` | `() boolean` |
| `T` | `beginBrakeOrTurnAnimation` | `() void` |
| `C` | `isActionChainAnimation` | `(int) boolean` |
| `U` | `beginActionChain` | `() void` |
| `w` | `forceTowardFacingInputForFrames` | `(int) void` |
| `H` | `updatePathSlopeAcceleration` | `() void` |
| `x` | `getBaseAnimationId` | `(int) int` |
| `V` | `handleGroundControls` | `() void` |
| `I` | `reverseFacing` | `() void` |
| `W` | `handlePathControls` | `() void` |
| `J` | `resolveMovementStep` | `() boolean` |
| `K` | `resolveGroundContact` | `() boolean` |
| `y` | `selectPathAnimation` | `(int) int` |
| `L` | `tryAttachToPath` | `() boolean` |
| `b` | `selectMoveAnimationBySpeed` | `(int, boolean) boolean` |
| `X` | `updateLandingAnimation` | `() void` |
| `D` | `applyMeteredSpeedBoost` | `(int) void` |
| `z` | `dropUntilGroundContact` | `(int) void` |
| `M` | `freezeControlUpdate` | `() void` |
| `N` | `resumeControlUpdate` | `() void` |
| `A` | `moveToTaskActorPosition` | `(int) void` |
| `a` | `onActorInteraction` | `(Actor, int) void` |
| `Y` | `checkLethalTileContact` | `() boolean` |
| `Z` | `startDeathSequence` | `() void` |
| `d` | `scatterRingsOrUseProtection` | `(int, int, int) boolean` |
| `r` | `drawActor` | `() void` |
| `a` | `handleActorContactMode` | `(Actor, int, int) void` |
| `j` | `blockInputKeys` | `(int, int) void` |
| `O` | `clearInputBlock` | `() void` |
| `aa` | `updateTimedRegionCountdown` | `() void` |
| `ab` | `launchAimedActor` | `() int` |
| `a` | `findNearestDirectionalTarget` | `(boolean, boolean) Actor` |
| `d` | `updateComboAnimation` | `(boolean) void` |
| `z` | `checkDestroyed` | `() boolean` |

## `GloftSOUN` (original `GloftSOUN`)

### Fields

| Original | Clean name | Type |
| --- | --- | --- |
| `b` | `game` | `Game` |
| `a` | `instance` | `GloftSOUN` |
