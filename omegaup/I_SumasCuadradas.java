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
public class I_SumasCuadradas {
     static int N, K;
    static int contador = 0;

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        N = teclado.nextInt();
        K = teclado.nextInt();
        teclado.close();

        buscar(1, 0, 0); 

        System.out.println(contador);
    }


    static void buscar(int base, int suma, int usados) {
        if (usados == K) {
            if (suma == N) contador++;
            return;
        }
        if (suma > N) return;

        for (int i = base; i * i <= N; i++) {
            buscar(i, suma + i * i, usados + 1);
        }
    }
    
}
