# Animation Renderer (Android GPU MVP)

A native Android starter project that applies a custom OpenGL ES fragment shader to video frames for preview and MP4 export.

## Included in this first build
- Select a local video using Android's system picker.
- Live preview through Media3 ExoPlayer with the same GPU effect.
- Cartoon, comic, cel-shading and neon presets.
- Sliders for posterisation strength, outline strength and colour levels.
- Export processed MP4 with Media3 Transformer; original audio is retained by default.
- On Android 10+, export is copied into `Movies/AnimationRenderer` in the gallery.

## Build
1. Install Android Studio on a Windows, macOS or Linux computer.
2. Extract this folder.
3. In Android Studio choose **Open** and select the `AnimationRenderer` folder.
4. Allow Gradle to sync and download dependencies.
5. Connect an Android phone with USB debugging enabled, or create an emulator.
6. Press **Run**.

The project uses Android Gradle Plugin 8.7.3, Kotlin 2.0.21, compile SDK 35 and AndroidX Media3 1.5.1. Android Studio may ask to install SDK 35.

## Notes / limitations
- This is a GPU shader stylisation engine, not an AI anime redrawer. It posterises colour and detects local luminance edges. It cannot preserve or invent hand-drawn anime details like a generative model.
- Export performance depends on the phone's video decoder, encoder, GPU and thermal state. Start with short 720p clips when testing.
- The app needs Android Studio/Gradle to build an installable APK. This source package is not itself an APK.
- The source has not been compiled or run on a physical device in this environment. Treat it as an initial developer build and expect device/API-specific fixes during first Android Studio sync or testing.

## Build an APK in the cloud (without installing Android Studio)

This project includes a GitHub Actions workflow at `.github/workflows/build-apk.yml`.
Upload the project contents to a GitHub repository, open the repository's **Actions** tab,
run **Build Android APK**, then download the `AnimationRenderer-debug-apk` artifact from
the completed run. The APK inside is a debug-signed APK for testing, not a release-signed
store submission. The first build may reveal source or dependency issues that need fixing.
