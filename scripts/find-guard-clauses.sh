#!/usr/bin/env bash
# Usage: scripts/find-guard-clauses.sh <your-game.jar>
# Tries the guard-clause rewrite on every eligible method, keeps it (in
# mappings/guard-clauses.txt) only for methods that newly match the original, then
# regenerates src/ with the kept list.
source "$(dirname "$0")/common.sh"
[ $# -eq 1 ] || { echo "usage: $0 <game.jar>" >&2; exit 2; }
WORK="$(mktemp -d)"
trap 'rm -rf "$WORK"' EXIT
verify() { (cd "$ROOT" && "$TOOLS" verify "$1" build/rebuilt > /dev/null) && cp "$ROOT/build/report.json" "$2"; }
"$ROOT/scripts/decompile.sh" "$1" > /dev/null
"$ROOT/scripts/rebuild.sh" > /dev/null
verify "$1" "$WORK/before.json"
"$TOOLS" matchfix "$ROOT/src" --try-all-guards > /dev/null
"$ROOT/scripts/rebuild.sh" > /dev/null
verify "$1" "$WORK/after.json"
touch "$ROOT/mappings/guard-clauses.txt"
(cd "$ROOT" && "$TOOLS" keep-new-matches "$WORK/before.json" "$WORK/after.json" mappings/guard-clauses.txt)
"$ROOT/scripts/decompile.sh" "$1" > /dev/null
"$ROOT/scripts/rebuild.sh" > /dev/null
(cd "$ROOT" && "$TOOLS" verify "$1" build/rebuilt)
