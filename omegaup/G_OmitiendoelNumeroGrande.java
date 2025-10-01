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
public class G_OmitiendoelNumeroGrande {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int N = teclado.nextInt();
        int[] a = new int[N];
        int max = 0;

      
        for (int i = 0; i < N; i++) {
            a[i] = teclado.nextInt(); 
            if (a[i] > max) max = a[i];
        }

    
        int m = 0;
        for (int i = 0; i < N; i++) {
            if (a[i] != max) m++;
        }

      
        System.out.println(m);
        for (int i = 0; i < N; i++) {
            if (a[i] != max) System.out.print(a[i] + " ");
        }
    }
    
}
