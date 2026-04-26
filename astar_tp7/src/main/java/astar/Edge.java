package astar;

/**
 * Represente une arete ponderee entre deux n?uds du graphe.
 */
public class Edge {

    private Node source;
    private Node destination;
    private double weight;   // Distance en km (cout de l'arete)

    public Edge(Node source, Node destination, double weight) {
        this.source = source;
        this.destination = destination;
        this.weight = weight;
    }

    public Node getSource() { return source; }
    public Node getDestination() { return destination; }
    public double getWeight() { return weight; }

    @Override
    public String toString() {
        return source.getId() + " --(" + weight + "km)--> " + destination.getId();
    }
}
