package vjrz.grafinos.estructuraslineales;

import java.util.LinkedList;

public class ListaEnlazada {

    public static void main(String[] args) {

        LinkedList<String> lista = new LinkedList<>();

        lista.add("Manzana");
        lista.add("Pera");
        lista.add("Uva");

        System.out.println("Lista enlazada:");
        
        for (String fruta : lista) {
            System.out.println(fruta);
        }

        lista.remove("Pera");

        System.out.println("Despues de eliminar Pera:");
        System.out.println(lista);
    }
}
