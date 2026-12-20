#!/usr/bin/env bash
# Usage: scripts/tidy.sh <your-game.jar>
# Removes decompiler leftovers from src/ (unused constant locals, varNNNNN receiver temporaries),
# then puts back any method that stopped matching because of it.
source "$(dirname "$0")/common.sh"
[ $# -eq 1 ] || { echo "usage: $0 <game.jar>" >&2; exit 2; }
WORK="$(mktemp -d)"
trap 'rm -rf "$WORK"' EXIT
build_tools
verify() { (cd "$ROOT" && "$TOOLS" verify "$1" build/rebuilt > /dev/null) && cp "$ROOT/build/report.json" "$2"; }
cp -r "$ROOT/src" "$WORK/src"
"$ROOT/scripts/rebuild.sh" > /dev/null && verify "$1" "$WORK/before.json"
(cd "$ROOT" && "$TOOLS" tidy src)
if "$ROOT/scripts/rebuild.sh" > "$WORK/rebuild.log" 2>&1; then
  verify "$1" "$WORK/after.json"
  (cd "$ROOT" && "$TOOLS" restore-methods "$WORK/src" src "$WORK/before.json" "$WORK/after.json")
else
  echo "tidy: result does not compile; restoring src/" >&2; grep -m5 -A2 "error:" "$WORK/rebuild.log" >&2
  rm -rf "$ROOT/src" && cp -r "$WORK/src" "$ROOT/src"
fi
"$ROOT/scripts/rebuild.sh" > /dev/null
(cd "$ROOT" && "$TOOLS" verify "$1" build/rebuilt)
