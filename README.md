# Tapee 2.3.6 (decompiled)

Private study project reconstructed with jadx 1.5.1 from the original dex files kept in .aeeBackup. It does **not** build yet.

- app/src/main/java: the com.owner.tapee classes
- app/src/main/res, assets/luts, AndroidManifest.xml: decoded resources (library resources are still mixed in)
- reference/obfuscated: R8-renamed classes (app and library code mixed), outside the build
- docs/library-versions.txt: versions found in the APK

## Next steps
1. Add the Android Gradle plugin version and wrapper.
2. Remove library resources and their manifest entries, or add the matching dependencies.
3. Trace the short-named classes used by com.owner.tapee and rename them.
4. Fix decompiler warnings (6 files flagged).

## Docs
See docs/ (class map, effect catalog, render pipeline, camera and recording, screen flow) and ROADMAP.md.


## Build repair status

The Gradle Java source set includes `reference/obfuscated` so recovered `defpackage` sources are compiled. Decompiled synthetic listener types in `ScrollHintArrow` were replaced with their Android listener interfaces, and Unity Ads internal constants used as numeric zeroes were replaced with `0.0f`. This is a source repair pass, not a verified successful build; remaining SDK/API and decompiler issues still need to be resolved.
