<%-- 
    Document   : index.jsp
    Created on : 10 thg 9, 2026, 07:45:13
    Author     : Thanh
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Danh Sách Sinh Viên</title>
        
        <!-- Nhúng Bootstrap 5 CSS qua CDN -->
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        
        <style>
            /* Bạn có thể tùy chỉnh thêm màu CSS riêng nếu muốn */
            .custom-table {
                box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
            }
        </style>
    </head>
    <body class="bg-light p-4">

        <div class="container mt-4">
            <h2 class="text-center text-primary mb-4">DANH SÁCH SINH VIÊN</h2>

            <!--
                Các class Bootstrap thiết lập cho bảng:
                - table: Bảng chuẩn Bootstrap
                - table-bordered: Thêm màu viền bao quanh bảng và các ô
                - border-primary: Màu viền xanh chủ đạo
                - table-hover: Hiệu ứng đổi màu hàng khi rê chuột
            -->
            <table class="table table-bordered border-primary table-hover custom-table">
                <!-- Thiết lập màu nền (bg-dark) và màu chữ (text-white) cho tiêu đề bảng -->
                <thead class="bg-dark text-white text-center">
                    <tr>
                        <th scope="col" style="width: 10%;">STT</th>
                        <th scope="col" style="width: 20%;">Mã SV</th>
                        <th scope="col" style="width: 40%;">Họ và tên</th>
                        <th scope="col" style="width: 30%;">Quê quán</th>
                    </tr>
                </thead>
                <tbody class="text-center">
                    <!-- Hàng 1: Màu nền xanh nhạt (table-info) -->
                    <tr class="table-info">
                        <td>1</td>
                        <td>SV001</td>
                        <td>Nguyễn Văn A</td>
                        <td>Hà Nội</td>
                    </tr>
                    <!-- Hàng 2: Màu nền xám nhẹ (table-secondary) -->
                    <tr class="table-secondary">
                        <td>2</td>
                        <td>SV002</td>
                        <td>Trần Thị B</td>
                        <td>Đà Nẵng</td>
                    </tr>
                    <!-- Hàng 3: Màu nền xanh lá nhạt (table-success) -->
                    <tr class="table-success">
                        <td>3</td>
                        <td>SV003</td>
                        <td>Lê Hoàng C</td>
                        <td>TP. Hồ Chí Minh</td>
                    </tr>
                    <!-- Hàng 4: Màu nền vàng nhạt (table-warning) -->
                    <tr class="table-warning">
                        <td>4</td>
                        <td>SV004</td>
                        <td>Phạm Minh D</td>
                        <td>Cần Thơ</td>
                    </tr>
                </tbody>
            </table>
        </div>

        <!-- Nhúng Bootstrap 5 JS -->
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.min.js"></script>
    </body>
</html>
