# Repair pass 10 — compiler-generated bridges and missing listener aliases

## Changes
- Removed duplicate explicit `MenuItem` bridge methods from `f2`. The existing covariant `tc1` methods implement the interface; javac emits the bridge methods.
- Removed the duplicate `JsonElement T()` declaration from `di0`; the covariant `JsonObject T()` implementation is sufficient and javac generates the bridge.
- Replaced missing synthetic `x51` and `y51` listener aliases in `ScrollHintArrow` with the corresponding Android `ViewTreeObserver` listener interfaces and anonymous implementations.

## Verification status
These are source-level repairs for confirmed diagnostics from GitHub Actions run 48175554845. The complete build still has independent blockers, notably R8-renamed AndroidX RecyclerView/AppCompat/WorkManager internals, absent app/library classes, and unresolved dependency/API references. No successful APK build is claimed by this pass.
