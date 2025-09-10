/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tpn2;

/**
 *
 * @author mts23
 */
public class Ej_13 {  
    static double[] precios = {
        199.99, 299.5, 149.75, 399.0, 89.99
        };
    
    public static void mostrarPrecios(int i){
        if (i >= precios.length){
            return;
        }
        System.out.println("Precio original: " + precios[i]);
        mostrarPrecios(i + 1);
    }
    
    public static void cambiarPrecios(int i, int pos, double newPrecio){
        if (i == pos){
            precios[i] = newPrecio;
        }
        if (i >= precios.length){
            return;
        }
        System.out.println("Precio modificado: " + precios[i]);
        cambiarPrecios(i + 1, pos, newPrecio);
    }
    
    public static void main(String[] args){
        System.out.println("***********Precios Originales************");
        mostrarPrecios(0);
        System.out.println("************Precios modificados********");
        cambiarPrecios(0, 2, 129.99);
    }
}