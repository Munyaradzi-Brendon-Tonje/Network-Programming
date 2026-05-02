//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Router that will be running
        String id = args[0];

        //Router A
        if(id.equals("A")) {
            Router A = new Router("A", 7000);
            // Connections to Router A
            A.addNeighbour(new Neighbour("B", "localhost", 7001, 1));
            A.addNeighbour(new Neighbour("C", "localhost", 7002, 4));

            A.start();
        }
        //Router B
        if(id.equals("B")) {
            Router B = new Router("B", 7001);
            // Connections to Router B
            B.addNeighbour(new Neighbour("A", "localhost", 7000, 1));
            B.addNeighbour(new Neighbour("C", "localhost", 7002, 1));

            B.start();
        }
        //Router C
        if(id.equals("C")) {
            Router C = new Router("C", 7002);
            // Connections to Router C
            C.addNeighbour(new Neighbour("A", "localhost", 7001, 4));
            C.addNeighbour(new Neighbour("B", "localhost", 7002, 1));

            C.start();
        }
    }
}