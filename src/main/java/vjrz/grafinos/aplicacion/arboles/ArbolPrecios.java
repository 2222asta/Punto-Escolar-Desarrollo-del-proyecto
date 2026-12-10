package vjrz.grafinos.aplicacion.arboles;

public class ArbolPrecios {

    static class Nodo {
        int precio;
        Nodo izquierda, derecha;

        Nodo(int precio) {
            this.precio = precio;
        }
    }
    static Nodo insertar(Nodo raiz, int precio) {
        if (raiz == null) {
           return new Nodo(precio);
        }

        if (precio < raiz.precio) {
            raiz.izquierda = insertar(raiz.izquierda, precio);
        } else if (precio > raiz.precio) {
            raiz.derecha = insertar(raiz.derecha, precio);
        }

        return raiz;
    }

}