package actividad23;

import java.util.Scanner;

/** Tarea 16. Sumar desde 1 hasta un número. */
public class tarea16 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numero;
        do {
            System.out.print("Introduce un entero positivo: ");
            numero = teclado.nextInt();
        } while (numero <= 0);
        System.out.println("Suma desde 1 hasta " + numero + ": " + SumarHasta(numero));
    }

    public static long SumarHasta(int n) {
        // long permite acumular sumas que podrían superar la capacidad de int.
        long suma = 0;
        for (long numero = 1; numero <= n; numero++) {
            suma += numero;
        }
        return suma;
    }
}
