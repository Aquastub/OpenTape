plugins { id("com.android.application") }

android {
    namespace = "com.owner.tapee"
    compileSdk = 37
    sourceSets {
        getByName("main").java.srcDir("../reference/obfuscated")
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    defaultConfig {
        applicationId = "com.owner.tapee"
        minSdk = 24
        targetSdk = 37
        versionName = "2.3.6"
    }
}

dependencies {
    implementation("androidx.appcompat:appcompat:1.8.0")
    implementation("androidx.core:core-ktx:1.19.0")
    implementation("androidx.constraintlayout:constraintlayout:2.2.2")
    implementation("androidx.recyclerview:recyclerview:1.4.0")
    implementation("androidx.fragment:fragment:1.5.4")
    implementation("androidx.preference:preference:1.1.1")
    implementation("androidx.browser:browser:1.9.0")
    implementation("androidx.webkit:webkit:1.12.1")
    implementation("androidx.work:work-runtime:2.9.0")
    implementation("androidx.coordinatorlayout:coordinatorlayout:1.3.0")
    implementation("androidx.profileinstaller:profileinstaller:1.4.1")
    implementation("com.google.android.material:material:1.13.0")

    implementation("com.android.billingclient:billing:9.1.0")
    implementation("com.android.billingclient:billing-ktx:9.0.0")
    implementation("com.google.android.gms:play-services-ads:25.5.0")
    implementation("com.google.android.ump:user-messaging-platform:4.0.0")
    implementation("com.google.android.play:review:2.0.2")

    // Firebase products retained from the original app; the five requested SDKs remain excluded.
    implementation(platform("com.google.firebase:firebase-bom:35.2.0"))
    implementation("com.google.firebase:firebase-analytics")
    implementation("com.google.firebase:firebase-crashlytics")
    implementation("com.google.firebase:firebase-perf")

    // Use the Android-optimized protobuf runtime to avoid duplicate classes with Firebase.
    implementation("com.google.protobuf:protobuf-javalite:4.36.2")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.13.0")
}
