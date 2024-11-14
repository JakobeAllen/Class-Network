public class Introduction {
    public static void main(String[] args) {
        SocialNetwork socialNetwork = new SocialNetwork();
        socialNetwork.addEdge(0, 1, 5);
        socialNetwork.addEdge(0, 2, 3);
        socialNetwork.addEdge(1, 3, 6);
        socialNetwork.addEdge(1, 4, 2);
        socialNetwork.addEdge(2, 5, 1);
        socialNetwork.printGraph();
        socialNetwork.removeEdge(0, 2);
        socialNetwork.printGraph();
        socialNetwork.removeEdge(12, 2);
    }
}
