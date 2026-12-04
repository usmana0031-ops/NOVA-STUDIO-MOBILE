# NOVA STUDIO MOBILE

Native Android video-editor starter project built with Kotlin, Jetpack Compose and AndroidX Media3.

## Current starter features
- Native Android application (not a WebView)
- Dark premium NOVA interface
- Import a video from device storage
- Video playback using AndroidX Media3
- GitHub Actions workflow to build a debug APK in the cloud

## Build APK on GitHub
1. Upload the contents of this ZIP to the root of your `NOVA-STUDIO-MOBILE` repository.
2. Open the repository's **Actions** tab.
3. Select **Build NOVA Studio Android APK** and run it, or push a commit to `main`.
4. Wait for the workflow to finish successfully.
5. Open the completed workflow run and download the `NOVA-STUDIO-MOBILE-debug-apk` artifact.
6. Extract the artifact ZIP to get `app-debug.apk`.

## Build locally
Requires JDK 17, Android SDK and Gradle 8.9:
```bash
gradle assembleDebug
```

## Important
This is the first buildable foundation, not the finished professional editor. Advanced multi-track editing, effects, transitions, rendering/export, and generative AI are not implemented yet. High-quality text-to-video generation generally needs compatible AI models and substantial compute; it must not be represented as available offline until implemented and tested.
