/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.omegaup;

import java.util.Scanner;

/**
 *
 * @author DELL
 */
public class A_ImprimiendoEnteros{

    public static void main(String[] args) {
        System.out.println("Hello World!");
          Scanner teclado = new Scanner(System.in);

        
        int cantidad = teclado.nextInt();
        int[] numeros = new int[cantidad];

        for (int i = 0; i < cantidad; i++) {
            numeros[i] = teclado.nextInt();
        }

        int tipo = teclado.nextInt();

        for (int i = 0; i < cantidad; i++) {
            if (tipo == 0 && numeros[i] % 2 == 0) {
                System.out.print(numeros[i] + " ");
            } else if (tipo == 1 && numeros[i] % 2 != 0) {
                System.out.print(numeros[i] + " ");
            }
        }

        System.out.println(); 
    }
       
 }
    
    

