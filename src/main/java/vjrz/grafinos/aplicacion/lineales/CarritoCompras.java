package vjrz.grafinos.aplicacion.lineales;

import java.util.Stack;

public class CarritoCompras {
    public static String ejecutar() {
        Stack<String> carrito = new Stack<>();
        
        carrito.push("Cuaderno");
        carrito.push("Pluma");
        carrito.push("Mochila");
        
        String eliminado = carrito.pop();
        
        return "Carrito: " + carrito + "\nProducto retirado: " + eliminado;
    }
}