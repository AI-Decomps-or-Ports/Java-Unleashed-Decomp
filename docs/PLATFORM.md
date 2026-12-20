# J2ME platform surface

Generated from the rebuilt classes by `unleashed-tools platform-doc`. Do not edit by hand.

This decompilation keeps the original structure so it can be verified against the retail
game, so J2ME (`javax.microedition`) calls stay where Gameloft put them. To port the game,
reimplement the calls listed here. Everything else is plain Java game logic.

## Classes that extend J2ME classes

| Class | Extends |
| --- | --- |
| `GameLib` | `lcdui.Canvas` |
| `GloftSOUN` | `midlet.MIDlet` |

## `Actor`

2 methods, 5 J2ME API uses.

| Method | J2ME APIs used |
| --- | --- |
| `drawActor` | `lcdui.Graphics.drawRect`, `lcdui.Graphics.setColor` |
| `drawPathSegments` | `lcdui.Graphics.drawLine`, `lcdui.Graphics.setClip`, `lcdui.Graphics.setColor` |

## `Entity`

13 methods, 32 J2ME API uses.

| Method | J2ME APIs used |
| --- | --- |
| `blitLayerBuffer` | `lcdui.Graphics.drawImage`, `lcdui.Graphics.setClip` |
| `drawLayer` | `lcdui.Graphics.getClipHeight`, `lcdui.Graphics.getClipWidth`, `lcdui.Graphics.getClipX`, `lcdui.Graphics.getClipY`, `lcdui.Graphics.setClip` |
| `initSound` | `media.Player` |
| `isChannelPlaying` | `media.Player.getState` |
| `loadLayer` | `lcdui.Image.createImage`, `lcdui.Image.getGraphics`, `lcdui.Image.getHeight`, `lcdui.Image.getWidth` |
| `pauseQueuedSound` | `media.Player.stop` |
| `prepareChannel` | `media.Manager.createPlayer`, `media.Player.prefetch`, `media.Player.realize` |
| `releasePlayer` | `media.Player.close`, `media.Player.deallocate`, `media.Player.stop` |
| `resetLayer` | `lcdui.Graphics`, `lcdui.Image` |
| `resumeQueuedSound` | `media.Player.start` |
| `setSoundVolume` | `media.Controllable.getControl`, `media.control.VolumeControl`, `media.control.VolumeControl.setLevel` |
| `startQueuedSound` | `media.Controllable.getControl`, `media.Player.setLoopCount`, `media.Player.start`, `media.control.VolumeControl`, `media.control.VolumeControl.setLevel` |
| `stopQueuedSound` | `media.Player.stop` |

## `Game`

16 methods, 30 J2ME API uses.

| Method | J2ME APIs used |
| --- | --- |
| `<init>` | `lcdui.Display.getDisplay` |
| `drawCollisionTile` | `lcdui.Graphics.drawRect`, `lcdui.Graphics.drawString`, `lcdui.Graphics.setColor` |
| `drawLevelAndHud` | `lcdui.Graphics.fillRect`, `lcdui.Graphics.setClip`, `lcdui.Graphics.setColor` |
| `drawRoundedPanel` | `lcdui.Graphics.drawLine`, `lcdui.Graphics.getColor`, `lcdui.Graphics.setColor` |
| `drawStageGroupTab` | `lcdui.Graphics.fillRect`, `lcdui.Graphics.setColor` |
| `fillSolidRect` | `lcdui.Graphics.setColor` |
| `fillTranslucentRect` | `lcdui.Graphics.setClip` |
| `fillViewOverlay` | `lcdui.Graphics.setClip` |
| `loadProgressRecord` | `rms.RecordStore.addRecord`, `rms.RecordStore.closeRecordStore`, `rms.RecordStore.getNumRecords`, `rms.RecordStore.getRecord`, `rms.RecordStore.openRecordStore` |
| `runCreditsPhase` | `midlet.MIDlet.getAppProperty` |
| `runFrame` | `lcdui.Graphics.setColor` |
| `runLevelResultsPhase` | `lcdui.Graphics.setColor` |
| `runPauseMenuPhase` | `lcdui.Graphics.setColor` |
| `saveProgressRecord` | `rms.RecordStore.openRecordStore`, `rms.RecordStore.setRecord` |
| `setRgbColor` | `lcdui.Graphics.setColor` |
| `updateDebugInputAndOverlay` | `lcdui.Graphics.drawString`, `lcdui.Graphics.fillRect`, `lcdui.Graphics.setColor` |

## `GameLib`

15 methods, 20 J2ME API uses.

| Method | J2ME APIs used |
| --- | --- |
| `<init>` | `lcdui.Canvas.<init>`, `lcdui.Display`, `midlet.MIDlet` |
| `drawLine` | `lcdui.Graphics.drawLine` |
| `drawRect` | `lcdui.Graphics.drawRect` |
| `fillRect` | `lcdui.Graphics.fillRect` |
| `fillTriangle` | `lcdui.Graphics.fillTriangle` |
| `getClipHeight` | `lcdui.Graphics.getClipHeight` |
| `getClipWidth` | `lcdui.Graphics.getClipWidth` |
| `getClipX` | `lcdui.Graphics.getClipX` |
| `getClipY` | `lcdui.Graphics.getClipY` |
| `resume` | `lcdui.Canvas.repaint` |
| `run` | `lcdui.Canvas.repaint`, `lcdui.Canvas.serviceRepaints` |
| `setClip` | `lcdui.Graphics.setClip` |
| `setColor` | `lcdui.Graphics.setColor` |
| `showFullScreen` | `lcdui.Canvas.setFullScreenMode`, `lcdui.Display.getCurrent`, `lcdui.Display.setCurrent` |
| `shutdown` | `midlet.MIDlet.notifyDestroyed` |

## `GloftSOUN`

2 methods, 2 J2ME API uses.

| Method | J2ME APIs used |
| --- | --- |
| `<init>` | `midlet.MIDlet.<init>` |
| `startApp` | `lcdui.Display.getDisplay` |

## `Sprite`

5 methods, 21 J2ME API uses.

| Method | J2ME APIs used |
| --- | --- |
| `buildImageCache` | `lcdui.Image`, `lcdui.Image.createRGBImage` |
| `cacheModuleImage` | `lcdui.Image` |
| `getFrameBounds` | `lcdui.Graphics` |
| `paintModule` | `lcdui.Graphics.drawArc`, `lcdui.Graphics.drawImage`, `lcdui.Graphics.drawLine`, `lcdui.Graphics.drawRect`, `lcdui.Graphics.drawRegion`, `lcdui.Graphics.fillArc`, `lcdui.Graphics.fillRect`, `lcdui.Graphics.fillTriangle`, `lcdui.Graphics.getClipHeight`, `lcdui.Graphics.getClipWidth`, `lcdui.Graphics.getClipX`, `lcdui.Graphics.getClipY`, `lcdui.Graphics.setColor`, `lcdui.Image.createRGBImage`, `lcdui.Image.getHeight`, `lcdui.Image.getWidth` |
| `useImageCachePool` | `lcdui.Image` |
