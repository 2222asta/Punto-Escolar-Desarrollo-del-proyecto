/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PuntoEscolar;

/**
 *
 * @author PC
 */
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import vjrz.grafinos.aplicacion.lineales.*;
import vjrz.grafinos.aplicacion.arboles.*;
import vjrz.grafinos.aplicacion.grafos.*;
import vjrz.grafinos.aplicacion.ordenamientobusqueda.*;

public class VentanaResultado {

    public static void mostrar(
            String categoria, int numero, Stage escenario) {

        String resultado = ejecutar(categoria, numero);

        Label titulo = new Label("Punto Escolar");
        Label ejemplo = new Label(
                categoria + " - Ejemplo " + numero);

        TextArea area = new TextArea(resultado);
        area.setEditable(false);
        area.setWrapText(true);
        area.setPrefHeight(200);

        Button regresar = new Button("Regresar");

        regresar.setOnAction(e ->
                VentanaEjemplos.mostrar(categoria, escenario));

        VBox contenido = new VBox(15,
                titulo, ejemplo, area, regresar);

        contenido.setAlignment(Pos.CENTER);
        contenido.setPadding(new Insets(25));

        escenario.setScene(
                new Scene(contenido, 800, 500));
    }

    private static String ejecutar(
            String categoria, int numero) {

        switch (categoria) {

            case "Lineales":
                switch (numero) {
                    case 1: return ListaUtiles.ejecutar();
                    case 2: return CarritoCompras.ejecutar();
                    case 3: return ColaClientes.ejecutar();
                }
                break;

            case "Arboles":
                switch (numero) {
                    case 1: return CategoriasProductos.ejecutar();
                    case 2: return ArbolPrecios.ejecutar();
                    case 3: return RecorridoProductos.ejecutar();
                }
                break;

            case "Grafos":
                switch (numero) {
                    case 1: return TiendasCercanas.ejecutar();
                    case 2: return RutasEntrega.ejecutar();
                    case 3: return RedSucursales.ejecutar();
                }
                break;

            case "Ordenamiento":
                switch (numero) {
                    case 1: return OrdenarPrecios.ejecutar();
                    case 2: return OrdenarNombres.ejecutar();
                    case 3: return BuscarUtil.ejecutar();
                }
                break;
        }

        return "Ejemplo no disponible.";
    }
}

