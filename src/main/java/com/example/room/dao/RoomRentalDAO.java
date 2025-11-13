package com.example.room.dao;

import com.example.room.model.RoomRental;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class RoomRentalDAO {

    private static final String SELECT_ALL =
            "SELECT r.id, r.ten_nguoi_thue, r.so_dien_thoai, r.ngay_bat_dau, r.ghi_chu, " +
                    "p.ten AS hinh_thuc_ten " +
                    "FROM thue_phong r " +
                    "JOIN hinh_thuc_thanh_toan p ON r.hinh_thuc_id = p.id";


    public static List<RoomRental> getAllRooms() {
        List<RoomRental> list = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SELECT_ALL);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                RoomRental r = new RoomRental();
                r.setId(rs.getInt("id"));
                r.setTenNguoiThue(rs.getString("ten_nguoi_thue"));
                r.setSoDienThoai(rs.getString("so_dien_thoai"));
                r.setNgayBatDau(rs.getDate("ngay_bat_dau").toLocalDate());
                r.setGhiChu(rs.getString("ghi_chu"));
                r.setHinhThucTen(rs.getString("hinh_thuc_ten"));
                list.add(r);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }


    private static final String INSERT_SQL =
            "INSERT INTO thue_phong (ten_nguoi_thue, so_dien_thoai, ngay_bat_dau, hinh_thuc_id, ghi_chu) " +
                    "VALUES (?, ?, ?, ?, ?)";

    public static void insertRoom(RoomRental room) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {

            ps.setString(1, room.getTenNguoiThue());
            ps.setString(2, room.getSoDienThoai());
            ps.setDate(3, Date.valueOf(room.getNgayBatDau()));
            ps.setInt(4, room.getHinhThucId());
            ps.setString(5, room.getGhiChu());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    private static final String DELETE_SQL =
            "DELETE FROM thue_phong WHERE id = ?";

    public static void deleteRoom(int id) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE_SQL)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public static void deleteRooms(List<Integer> ids) {
        if (ids == null || ids.isEmpty()) return;

        String placeholders = ids.stream()
                .map(i -> "?")
                .collect(Collectors.joining(","));

        String sql = "DELETE FROM thue_phong WHERE id IN (" + placeholders + ")";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            for (int i = 0; i < ids.size(); i++) {
                ps.setInt(i + 1, ids.get(i));
            }

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    private static final String SEARCH_SQL =
            "SELECT r.id, r.ten_nguoi_thue, r.so_dien_thoai, r.ngay_bat_dau, r.ghi_chu, " +
                    "p.ten AS hinh_thuc_ten " +
                    "FROM thue_phong r " +
                    "JOIN hinh_thuc_thanh_toan p ON r.hinh_thuc_id = p.id " +
                    "WHERE CAST(r.id AS CHAR) LIKE ? " +
                    "   OR r.ten_nguoi_thue LIKE ? " +
                    "   OR r.so_dien_thoai LIKE ?";


    public static List<RoomRental> searchRooms(String keyword) {
        List<RoomRental> list = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SEARCH_SQL)) {

            String key = "%" + keyword + "%";
            ps.setString(1, key);
            ps.setString(2, key);
            ps.setString(3, key);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                RoomRental r = new RoomRental();
                r.setId(rs.getInt("id"));
                r.setTenNguoiThue(rs.getString("ten_nguoi_thue"));
                r.setSoDienThoai(rs.getString("so_dien_thoai"));
                r.setNgayBatDau(rs.getDate("ngay_bat_dau").toLocalDate());
                r.setGhiChu(rs.getString("ghi_chu"));
                r.setHinhThucTen(rs.getString("hinh_thuc_ten"));
                list.add(r);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}
