# مدیر مالی

The repository includes the PWA source bundle in `ModirMali-PWA.zip` and an Android WebView app that packages it as an APK.

## Build the APK

Run the **Build Android APK** workflow from the Actions tab, or build locally with Android SDK 35 and JDK 17:

```bash
gradle --no-daemon -p android assembleDebug
```

The APK is written to `android/app/build/outputs/apk/debug/app-debug.apk`. The GitHub Actions workflow uploads the same file as the `modirmali-android-apk` artifact.

The app bundles the PWA and serves it from Android's secure app-assets origin, so Web Crypto and IndexedDB work without hosting the PWA separately. Internet access is used for online features such as live prices.