/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bainetbeans;
import java.util.Scanner;
/**
 *
 * @author Thanh
 */
public class bai5 {
   
   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Nhap so luong so Fibonacci n: ");
        int n = sc.nextInt();
        
        System.out.print(n + " so Fibonacci dau tien: ");
        
        long f0 = 0, f1 = 1;
        
        for (int i = 1; i <= n; i++) {
            if (i == 1) {
                System.out.print(f0 + " ");
            } else if (i == 2) {
                System.out.print(f1 + " ");
            } else {
                long fn = f0 + f1;
                System.out.print(fn + " ");
                f0 = f1;
                f1 = fn;
            }
        }
        System.out.println();
        
        sc.close();
    }
}