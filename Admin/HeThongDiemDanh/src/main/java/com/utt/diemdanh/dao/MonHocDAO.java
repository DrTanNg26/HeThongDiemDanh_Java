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
import com.utt.diemdanh.model.MonHoc;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MonHocDAO {

    public static List<MonHoc> layDanhSach() throws SQLException {
        List<MonHoc> list = new ArrayList<>();
        String sql = "SELECT MaMon, TenMon, SoTinChi FROM MonHoc ORDER BY MaMon";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new MonHoc(
                    rs.getString("MaMon"),
                    rs.getString("TenMon"),
                    rs.getInt("SoTinChi")
                ));
            }
        }
        return list;
    }

    public static boolean tonTai(String maMon) throws SQLException {
        String sql = "SELECT 1 FROM MonHoc WHERE MaMon = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maMon);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public static int them(String maMon, String tenMon, int soTinChi) throws SQLException {
        String sql = "INSERT INTO MonHoc (MaMon, TenMon, SoTinChi) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maMon);
            ps.setString(2, tenMon);
            ps.setInt(3, soTinChi);
            return ps.executeUpdate();
        }
    }

    public static int sua(String maMon, String tenMon, int soTinChi) throws SQLException {
        String sql = "UPDATE MonHoc SET TenMon = ?, SoTinChi = ? WHERE MaMon = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tenMon);
            ps.setInt(2, soTinChi);
            ps.setString(3, maMon);
            return ps.executeUpdate();
        }
    }

    public static boolean hasDependencies(String maMon) throws SQLException {
        String sql = "SELECT COUNT(*) AS Tong FROM LopHocPhan WHERE MaMon = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maMon);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt("Tong") > 0;
            }
        }
    }

    public static int xoa(String maMon) throws SQLException {
        String sql = "DELETE FROM MonHoc WHERE MaMon = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maMon);
            return ps.executeUpdate();
        }
    }
}
