package actividad23;

import java.util.Scanner;

/** Tarea 15. Comprobar si un número es par. */
public class tarea15 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int pares = 0;
        for (int posicion = 1; posicion <= 5; posicion++) {
            System.out.print("Introduce el entero " + posicion + ": ");
            int numero = teclado.nextInt();
            if (EsPar(numero)) {
                pares++;
            }
        }
        System.out.println("Cantidad de números pares: " + pares);
    }

    public static boolean EsPar(int numero) {
        // También funciona para cero y para enteros negativos.
        return numero % 2 == 0;
    }
}
