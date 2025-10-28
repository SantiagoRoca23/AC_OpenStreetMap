plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.ac_openstreetmap"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.example.ac_openstreetmap"
        minSdk = 24
        targetSdk = 36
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
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    // OSMDroid para OpenStreetMap
    implementation("org.osmdroid:osmdroid-android:6.1.18")
    // Necesario para PreferenceManager usado por OSMDroid
    implementation("androidx.preference:preference:1.2.1")
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}