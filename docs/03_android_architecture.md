# 📱 03: Android Studio & Jetpack Compose Architecture

The **PhotoTrek Journey Android App** is engineered with modern Android development standards:

---

## Tech Stack
* **Language**: Kotlin 2.0+
* **UI**: Jetpack Compose + Material 3 (LCARS Dark Theme)
* **Maps**: Google Maps Compose (`com.google.maps.android:maps-compose`)
* **Local Database**: Jetpack Room SQLite with Kotlin Coroutines Flow
* **Sensors**: Android SensorManager (Accelerometer + Geomagnetic Field)
* **Architecture**: Clean Architecture (Data -> Domain -> UI)

---

## Module Structure
* `data/local/`: Room Database, Entity, and DAO for offline waypoint caching.
* `data/repository/`: Single source of truth managing local cache and remote sync.
* `domain/solar/`: Pure Kotlin SunCalc astronomical engine.
* `domain/vrp/`: Offline Nearest-Neighbor + 2-Opt TSP routing algorithm.
* `sensors/`: Orientation listener for Augmented Reality Solar Azimuth HUD.
* `ui/screens/`: Compose screens for Map, Bucket List, VRP Itinerary, and Solar HUD.
