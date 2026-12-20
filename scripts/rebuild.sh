#!/usr/bin/env bash
# Usage: scripts/rebuild.sh
# Compiles src/ the way the original was built (Java 1.1 class files, CLDC 1.0 / MIDP 2.0)
# into build/rebuilt/, then runs ProGuard over it (scripts/proguard.pro) twice: 3 passes into
# build/optimized/ and 1 pass into build/optimized-1pass/.
source "$(dirname "$0")/common.sh"
build_tools
rm -rf "$ROOT/build/rebuilt" "$ROOT/build/optimized" "$ROOT/build/optimized-1pass"
mkdir -p "$ROOT/build/rebuilt"
find "$ROOT/src" -name '*.java' > "$ROOT/build/sources.txt"
"$JAVA8_HOME/bin/javac" -encoding UTF-8 -nowarn -Xmaxerrs 10000 -source 1.3 -target 1.1 \
  -bootclasspath "$STUBS" -d "$ROOT/build/rebuilt" @"$ROOT/build/sources.txt"
echo "Rebuilt $(find "$ROOT/build/rebuilt" -name '*.class' | wc -l) classes into build/rebuilt/."
# Two ProGuard runs over the same javac output: the 3-pass run (build/optimized/) and a 1-pass
# run (build/optimized-1pass/). Gameloft's exact settings aren't known; some methods come out
# identical only with one of them. verify accepts a method that is identical in either and says which.
# The original inlined into methods of up to about 7300 bytes; ProGuard's -microedition mode caps
# that at 2000 unless this limit is raised.
PROGUARD_JVM_OPTS="${PROGUARD_JVM_OPTS:--Dmaximum.resulting.code.length=8000}"
optimize() { # optimize <out-dir> <extra option...>
  local out="$1"; shift
  rm -rf "$out" "$out.jar"
  "$JAVA8_HOME/bin/java" $PROGUARD_JVM_OPTS -jar "$DEPS/proguard-base.jar" @"$ROOT/scripts/proguard.pro" @"$ROOT/mappings/proguard-keep.pro" "$@" \
    -injars "$ROOT/build/rebuilt.jar" -outjars "$out.jar" \
    -libraryjars "$DEPS/cldcapi10.jar" -libraryjars "$DEPS/midpapi20.jar" > "$out.log" 2>&1 \
    || { cat "$out.log" >&2; exit 1; }
  mkdir -p "$out"
  (cd "$out" && unzip -q "$out.jar" '*.class')
  # Record which rebuild this was made from; verify ignores a stale optimized build.
  "$TOOLS" tree-hash "$ROOT/build/rebuilt" > "$out/.made-from"
}
rm -f "$ROOT/build/rebuilt.jar"
(cd "$ROOT/build/rebuilt" && zip -qr "$ROOT/build/rebuilt.jar" .)
optimize "$ROOT/build/optimized"
optimize "$ROOT/build/optimized-1pass" -optimizationpasses 1
echo "Optimized copies in build/optimized/ and build/optimized-1pass/."
