/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciosestructuras;

/**
 *
 * @author ander
 */
public class EjerDOwhile5 {
    // SUMA DE NUMEROS POSITIVOS (PARAR CON UN NEGATIVO)
    public static void main(String[] args){
    int suma = 0;
int n;
java.util.Scanner sc = new java.util.Scanner(System.in);
do {
    System.out.print("Ingresa un número para sumar (negativo para salir): ");
    n = sc.nextInt();
    if (n >= 0) {
        suma += n;
    }
} while (n >= 0);
System.out.println("La suma total de los positivos es: " + suma);
    
    
    }
    
    
    
    
}
