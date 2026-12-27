/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.utt.diemdanh.dao;

/**
 *
 * @author Admin
 */ 

import com.utt.diemdanh.config.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ChiTietLopHPDAO {

    public static List<Object[]> laySVTrongLop(String maLopHP) throws SQLException {
        List<Object[]> list = new ArrayList<>();
        String sql = """
            SELECT sv.MaSV, sv.HoTen, l.TenLop
            FROM ChiTietLopHP ct
            JOIN SinhVien sv     ON sv.MaSV = ct.MaSV
            JOIN LopHanhChinh l  ON l.MaLop = sv.MaLop
            WHERE ct.MaLopHP = ?
            ORDER BY sv.MaSV
            """;
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maLopHP);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Object[]{
                        rs.getString("MaSV"),
                        rs.getString("HoTen"),
                        rs.getString("TenLop")
                    });
                }
            }
        }
        return list;
    }

    public static List<Object[]> laySVChuaTrongLop(String maLopHP, String keyword) throws SQLException {
        List<Object[]> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder("""
            SELECT sv.MaSV, sv.HoTen, l.TenLop
            FROM SinhVien sv
            JOIN LopHanhChinh l ON l.MaLop = sv.MaLop
            WHERE NOT EXISTS (
                SELECT 1 FROM ChiTietLopHP ct
                WHERE ct.MaLopHP = ? AND ct.MaSV = sv.MaSV
            )
            """);
        boolean coTim = keyword != null && !keyword.trim().isEmpty();
        if (coTim) {
            sql.append(" AND (sv.MaSV LIKE ? OR sv.HoTen LIKE ? OR l.TenLop LIKE ?)");
        }
        sql.append(" ORDER BY sv.MaSV");

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            ps.setString(1, maLopHP);
            if (coTim) {
                String like = "%" + keyword.trim() + "%";
                ps.setString(2, like);
                ps.setString(3, like);
                ps.setString(4, like);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Object[]{
                        rs.getString("MaSV"),
                        rs.getString("HoTen"),
                        rs.getString("TenLop")
                    });
                }
            }
        }
        return list;
    }

    public static int themVaoLop(String maLopHP, String maSV) throws SQLException {
        String sql = "INSERT INTO ChiTietLopHP (MaLopHP, MaSV) VALUES (?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maLopHP);
            ps.setString(2, maSV);
            return ps.executeUpdate();
        }
    }

    public static boolean daCoDiemDanh(String maLopHP, String maSV) throws SQLException {
        String sql = """
            SELECT 1
            FROM DiemDanh d
            JOIN BuoiHoc b ON b.MaBuoiHoc = d.MaBuoiHoc
            WHERE b.MaLopHP = ? AND d.MaSV = ?
            LIMIT 1
            """;
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maLopHP);
            ps.setString(2, maSV);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public static int goKhoiLop(String maLopHP, String maSV) throws SQLException {
        String sql = "DELETE FROM ChiTietLopHP WHERE MaLopHP = ? AND MaSV = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maLopHP);
            ps.setString(2, maSV);
            return ps.executeUpdate();
        }
    }
}
