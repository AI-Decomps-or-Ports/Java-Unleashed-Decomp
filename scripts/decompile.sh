#!/usr/bin/env bash
# Usage: scripts/decompile.sh <your-game.jar>
# Renames the game's classes with mappings/names.txt, decompiles them with Vineflower,
# and replaces src/ with the result. Only code is written; game data files are never copied.
source "$(dirname "$0")/common.sh"
[ $# -eq 1 ] || { echo "usage: $0 <game.jar>" >&2; exit 2; }
if [ -e "$ROOT/src/.maintained" ]; then
  echo "src/ is now maintained by hand; refusing to overwrite it." >&2
  exit 1
fi
build_tools
WORK="$(mktemp -d)"
trap 'rm -rf "$WORK"' EXIT
(cd "$ROOT" && "$TOOLS" remap "$1" "$WORK/named.jar" --split-locals)
mkdir "$WORK/classes"
# Copies left by the original's inliner are marked so Vineflower keeps them; matchfix removes the marks.
(cd "$ROOT" && "$TOOLS" keep-copies "$WORK/named.jar" "$WORK/kept.jar")
(cd "$WORK/classes" && unzip -q "$WORK/kept.jar" '*.class' && zip -qr "$WORK/classes.jar" .)
mkdir "$WORK/out"
java -jar "$DEPS/vineflower.jar" -dgs=1 -e="$DEPS/midpapi20.jar" -e="$DEPS/cldcapi10.jar" \
  "$WORK/classes.jar" "$WORK/out/" > "$WORK/vineflower.log" 2>&1 || { cat "$WORK/vineflower.log" >&2; exit 1; }
rm -rf "$ROOT/src"
mkdir -p "$ROOT/src"
(cd "$WORK/out" && find . -name '*.java' -exec cp --parents {} "$ROOT/src/" \;)
python3 "$ROOT/scripts/fixups.py" "$ROOT"
(cd "$ROOT" && "$TOOLS" matchfix src --original "$WORK/named.jar" > /dev/null)
# What the ProGuard pass in rebuild.sh keeps: exactly the original's members, in readable names.
(cd "$ROOT" && "$TOOLS" proguard-keeps "$1" mappings/proguard-keep.pro)
echo "Decompiled $(find "$ROOT/src" -name '*.java' | wc -l) classes into src/."
