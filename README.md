# OpenTape — Kotlin rewrite

OpenTape is a clean, native Kotlin rewrite of the Tapee 2.3.6 Android camera app.

This branch starts from a new Android project instead of trying to repair the old decompiled Java tree. The obfuscated sources, third-party SDK integrations, and APK-bundled proprietary LUT assets are not part of this build.

## Current implementation

- Native Kotlin Android application.
- Camera2 live preview rendered through OpenGL ES 2.0.
- Readable catalogue of the original filter mode names.
- Independent GLSL preview effects for analog color, scanlines, grain, night vision, fisheye, interlacing, channel offsets, and digital breakup.
- Adjustable filter intensity.
- Front/back camera switching, torch control, digital zoom, and tap-to-focus plumbing.
- Filtered preview capture saved to Pictures/Tapee using MediaStore.
- Basic settings for continuous autofocus and the date overlay.
- System document picker entry point for importing photos or videos.

## Build

The GitHub Actions workflow builds the debug APK with Java 17 and Gradle 9.6. Run the Gradle assembleDebug task to build locally.

## Scope

This is the first clean Kotlin foundation, not a claim that every Tapee 2.3.6 feature has already been restored. Video encoding, imported-media processing, full OSD layouts, custom filter parameter panels, and the complete camera pipeline are follow-up stages.
