/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciosestructuras;

/**
 *
 * @author ander
 */
public class EjerDOwhile3 {
    // SIMULADOR DE PRECIONE CUALQUIER TECLA PARA CONTINUAR
    public static void main(String[] args){
    int tecla;
java.util.Scanner sc = new java.util.Scanner(System.in);
do {
    System.out.println("El sistema está funcionando...");
    System.out.print("Presione cualquier número para seguir o '0' para detener: ");
    tecla = sc.nextInt();
} while (tecla != 0);
System.out.println("Sistema apagado.");
    
    }
    
}
