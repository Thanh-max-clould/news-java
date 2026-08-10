/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package diemsv;
import java.util.Scanner;
/**
 *
 * @author Thanh
 */
public class Diemsv {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        System.out.println("=== CHUONG TRINH TINH DIEM SINH VIEN ===");
        
        // Nhập điểm các thành phần (thang điểm 10)
        System.out.print("Nhap diem Chuyen can (CC): ");
        double cc = sc.nextDouble();
        
        System.out.print("Nhap diem Giua ky (GK): ");
        double gk = sc.nextDouble();
        
        System.out.print("Nhap diem Cuoi ky (CK): ");
        double ck = sc.nextDouble();
        
        // Tính điểm tổng kết theo trọng số
        double diemTongKet = (cc * 0.1) + (gk * 0.3) + (ck * 0.6);
        
        // In kết quả (làm tròn 2 chữ số thập phân cho đẹp)
        System.out.printf("diem tong ket cua sinh vien la: %.2f\n", diemTongKet);
        
        // Xếp loại học lực cơ bản dựa trên điểm tổng kết
        if (diemTongKet >= 8.5) {
            System.out.println("Xep loai: Gioi");
        } else if (diemTongKet >= 7.0) {
            System.out.println("Xep loai: Kha");
        } else if (diemTongKet >= 5) {
            System.out.println("Xep loai: Trung binh");
        } else  {
            System.out.println("Xep loai: Yeu");
        } 
        
        sc.close();
    }
    
    
}
