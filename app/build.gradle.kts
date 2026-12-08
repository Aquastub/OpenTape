plugins { id("com.android.application") }

android {
    namespace = "com.owner.tapee"
    compileSdk = 37
    sourceSets {
        getByName("main").java.srcDir("../reference/obfuscated")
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
    implementation("com.android.billingclient:billing-ktx:9.0.0")
    implementation("com.google.android.gms:play-services-ads:25.5.0")
    implementation("com.google.android.ump:user-messaging-platform:4.0.0")
    implementation("com.google.android.play:review:2.0.2")
    implementation("com.google.firebase:firebase-analytics:24.0.0")
    implementation("com.superwall.sdk:superwall-android:2.10.2")
    implementation("com.unity3d.ads:unity-ads:4.22.0")
    implementation("com.github.javiersantos:PiracyChecker:1.2.8")
    // EZFilter is still required for SurfaceFitView; its exact artifact coordinate
    // could not be verified from the recovered project metadata.
}
