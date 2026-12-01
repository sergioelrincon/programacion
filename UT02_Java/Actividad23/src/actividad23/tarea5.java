package actividad23;

import java.util.Scanner;

/** Tarea 5. Un saludo personalizado. */
public class tarea5 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Introduce el primer nombre: ");
        String primerNombre = teclado.nextLine();
        System.out.print("Introduce el segundo nombre: ");
        String segundoNombre = teclado.nextLine();
        Saludar(primerNombre);
        Saludar(segundoNombre);
    }

    public static void Saludar(String nombre) {
        // El parámetro recibe un nombre diferente en cada llamada.
        System.out.println("¡Hola, " + nombre + "! Bienvenido/a al programa.");
    }
}
