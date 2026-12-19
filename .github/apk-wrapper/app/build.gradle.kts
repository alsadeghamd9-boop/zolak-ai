plugins {
    id("com.android.application")
}

android {
    namespace = "app.zolak.web"
    compileSdk = 35

    defaultConfig {
        applicationId = "app.zolak.web"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
        val appName = (System.getenv("APP_NAME") ?: "تطبيق زولك").replace("\"", "").take(40)
        resValue("string", "app_name", appName)
        val entry = (System.getenv("HTML_ENTRY") ?: "index.html")
            .replace("\\", "\\\\").replace("\"", "\\\"")
        buildConfigField("String", "HTML_ENTRY", "\"$entry\"")
    }

    signingConfigs {
        create("release") {
            storeFile = file("release.jks")
            storePassword = System.getenv("KEYSTORE_PASSWORD")
            keyAlias = System.getenv("KEY_ALIAS")
            keyPassword = System.getenv("KEY_PASSWORD")
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("release")
        }
    }

    buildFeatures {
        buildConfig = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
