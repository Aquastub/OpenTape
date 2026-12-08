# Build notes

The `reference/obfuscated` directory contains recovered R8-renamed Java classes and is now included in the app Java source set. This resolves the original source-set omission for `defpackage.*` classes that are actually present in the archive.

The first repair pass also replaces two synthetic listener class names (`x51`, `y51`) with their real Android listener interfaces and replaces Unity Ads internal zero constants / the `CODE_400` value with numeric literals.

The project is still not build-verified. Remaining work includes resolving SDK-internal references (notably Google Ads / UMP internals), restoring the correct third-party SDK dependencies, and addressing any further errors revealed by a full Gradle build. Do not treat a successful source edit as a successful APK build.


## Dependency pass

Added Firebase Analytics at the version recorded in `library-versions.txt`, Superwall Android, Unity Ads, and PiracyChecker dependencies. Added JitPack for PiracyChecker. Removed a decompiler-only Google Ads marker field/access that had no functional use in the recovered call sites. The stale Unity ad-player activity declaration was removed so the installed Unity SDK can contribute its own manifest components.

Still unresolved: EZFilter's `SurfaceFitView` artifact coordinate, AndroidX RecyclerView's R8-renamed internal class references (notably `androidx.recyclerview.widget.e` in recovered library code), and any additional decompiler/API incompatibilities. This archive has not been compiled: this environment has Java but no Gradle executable or Android SDK.
