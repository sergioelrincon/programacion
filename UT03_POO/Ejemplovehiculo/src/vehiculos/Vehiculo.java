/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiculos;

/**
 *
 * @author Alumno
 */
public class Vehiculo {

    String marca;
    String color;
    int velocidad;


    public void frenar() {
        velocidad = 0;
    }

    public int obtenerVelocidad() {
        return velocidad;
    }

    public void acelerar(int incremento) {
        if (incremento > 0) {
            velocidad += incremento;
        }
    }

    public void reducirVelocidad(int decremento) {
        if (decremento > 0) {
            velocidad -= decremento;
            if (velocidad < 0) {
                velocidad = 0;
            }
        }
    }

}
