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
public class H_JugandoalGato{
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

     
        String[] tablero = new String[3];
        for (int i = 0; i < 3; i++) {
            tablero[i] = sc.nextLine();
        }

     
        if (gana(tablero, 'O')) {
            System.out.println("Root:D");
        }
      
        else if (gana(tablero, 'X')) {
            System.out.println("VelaFlow 8)");
        }
      
        else {
            System.out.println("Ballo Verta :$");
        }
    }


    public static boolean gana(String[] t, char c) {
     
        for (int i = 0; i < 3; i++) {
            if (t[i].charAt(0) == c && t[i].charAt(1) == c && t[i].charAt(2) == c) {
                return true;
            }
        }
        
        for (int j = 0; j < 3; j++) {
            if (t[0].charAt(j) == c && t[1].charAt(j) == c && t[2].charAt(j) == c) {
                return true;
            }
        }

        if (t[0].charAt(0) == c && t[1].charAt(1) == c && t[2].charAt(2) == c) return true;
        if (t[0].charAt(2) == c && t[1].charAt(1) == c && t[2].charAt(0) == c) return true;

        return false;
    }
    
}
