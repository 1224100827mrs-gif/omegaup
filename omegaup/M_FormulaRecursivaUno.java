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
public class M_FormulaRecursivaUno {

    public static long f(int n) {
        if (n <= 5) {
            return 1;
        } else {
            return f(n - 2) * 5;
        }
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int n = teclado.nextInt();

        long resultado = f(n);

        System.out.println(resultado);
    }
}
