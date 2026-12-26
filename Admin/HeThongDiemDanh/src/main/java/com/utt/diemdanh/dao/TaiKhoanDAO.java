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
import com.utt.diemdanh.model.TaiKhoan;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TaiKhoanDAO {

    public static TaiKhoan layTheoTen(String tenDangNhap) throws SQLException {
        String sql = """
            SELECT t.TenDangNhap, t.MatKhau, t.VaiTro, t.TrangThai,
                   COALESCE(a.HoTen, g.HoTen, s.HoTen, t.TenDangNhap) AS HoTen,
                   COALESCE(a.Email, g.Email, s.Email) AS Email
            FROM TaiKhoan t
            LEFT JOIN Admin a     ON a.MaAD = t.TenDangNhap
            LEFT JOIN GiangVien g ON g.MaGV = t.TenDangNhap
            LEFT JOIN SinhVien s  ON s.MaSV = t.TenDangNhap
            WHERE t.TenDangNhap = ?
            """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tenDangNhap);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    TaiKhoan tk = new TaiKhoan();
                    tk.setTenDangNhap(rs.getString("TenDangNhap"));
                    tk.setMatKhau(rs.getString("MatKhau"));
                    tk.setHoTen(rs.getString("HoTen"));
                    tk.setVaiTro(rs.getString("VaiTro"));
                    tk.setTrangThai(rs.getString("TrangThai"));
                    tk.setEmail(rs.getString("Email"));
                    return tk;
                }
            }
        }
        return null;
    }
}
