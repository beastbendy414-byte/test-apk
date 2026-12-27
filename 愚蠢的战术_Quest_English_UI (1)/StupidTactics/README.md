# Stupid Tactics 愚蠢的战术

A standalone Android utility designed for Meta Quest 3 (`eureka`) and Quest 3S (`panther`). The interface is English-first with small Chinese labels. It is a normal 2D Android app intended to be sideloaded and launched from Unknown Sources.

## Build

Open this folder in Android Studio. Install Android SDK Platform 35 and use the Gradle JDK bundled with Android Studio. Select **Build > Generate App Bundles or APKs > Build APK(s)**. The debug APK is written to `app/build/outputs/apk/debug/app-debug.apk`.

## Features

- Quest model, device code, Android version, OS build, kernel and ABI display.
- Read-only root verification by running `su -c id` and requiring `uid=0`.
- SukiSU Nova launcher when its manager is installed.
- Official Rootbeer releases and SukiSU Nova documentation links.
- Android document picker and system APK installer handoff.
- English-first rounded dark UI with Chinese accents.

## Root limitations

This app does **not** contain a kernel exploit and cannot create root by itself. It only verifies root that is already available and opens the SukiSU Nova manager if installed. Actual Quest root is highly firmware/build dependent; third-party methods can be temporary and can crash or permanently damage a headset. Check the upstream project's exact compatibility notes before using any root method. Do not flash boot/system partitions or run payloads for a different device/build.

The app does not bypass Gilla VR root detection, anti-cheat, or other app security checks. It does not silently install root payloads, modify protected game data, or claim success without a verified `uid=0` response.

## Package

Application ID: `com.stupidtactics.quest`  
Launcher label: `Stupid Tactics 愚蠢的战术`
