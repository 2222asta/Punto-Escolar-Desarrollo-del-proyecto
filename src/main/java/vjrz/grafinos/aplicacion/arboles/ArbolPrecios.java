package vjrz.grafinos.aplicacion.arboles;

public class ArbolPrecios {

    static class Nodo {
        int precio;
        Nodo izquierda, derecha;

        Nodo(int precio) {
            this.precio = precio;
        }
    }

}