package actividad23;

/** Tarea 6. Dibujar una línea. */
public class tarea6 {

    public static void main(String[] args) {
        DibujarLinea(5);
        DibujarLinea(10);
        DibujarLinea(15);
    }

    public static void DibujarLinea(int longitud) {
        for (int posicion = 1; posicion <= longitud; posicion++) {
            // print escribe sin cambiar de línea.
            System.out.print("*");
        }
        System.out.println();
    }
}
