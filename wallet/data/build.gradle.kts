plugins {
    alias(libs.plugins.kotlin.multiplatform)
    id("com.android.kotlin.multiplatform.library")
}

kotlin {
    android {
        namespace = "com.example.wallet.data"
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
            implementation(project(":wallet:domain"))
            implementation(project(":data"))
            implementation(project(":di"))
            implementation(libs.koinCore)
        }
        androidMain.dependencies {
            implementation(project.dependencies.platform(libs.firebaseBom))
            implementation(libs.bundles.firebase)
            implementation(libs.bundles.koin)
        }
    }
}
