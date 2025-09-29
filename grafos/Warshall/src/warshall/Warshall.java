/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package warshall;

public class Warshall {

    public static void warshall(int[][] graph) {
        int V = graph.length;
        int[][] reach = new int[V][V];

        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                reach[i][j] = graph[i][j];
            }
        }

      
        for (int k = 0; k < V; k++) {
            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {
                    if (reach[i][k] == 1 && reach[k][j] == 1) {
                        reach[i][j] = 1;
                    }
                }
            }
        }

    
        System.out.println("Matriz de alcanzabilidad:");
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                System.out.print(reach[i][j] + " ");
            }
            System.out.println();
        }

       
        boolean stronglyConnected = true;
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                if (reach[i][j] == 0) {
                    stronglyConnected = false;
                    break;
                }
            }
            if (!stronglyConnected) break;
        }

        System.out.println("\n¿El grafo es fuertemente conexo?");
        System.out.println(stronglyConnected ? "Sí ✅" : "No");
    }

    public static void main(String[] args) {
        int[][] graph = {
            // 0  1  2  3
            { 0, 1, 0, 0 }, // 0 →
            { 0, 0, 1, 0 }, // 1 →
            { 1, 0, 0, 1 }, // 2 →
            { 0, 0, 0, 0 }  // 3 →
        };

        warshall(graph);
    }
}

