package vjrz.grafinos.estructuraslineales;

import java.util.LinkedList;
import java.util.Queue;

public class Cola {

    public static void main(String[] args) {

        Queue<String> cola = new LinkedList<>();

        cola.offer("Cliente 1");
        cola.offer("Cliente 2");
        cola.offer("Cliente 3");

        System.out.println("Elementos de la cola:");
        System.out.println(cola);

        System.out.println("Primer elemento: " + cola.peek());

        cola.poll();

        System.out.println("Despues de atender al primer cliente:");
        System.out.println(cola);
    }
}
