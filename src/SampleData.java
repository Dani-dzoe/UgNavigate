public class SampleData {

    public static Graph buildSample() {
        Graph g = new Graph();

        // ==============================
        // 1. ADD CAMPUS LANDMARK NODES
        // ==============================
        int bal = g.addNode("Balme Library", 5.651243, -0.186843);
        int night = g.addNode("Night Market", 5.654530, -0.186220);
        int bank = g.addNode("GCB Bank", 5.650521, -0.185734);
        int cedi = g.addNode("Cedi Conference Centre", 5.650742, -0.185499);
        int stadium = g.addNode("UG Stadium", 5.648988, -0.187215);
        int nblock = g.addNode("N Block", 5.651960, -0.190050);
        int jquartey = g.addNode("Jones-Quartey Building", 5.649981, -0.186017);
        int mainGate = g.addNode("Main Gate", 5.648046, -0.184365);
        int legonHall = g.addNode("Legon Hall", 5.653172, -0.187506);
        int akuafoHall = g.addNode("Akuafo Hall", 5.652310, -0.185950);
        int bushCanteen = g.addNode("Bush Canteen", 5.653740, -0.185118);
        int centralCaf = g.addNode("Central Cafeteria", 5.651800, -0.188500);
        int mathDept = g.addNode("Math Department", 5.652750, -0.189200);
        int hospital = g.addNode("UG Hospital", 5.654000, -0.183800);

        // ==============================
        // 2. ADD CONNECTIONS (Bidirectional Edges)
        // ==============================
        addBi(g, bal, cedi);
        addBi(g, bal, legonHall);
        addBi(g, bal, akuafoHall);

        addBi(g, cedi, bank);
        addBi(g, cedi, stadium);
        addBi(g, cedi, jquartey);

        addBi(g, bank, jquartey);

        addBi(g, stadium, jquartey);
        addBi(g, stadium, mainGate);

        addBi(g, legonHall, night);
        addBi(g, legonHall, bushCanteen);
        addBi(g, legonHall, centralCaf);

        addBi(g, bushCanteen, akuafoHall);
        addBi(g, bushCanteen, night);

        addBi(g, centralCaf, nblock);
        addBi(g, centralCaf, mathDept);

        addBi(g, nblock, mathDept);

        addBi(g, mainGate, hospital);

        return g;
    }

    // Helper to add edges with real distance
    private static void addBi(Graph g, int a, int b) {
        Node na = g.nodes.get(a);
        Node nb = g.nodes.get(b);
        double dist = Utils.haversineKm(na.lat, na.lon, nb.lat, nb.lon);
        g.addEdge(a, b, dist, true);
    }
}
