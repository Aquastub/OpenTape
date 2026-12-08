# Build notes — decompilation repair

## Source recovery

- The original `reference/obfuscated` source directory is included in the app Java source set.
- Recovered 7 source files from APK-derived JADX output where the previous source had malformed loop syntax or invalid local code.
- Replaced invalid JADX `??` locals and reconstructed enum-like classes and an interface initializer that JADX emitted as invalid Java.
- Replaced the Unity internal jitter constant in the remaining app code with its equivalent local value.

## SDK removal

The requested EZFilter, PiracyChecker, Superwall, Unity Ads, and Facebook Audience Network mediation dependencies have been removed from Gradle. The preview surface is now app-owned (`TapeePreviewSurface`). Google Mobile Ads and Firebase Analytics remain intentionally.

See `docs/repair-pass-4.md` for the remaining obfuscated-source cleanup and verification limits.

## Verification

A standalone `javac` parser pass reports zero Java syntax diagnostics. This is not an Android build: there is no Android SDK (`android.jar`) or Gradle executable in this workspace. Dependency resolution, Android resource processing, D8, and APK packaging have not been run.
