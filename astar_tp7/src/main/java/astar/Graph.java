package astar;

import java.util.*;

/**
 * Graphe pondere non-oriente represente par liste d'adjacence.
 * Les n?uds sont references par leur identifiant (String).
 */
public class Graph {

    // Map : id ville -> Node
    private Map<String, Node> nodes;
    // Map : id ville -> liste d'aretes sortantes
    private Map<String, List<Edge>> adjacency;

    public Graph() {
        nodes = new LinkedHashMap<>();
        adjacency = new LinkedHashMap<>();
    }

    /**
     * Ajoute un n?ud au graphe. Si le n?ud existe deja, il n'est pas duplique.
     */
    public Node addNode(String id) {
        if (!nodes.containsKey(id)) {
            nodes.put(id, new Node(id));
            adjacency.put(id, new ArrayList<>());
        }
        return nodes.get(id);
    }

    /**
     * Ajoute une arete non-orientee entre deux villes avec le poids donne.
     */
    public void addEdge(String fromId, String toId, double weight) {
        Node from = nodes.get(fromId);
        Node to = nodes.get(toId);
        if (from == null || to == null) {
            throw new IllegalArgumentException("Noeud introuvable : " + fromId + " ou " + toId);
        }
        adjacency.get(fromId).add(new Edge(from, to, weight));
        adjacency.get(toId).add(new Edge(to, from, weight));  // non-oriente
    }

    public Node getNode(String id) {
        return nodes.get(id);
    }

    public Collection<Node> getAllNodes() {
        return nodes.values();
    }

    public List<Edge> getNeighbors(String id) {
        return adjacency.getOrDefault(id, Collections.emptyList());
    }

    /**
     * Reinitialise les valeurs g, h, f et parent de tous les n?uds.
     * Necessaire avant chaque nouvelle execution d'algorithme.
     */
    public void reset() {
        for (Node n : nodes.values()) {
            n.setG(Double.MAX_VALUE);
            n.setH(0);
            n.setParent(null);
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("=== Graphe ===\n");
        for (Map.Entry<String, List<Edge>> entry : adjacency.entrySet()) {
            sb.append(entry.getKey()).append(" -> ");
            for (Edge e : entry.getValue()) {
                sb.append(e.getDestination().getId())
                  .append("(").append(e.getWeight()).append("km) ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
