/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.omegaup;

import java.util.*;

/**
 *
 * @author DELL
 */
public class P_ModificandoSecuencias {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }

        f(arr, N); 

        for (int i = 0; i < N; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    static void f(int[] arr, int N) {
        if (N < 2) return; 

        if (arr[0] % 2 == 0) { 
            Arrays.sort(arr, 0, N - 1); 
            f(arr, N - 1);
        } 
        else if (arr[N - 1] % 2 == 0) { 
            invertir(arr, 1, N - 1); 
            f(Arrays.copyOfRange(arr, 1, N), N - 1); 
        }
    }


    static void invertir(int[] arr, int i, int j) {
        while (i < j) {
            int tmp = arr[i];
            arr[i] = arr[j];
            arr[j] = tmp;
            i++;
            j--;
        }
    }
}
