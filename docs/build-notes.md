# Build notes — repair pass 2

## Changes in this pass

- The original `reference/obfuscated` source directory is now included in the app Java source set.
- Recovered 7 decompiler files from the APK-derived JADX output where the old source had malformed loop syntax or invalid local code.
- Replaced JADX's invalid `??` local declarations with inferred `var` declarations or explicit placeholder types where the original register had no initializer.
- Reconstructed the `rq1` / `sf0` enum-like classes as ordinary Java classes because JADX emitted impossible Java enum inheritance.
- Replaced an illegal interface static initializer with a field initializer helper.
- Replaced Unity's internal `MIN_JITTER_PCT` constant references with the equivalent `0.0f` value.
- Added the recovered SDK dependencies and repositories, including EZFilter, PiracyChecker, Unity Ads, Superwall, and the Google Mobile Ads Facebook adapter.

## Verification

A standalone `javac` parser pass over the recovered `defpackage` sources now reports **zero Java syntax diagnostics**. This is not an Android build: the container has no Android SDK (`android.jar`) and no Gradle executable, so dependency resolution, Android resource processing, D8, and APK packaging have not been run.

## Remaining build blockers to validate in CI

- Some recovered sources import R8-renamed AndroidX internals such as `androidx.recyclerview.widget.e`; these need mapping to supported public AndroidX APIs.
- The exact EZFilter 2.0.9 artifact and its repository availability must be confirmed by Gradle dependency resolution.
- More external classes may be revealed after the first complete Gradle compile; this pass does not claim a working APK.
