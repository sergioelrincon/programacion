/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package adivinanumero;

import java.util.Scanner;

public class AdivinaNumero {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int partidasJugadas = 0;
        int partidasGanadas = 0;
        int puntuacionAcumulada = 0;
        int mejorPuntuacion = 0;

        int opcion;

        do {
            mostrarMenu();

            opcion = leerEntero("Selecciona una opción: ");

            switch (opcion) {

                case 1:

                    int puntuacion = jugarPartida();

                    partidasJugadas++;

                    if (puntuacion > 0) {
                        partidasGanadas++;
                    }

                    puntuacionAcumulada = puntuacionAcumulada + puntuacion;

                    if (puntuacion > mejorPuntuacion) {
                        mejorPuntuacion = puntuacion;
                    }

                    break;

                case 2:

                    mostrarEstadisticas(partidasJugadas, partidasGanadas, puntuacionAcumulada, mejorPuntuacion);

                    System.out.println("¡Gracias por jugar!");

                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 2);

        teclado.close();
    }

    // Muestra las opciones del menú principal.
    public static void mostrarMenu() {

        System.out.println();
        System.out.println("===============================");
        System.out.println("       ADIVINA EL NÚMERO");
        System.out.println("===============================");
        System.out.println("1. Jugar una partida");
        System.out.println("2. Finalizar");
        System.out.println();
    }

    // Solicita un número entero al usuario.
    public static int leerEntero(String mensaje) {
        Scanner teclado = new Scanner(System.in);
        int entero = 0;
        
        System.out.print(mensaje);
        entero = teclado.nextInt();

        return teclado.nextInt();
    }

    // Genera un número aleatorio entre 1 y 100.
    public static int generarNumeroSecreto() {
        int numeroSecreto = 0;
        
        numeroSecreto = (int) (Math.random() * 100) + 1;

        return numeroSecreto;
    }

    // Comprueba si el número pertenece al intervalo permitido.
    public static boolean esNumeroValido(int numero) {

        if (numero >= 1 && numero <= 100)
            return true;
        else
            return false;
    }

    // Proporciona una pista al jugador.
    public static void mostrarPista(int numero, int secreto) {

        if (numero < secreto) {
            System.out.println("El número secreto es mayor.");
        } else if (numero > secreto) {
            System.out.println("El número secreto es menor.");
        }
    }

    // Calcula la puntuación obtenida en una partida.
    public static int calcularPuntuacion(int intentos, boolean acertado) {
        if (acertado) {
            return 100 - (intentos - 1) * 10;
        } else {
            return 0;
        }
    }

    // Gestiona una partida completa y devuelve su puntuación.
    public static int jugarPartida() {

        int MAX_INTENTOS = 7;

        int numeroSecreto = generarNumeroSecreto();
        int intentos = 0;
        int numero;
        boolean acertado = false;

        System.out.println();
        System.out.println("===============================");
        System.out.println("         NUEVA PARTIDA");
        System.out.println("===============================");
        System.out.println();
        System.out.println("He pensado un número entre 1 y 100.");
        System.out.println("Dispones de 7 intentos para adivinarlo.");

        while (intentos < MAX_INTENTOS && acertado == false) {

            System.out.println();

            numero = leerEntero("Intento " + (intentos + 1) + " de " + MAX_INTENTOS + ": ");

            if (esNumeroValido(numero)) {

                intentos++;

                if (numero == numeroSecreto) {
                    acertado = true;
                } else {
                    mostrarPista(numero, numeroSecreto);
                }

            } else {

                System.out.println("Número no válido. Introduce un número entre 1 y 100.");
            }
        }

        System.out.println();

        if (acertado) {
            System.out.println("¡Enhorabuena! Has acertado el número.");
        } else {
            System.out.println("¡Has agotado todos los intentos!");
            System.out.println("El número secreto era: " + numeroSecreto);
        }

        int puntuacion = calcularPuntuacion(intentos, acertado);

        System.out.println();
        System.out.println("Intentos utilizados: " + intentos);
        System.out.println("Puntuación obtenida: " + puntuacion + " puntos");

        return puntuacion;
    }

    // Muestra las estadísticas acumuladas durante la sesión.
    public static void mostrarEstadisticas(int jugadas, int ganadas, int acumulada, int mejorPuntuacion) {

        int perdidas = jugadas - ganadas;

        System.out.println();
        System.out.println("===============================");
        System.out.println("        RESUMEN FINAL");
        System.out.println("===============================");
        System.out.println();
        System.out.println("Partidas jugadas: " + jugadas);
        System.out.println("Partidas ganadas: " + ganadas);
        System.out.println("Partidas perdidas: " + perdidas);
        System.out.println("Puntuación acumulada: " + acumulada + " puntos");
        System.out.println("Mejor puntuación: " + mejorPuntuacion + " puntos");
        System.out.println();
    }
}
