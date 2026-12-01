package actividad23;

import java.util.Scanner;

/** Tarea 4. Comprobar un número. */
public class tarea4 {

    // Las tres llamadas utilizan el mismo lector de teclado.
    private static final Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        PreguntarParidad();
        PreguntarParidad();
        PreguntarParidad();
    }

    public static void PreguntarParidad() {
        System.out.print("Introduce un número entero: ");
        int numero = teclado.nextInt();
        // % obtiene el resto: si al dividir entre 2 es cero, el número es par.
        if (numero % 2 == 0) {
            System.out.println("El número es par.");
        } else {
            System.out.println("El número es impar.");
        }
    }
}
