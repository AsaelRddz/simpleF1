# simpleF1

An Android project built with Kotlin, Jetpack Compose, and Material 3.

This project is powered by [OpenF1](https://openf1.org).

OpenF1's source code is available on [GitHub](https://github.com/br-g/openf1).

## Getting started

1. Open the project in Android Studio.
2. Install Android SDK 37 and sync the Gradle project.
3. Run the `app` configuration on an emulator or device running Android 12 (API 31) or newer.

To build a debug APK from the command line:

```sh
./gradlew assembleDebug
```

The APK is generated in `app/build/outputs/apk/debug/`.

## Project structure

The source layout follows MarketLab's organization:

```text
app/src/main/java/com/example/simplef1/
├── MainActivity.kt
├── presentation/
│   ├── features/home/    # Screens, ViewModels, and UI states by feature
│   ├── components/
│   │   └── states/       # Shared loading and error components
│   ├── navigation/       # Routes and navigation
│   └── theme/            # Compose colors, typography, and theme
├── domain/
│   ├── model/           # Domain models
│   └── repository/      # Repository contracts
├── data/
│   ├── remote/dto/      # API services and network models
│   ├── mapper/          # Data-to-domain mappings
│   └── repository/      # Repository implementations
└── di/                  # Dependency providers
```

Android resources remain in `app/src/main/res/`, JVM tests in `app/src/test/`,
and instrumented tests in `app/src/androidTest/`. Dependency versions are
centralized in `gradle/libs.versions.toml`.
