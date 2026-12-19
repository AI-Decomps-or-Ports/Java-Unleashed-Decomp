#!/usr/bin/env bash
# Usage: scripts/rebuild.sh
# Compiles src/ the way the original was built (Java 1.1 class files, CLDC 1.0 / MIDP 2.0)
# into build/rebuilt/.
source "$(dirname "$0")/common.sh"
build_tools
rm -rf "$ROOT/build/rebuilt"
mkdir -p "$ROOT/build/rebuilt"
find "$ROOT/src" -name '*.java' > "$ROOT/build/sources.txt"
"$JAVA8_HOME/bin/javac" -encoding UTF-8 -nowarn -Xmaxerrs 10000 -source 1.3 -target 1.1 \
  -bootclasspath "$STUBS" -d "$ROOT/build/rebuilt" @"$ROOT/build/sources.txt"
echo "Rebuilt $(find "$ROOT/build/rebuilt" -name '*.class' | wc -l) classes into build/rebuilt/."
