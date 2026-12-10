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

public class TiendasCercanas {

    public static String ejecutar() {

        Graph<String, String> grafo =
                new AdjacencyMapGraph<>(false);

        var centro = grafo.insertVertex("Centro");
        var norte = grafo.insertVertex("Norte");
        var sur = grafo.insertVertex("Sur");

        grafo.insertEdge(centro, norte, "Conexion 1");
        grafo.insertEdge(centro, sur, "Conexion 2");

        return "Sucursales: " + grafo.numVertices()
                + "\nConexiones: " + grafo.numEdges();
    }
}
