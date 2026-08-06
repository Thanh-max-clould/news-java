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
public class bai4 {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Nhập cạnh a: ");
        double a = sc.nextDouble();
        System.out.print("Nhập cạnh b: ");
        double b = sc.nextDouble();
        System.out.print("Nhập cạnh c: ");
        double c = sc.nextDouble();
        
        // Điều kiện tồn tại tam giác
        if (a + b > c && a + c > b && b + c > a && a > 0 && b > 0 && c > 0) {
            System.out.print("Đây là 3 cạnh của một tam giác ");
            
            // Phân loại tam giác
            if (a == b && b == c) {
                System.out.println("ĐỀU.");
            } else if (a == b || b == c || a == c) {
                if (a * a + b * b == c * c || a * a + c * c == b * b || b * b + c * c == a * a) {
                    System.out.println("VUÔNG CÂN.");
                } else {
                    System.out.println("CÂN.");
                }
            } else if (a * a + b * b == c * c || a * a + c * c == b * b || b * b + c * c == a * a) {
                System.out.println("VUÔNG.");
            } else {
                System.out.println("THƯỜNG.");
            }
        } else {
            System.out.println("Đây KHÔNG PHẢI là 3 cạnh của một tam giác.");
        }
        
        sc.close();
    }

}
