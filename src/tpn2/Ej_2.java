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
public class Ej_2 {
    //Escribe un programa en Java que pida al usuario tres números enteros y determine cuál es el mayor.
    public static void main(String[] args) {
        int num1, num2, num3, max;
        Scanner input = new Scanner(System.in);
        System.out.println("Ingrese un numero: ");
        num1 = Integer.parseInt(input.nextLine());
        System.out.println("Ingrese un número: ");
        num2 = Integer.parseInt(input.nextLine());
        System.out.println("Ingrese un número: ");
        num3 = Integer.parseInt(input.nextLine());
        if (num1 >= num2) {
            max= num1;
        }else{
            max= num2;
        }
        if (max <= num3){
            max= num3;
        }
        System.out.println("El mayor es: " + max);
    }
}
