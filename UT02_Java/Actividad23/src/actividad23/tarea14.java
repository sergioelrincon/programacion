package actividad23;

import java.util.Scanner;

/** Tarea 14. Encontrar el mayor. */
public class tarea14 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Primer número: ");
        double primero = teclado.nextDouble();
        System.out.print("Segundo número: ");
        double segundo = teclado.nextDouble();
        System.out.print("Tercer número: ");
        double tercero = teclado.nextDouble();
        // Comparamos primero dos números y después su mayor con el tercero.
        double mayor = MayorDeDos(primero, segundo);
        mayor = MayorDeDos(mayor, tercero);
        System.out.println("El mayor es: " + mayor);
    }

    public static double MayorDeDos(double a, double b) {
        if (a >= b) {
            return a;
        } else {
            return b;
        }
    }
}
