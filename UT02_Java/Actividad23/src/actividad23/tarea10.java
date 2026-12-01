package actividad23;

import java.util.Scanner;

/** Tarea 10. Leer una opción válida. */
public class tarea10 {

    private static final Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("1. Mostrar un saludo en inglés");
        System.out.println("2. Mostrar un saludo en alemán");
        System.out.println("0. Salir");
        int opcion = LeerOpcion();
        switch (opcion) {
            case 1:
                System.out.println("Good Morning!");
                break;
            case 2:
                System.out.println("Guten Morgen!");
                break;
            case 0:
                System.out.println("Fin del programa.");
                break;
        }
    }

    public static int LeerOpcion() {
        int opcion;
        do {
            System.out.print("> ");
            opcion = teclado.nextInt();
            // || significa que basta con que una condición sea verdadera.
            if (opcion < 0 || opcion > 2) {
                System.out.println("Introduce 0, 1 o 2.");
            }
        } while (opcion < 0 || opcion > 2);
        return opcion;
    }
}
