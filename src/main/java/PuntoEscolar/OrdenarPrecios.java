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

public class OrdenarPrecios {

    public static String ejecutar() {

        int[] precios = {35, 8, 180, 12, 15};

        Arrays.sort(precios);

        return "Precios ordenados:\n"
                + Arrays.toString(precios);
    }
}
