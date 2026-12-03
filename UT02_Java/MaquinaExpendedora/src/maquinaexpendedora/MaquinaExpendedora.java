/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package maquinaexpendedora;

import java.util.Scanner;

public class MaquinaExpendedora {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int PRECIO_AGUA = 80;
        int PRECIO_REFRESCO = 120;
        int PRECIO_CHOCOLATINA = 150;
        int PRECIO_PAPAS = 180;

        int existenciasAgua = 5;
        int existenciasRefresco = 5;
        int existenciasChocolatina = 3;
        int existenciasPapas = 4;

        int saldo = 0;
        int totalIntroducido = 0;
        int totalGastado = 0;
        int productosComprados = 0;

        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero("Selecciona una opción: ");

            switch (opcion) {

                case 1:
                    System.out.println("PRODUCTOS DISPONIBLES");

                    mostrarProducto(1, "Agua", PRECIO_AGUA, existenciasAgua);

                    mostrarProducto(2, "Refresco", PRECIO_REFRESCO,
                            existenciasRefresco);

                    mostrarProducto(3, "Chocolatina", PRECIO_CHOCOLATINA,
                            existenciasChocolatina);

                    mostrarProducto(4, "Papas fritas", PRECIO_PAPAS,
                            existenciasPapas);
                    break;

                case 2:
                    int moneda = leerEntero(
                            "Introduce una moneda (en céntimos): "
                    );

                    if (esMonedaValida(moneda)) {
                        saldo += moneda;
                        totalIntroducido += moneda;
                        mostrarSaldo(saldo);
                    } else {
                        System.out.println("Moneda no válida.");
                    }
                    break;

                case 3:
                    int codigo = leerEntero(
                            "Introduce el código del producto: "
                    );

                    int precio = 0;
                    int existencias = 0;

                    switch (codigo) {
                        case 1:
                            precio = PRECIO_AGUA;
                            existencias = existenciasAgua;
                            break;
                        case 2:
                            precio = PRECIO_REFRESCO;
                            existencias = existenciasRefresco;
                            break;
                        case 3:
                            precio = PRECIO_CHOCOLATINA;
                            existencias = existenciasChocolatina;
                            break;
                        case 4:
                            precio = PRECIO_PAPAS;
                            existencias = existenciasPapas;
                            break;
                    }

                    if (codigo < 1 || codigo > 4) {
                        System.out.println("Producto no válido.");
                        break;
                    }

                    if (validarCompra(saldo, precio, existencias)) {

                        saldo -= precio;
                        totalGastado += precio;
                        productosComprados++;

                        switch (codigo) {
                            case 1:
                                existenciasAgua--;
                                break;
                            case 2:
                                existenciasRefresco--;
                                break;
                            case 3:
                                existenciasChocolatina--;
                                break;
                            case 4:
                                existenciasPapas--;
                                break;
                        }

                        System.out.println("Compra realizada.");
                        mostrarSaldo(saldo);
                    }

                    break;

                case 4:
                    mostrarSaldo(saldo);
                    break;

                case 5:
                    mostrarResumen(
                            totalIntroducido,
                            productosComprados,
                            totalGastado,
                            saldo
                    );

                    saldo = 0;
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 5);

        teclado.close();
    }

    // Muestra el menú principal
    static void mostrarMenu() {
        System.out.println();
        System.out.println("===============================");
        System.out.println("     MÁQUINA EXPENDEDORA");
        System.out.println("===============================");
        System.out.println("1. Consultar productos");
        System.out.println("2. Introducir dinero");
        System.out.println("3. Comprar producto");
        System.out.println("4. Consultar saldo");
        System.out.println("5. Finalizar");
    }

    // Lee un número entero
    static int leerEntero(String mensaje) {
        Scanner teclado = new Scanner(System.in);
        int entero;

        do {
            System.out.print(mensaje);
            entero = teclado.nextInt();
            if (entero <=0)
                System.out.print("Error. Debe introducir un número entero\n");
        } while (entero <= 0);

        return entero;
    }

    // Comprueba si la moneda es válida
    static boolean esMonedaValida(int moneda) {
        if (moneda == 10
                || moneda == 20
                || moneda == 50
                || moneda == 100
                || moneda == 200)
            return true;
                else
            return false;
    }

    // Comprueba si existe saldo suficiente
    static boolean tieneSaldo(int saldo, int precio) {
        return saldo >= precio;
    }

    // Comprueba si se puede realizar una compra
    static boolean validarCompra(
            int saldo, int precio, int existencias) {

        if (existencias <= 0) {
            System.out.println("Producto agotado.");
            return false;
        }

        if (!tieneSaldo(saldo, precio)) {
            System.out.println("Saldo insuficiente.");
            return false;
        }

        return true;
    }

    // Muestra el saldo actual
    static void mostrarSaldo(int saldo) {
        mostrarDinero("Saldo disponible", saldo);
    }

    // Muestra una cantidad de dinero en euros
    static void mostrarDinero(String etiqueta, int cantidad) {
        System.out.print(etiqueta + ": ");
        System.out.println(cantidad / 100.0);
    }


    // Muestra la información de un producto
    static void mostrarProducto(
            int codigo, String nombre,
            int precio, int existencias) {

        System.out.print(
                "\n Código: " + codigo + " - Nombre: " + nombre + " - Precio: " + precio / 100.0 + " euros - Unidades: ");

        if (existencias == 0) {
            System.out.print("AGOTADO");
        } else {
            System.out.print(existencias + " unidades");
        }
    }

    // Muestra el resumen de la sesión
    static void mostrarResumen(
            int introducido, int comprados,
            int gastado, int devuelto) {

        System.out.println();
        System.out.println("===============================");
        System.out.println("       RESUMEN DE COMPRA");
        System.out.println("===============================");

        mostrarDinero("Dinero introducido", introducido);
        System.out.println("Productos comprados: " + comprados);
        mostrarDinero("Importe gastado", gastado);
        mostrarDinero("Dinero devuelto", devuelto);

        System.out.println("¡Gracias por utilizar la máquina!");
    }
}
