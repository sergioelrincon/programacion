package actividad23;

/**
 * Tarea 1. La cabecera de una aplicación.
 * Ejemplo de un método sin parámetros y sin valor de retorno.
 */
public class tarea1 {

    public static void main(String[] args) {
        MostrarCabecera();
        System.out.println("Primera operación");

        // Reutilizamos el mismo método sin repetir el código de la cabecera.
        MostrarCabecera();
        System.out.println("Segunda operación");
    }

    /**
     * Muestra un separador, el nombre de la aplicación y otro separador.
     */
    public static void MostrarCabecera() {
        // void indica que no devuelve ningún valor y () que no recibe parámetros.
        System.out.println("==============================");
        System.out.println("       MI APLICACIÓN");
        System.out.println("==============================");
    }
}
