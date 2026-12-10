plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.owner.tapee"
    compileSdk = 37
    defaultConfig {
        applicationId = "com.owner.tapee"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "0.1.0-kotlin"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
    buildTypes { release { isMinifyEnabled = false } }
}
