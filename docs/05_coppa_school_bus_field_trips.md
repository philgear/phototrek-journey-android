# 🚌 05: COPPA-Compliant School Bus & Field Trip Planning

Field trips are vital experiential learning opportunities for K-12 students, yet organizing them involves intense logistical and legal constraints:
1. **Strict Return Time Windows:** School buses must return to campus before afternoon dismissal bells (e.g. 03:00 PM) to avoid stranding regular bus routes.
2. **Tight District Budgets:** Mileage fuel consumption, driver hourly wages, and student admission costs must be calculated and contained.
3. **Children's Online Privacy Protection Act (COPPA) & FERPA Compliance:** Apps used by educators and drivers must strictly protect student privacy.

---

## 🛡️ 1. COPPA & FERPA Compliance Architecture

The **PhotoTrek Journey** application follows a strict **Zero-PII (Personally Identifiable Information)** privacy architecture:

* **Zero Student Identity Storage:** No student names, ages, grades, photos, or biometric data are ever collected, stored, or transmitted over network sockets.
* **Anonymous Numeric Headcount:** The on-bus passenger tracker uses simple integer state tallies (`expectedCount = 28`, `boardedCount = 28`).
* **Offline-First Local Execution:** All routing calculations, time-window evaluations, and headcount state exist locally in device memory with zero third-party tracking or ad SDKs.

---

## ⏱️ 2. The School Bus Routing Problem (SB-VRPTW)

Unlike standard vehicle routing, school buses operate under unique vehicle dynamics:
* **Speed Profile:** Regulated 40-50 MPH maximum speed limits.
* **Loading/Unloading Slacks:** A minimum of 10-15 minutes of buffer per stop for headcount verification, seatbelt checks, and bus parking egress.
* **Hard Dismissal Bell Constraint:**
  $$T_{\text{arrival at school}} \le T_{\text{dismissal bell}} - 15\text{ minutes}$$

---

## 💰 3. Field Trip Budget Optimization

The cost model computes real-time expenses per student:

$$\text{Total Cost} = \left(\frac{\text{Miles}}{\text{MPG}} \times \text{Fuel Price}\right) + (\text{Hours} \times \text{Driver Wage}) + (N_{\text{students}} \times \text{Ticket Price})$$

$$\text{Cost Per Student} = \frac{\text{Total Cost}}{N_{\text{students}}}$$

---

## 🎙️ 4. STEM & History "Teachable Moments"
As the bus navigates to destination waypoints, location-aware prompts provide teachers and drivers with discussion topics over the bus intercom (e.g. river hydrology when crossing bridges, or volcanic stratigraphy when passing mountain cuts).
