# Repair pass 9 — compile blockers from the first Android build report

## Changes made
- Added the missing public runtime dependencies used by retained source: CoordinatorLayout, ProfileInstaller, Material Components motion APIs, Protocol Buffers, and Kotlin Serialization JSON.
- Added Firebase Crashlytics and Firebase Performance through the Firebase BoM because `n4` and `n8` still contain retained callbacks for those products. These are not among the five SDKs requested for removal.
- Aligned Play Billing to 9.1.0, matching the extracted library metadata.
- Removed JNA imports where the decompiled code used only `Function` integer constants; replaced those constant references with their literal values (-1 and 256).
- Removed two explicit synthetic bridge methods from `sp0`; the covariant `tc1` methods already satisfy the interface and javac generates the bridge methods itself.

## Not resolved by this pass
- `androidx.recyclerview.widget.c`, `g`, `b`, and `e` are R8-renamed implementation classes from the APK, not public classes in the normal RecyclerView artifact. They need a source-level remap/replacement; adding RecyclerView again will not provide them.
- Billing internals such as `zzhb` and `zzes` are package-private in the resolved Billing artifact. The source references need to be rewritten against public Billing APIs or the decompiled mixed helpers need to be reconstructed.
- This environment has no Gradle wrapper, Gradle executable, or Android SDK configured, so no Android compile was run.

## Verification
- Confirmed the JNA imports and `Function.*` references were removed from `reference/obfuscated`.
- Confirmed the duplicate explicit bridge methods were removed from `sp0.java`.
- Confirmed the five requested SDKs remain absent from the Gradle dependency declarations.
- This is an incremental repair, not a build-success claim.
