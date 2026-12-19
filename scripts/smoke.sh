#!/usr/bin/env bash
# Usage: scripts/smoke.sh <your-game.jar> [seconds]
# Boots the original game and the rebuild (build/rebuilt/) in the FreeJ2ME emulator under a
# virtual display. Passes when both keep running for the given time (default 60 s), the rebuild
# shows no uncaught exception, and both show the same screen at the end.
# The packaged rebuild (which contains game data) is written to a temp folder and deleted.
source "$(dirname "$0")/common.sh"
[ $# -ge 1 ] || { echo "usage: $0 <game.jar> [seconds]" >&2; exit 2; }
GAME="$(cd "$(dirname "$1")" && pwd)/$(basename "$1")"
SECONDS_TO_RUN="${2:-60}"
FREEJ2ME_COMMIT=eb4ac87e9a0b212ba701691eb67ee4892b2b1173
FJ="$ROOT/tools/build/freej2me/freej2me.jar"
WIDTH=176
HEIGHT=220

(cd "$ROOT" && "$TOOLS" check-target "$GAME")

if [ ! -f "$FJ" ]; then
  SRC="$ROOT/tools/build/freej2me-src"
  rm -rf "$SRC"
  git clone -q https://github.com/hex007/freej2me.git "$SRC"
  git -C "$SRC" checkout -q "$FREEJ2ME_COMMIT"
  mkdir -p "$SRC/out"
  find "$SRC/src" -name '*.java' | grep -v -E 'Libretro|Anbu' > "$SRC/sources.txt"
  "$JAVA8_HOME/bin/javac" -nowarn -encoding UTF-8 -d "$SRC/out" @"$SRC/sources.txt"
  cp -r "$SRC/resources/." "$SRC/out/"
  mkdir -p "$(dirname "$FJ")"
  printf 'Main-Class: org.recompile.freej2me.FreeJ2ME\n' > "$SRC/manifest"
  "$JAVA8_HOME/bin/jar" cfm "$FJ" "$SRC/manifest" -C "$SRC/out" .
fi

WORK="$(mktemp -d)"
trap 'rm -rf "$WORK"' EXIT
# Package the rebuild: rebuilt classes + the game's own data files and manifest.
mkdir "$WORK/pkg"
(cd "$WORK/pkg" && unzip -q "$GAME" -x '*.class')
cp -r "$ROOT/build/rebuilt/." "$WORK/pkg/"
(cd "$WORK/pkg" && zip -qr "$WORK/rebuilt.jar" META-INF/MANIFEST.MF . )

run() { # $1 jar, $2 display, $3 log, $4 screenshot
  Xvfb ":$2" -screen 0 640x640x24 >/dev/null 2>&1 &
  local xp=$!
  sleep 1
  # Run inside the temp folder: FreeJ2ME writes its config and save data (rms/) to the current folder.
  mkdir -p "$WORK/run$2"
  (cd "$WORK/run$2" && DISPLAY=":$2" exec java -jar "$FJ" "file://$1" "$WIDTH" "$HEIGHT" 1) > "$3" 2>&1 &
  local jp=$!
  sleep "$SECONDS_TO_RUN"
  local alive=1
  kill -0 "$jp" 2>/dev/null || alive=0
  DISPLAY=":$2" import -window root -crop "${WIDTH}x${HEIGHT}+0+0" "$4" 2>/dev/null || true
  kill "$jp" "$xp" 2>/dev/null || true
  wait "$jp" "$xp" 2>/dev/null || true
  return $((1 - alive))
}

ok=0
run "$GAME" 91 "$WORK/original.log" "$WORK/original.png" & op=$!
run "$WORK/rebuilt.jar" 92 "$WORK/rebuilt.log" "$WORK/rebuilt.png" & rp=$!
wait "$op" || { echo "FAIL: the original game itself did not keep running (emulator problem)."; ok=1; }
wait "$rp" || { echo "FAIL: the rebuild stopped running."; ok=1; }
if grep -qE "Exception|Error" "$WORK/rebuilt.log"; then
  echo "FAIL: the rebuild reported an error:"
  grep -E "Exception|Error" "$WORK/rebuilt.log" | head -5
  ok=1
fi
colors=$(identify -format '%k' "$WORK/original.png" 2>/dev/null || echo 0)
if [ "$colors" -le 1 ]; then echo "FAIL: the original showed a blank screen; nothing to compare."; ok=1; fi
if [ -f "$WORK/original.png" ] && [ -f "$WORK/rebuilt.png" ]; then
  diff_px=$(compare -metric AE "$WORK/original.png" "$WORK/rebuilt.png" null: 2>&1 || true)
  if [ "$diff_px" != "0" ]; then echo "FAIL: screens differ after ${SECONDS_TO_RUN}s ($diff_px pixels)."; ok=1; fi
fi
[ $ok -eq 0 ] && echo "PASS: the rebuild ran for ${SECONDS_TO_RUN}s like the original, with the same screen."
exit $ok
