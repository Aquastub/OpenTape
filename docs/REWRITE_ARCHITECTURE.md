# Rewrite architecture and source interpretation

## What the reference app does

The Tapee 2.3.6 source and resources describe a landscape-oriented vintage camera and media-effects app. The main camera screen combines a live preview, photo/video modes, front/back camera switching, flash, zoom, aspect ratio, frame rate, resolution, a filter browser, per-filter controls, a camcorder-style on-screen display, and media import.

The settings screen groups controls into camera/video, imported media, on-screen display, filters, and about/community sections. The onboarding flow introduces the camera, media import, and permission setup.

The renderer is not a simple overlay. The reference uses an OpenGL ES surface and a graph of image-processing stages. Its filter definitions include named looks and per-filter parameter ranges. The camera path is based on Camera2 and coordinates capture, audio, and rendering.

## New design

- MainActivity: camera screen, UI state, permission flow, and navigation.
- CameraController: Camera2 lifecycle, preview session, focus, flash, camera switching, and zoom.
- GlPreviewRenderer: OpenGL ES external-texture preview and shader execution.
- FilterCatalog: stable filter IDs, display names, and descriptions.
- SettingsActivity: persistent camera and display preferences.

Camera2 writes frames into a SurfaceTexture owned by the GL preview. OpenGL samples that external texture and applies the selected effect before displaying it. This keeps live preview processing on the GPU rather than converting every frame to a CPU bitmap.

## Independent implementation choices

The decompiled Java output is heavily obfuscated and several large methods are not recoverable from the source export. This branch models the observed behavior in a new Kotlin structure instead of translating opaque identifiers and incomplete decompiler output.

The current shader effects are original approximations. They do not reuse the APK's proprietary LUT image files or bundled third-party SDK code.

## Staged restoration plan

1. Camera foundation: preview lifecycle, orientation, autofocus, exposure, zoom, and flash.
2. Photo output: full-resolution still capture with the active filter applied, metadata, and MediaStore saving.
3. Video output: MediaCodec/EGL recording pipeline, audio capture, pause/resume, and reliable finalization.
4. Filter engine: parameter schemas, resettable sliders, filter-specific shader passes, and preview thumbnails.
5. Media editor: image/video import, aspect-ratio handling, processing progress, and export.
6. OSD: date/time presets, camcorder overlays, custom date, and placement.
7. Finishing work: onboarding, accessibility, camera capability fallbacks, performance profiling, and device testing.
