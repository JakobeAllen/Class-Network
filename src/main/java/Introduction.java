import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Introduction {

    static SocialNetwork socialNetwork = new SocialNetwork();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initializeConnections();

        System.out.println("========================");
        System.out.println("Social Network Application");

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
            if ("q".equalsIgnoreCase(input)) { // Exit on “q”
                break;
            }
            int actionNumber;
            try {
                actionNumber = Integer.parseInt(input);
                switch (actionNumber) {
                    case 1:
                        // Adds a new book order
                        break;
                    case 2:
                        break;
                    case 3:
                        break;
                    case 4:
                        break;
                    case 5:
                        break;
                    default:
                        System.out.println("Invalid input.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input.");
            } catch (Exception e) {
                System.out.println("Invalid input/internal breaking.");
            }
        }
        scanner.close();
    }



    private static void initializeConnections() {
        try {
            File file = new File("network.csv");
            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {
                String row = fileScanner.nextLine();
                String[] data = row.split(",");

                if(!data[0].equalsIgnoreCase("Enrollment")){
                    int enrollmentId = Integer.parseInt(data[0]);
                    int waitTime = socialNetwork.getWaitTime(enrollmentId);

                    // Add connections
                    for (int i = 3; i < data.length; i++) {
                        int nodeToConnect = Integer.parseInt(data[i]);
                        //Since every edge/vertex is stored at its index spot , we must subtract one.

                        if(enrollmentId == nodeToConnect) {
                            System.out.println("Skipping connection between " + enrollmentId + " and " + nodeToConnect + " since they are the same.");
                            continue;
                        }
                        socialNetwork.addEdge(enrollmentId - 1, nodeToConnect - 1, waitTime);
                    }
                }
            }

            System.out.println("Initialized in the connections from 'network.csv'.");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}
