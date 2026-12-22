#!/usr/bin/env bash
# Usage: scripts/check-bytecode.sh save    <baseline.tsv> [game.jar]
#        scripts/check-bytecode.sh compare <baseline.tsv> [game.jar]
# Proves that a change left every method's bytecode as it was: for a rename, naming array slots,
# comments or Javadoc. Run scripts/rebuild.sh first. "save" writes the per-method fingerprints
# (match status and a hash of each method's instructions in build/rebuilt, build/optimized and
# build/optimized-1pass; see tools/.../MethodHashes.java) of the current build; "compare"
# fingerprints the current build and fails on ANY difference from the baseline: a changed,
# added or removed method, a changed match status, a class added to or removed from a build, or
# a changed field in the ProGuard builds. Keep the baseline outside the checkout or under build/.
# The game jar defaults to game/game.jar.
source "$(dirname "$0")/common.sh"
mode="${1:-}"; baseline="${2:-}"; jar="${3:-$ROOT/game/game.jar}"
if [ -z "$baseline" ] || { [ "$mode" != save ] && [ "$mode" != compare ]; }; then
  sed -n '2,3p' "$0" >&2; exit 2
fi
[ -x "$TOOLS" ] || build_tools
if [ "$mode" = save ]; then
  "$TOOLS" method-hashes "$jar" "$ROOT/build/rebuilt" "$baseline"
  exit 0
fi
[ -f "$baseline" ] || { echo "check-bytecode: no baseline file $baseline" >&2; exit 2; }
now="$ROOT/build/method-hashes-now.tsv"
"$TOOLS" method-hashes "$jar" "$ROOT/build/rebuilt" "$now"
if diff -u "$baseline" "$now" > "$ROOT/build/method-hashes.diff"; then
  echo "check-bytecode: OK, identical to $baseline ($(grep -c '^M' "$now") methods, 3 builds)."
else
  echo "check-bytecode: FAIL, the build differs from $baseline:" >&2
  grep '^[-+][MCF]' "$ROOT/build/method-hashes.diff" | head -60 >&2
  echo "(full diff: build/method-hashes.diff)" >&2
  exit 1
fi
