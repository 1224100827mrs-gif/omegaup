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
public class F_LosCuadrados {
    public static void main (String[] args){
    Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[][] m = new int[N][N];

    
        for (int i = 0; i < N; i++)
            for (int j = 0; j < N; j++)
                m[i][j] = sc.nextInt();

        int suma = 0;
        for (int j = 0; j < N; j++)
            suma += m[0][j];

     
        for (int i = 0; i < N; i++) {
            int f = 0, c = 0;
            for (int j = 0; j < N; j++) {
                f += m[i][j];
                c += m[j][i];
            }
            if (f != suma || c != suma) {
                System.out.println(0);
                return;
            }
        }


        int d1 = 0, d2 = 0;
        for (int i = 0; i < N; i++) {
            d1 += m[i][i];
            d2 += m[i][N - 1 - i];
        }
        if (d1 != suma || d2 != suma) {
            System.out.println(0);
        } else {
            System.out.println(1);
        }
    }
}
