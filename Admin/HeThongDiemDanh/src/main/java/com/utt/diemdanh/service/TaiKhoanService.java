/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.utt.diemdanh.service;

/**
 *
 * @author Admin
 */

import com.utt.diemdanh.config.DatabaseConnection;
import com.utt.diemdanh.util.PasswordHelper;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TaiKhoanService {

    public static void themTaiKhoan(String vaiTro, String ma, String hoTen, String email,
                                    String matKhauPlain, String trangThai,
                                    String ngaySinh, String soCCCD, String maLop,
                                    String maKhoa, String hocHam) throws SQLException {
        String hash = PasswordHelper.hashSHA256(matKhauPlain);
        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false); // Bắt đầu Transaction
            try {
                try (PreparedStatement ps = conn.prepareStatement(
                        "INSERT INTO TaiKhoan (TenDangNhap, MatKhau, VaiTro, TrangThai) VALUES (?, ?, ?, ?)")) {
                    ps.setString(1, ma);
                    ps.setString(2, hash);
                    ps.setString(3, vaiTro);
                    ps.setString(4, trangThai);
                    ps.executeUpdate();
                }

                if ("Admin".equals(vaiTro)) {
                    try (PreparedStatement ps = conn.prepareStatement(
                            "INSERT INTO Admin (MaAD, HoTen, Email) VALUES (?, ?, ?)")) {
                        ps.setString(1, ma);
                        ps.setString(2, hoTen);
                        ps.setString(3, email);
                        ps.executeUpdate();
                    }
                } else if ("GiangVien".equals(vaiTro)) {
                    try (PreparedStatement ps = conn.prepareStatement(
                            "INSERT INTO GiangVien (MaGV, HoTen, Email, HocHamHocVi, MaKhoa) VALUES (?, ?, ?, ?, ?)")) {
                        ps.setString(1, ma);
                        ps.setString(2, hoTen);
                        ps.setString(3, email);
                        ps.setString(4, hocHam);
                        ps.setString(5, maKhoa);
                        ps.executeUpdate();
                    }
                } else {
                    try (PreparedStatement ps = conn.prepareStatement(
                            "INSERT INTO SinhVien (MaSV, HoTen, Email, NgaySinh, SoCCCD, MaLop, MaKhoa) VALUES (?, ?, ?, ?, ?, ?, ?)")) {
                        ps.setString(1, ma);
                        ps.setString(2, hoTen);
                        ps.setString(3, email);
                        ps.setDate(4, Date.valueOf(ngaySinh));
                        ps.setString(5, soCCCD);
                        ps.setString(6, maLop);
                        ps.setString(7, maKhoa);
                        ps.executeUpdate();
                    }
                }

                conn.commit(); // Cả 2 bảng thành công mới lưu
            } catch (Exception e) {
                conn.rollback(); // Lỗi 1 bảng -> hủy toàn bộ, tránh tài khoản mồ côi
                throw e;
            }
        }
    }

    public static void suaTaiKhoan(String vaiTro, String ma, String hoTen, String email,
                                   String trangThai, String ngaySinh, String soCCCD,
                                   String maLop, String maKhoa, String hocHam) throws SQLException {
        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);
            try {
                try (PreparedStatement ps = conn.prepareStatement(
                        "UPDATE TaiKhoan SET TrangThai = ? WHERE TenDangNhap = ?")) {
                    ps.setString(1, trangThai);
                    ps.setString(2, ma);
                    ps.executeUpdate();
                }

                if ("Admin".equals(vaiTro)) {
                    try (PreparedStatement ps = conn.prepareStatement(
                            "UPDATE Admin SET HoTen = ?, Email = ? WHERE MaAD = ?")) {
                        ps.setString(1, hoTen);
                        ps.setString(2, email);
                        ps.setString(3, ma);
                        ps.executeUpdate();
                    }
                } else if ("GiangVien".equals(vaiTro)) {
                    try (PreparedStatement ps = conn.prepareStatement(
                            "UPDATE GiangVien SET HoTen = ?, Email = ?, HocHamHocVi = ?, MaKhoa = ? WHERE MaGV = ?")) {
                        ps.setString(1, hoTen);
                        ps.setString(2, email);
                        ps.setString(3, hocHam);
                        ps.setString(4, maKhoa);
                        ps.setString(5, ma);
                        ps.executeUpdate();
                    }
                } else {
                    try (PreparedStatement ps = conn.prepareStatement(
                            "UPDATE SinhVien SET HoTen = ?, Email = ?, NgaySinh = ?, SoCCCD = ?, MaLop = ?, MaKhoa = ? WHERE MaSV = ?")) {
                        ps.setString(1, hoTen);
                        ps.setString(2, email);
                        ps.setDate(3, Date.valueOf(ngaySinh));
                        ps.setString(4, soCCCD);
                        ps.setString(5, maLop);
                        ps.setString(6, maKhoa);
                        ps.setString(7, ma);
                        ps.executeUpdate();
                    }
                }

                conn.commit();
            } catch (Exception e) {
                conn.rollback();
                throw e;
            }
        }
    }
}
