/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectografos;

/**
 *
 * @author PC
 */

import java.util.*;

public class EjemploDijkstra {

    static Map<String, Map<String, Integer>> grafo = new HashMap<>();

    public static void main(String[] args) {

        agregarArista("A", "B", 4);
        agregarArista("A", "C", 2);
        agregarArista("B", "C", 1);
        agregarArista("B", "D", 5);
        agregarArista("C", "D", 8);
        agregarArista("C", "E", 10);
        agregarArista("D", "E", 2);

        dijkstra("A", "E");
    }

    public static void agregarArista(String a, String b, int peso) {

        grafo.putIfAbsent(a, new HashMap<>());
        grafo.putIfAbsent(b, new HashMap<>());

        grafo.get(a).put(b, peso);
        grafo.get(b).put(a, peso);
    }

    public static void dijkstra(String inicio, String destino) {

        Map<String, Integer> distancias = new HashMap<>();
        Map<String, String> anteriores = new HashMap<>();

        for (String nodo : grafo.keySet()) {
            distancias.put(nodo, Integer.MAX_VALUE);
        }

        distancias.put(inicio, 0);

        PriorityQueue<String> cola = new PriorityQueue<>(
            Comparator.comparingInt(distancias::get)
        );

        cola.add(inicio);

        while (!cola.isEmpty()) {

            String actual = cola.poll();

            for (String vecino : grafo.get(actual).keySet()) {

                int nuevaDistancia = distancias.get(actual)
                        + grafo.get(actual).get(vecino);

                if (nuevaDistancia < distancias.get(vecino)) {

                    distancias.put(vecino, nuevaDistancia);
                    anteriores.put(vecino, actual);

                    cola.remove(vecino);
                    cola.add(vecino);
                }
            }
        }

        List<String> ruta = new ArrayList<>();
        String actual = destino;

        while (actual != null) {
            ruta.add(actual);
            actual = anteriores.get(actual);
        }

        Collections.reverse(ruta);

        System.out.println("Ruta mas corta: " + ruta);
        System.out.println("Distancia total: "
                + distancias.get(destino));
    }
}

