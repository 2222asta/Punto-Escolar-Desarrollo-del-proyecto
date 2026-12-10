/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PuntoEscolar;

/**
 *
 * @author PC
 */
public class BuscarUtil {

    public static String ejecutar() {

        String[] utiles = {
            "Cuaderno", "Lapiz", "Borrador", "Regla"
        };

        String buscado = "Lapiz";
        boolean encontrado = false;

        for (String util : utiles) {

            if (util.equalsIgnoreCase(buscado)) {
                encontrado = true;
                break;
            }
        }

        return encontrado
                ? "El producto " + buscado + " fue encontrado."
                : "Producto no encontrado.";
    }
}