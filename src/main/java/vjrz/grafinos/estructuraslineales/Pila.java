package vjrz.grafinos.estructuraslineales;

import java.util.Stack;

public class Pila {

    public static void main(String[] args) {

        Stack<String> pila = new Stack<>();

        pila.push("Primero");
        pila.push("Segundo");
        pila.push("Tercero");

        System.out.println("Elementos de la pila:");
        System.out.println(pila);

        System.out.println("Elemento superior: " + pila.peek());

        pila.pop();

        System.out.println("Despues de eliminar el elemento superior:");
        System.out.println(pila);
    }
}
