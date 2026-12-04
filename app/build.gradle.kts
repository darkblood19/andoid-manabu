plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

val baseUrlDebug: String = providers.gradleProperty("AK_BASE_URL_DEBUG")
    .getOrElse("http://10.0.2.2:8080/")
val baseUrlRelease: String = providers.gradleProperty("AK_BASE_URL_RELEASE")
    .getOrElse("https://TU-DOMINIO.com/")

android {
    namespace = "com.aventurakids.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.aventurakids.app"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0.0"
    }

    buildFeatures {
        buildConfig = true
    }

    buildTypes {
        debug {
            buildConfigField("String", "BASE_URL", "\"$baseUrlDebug\"")
            applicationIdSuffix = ".debug"
            versionNameSuffix = "-debug"
        }
        release {
            buildConfigField("String", "BASE_URL", "\"$baseUrlRelease\"")
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.activity:activity-ktx:1.9.3")
}
