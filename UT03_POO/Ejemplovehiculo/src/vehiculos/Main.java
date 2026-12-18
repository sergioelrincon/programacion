/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiculos;

/**
 *
 * @author Alumno
 */
public class Main {
    
    public static void main(String[] args){
        Vehiculo coche1 = new Vehiculo();
        coche1.marca = "Toyota";
        coche1.color = "Rojo";
        coche1.velocidad = 20;
        
        Vehiculo coche2 = new Vehiculo();
        coche2.marca = "Seat";
        coche2.color = "Azul";
        coche2.velocidad = 30;
        
        Vehiculo coche3 = new Vehiculo();
        coche3.marca = "Renault";
        coche3.color = "Blanco";
        coche3.velocidad = 40;
        
        Vehiculo coche4 = new Vehiculo();
        
        Vehiculo coche5 = new Vehiculo("BMW", "Negro"); 
        
        System.out.println("ESTADO INICIAL DE LOS VEHICULOS");
        System.out.println(" ");
        System.out.println("Vehiculo 1");
        System.out.println("Marca: " + coche1.marca);
        System.out.println("Color: " + coche1.color);
        System.out.println("Velocidad: " + coche1.velocidad);
        System.out.println(" ");
        System.out.println("Vehiculo 2");
        System.out.println("Marca: " + coche2.marca);
        System.out.println("Color: " + coche2.color);
        System.out.println("Velocidad: " + coche2.velocidad + "\n");
        System.out.println("Vehiculo 3");
        System.out.println("Marca: " + coche3.marca);
        System.out.println("Color: " + coche3.color);
        System.out.println("Velocidad: " + coche3.velocidad);
        System.out.println(" ");
        
        //coche2.velocidad = coche2.velocidad + 25;
        coche2.acelerar(25);
        
        System.out.println(" ");
        System.out.println("VELOCIDADES DESPUES DE LA MODIFICACION");
        System.out.println(" ");
         System.out.println(coche1.marca + ": "
                + coche1.velocidad + " km/h");
        System.out.println(coche2.marca + ": "
                + coche2.velocidad + " km/h");
         System.out.println(coche3.marca + ": "
                + coche3.velocidad + " km/h");

    }
    
}
