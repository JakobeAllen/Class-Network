/**
 * Introduction.java manages a social network, letting users view connections, find shortest paths, adjust wait times, 
 * and runs until the user quits.
 *
 * @author Brayden Robertson, Kameron Arceneaux, Carson Lewis, and Jakobe Allen
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Introduction {

    // Create a social network and scanner to read user input
    static SocialNetwork socialNetwork = new SocialNetwork();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initializeConnections();  // Loads initial data for the network

        System.out.println("========================");
        System.out.println("Social Network Application");

        // Display menu and handle the user actions
        while (true) {
            System.out.println("======================\n" +
                    "Choose an action:\n" +
                    "\t1) Print direct connections for a individual student. \n" +
                    "\t2) Find quickest connection between two students \n" +
                    "\t3) Break a direct connection between two students \n" +
                    "\t4) Increase wait days for a student \n" +
                    "\t5) Decrease wait days for a student \n" +
                    "\tQ) Quit");
            String input = scanner.nextLine();
            if ("q".equalsIgnoreCase(input)) {  // Exit the loop if "q" is entered
                break;
            }

            int actionNumber;
            try {
                actionNumber = Integer.parseInt(input);  // Determines the action based on the user input
                switch (actionNumber) {
                    case 1: studentNetwork(); break;
                    case 2: studentLink(); break;
                    case 3: breakConnection(); break;
                    case 4: increaseWaitDays(); break;
                    case 5: decreaseWaitDays(); break;
                    default: System.out.println("Invalid input.");
                }
            } catch (NumberFormatException e) {  // Handles invalid input
                System.out.println("Invalid input.");
            } catch (Exception e) {  // Handle other unexpected errors
                System.out.println("Invalid input/internal breaking.");
            }
        }
        scanner.close();  
    }

    // Get and print the network for a student
    public static void studentNetwork(){
        System.out.println("Enter Student Enrollment ID: ");
        int enrollmentID = Integer.parseInt(scanner.nextLine());
        socialNetwork.printNetwork(enrollmentID);  // Call method to print student network
    }

    // Find and print the shortest connection between two students
    public static void studentLink(){
        System.out.println("Enter First Student's Enrollment ID");
        int startenrollmentID = Integer.parseInt(scanner.nextLine());
        System.out.println("Enter Second Student's Enrollment ID");
        int endenrollmentID = Integer.parseInt(scanner.nextLine());
        socialNetwork.dijkstra(startenrollmentID, endenrollmentID);  // Call method to find shortest path
    }

    // Load network connections from file
    private static void initializeConnections() {
        try {
            File file = new File("network.csv");
            Scanner fileScanner = new Scanner(file);

            // Read and process the connections from the network.csv file
            while (fileScanner.hasNextLine()) {
                String row = fileScanner.nextLine();
                String[] data = row.split(",");

                // Skips header and process data
                if(!data[0].equalsIgnoreCase("Enrollment")){
                    int enrollmentId = Integer.parseInt(data[0]);
                    int waitTime = socialNetwork.getWaitTime(enrollmentId);

                    for (int i = 3; i < data.length; i++) {
                        int nodeToConnect = Integer.parseInt(data[i]);

                        if(enrollmentId == nodeToConnect) {  // Skip self connections
                            System.out.println("Skipping connection between " + enrollmentId + " and " + nodeToConnect + " since they are the same.");
                            continue;
                        }
                        socialNetwork.addEdge(enrollmentId - 1, nodeToConnect - 1, waitTime);  // Add the connection
                    }
                }
            }

            System.out.println("Initialized in the connections from 'network.csv'.");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    // Break a connection between two students
    public static void breakConnection() {
        System.out.println("Enter First Student's Enrollment ID");
        int startEnrollmentID = Integer.parseInt(scanner.nextLine());
        System.out.println("Enter Second Student's Enrollment ID");
        int endEnrollmentID = Integer.parseInt(scanner.nextLine());
        socialNetwork.removeEdge(startEnrollmentID - 1, endEnrollmentID - 1);  // Remove the connection
    }

    // Increase the wait time for a student
    public static void increaseWaitDays() {
        System.out.println("Enter Student's Enrollment ID");
        int enrollmentID = Integer.parseInt(scanner.nextLine());
        socialNetwork.increaseWaitTime(enrollmentID - 1);  // Increase wait time
    }

    // Decrease the wait time for a student
    public static void decreaseWaitDays() {
        System.out.println("Enter Student's Enrollment ID");
        int enrollmentID = Integer.parseInt(scanner.nextLine());
        socialNetwork.decreaseWaitTime(enrollmentID - 1);  // Decrease wait time
    }
}
