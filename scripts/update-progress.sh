#!/usr/bin/env bash
# Usage: scripts/update-progress.sh <your-game.jar>
# Rebuilds, verifies, and refreshes the public progress page (docs/PROGRESS.md), badge data
# (docs/progress.json), history (docs/progress-history.csv) and chart (docs/progress.svg).
# All contain only names and statistics, never game content.
source "$(dirname "$0")/common.sh"
[ $# -eq 1 ] || { echo "usage: $0 <game.jar>" >&2; exit 2; }
"$ROOT/scripts/rebuild.sh"
(cd "$ROOT" && "$TOOLS" progress "$1" build/rebuilt)
(cd "$ROOT" && "$TOOLS" mapping-doc && "$TOOLS" platform-doc build/rebuilt)
echo "Updated docs/PROGRESS.md, progress.json, progress-history.csv, progress.svg, PLATFORM.md and MAPPING.md."
