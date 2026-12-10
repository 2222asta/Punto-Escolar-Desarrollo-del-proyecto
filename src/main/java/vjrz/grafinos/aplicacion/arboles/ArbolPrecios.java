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
    
    static boolean buscar(Nodo raiz, int precio) {
     if (raiz == null) {
         return false;
        }

        if (raiz.precio == precio) {
            return true;
        }

        if (precio < raiz.precio) {
            return buscar(raiz.izquierda, precio);
        }

        return buscar(raiz.derecha, precio);
    }
    
    public static String ejecutar() {
        Nodo raiz = null;

        raiz = insertar(raiz, 35);
        raiz = insertar(raiz, 8);
        raiz = insertar(raiz, 12);
        raiz = insertar(raiz, 180);
        
            return "Precio buscado: $12\n¿Existe?: " + buscar(raiz, 12);
    }
}