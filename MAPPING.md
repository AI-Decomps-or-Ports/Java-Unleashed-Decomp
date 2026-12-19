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

## `Game` (original `f`)

### Fields

| Original | Clean name | Type |
| --- | --- | --- |
| `do` | `do_` | `int` |
