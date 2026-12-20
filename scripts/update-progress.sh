#!/usr/bin/env bash
# Usage: scripts/update-progress.sh <your-game.jar>
# Rebuilds, verifies, and refreshes the public progress page (docs/PROGRESS.md), badge data
# (docs/progress.json), history (docs/progress-history.csv) and chart (docs/progress.svg).
# All contain only names and statistics, never game content.
source "$(dirname "$0")/common.sh"
[ $# -eq 1 ] || { echo "usage: $0 <game.jar>" >&2; exit 2; }
"$ROOT/scripts/rebuild.sh"
(cd "$ROOT" && "$TOOLS" verify "$1" build/rebuilt > /dev/null)   # build/report.json for the README step
(cd "$ROOT" && "$TOOLS" progress "$1" build/rebuilt)
(cd "$ROOT" && "$TOOLS" mapping-doc && "$TOOLS" platform-doc build/rebuilt && "$TOOLS" nonmatching-doc "$1" build/rebuilt)
echo "Updated docs/PROGRESS.md, progress.json, progress-history.csv, progress.svg, PLATFORM.md, NONMATCHING.md and MAPPING.md."

# Keep the README's figures in step with the verifier.
python3 - "$ROOT" <<'PY'
import json, re, sys
from pathlib import Path
root = Path(sys.argv[1])
r = json.loads((root / "build/report.json").read_text())
matched, total, pct = r["matched"], r["total"], r["percent"]
names = sum(1 for l in (root / "mappings/names.txt").read_text().splitlines()
            if l.startswith("    ") and not l.strip().startswith("#") and "do_ ->" not in l)
readme = root / "README.md"
s = readme.read_text()
s = re.sub(r"\*\*\d+ of \d+ methods \([\d.]+%\) currently match the",
           f"**{matched} of {total} methods ({pct}%) currently match the", s)
s = re.sub(r"\| Bytecode matching \| \d+ of \d+ methods \([\d.]+%\) \|",
           f"| Bytecode matching | {matched} of {total} methods ({pct}%) |", s)
s = re.sub(r"\| Field and method names \| \d+ of", f"| Field and method names | {names} of", s)
readme.write_text(s)
PY
echo "Updated README.md figures."
