/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistemas;

import java.util.*;

public class Sistemas {

    static final int NODOS = 6;
    static List<List<Integer>> red = new ArrayList<>();

    public static void main(String[] args) {
        // Inicializar la lista de adyacencia
        for (int i = 0; i < NODOS; i++) {
            red.add(new ArrayList<>());
        }

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- Simulación de Red de Computadoras ---");
            System.out.println("1. Agregar conexión entre nodos");
            System.out.println("2. Verificar comunicación entre nodos (BFS)");
            System.out.println("3. Encontrar camino más corto (en saltos)");
            System.out.println("4. Mostrar red (lista de adyacencia)");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese nodo origen (0-5): ");
                    int origen = sc.nextInt();
                    System.out.print("Ingrese nodo destino (0-5): ");
                    int destino = sc.nextInt();
                    agregarConexion(origen, destino);
                    break;
                case 2:
                    System.out.print("Ingrese nodo origen: ");
                    origen = sc.nextInt();
                    System.out.print("Ingrese nodo destino: ");
                    destino = sc.nextInt();
                    if (puedeComunicar(origen, destino)) {
                        System.out.println("Sí, " + origen + " puede comunicarse con " + destino);
                    } else {
                        System.out.println("No, " + origen + " no puede comunicarse con " + destino);
                    }
                    break;
                case 3:
                    System.out.print("Ingrese nodo origen: ");
                    origen = sc.nextInt();
                    System.out.print("Ingrese nodo destino: ");
                    destino = sc.nextInt();
                    List<Integer> camino = caminoMasCorto(origen, destino);
                    if (camino.isEmpty()) {
                        System.out.println("No hay camino entre los nodos.");
                    } else {
                        System.out.println("Camino más corto: " + camino + " (Saltos: " + (camino.size() - 1) + ")");
                    }
                    break;
                case 4:
                    mostrarRed();
                    break;
                case 0:
                    System.out.println("Programa finalizado.");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    static void agregarConexion(int origen, int destino) {
        if (origen >= 0 && origen < NODOS && destino >= 0 && destino < NODOS) {
            red.get(origen).add(destino);
            // Si quieres que sea bidireccional, agrega también:
            // red.get(destino).add(origen);
            System.out.println("Conexión agregada de " + origen + " a " + destino);
        } else {
            System.out.println("Nodos fuera de rango.");
        }
    }

    static boolean puedeComunicar(int origen, int destino) {
        boolean[] visitado = new boolean[NODOS];
        Queue<Integer> cola = new LinkedList<>();
        cola.add(origen);
        visitado[origen] = true;

        while (!cola.isEmpty()) {
            int actual = cola.poll();
            if (actual == destino) return true;

            for (int vecino : red.get(actual)) {
                if (!visitado[vecino]) {
                    visitado[vecino] = true;
                    cola.add(vecino);
                }
            }
        }
        return false;
    }

    static List<Integer> caminoMasCorto(int origen, int destino) {
        boolean[] visitado = new boolean[NODOS];
        int[] anterior = new int[NODOS];
        Arrays.fill(anterior, -1);

        Queue<Integer> cola = new LinkedList<>();
        cola.add(origen);
        visitado[origen] = true;

        while (!cola.isEmpty()) {
            int actual = cola.poll();
            if (actual == destino) break;

            for (int vecino : red.get(actual)) {
                if (!visitado[vecino]) {
                    visitado[vecino] = true;
                    anterior[vecino] = actual;
                    cola.add(vecino);
                }
            }
        }

        // Reconstruir camino
        List<Integer> camino = new ArrayList<>();
        int actual = destino;
        while (actual != -1) {
            camino.add(actual);
            actual = anterior[actual];
        }
        Collections.reverse(camino);

        if (camino.get(0) != origen) {
            return new ArrayList<>(); // No hay camino
        }
        return camino;
    }

    static void mostrarRed() {
        System.out.println("Lista de adyacencia de la red:");
        for (int i = 0; i < red.size(); i++) {
            System.out.println("Nodo " + i + " -> " + red.get(i));
        }
    }
}

