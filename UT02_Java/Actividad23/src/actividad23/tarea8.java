package actividad23;

/** Tarea 8. Dibujar un rectángulo. */
public class tarea8 {

    public static void main(String[] args) {
        DibujarRectangulo(4, 3);
        System.out.println();
        DibujarRectangulo(7, 2);
    }

    public static void DibujarRectangulo(int ancho, int alto) {
        // Por cada fila, el bucle interior escribe todas sus columnas.
        for (int fila = 1; fila <= alto; fila++) {
            for (int columna = 1; columna <= ancho; columna++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
