package vjrz.grafinos.ordenamientobusqueda;

import java.util.Arrays;

public class Seleccion {

    public static void main(String[] args) {

        int[] numeros = {7, 4, 9, 2, 5, 1};

        System.out.println("Antes de ordenar:");
        System.out.println(Arrays.toString(numeros));

        for (int i = 0; i < numeros.length - 1; i++) {

            int menor = i;

            for (int j = i + 1; j < numeros.length; j++) {
                if (numeros[j] < numeros[menor]) {
                    menor = j;
                }
            }

            int temporal = numeros[i];
            numeros[i] = numeros[menor];
            numeros[menor] = temporal;
        }

        System.out.println("Despues de ordenar:");
        System.out.println(Arrays.toString(numeros));
    }
}
