# CastBC

A native Android app for anglers in British Columbia's Lower Mainland. CastBC shows where to fish on a map, tells you which fishing licence a spot needs, pulls live weather and government fish records for each spot, and keeps a personal log of your catches.

Built with Kotlin and Jetpack Compose as a term project for COMP 3717 (Mobile Development) at BCIT.

<p align="center">
  <img src="docs/screenshots/map.png" width="260" alt="Map of fishing spots coloured by water type" />
  <img src="docs/screenshots/spot-detail.png" width="260" alt="Spot detail with licence, weather and bite windows" />
  <img src="docs/screenshots/catches.png" width="260" alt="Catch log" />
</p>

## Features

- **Map of 16 Lower Mainland spots** on OpenStreetMap, with markers coloured by water type: freshwater, tidal, or tidal boundary.
- **Licence guidance per spot.** Freshwater spots need the provincial licence, tidal spots need the federal tidal licence, and boundary waters (like the Fraser at Mission) show both, with a note about where the boundary is.
- **Live weather** for each spot: temperature, wind, pressure, sunrise and sunset.
- **Bite windows** worked out from sunrise and sunset (dawn and dusk).
- **Species recorded here**, from the BC government's fish observation database. Records are filtered to within 5 km of the spot, so lakes that share a name elsewhere in BC are left out.
- **Search and filters** by name, freshwater, tidal, stocked lakes and favourites. Long press a spot to favourite it.
- **Catch log** stored on the device: species, length, weight, method, released or kept, and notes. Add, edit and delete, with validation and a confirmation before deleting.
- **Settings** for the angler's name and the length unit (cm or inches). Lengths are always stored in centimetres and converted for display.
- **Learn tab** with short guides on species, techniques and licences.
- Splash screen, custom app icon, and loading, error and empty states throughout.

## Tech stack

| Area | Used |
| --- | --- |
| Language and UI | Kotlin, Jetpack Compose, Material 3 |
| Navigation | Navigation Compose (bottom tabs, typed route arguments) |
| Local database | Room (with KSP), seeded from a bundled JSON file |
| Settings | Preferences DataStore, read as Kotlin `Flow`s with `collectAsState` |
| Networking | `HttpURLConnection` + `org.json`, coroutines on `Dispatchers.IO` |
| Map | osmdroid with OpenStreetMap tiles |
| Testing | JUnit 4 unit tests, Compose UI tests |

## APIs (all free, no key needed)

- [Open-Meteo](https://open-meteo.com/): current weather, sunrise and sunset.
- [BC Fish Observations (DataBC WFS)](https://catalogue.data.gov.bc.ca/): `WHSE_FISH.FISS_FISH_OBSRVTN_PNT_SP`, queried by gazetted water body name. Each record is parsed into a `Map<String, Any?>`, filtered by distance, then reduced to a sorted species list on `Dispatchers.Default`.
- [OpenStreetMap](https://www.openstreetmap.org/) map tiles, used under the OSM tile usage policy.

## Architecture

```
app/src/main/java/com/example/castbc/
  MainActivity.kt      Splash screen, creates SettingsRepository, setContent { CastBcApp(...) }
  CastBcApp.kt         Scaffold, top and bottom bars, NavHost, shared state (spots, settings)
  data/                Room entities and DAOs, AppDatabase, DatabaseProvider, SpotSeeder, SettingsRepository
  network/             NetworkClient (shared GET), WeatherApi, FishObservationApi
  logic/               Pure Kotlin rules: LicenceRules, CatchValidator, LengthUnits, BiteWindowCalculator, SpotFilter
  ui/navigation/       Route constants, bottom tabs, app bars
  ui/routes/           Stateful wrappers that load data with coroutines and pass it down
  ui/screens/          Screens that take data and callbacks as parameters
  ui/components/       Reusable cards, wrapped inputs, dialogs
```

Design choices:

- **Screens don't know where data comes from.** Each screen takes plain data and callbacks, and the `ui/routes/` wrappers do the loading. That makes every screen easy to UI test with fake data.
- **Business rules live in `logic/` with no Android imports**, so they run as fast JVM unit tests.
- **Wrapped inputs report changes to their owner** (state hoisting): `SearchField(query, onQueryChange)`, `SpeciesRadioList(selected, onSelected)`, `LengthUnitRadioList(selected, onSelected)`.
- **Async work uses the right dispatcher:** `IO` for network and database, `Default` for sorting, `Main` for UI state.

## Testing

```
./gradlew testDebugUnitTest            # 33 unit tests, no device needed
./gradlew connectedDebugAndroidTest    # 7 Compose UI tests, needs an emulator or device
```

- **Unit tests:** licence rules, catch validation, unit conversion, bite windows, spot filters, seed-data parsing, and API response parsing (including JSON nulls and same-name lakes).
- **UI tests:** the catch form (invalid input is never saved; valid input is saved once, in centimetres, and the form clears) and spot search and filters.

## AI-assisted development

The project was built with an AI coding agent under explicit rules:

- [`AGENTS.md`](AGENTS.md) sets the agent's rules: a learning mode (explain and review, only write feature code on request), the architecture and naming conventions, and the test commands it must run before finishing.
- [`.aiexclude`](.aiexclude) blocks the agent from two protected tests, `LicenceRulesTest` and `CatchFormUiTest`, so it can't weaken the checks on the app's most important behaviour. The same files are blocked for Claude Code through deny rules in [`.claude/settings.json`](.claude/settings.json).

## Getting started

1. Clone the repo and open it in Android Studio (recent stable version).
2. Let Gradle sync. Android Studio creates `local.properties` with your SDK path.
3. Run the `app` configuration on an emulator or a device running Android 7.0 (API 24) or newer.

No API keys are needed.

## Disclaimer

CastBC is a student project. Spot details, species lists and licence guidance are simplified and may be out of date. Always check the current [BC Freshwater Fishing Regulations](https://www2.gov.bc.ca/gov/content/sports-culture/recreation/fishing-hunting/fishing) and [DFO Pacific recreational fishing rules](https://www.pac.dfo-mpo.gc.ca/fm-gp/rec/index-eng.html) before you fish.

## Data credits

- Weather data by [Open-Meteo](https://open-meteo.com/) (CC BY 4.0).
- Fish observation data from the Province of British Columbia, under the Open Government Licence - British Columbia.
- Map data © [OpenStreetMap](https://www.openstreetmap.org/copyright) contributors.
