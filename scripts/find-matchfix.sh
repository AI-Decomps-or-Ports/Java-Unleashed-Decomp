#!/usr/bin/env bash
# Usage: scripts/find-matchfix.sh <your-game.jar> <rule>    (rules: guard, guards, invert, arraycast)
# Tries a selective source rewrite on every method, keeps it (in mappings/matchfix-<rule>.txt,
# by original name) only for methods that newly match the original, then regenerates src/.
source "$(dirname "$0")/common.sh"
[ $# -eq 2 ] || { echo "usage: $0 <game.jar> <rule>" >&2; exit 2; }
WORK="$(mktemp -d)"
trap 'rm -rf "$WORK"' EXIT
LIST="$ROOT/mappings/matchfix-$2.txt"
verify() { (cd "$ROOT" && "$TOOLS" verify "$1" build/rebuilt > /dev/null) && cp "$ROOT/build/report.json" "$2"; }
"$ROOT/scripts/decompile.sh" "$1" > /dev/null
"$ROOT/scripts/rebuild.sh" > /dev/null
verify "$1" "$WORK/before.json"
(cd "$ROOT" && "$TOOLS" matchfix src --try-all "$2" > /dev/null)
if "$ROOT/scripts/rebuild.sh" > "$WORK/rebuild.log" 2>&1; then
  verify "$1" "$WORK/after.json"
  touch "$LIST"
  (cd "$ROOT" && "$TOOLS" keep-new-matches "$WORK/before.json" "$WORK/after.json" "$LIST")
else
  echo "find-matchfix: rule '$2' applied everywhere does not compile; see below" >&2
  grep -m5 -A2 "error:" "$WORK/rebuild.log" >&2
fi
"$ROOT/scripts/decompile.sh" "$1" > /dev/null
"$ROOT/scripts/rebuild.sh" > /dev/null
(cd "$ROOT" && "$TOOLS" verify "$1" build/rebuilt)
