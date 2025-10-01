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
public class B_VectorDominante {
        public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int n = teclado.nextInt();
        int[] a = new int[n];
        int[] b = new int[n];

        
        for (int i = 0; i < n; i++) {
            a[i] = teclado.nextInt();
        }

      
        for (int i = 0; i < n; i++) {
            b[i] = teclado.nextInt();
        }

     
        for (int i = 0; i < n; i++) {
            if (a[i] <= b[i]) {
                System.out.println(0);
                return;
            }
        }

        System.out.println(1);
    }
}
    
    

