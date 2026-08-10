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
public class sinhvien {
   

//public class SinhVien {
    private String maSV;
    private String hoTen;
    private double diemChuyenCan;
    private double diemGiuaKy;
    private double diemCuoiKy;

    // Constructor không tham số
    public sinhvien() {
    }

    // Constructor có tham số
    public sinhvien(String maSV, String hoTen, double diemChuyenCan, double diemGiuaKy, double diemCuoiKy) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.diemChuyenCan = diemChuyenCan;
        this.diemGiuaKy = diemGiuaKy;
        this.diemCuoiKy = diemCuoiKy;
    }

    // Hàm kiểm tra hợp lệ của điểm (Chỉ chấp nhận từ 0 đến 10)
    private double nhapDiemHopLe(Scanner sc, String tenDiem) {
        double diem;
        while (true) {
            System.out.print("Nhap " + tenDiem + " (0 - 10): ");
            try {
                diem = Double.parseDouble(sc.nextLine());
                if (diem >= 0 && diem <= 10) {
                    return diem;
                } else {
                    System.out.println("Loi: Điem ngoai khoang 0-10, vui long nhap lai!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Loi: Vui long nhap vao mot so hop le!");
            }
        }
    }

    // Chức năng: Nhập dữ liệu & Kiểm tra dữ liệu
    public void nhapThongTin(Scanner sc) {
        System.out.print("Nhap ma sinh vien: ");
        this.maSV = sc.nextLine();
        System.out.print("Nhap ho ten: ");
        this.hoTen = sc.nextLine();

        this.diemChuyenCan = nhapDiemHopLe(sc, "diem chuyen can");
        this.diemGiuaKy = nhapDiemHopLe(sc, "diem giua ky");
        this.diemCuoiKy = nhapDiemHopLe(sc, "diem cuoi ky");
    }

    // Chức năng: Tính điểm tổng kết
    public double tinhDiemTongKet() {
        return (this.diemChuyenCan * 0.10) + (this.diemGiuaKy * 0.30) + (this.diemCuoiKy * 0.60);
    }

    // Chức năng: Xếp loại
    public String xeploai() {
        double dtkm = tinhDiemTongKet();
        if (dtkm >= 8.5) {
            return "A";
        } else if (dtkm >= 7.0) {
            return "B";
        } else if (dtkm >= 5.5) {
            return "C";
        } else if (dtkm >= 4.0) {
            return "D";
        } else {
            return "F";
        }
    }

    // Chức năng: Hiển thị kết quả
   // public void hienThiKetQua() {
      //  System.out.printf("%s - %s - %.2f - %s\n", 
       //         this.maSV, 
        //        this.hoTen, 
        //        tinhDiemTongKet(), 
        //        xeploai());
  //  }
public void hienThiKetQuaCotDoc() {
        System.out.println("------------------------------------");
        System.out.println("       THONG TIN KET QUA");
        System.out.println("------------------------------------");
        System.out.printf("%-18s: %s\n", "Ma sinh vien", this.maSV);
        System.out.printf("%-18s: %s\n", "Ho va ten", this.hoTen);
        System.out.printf("%-18s: %.1f\n", "Diem chuyen can", this.diemChuyenCan);
        System.out.printf("%-18s: %.1f\n", "Diem giua ky", this.diemGiuaKy);
        System.out.printf("%-18s: %.1f\n", "Diem cuoi ky", this.diemCuoiKy);
        System.out.printf("%-18s: %.2f\n", "Diem tong ket", tinhDiemTongKet());
        System.out.printf("%-18s: %s\n", "Xep loai", xeploai());
        System.out.println("------------------------------------");
    }
}
