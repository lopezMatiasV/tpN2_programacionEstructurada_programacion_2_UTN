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
public class Ej_6 {
    //Escribe un programa que pida al usuario ingresar 10 números enteros y cuente cuántos son positivos, negativos y cuántos son ceros.
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num, positivos = 0, negativos = 0, ceros = 0, i;
        for (i = 1; i <= 10; i++) {
            System.out.print("Ingrese el numero " + i +": ");
            num = Integer.parseInt(input.nextLine());
            if (num == 0){
                ceros++;
            }else if (num > 0) {
                positivos++;
            }else {
                negativos++;
            }
        }
        System.out.println("Positivos: "+ positivos);
        System.out.println("Negativos: "+ negativos);
        System.out.println("Ceros: "+ ceros);
    }
}
