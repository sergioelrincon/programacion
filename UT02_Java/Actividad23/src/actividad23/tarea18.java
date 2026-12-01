package actividad23;

import java.util.Scanner;

/** Tarea 18. Contar divisores y detectar números primos. */
public class tarea18 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numero;
        do {
            System.out.print("Introduce un entero positivo: ");
            numero = teclado.nextInt();
        } while (numero <= 0);
        if (EsPrimo(numero)) {
            System.out.println(numero + " es primo.");
        } else {
            System.out.println(numero + " no es primo.");
        }
    }

    public static int ContarDivisores(int numero) {
        int cantidad = 0;
        for (long divisor = 1; divisor <= numero; divisor++) {
            // Un resto cero significa que la división es exacta.
            if (numero % divisor == 0) {
                cantidad++;
            }
        }
        return cantidad;
    }

    public static boolean EsPrimo(int numero) {
        // El 1 solo tiene un divisor, por lo que esta condición lo descarta.
        return ContarDivisores(numero) == 2;
    }
}
