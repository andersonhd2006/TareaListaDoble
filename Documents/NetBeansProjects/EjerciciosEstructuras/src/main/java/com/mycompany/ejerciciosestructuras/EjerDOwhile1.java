/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciosestructuras;

/**
 *
 * @author ander
 */
public class EjerDOwhile1 {
    // VALIDADOR DE NOTAS CON EL RANGO DE 0 A 20 
    public static void main(String[] args){
    int nota;
java.util.Scanner sc = new java.util.Scanner(System.in);
do {
    System.out.print("Ingresa una nota válida (0 a 20): ");
    nota = sc.nextInt();
} while (nota < 0 || nota > 20);
System.out.println("Nota registrada con éxito: " + nota);
    
    }
    
}
