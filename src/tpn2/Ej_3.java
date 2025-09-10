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
public class Ej_3 {
    //Escribe un programa en Java que solicite al usuario su edad y clasifique su etapa de vida según la siguiente tabla:
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Ingrese su edad: ");
        int edad = Integer.parseInt(input.nextLine());
        if (edad < 12){
            System.out.println("Niño");
        }else if (edad >= 12 && edad <=17) {
            System.out.println("Adolescente");
        }else if (edad >= 18 && edad  <= 59){
            System.out.println("Adulto");
        }else{
            System.out.println("Adulto mayor");
        }
    }
}
