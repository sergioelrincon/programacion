package actividad23;

import java.util.Scanner;

/** Tarea 19. Una compra de varias unidades. */
public class tarea19 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Precio por unidad: ");
        double precio = teclado.nextDouble();
        System.out.print("Unidades: ");
        int unidades = teclado.nextInt();
        double subtotal = CalcularSubtotal(precio, unidades);
        double total = subtotal;
        if (unidades >= 10) {
            total = AplicarDescuento(subtotal, 15);
        }
        MostrarResumen(subtotal, total);
    }

    public static double CalcularSubtotal(double precio, int unidades) {
        return precio * unidades;
    }

    public static double AplicarDescuento(double importe, double porcentaje) {
        // Devuelve el importe final después de restar el descuento.
        return importe - importe * porcentaje / 100.0;
    }

    public static void MostrarResumen(double subtotal, double total) {
        System.out.printf("Subtotal: %.2f%n", subtotal);
        System.out.printf("Total: %.2f%n", total);
        System.out.printf("Ahorro: %.2f%n", subtotal - total);
    }
}
