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
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class VentanaMenu {

    public static void mostrar(Stage escenario) {

        Label titulo = new Label("Punto Escolar");
        Label subtitulo = new Label(
                "Todo para tus estudios en un solo lugar");

        Button lineales = new Button("Estructuras lineales");
        Button arboles = new Button("Árboles");
        Button grafos = new Button("Grafos");
        Button algoritmos = new Button("Ordenamiento y búsqueda");

        lineales.setOnAction(e ->
                VentanaEjemplos.mostrar("Lineales", escenario));

        arboles.setOnAction(e ->
                VentanaEjemplos.mostrar("Arboles", escenario));

        grafos.setOnAction(e ->
                VentanaEjemplos.mostrar("Grafos", escenario));

        algoritmos.setOnAction(e ->
                VentanaEjemplos.mostrar("Ordenamiento", escenario));

        VBox contenido = new VBox(15,
                titulo, subtitulo,
                lineales, arboles, grafos, algoritmos);

        contenido.setAlignment(Pos.CENTER);
        contenido.setPadding(new Insets(25));

        escenario.setTitle("Punto Escolar");
        escenario.setScene(new Scene(contenido, 800, 500));
        escenario.show();
    }
}