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
public class D_BuscaryContar{
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int N = teclado.nextInt();
        int[] arreglo = new int[N];

        for (int i = 0; i < N; i++) {
            arreglo[i] = teclado.nextInt();
        }

        int B = teclado.nextInt();
        int contador = 0;

        for (int i = 0; i < N; i++) {
            if (arreglo[i] == B) {
                contador++;
            }
        }

        System.out.println(contador);
    }
}

