import java.util.*;
public class AppMain {
    public static void main(String[] args) {
        Graph g = SampleData.buildSample();
        Scanner sc = new Scanner(System.in);

        System.out.println("UGNavigate - Console Routing App");

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1) List nodes");
            System.out.println("2) Print campus map (adjacency list)");
            System.out.println("3) Find routes (up to 3 alternatives)");
            System.out.println("4) Find route (A* search)");
            System.out.println("0) Exit");
            System.out.print("Choice: ");
            String choice = sc.nextLine().trim();

            if (choice.equals("0")) break;

            switch (choice) {
                case "1":
                    for (var e : g.nodes.entrySet())
                        System.out.println(e.getKey() + " : " + e.getValue().name);
                    break;
                case "2":
                    g.printMap();
                    break;
                case "3":
                    System.out.print("Enter start node id: ");
                    int s = Integer.parseInt(sc.nextLine().trim());
                    System.out.print("Enter destination node id: ");
                    int t = Integer.parseInt(sc.nextLine().trim());
                    System.out.print("Optional landmark (or press Enter to skip): ");
                    String landmark = sc.nextLine().trim();
                    List<Route> routes = RouteFinder.kShortestAlternatives(g, s, t, 3);
                    if (!landmark.isEmpty()) {
                        routes = RouteFinder.filterRoutesByLandmark(routes, g, landmark);
                        if (routes.isEmpty()) {
                            System.out.println("No routes found passing through landmark \"" + landmark + "\".");
                            break;
                        }
                    }
                    if (routes.isEmpty()) {
                        System.out.println("No routes found.");
                        break;
                    }
                    System.out.println("\nPossible routes:");
                    for (Route r : routes) System.out.println(r.toString(g.nodes));
                    break;
                case "4":
                    System.out.print("Enter start node id: ");
                    int a = Integer.parseInt(sc.nextLine().trim());
                    System.out.print("Enter goal node id: ");
                    int b = Integer.parseInt(sc.nextLine().trim());
                    Route r = RouteFinder.aStar(g, a, b);
                    if (r == null) System.out.println("No path found.");
                    else System.out.println("A* route: " + r.toString(g.nodes));
                    break;
                default:
                    System.out.println("Unknown choice.");
            }
        }
        System.out.println("Goodbye.");
    }
}
