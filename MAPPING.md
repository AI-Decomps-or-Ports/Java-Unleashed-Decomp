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
| `o` | `soundFormat` | `int[]` |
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
| `C` | `caretMode` | `boolean` |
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
| `C` | `softKeyCodeToKey` | `java.util.Hashtable` |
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

### Methods

| Original | Clean name | Signature |
| --- | --- | --- |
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
| `a` | `isPressingForward` | `(boolean) boolean` |
| `b` | `isPressingBackward` | `(boolean) boolean` |
| `a` | `createDynamicActor` | `(int, int, int, int, short[]) Actor` |
| `a` | `initActor` | `(Actor, int, int, int, int, short[]) Actor` |
| `a` | `initFromParams` | `(short[]) void` |
| `x` | `getSprite` | `(int) Sprite` |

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
| `T` | `keysPressed` | `int` |
| `U` | `keysHeld` | `int` |
| `do` | `do_` | `int` |

### Methods

| Original | Clean name | Signature |
| --- | --- | --- |
| `p` | `findFreeActorSlot` | `() byte` |
| `a` | `addLevelActor` | `(Actor) void` |

## `GloftSOUN` (original `GloftSOUN`)

### Fields

| Original | Clean name | Type |
| --- | --- | --- |
| `b` | `game` | `Game` |
| `a` | `instance` | `GloftSOUN` |
