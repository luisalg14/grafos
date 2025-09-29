
package metodoprim;

import java.util.*;
public class Metodoprim {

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
      static void primMST(int[][] graph, int start) {
        int V = graph.length;
        int[] parent = new int[V];
        int[] key = new int[V];
        boolean[] used = new boolean[V];
        Arrays.fill(key, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        
        key[start]=0;
        parent[start]=-1;
        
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
        System.out.println("== prim iniciado en " + start + "==");
        System.out.println("Aristas seleccionadas (en orden):");
        
        List <int[]> edges = new ArrayList<>();
        for (int v = 0; v < V; v++) if (parent [v] != -1) edges.add (new int[]{parent[v], v});
        
        edges.sort(Comparator.comparingInt(e ->  Math.min(graph[e[0]][e[1]], graph[e[1]][e[0]])));
        
        for (int[] e:  edges) {
            int u =  e[0], v = e[1];
            int w = Math.min (graph[u][v], graph[v][u]);
            System.out.println(u + "_" + v + "("+ w + ")");
            total += w;
        }
        System.out.println("Costo total MST = " + total);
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
        primMST(graph, 0);
        primMST(graph, 2);
    }
}
