import java.io.File;
import java.io.FileNotFoundException;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Scanner;

public class SocialNetwork {
    private LinkedList<Edge>[] adjacencyList;
    private Vertex[] vertices;


    public SocialNetwork() {
        adjacencyList = new LinkedList[114];
        vertices = new Vertex[114];
        for (int i = 0; i < adjacencyList.length; i++) {
            adjacencyList[i] = new LinkedList<>();
        }

        loadData();
    }

    /**
     * Read the CSV data in from the students.csv file.
     */
    private void loadData() {
        try {
            File file = new File("students.csv");
            Scanner fileScanner = new Scanner(file);

            // Read the CSV data
            while (fileScanner.hasNextLine()) {
                String row =  fileScanner.nextLine();
                String[] data = row.split(",");

                if(!data[0].equalsIgnoreCase("Enrollment")) {
                    int enrollmentId = Integer.parseInt(data[0]);
                    String fullName = data[1] + " " + data[2];
                    int waitTime = Integer.parseInt(data[3]);

                    // Add the corresponding information to the list.
                    vertices[enrollmentId - 1] = new Vertex(enrollmentId, fullName, waitTime);
                }
            }
            fileScanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("File 'students.csv' couldn't be found in the directory.");
        } catch (Exception e ) {
            e.printStackTrace();
        }

        System.out.println("Successfully loaded the data from the 'students.csv' file ");
    }

    public void addEdge(int source, int destination, int weight) {
        try {
            if (source >= adjacencyList.length || source < 0) {
                throw new IndexOutOfBoundsException("The point:  " + source + " is not a valid source part in the sequence");
            }
            if (destination >= adjacencyList.length || destination < 0) {
                throw new IndexOutOfBoundsException("The point:  " + destination + " is not a valid destination part in the sequence");
            }
            Edge edge = new Edge(source, destination, weight);
            System.out.println("Edge added between " + source + " --> " + destination + " with a weight of " + weight + ".");
            adjacencyList[source].add(edge);
        } catch (IndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }
    }

    public void removeEdge(int source, int destination) {
        try {
            if (source >= adjacencyList.length || source < 0) {
                throw new IndexOutOfBoundsException("The source point: " + source + " is not a valid vertex in the graph");
            }
            if (destination >= adjacencyList.length || destination < 0) {
                throw new IndexOutOfBoundsException("The destination point: " + destination + " is not a valid vertex part in the sequence");
            }

            LinkedList<Edge> connections = adjacencyList[source];
            boolean connectionFound = false;
            for (Edge edge : connections) {
                if (edge.destination == destination) {
                    adjacencyList[source].remove(edge);
                    connectionFound = true;
                }
            }

            if (connectionFound) {
                System.out.println("Removed the connection between " + source + " to " + destination);
            } else {
                System.out.println("Could not find a connection between " + source + " to " + destination);
            }
        } catch (IndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }
    }

    public void printGraph() {
        for (int i = 0; i < adjacencyList.length; i++) {
            System.out.print(vertices[i].name + " (" + vertices[i].id + ") is connected to: ");
            for (Edge edge : adjacencyList[i]) {
                System.out.print("[" + (edge.destination + 1) + ", weight=" + edge.weight + "] ");
            }
            System.out.println();
        }
    }

    public void dijkstra(int startVertex, int endVertex) {
        int[] distances = new int[adjacencyList.length];
        int[] pathCount = new int[adjacencyList.length]; // Array to store the number of nodes on each path

        // Fill items
        for (int i = 0; i < distances.length; i++) {
            distances[i] = Integer.MAX_VALUE;
            pathCount[i] = 0;
        }

        distances[startVertex] = 0;
        pathCount[startVertex] = 1;

        PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingInt(edge -> edge.weight));
        pq.add(new Edge(startVertex, startVertex, 0));

        while (!pq.isEmpty()) {
            Edge currentEdge = pq.poll();
            int currentVertex = currentEdge.destination;

            for (Edge edge : adjacencyList[currentVertex]) {
                int newDist = distances[currentVertex] + edge.weight;
                if (newDist < distances[edge.destination]) {
                    distances[edge.destination] = newDist;
                    pathCount[edge.destination] = pathCount[currentVertex] + 1;
                    pq.add(new Edge(currentVertex, edge.destination, newDist));
                }
            }
        }

        // Print the distance of the startVertex to the endVertex
        if (distances[endVertex] == Integer.MAX_VALUE) {
            System.out.println("There is no path between " + startVertex + " and " + endVertex);
        } else {
            System.out.println("The shortest path between " + startVertex + " and " + endVertex + " is " + distances[endVertex] + " with " + pathCount[endVertex] + " nodes in the path");
        }
    }

    public int getWaitTime(int enrollmentID) {
        // to correspond to the off by one
        enrollmentID--;
        return vertices[enrollmentID] != null ? vertices[enrollmentID].waitTime : -1;
    }

    public String getStudentName(int enrollmentID) {
        // To correspond to the off one by index
        enrollmentID--;
        return vertices[enrollmentID] != null ? vertices[enrollmentID].name : "Not found";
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

class Vertex {
    int id;
    String name;
    int waitTime;

    public Vertex(int id, String name, int waitTime) {
        this.id = id;
        this.name = name;
        this.waitTime = waitTime;
    }
}