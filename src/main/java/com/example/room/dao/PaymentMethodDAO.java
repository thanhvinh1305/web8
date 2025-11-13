package com.example.room.dao;

import com.example.room.model.PaymentMethod;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO lấy dữ liệu hình thức thanh toán từ bảng hinh_thuc_thanh_toan.
 */
public class PaymentMethodDAO {

    private static final String SELECT_ALL = "SELECT id, ten FROM hinh_thuc_thanh_toan";

    public static List<PaymentMethod> getAll() {
        List<PaymentMethod> list = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SELECT_ALL);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                PaymentMethod p = new PaymentMethod();
                p.setId(rs.getInt("id"));
                p.setTen(rs.getString("ten"));
                list.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}
