import java.util.*;

public class RouteFinder {

    static class DijkstraResult {
        double[] dist;
        int[] prev;
        DijkstraResult(int n) {
            dist = new double[n];
            prev = new int[n];
            Arrays.fill(dist, Double.POSITIVE_INFINITY);
            Arrays.fill(prev, -1);
        }
    }

    public static DijkstraResult dijkstra(Graph g, int src) {
        int n = g.nextId;
        DijkstraResult res = new DijkstraResult(n);
        res.dist[src] = 0.0;
        double[] dist = res.dist;
        boolean[] vis = new boolean[n];
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.comparingDouble(i -> dist[i]));
        pq.add(src);

        while (!pq.isEmpty()) {
            int u = pq.poll();
            if (vis[u]) continue;
            vis[u] = true;
            for (Edge e : g.adj.get(u)) {
                int v = e.to;
                double nd = dist[u] + e.weight;
                if (nd < dist[v]) {
                    dist[v] = nd;
                    res.prev[v] = u;
                    pq.add(v);
                }
            }
        }
        return res;
    }

    public static Route buildRouteFromPrev(int src, int dest, DijkstraResult res) {
        if (res.dist[dest] == Double.POSITIVE_INFINITY) return null;
        List<Integer> path = new ArrayList<>();
        for (int at = dest; at != -1; at = res.prev[at]) path.add(at);
        Collections.reverse(path);
        return new Route(path, res.dist[dest]);
    }

    public static Route aStar(Graph g, int start, int goal) {
        int n = g.nextId;
        double[] gScore = new double[n];
        double[] fScore = new double[n];
        int[] cameFrom = new int[n];
        Arrays.fill(gScore, Double.POSITIVE_INFINITY);
        Arrays.fill(fScore, Double.POSITIVE_INFINITY);
        Arrays.fill(cameFrom, -1);

        gScore[start] = 0.0;
        Node goalN = g.nodes.get(goal);
        Node startN = g.nodes.get(start);
        fScore[start] = Utils.haversineKm(startN.lat, startN.lon, goalN.lat, goalN.lon);

        PriorityQueue<Integer> open = new PriorityQueue<>(Comparator.comparingDouble(i -> fScore[i]));
        open.add(start);

        while (!open.isEmpty()) {
            int current = open.poll();
            if (current == goal) {
                List<Integer> path = new ArrayList<>();
                for (int at = current; at != -1; at = cameFrom[at]) path.add(at);
                Collections.reverse(path);
                double total = 0.0;
                for (int i = 0; i < path.size() - 1; i++) {
                    total += edgeWeight(g, path.get(i), path.get(i + 1));
                }
                return new Route(path, total);
            }
            for (Edge e : g.adj.get(current)) {
                int neighbor = e.to;
                double tentativeG = gScore[current] + e.weight;
                if (tentativeG < gScore[neighbor]) {
                    cameFrom[neighbor] = current;
                    gScore[neighbor] = tentativeG;
                    Node nb = g.nodes.get(neighbor);
                    double h = Utils.haversineKm(nb.lat, nb.lon, goalN.lat, goalN.lon);
                    fScore[neighbor] = gScore[neighbor] + h;
                    open.add(neighbor);
                }
            }
        }
        return null;
    }

    public static double edgeWeight(Graph g, int u, int v) {
        for (Edge e : g.adj.get(u)) if (e.to == v) return e.weight;
        return Double.POSITIVE_INFINITY;
    }

    public static double[][] floydWarshall(Graph g) {
        int n = g.nextId;
        double[][] dist = new double[n][n];
        for (int i = 0; i < n; i++)
            Arrays.fill(dist[i], Double.POSITIVE_INFINITY);
        for (int i = 0; i < n; i++) dist[i][i] = 0.0;
        for (var e : g.adj.entrySet()) {
            int u = e.getKey();
            for (Edge ed : e.getValue())
                dist[u][ed.to] = Math.min(dist[u][ed.to], ed.weight);
        }
        for (int k = 0; k < n; k++)
            for (int i = 0; i < n; i++)
                for (int j = 0; j < n; j++)
                    if (dist[i][k] + dist[k][j] < dist[i][j])
                        dist[i][j] = dist[i][k] + dist[k][j];
        return dist;
    }

    /** Generate up to K shortest alternative routes by removing edges from previous paths */
    public static List<Route> kShortestAlternatives(Graph original, int src, int dest, int K) {
        List<Route> out = new ArrayList<>();
        Graph g = original.copy();
        Route first = buildRouteFromPrev(src, dest, dijkstra(g, src));
        if (first == null) return out;
        out.add(first);

        for (int k = 1; k < K; k++) {
            boolean foundAlternative = false;
            Route last = out.get(out.size() - 1);
            for (int i = 0; i < last.path.size() - 1 && !foundAlternative; i++) {
                int u = last.path.get(i), v = last.path.get(i + 1);
                Graph tmp = original.copy();
                tmp.removeEdgeOnce(u, v);
                Route r = buildRouteFromPrev(src, dest, dijkstra(tmp, src));
                if (r != null && !containsRoute(out, r)) {
                    out.add(r);
                    foundAlternative = true;
                }
            }
            if (!foundAlternative) break;
        }
        out.sort(Comparator.comparingDouble(a -> a.distanceKm));
        return out;
    }

    private static boolean containsRoute(List<Route> routes, Route candidate) {
        String sig = routeSignature(candidate.path);
        for (Route r : routes)
            if (routeSignature(r.path).equals(sig)) return true;
        return false;
    }

    private static String routeSignature(List<Integer> path) {
        StringBuilder sb = new StringBuilder();
        for (int id : path) sb.append(id).append("-");
        return sb.toString();
    }

    /** Filter routes by landmark substring */
    public static List<Route> filterRoutesByLandmark(List<Route> candidates, Graph g, String landmark) {
        List<Route> out = new ArrayList<>();
        String lk = landmark.toLowerCase().trim();
        for (Route r : candidates) {
            for (int nid : r.path) {
                if (g.nodes.get(nid).name.toLowerCase().contains(lk)) {
                    out.add(r);
                    break;
                }
            }
        }
        return out;
    }
}
