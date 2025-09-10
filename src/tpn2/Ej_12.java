/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tpn2;

/**
 *
 * @author mts23
 */
public class Ej_12 {
    public static void main(String[] args){
        double[] arrayPrecios = {
        199.99, 299.5, 149.75, 399.0, 89.99
        };
        System.out.println("Precios originales:");
        for (double precio : arrayPrecios){
            System.out.println("Precio: " + precio);
        }
        arrayPrecios[2] = 129.99;
        System.out.println("Precios modificados:");
        for (double precio : arrayPrecios){
            System.out.println("Precio: " + precio);
        }
    }
}
