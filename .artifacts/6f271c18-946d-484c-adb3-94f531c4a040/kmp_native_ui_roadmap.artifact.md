# KMP Roadmap: Shared Business Logic & Native UI (SwiftUI + Jetpack Compose)

This roadmap outlines migrating **CitasSalon** to Kotlin Multiplatform (KMP) while keeping **100% native UI**: **Jetpack Compose on Android** and **SwiftUI on iOS**, sharing all domain logic, use cases, models, and data repositories in Kotlin.

---

## Architecture Overview

```
┌────────────────────────────────────────────────────────┐
│                        iOS App                         │
│                    (SwiftUI / Swift)                   │
└───────────────────────────▲────────────────────────────┘
                            │ Kotlin/Native Framework (.framework / XCFramework)
┌───────────────────────────┴────────────────────────────┐
│                    Shared KMP Kotlin Module            │
│  (Domain Use Cases, ViewModels / StateFlow, Repositories)│
└───────────────────────────▲────────────────────────────┘
                            │
┌───────────────────────────┴────────────────────────────┐
│                       Android App                      │
│                  (Jetpack Compose / Kotlin)            │
└────────────────────────────────────────────────────────┘
```

---

## Step-by-Step Migration Plan

### Step 1: Restructure into Shared KMP Modules
1. **Create a `:shared` KMP module** (or convert `:domain`, `:wallet:domain`, `:auth:domain`, etc. into KMP modules).
2. Configure Kotlin Multiplatform plugin targets:
   ```kotlin
   kotlin {
       androidTarget()
       iosX64()
       iosArm64()
       iosSimulatorArm64()
   }
   ```

### Step 2: Share Domain & Use Cases (`commonMain`)
- Move all use cases (`LoginUseCase`, `SaveAppointmentUseCase`, etc.) and domain entities into `commonMain`.
- Because domain code is pure Kotlin, it requires zero platform-specific code.

### Step 3: Share ViewModels & State Flow (Optional but Recommended)
- You can share ViewModels and StateFlows in KMP so that both Android (Compose) and iOS (SwiftUI) observe the exact same state objects and business workflows.
- Kotlin `StateFlow` compiles smoothly to Swift `ObservableObject` / `CurrentValueSubject` via Kotlin/Native.

### Step 4: Data Layer & Firebase on iOS
- **Ktor Client**: Works natively on both Android and iOS (`CIO` or `Darwin` engine).
- **Firebase**:
  - Since Firebase lacks official KMP iOS SDKs, use Kotlin `expect`/`actual` declarations for repository interfaces, or implement the data layer natively in Swift for iOS if Firebase Realtime Database is required on iOS, while keeping use cases shared in Kotlin.

### Step 5: Consuming in iOS (SwiftUI)
- Export the shared KMP module as an XCFramework (`linkReleaseFrameworkToApple` or `embedAndSignAppleFrameworkForXcode`).
- Import the framework into your Xcode iOS project and consume shared use cases and ViewModels directly in SwiftUI via `@ObservedObject` or `ObservableObject` wrappers.
