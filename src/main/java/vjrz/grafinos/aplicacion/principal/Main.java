package vjrz.grafinos.aplicacion.principal;

import javaFx.application.Application;
import javaFx.stage.Stage;
import vjrz.grafinos.aplicacion.ventanas.VentanaMenu;

public class Main extends Application {
    @Override
    public void start(Stage escenario){
        VentanaMenu.mostrar(escenario);
        public static void main(String[] args){
            launch(args);
        }
    }
}
