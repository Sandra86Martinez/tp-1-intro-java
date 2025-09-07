/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ar.sandramartinez;

import java.util.Scanner;

/**
 *
 * @author Sandra Martinez
 */
public class NombreEdad {
    
public static void main(String[] args) {
    Scanner input = new Scanner (System.in);
        System.out.println("Ingresá tu nombre: ");
        String nombre = input.nextLine();
        
        System.out.println("Ingresá tu edad: ");
        int edad = input.nextInt();
        
        System.out.println("Tu nombre es: " + nombre);
        System.out.println("Tu edad es: " + edad + " años");
}
    
}