/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciosestructuras;

/**
 *
 * @author ander
 */
public class EjerWHILE5 {
    // BUSCANDO UN NUMERO ENE ESPECIFICO, EJEMPLO EL 7
    public static void main(String[] args){
    int num = 1;
while (num != 7) {
    num = (int)(Math.random() * 10) + 1;
    System.out.println("Salió el: " + num);
}
    
    }
    
}
