package actividad23;

import java.util.Scanner;

/** Tarea 9. Pedir un entero positivo. */
public class tarea9 {

    private static final Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        int primero = LeerEnteroPositivo();
        int segundo = LeerEnteroPositivo();
        System.out.println("Suma: " + ((long) primero + segundo));
    }

    public static int LeerEnteroPositivo() {
        int numero;
        do {
            System.out.print("Introduce un entero positivo: ");
            numero = teclado.nextInt();
            if (numero <= 0) {
                System.out.println("El número debe ser mayor que cero.");
            }
        } while (numero <= 0);
        // Solo devolvemos el dato cuando cumple la condición.
        return numero;
    }
}
