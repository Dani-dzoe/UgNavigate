import java.util.*;

public class Route {
    List<Integer> path;
    double distanceKm;
    double timeMin;

    public Route(List<Integer> p, double d) {
        path = new ArrayList<>(p);
        distanceKm = d;
        timeMin = (distanceKm / 5.0) * 60.0; // walking speed: 5 km/h
    }

    public String toString(Map<Integer, Node> nodes) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < path.size(); i++) {
            sb.append(nodes.get(path.get(i)).name);
            if (i < path.size() - 1) sb.append(" -> ");
        }
        sb.append(String.format("  [%.3f km, %.0f min]", distanceKm, timeMin));
        return sb.toString();
    }
}
