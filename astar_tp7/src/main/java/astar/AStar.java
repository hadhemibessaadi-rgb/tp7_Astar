package astar;

import java.util.*;

/**
 * Implementation de l'algorithme A*.
 *
 * f(n) = g(n) + h(n)
 *   g(n) : cout reel depuis la source
 *   h(n) : heuristique (distance a vol d'oiseau vers la destination)
 *   f(n) : critere de selection
 *
 * Conditions d'optimalite : h(n) doit etre admissible (ne jamais surestimer).
 */
public class AStar {

    private Graph graph;
    private Map<String, Double> heuristics;  // Table des heuristiques injectee

    /**
     * @param graph      Le graphe pondere
     * @param heuristics Table h(n) externe (id ville -> valeur heuristique)
     */
    public AStar(Graph graph, Map<String, Double> heuristics) {
        this.graph = graph;
        this.heuristics = heuristics;
    }

    /**
     * Execute A* depuis startId jusqu'a goalId.
     * Affiche la trace d'execution a chaque iteration.
     *
     * @return La liste de n?uds formant le chemin optimal, ou null si introuvable.
     */
    public List<Node> search(String startId, String goalId) {
        graph.reset();

        Node start = graph.getNode(startId);
        Node goal  = graph.getNode(goalId);

        if (start == null || goal == null) {
            System.out.println("Ville inconnue !");
            return null;
        }

        // Initialisation du n?ud source
        start.setG(0);
        start.setH(heuristics.getOrDefault(startId, 0.0));

        // Open list : file de priorite ordonnee par f(n) croissant
        PriorityQueue<Node> openList = new PriorityQueue<>();
        // Closed list : ensemble des n?uds definitivement explores
        Set<String> closedList = new LinkedHashSet<>();
        // Map pour acceder rapidement aux n?uds de l'open list
        Map<String, Node> openMap = new HashMap<>();

        openList.add(start);
        openMap.put(startId, start);

        int iteration = 0;

        System.out.println("+==============================================================+");
        System.out.println("|              ALGORITHME A* ? Trace d'execution              |");
        System.out.println("+==============================================================+");
        System.out.println("Source : " + startId + "  |  Destination : " + goalId);
        System.out.println();

        while (!openList.isEmpty()) {
            iteration++;

            // Extraire le n?ud n avec le f(n) minimal
            Node current = openList.poll();
            openMap.remove(current.getId());

            System.out.println("=== Iteration " + iteration + " ===");
            System.out.printf("Noeud courant : %-12s | g=%-6.0f h=%-6.0f f=%.0f%n",
                    current.getId(), current.getG(), current.getH(), current.getF());

            // --- Verification du but ---
            if (current.getId().equals(goalId)) {
                System.out.println("[OK] Destination atteinte !");
                printLists(openList, closedList);
                System.out.println();
                return reconstructPath(current);
            }

            // Ajouter a la closed list
            closedList.add(current.getId());

            // --- Developper les voisins ---
            for (Edge edge : graph.getNeighbors(current.getId())) {
                Node neighbor = edge.getDestination();
                String nId = neighbor.getId();

                // Ignorer les n?uds deja explores
                if (closedList.contains(nId)) continue;

                double gNew = current.getG() + edge.getWeight();

                if (!openMap.containsKey(nId) || gNew < neighbor.getG()) {
                    neighbor.setG(gNew);
                    neighbor.setH(heuristics.getOrDefault(nId, 0.0));
                    neighbor.setParent(current);

                    // Si deja dans l'open list, retirer et reinserer avec nouveau f
                    if (openMap.containsKey(nId)) {
                        openList.remove(neighbor);
                    }
                    openList.add(neighbor);
                    openMap.put(nId, neighbor);
                }
            }

            printLists(openList, closedList);
            System.out.println();
        }

        System.out.println("[KO] Aucun chemin trouve.");
        return null;
    }

    /**
     * Affiche l'open list et la closed list a la fin de chaque iteration.
     */
    private void printLists(PriorityQueue<Node> openList, Set<String> closedList) {
        // Copie triee de l'open list pour l'affichage
        List<Node> sorted = new ArrayList<>(openList);
        Collections.sort(sorted);
        StringBuilder openStr = new StringBuilder("[");
        for (int i = 0; i < sorted.size(); i++) {
            Node n = sorted.get(i);
            openStr.append(n.getId()).append("(f=").append((int)n.getF()).append(")");
            if (i < sorted.size() - 1) openStr.append(", ");
        }
        openStr.append("]");

        System.out.println("Open list  : " + openStr);
        System.out.println("Closed list: " + closedList);
    }

    /**
     * Reconstruit le chemin en remontant les parents depuis le n?ud but.
     */
    private List<Node> reconstructPath(Node goal) {
        List<Node> path = new ArrayList<>();
        Node current = goal;
        while (current != null) {
            path.add(0, current);
            current = current.getParent();
        }
        return path;
    }

    /**
     * Affiche le chemin et les statistiques finales.
     */
    public static void printResult(List<Node> path, Set<String> closedSet) {
        if (path == null || path.isEmpty()) {
            System.out.println("Aucun chemin trouve.");
            return;
        }

        System.out.println("+==============================================================+");
        System.out.println("|                     RESULTAT FINAL                          |");
        System.out.println("+==============================================================+");

        StringBuilder sb = new StringBuilder();
        double totalCost = 0;
        for (int i = 0; i < path.size(); i++) {
            sb.append(path.get(i).getId());
            if (i < path.size() - 1) {
                sb.append(" -> ");
                totalCost += path.get(i + 1).getG() - path.get(i).getG();
            }
        }
        System.out.println("Chemin optimal : " + sb);
        System.out.printf("Cout total     : %.0f km%n", path.get(path.size() - 1).getG());
        System.out.println("Noeuds developpes (|Closed|) : " + closedSet.size());
    }
}
