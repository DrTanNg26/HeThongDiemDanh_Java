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
import com.utt.diemdanh.model.LopHanhChinh;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LopHanhChinhDAO {

    public static List<LopHanhChinh> layDanhSach() throws SQLException {
        List<LopHanhChinh> list = new ArrayList<>();
        String sql = """
            SELECT l.MaLop, l.TenLop, l.MaKhoa, k.TenKhoa
            FROM LopHanhChinh l
            JOIN Khoa k ON k.MaKhoa = l.MaKhoa
            ORDER BY l.MaLop
            """;
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new LopHanhChinh(
                    rs.getString("MaLop"),
                    rs.getString("TenLop"),
                    rs.getString("MaKhoa"),
                    rs.getString("TenKhoa")
                ));
            }
        }
        return list;
    }

    public static boolean tonTai(String maLop) throws SQLException {
        String sql = "SELECT 1 FROM LopHanhChinh WHERE MaLop = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maLop);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public static int them(String maLop, String tenLop, String maKhoa) throws SQLException {
        String sql = "INSERT INTO LopHanhChinh (MaLop, TenLop, MaKhoa) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maLop);
            ps.setString(2, tenLop);
            ps.setString(3, maKhoa);
            return ps.executeUpdate();
        }
    }

    public static int sua(String maLop, String tenLop, String maKhoa) throws SQLException {
        String sql = "UPDATE LopHanhChinh SET TenLop = ?, MaKhoa = ? WHERE MaLop = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tenLop);
            ps.setString(2, maKhoa);
            ps.setString(3, maLop);
            return ps.executeUpdate();
        }
    }

    public static boolean hasDependencies(String maLop) throws SQLException {
        String sql = "SELECT COUNT(*) AS Tong FROM SinhVien WHERE MaLop = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maLop);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt("Tong") > 0;
            }
        }
    }

    public static int xoa(String maLop) throws SQLException {
        String sql = "DELETE FROM LopHanhChinh WHERE MaLop = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maLop);
            return ps.executeUpdate();
        }
    }
    
    public static List<LopHanhChinh> layTheoKhoa(String maKhoa) throws SQLException {
        List<LopHanhChinh> list = new ArrayList<>();
        String sql = """
            SELECT l.MaLop, l.TenLop, l.MaKhoa, k.TenKhoa
            FROM LopHanhChinh l
            JOIN Khoa k ON k.MaKhoa = l.MaKhoa
            WHERE l.MaKhoa = ?
            ORDER BY l.MaLop
            """;
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maKhoa);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new LopHanhChinh(
                        rs.getString("MaLop"),
                        rs.getString("TenLop"),
                        rs.getString("MaKhoa"),
                        rs.getString("TenKhoa")
                    ));
                }
            }
        }
        return list;
    }
}
