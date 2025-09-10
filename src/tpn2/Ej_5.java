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
public class Ej_5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num, suma = 0;
        System.out.println("Ingrese un numero entero (0 para terminar): ");
        num = Integer.parseInt(input.nextLine());
        while (num != 0) {
            if (num % 2 == 0) {
                suma = (suma + num);
            }
            System.out.println("Ingrese un numero entero (0 para terminar): ");
            num = Integer.parseInt(input.nextLine());
        }
        System.out.println("La suma de los numeros pares es: " + suma);
    }
}