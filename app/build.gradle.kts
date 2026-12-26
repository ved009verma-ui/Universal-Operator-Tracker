plugins {
    id("com.android.application") version "8.7.3"
    id("org.jetbrains.kotlin.android") version "2.0.21"
}

android {
    namespace = "com.example.operatortracker"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.operatortracker"
        minSdk = 29
        targetSdk = 29
        versionCode = 1
        versionName = "1.0"
    }
}
