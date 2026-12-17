# IOS-27 — iOS-inspired Android experience

IOS-27 is an independent Android launcher and visual layer inspired by modern iPhone interaction patterns. It remains a genuine Android application.

**Important:** this project does not install, emulate, virtualize, or contain Apple's iOS. No root, bootloader changes, or firmware replacement are required.

## Goals
- Responsive home screen, pages, app icons, folders and dock.
- App Library and local Spotlight-style search.
- Control Center using Android-supported actions and system-panel handoffs.
- Optional Dynamic Island-inspired overlay showing real device/media state.
- Widgets through Android AppWidgetHost.
- Lock-screen-inspired visual companion that never replaces Android Keyguard.
- Adaptive animation/performance, accessibility and privacy-first defaults.

## Technology
Kotlin, Jetpack Compose, AndroidX, DataStore, Android Launcher APIs, AppWidgetHost and GitHub Actions.

## Compatibility
Initial target: Android 8.0+ (API 26), with feature-specific fallbacks. Validation must cover phones, tablets and multiple OEMs. Some system controls and system surfaces cannot be replaced by ordinary third-party apps.

## Build
Open in Android Studio with the Android SDK installed and run:

~~~bash
gradle :app:assembleDebug
~~~

Choose IOS-27 as the default Home app in Android Settings after installation. Keep another launcher available during testing.

## Research references
- [tiann/iDroid](https://github.com/tiann/iDroid): reference for understanding a true iOS runtime versus a visual Android experience. iDroid is a separate GPL-3.0 project; its source is not used here.
- [adnan120hz/launcher-ios-for-android](https://github.com/adnan120hz/launcher-ios-for-android): feature research for launcher gestures, system integrations, adaptive performance and honest platform-limit documentation.
- [jcbc03/ios-launcher](https://github.com/jcbc03/ios-launcher): lightweight Compose launcher and original-asset approach.
- [jrs8205/ARK-launcher](https://github.com/jrs8205/ARK-launcher): modern launcher architecture, persistence and widgets.
- [braniik/slate](https://github.com/braniik/slate): lightweight launcher patterns.

These projects inform research only. No source code, artwork, trademarks or proprietary assets are copied. Before importing any third-party material, review its exact license and preserve required notices.

## Status
Foundation stage. Product documentation and an initial Android scaffold are being established; build and device verification are still required.

Original artwork only. Not affiliated with, endorsed by, or sponsored by Apple Inc.
