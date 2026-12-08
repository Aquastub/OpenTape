# Repair pass 8 — recovery of mixed SDK callback helpers

## Scope
Used the supplied Tapee 2.3.6 APK and JADX 1.5.7 to inspect the missing R8-renamed helper implementations. The APK decompilation did not complete as a full-project export within the execution limit, so the relevant classes were recovered individually.

## Changes
- Recovered `db`, retaining its Kotlin coroutine-context fold callback (case 12); removed the remaining Superwall-only branches.
- Recovered `eb`, retaining general coroutine-context and scalar callbacks (cases 2–6, 9, 12–15); removed Superwall and Unity-only branches.
- Recovered `fw0`, retaining the integer callback used by `j3` (case 20).
- Recovered `hz0` as a shared utility class, retaining its non-Superwall interfaces and methods while removing `SuperwallDelegate` and its callbacks.
- Recovered `j6`, retaining the app's `ab0` callback (case 4).
- Recovered `k2` from the APK and removed its Facebook Audience Network error callback (case 8); other app, AndroidX, and WorkManager callback branches remain.
- Recovered `k30`, retaining the JSON polymorphic serializer registration used by `hh0` (case 15).
- Recovered `rw0`, retaining the serialization callbacks used by `qd`, `u5`, and `rg0`.
- Recovered `u5`, retaining the app's array adapter and polymorphic serializer factory (cases 13 and 23).
- Recovered `v5`, retaining the app's enum/serialization descriptor callbacks (cases 3, 8, 9, 13, and 15).
- Removed the Superwall-only `a40` coroutine branch and constructor from `ng`; `a40` is no longer referenced by the project source.

## Verification
- `app/build.gradle.kts` contains no dependencies for EZFilter, PiracyChecker, Superwall, Unity Ads, or Facebook Audience Network.
- A recursive source audit found zero direct Java package/import references to those five SDKs under `app/src/main/java` and `reference/obfuscated`.
- A `javac` parser pass over the source tree reported zero Java syntax/parser diagnostics. It did not compile the project: Android and third-party classpaths are not available in this environment, and javac stopped at its 20,000 unresolved-symbol/package diagnostics.
- No Gradle executable, Gradle wrapper, or Android SDK is present here. No APK build or runtime test has been performed.

## Important limitation
This pass reconstructs only the retained app-facing branches of several synthetic multi-callback classes. SDK-only callback branches were deliberately removed. It is a source cleanup/recovery pass, not proof that the entire decompiled project is buildable.
