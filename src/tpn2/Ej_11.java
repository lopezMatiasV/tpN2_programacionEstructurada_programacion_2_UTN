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
public class Ej_11 {
    public static double ejemplo = 0.10;
    public static double calcularDescuentoEspecial(double precio){
        return precio * ejemplo;
    };
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Ingrese el precio del producto");
        double precio = Double.parseDouble(input.nextLine());
        double descuentoAplicado = calcularDescuentoEspecial(precio);
        System.out.println("El descuento aplicado es: " + descuentoAplicado);
        System.out.println("El precio final es: " + (precio - descuentoAplicado));
    }
}
