#!/usr/bin/env bash
# Usage: scripts/permute.sh <your-game.jar> [permute options, e.g. --only GameLib.skipBytes(I)V]
# Searches small per-method source edits (if/else swaps, inverted early returns, mirrored
# comparisons) that make mismatched methods compile to the original's bytecode. Hits are saved
# to mappings/permuter.txt (original names) and replayed by scripts/decompile.sh from then on.
# Once src/ is maintained by hand (src/.maintained exists), hits are simply edited into src/.
source "$(dirname "$0")/common.sh"
[ $# -ge 1 ] || { echo "usage: $0 <game.jar> [options]" >&2; exit 2; }
JAR="$1"; shift
WORK="$(mktemp -d)"
trap 'rm -rf "$WORK"' EXIT
regen() { [ -e "$ROOT/src/.maintained" ] || "$ROOT/scripts/decompile.sh" "$JAR" > /dev/null; }
regen
"$ROOT/scripts/rebuild.sh" > /dev/null
(cd "$ROOT" && "$TOOLS" remap "$JAR" "$WORK/named.jar" > /dev/null)
(cd "$ROOT" && JAVA8_HOME="$JAVA8_HOME" "$TOOLS" permute "$WORK/named.jar" build/rebuilt src "$@")
regen
"$ROOT/scripts/rebuild.sh" > /dev/null
(cd "$ROOT" && "$TOOLS" verify "$JAR" build/rebuilt)
