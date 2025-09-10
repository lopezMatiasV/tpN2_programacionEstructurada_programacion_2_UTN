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
public class Ej_4 {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            System.out.println("Ingrese el precio del producto: ");
            int precio = Integer.parseInt(input.nextLine());
            System.out.println("Ingrese la categoria del producto (A, B, C): ");
            String cat = input.nextLine();
            double precioFinal;
            int desc = 0;
            switch (cat.toLowerCase()){
                case "a":
                    desc = 10;
                    break;
                case "b":
                    desc = 15;
                    break;
                case "c":
                    desc = 20;
                    break;
                default:
                    System.out.println(cat + " No es una categoria Válida");
            }
            precioFinal = (precio - (precio * desc / 100));
            System.out.println("Precio Original: " + precio);
            System.out.println("Descuento aplicado: " + desc + "%");
            System.out.println("Precio final: "+ precioFinal);
    }
}
