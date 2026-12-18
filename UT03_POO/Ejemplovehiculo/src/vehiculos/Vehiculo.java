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

    // Constructor sin parámetros
    public Vehiculo() {
        marca = "Sin definir";
        color = "Sin definir";
        velocidad = 0;
    }
    
    // Constructor con parámetros
    public Vehiculo(String nombreMarca, String nombreColor) {
        marca = nombreMarca;
        color = nombreColor;
        velocidad = 0;
    }    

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
