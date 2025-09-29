/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package caminoscortos;

import java.util.*;
public class Caminoscortos{
    static void shortestPath(List<List<Integer>> graph, int origen, int destino) {
        int V = graph.size();
        boolean[] visited = new boolean[V];
        int[] parent = new int[V];
        Arrays.fill(parent, -1);

        Queue<Integer> queue = new LinkedList<>();
        visited[origen] = true;
        queue.add(origen);
        
        while (!queue.isEmpty()) {
            int u = queue.poll();
            if (u == destino) break; 
            for (int v : graph.get(u)) {
                if (!visited[v]) {
                    visited[v] = true;
                    parent[v] = u;
                    queue.add(v);
                }
            }
        }
        if (!visited[destino]) {
            System.out.println("No existe camino entre " + origen + " y " + destino);
            return;
        }
        List<Integer> path = new ArrayList<>();
        for (int v = destino; v != -1; v = parent[v]) {
            path.add(v);
        }
        Collections.reverse(path);
      
        System.out.print("Camino más corto → ");
        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i));
            if (i < path.size() - 1) System.out.print(" → ");
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        int V = 6; 
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < V; i++) graph.add(new ArrayList<>());
        graph.get(0).add(1); graph.get(1).add(0);
        graph.get(0).add(2); graph.get(2).add(0);
        graph.get(1).add(3); graph.get(3).add(1);
        graph.get(2).add(3); graph.get(3).add(2);
        graph.get(3).add(4); graph.get(4).add(3);
        graph.get(4).add(5); graph.get(5).add(4);
        int origen = 0, destino = 5;
        shortestPath(graph, origen, destino);
    }
}
