/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.utt.diemdanh.model;

/**
 *
 * @author Admin
 */

public class TaiKhoan {
    private String tenDangNhap; 
    private String matKhau;
    private String hoTen;
    private String vaiTro;
    private String trangThai;
    private String email;
    private String ngaySinh;
    private String soCCCD;
    private String maLop;
    private String maKhoa;
    private String hocHamHocVi;

    public TaiKhoan() {}

    public TaiKhoan(String tenDangNhap, String hoTen, String vaiTro, String trangThai, String email){
        this.tenDangNhap = tenDangNhap;
        this.hoTen = hoTen;
        this.vaiTro = vaiTro;
        this.trangThai = trangThai;
        this.email = email;
    }

    public String getTenDangNhap() { return tenDangNhap; }
    public void setTenDangNhap(String tenDangNhap) { this.tenDangNhap = tenDangNhap; }

    public String getMatKhau() { return matKhau; }
    public void setMatKhau(String matKhau) { this.matKhau = matKhau; }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public String getVaiTro() { return vaiTro; }
    public void setVaiTro(String vaiTro) { this.vaiTro = vaiTro; }

    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getNgaySinh() { return ngaySinh; }
    public void setNgaySinh(String ngaySinh) { this.ngaySinh = ngaySinh; }
    
    public String getSoCCCD() { return soCCCD; }
    public void setSoCCCD(String soCCCD) { this.soCCCD = soCCCD; }
    
    public String getMaLop() { return maLop; }
    public void setMaLop(String maLop) { this.maLop = maLop; }
    
    public String getMaKhoa() { return maKhoa; }
    public void setMaKhoa(String maKhoa) { this.maKhoa = maKhoa; }
    
    public String getHocHamHocVi() { return hocHamHocVi; }
    public void setHocHamHocVi(String hocHamHocVi) { this.hocHamHocVi = hocHamHocVi; }
    
    @Override
    public String toString() {
        return tenDangNhap + " - " + hoTen;
    }
}
