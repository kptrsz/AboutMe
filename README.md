# AboutMe

What started in 2019 as a single-screen databinding exercise is now a small
Kotlin Multiplatform playground: one Compose UI that runs on Android, iOS and
desktop from the same code.

## Stack

- Kotlin Multiplatform with [Compose Multiplatform](https://www.jetbrains.com/compose-multiplatform/)
- Material 3, edge to edge on Android
- Version catalog + Gradle 9, AGP 9 with the new `com.android.kotlin.multiplatform.library` plugin for the shared module

## Layout

| Module | What it is |
|---|---|
| `shared` | All the UI and data. Android library, iOS framework and JVM target in one. |
| `androidApp` | Thin `ComponentActivity` around the shared `App()`. |
| `desktopApp` | Compose for Desktop window around the same `App()`. |
| `iosApp` | Xcode project consuming the `Shared` framework. |

The profile content itself lives in `shared/.../Profile.kt` — edit that one
file to make the app yours.

## Running it

Android:

```
./gradlew :androidApp:installDebug
```

Desktop:

```
./gradlew :desktopApp:run
```

iOS: open `iosApp/iosApp.xcodeproj` in Xcode and hit run. The Kotlin framework
is built automatically as part of the Xcode build.

Requires JDK 17+ and an Android SDK (and Xcode for the iOS app).
