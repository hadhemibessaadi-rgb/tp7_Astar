#!/bin/bash
# Compile et exécute le projet TP7 A*
# Usage : bash run.sh

SRC="src/main/java"
OUT="out"

echo "=== Compilation ==="
mkdir -p $OUT

javac -encoding UTF-8 -d $OUT \
    $SRC/astar/Node.java \
    $SRC/astar/Edge.java \
    $SRC/astar/Graph.java \
    $SRC/astar/AStar.java \
    $SRC/bfs_ucs/UCS.java \
    $SRC/bfs_ucs/BestFirstSearch.java \
    $SRC/Main.java

if [ $? -ne 0 ]; then
    echo "Erreur de compilation !"
    exit 1
fi

echo "=== Exécution ==="
java -Dfile.encoding=UTF-8 -cp $OUT Main
