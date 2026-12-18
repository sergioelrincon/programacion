/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juego;

/**
 *
 * @author Pacoso
 */
public class Marcador {

    String jugador;
    int puntos;

    public void sumarPuntos(int cantidad) {
        if (cantidad > 0) {
            puntos += cantidad;
        }
    }

    public void restarPuntos(int cantidad) {
        if (cantidad > 0) {
            puntos -= cantidad;
        }
        if (cantidad > puntos) {
            puntos = 0;
        }
    }

    public void reiniciar() {
        puntos = 0;
    }

    public int obtenerPuntos() {
        return puntos;
    }

    public boolean haAlcanzadoObjetivo(int objetivo) {
        if (puntos >= objetivo)
            return true;
        else
            return false;
        
       // return puntos >= objetivo; // Esta instrucción es equivalente a las anteriores
    }
}
