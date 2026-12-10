
package com.mycompany.proyectografos;

/**
 *
 * @author PC
 */

import java.util.*;

public class EjemploBFS {

    public static void main(String[] args) {

        Map<String, List<String>> grafo = new HashMap<>();

        grafo.put("A", Arrays.asList("B", "C"));
        grafo.put("B", Arrays.asList("A", "D", "E"));
        grafo.put("C", Arrays.asList("A", "F"));
        grafo.put("D", Arrays.asList("B"));
        grafo.put("E", Arrays.asList("B", "F"));
        grafo.put("F", Arrays.asList("C", "E"));

        Queue<String> cola = new LinkedList<>();
        Set<String> visitados = new HashSet<>();

        cola.add("A");
        visitados.add("A");

        System.out.println("Recorrido BFS:");

        while (!cola.isEmpty()) {

            String actual = cola.poll();
            System.out.print(actual + " ");

            for (String vecino : grafo.get(actual)) {

                if (!visitados.contains(vecino)) {
                    visitados.add(vecino);
                    cola.add(vecino);
                }
            }
        }
    }
}

