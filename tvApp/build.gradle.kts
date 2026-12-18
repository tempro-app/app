plugins {
    // AGP 9 compiles Kotlin itself (built-in Kotlin): no kotlin-android plugin.
    alias(libs.plugins.android.application)
    alias(libs.plugins.compose.compiler)
}

kotlin {
    jvmToolchain(libs.versions.jvm.toolchain.get().toInt())
}

android {
    // TODO: decide the permanent applicationId before the first Play Store upload.
    namespace = "io.github.temproapp.tv"
    compileSdk {
        version = release(libs.versions.android.compileSdk.get().toInt()) {
            minorApiLevel = libs.versions.android.compileSdkMinor.get().toInt()
        }
    }

    defaultConfig {
        applicationId = "io.github.temproapp.tv"
        minSdk = libs.versions.android.tv.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
        versionCode = 1
        versionName = "0.1.0"
    }
    buildTypes {
        getByName("release") {
            isMinifyEnabled = true
        }
    }
    buildFeatures {
        compose = true
    }
    compileOptions {
        // Built-in Kotlin derives its JVM target from targetCompatibility.
        sourceCompatibility = JavaVersion.toVersion(libs.versions.android.jvmTarget.get())
        targetCompatibility = JavaVersion.toVersion(libs.versions.android.jvmTarget.get())
    }
}

dependencies {
    implementation(projects.shared)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.foundation)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.tv.material)
    // Built-in Kotlin does not infer the kotlin-test JUnit variant the way the
    // kotlin-android plugin did, so request it explicitly.
    testImplementation(libs.kotlin.test.junit)
}
