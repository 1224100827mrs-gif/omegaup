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
public class J_CuadroMagico {
        public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int[][] m = new int[3][3];

       
        for (int i = 0; i < 3; i++) {
            m[i][0] = teclado.nextInt();
            m[i][1] = teclado.nextInt();
            m[i][2] = teclado.nextInt();
        }

       
        if (m[0][0] + m[0][1] + m[0][2] != 15) {
            System.out.println("NO");
            return;
        }
        if (m[1][0] + m[1][1] + m[1][2] != 15) {
            System.out.println("NO");
            return;
        }
        if (m[2][0] + m[2][1] + m[2][2] != 15) {
            System.out.println("NO");
            return;
        }

     
        if (m[0][0] + m[1][0] + m[2][0] != 15) {
            System.out.println("NO");
            return;
        }
        if (m[0][1] + m[1][1] + m[2][1] != 15) {
            System.out.println("NO");
            return;
        }
        if (m[0][2] + m[1][2] + m[2][2] != 15) {
            System.out.println("NO");
            return;
        }

      
        if (m[0][0] + m[1][1] + m[2][2] != 15) {
            System.out.println("NO");
            return;
        }
        if (m[0][2] + m[1][1] + m[2][0] != 15) {
            System.out.println("NO");
            return;
        }

        
        System.out.println("SI");
    }
}
    

