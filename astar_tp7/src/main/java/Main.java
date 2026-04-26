import astar.AStar;
import astar.Graph;
import astar.Node;
import bfs_ucs.BestFirstSearch;
import bfs_ucs.UCS;

import java.util.*;

/**
 * =========================================================
 *  TP n?7 ? Algorithme A*
 *  Fondements de l'IA ? GLSI 2 ? 2025/2026
 *  Enseignant : Mohamed Lassoued
 * =========================================================
 *
 *  REMARQUE SUR L'IA : Ce code a ete genere en partie avec
 *  l'aide de Claude (Anthropic). Les algorithmes, les traces
 *  manuelles et les analyses ont ete verifies et compris par
 *  l'etudiant. Aucune partie n'a ete copiee sans comprehension.
 * =========================================================
 */
public class Main {

    // ----------------------------------------------------------------
    // Construction du graphe Tunis -> Tozeur
    // ----------------------------------------------------------------
    public static Graph buildGraph() {
        Graph g = new Graph();
        // Noeuds (villes)
        g.addNode("Tunis");
        g.addNode("Sousse");
        g.addNode("Kairouan");
        g.addNode("Sfax");
        g.addNode("Gafsa");
        g.addNode("Tozeur");

        // Aretes ponderees (distances routieres en km)
        g.addEdge("Tunis",    "Sousse",   140);
        g.addEdge("Tunis",    "Kairouan", 160);
        g.addEdge("Sousse",   "Kairouan",  90);
        g.addEdge("Sousse",   "Sfax",     130);
        g.addEdge("Kairouan", "Gafsa",    200);
        g.addEdge("Sfax",     "Gafsa",    150);
        g.addEdge("Gafsa",    "Tozeur",    90);
        return g;
    }

    // ----------------------------------------------------------------
    // Table des heuristiques h(n) ? distance a vol d'oiseau vers Tozeur
    // ----------------------------------------------------------------
    public static Map<String, Double> buildHeuristics() {
        Map<String, Double> h = new HashMap<>();
        h.put("Tunis",    400.0);
        h.put("Sousse",   300.0);
        h.put("Kairouan", 250.0);
        h.put("Sfax",     230.0);
        h.put("Gafsa",    100.0);
        h.put("Tozeur",     0.0);
        return h;
    }

    // ----------------------------------------------------------------
    // Graphe etendu (Question 4 ? Gabes et El Kef)
    // ----------------------------------------------------------------
    public static Graph buildExtendedGraph() {
        Graph g = buildGraph();
        g.addNode("Gabes");
        g.addNode("ElKef");
        g.addEdge("Sfax",     "Gabes",  75);
        g.addEdge("Gabes",    "Gafsa", 130);
        g.addEdge("Tunis",    "ElKef", 170);
        g.addEdge("ElKef",    "Kairouan", 110);
        return g;
    }

    public static Map<String, Double> buildExtendedHeuristics() {
        Map<String, Double> h = buildHeuristics();
        h.put("Gabes",  180.0);
        h.put("ElKef",  320.0);
        return h;
    }

    // ----------------------------------------------------------------
    // Affichage d'un chemin
    // ----------------------------------------------------------------
    private static void printPath(List<Node> path, String label) {
        if (path == null) { System.out.println(label + " : Aucun chemin."); return; }
        StringBuilder sb = new StringBuilder(label + " : ");
        for (int i = 0; i < path.size(); i++) {
            sb.append(path.get(i).getId());
            if (i < path.size() - 1) sb.append(" -> ");
        }
        System.out.println(sb);
        System.out.printf("Cout : %.0f km%n", path.get(path.size() - 1).getG());
    }

    // ================================================================
    public static void main(String[] args) {

        // ==============================================================
        // EXP 1 ? A* de base : Tunis -> Tozeur
        // ==============================================================
        System.out.println("\n" + "=".repeat(66));
        System.out.println("  EXPERIENCE 1 ? A* de base (heuristiques admissibles)");
        System.out.println("=".repeat(66));

        Graph graph1 = buildGraph();
        Map<String, Double> heuristics1 = buildHeuristics();
        AStar astar1 = new AStar(graph1, heuristics1);
        List<Node> pathAstar = astar1.search("Tunis", "Tozeur");
        printPath(pathAstar, "Chemin A*");

        // ==============================================================
        // EXP 2 ? Q2b : h(Gafsa) = 500 (heuristique inadmissible)
        // ==============================================================
        System.out.println("\n" + "=".repeat(66));
        System.out.println("  EXPERIENCE 2 ? Heuristique inadmissible : h(Gafsa) = 500");
        System.out.println("=".repeat(66));

        Graph graph2 = buildGraph();
        Map<String, Double> heuristics2 = buildHeuristics();
        heuristics2.put("Gafsa", 500.0);   // heuristique invalide ? surestime
        AStar astar2 = new AStar(graph2, heuristics2);
        List<Node> pathBad = astar2.search("Tunis", "Tozeur");
        printPath(pathBad, "Chemin A* (h inadmissible)");

        // ==============================================================
        // EXP 3 ? Q3 : Comparaison UCS vs Best-First vs A*
        // ==============================================================
        System.out.println("\n" + "=".repeat(66));
        System.out.println("  EXPERIENCE 3 ? Comparaison UCS / Best-First / A*");
        System.out.println("=".repeat(66));

        // UCS
        Graph graphUCS = buildGraph();
        UCS ucs = new UCS(graphUCS);
        List<Node> pathUCS = ucs.search("Tunis", "Tozeur");
        printPath(pathUCS, "Chemin UCS");

        System.out.println();

        // Best-First
        Graph graphBF = buildGraph();
        Map<String, Double> hBF = buildHeuristics();
        BestFirstSearch bfs = new BestFirstSearch(graphBF, hBF);
        List<Node> pathBF = bfs.search("Tunis", "Tozeur");
        printPath(pathBF, "Chemin Best-First");

        System.out.println();

        // ==============================================================
        // EXP 4 ? Q4 : Graphe etendu (Gabes, El Kef)
        // ==============================================================
        System.out.println("\n" + "=".repeat(66));
        System.out.println("  EXPERIENCE 4 ? Graphe etendu (Gabes + El Kef)");
        System.out.println("=".repeat(66));

        Graph graphExt = buildExtendedGraph();
        Map<String, Double> hExt = buildExtendedHeuristics();
        AStar astarExt = new AStar(graphExt, hExt);
        List<Node> pathExt = astarExt.search("Tunis", "Tozeur");
        printPath(pathExt, "Chemin A* etendu");

        // ==============================================================
        // TABLEAU RECAPITULATIF
        // ==============================================================
        System.out.println("\n" + "=".repeat(66));
        System.out.println("  TABLEAU COMPARATIF");
        System.out.println("=".repeat(66));
        System.out.printf("%-15s %-35s %-10s%n", "Algorithme", "Chemin", "Cout(km)");
        System.out.println("-".repeat(65));

        String pathAstarStr = (pathAstar != null) ? formatPath(pathAstar) : "N/A";
        String pathUCSStr   = (pathUCS != null)   ? formatPath(pathUCS)   : "N/A";
        String pathBFStr    = (pathBF != null)     ? formatPath(pathBF)    : "N/A";

        double costAstar = (pathAstar != null) ? pathAstar.get(pathAstar.size()-1).getG() : 0;
        double costUCS   = (pathUCS != null)   ? pathUCS.get(pathUCS.size()-1).getG()     : 0;
        double costBF    = (pathBF != null)    ? pathBF.get(pathBF.size()-1).getG()        : 0;

        System.out.printf("%-15s %-35s %-10.0f%n", "A*",         pathAstarStr, costAstar);
        System.out.printf("%-15s %-35s %-10.0f%n", "UCS",        pathUCSStr,   costUCS);
        System.out.printf("%-15s %-35s %-10.0f%n", "Best-First", pathBFStr,    costBF);
    }

    private static String formatPath(List<Node> path) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < path.size(); i++) {
            sb.append(path.get(i).getId());
            if (i < path.size() - 1) sb.append("->");
        }
        return sb.toString();
    }
}
