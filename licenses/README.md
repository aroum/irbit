# Release runtime licenses

The audited `releaseRuntimeClasspath` resolves 55 distinct artifacts. The
generated `release-runtime-dependencies.txt` identifies each resolved artifact
and version. This is an inventory of release inputs, including code that R8
may subsequently remove. Test-only dependencies and build tools are outside
that classpath.

The published Maven metadata specifies Apache 2.0 for Material Components,
AndroidX, Kotlin, Kotlin coroutines, Error Prone annotations, JetBrains
annotations and JSpecify. Guava ListenableFuture inherits Apache 2.0 from
its Guava parent POM.

Kotlin's JVM standard library also includes code identified in its
[upstream licensing notes for 2.2.21](https://github.com/JetBrains/kotlin/blob/v2.2.21/license/README.md).
The accompanying Kotlin license files preserve the terms and credits for the
GWT collections code, Guava unsigned arithmetic, ThreeTen backport time code
and Boost math code.
