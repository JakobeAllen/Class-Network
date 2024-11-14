import java.util.LinkedList;

public class SocialNetwork {
    private LinkedList<Edge>[] adjacencyList;
    private int vertices;

    public SocialNetwork() {
        adjacencyList = new LinkedList[10];
        for (int i = 0; i < adjacencyList.length; i++) {
            adjacencyList[i] = new LinkedList<>();
        }
    }

    public void addEdge(int source, int destination, int weight) {
        Edge edge = new Edge(source, destination, weight);
        System.out.println("Edge added between " + source + " --> " + destination + " with a weight of " + weight + ".");
        adjacencyList[source].add(edge);
    }

    public void removeEdge(int source, int destination){
        try {
            LinkedList<Edge> connections = adjacencyList[source];
            boolean connectionFound = false;
            for (Edge edge: connections){
               if (edge.destination == destination) {
                    adjacencyList[source].remove(edge);
                    connectionFound = true;
               }
            }

            if(connectionFound) {
                System.out.println("Removed the connection between " + source + " to " + destination);
            } else {
                System.out.println("Could not find a connection between " + source + " to " + destination);
            }
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Bad source index found. ");
        }
    }

    public void printGraph() {
        for (int i = 0; i < adjacencyList.length; i++) {
            System.out.print("Vertex " + i + " is connected to: ");
            for (Edge edge : adjacencyList[i]) {
                System.out.print("[" + edge.destination + ", weight=" + edge.weight + "] ");
            }
            System.out.println();
        }
    }
}

class Edge {
    int source;
    int destination;
    int weight;

    public Edge(int source, int destination, int weight) {
        this.source = source;
        this.destination = destination;
        this.weight = weight;
    }

    @Override
    public String toString() {
        return String.format("There is a connection between %d -> %d with a weight of %d", source, destination, weight);
    }
}