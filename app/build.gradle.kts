plugins {
    id 'com.android.application'
    id 'org.jetbrains.kotlin.android'
    id 'com.google.gms.google-services'
}


android {
    namespace 'com.example.ejemplo6'
    compileSdk 35


    defaultConfig {
        applicationId "com.example.ejemplo6"
        minSdk 29
        targetSdk 35
        versionCode 1
        versionName "1.0"
    }


    buildFeatures { compose true }
    composeOptions { kotlinCompilerExtensionVersion = "1.5.3" }
}


dependencies {
    implementation "androidx.core:core-ktx:1.10.1"
    implementation "androidx.activity:activity-compose:1.8.0"
    implementation "androidx.compose.ui:ui:1.6.0"
    implementation "androidx.compose.material:material:1.6.0"
    implementation "androidx.lifecycle:lifecycle-runtime-ktx:2.6.1"
    implementation "androidx.lifecycle:lifecycle-viewmodel-compose:2.6.1"
    implementation "androidx.navigation:navigation-compose:2.6.0"
    implementation "io.coil-kt:coil-compose:2.4.0"
    implementation "com.google.firebase:firebase-auth-ktx:22.1.0"
}