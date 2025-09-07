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
public class ErrorSolucion {
    public static void main(String[] args) { 

    Scanner scanner = new Scanner(System.in); 
System.out.print("Ingresa tu nombre: "); 

String nombre = scanner.nextLine(); // ERROR 

System.out.println("Hola, " + nombre);
 }
}