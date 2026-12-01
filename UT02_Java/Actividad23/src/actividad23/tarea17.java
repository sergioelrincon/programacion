package actividad23;

import java.util.Scanner;

/** Tarea 17. Leer un número dentro de cualquier intervalo. */
public class tarea17 {

    private static final Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Nota");
        double nota = LeerEnRango(0, 10);
        System.out.println("Temperatura");
        double temperatura = LeerEnRango(-20, 50);
        System.out.println("Porcentaje");
        double porcentaje = LeerEnRango(0, 100);
        System.out.println("Nota aceptada: " + nota);
        System.out.println("Temperatura aceptada: " + temperatura);
        System.out.println("Porcentaje aceptado: " + porcentaje);
    }

    public static double LeerEnRango(double minimo, double maximo) {
        double numero;
        do {
            System.out.print("Introduce un número entre " + minimo + " y " + maximo + ": ");
            numero = teclado.nextDouble();
            // Los extremos son válidos: solo se rechazan los valores exteriores.
            if (numero < minimo || numero > maximo) {
                System.out.println("Número fuera del intervalo.");
            }
        } while (numero < minimo || numero > maximo);
        return numero;
    }
}
