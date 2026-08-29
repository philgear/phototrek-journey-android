# 🏔️ PhotoTrek Journey — The Great American Expedition Companion

[![Android CI](https://github.com/philgear/phototrek-journey-android/actions/workflows/android-ci.yml/badge.svg)](https://github.com/philgear/phototrek-journey-android/actions)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.0.21-purple.svg)](https://kotlinlang.org)
[![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-2024.11-green.svg)](https://developer.android.com/jetpack/compose)
[![Google Maps](https://img.shields.io/badge/Google%20Maps-Platform-blue.svg)](https://developers.google.com/maps)
[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](LICENSE)

An open-source Android Studio application and educational repository teaching field landscape photographers, developers, and GIS enthusiasts how to plan transcontinental expeditions combining:
1. **3D Virtual Photogrammetry & Scouting in Google Earth**
2. **Operations Research & Vehicle Routing with Time Windows (VRPTW) in Google Colab (OR-Tools)**
3. **A Modern Native Android Cockpit (Jetpack Compose + Maps Compose + AR Solar HUD)**

---

## 📱 App Highlights & Architecture

* **🗺️ Interactive Map Atlas**: Google Maps Compose with custom waypoint markers, category filtering, and camera fly-tos.
* **📋 The Great American Bucket List**: Offline-first Room SQLite tracking of iconic American photographic waypoints with live quest completion progress.
* **🧭 Augmented Reality Solar HUD**: Live compass and gyroscope orientation tracking displaying real-time Sun Azimuth, Altitude, and Golden Hour offsets.
* **⚡ Offline VRP Route Solver**: Pure Kotlin implementation of the Traveling Salesperson Problem with Time Windows to calculate optimal multi-destination itineraries.
* **📍 Local Guide Deep-Links**: 1-tap navigation into Google Maps turn-by-turn driving directions.

---

## 🚀 Quickstart & Setup

### 1. Android Studio Setup
1. Clone the repository:
   ```bash
   git clone https://github.com/philgear/phototrek-journey-android.git
   ```
2. Open the project in **Android Studio Ladybug (2024.2+)** or newer.
3. Add your Google Maps API Key in `local.properties`:
   ```properties
   MAPS_API_KEY=YOUR_GOOGLE_MAPS_API_KEY
   ```
4. Sync Gradle and run on an Android device or emulator (Android 8.0+ / API 26+).

### 2. Google Colab Optimization Notebook
* Navigate to `notebooks/expedition_vrp_optimizer.ipynb`
* Open directly in Google Colab to run the Python + OR-Tools routing solver and export 3D KML files for Google Earth.

---

## 📚 Educational Guides

* [🛰️ 01: Virtual Scouting & Photogrammetry in Google Earth](docs/01_google_earth_scouting.md)
* [⚡ 02: Vehicle Routing Problems with Time Windows (VRPTW) in Google Colab](docs/02_vehicle_routing_colab.md)
* [📱 03: Android Studio & Jetpack Compose Architecture](docs/03_android_architecture.md)
* [📍 04: Google Maps Local Guide & Deep Link Integration](docs/04_local_guide_integration.md)

---

## 📄 License

Licensed under the **Apache License 2.0**. See [LICENSE](LICENSE) for details.
