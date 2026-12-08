# Repair pass 5 — restoring shared app helpers

## Changes

- Restored the app's `lo0` MediaCodec encoder base class, which had been removed because its decompiled source referenced a Superwall timeout constant. The SDK constant was replaced with a local 1,000 ms dequeue timeout; this preserves the intended bounded wait but should be verified against device behavior.
- Restored `tu` for the app's CharSequence iteration path without Unity's directory-cleanup lambda or imports.
- Restored `s7` Android back-dispatch callback while removing its Superwall-only callback branch.
- Restored `c51` app lifecycle and JSON callback branches while removing its Superwall/Unity-only branches.
- Removed remaining SDK product wording from the app-side compatibility placeholder comments.

## Current status

The five requested SDKs remain absent from Gradle dependencies and there are no direct package imports/references to EZFilter, PiracyChecker, Superwall, Unity Ads, or Facebook in the Java source. The remaining `mc1` helper is app-owned compatibility code, not the Superwall SDK.

This is still not a verified Android build. Eleven deleted helper source files still have references from the decompiled source tree: `a40`, `db`, `eb`, `fw0`, `hz0`, `j6`, `k2`, `k30`, `rw0`, `u5`, and `v5`. Several are mixed synthetic callback classes whose methods combine SDK-only branches with app/library callbacks; deleting them outright breaks unrelated app and Kotlin/AndroidX paths. They must be reconstructed with their non-SDK branches retained, or their remaining callers must be safely removed. No Android SDK/Gradle installation is available in this workspace to run an APK build.
