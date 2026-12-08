# Build notes (untested)

1. Open in Android Studio and add the Android Gradle plugin version it suggests for compileSdk 37 in build.gradle.kts, plus a Gradle wrapper.
2. Sync. Fix dependency coordinates that fail to resolve.
3. Delete library resources in res/ that clash with the dependencies; remove generated library entries from the manifest.
4. Compile and expect many errors: app code calls R8-renamed classes in the default package, which Java code in a named package cannot import. Those calls need real replacements, class by class.
