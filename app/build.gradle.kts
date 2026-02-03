plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.google.gms.google.services)
    
}

android {
    namespace = "com.example.caninesensepro"
    compileSdk = 36
    // ✅ FIXED

    defaultConfig {
        applicationId = "com.example.caninesensepro"
        minSdk = 24
        targetSdk = 34   // ✅ FIXED
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {

    // AndroidX
    implementation(libs.appcompat)
    implementation(libs.activity)
    implementation("androidx.constraintlayout:constraintlayout:2.1.4") // ✅ ONLY ONE

    // Material Components
    implementation("com.google.android.material:material:1.9.0")

    // Google Sign-In
    implementation("com.google.android.gms:play-services-auth:21.0.0")

    // Firebase
    implementation(libs.firebase.auth)
    implementation(libs.firebase.database)

    // Charts
    implementation("com.github.PhilJay:MPAndroidChart:3.1.0")
    implementation(libs.constraintlayout)

    // Testing
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}
