//connection between two routers
public class Neighbour {
    public  String id;
    public String host;
    public int port;
    public int cost;

    public Neighbour(String id, String host, int port, int cost) {
        this.id = id;
        this.host = host;
        this.port = port;
        this.cost = cost;
    }
}
