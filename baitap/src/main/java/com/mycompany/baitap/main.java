/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.baitap;
import java.util.Scanner;

/**
 *
 * @author Thanh
 */
public class main {
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sinhvien sv = new sinhvien();

        System.out.println("=== NHAP THONG TIN SINH VIEN ===");
        sv.nhapThongTin(sc);

        //System.out.println("\n=== KET QUA ===");
        //sv.hienThiKetQua();
        System.out.println();
        sv.hienThiKetQuaCotDoc();
        sc.close();
    }

}
