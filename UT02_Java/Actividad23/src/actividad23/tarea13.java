package actividad23;

import java.util.Scanner;

/** Tarea 13. Calcular un precio con descuento. */
public class tarea13 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        for (int producto = 1; producto <= 2; producto++) {
            System.out.println("Producto " + producto);
            System.out.print("Precio: ");
            double precio = teclado.nextDouble();
            System.out.print("Porcentaje de descuento: ");
            double porcentaje = teclado.nextDouble();
            double total = AplicarDescuento(precio, porcentaje);
            System.out.printf("Precio con descuento: %.2f%n", total);
        }
    }

    public static double AplicarDescuento(double precio, double porcentaje) {
        // La función calcula y devuelve el resultado; main lo muestra.
        return precio - precio * porcentaje / 100.0;
    }
}
