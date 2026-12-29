plugins {
    alias(libs.plugins.kotlin.multiplatform)
    id("com.android.kotlin.multiplatform.library")
    alias(libs.plugins.kotlin.serialization)
}

kotlin {
    android {
        namespace = "com.example.info.data"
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
            implementation(project(":core:model"))
            implementation(project(":domain"))
            implementation(project(":info:domain"))
            implementation(project(":data"))
            implementation(libs.koinCore)
            implementation(libs.bundles.ktor)
            implementation(libs.kotlinSerializationJson)
        }
    }
}
