package actividad23;

import java.util.Scanner;

/** Tarea 11. Confirmar una operación. */
public class tarea11 {

    private static final Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        boolean continuar = Confirmar();
        if (continuar) {
            System.out.println("Continuamos con la operación.");
        } else {
            System.out.println("Operación cancelada.");
        }
    }

    public static boolean Confirmar() {
        int respuesta;
        do {
            System.out.print("¿Quieres continuar? 1 = Sí, 0 = No: ");
            respuesta = teclado.nextInt();
        } while (respuesta != 0 && respuesta != 1);
        // La comparación ya produce el valor lógico que debemos devolver.
        return respuesta == 1;
    }
}
