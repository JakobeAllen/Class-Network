/**
 * SocialNetwork.java manages student data, their friendships, and wait times. Allowing the user to add/remove friendships, 
 * change wait times, and find the shortest path between students.
 *
 * @author Brayden Robertson, Kameron Arceneaux, Carson Lewis, and Jakobe Allen
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Scanner;

public class SocialNetwork {
    private LinkedList<Edge>[] adjacencyList;  // List of connections for each student
    private Vertex[] vertices;  // List of students

    // Constructor to set up the social network
    public SocialNetwork() {
        adjacencyList = new LinkedList[114];  // There are 114 students
        vertices = new Vertex[114];
        for (int i = 0; i < adjacencyList.length; i++) {
            adjacencyList[i] = new LinkedList<>();  // Start with no connections for each student
        }

        loadData();  // Load data from file
    }

    // Loads student data from the students.csv file
    private void loadData() {
        try {
            File file = new File("students.csv");
            Scanner fileScanner = new Scanner(file);

            // Read each line of the file
            while (fileScanner.hasNextLine()) {
                String row =  fileScanner.nextLine();
                String[] data = row.split(",");

                if(!data[0].equalsIgnoreCase("Enrollment")) {  // Skips header
                    int enrollmentId = Integer.parseInt(data[0]);
                    String fullName = data[1] + " " + data[2];
                    int waitTime = Integer.parseInt(data[3]);

                    vertices[enrollmentId - 1] = new Vertex(enrollmentId, fullName, waitTime);  // Add student to list
                }
            }
            fileScanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("File 'students.csv' not found.");
        } catch (Exception e ) {
            e.printStackTrace();
        }

        System.out.println("Data loaded successfully from the file.");
    }

    // Add a connection between two students
    public void addEdge(int source, int destination, int weight) {
        try {
            if (source >= adjacencyList.length || source < 0) {
                throw new IndexOutOfBoundsException("Source point is not valid.");
            }
            if (destination >= adjacencyList.length || destination < 0) {
                throw new IndexOutOfBoundsException("Destination point is not valid.");
            }
            Edge edge = new Edge(source, destination, weight);
            System.out.println("Connection added between student " + (source + 1) + " and student " + (destination + 1));
            adjacencyList[source].add(edge);  // Add the connection
        } catch (IndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }
    }

    // Remove a connection between two students
    public void removeEdge(int source, int destination) {
        try {
            if (source >= adjacencyList.length || source < 0) {
                throw new IndexOutOfBoundsException("Source point is not valid.");
            }
            if (destination >= adjacencyList.length || destination < 0) {
                throw new IndexOutOfBoundsException("Destination point is not valid.");
            }

            LinkedList<Edge> connections = adjacencyList[source];
            boolean connectionFound = false;
            Iterator<Edge> iterator = connections.iterator();
            while (iterator.hasNext()) {
                Edge edge = iterator.next();
                if (edge.destination == destination) {
                    iterator.remove();  // Remove the connection
                    connectionFound = true;
                }
            }

            if (connectionFound) {
                System.out.println("Removed connection between student " + (source + 1) + " and student " + (destination + 1));
            } else {
                System.out.println("No connection found between student " + (source + 1) + " and student " + (destination + 1));
            }
        } catch (IndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }
    }

    // Increase the wait time for a student
    public void increaseWaitTime(int studentId) {
        Vertex student = vertices[studentId];
        student.waitTime++;  // Add one day to wait time
        System.out.println("Wait time increased for student: " + student.getFullName());
    }

    // Decrease the wait time for a student
    public void decreaseWaitTime(int studentId) {
        Vertex student = vertices[studentId];
        student.waitTime--;  // Subtract one day from wait time
        System.out.println("Wait time decreased for student: " + student.getFullName());
    }

    // Print the list of students connected to a given student
    public void printNetwork(int enrollmentID) {
        Vertex student = vertices[enrollmentID - 1];
        System.out.println("Connections for " + student.getFullName() + ":");

        // Print all connections
        for (Edge edge : adjacencyList[enrollmentID - 1]) {
            Vertex connectedStudent = vertices[edge.destination];
            System.out.println("- " + connectedStudent.getFullName());
        }
    }

    // Find the shortest path between two students
    public void dijkstra(int start, int end) {
        PriorityQueue<Vertex> queue = new PriorityQueue<>(Comparator.comparingInt(Vertex::getWaitTime));  // Use wait time to sort students
        int[] dist = new int[adjacencyList.length];
        int[] prev = new int[adjacencyList.length];
        for (int i = 0; i < dist.length; i++) {
            dist[i] = Integer.MAX_VALUE;  // Start with high wait times
        }
        dist[start] = 0;
        queue.add(vertices[start]);

        while (!queue.isEmpty()) {
            Vertex current = queue.poll();

            if (current.getEnrollmentId() == end) {
                break;  // Stops if destination is reached
            }

            // Update shortest path
            for (Edge edge : adjacencyList[current.getEnrollmentId()]) {
                Vertex neighbor = vertices[edge.destination];
                int newDist = dist[current.getEnrollmentId()] + edge.weight;
                if (newDist < dist[neighbor.getEnrollmentId()]) {
                    dist[neighbor.getEnrollmentId()] = newDist;
                    prev[neighbor.getEnrollmentId()] = current.getEnrollmentId();
                    queue.add(neighbor);
                }
            }
        }

        // Print the shortest path
        printPath(start, end, prev);
    }

    // Print the path from start to end
    private void printPath(int start, int end, int[] prev) {
        if (dist[end] == Integer.MAX_VALUE) {
            System.out.println("No path found.");
            return;
        }

        System.out.println("Shortest path: ");
        String path = "";
        for (int at = end; at != start; at = prev[at]) {
            path = vertices[at].getFullName() + " --> " + path;
        }
        path = vertices[start].getFullName() + " --> " + path;
        System.out.println(path + " (Wait Time: " + dist[end] + ")");
    }

    // Get the wait time of a student
    public int getWaitTime(int enrollmentID) {
        return vertices[enrollmentID].getWaitTime();  // Return the student's wait time
    }
}
