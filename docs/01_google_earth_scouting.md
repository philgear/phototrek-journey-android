# 🛰️ 01: Virtual Scouting & Photogrammetry in Google Earth

Landscape photography demands precise planning. This guide covers how to scout prospective tripod vantage points in Google Earth to evaluate line-of-sight and horizon sunlight occlusions.

---

## 1. Enabling Photorealistic 3D Mesh
* In Google Earth (Web or Pro Desktop), toggle **3D Buildings & Terrain**.
* Navigate to your prospective vantage point (e.g., *Watchman Peak, Crater Lake* or *Timberline Lodge, Mount Hood*).
* Hold **Shift + Left Click Drag** to tilt the camera to eye-level (5.5 feet off the ground).

---

## 2. Lens Field of View (FOV) Emulation
* Adjust camera zoom to emulate standard focal lengths:
  * **16mm Ultra-Wide**: $107^\circ$ FOV — broad sweeping vistas.
  * **24mm Wide**: $84^\circ$ FOV — classic landscape balance.
  * **50mm Standard**: $46^\circ$ FOV — natural human perspective.
  * **135mm / 200mm Telephoto**: $18^\circ / 12^\circ$ FOV — mountain face compression.

---

## 3. Sunlight Slider & Shadow Raycasting
* Use Google Earth's **Sunlight Slider** to simulate the sun's trajectory across any target date.
* Observe when high alpine ridges occlude the valley below. In deep canyons, direct light may end 45 minutes before astronomical sunset.

---

## 4. Exporting Waypoint KML / GeoJSON
* Place a placemark at the exact tripod location.
* Export as KML to import directly into the **PhotoTrek Journey Android App** or the **Google Colab VRP Optimizer**.
