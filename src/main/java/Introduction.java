public class Introduction {
    public static void main(String[] args) {
        SocialNetwork socialNetwork = new SocialNetwork();
        socialNetwork.addEdge(0, 1, 5);
        socialNetwork.addEdge(0, 2, 3);
        socialNetwork.addEdge(1, 3, 6);
        socialNetwork.addEdge(2, 6, 12);
        socialNetwork.addEdge(3, 4, 2);
        socialNetwork.addEdge(4, 6, 1);
        socialNetwork.printGraph();
        socialNetwork.removeEdge(100, 10);
        socialNetwork.dijkstra(1, 3);
    }
}
