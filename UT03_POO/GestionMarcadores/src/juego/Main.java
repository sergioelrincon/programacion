/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juego;

/**
 *
 * @author Pacoso
 */
public class Main {

    public static void main(String[] args) {
        Marcador marcador1 = new Marcador();
        marcador1.jugador = "Ana";
        marcador1.puntos = 0;   // No es imprescindible porque por defecto un "int" tiene un 0.

        Marcador marcador2 = new Marcador();
        marcador2.jugador = "Carlos";

        marcador1.sumarPuntos(50);
        marcador2.sumarPuntos(30);
        marcador1.restarPuntos(15);
        marcador2.sumarPuntos(20);

        System.out.println(marcador1.jugador + ": " + marcador1.obtenerPuntos() + " puntos");
        System.out.println(marcador2.jugador + ": " + marcador2.obtenerPuntos() + " puntos");

        int objetivo = 40;
        System.out.println("\nObjetivo: " + objetivo + " puntos");

        if (marcador1.haAlcanzadoObjetivo(objetivo) == true) {
            System.out.println(marcador1.jugador + " ha alcanzado el objetivo.");
        } else {
            System.out.println(marcador1.jugador + " no ha alcanzado el objetivo.");
        }

        if (marcador2.haAlcanzadoObjetivo(objetivo)) {
            System.out.println(marcador2.jugador + " ha alcanzado el objetivo.");
        } else {
            System.out.println(marcador2.jugador + " no ha alcanzado el objetivo.");
        }
        
        marcador1.sumarPuntos(-10);
        marcador1.sumarPuntos(0);
        marcador2.restarPuntos(-5);
        marcador2.restarPuntos(0);
        marcador1.restarPuntos(100);

        marcador1.sumarPuntos(25);
        marcador2.reiniciar();

        System.out.println(" ");
        System.out.println("Puntuaciones finales:");
        System.out.println(" ");
        System.out.println(marcador1.jugador + " :" + marcador1.obtenerPuntos() + " puntos");
        System.out.println(marcador2.jugador + " :" + marcador2.obtenerPuntos() + " puntos");        
    }
}
