package vjrz.grafinos.aplicacion.ventanas;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
public class VentanaMenu {
    public static void mostrar(Stage escenario){
        Label titulo = new Label("Punto Escolar");
        Label subtitulo = new Label("Todo para tus estudios en un solo lugar");
        
        Button lineales = new Button("Estructuras lineales");
        Button arboles = new Button("Arboles");
        Button grafos = new Button("Grafos");
        Button ordenamiento = new Button("Ordenamiento y busqueda");
        
        lineales.setOnAction(e -> VentanaEjemplos.mostrar("Lineales", escenario));
        arboles.setOnAction(e-> VentanaEjemplos.mostrar("Arboles", escenario));
        grafos.setOnAction(e-> VentanaEjemplos.mostrar("Grafos", escenario));
        ordenamiento.setOnAction(e-> VentanaEjemplos.mostrar("Ordenamiento", escenario));
        
        VBox contenido = new VBox(15, titulo, subtitulo, lineales, arboles, grafos, ordenamiento);
        
        contenido.setAlignment(Pos.CENTER);
        
        escenario.setTitle("Punto Escolar");
        escenario.setScene(new Scene(contenido, 800,500));
        escenario.show();
    }
}
