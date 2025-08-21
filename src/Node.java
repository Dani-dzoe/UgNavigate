public class Node {
    int id;
    String name;
    double lat, lon;

    public Node(int id, String name, double lat, double lon) {
        this.id = id;
        this.name = name;
        this.lat = lat;
        this.lon = lon;
    }

    @Override
    public String toString() {
        return name + "(" + id + ")";
    }
}
