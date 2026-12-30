import java.util.Properties

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    id("com.android.kotlin.multiplatform.library")
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.ksp)
}

kotlin {
    android {
        namespace = "com.example.data"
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
            implementation(project(":di"))
            implementation(libs.koinCore)
            implementation(libs.bundles.ktor)
            implementation(libs.kotlinSerializationJson)
            implementation(libs.bundles.gitliveFirebase)
        }
        androidMain.dependencies {
            implementation(project(":domain"))
            implementation(libs.androidCoreKtx)
            implementation(libs.appcompat)
            implementation(libs.material)
            implementation(libs.bundles.koin)
            implementation(project.dependencies.platform(libs.firebaseBom))
            implementation(libs.bundles.firebase)
            implementation(libs.bundles.room)
            implementation(libs.preferencesDataStore)
            implementation("androidx.security:security-crypto:1.1.0")
        }
    }
}

dependencies {
    add("kspAndroid", libs.roomCompiler)
}
