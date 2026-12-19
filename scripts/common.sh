# Shared settings for the scripts. Source this file; do not run it.
set -euo pipefail
ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
TOOLS="$ROOT/tools/build/install/unleashed-tools/bin/unleashed-tools"
DEPS="$ROOT/tools/build/deps"
JAVA8_HOME="${JAVA8_HOME:-/usr/lib/jvm/java-8-openjdk-amd64}"
STUBS="$DEPS/cldcapi10.jar:$DEPS/midpapi20.jar"

build_tools() {
  gradle -p "$ROOT/tools" -q installDist deps
}
