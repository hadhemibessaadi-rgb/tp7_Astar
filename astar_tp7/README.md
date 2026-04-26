# TP n°7 — Algorithme A*
**Fondements de l'IA — GLSI 2 — Semestre 4 — 2025/2026**  
**Enseignant : Mohamed Lassoued**

## Structure du projet

```
astar_tp7/
├── src/main/java/
│   ├── astar/
│   │   ├── Node.java          # Nœud du graphe (g, h, f, parent)
│   │   ├── Edge.java          # Arête pondérée
│   │   ├── Graph.java         # Graphe par liste d'adjacence
│   │   └── AStar.java         # Algorithme A* avec trace
│   ├── bfs_ucs/
│   │   ├── UCS.java           # Uniform Cost Search
│   │   └── BestFirstSearch.java  # Best-First Search
│   └── Main.java              # Point d'entrée — toutes les expériences
├── run.sh                     # Script de compilation et exécution
└── README.md
```

## Prérequis

- Java JDK 11 ou supérieur
- Pas de dépendances externes

## Comment exécuter (VS Code)

### Option 1 — Terminal (recommandé pour les captures)
```bash
cd astar_tp7
bash run.sh
```

### Option 2 — VS Code avec extension Java
1. Ouvrir le dossier `astar_tp7` dans VS Code
2. Installer l'extension **"Extension Pack for Java"**
3. Faire `Run > Run Without Debugging` sur `Main.java`

## Expériences effectuées

| Expérience | Description |
|---|---|
| 1 | A* de base : Tunis → Tozeur (heuristiques admissibles) |
| 2 | Q2b : h(Gafsa)=500 — heuristique inadmissible |
| 3 | Comparaison UCS / Best-First / A* |
| 4 | Q4 : Graphe étendu avec Gabès et El Kef |

## Mettre le projet sur GitHub

```bash
# 1. Initialiser git dans le dossier
cd astar_tp7
git init

# 2. Ajouter tous les fichiers
git add .

# 3. Premier commit
git commit -m "TP7 A* - Fondements IA GLSI2"

# 4. Créer un repo sur github.com (bouton "New repository")
# Copier le lien HTTPS (ex: https://github.com/TON_NOM/tp7-astar.git)

# 5. Lier et pousser
git remote add origin https://github.com/TON_NOM/tp7-astar.git
git branch -M main
git push -u origin main
```

## Déclaration IA

Ce code a été développé avec l'assistance de Claude (Anthropic).  
Les algorithmes, traces d'exécution et analyses ont été vérifiés et compris par l'étudiant.
