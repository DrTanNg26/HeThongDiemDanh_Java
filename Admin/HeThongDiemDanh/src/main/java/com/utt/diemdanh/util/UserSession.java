/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.utt.diemdanh.util;

/**
 *
 * @author Admin
 */
public class UserSession {
    public static String tenDangNhap;
    public static String hoTen;
    public static String vaiTro;

    public static boolean laAdmin() {
        return "Admin".equalsIgnoreCase(vaiTro);
    } 
    public static boolean laGiangVien() {
        return "GiangVien".equalsIgnoreCase(vaiTro);
    }
    public static boolean laSinhVien(){
        return "SinhVien".equalsIgnoreCase(vaiTro);
    }

    public static void clear(){
        tenDangNhap = null;
        hoTen = null;
        vaiTro = null;
    }   
}
