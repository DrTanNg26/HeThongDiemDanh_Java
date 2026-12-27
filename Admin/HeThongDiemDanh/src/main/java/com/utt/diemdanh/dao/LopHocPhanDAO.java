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
import com.utt.diemdanh.model.LopHocPhan;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LopHocPhanDAO {

    public static List<LopHocPhan> layDanhSach(String namHocLoc) throws SQLException {
        List<LopHocPhan> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder("""
            SELECT l.MaLopHP, l.TenLopHP, l.MaMon, m.TenMon,
                   l.MaGV, g.HoTen AS TenGV, l.PhongHoc, l.NamHoc,
                   COUNT(ct.MaSV) AS SiSo
            FROM LopHocPhan l
            JOIN MonHoc m    ON m.MaMon = l.MaMon
            JOIN GiangVien g ON g.MaGV = l.MaGV
            LEFT JOIN ChiTietLopHP ct ON ct.MaLopHP = l.MaLopHP
            WHERE 1=1
            """);

        boolean coLoc = namHocLoc != null && !"Tất cả".equals(namHocLoc);
        if (coLoc) {
            sql.append(" AND l.NamHoc = ?");
        }
        sql.append(" GROUP BY l.MaLopHP, l.TenLopHP, l.MaMon, m.TenMon, l.MaGV, g.HoTen, l.PhongHoc, l.NamHoc");
        sql.append(" ORDER BY l.NamHoc DESC, l.MaLopHP");

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            if (coLoc) {
                ps.setString(1, namHocLoc);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new LopHocPhan(
                        rs.getString("MaLopHP"),
                        rs.getString("TenLopHP"),
                        rs.getString("MaMon"),
                        rs.getString("TenMon"),
                        rs.getString("MaGV"),
                        rs.getString("TenGV"),
                        rs.getString("PhongHoc"),
                        rs.getString("NamHoc"),
                        rs.getInt("SiSo")
                    ));
                }
            }
        }
        return list;
    }

    public static List<String> layDanhSachNamHoc() throws SQLException {
        List<String> list = new ArrayList<>();
        String sql = "SELECT DISTINCT NamHoc FROM LopHocPhan ORDER BY NamHoc DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(rs.getString("NamHoc"));
            }
        }
        return list;
    }

    public static boolean tonTai(String maLopHP) throws SQLException {
        String sql = "SELECT 1 FROM LopHocPhan WHERE MaLopHP = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maLopHP);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public static int them(String maLopHP, String tenLopHP, String maMon, String maGV,
                           String phongHoc, String namHoc) throws SQLException {
        String sql = "INSERT INTO LopHocPhan (MaLopHP, TenLopHP, MaMon, MaGV, PhongHoc, NamHoc, TongSoBuoi) VALUES (?, ?, ?, ?, ?, ?, 0)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maLopHP);
            ps.setString(2, tenLopHP);
            ps.setString(3, maMon);
            ps.setString(4, maGV);
            ps.setString(5, phongHoc);
            ps.setString(6, namHoc);
            return ps.executeUpdate();
        }
    }

    public static int sua(String maLopHP, String tenLopHP, String maMon, String maGV,
                          String phongHoc, String namHoc) throws SQLException {
        String sql = "UPDATE LopHocPhan SET TenLopHP = ?, MaMon = ?, MaGV = ?, PhongHoc = ?, NamHoc = ? WHERE MaLopHP = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tenLopHP);
            ps.setString(2, maMon);
            ps.setString(3, maGV);
            ps.setString(4, phongHoc);
            ps.setString(5, namHoc);
            ps.setString(6, maLopHP);
            return ps.executeUpdate();
        }
    }

    public static boolean hasDependencies(String maLopHP) throws SQLException {
        String sql = """
            SELECT (SELECT COUNT(*) FROM ChiTietLopHP WHERE MaLopHP = ?)
                 + (SELECT COUNT(*) FROM BuoiHoc      WHERE MaLopHP = ?) AS Tong
            """;
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maLopHP);
            ps.setString(2, maLopHP);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt("Tong") > 0;
            }
        }
    }

    public static int xoa(String maLopHP) throws SQLException {
        String sql = "DELETE FROM LopHocPhan WHERE MaLopHP = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maLopHP);
            return ps.executeUpdate();
        }
    }
}
