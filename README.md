# UGNavigate - Optimal Routing on University of Ghana Campus
---

```markdown
# UGNavigate - Optimal Routing on University of Ghana Campus

## 📌 Overview
UGNavigate is a Java console application that helps users find optimal walking routes between locations on the University of Ghana campus.

It supports:
- **Shortest path calculation** using Dijkstra’s Algorithm
- **Heuristic search** using A* Search (straight-line distance)
- **All-pairs shortest path** precomputation with Floyd–Warshall
- **Landmark-based route filtering** (only show routes that pass through a certain landmark)
- **Up to 3 alternative routes** for the same start–end points
- **Campus map printing** (adjacency list with coordinates & distances)

---

## 🚀 Features
1. **Node listing** – View all campus landmarks with IDs.
2. **Map printing** – See the adjacency list of the graph with distances.
3. **Shortest route calculation** – Using Dijkstra’s Algorithm.
4. **A\* Search routing** – Fast route-finding using heuristics.
5. **Multiple route alternatives** – Generate up to 3 different paths between locations.
6. **Landmark filtering** – Only show routes that pass through a certain place (e.g., "bank").
7. **Realistic distances** – Calculated using the haversine formula based on real coordinates.
8. **UG Campus dataset** – Pre-loaded with popular UG landmarks:
    - Balme Library
    - Cedi Conference Centre
    - GCB Bank
    - UG Stadium
    - Main Gate
    - Legon Hall
    - Bush Canteen
    - UG Hospital
    - Night Market
    - Akuafo Hall
    - Central Cafeteria
    - N Block
    - Math Department

---

## 📂 Project Structure
```

UGNavigate/
├── src/
│   ├── AppMain.java          # Main application entry point with menu
│   ├── Graph.java            # Graph structure (nodes, edges, print map)
│   ├── Node.java             # Node model (id, name, coordinates)
│   ├── Edge.java             # Edge model (connection between nodes)
│   ├── Route.java            # Route model (path list, distance, time)
│   ├── RouteFinder.java      # Algorithms: Dijkstra, A\*, Floyd–Warshall, K-shortest, landmark filter
│   ├── Utils.java            # Haversine distance utility
│   └── SampleData.java       # UG campus dataset
└── README.md

````

---

## 🛠 Algorithms Used
- **Dijkstra’s Algorithm** – Finds the shortest path from a single source to all destinations.
- **A\* Search** – Uses heuristic (straight-line distance) to speed up route-finding.
- **Floyd–Warshall** – Precomputes all shortest paths between every pair of nodes.
- **Haversine Formula** – Calculates real distances between two latitude/longitude coordinates.
- **K-shortest alternatives** – Generates up to 3 different routes by removing edges from previous shortest paths.
- **Landmark filtering** – Filters out routes that don’t pass through a user-specified landmark.

---

## ▶ Running the Project


### 1️⃣ Compile
From the `UGNavigate` folder:
```bash
javac src/*.java
````

### 2️⃣ Run

```bash
java -cp src AppMain
```

---

## 📋 Menu Options

When you run the app, you will see:

```
UGNavigate - Console Routing App

Menu:
1) List nodes
2) Print campus map (adjacency list)
3) Find routes (up to 3 alternatives)
4) Find route (A* search)
0) Exit
Choice:
```

---

## 🖥 Example Usage

### **1) List nodes**

```
Choice: 1
0 : Balme Library
1 : Night Market
2 : GCB Bank
3 : Cedi Conference Centre
4 : UG Stadium
5 : N Block
6 : Jones-Quartey Building
7 : Main Gate
8 : Legon Hall
9 : Akuafo Hall
10 : Bush Canteen
11 : Central Cafeteria
12 : Math Department
13 : UG Hospital
```

---

### **2) Find routes with landmark filtering**

```
Choice: 3
Enter start node id: 7
Enter destination node id: 0
Optional landmark (or press Enter to skip): bank

Possible routes:
Main Gate -> UG Stadium -> Cedi Conference Centre -> GCB Bank -> Jones-Quartey Building -> Balme Library  [1.743 km, 21 min]
Main Gate -> UG Stadium -> Cedi Conference Centre -> Balme Library  [1.623 km, 19 min]
...
```
---


### **3) Print the map**

```
Choice: 2

=== Campus Map (Adjacency List) ===
 0) Balme Library          (5.651243, -0.186843)
     -> Cedi Conference Centre : 0.155 km
     -> Legon Hall               : 0.250 km
     -> Akuafo Hall              : 0.200 km
 1) Night Market           (5.654530, -0.186220)
     -> Legon Hall               : 0.150 km
     -> Bush Canteen             : 0.200 km
...
====================================
```


## 🧠 Extending the Project

* **Add more landmarks** – Edit `SampleData.java` and add new `addNode()` and `addBi()` calls.
* **Add real-time traffic** – Update edge weights dynamically from an API.
* **Add GUI** – Replace `AppMain.java` with a JavaFX or Swing interface for interactive maps.

---

## 👨‍💻 Authors

* DCIT 204 Group Project
* Developed in Java, University of Ghana

