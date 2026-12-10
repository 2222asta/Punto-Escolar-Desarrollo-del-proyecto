/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PuntoEscolar;

/**
 *
 * @author PC
 */
import net.datastructures.AdjacencyMapGraph;
import net.datastructures.Graph;

public class RutasEntrega {

    public static String ejecutar() {

        Graph<String, String> grafo =
                new AdjacencyMapGraph<>(false);

        var papeleria = grafo.insertVertex("Papeleria");
        var casa1 = grafo.insertVertex("Casa 1");
        var casa2 = grafo.insertVertex("Casa 2");

        grafo.insertEdge(papeleria, casa1, "Ruta 1");
        grafo.insertEdge(papeleria, casa2, "Ruta 2");

        return "Puntos de entrega: " + grafo.numVertices()
                + "\nRutas disponibles: " + grafo.numEdges();
    }
}
