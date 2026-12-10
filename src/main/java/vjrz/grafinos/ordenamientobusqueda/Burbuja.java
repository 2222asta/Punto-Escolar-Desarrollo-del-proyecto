package vjrz.grafinos.ordenamientobusqueda;

import java.util.Arrays;

public class Burbuja {

    public static void main(String[] args) {

        int[] numeros = {8, 3, 5, 1, 9, 2};

        System.out.println("Antes de ordenar:");
        System.out.println(Arrays.toString(numeros));

        for (int i = 0; i < numeros.length - 1; i++) {
            for (int j = 0; j < numeros.length - 1 - i; j++) {

                if (numeros[j] > numeros[j + 1]) {
                    int temporal = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = temporal;
                }
            }
        }

        System.out.println("Despues de ordenar:");
        System.out.println(Arrays.toString(numeros));
    }
}
