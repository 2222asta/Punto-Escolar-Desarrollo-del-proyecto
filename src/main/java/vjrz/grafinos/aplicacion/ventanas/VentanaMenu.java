package vjrz.grafinos.aplicacion.ventanas;

import javaFx.geometry.Pos;
import javaFx.scene.Scene;
import javaFx.scene.control.Button;
import javaFx.scene.control.Label;
import javaFx.scene.layout.VBox;
import javaFx.stage.Stage;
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
        
        contenido.setAligment(Pos.CENTER);
        
        escenario.setTitle("Punto Escolar");
        escenario.setScene(new Scene(contenido, 800,500));
        escenario.show();
    }
}
