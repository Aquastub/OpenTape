# Repair pass 6 — SDK-removal audit and remaining source blockers

## SDK removal audit

The requested SDKs are absent from the app's Gradle dependency list:

- EZFilter
- PiracyChecker
- Superwall
- Unity Ads
- Facebook Audience Network mediation adapter

Their SDK package imports and direct fully-qualified class references are absent from the Java/Kotlin source. Their SDK activity/provider declarations and the PiracyChecker Play licensing permission have been removed from the manifest. The remaining `TapeePreviewSurface` is app-owned preview/rendering code, not EZFilter.

Google Mobile Ads, Firebase Analytics, Google UMP, Play Billing, and Play review remain separate dependencies. Google Mobile Ads is intentionally retained; this pass does not remove it.

The old thread label `superwall-dismiss` was renamed to the provider-neutral `paywall-dismiss`.

## Important distinction: the 11 missing helpers

The previously reported names `a40`, `db`, `eb`, `fw0`, `hz0`, `j6`, `k2`, `k30`, `rw0`, `u5`, and `v5` are **not identifiable as the five removed SDKs** from the source that remains. They are referenced by app and library code, including Kotlin coroutine/function, serialization, iterator, dispatcher, and callback paths. For example, `hz0` is the base type of `jk1`; `eb` is used by Kotlin coroutine-context folds; `k2` is used by Android handler/executor callbacks; and `u5`/`v5` are used by serialization and coroutine code.

Deleting those references would remove unrelated app functionality. Reconstructing the original implementations accurately requires the original APK/DEX (or the earlier complete JADX output), neither of which is included in this Pass 6 archive. This archive therefore does not fabricate replacement stubs for them.

## Build status

This is a source cleanup/audit only. No Android SDK/Gradle build was run in this environment. It is not a verified APK.
