package bfs_ucs;

import astar.Edge;
import astar.Graph;
import astar.Node;

import java.util.*;

/**
 * Best-First Search ? guide uniquement par h(n).
 * Non-optimal mais souvent plus rapide.
 * Sert de comparaison avec A* (Question 3 du rapport).
 */
public class BestFirstSearch {

    private Graph graph;
    private Map<String, Double> heuristics;

    public BestFirstSearch(Graph graph, Map<String, Double> heuristics) {
        this.graph = graph;
        this.heuristics = heuristics;
    }

    public List<Node> search(String startId, String goalId) {
        graph.reset();
        Node start = graph.getNode(startId);
        Node goal  = graph.getNode(goalId);

        start.setG(0);
        start.setH(heuristics.getOrDefault(startId, 0.0));

        // PriorityQueue ordonnee par h(n) uniquement
        PriorityQueue<Node> frontier = new PriorityQueue<>(Comparator.comparingDouble(Node::getH));
        Set<String> visited = new LinkedHashSet<>();

        frontier.add(start);

        int nodesExpanded = 0;

        System.out.println("+==============================================================+");
        System.out.println("|              Best-First Search                               |");
        System.out.println("+==============================================================+");

        while (!frontier.isEmpty()) {
            Node current = frontier.poll();

            if (visited.contains(current.getId())) continue;
            visited.add(current.getId());
            nodesExpanded++;

            System.out.printf("Developpe : %-12s h=%.0f%n", current.getId(), current.getH());

            if (current.getId().equals(goalId)) {
                System.out.println("[OK] Destination atteinte !");
                System.out.println("Noeuds developpes : " + nodesExpanded);
                return reconstructPath(current);
            }

            for (Edge edge : graph.getNeighbors(current.getId())) {
                Node neighbor = edge.getDestination();
                if (!visited.contains(neighbor.getId())) {
                    neighbor.setG(current.getG() + edge.getWeight());
                    neighbor.setH(heuristics.getOrDefault(neighbor.getId(), 0.0));
                    neighbor.setParent(current);
                    frontier.add(neighbor);
                }
            }
        }
        System.out.println("[KO] Aucun chemin trouve.");
        return null;
    }

    private List<Node> reconstructPath(Node goal) {
        List<Node> path = new ArrayList<>();
        Node cur = goal;
        while (cur != null) { path.add(0, cur); cur = cur.getParent(); }
        return path;
    }

    public static void printResult(List<Node> path) {
        if (path == null) { System.out.println("Pas de chemin."); return; }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < path.size(); i++) {
            sb.append(path.get(i).getId());
            if (i < path.size() - 1) sb.append(" -> ");
        }
        System.out.println("Chemin Best-First : " + sb);
        System.out.printf("Cout total        : %.0f km%n", path.get(path.size()-1).getG());
    }
}
