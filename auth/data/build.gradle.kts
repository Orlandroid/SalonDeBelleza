plugins {
    alias(libs.plugins.kotlin.multiplatform)
    id("com.android.kotlin.multiplatform.library")
}

kotlin {
    android {
        namespace = "com.example.auth.data"
        compileSdk = 37
        compilerOptions {
            jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
        }
    }
    iosX64()
    iosArm64()
    iosSimulatorArm64()

    sourceSets {
        commonMain.dependencies {
            implementation(project(":domain"))
            implementation(project(":auth:domain"))
            implementation(project(":data"))
            implementation(libs.koinCore)
        }
        androidMain.dependencies {
            implementation(libs.preferencesDataStore)
            implementation(libs.bundles.koin)
        }
    }
}
