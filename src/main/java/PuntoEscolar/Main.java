/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PuntoEscolar;

/**
 *
 * @author PC
 */
import javafx.application.Application;
import javafx.stage.Stage;
import vjrz.grafinos.aplicacion.ventanas.VentanaMenu;

public class Main extends Application {
@Override
    public void start(Stage escenario) {
        VentanaMenu.mostrar(escenario);
    }

    public static void main(String[] args) {
        launch(args);
    }
}



