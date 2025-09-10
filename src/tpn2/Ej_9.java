/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tpn2;

import java.util.Scanner;

/**
 *
 * @author mts23
 */
public class Ej_9 {
    public static double calcularCostoEnvio(double peso, String zona){
        double costoEnvio;
        //String nac = "nacional", inter = "internacional";
        switch (zona.toLowerCase()){
            case "nacional":
                costoEnvio = peso * 5;
            break;
            case "internacional":
                costoEnvio = peso * 10;
            break;
            default:
                costoEnvio = 0;
        }
       return costoEnvio;
    };
    public static double calcularTotalCompra (double precioProducto, double costoEnvio){
      double totalCompra = precioProducto + costoEnvio;
      return totalCompra;
    };
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Ingrese el peso del paquete: ");
        double peso = Double.parseDouble(input.nextLine());
        System.out.println("Ingrese la zona de envio: ");
        String zona = input.nextLine();
        System.out.println("Ingrese el precio del producto: ");
        double precio = Double.parseDouble(input.nextLine());
        double envio = calcularCostoEnvio(peso, zona);
        double total = calcularTotalCompra(precio, envio);
        System.out.println("El costo del envio es: " + 10);
        System.out.println("El total a pagar es: " + total);
    }
}
