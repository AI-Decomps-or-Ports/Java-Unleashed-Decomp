# The optimizer pass applied after javac by scripts/rebuild.sh (output: build/optimized/).
# Gameloft ran the game through an optimizer that left ProGuard's fingerprints (inlined
# methods, merged "if ... break" jumps, reused locals). A method that does not match in the
# plain javac build but matches after this pass is counted as matched; see README.
# Input, output and library jars are given on the command line. What to keep comes from
# mappings/proguard-keep.pro: exactly the original's members, so a helper method that only the
# source has (because the original's optimizer inlined it) is inlined and removed again.
-microedition
-dontpreverify
-dontobfuscate
-optimizationpasses 3
-dontnote
-dontwarn
