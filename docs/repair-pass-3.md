> Superseded by `repair-pass-4.md`; this file records the earlier, incomplete cleanup pass.

# Repair pass 3 — third-party SDK removal

Removed Gradle dependencies for EZFilter, PiracyChecker, Superwall, Unity Ads, and the Facebook mediation adapter.

- EZFilter's decompiled `SurfaceFitView` wrapper is now included as app-owned source, backed by the recovered render-pipeline classes already in `reference/obfuscated`.
- PiracyChecker imports, activity cleanup, manifest activity, and style resources were removed.
- Superwall initialization was removed from `TapeeApp`; the former `mc1` paywall entry points are now disabled local compatibility methods. Superwall-only callback paths in the shared dispatcher were removed.
- Unity/Facebook SDK constant usages in shared source were replaced with their literal values where they were only constants; Unity-only dispatcher callbacks were disabled.
- Firebase Analytics and Google Mobile Ads remain; they were not part of the requested removal.

## Not yet verified

This is not a verified Android build. The decompiled `reference/obfuscated` tree still contains additional classes with direct imports from Unity Ads and Superwall SDK packages, and these need to be excluded or rewritten before a clean compile can be claimed. A full build also requires Android SDK/Gradle tooling, which is not available in this workspace.
