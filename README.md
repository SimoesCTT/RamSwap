# RamSwap

A no-root RAM swap manager for Android.

Creates and manages a swap file on your device using Shizuku (ADB shell privileges).

## Features

- Create a swap file (configurable size)
- Enable / disable swap
- No ads, no trackers, no network access

## Requirements

- Android 8.0+ (API 26+)
- **Shizuku** installed and running
  - https://github.com/RikkaApps/Shizuku/releases

## Why Shizuku?

Android's kernel blocks normal apps from calling `swapon` / `swapoff`.
Only root (uid=0) or ADB shell (uid=2000) can.

Shizuku gives the app a way to ask the ADB shell identity to run those commands.

## Building

Requires JDK 17+, Android SDK 34.

    gradle assembleDebug

APK lands in `app/build/outputs/apk/debug/app-debug.apk`.

## License

GPL-3.0-or-later

## Install

- **APK from Releases:** download the APK attached to a release on the
  [Releases page](../../releases) and open it on your Android device
  (allow installation from your browser/file manager when prompted).
  CI-built APKs are unsigned (release build) or debug-signed (fallback) —
  no signing key is stored in CI — so sign with your own key before
  redistributing if needed.
- **Build from source:** requires JDK 17 and the Android SDK; run
  `./gradlew assembleDebug` (or `gradle assembleDebug` if no wrapper is
  present) and install `app/build/outputs/apk/debug/app-debug.apk`.
