/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciosestructuras;

/**
 *
 * @author ander
 */
public class EjerWHILE2 {
    // SIMULAR CARGA DE BATERIA 
    public static void main(String[] args){
    int bateria = 0;
while (bateria < 100) {
    bateria += 20;
    System.out.println("Cargando... " + bateria + "%");
}
System.out.println("Batería completa.");
    
    }
    
}
