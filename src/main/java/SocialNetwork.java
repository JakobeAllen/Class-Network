import java.io.File;
import java.io.FileNotFoundException;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Scanner;

public class SocialNetwork {
    /**
     * The index corresponds to the enrollment ID - 1
     *
     * ex: Ehsan Agha Ebrahimi, enrollment ID is 1, so the index in the adjacency list corresponding
     * would be 0 to get all their edges.
     */
    private LinkedList<Edge>[] adjacencyList;

    /**
     * The index corresponds to the enrollment ID - 1
     *
     * ex: Ehsan Agha Ebrahimi, enrollment ID is 1, so the index in the adjacency list corresponding
     * would be 0 to get information about their data points.
     */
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
            System.out.println("Edge added between " + (source + 1) + " --> " + (destination + 1)+ " with a weight of " + weight + ".");
            adjacencyList[source].add(edge);
        } catch (IndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }
    }

    public void removeEdge(int source, int destination) {
        try {
            if (source >= adjacencyList.length + 1 || source < 0) {
                throw new IndexOutOfBoundsException("The source point: " + source + " is not a valid vertex in the graph");
            }
            if (destination >= adjacencyList.length + 1 || destination < 0) {
                throw new IndexOutOfBoundsException("The destination point: " + destination + " is not a valid vertex part in the sequence");
            }

            int sourceIndex = source - 1;
            int destinationIndex = destination - 1;

            LinkedList<Edge> connections = adjacencyList[sourceIndex];
            boolean connectionFound = false;
            Iterator<Edge> iterator = connections.iterator();
            while (iterator.hasNext()) {
                Edge edge = iterator.next();
                if (edge.destination == destinationIndex) {
                    iterator.remove();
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

    public void printNetwork(int enrollmentId ) {
        LinkedList<Edge> edges = adjacencyList[enrollmentId - 1];
        Iterator<Edge> connections = edges.iterator();

        // User information
        Vertex vertex = vertices[enrollmentId - 1];
        String name = vertex.name;

        if(edges.isEmpty()) {
            System.out.println("The user " + name + " (" + enrollmentId + ") has no one in their network.");
        } else {
            System.out.println("The user " + name + "(" + enrollmentId + ") has the following connections: ");
            while (connections.hasNext()) {
                Edge edge = connections.next();
                System.out.println("\t " + (edge.destination + 1) + " [Wait time = " +  edge.weight + "]");
            }
        }
    }

    public void dijkstra(int startVertex, int endVertex) {
        int[] distances = new int[adjacencyList.length];
        boolean[] visited = new boolean[adjacencyList.length];
        int[] previous = new int[adjacencyList.length];

        for(int i = 0; i < distances.length; i++) {
            distances[i] = Integer.MAX_VALUE;
            previous[i] = -1;
        }

        int startVertexIndex = startVertex - 1;
        int endVertexIndex = endVertex - 1;

        distances[startVertexIndex] = 0;

        PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingInt(edge -> edge.weight));
        pq.add(new Edge(startVertexIndex, startVertexIndex, 0));

        while (!pq.isEmpty()) {
            Edge currentEdge = pq.poll();
            int currentVertex = currentEdge.destination;

            if (visited[currentVertex]) continue;
            visited[currentVertex] = true;

            for (Edge edge : adjacencyList[currentVertex]) {
                int newDist = distances[currentVertex] + edge.weight;
                if (newDist < distances[edge.destination]) {
                    distances[edge.destination] = newDist;
                    previous[edge.destination] = currentVertex;
                    pq.add(new Edge(currentVertex, edge.destination, newDist));
                }
            }
        }

        // Print the distance and number of nodes along the shortest path
        if (distances[endVertexIndex] == Integer.MAX_VALUE) {
            System.out.println("There is no path between " + getStudentName(startVertex) + " (" +  startVertex
                    + ") and " + getStudentName(endVertex) + " (" + endVertex + ")");
        } else {
            System.out.println("The shortest path between " + getStudentName(startVertex) + " (" + startVertex + ") and "
                    + getStudentName(endVertex) + " (" +endVertex + ") is " + distances[endVertexIndex] + " days.");

            // Trace back the path to count the number of nodes
            int count = 0;
            int current = endVertexIndex;
            while (current != -1) {
                count++;
                current = previous[current];
            }

            System.out.println("The number of nodes along the shortest path is " + count);
        }
    }

    //TODO: Need to ask Dr. Bansal for additional information on how he wants to implement this.
    public void increaseWaitTime(int enrollmentID, int days) {
        // to correspond to the off by one via the index
        enrollmentID--;

        try {
            if (vertices[enrollmentID] != null) {
                vertices[enrollmentID].waitTime += days;

                for(LinkedList<Edge> edges : adjacencyList) {
                    for(Edge edge : edges) {
                        if(edge.destination == enrollmentID) {
                            edge.weight += days;
                        }
                    }
                }

                System.out.println("Successfully increased the wait time for " + vertices[enrollmentID].name + " to " + vertices[enrollmentID].waitTime + " days.");
            } else {
                System.out.println("Could not find the student with the enrollment ID: " + enrollmentID);
            }
        } catch (IndexOutOfBoundsException e) {
            if (enrollmentID > adjacencyList.length || enrollmentID <= 0) {
                System.out.println("The enrollment ID: " + enrollmentID + " is not a valid vertex in the graph");
            }
        }
    }


    public int getWaitTime(int enrollmentID) {
        // to correspond to the off by one via the index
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
    // stores index in the array
    int source;
    // stores index in the array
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

/*
Represents each individual vertex on the graph with additional data.
 */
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