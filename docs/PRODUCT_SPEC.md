# Product specification

## Definition
IOS-27 is a native Android launcher and optional visual companion layer. It is not an iOS port, emulator, virtual machine, firmware or Apple product.

## Users and devices
Android phone and tablet owners. Initial compatibility floor Android 8.0/API 26, with graceful feature fallbacks. OEM coverage includes AOSP/Pixel, Samsung One UI, Xiaomi/HyperOS, Motorola, Huawei/EMUI and other Android distributions where APIs permit.

## Principles
1. Real Android data only; no fabricated battery, media, app or notification state.
2. Every control works or opens the relevant Android system panel.
3. Android Keyguard remains the device security authority.
4. Responsive phones/tablets, portrait/landscape, cutouts and display scaling.
5. Adaptive performance and reduced effects.
6. No ads, analytics, telemetry or account requirement in the core launcher.
7. Accessibility: labels, contrast, scalable text and generous touch targets.

## Feature priorities
### P0 Foundation
- HOME role and onboarding.
- Enumerate launchable apps using supported APIs.
- Home grid, dock, app launch and persistent layout.
- Wallpaper and adaptive icon masks.
- Settings, reset and fallback to another launcher.

### P1 Daily launcher
- Multiple pages, edit mode, drag/reorder and folders.
- App Library with categories, A–Z and search.
- Local app search.
- DataStore persistence and JSON backup/restore.

### P2 System-inspired surfaces
- Control Center with supported actions; use Android system panels for restricted radios.
- Notification surface only with explicit notification-listener opt-in.
- Dynamic Island-inspired overlay only with optional overlay permission and real battery/media/timer state.
- Widgets through AppWidgetHost and system bind/configuration flows.
- Lock-screen-inspired visual layer only after Android Keyguard unlock.

### P3 Polish
- Motion system, reduced-motion option, adaptive blur/glass fallback.
- Performance profiles, original icon themes and English/Spanish localization.

## Acceptance criteria
- Explain each special permission before requesting it.
- User can always return to their previous launcher through Android Settings.
- No permission solely for cosmetic authenticity.
- Layout survives process death and restart.
- Core launcher works offline.
- Automated and manual device matrix passes before release.
