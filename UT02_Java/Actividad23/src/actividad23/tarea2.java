package actividad23;

/** Tarea 2. Una cuenta atrás. */
public class tarea2 {

    public static void main(String[] args) {
        System.out.println("Primera prueba");
        CuentaAtras();
        System.out.println("\nSegunda prueba");
        CuentaAtras();
    }

    public static void CuentaAtras() {
        // El contador disminuye en cada vuelta hasta llegar a 1.
        for (int numero = 5; numero >= 1; numero--) {
            System.out.println(numero);
        }
        System.out.println("¡Adelante!");
    }
}
