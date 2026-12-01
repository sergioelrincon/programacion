package actividad23;

import java.util.Scanner;

/** Tarea 12. Obtener una nota válida. */
public class tarea12 {

    private static final Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        double primera = LeerNota();
        double segunda = LeerNota();
        // double permite conservar los decimales de la media.
        double media = (primera + segunda) / 2.0;
        System.out.println("Media: " + media);
        if (media >= 5) {
            System.out.println("La media alcanza el 5.");
        } else {
            System.out.println("La media no alcanza el 5.");
        }
    }

    public static double LeerNota() {
        double nota;
        do {
            System.out.print("Introduce una nota entre 0 y 10: ");
            nota = teclado.nextDouble();
            if (nota < 0 || nota > 10) {
                System.out.println("Nota fuera del intervalo.");
            }
        } while (nota < 0 || nota > 10);
        return nota;
    }
}
