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
public class OperacionesAritmeticas {
    public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
      
      System.out.println("Ingresá el primer número: ");
      int num1 = input.nextInt();
      
      System.out.println("Ingresá el segundo número: ");
      int num2 = input.nextInt();
      
      int suma = num1 + num2;
      int resta = num1 - num2;
      int multiplicacion = num1 * num2;
      double division = (double) num1 / num2;
      
      System.out.println("El resultado de la suma es: " + suma);
      System.out.println("El resultado de la resta es: " + resta);
      System.out.println("El resultado de la multiplicación es: " + multiplicacion);
      System.out.println("El resultado de la división es: " + division);
    }
    
}
