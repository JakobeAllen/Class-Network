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
        adjacencyList[source].add(edge);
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
}