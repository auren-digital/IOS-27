# Architecture

## Initial structure
Begin with one Android app module and clear package boundaries. Split Gradle modules only when justified.

- app: Activity, HOME entry point, onboarding.
- launcher: app enumeration, home state, paging, folders, dock and launch.
- designsystem: colors, typography, shapes, spacing and reusable Compose elements.
- features: library, search, control center, notification surface, island, settings and widgets.
- data: DataStore preferences, layout persistence and backup.
- platform: wrappers around PackageManager, LauncherApps, RoleManager, AppWidgetHost and system settings.

## State and persistence
Compose renders immutable UI state. ViewModels expose StateFlow and accept intents. DataStore stores lightweight preferences. Add Room only for relational or query-heavy data. Repositories isolate platform APIs from UI.

## Platform constraints
- HOME: implement HOME intent and request Home role where supported.
- App discovery: use LauncherApps/PackageManager and respect package visibility.
- Notifications: notification-listener opt-in; never upload notification contents.
- Overlay: island requires special overlay permission and remains optional.
- Secure lock screen: cannot be replaced by an ordinary third-party app.
- Connectivity: restricted radio toggles must hand off to system panels.
- Widgets: use AppWidgetHost bind/configuration flows.
- Background work: avoid persistent polling for cosmetic effects.

## Quality
Unit tests for paging/folders/preferences; instrumentation tests for HOME/onboarding/app launch; manual OEM and screen-size tests; profile cold start, frame time, memory and battery.
