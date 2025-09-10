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
public class Ej_8 {
    public static double calcularPrecioFinal(double precioBase, double impuesto, double descuento){
        double precioFinal = precioBase + (precioBase * impuesto / 100) - (precioBase * descuento / 100);
        System.out.println(precioFinal);
       return precioFinal;
    };
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Ingrese el precio base del producto: ");
        int precioBase = Integer.parseInt(input.nextLine());
        System.out.println("Ingrese el porcentaje del impuesto: ");
        int impuesto = Integer.parseInt(input.nextLine());
        System.out.println("Ingrese el porcentaje del descuento: ");
        int descuento = Integer.parseInt(input.nextLine());
        double result = calcularPrecioFinal(precioBase, impuesto, descuento);
        System.out.println("El precio final es " + result);
    }
}
