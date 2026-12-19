#!/usr/bin/env bash
# Usage: scripts/update-progress.sh <your-game.jar>
# Rebuilds, verifies, and refreshes the public progress page (docs/PROGRESS.md) and badge
# data (docs/progress.json). Both contain only names and statistics, never game content.
source "$(dirname "$0")/common.sh"
[ $# -eq 1 ] || { echo "usage: $0 <game.jar>" >&2; exit 2; }
"$ROOT/scripts/rebuild.sh"
(cd "$ROOT" && "$TOOLS" verify "$1" build/rebuilt)
cp "$ROOT/build/report.md" "$ROOT/docs/PROGRESS.md"
cp "$ROOT/build/progress.json" "$ROOT/docs/progress.json"
echo "Updated docs/PROGRESS.md and docs/progress.json."
