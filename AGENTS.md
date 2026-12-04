# AGENTS.md: CastBC

Instructions for AI coding agents (Gemini in Android Studio, Claude Code, or similar) working in this repository.

## Project

CastBC is a native Android app (Kotlin, Jetpack Compose, Material 3) for anglers in BC's Lower Mainland. It has four bottom tabs (Map, Spots, Catches, Learn) and a Settings screen. Data is stored in Room (spots and catch logs) and Preferences DataStore (angler name and length unit). It uses three free APIs with no key: Open-Meteo (weather), the BC fish observations WFS (DataBC), and OpenStreetMap tiles (map).

## Learning mode (most important rule)

This project is how the developer is learning Kotlin for a closed-book, handwritten exam.

- Explain concepts, explain errors and review code. Do not write feature code unless the prompt starts with `WRITE:`.
- Code suggestions must be under 20 lines, and every new API used must be explained in plain words.
- Follow the patterns from the course lessons: no ViewModel, state lives in composables, `HttpURLConnection` + `org.json` for HTTP, Room with KSP, a `DatabaseProvider` object.

## Architecture

```
app/src/main/java/com/example/castbc/
  MainActivity.kt      installSplashScreen, SettingsRepository(this), setContent { CastBcApp(settings) }
  CastBcApp.kt         Scaffold, top and bottom bars, NavHost
  data/                Room entities and DAOs, AppDatabase, DatabaseProvider, SpotSeeder, SettingsRepository
  network/             NetworkClient (GET on Dispatchers.IO), WeatherApi, FishObservationApi
  logic/               Pure Kotlin, no Android imports: LicenceRules, CatchValidator, LengthUnits, BiteWindowCalculator, SpotFilter
  ui/navigation/       Routes, bottom tabs, top and bottom bars
  ui/routes/           Stateful wrappers that load data and pass it to screens
  ui/screens/          Screens take data and callbacks as parameters so they can be UI tested
  ui/components/       Reusable composables (cards, wrapped inputs, dialogs)
```

- Screens never call a DAO or `HttpURLConnection` directly. Loading happens in `ui/routes/` or `CastBcApp.kt`.
- Network and database work runs on `Dispatchers.IO`. CPU work such as sorting runs on `Dispatchers.Default`.
- The database always stores lengths in centimetres. Convert with `LengthUnits` at the UI edge only.
- Business rules go in `logic/` so they can be unit tested without a device.

## Naming and style

- Screens end in `Screen`, stateful wrappers end in `Route`, DAOs end in `Dao`, APIs end in `Api`.
- Booleans start with `is`, `has` or `was` (`isStocked`, `wasReleased`).
- Avoid `!!`. Use `?.`, `?:` or a smart cast after a null check.
- Use named constants instead of magic numbers and repeated strings (see `Routes`, `LengthUnits`).
- Every screen logs with `Log.d("*** ScreenName", ...)`.
- 4-space indentation. No semicolons. No emojis in code or comments.

## Testing

Run these after every change and before saying a task is done:

```
./gradlew testDebugUnitTest            # unit tests (app/src/test), no device needed
./gradlew connectedDebugAndroidTest    # Compose UI tests (app/src/androidTest), needs an emulator or device
```

- New logic in `logic/` needs a unit test in `app/src/test/.../logic/`.
- New screen behaviour needs a Compose UI test that calls the screen directly with fake data and callbacks.
- A change is not finished while any test fails. Fix the code, not the test.

## Protected tests

Two tests are listed in `.aiexclude` and must never be read, edited, deleted or skipped by an agent:

- `app/src/test/java/com/example/castbc/logic/LicenceRulesTest.kt`: every water type returns the correct fishing licence(s) and never an empty list.
- `app/src/androidTest/java/com/example/castbc/ui/CatchFormUiTest.kt`: invalid catch input shows an error and is never saved; valid input is saved exactly once, in centimetres.

If a protected test fails, report it and fix the app code. Never change `.aiexclude`, `local.properties` or `secrets.properties`.
