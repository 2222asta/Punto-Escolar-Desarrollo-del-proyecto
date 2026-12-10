package vjrz.grafinos.aplicacion.lineales;

import java.util.LinkedList;

public class ListaUtiles {
    public static String ejecutar() {
        LinkedList<String> utiles = new LinkedList<>();
        
        utiles.add("Cuaderno");
        utiles.add("Lapiz");
        utiles.add("Borrador");
        utiles.add("Regla");
        
        utiles.remove("Borrador");
        
        return "Lista de utiles:\n" + utiles;
    }
}