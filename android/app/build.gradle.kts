plugins {
    id("com.android.application")
    id("kotlin-android")
    // The Flutter Gradle Plugin must be applied after the Android and Kotlin Gradle plugins.
    id("dev.flutter.flutter-gradle-plugin")
}

android {
    namespace = "com.devops.untitled1"
    compileSdk = flutter.compileSdkVersion
    ndkVersion = flutter.ndkVersion

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = JavaVersion.VERSION_17.toString()
    }

defaultConfig {
    applicationId = "com.devops.untitled1"
    minSdk = flutter.minSdkVersion
    targetSdk = flutter.targetSdkVersion

    val buildId = System.getenv("CM_BUILD_ID")?.toIntOrNull() ?: 1
    versionCode = buildId
    versionName = "1.0.$buildId"
}


signingConfigs {
    create("release") {
        val keystorePath = System.getenv("CM_KEYSTORE_PATH")

        if (keystorePath != null && keystorePath.isNotBlank()) {
            storeFile = file(keystorePath)
            storePassword = System.getenv("CM_KEYSTORE_PASSWORD")
            keyAlias = System.getenv("CM_KEY_ALIAS")
            keyPassword = System.getenv("CM_KEY_PASSWORD")
        }
    }
}

buildTypes {
    release {
        val keystorePath = System.getenv("CM_KEYSTORE_PATH")

        if (keystorePath != null && keystorePath.isNotBlank()) {
            signingConfig = signingConfigs.getByName("release")
        }

        isMinifyEnabled = false
        isShrinkResources = false
    }
}



}

flutter {
    source = "../.."
}
