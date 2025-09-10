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
public class Ej_7 {
    //Escribe un programa que solicite al usuario una nota entre 0 y 10. Si el usuario ingresa un número fuera de este rango, debe seguir pidiéndole la nota hasta que ingrese un valor válido.
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int nota;
        System.out.print("Ingrese una nota (0 - 10): ");
        do {
            //System.out.print("Ingrese una nota (0 - 10): ");
            nota = Integer.parseInt(input.nextLine());
            if (nota > 10 || nota < 0){
                System.out.print("Error: Ingrese una nota (0 - 10): ");
            }
        } while (nota > 10 || nota < 0);
        System.out.println("Nota guardada correctamente.");
    }
}
