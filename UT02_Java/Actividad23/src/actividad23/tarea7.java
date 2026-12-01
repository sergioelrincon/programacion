package actividad23;

import java.util.Scanner;

/** Tarea 7. La tabla de multiplicar. */
public class tarea7 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Introduce un número entero: ");
        int numero = teclado.nextInt();
        MostrarTabla(numero);
        // La expresión se calcula antes de pasar su valor al método.
        MostrarTabla(numero + 1);
    }

    public static void MostrarTabla(int numero) {
        System.out.println("\nTabla del " + numero + ":");
        for (int multiplicador = 1; multiplicador <= 10; multiplicador++) {
            System.out.println(numero + " x " + multiplicador + " = "
                    + (numero * multiplicador));
        }
    }
}
