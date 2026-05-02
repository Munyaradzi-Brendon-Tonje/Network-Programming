import java.io.Serializable;

//This is where the routing table begins
public class Route {
    public String destination;
    public int cost;
    public String nextHop;

    public Route(String destination, int cost, String nextHop) {
        this.destination = destination;
        this.cost = cost;
        this.nextHop = nextHop;
    }
    @Override
    // display in console
    public  String toString() {
        return destination + " | cost: " + cost + " | next hop: " + nextHop;
    }
}
