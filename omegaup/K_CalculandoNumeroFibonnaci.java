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
public class K_CalculandoNumeroFibonnaci {
   
 static final int MOD = 2017;
    public static void main(String[] args) {
        
Scanner teclado = new Scanner(System.in);
        long n = teclado.nextLong();
        System.out.println(fib(n));
    }

    static long fib(long n) {
        if (n == 1 || n == 2) return 1;
        long[][] base = { {1, 1}, {1, 0} };
        long[][] res = power(base, n - 2);
        return (res[0][0] + res[0][1]) % MOD;
    }

    static long[][] power(long[][] m, long n) {
        long[][] result = { {1, 0}, {0, 1} }; 
        while (n > 0) {
            if ((n & 1) == 1) result = multiply(result, m);
            m = multiply(m, m);
            n >>= 1;
        }
        return result;
    }

    static long[][] multiply(long[][] a, long[][] b) {
        long[][] r = new long[2][2];
        r[0][0] = (a[0][0]*b[0][0] + a[0][1]*b[1][0]) % MOD;
        r[0][1] = (a[0][0]*b[0][1] + a[0][1]*b[1][1]) % MOD;
        r[1][0] = (a[1][0]*b[0][0] + a[1][1]*b[1][0]) % MOD;
        r[1][1] = (a[1][0]*b[0][1] + a[1][1]*b[1][1]) % MOD;
        return r;
    }
}

