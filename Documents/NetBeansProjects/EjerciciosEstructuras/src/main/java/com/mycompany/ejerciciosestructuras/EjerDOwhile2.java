/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciosestructuras;

/**
 *
 * @author ander
 */
public class EjerDOwhile2 {
    // ACUMULADOR DE AHORROS 
    public static void main(String[] args){
    int alcancia = 0;
int moneda;
java.util.Scanner sc = new java.util.Scanner(System.in);
do {
    System.out.print("¿Cuánto dinero vas a meter hoy? ");
    moneda = sc.nextInt();
    alcancia += moneda;
    System.out.println("Llevas ahorrado: " + alcancia + " soles.");
} while (alcancia < 100);
System.out.println("¡Meta alcanzada!");
    
    }
    
}
