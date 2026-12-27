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
import java.util.ArrayList;
import java.util.List;

public class TaiKhoanDAO {
    public static List<TaiKhoan> layDanhSach(String keyword, String vaiTro, String trangThai) throws SQLException {
        List<TaiKhoan> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder("""
            SELECT t.TenDangNhap, t.VaiTro, t.TrangThai,
                   COALESCE(a.HoTen, g.HoTen, s.HoTen, t.TenDangNhap) AS HoTen,
                   COALESCE(a.Email, g.Email, s.Email, '') AS Email
            FROM TaiKhoan t
            LEFT JOIN Admin a     ON a.MaAD = t.TenDangNhap
            LEFT JOIN GiangVien g ON g.MaGV = t.TenDangNhap
            LEFT JOIN SinhVien s  ON s.MaSV = t.TenDangNhap
            WHERE 1=1
            """);
        List<Object> params = new ArrayList<>();

        if (keyword != null && !keyword.trim().isEmpty()) {
            sql.append(" AND (t.TenDangNhap LIKE ? OR COALESCE(a.HoTen, g.HoTen, s.HoTen, '') LIKE ?)");
            String like = "%" + keyword.trim() + "%";
            params.add(like);
            params.add(like);
        }
        if (vaiTro != null && !"Tất cả".equals(vaiTro)) {
            sql.append(" AND t.VaiTro = ?");
            params.add(vaiTro);
        }
        if (trangThai != null && !"Tất cả".equals(trangThai)) {
            sql.append(" AND t.TrangThai = ?");
            params.add(trangThai);
        }
        sql.append(" ORDER BY t.VaiTro, t.TenDangNhap");

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new TaiKhoan(
                        rs.getString("TenDangNhap"),
                        rs.getString("HoTen"),
                        rs.getString("VaiTro"),
                        rs.getString("TrangThai"),
                        rs.getString("Email")
                    ));
                }
            }
        }
        return list;
    }

    public static boolean tonTai(String tenDangNhap) throws SQLException {
        String sql = "SELECT 1 FROM TaiKhoan WHERE TenDangNhap = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tenDangNhap);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public static int thayDoiTrangThai(String tenDangNhap, String trangThaiMoi) throws SQLException {
        String sql = "UPDATE TaiKhoan SET TrangThai = ? WHERE TenDangNhap = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, trangThaiMoi);
            ps.setString(2, tenDangNhap);
            return ps.executeUpdate();
        }
    }

    public static int datLaiMatKhau(String tenDangNhap, String matKhauHash) throws SQLException {
        String sql = "UPDATE TaiKhoan SET MatKhau = ? WHERE TenDangNhap = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, matKhauHash);
            ps.setString(2, tenDangNhap);
            return ps.executeUpdate();
        }
    }

    public static TaiKhoan layChiTiet(String tenDangNhap) throws SQLException {
        TaiKhoan tk = layTheoTen(tenDangNhap);
        if (tk == null) return null;

        try (Connection conn = DatabaseConnection.getConnection()) {
            if ("SinhVien".equalsIgnoreCase(tk.getVaiTro())) {
                String sql = "SELECT NgaySinh, SoCCCD, MaLop, MaKhoa FROM SinhVien WHERE MaSV = ?";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, tenDangNhap);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) {
                            tk.setNgaySinh(rs.getDate("NgaySinh").toString());
                            tk.setSoCCCD(rs.getString("SoCCCD"));
                            tk.setMaLop(rs.getString("MaLop"));
                            tk.setMaKhoa(rs.getString("MaKhoa"));
                        }
                    }
                }
            } else if ("GiangVien".equalsIgnoreCase(tk.getVaiTro())) {
                String sql = "SELECT HocHamHocVi, MaKhoa FROM GiangVien WHERE MaGV = ?";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, tenDangNhap);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) {
                            tk.setHocHamHocVi(rs.getString("HocHamHocVi"));
                            tk.setMaKhoa(rs.getString("MaKhoa"));
                        }
                    }
                }
            }
        }
        return tk;
    }
    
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
