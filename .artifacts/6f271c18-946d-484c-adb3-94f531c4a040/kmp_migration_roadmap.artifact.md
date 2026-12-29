# Kotlin Multiplatform (KMP) Migration Roadmap

This roadmap outlines the strategic steps required to migrate the **CitasSalon** Android application to a Kotlin Multiplatform (KMP) project supporting Android and iOS (and optionally Desktop/Web).

## Current Architecture Assessment

Your project is already structured into clean modular layers:
- **Domain Modules** (`:domain`, `:auth:domain`, `:info:domain`, `:wallet:domain`, `:profile:domain`): Pure Kotlin use cases and models. These are prime candidates for immediate conversion to KMP `commonMain`.
- **Data Modules** (`:data`, `:auth:data`, `:wallet:data`, etc.): Contains Ktor (which is fully KMP-ready), Room (supports KMP as of Room 2.7+), and Firebase (which requires special consideration on iOS since Firebase does not provide official KMP SDKs for all services).
- **Presentation / UI Modules** (`:presentation`, `:admin`, `:profile`, `:wallet`, etc.): Jetpack Compose (can be migrated to Compose Multiplatform for iOS UI sharing).

---

## Migration Roadmap

### Phase 1: Preparation & Gradle Setup
1. **Update Kotlin & Gradle Versions**: Ensure Kotlin is at version 2.0+ (already using Kotlin 2.4.10) with the Multiplatform plugin enabled.
2. **Define Shared Modules**: Identify which modules will become KMP modules (`commonMain`, `androidMain`, `iosMain`).

### Phase 2: Migrate Domain & Model Modules to KMP
Since your domain logic and data models (`:core:model`, `:domain`, `:auth:domain`, etc.) have zero Android framework dependencies:
1. Apply the `org.jetbrains.kotlin.multiplatform` plugin to domain build files.
2. Configure targets:
   ```kotlin
   kotlin {
       androidTarget()
       iosX64()
       iosArm64()
       iosSimulatorArm64()
   }
   ```
3. Move Kotlin source sets from `src/main/java` to `src/commonMain/kotlin`.

### Phase 3: Data Layer & Persistence Migration
1. **Ktor Networking**: Your Ktor API clients (`KtorWebServices`, `KtorClientProvider`) are already 100% KMP-compatible. Move them to `commonMain`.
2. **Room Database**: Upgrade Room to KMP version (Room 2.7.0+) to share local SQLite caching between Android and iOS.
3. **Firebase Services (Auth & Realtime Database)**:
   - Firebase does not provide official KMP SDKs for iOS Realtime Database.
   - **Alternative A**: Use community KMP Firebase libraries (e.g., *GitLive Firebase KMP*).
   - **Alternative B**: Abstract Firebase behind a KMP interface (`expect`/`actual`) or migrate backend calls to Ktor REST APIs.

### Phase 4: UI & Presentation Layer (Compose Multiplatform)
1. **Shared UI**: Transition Jetpack Compose screens in feature modules to **Compose Multiplatform** (`androidx.compose`) so UI code can be shared on iOS.
2. **Navigation**: Migrate Jetpack Navigation to a KMP-compatible navigation library (e.g., *Voyager* or *Jetpack Navigation 3*).

---

## Key Recommendations & Warnings

> [!WARNING]
> **Firebase on iOS**: Firebase Realtime Database and Auth lack official first-party KMP support for iOS. If your app relies heavily on Firebase Realtime Database real-time listeners, plan for either GitLive Firebase KMP or wrapping database calls behind Ktor backend endpoints.

> [!TIP]
> **Incremental Migration**: Start by migrating `:core:model` and `:domain` first. Because they have no platform dependencies, they will migrate smoothly without breaking your current Android app build.
