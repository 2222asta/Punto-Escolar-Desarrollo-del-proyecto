package vjrz.grafinos.aplicacion.ventanas;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class VentanaEjemplos {
    public static void mostrar(String categoria, Stage escenario) {
        Label titulo = new Label("Ejemplos de " + categoria);

        Button uno = new Button("Ejemplo 1");
        Button dos = new Button("Ejemplo 2");
        Button tres = new Button("Ejemplo 3");
        Button regresar = new Button("Regresar");
        
        uno.setOnAction(e -> VentanaResultado.mostrar(categoria, 1, escenario));
        dos.setOnAction(e -> VentanaResultado.mostrar(categoria, 2, escenario));
        tres.setOnAction(e -> VentanaResultado.mostrar(categoria, 3, escenario));
        
        regresar.setOnAction(e -> VentanaMenu.mostrar(escenario));
        
        VBox contenido = new VBox(15, titulo, uno, dos, tres, regresar);
        contenido.setAlignment(Pos.CENTER);

        escenario.setScene(new Scene(contenido, 800, 500));
    }
}