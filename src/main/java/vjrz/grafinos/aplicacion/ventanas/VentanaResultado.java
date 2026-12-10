package vjrz.grafinos.aplicacion.ventanas;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class VentanaResultado {
    public static void mostrar(String categoria, int numero, Stage escenario) {
        String resultado = "Ejemplo pendiente de implementar.";
        
        Label titulo = new Label("Resultado del ejemplo " + numero);
        Label texto = new Label(resultado);
        Button regresar = new Button("Regresar");
        
        regresar.setOnAction(e -> VentanaEjemplos.mostrar(categoria, escenario));
        
        VBox contenido = new VBox(15, titulo, texto, regresar);
        contenido.setAlignment(Pos.CENTER);

        escenario.setScene(new Scene(contenido, 800, 500));
    }
}
