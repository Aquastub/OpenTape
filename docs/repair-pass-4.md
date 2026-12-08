# Repair pass 4 — SDK removal continuation

## Changes

- Removed EZFilter, PiracyChecker, Superwall, Unity Ads, and the Facebook Audience Network mediation adapter from the Gradle dependency list.
- Removed JitPack and Spring milestone repositories that were added only for those SDKs.
- Removed corresponding Superwall, Unity Ads, and Facebook activity declarations and the Facebook package query from the manifest.
- Removed PiracyChecker and Superwall resource entries from localized resources and the public resource table.
- Renamed the recovered preview surface to the app-owned `TapeePreviewSurface` and updated the layout, `MainActivity`, and camera/render source references.
- Removed PiracyChecker callback code and Facebook-specific error-code dependencies.
- Removed SDK-only callback branches from several shared app/Firebase callback classes.
- Kept Google Mobile Ads and Firebase Analytics; they are separate from the five requested SDKs.

## Current status — not a verified build

The source tree now has no direct imports or fully-qualified references to the five removed SDK packages. However, the APK's R8-obfuscated source merged SDK and non-SDK lambdas into shared classes. Pruning those SDK classes leaves 16 unresolved obfuscated helper-class references in the decompiled source tree (`a40`, `c`, `c51`, `db`, `eb`, `fw0`, `hz0`, `j6`, `k2`, `k30`, `lo0`, `rw0`, `s7`, `tu`, `u5`, and `v5`). These need to be reconstructed or their remaining callers removed safely.

The standalone `javac` parser pass reports no Java syntax diagnostics, but it reports many type-resolution errors because this workspace has no Android SDK or external dependency classpath. There is no Gradle executable or Android SDK here, so no Android build, D8, or APK packaging has been verified. This is not a finished APK.
