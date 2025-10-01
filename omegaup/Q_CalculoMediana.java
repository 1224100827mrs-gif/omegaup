/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.omegaup;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author DELL
 */
public class Q_CalculoMediana {
     public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int n = teclado.nextInt(); 
        int[] numeros = new int[n];      
        int[] copia = new int[n];    

     
        for (int i = 0; i < n; i++) {
            numeros[i] = teclado.nextInt();
            copia[i] = numeros[i]; 
        }

 
        Arrays.sort(copia);

    
        int mediana = copia[n / 2];

       
        int indice = 0;
        for (int i = 0; i < n; i++) {
            if (numeros[i] == mediana) {
                indice = i;
                break;
            }
        }

        System.out.println(mediana + " " + indice);
    }
    
}
