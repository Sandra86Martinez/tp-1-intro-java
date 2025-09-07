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
public class DivisionDouble {
    public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
      
      System.out.println("Ingresá el primer número: ");
      int num1 = input.nextInt();
      
      System.out.println("Ingresá el segundo número: ");
      int num2 = input.nextInt();
      
      double division = (double) num1 / num2;
      
      System.out.println("El resultado de la división es: " + division);
      
    }
}
