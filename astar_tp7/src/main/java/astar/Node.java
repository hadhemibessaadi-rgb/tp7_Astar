package astar;

/**
 * Represente un n?ud dans le graphe de recherche A*.
 * La valeur h(n) est injectee depuis une source externe (table d'heuristiques)
 * et NON stockee en dur dans le n?ud, ce qui permet de changer d'heuristique
 * sans modifier la structure de donnees.
 */
public class Node implements Comparable<Node> {

    private String id;       // Identifiant / nom de la ville
    private double g;        // Cout reel depuis la source
    private double h;        // Heuristique (injectee depuis HeuristicTable)
    private double f;        // f = g + h
    private Node parent;     // Noeud parent pour reconstruire le chemin

    public Node(String id) {
        this.id = id;
        this.g = Double.MAX_VALUE;
        this.h = 0;
        this.f = Double.MAX_VALUE;
        this.parent = null;
    }

    // --- Getters / Setters ---

    public String getId() { return id; }

    public double getG() { return g; }
    public void setG(double g) {
        this.g = g;
        this.f = this.g + this.h;
    }

    public double getH() { return h; }
    public void setH(double h) {
        this.h = h;
        this.f = this.g + this.h;
    }

    public double getF() { return f; }

    public Node getParent() { return parent; }
    public void setParent(Node parent) { this.parent = parent; }

    /**
     * Comparaison par f(n) croissant pour la PriorityQueue.
     */
    @Override
    public int compareTo(Node other) {
        return Double.compare(this.f, other.f);
    }

    @Override
    public String toString() {
        return id + String.format("(g=%.0f,h=%.0f,f=%.0f)", g, h, f);
    }
}
