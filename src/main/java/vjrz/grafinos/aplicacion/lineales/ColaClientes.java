package vjrz.grafinos.aplicacion.lineales;

import java.util.LinkedList;
import java.util.Queue;

public class ColaClientes {
    public static String ejecutar() {
        Queue<String> clientes = new LinkedList<>();
        
        clientes.offer("Ana");
        clientes.offer("Luis");
        clientes.offer("Carlos");
        
        String atendido = clientes.poll();
        
        return "Clientes pendientes: " + clientes + "\nCliente atendido: " + atendido;
    }
}