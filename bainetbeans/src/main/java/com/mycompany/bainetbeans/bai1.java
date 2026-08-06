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
public class bai1 {
   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Nhập n nguyên dương: ");
        int n = sc.nextInt();
        
        // Nếu n lẻ, giảm n đi 1 để lấy số chẵn lớn nhất nhỏ hơn n
        if (n % 2 != 0) {
            n = n - 1;
        }
        
        int sum = 0;
        for (int i = 2; i <= n; i += 2) {
            sum += i;
        }
        
        System.out.println("Tổng S = " + sum);
        sc.close();
    }

}
