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
public class E_EncuentraelTesoro {
      public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[][] matriz = new int[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matriz[i][j] = teclado.nextInt();
            }
        }

     
        int a = matriz[0][0];
        int b = matriz[1][1];
        int c = matriz[2][2];

        int d = matriz[0][2];
        int e = matriz[1][1];
        int f = matriz[2][0];

      
        if (a == d && b == e && c == f) {
            System.out.println("Tesoro encontrado");
        } else {
            System.out.println("Sigue buscando");
        }
    }
}
