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
public class bai2 {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Nhập n nguyên dương: ");
        int n = sc.nextInt();
        
        double sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += 1.0 / i; // Dùng 1.0 để phép chia ra số thực
        }
        
        System.out.printf("Tổng S = %.4f\n", sum); // Làm tròn 4 chữ số thập phân
        sc.close();
    }

}
