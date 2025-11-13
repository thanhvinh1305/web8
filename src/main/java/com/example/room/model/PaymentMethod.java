package com.example.room.model;

/**
 * Model đại diện cho bảng hinh_thuc_thanh_toan trong database.
 * Gồm 3 hình thức thanh toán:
 *  - Theo tháng
 *  - Theo quý
 *  - Theo năm
 */
public class PaymentMethod {

    private int id;       // Khóa chính (auto increment)
    private String ten;   // Tên hình thức thanh toán

    public PaymentMethod() {
    }

    public PaymentMethod(int id, String ten) {
        this.id = id;
        this.ten = ten;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    @Override
    public String toString() {
        return "PaymentMethod{" +
                "id=" + id +
                ", ten='" + ten + '\'' +
                '}';
    }
}
