package ra.ex;

import java.util.Scanner;

public class Execise01_baitapss3_1 {
    public static void main(String[] args) {
        /*
         *Input: tennguoiDUng, tensanPham, giasanPham, soLuong, mathanhVien
         *
         * Process:
         * - thanhTien = soluong * giasanPham
         * - giamGia = thanhTien * 0.1
         * - vat = thanhTien * 0.08
         * - tongthanhToan = thanhTien - giamGia + vat
         *
         *Output: tennguoiDUng, tensanPham, soLuong, giasanPham, thanhTien, giamGia, vat, tongthanhToan
         **/
        /* Các bước giải quyết vấn đề:
         * _ B1: Hiểu vấn để ( Thu thập thông tin cần thiết)
         * _ B2: Phân tích yêu cầu
         * _ B3: Đưa ra các giải pháp ---> lưa chọn giải pháp phù hợp thực hiện
         * _ B4: Thiết kế các bước thực hiện
         * _ B5: code
         * _ B6: Kiểm thử
         * _ B7: Triển khai
         */
        //Bước 1: Nhập các thông tin
        //--> sử dụng các câu lệnh nhập/xuất (Scanner ---> thông báo nhập --->sử dụng các phương thức của Scanner để lấy
        // dữ liệu nhập lưu vào biến
        //--B1.1. Khởi tạo đối tượng Scanner
        // Căn chỉnh code tự động : Ctrl + ALT + L
        Scanner sc=new Scanner(System.in);
        // -- B1.2. Thông báo nhập (System.out.println, System.out.print, System.out.printf)
        System.out.println("Nhập thông tin khách hàng:");
        //---B1.3. Sử dụng các phương thức của Scanner lấy dữ liệu nhập lưu vào biến
        String customerName = sc.nextLine();
        System.out.println("Nhập vào tên sản phẩm");
        String productName = sc.nextLine();
        System.out.println("Nhập vào giá sản phẩm");
        float price = sc.nextFloat();
        System.out.println("Nhập vào số lượng sản phẩm");
        int quantity = sc.nextInt();
        System.out.println("Bạn có phải là thành viên không (true|false):");
        boolean isMember = sc.nextBoolean();
        //---> Khi từ kiểu dữ liệu khác chuyển sang nhập chuỗi sẽ lưu phím enter trong bộ nhớ đệm, nên nó sẽ ăn phím enter
        // xuống phần địa chỉ luôn và không thể nhập địa chỉ nên chúng ta sẽ dùng ---> cách 1: scanner.nextLine() ==> (xóa phím enter)
        // hoặc cách 2: Dữ liệu đầu vào là String --> chuyển sang các kiểu dữ liệu khác (other datatype) dùng cách 2 nhiều hơn.
        sc.nextLine();

        System.out.println("Nhập vào địa chỉ khách hàng");
        String address = sc.nextLine();



        // Bước 2: thực hiện tính toán các dữ liêu cần thiết
        // ---> sử dụng các toán tử toán học + toán tử 3 ngôi ( để tính giamGia)

        float totalAmount = price * quantity;
        //0.08 ---> duoble ---> float * double ---> double (0.08 là double nên phải đổi nó thành float bằng cách viết
        //(float) trước 0.08 hoặc F sau 0.08.
        float vat = totalAmount * 0.08F;
        float discount  = isMember ? totalAmount * 0.1F : 0;
        float paymentAmount = totalAmount - discount + vat;


        // Bước 3: In các thông tin theo yêu cầu

        System.out.println("tên khách hàng:" + customerName);
        System.out.println("sản phẩm:" + productName);
        System.out.println("giá: " + price);
        System.out.println("số lượng: " + quantity);
        System.out.printf("thành tiền: %,.0f VND\n", totalAmount);
        System.out.printf("giảm giá: %,.0f VND\n", discount);
        System.out.printf("tổng thanh toán: %,.0f VND\n", paymentAmount);
        //---> sử dụng các câu lệnh xuất để in thông tin
        //
        //

    }
}
