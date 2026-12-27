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
import com.utt.diemdanh.model.Khoa;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KhoaDAO {

    public static List<Khoa> layDanhSach() throws SQLException {
        List<Khoa> list = new ArrayList<>();
        String sql = "SELECT MaKhoa, TenKhoa FROM Khoa ORDER BY MaKhoa";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Khoa(rs.getString("MaKhoa"), rs.getString("TenKhoa")));
            }
        }
        return list;
    }

    public static boolean tonTai(String maKhoa) throws SQLException {
        String sql = "SELECT 1 FROM Khoa WHERE MaKhoa = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maKhoa);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public static int them(String maKhoa, String tenKhoa) throws SQLException {
        String sql = "INSERT INTO Khoa (MaKhoa, TenKhoa) VALUES (?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maKhoa);
            ps.setString(2, tenKhoa);
            return ps.executeUpdate();
        }
    }

    public static int sua(String maKhoa, String tenKhoa) throws SQLException {
        String sql = "UPDATE Khoa SET TenKhoa = ? WHERE MaKhoa = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tenKhoa);
            ps.setString(2, maKhoa);
            return ps.executeUpdate();
        }
    }

    public static boolean hasDependencies(String maKhoa) throws SQLException {
        String sql = """
            SELECT (SELECT COUNT(*) FROM LopHanhChinh WHERE MaKhoa = ?)
                 + (SELECT COUNT(*) FROM GiangVien    WHERE MaKhoa = ?)
                 + (SELECT COUNT(*) FROM SinhVien     WHERE MaKhoa = ?) AS Tong
            """;
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maKhoa);
            ps.setString(2, maKhoa);
            ps.setString(3, maKhoa);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt("Tong") > 0;
            }
        }
    }

    public static int xoa(String maKhoa) throws SQLException {
        String sql = "DELETE FROM Khoa WHERE MaKhoa = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maKhoa);
            return ps.executeUpdate();
        }
    }
}