package vjrz.grafinos.aplicacion.arboles;

public class RecorridoProductos {

    static class Nodo {
        String producto;
        Nodo izquierda, derecha;

        Nodo(String producto) {
            this.producto = producto;
        }
    }
    static void inorden(Nodo nodo, StringBuilder resultado) {
        if (nodo != null) {
            inorden(nodo.izquierda, resultado);
            resultado.append(nodo.producto).append("\n");
            inorden(nodo.derecha, resultado);
        }
    }
    
    public static String ejecutar() {
        Nodo raiz = new Nodo("Cuaderno");

        raiz.izquierda = new Nodo("Borrador");
        raiz.derecha = new Nodo("Pluma");
        
        StringBuilder resultado = new StringBuilder();

        inorden(raiz, resultado);

        return "Productos:\n" + resultado;
    }

}