/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package metodokruskal;
 import java.util.*;

public class Metodokruskal {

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
        
        int count = 0, total = 0, descartadas = 0;
        System.out.println("==kruskal==");
        System.out.println("Aristas seleccionadas:");
        for (Edge e: edges){
            int x = find(sets, e.src);
            int y = find (sets, e.dest);
            if (x != y){
                System.out.println(e.src + "_" + e.dest + "(" + e.weight +")");
                total += e.weight;
                union (sets, x, y);
                count++;
            }else{
                descartadas++;
            }
        }
        System.out.println("Costo total MST (Kruskal) = " + total);
        System.out.println("Numero de aristas descartadas = " + descartadas);
        System.out.println();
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
     
        System.out.println("----");
        kruskalMST(graph);
    }
}

