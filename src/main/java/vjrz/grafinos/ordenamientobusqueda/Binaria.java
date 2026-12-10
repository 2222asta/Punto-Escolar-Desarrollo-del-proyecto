package vjrz.grafinos.ordenamientobusqueda;

public class Binaria {

    public static void main(String[] args) {

        int[] numeros = {2, 4, 6, 8, 10, 12, 14};

        int buscar = 10;
        int inicio = 0;
        int fin = numeros.length - 1;
        int posicion = -1;

        while (inicio <= fin) {

            int medio = (inicio + fin) / 2;

            if (numeros[medio] == buscar) {
                posicion = medio;
                break;
            } else if (numeros[medio] < buscar) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }

        if (posicion != -1) {
            System.out.println("Numero encontrado: " + buscar);
            System.out.println("Posicion: " + posicion);
        } else {
            System.out.println("Numero no encontrado");
        }
    }
}
