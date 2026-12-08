# OpenTape — Tapee 2.3.6 decompilation study

This is a decompiled/repaired source project based on the supplied Tapee 2.3.6 APK. It is not an officially buildable upstream source tree.

- `app/src/main/java`: app-facing source
- `app/src/main/res`, assets and manifest: decoded app resources
- `reference/obfuscated`: R8-renamed source retained for reconstruction
- `docs/`: class maps and repair-pass notes

## Removed SDK integrations
The project no longer declares or directly references EZFilter, PiracyChecker, Superwall, Unity Ads, or Facebook Audience Network in its Java source and Gradle dependency list. Google Mobile Ads and Firebase Analytics remain.

## Build status
**Not verified as buildable.** The environment used for this repair had no Gradle executable/wrapper or Android SDK. The Java parser check found no syntax errors, but unresolved Android/dependency symbols prevented a real compile. See `docs/repair-pass-8.md` for exact scope and limitations.
