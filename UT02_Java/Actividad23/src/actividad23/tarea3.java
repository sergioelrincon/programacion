package actividad23;

import java.util.Scanner;

/** Tarea 3. Un pequeño menú. */
public class tarea3 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcion;
        // El menú se muestra al menos una vez y se repite hasta elegir 0.
        do {
            MostrarMenu();
            System.out.print("Elige una opción: ");
            opcion = teclado.nextInt();
            switch (opcion) {
                case 1:
                    System.out.println("¡Hola!");
                    break;
                case 2:
                    System.out.println("¡Hasta pronto!");
                    break;
                case 0:
                    System.out.println("Fin del programa.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    public static void MostrarMenu() {
        // Este método solo muestra el menú; main lee y procesa la opción.
        System.out.println("1. Saludar");
        System.out.println("2. Mostrar una despedida");
        System.out.println("0. Salir");
    }
}
