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
public class R_CadenaPerfecta{
     public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String texto = teclado.nextLine(); 
        texto = texto.toLowerCase(); 
        char[] letras = texto.toCharArray(); 
        Arrays.sort(letras); 

        for (int i = 0; i < letras.length; ) {
            char actual = letras[i];
            int cuenta = 0;

            while (i < letras.length && letras[i] == actual) {
                cuenta++;
                i++;
            }

            System.out.print(cuenta + "" + actual);
        }
    }
    
}
