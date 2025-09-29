/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package costosminimos;

import java.util.*;

public class Costosminimos {

    static int minKey(int[] key, boolean[] used) {
        int min = Integer.MAX_VALUE, idx = -1;
        for (int v = 0; v < key.length; v++){
            if (!used[v] && key[v] < min) {
                min = key[v];
                idx = v;
            }    
        }
        return idx;
    }
    static void primMST(int[][] graph) {
        int V = graph.length;
        int[] parent = new int[V];
        int[] key = new int[V];
        boolean[] used = new boolean[V];

        Arrays.fill(key, Integer.MAX_VALUE);
        key[0] = 0; parent[0] = -1;

        for (int i = 0; i < V - 1; i++) {
            int u = minKey(key, used);
            used[u] = true;
            for (int v = 0; v < V; v++) {
                if (graph[u][v] != Integer.MAX_VALUE && !used[v] && graph[u][v] < key[v]) {
                    parent[v] = u;
                    key[v] = graph[u][v];
                }
            }
        }

        int total = 0;
        System.out.println("Aristas del MST (Prim):");
        for (int i = 1; i < V; i++) {
            System.out.println(parent[i] + " - " + i + " : " + graph[i][parent[i]]);
            total += graph[i][parent[i]];
        }
        System.out.println("Costo total MST = " + total);
    }

    static class Edge implements Comparable<Edge> {
         int src, dest, weight;
         public int compareTo(Edge o) { return Integer.compare(this.weight, o.weight);}
    }
    static class Subset { int parent, rank;}
    
    static int find(Subset [] s, int i){
        if (s [i].parent != i) s[i].parent =find(s, s[i].parent);
        return s[i].parent;
    }
    
    static void union (Subset[] s, int x, int y){
        int xr = find(s, x), yr = find(s, y);
        if (xr == yr) return;
        if (s[xr].rank < s[yr].rank) s[xr].parent = yr;
        else if (s[xr].rank > s [yr].rank) s[yr].parent = xr;
        else { s[yr].parent = xr; s[xr].rank++;}
    }
    
    static void kruskalMST(int[][] graph) {
        int V = graph.length;
        List<Edge> edges = new ArrayList <>();
        
        for (int i = 0; i < V; i++){
            for (int j = i + 1; j < V; j++) {
                if (graph[i][j] != Integer.MAX_VALUE){
                    Edge e = new Edge();
                    e.src = i; e.dest = j; e.weight = graph[i][j];
                    edges.add(e);
                }
            }  
        }
        
        Collections.sort(edges);
        
        Subset[] sets = new Subset[V];
        for (int i = 0; i < V; i++){ sets[i] = new Subset(); sets[i].parent = i; sets[i].rank = 0;}
        
        int count = 0,total = 0;
        System.out.println("Aristas del MST (Kruskal):");
        for (Edge e: edges){
            int x = find(sets, e.src);
            int y = find (sets, e.dest);
            if (x != y){
                System.out.println(e.src + "_" + e.dest + "(" + e.weight +")");
                total += e.weight;
                union (sets, x, y);
                count++;
            }
        }
        System.out.println("Costo total MST (Kruskal) = " + total);
    }
    
    public static void main(String[] args) {
        final int INF = Integer.MAX_VALUE;
        int[][] graph = {
            {INF, 6,   1,   5,   INF, INF},
            {6,   INF, 2,   INF, 5,   INF},
            {1,   2,   INF, 2,   6,   INF},
            {5,   INF, 2,   INF, INF, 4},
            {INF, 5,   6,   INF, INF, 3},
            {INF, INF, INF, 4,   3,   INF}
        };
        primMST(graph);
        System.out.println("----");
        kruskalMST(graph);
    }
}
       

    

