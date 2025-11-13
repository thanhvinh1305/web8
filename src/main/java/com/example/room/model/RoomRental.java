package com.example.room.model;

import java.time.LocalDate;

/**
 * Model đại diện cho bảng thue_phong trong database.
 * Bao gồm các thông tin người thuê trọ theo đúng yêu cầu đề bài.
 */
public class RoomRental {

    private int id; // Mã phòng trọ (auto increment)

    // Tên người thuê: không chứa số, ký tự đặc biệt, dài 5–50 ký tự
    private String tenNguoiThue;

    // Số điện thoại: chỉ gồm 10 số
    private String soDienThoai;

    // Ngày bắt đầu thuê: dd-MM-yyyy, không được nhỏ hơn ngày hiện tại
    private LocalDate ngayBatDau;

    // Khóa ngoại tới bảng hinh_thuc_thanh_toan
    private int hinhThucId;

    // Tên hình thức thanh toán (lấy bằng JOIN)
    private String hinhThucTen;

    // Ghi chú: tối đa 200 ký tự, có thể để trống
    private String ghiChu;

    // ===============================
    // Constructors
    // ===============================

    public RoomRental() {
    }

    public RoomRental(int id, String tenNguoiThue, String soDienThoai, LocalDate ngayBatDau,
                      int hinhThucId, String hinhThucTen, String ghiChu) {
        this.id = id;
        this.tenNguoiThue = tenNguoiThue;
        this.soDienThoai = soDienThoai;
        this.ngayBatDau = ngayBatDau;
        this.hinhThucId = hinhThucId;
        this.hinhThucTen = hinhThucTen;
        this.ghiChu = ghiChu;
    }

    // ===============================
    // Getters & Setters
    // ===============================

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public String getTenNguoiThue() {
        return tenNguoiThue;
    }

    public void setTenNguoiThue(String tenNguoiThue) {
        this.tenNguoiThue = tenNguoiThue;
    }


    public String getSoDienThoai() {
        return soDienThoai;
    }

    public void setSoDienThoai(String soDienThoai) {
        this.soDienThoai = soDienThoai;
    }


    public LocalDate getNgayBatDau() {
        return ngayBatDau;
    }

    public void setNgayBatDau(LocalDate ngayBatDau) {
        this.ngayBatDau = ngayBatDau;
    }


    public int getHinhThucId() {
        return hinhThucId;
    }

    public void setHinhThucId(int hinhThucId) {
        this.hinhThucId = hinhThucId;
    }


    public String getHinhThucTen() {
        return hinhThucTen;
    }

    public void setHinhThucTen(String hinhThucTen) {
        this.hinhThucTen = hinhThucTen;
    }


    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }

    // ===============================
    // toString (giúp debug)
    // ===============================

    @Override
    public String toString() {
        return "RoomRental{" +
                "id=" + id +
                ", tenNguoiThue='" + tenNguoiThue + '\'' +
                ", soDienThoai='" + soDienThoai + '\'' +
                ", ngayBatDau=" + ngayBatDau +
                ", hinhThucId=" + hinhThucId +
                ", hinhThucTen='" + hinhThucTen + '\'' +
                ", ghiChu='" + ghiChu + '\'' +
                '}';
    }
}
