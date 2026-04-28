plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.lowcode.lowcodetemplate"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.lowcode.lowcodetemplate"
        minSdk = 27
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(fileTree(mapOf("dir" to "libs", "include" to listOf("lowcode-release.aar", "isdn-release.aar"))))
    implementation(libs.bundles.isdn.deps)
}