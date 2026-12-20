#!/usr/bin/env bash
# Usage: scripts/rebuild.sh
# Compiles src/ the way the original was built (Java 1.1 class files, CLDC 1.0 / MIDP 2.0)
# into build/rebuilt/, then runs the ProGuard pass (scripts/proguard.pro) into build/optimized/.
source "$(dirname "$0")/common.sh"
build_tools
rm -rf "$ROOT/build/rebuilt" "$ROOT/build/optimized"
mkdir -p "$ROOT/build/rebuilt"
find "$ROOT/src" -name '*.java' > "$ROOT/build/sources.txt"
"$JAVA8_HOME/bin/javac" -encoding UTF-8 -nowarn -Xmaxerrs 10000 -source 1.3 -target 1.1 \
  -bootclasspath "$STUBS" -d "$ROOT/build/rebuilt" @"$ROOT/build/sources.txt"
echo "Rebuilt $(find "$ROOT/build/rebuilt" -name '*.class' | wc -l) classes into build/rebuilt/."
rm -rf "$ROOT/build/optimized" "$ROOT/build/rebuilt.jar" "$ROOT/build/optimized.jar"
(cd "$ROOT/build/rebuilt" && zip -qr "$ROOT/build/rebuilt.jar" .)
"$JAVA8_HOME/bin/java" -jar "$DEPS/proguard-base.jar" @"$ROOT/scripts/proguard.pro" @"$ROOT/mappings/proguard-keep.pro" \
  -injars "$ROOT/build/rebuilt.jar" -outjars "$ROOT/build/optimized.jar" \
  -libraryjars "$DEPS/cldcapi10.jar" -libraryjars "$DEPS/midpapi20.jar" > "$ROOT/build/proguard.log" 2>&1 \
  || { cat "$ROOT/build/proguard.log" >&2; exit 1; }
mkdir -p "$ROOT/build/optimized"
(cd "$ROOT/build/optimized" && unzip -q "$ROOT/build/optimized.jar" '*.class')
# Record which rebuild this was made from; verify ignores a stale optimized build.
"$TOOLS" tree-hash "$ROOT/build/rebuilt" > "$ROOT/build/optimized/.made-from"
echo "Optimized copy in build/optimized/."
