package actividad23;

import java.util.Scanner;

/** Tarea 20. Una calculadora organizada en funciones. */
public class tarea20 {

    private static final Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            MostrarMenu();
            opcion = LeerOpcion();
            // main coordina la lectura de datos, los cálculos y los resultados.
            switch (opcion) {
                case 1:
                    System.out.print("Primer número: ");
                    double primero = teclado.nextDouble();
                    System.out.print("Segundo número: ");
                    double segundo = teclado.nextDouble();
                    System.out.println("El mayor es: " + MayorDeDos(primero, segundo));
                    break;
                case 2:
                    System.out.print("Introduce un entero: ");
                    int numero = teclado.nextInt();
                    if (EsPar(numero)) {
                        System.out.println("El número es par.");
                    } else {
                        System.out.println("El número es impar.");
                    }
                    break;
                case 3:
                    int limite;
                    do {
                        System.out.print("Introduce un entero positivo: ");
                        limite = teclado.nextInt();
                    } while (limite <= 0);
                    System.out.println("Suma desde 1 hasta " + limite + ": " + SumarHasta(limite));
                    break;
                case 0:
                    System.out.println("Fin del programa.");
                    break;
            }
        } while (opcion != 0);
    }

    public static void MostrarMenu() {
        System.out.println("1. Calcular el mayor de dos números");
        System.out.println("2. Comprobar si un número es par");
        System.out.println("3. Sumar desde 1 hasta un número");
        System.out.println("0. Salir");
    }

    public static int LeerOpcion() {
        int opcion;
        do {
            System.out.print("Elige una opción entre 0 y 3: ");
            opcion = teclado.nextInt();
        } while (opcion < 0 || opcion > 3);
        return opcion;
    }

    // Reutilizamos los cálculos de las tareas anteriores en esta solución.
    public static double MayorDeDos(double a, double b) {
        if (a >= b) {
            return a;
        } else {
            return b;
        }
    }

    public static boolean EsPar(int numero) {
        return numero % 2 == 0;
    }

    public static long SumarHasta(int n) {
        long suma = 0;
        for (long numero = 1; numero <= n; numero++) {
            suma += numero;
        }
        return suma;
    }
}
