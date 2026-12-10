package vjrz.grafinos.aplicacion.arboles;

public class CategoriasProductos {

    static class Nodo {
        String nombre;
        Nodo izquierda, derecha;

        Nodo(String nombre) {
            this.nombre = nombre;
        }
    }
    public static String ejecutar() {
        Nodo raiz = new Nodo("Papeleria");
        
        raiz.izquierda = new Nodo("Escritura");
        raiz.derecha = new Nodo("Accesorios");
        
        raiz.izquierda.izquierda = new Nodo("Lapices");
        raiz.izquierda.derecha = new Nodo("Plumas");
        
        return "Categoria: " + raiz.nombre
            + "\nSubcategorias: " + raiz.izquierda.nombre
            + ", " + raiz.derecha.nombre;
        
        
    }

}