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
public class Ej_10 {
    public static int actualizarStock(int stockActual, int cantVendida, int cantRecibida){
      int nuevoStock = stockActual - cantVendida + cantRecibida;
      return nuevoStock;
    };
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Ingrese el stock actual: ");
        int stock = Integer.parseInt(input.nextLine());
        System.out.println("Ingrese la cantidad vendida: ");
        int vendidas = Integer.parseInt(input.nextLine());
        System.out.println("Ingrese la cantidad recibida: ");
        int recibidas = Integer.parseInt(input.nextLine());
        int result = actualizarStock(stock, vendidas, recibidas);
        System.out.println("El nuevo stock es de: " + result);
    }
}
