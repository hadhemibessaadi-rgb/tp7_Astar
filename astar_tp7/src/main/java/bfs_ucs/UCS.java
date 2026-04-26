package bfs_ucs;

import astar.Edge;
import astar.Graph;
import astar.Node;

import java.util.*;

/**
 * Uniform Cost Search (UCS) ? optimal, guide uniquement par g(n).
 * Sert de base de comparaison avec A* (Question 3 du rapport).
 */
public class UCS {

    private Graph graph;

    public UCS(Graph graph) {
        this.graph = graph;
    }

    public List<Node> search(String startId, String goalId) {
        graph.reset();
        Node start = graph.getNode(startId);
        Node goal  = graph.getNode(goalId);

        start.setG(0);

        // PriorityQueue ordonnee par g(n) (cout reel)
        PriorityQueue<Node> frontier = new PriorityQueue<>(Comparator.comparingDouble(Node::getG));
        Set<String> explored = new LinkedHashSet<>();
        Map<String, Node> frontierMap = new HashMap<>();

        frontier.add(start);
        frontierMap.put(startId, start);

        int nodesExpanded = 0;

        System.out.println("+==============================================================+");
        System.out.println("|              UCS ? Uniform Cost Search                      |");
        System.out.println("+==============================================================+");

        while (!frontier.isEmpty()) {
            Node current = frontier.poll();
            frontierMap.remove(current.getId());

            if (current.getId().equals(goalId)) {
                System.out.println("[OK] Destination atteinte !");
                System.out.println("Noeuds developpes : " + nodesExpanded);
                return reconstructPath(current);
            }

            explored.add(current.getId());
            nodesExpanded++;

            for (Edge edge : graph.getNeighbors(current.getId())) {
                Node neighbor = edge.getDestination();
                String nId = neighbor.getId();
                if (explored.contains(nId)) continue;

                double gNew = current.getG() + edge.getWeight();
                if (!frontierMap.containsKey(nId) || gNew < neighbor.getG()) {
                    neighbor.setG(gNew);
                    neighbor.setParent(current);
                    frontier.remove(neighbor);
                    frontier.add(neighbor);
                    frontierMap.put(nId, neighbor);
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
        System.out.println("Chemin UCS : " + sb);
        System.out.printf("Cout total : %.0f km%n", path.get(path.size()-1).getG());
    }
}
