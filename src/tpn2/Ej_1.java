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
public class Ej_1 {
    //Escribe un programa en Java que solicite al usuario un año y determine si es bisiesto. Un año es bisiesto si es divisible por 4, pero no por 100, salvo que sea divisible por 400.
    public static void main(String[] args) {
        int anio;
        Scanner input = new Scanner(System.in);
        System.out.print("Ingrese el año: ");
        anio = Integer.parseInt(input.nextLine());
        if ((anio % 4 == 0 && anio % 100 != 0)||(anio % 400 == 0)) {
            System.out.print("El año es biciesto..");
        }else{
            System.out.print("El año no es biciesto..");
        }
    }
}
