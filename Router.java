import java.io.*;
import java.net.*;
import java.util.*;
import java.util.Timer;
import java.util.TimerTask;

public class Router {
    private String routerId;
    private int port;
    //Routing table containing destinations and best path data
    private Map<String, Route> routingTable = new HashMap<>();
    //the list of routers connected
    private  List<Neighbour> neighbours = new ArrayList<>();

    public Router(String routerId, int port){
        this.routerId = routerId;
        this.port = port;
        //Making sure that router adds itself to the table at cost being 0
        routingTable.put(routerId, new Route(routerId, 0, routerId));
    }
    //this will add the router connected exactly in that instance
    public void addNeighbour(Neighbour n) {
        neighbours.add(n);

        routingTable.put(n.id, new Route(n.id, n.cost, n.id));
    }
    //begin listening and sending updates
    public void start() {
        //listen for messages
        new Thread (this::listen).start();
        new Timer().schedule(new TimerTask() {
            @Override
            public  void run() {
                //routing table sent after some seconds pass
                sendUpdates();
            }
        }, 2000, 5000);
    }
    //listen for other routers messages
    private void listen() {
        try (ServerSocket server = new ServerSocket(port)){
            System.out.println(routerId + " listening on port " + port);

            while(true) {
                Socket socket = server.accept();
                //message from neighbour reading
                ObjectInputStream in =  new ObjectInputStream(socket.getInputStream());

                Message msg = (Message) in.readObject();
                System.out.println(routerId + " received updated from " + msg.senderId);
                //based of message update table
                updateRoutingTable(msg);
                //print updated table
                printRoutingTable();

                socket.close();
            }
        }catch (Exception e) {
            e.printStackTrace();
        }
    }
    //send table to all the neighbours
    private  void sendUpdates() {
        //simple distance vector creation
        Map<String, Integer> distanceVector = new HashMap<>();

        for (Route r : routingTable.values()) {
            distanceVector.put(r.destination, r.cost);
        }
        //message creation
        Message msg = new Message(routerId, distanceVector);
        //send to neighbours
        for (Neighbour n : neighbours){
            try(Socket socket = new Socket(n.host, n.port);
                ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream())) {

                    out.writeObject(msg);
                    System.out.println(routerId + " sent update to " + n.id);
            } catch (Exception e) {
                    System.out.println(routerId + " could not reach " + n.id);
            }
        }

    }
    //using the distance vector algorithm
    //Update the routing table
    private void updateRoutingTable(Message msg) {
        String neighbourId = msg.senderId;
        //cost to reach neighbour
        Neighbour neighbour =neighbours.stream().filter(n -> n.id.equals(neighbourId)).findFirst().orElse(null);

        if (neighbour == null) return;

        int costToNeighbour = neighbour.cost;
        // checking all routes from the neighbour
        for (Map.Entry<String, Integer> entry : msg.distanceVector.entrySet()) {
            String destination = entry.getKey();
            int receivedCost = entry.getValue();

            int newCost = costToNeighbour + receivedCost;
            // update made if the new path is better
            if(!routingTable.containsKey(destination) ||
                    newCost < routingTable.get(destination).cost){
                routingTable.put(destination,
                        new Route(destination, newCost, neighbourId));
            }
        }
    }
    //printing of the routing table
    private void printRoutingTable(){
        System.out.println("\nRouting table for " + routerId);
        for (Route r : routingTable.values()) {
            System.out.println(r);
        }
        System.out.println();
    }
}
