# The optimizer pass applied after javac by scripts/rebuild.sh (output: build/optimized/).
# Gameloft ran the game through an optimizer that left ProGuard's fingerprints (inlined
# methods, merged "if ... break" jumps, reused locals). A method that does not match in the
# plain javac build but matches after this pass is counted as matched; see README.
# Input, output and library jars are given on the command line.
-microedition
-dontpreverify
-dontobfuscate
-dontshrink
-optimizationpasses 3
-keep class * { *; }
-dontnote
-dontwarn
