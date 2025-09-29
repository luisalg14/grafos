/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package floyd;

import java.util.*;

public class Floyd {

    static final int INF = 99999;

    public static void floydWarshall(int[][] graph) {
        int V = graph.length;
        int[][] dist = new int[V][V];
        int[][] next = new int[V][V];

        
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                dist[i][j] = graph[i][j];
                if (graph[i][j] != INF && i != j) {
                    next[i][j] = j;
                } else {
                    next[i][j] = -1;
                }
            }
        }

        
        for (int k = 0; k < V; k++) {
            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {
                    if (dist[i][k] != INF && dist[k][j] != INF &&
                        dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                        next[i][j] = next[i][k];
                    }
                }
            }
        }

        // Mostrar matriz de distancias
        System.out.println("Matriz de distancias más cortas:");
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                if (dist[i][j] == INF) {
                    System.out.print("INF ");
                } else {
                    System.out.print(dist[i][j] + "   ");
                }
            }
            System.out.println();
        }

        
        System.out.print("\nCamino mínimo de 0 a 3: ");
        if (next[0][3] == -1) {
            System.out.println("No existe camino.");
        } else {
            List<Integer> path = reconstructPath(0, 3, next);
            for (int i = 0; i < path.size(); i++) {
                System.out.print(path.get(i));
                if (i < path.size() - 1) System.out.print(" → ");
            }
            System.out.println("\nDistancia: " + dist[0][3]);
        }
    }

    static List<Integer> reconstructPath(int u, int v, int[][] next) {
        if (next[u][v] == -1) return new ArrayList<>();

        List<Integer> path = new ArrayList<>();
        path.add(u);
        while (u != v) {
            u = next[u][v];
            path.add(u);
        }
        return path;
    }

    public static void main(String[] args) {
        final int INF = Floyd.INF;

        int[][] graph = {
           
            { 0,  10, INF, INF,  3 }, 
            {INF,  0,   2,  INF,  4 }, 
            {INF, INF,  0,    9, INF }, 
            {INF, INF,  7,    0, INF }, 
            {INF,  1,   8,    2,  0 }  
        };

        floydWarshall(graph);
    }
}

