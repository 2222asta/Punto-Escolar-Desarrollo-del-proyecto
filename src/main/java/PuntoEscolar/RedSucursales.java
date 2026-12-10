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

public class RedSucursales {

    public static String ejecutar() {

        Graph<String, String> grafo =
                new AdjacencyMapGraph<>(true);

        var centro = grafo.insertVertex("Centro");
        var norte = grafo.insertVertex("Norte");
        var sur = grafo.insertVertex("Sur");

        grafo.insertEdge(centro, norte, "Envio");
        grafo.insertEdge(norte, sur, "Envio");
        grafo.insertEdge(centro, sur, "Envio");

        return "Sucursales: " + grafo.numVertices()
                + "\nConexiones dirigidas: " + grafo.numEdges();
    }
}
