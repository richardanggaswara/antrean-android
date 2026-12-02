import java.util.Properties

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("com.google.devtools.ksp")
}

val otpProperties = Properties().apply {
    val file = rootProject.file("local.properties")
    if (file.exists()) {
        file.inputStream().use { load(it) }
    }
}

fun otpValue(name: String): String =
    otpProperties.getProperty(name) ?: System.getenv(name) ?: ""

android {
    namespace = "com.example.antrean"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.antrean"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        val otpUrl = otpValue("OTP_API_URL").replace("\\", "\\\\").replace("\"", "\\\"")
        val otpKey = otpValue("OTP_API_KEY").replace("\\", "\\\\").replace("\"", "\\\"")
        buildConfigField("String", "OTP_API_URL", "\"$otpUrl\"")
        buildConfigField("String", "OTP_API_KEY", "\"$otpKey\"")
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
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    buildFeatures {
        viewBinding = true
        buildConfig = true
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.11.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")

    // Room
    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")
    ksp("androidx.room:room-compiler:2.6.1")

    // Lifecycle
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")
}
