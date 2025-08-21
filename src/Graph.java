import java.util.*;

public class Graph {
    Map<Integer, Node> nodes = new HashMap<>();
    Map<Integer, List<Edge>> adj = new HashMap<>();
    int nextId = 0;

    public int addNode(String name, double lat, double lon) {
        int id = nextId++;
        nodes.put(id, new Node(id, name, lat, lon));
        adj.put(id, new ArrayList<>());
        return id;
    }

    public void addEdge(int a, int b, double km, boolean bidir) {
        adj.get(a).add(new Edge(b, km));
        if (bidir) adj.get(b).add(new Edge(a, km));
    }

    public void removeEdgeOnce(int a, int b) {
        adj.get(a).removeIf(e -> e.to == b);
    }

    public Graph copy() {
        Graph g = new Graph();
        g.nextId = this.nextId;
        for (var entry : nodes.entrySet()) {
            Node n = entry.getValue();
            g.nodes.put(n.id, new Node(n.id, n.name, n.lat, n.lon));
            g.adj.put(n.id, new ArrayList<>());
        }
        for (var e : adj.entrySet()) {
            int u = e.getKey();
            for (Edge ed : e.getValue()) {
                g.adj.get(u).add(new Edge(ed.to, ed.weight));
            }
        }
        return g;
    }
        // Graph.java (add to the Graph class)
    public void printMap() {
        System.out.println("\n=== Campus Map (Adjacency List) ===");
        for (int id = 0; id < nextId; id++) {
            Node n = nodes.get(id);
            System.out.printf("%2d) %-22s (%.6f, %.6f)%n", id, n.name, n.lat, n.lon);
            List<Edge> neighbors = adj.get(id);
            if (neighbors == null || neighbors.isEmpty()) {
                System.out.println("     (no connections)");
                continue;
            }
            for (Edge e : neighbors) {
                Node nb = nodes.get(e.to);
                System.out.printf("     -> %-22s : %6.3f km%n", nb.name, e.weight);
            }
        }
        System.out.println("====================================\n");
    }

}
