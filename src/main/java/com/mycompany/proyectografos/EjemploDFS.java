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

public class EjemploDFS {

    static Map<String, List<String>> grafo = new HashMap<>();
    static Set<String> visitados = new HashSet<>();

    public static void main(String[] args) {

        grafo.put("A", Arrays.asList("B", "C"));
        grafo.put("B", Arrays.asList("A", "D", "E"));
        grafo.put("C", Arrays.asList("A", "F"));
        grafo.put("D", Arrays.asList("B"));
        grafo.put("E", Arrays.asList("B", "F"));
        grafo.put("F", Arrays.asList("C", "E"));

        System.out.println("Recorrido DFS:");

        dfs("A");
    }

    public static void dfs(String nodo) {

        visitados.add(nodo);
        System.out.print(nodo + " ");

        for (String vecino : grafo.get(nodo)) {

            if (!visitados.contains(vecino)) {
                dfs(vecino);
            }
        }
    }
}

