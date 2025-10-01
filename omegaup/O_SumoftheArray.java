/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.omegaup;

import java.util.Scanner;

/**
 *
 * @author DELL
 */
public class O_SumoftheArray {
     public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int n = teclado.nextInt();  
        int suma = 0;

        for (int i = 0; i < n; i++) {
            int num = teclado.nextInt();
            suma += num;
        }

        System.out.println(suma);
    }
    
}
