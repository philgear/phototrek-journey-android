# ⚡ 02: Vehicle Routing Problems with Time Windows (VRPTW) in Google Colab

This tutorial explains the mathematical formulation behind scheduling multi-waypoint photographic expeditions.

---

## The Mathematical Model

Let $G = (V, E)$ be a complete directed graph where:
* $V = \{0, 1, 2, \dots, n\}$ represents the set of waypoints ($0$ is Base Camp).
* $D_{ij}$ is the travel duration matrix between waypoint $i$ and $j$.
* Each waypoint $i \in V$ has:
  * A time window $[e_i, l_i]$ where $e_i$ is earliest arrival and $l_i$ is latest arrival.
  * A service duration $s_i$ for setting up optical equipment and shooting brackets.

### Constraints
1. **Each waypoint is visited exactly once:**
   $$\sum_{j \neq i} x_{ij} = 1, \quad \forall i \in V$$
2. **Time continuity with service duration:**
   $$t_j \ge t_i + s_i + D_{ij} - M(1 - x_{ij})$$
3. **Time window compliance:**
   $$e_i \le t_i \le l_i, \quad \forall i \in V$$

---

## Running in Google Colab
1. Open `notebooks/expedition_vrp_optimizer.ipynb` in Google Colab.
2. Enter your prospective GPS coordinates and desired light phase windows.
3. Run the cell to solve the optimal route sequence with Google OR-Tools in under 2 seconds.
