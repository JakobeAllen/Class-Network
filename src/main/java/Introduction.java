import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Introduction {

    static SocialNetwork socialNetwork = new SocialNetwork();

    public static void main(String[] args) {
        initializeConnections();
        socialNetwork.printNetwork(114);
        socialNetwork.removeEdge(114, 46);
        socialNetwork.printNetwork(114);
        socialNetwork.dijkstra(114, 12);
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
                        /*
                        Since every edge/vertex is stored at its index spot , we must subtract one.
                         */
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
