# AnimationRenderer

An Android video editing foundation with a Jetpack Compose dark interface and Media3-based GPU preview/export.

## Current functionality

- Import a local video with the Android system picker.
- Preview with Media3 ExoPlayer and the same OpenGL ES effect used for rendering.
- Choose Cartoon, Comic, Cel shading or Neon Illustration shader presets.
- Adjust stylisation, outline and colour-level controls.
- Render MP4 with Media3 Transformer and save to `Movies/AnimationRenderer` on Android 10+.

The AI Assistant, masking, tracking and background-removal screens are navigation foundations only. Their model and processing engines are not integrated. Persistent projects, effect stacks, custom presets, keyframes and selective per-clip effects are also planned work.

## Architecture

- `navigation/`: app destinations and Compose navigation host.
- `ui/screens/` and `ui/theme/`: screen composables and dark purple design system.
- `processing/`: editor state and Media3 preview coordination.
- `effects/`: GPU shader effects.
- `export/` and `storage/`: Media3 rendering and gallery storage.
- `ai/`, `masking/`, `tracking/`, `vision/`: service contracts for future on-device engines; no engine implementations are supplied.

## Build

Open the project in Android Studio and sync Gradle, or run `gradle --no-daemon assembleDebug` with Android SDK 35 installed. The project uses Android Gradle Plugin 8.7.3, Kotlin 2.0.21, Java 17 and AndroidX Media3 1.5.1.

GitHub Actions builds the debug APK using Java 17, Android SDK 35 and Gradle 8.9. The artifact is debug-signed and intended for testing, not store release.
