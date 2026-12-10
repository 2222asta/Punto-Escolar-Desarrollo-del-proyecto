/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PuntoEscolar;

/**
 *
 * @author PC
 */
import java.util.Arrays;

public class OrdenarNombres {

    public static String ejecutar() {

        String[] utiles = {
            "Cuaderno", "Lapiz", "Borrador", "Regla"
        };

        Arrays.sort(utiles);

        return "Utiles ordenados:\n"
                + Arrays.toString(utiles);
    }
}