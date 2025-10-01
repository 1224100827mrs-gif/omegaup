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
public class C_SumandoElementosOpuestos{
     public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        int N = teclado.nextInt();
        int[] arreglo = new int[N];
        
        for (int i = 0; i < N; i++) {
            arreglo[i] = teclado.nextInt();
        }
        
        for (int i = 0; i < N / 2; i++) {
            System.out.print((arreglo[i] + arreglo[N - 1 - i]) + " ");
        }
    }
    
}
