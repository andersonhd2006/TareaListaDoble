/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciosestructuras;

/**
 *
 * @author ander
 */
public class EjerDOwhile4 {
    // GENERADOR DE NUMEROS ALEATORIOS HASTA EL NUMERO DE LA SUERTE 
    
    public static void main(String[] args){
    
    int numeroAzar;
do {
    numeroAzar = (int) (Math.random() * 10) + 1;
    System.out.println("Salió el número: " + numeroAzar);
} while (numeroAzar != 7);
System.out.println("¡Salió el 7! Fin del ciclo.");
    
    }
    
    
    
    
}
