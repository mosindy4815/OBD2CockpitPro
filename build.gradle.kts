plugins {
    id("com.android.application")
}

android {
    namespace = "com.obd2.cockpit"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.obd2.cockpit"
        minSdk = 23
        targetSdk = 36
        versionCode = 1
        versionName = "1.0.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
