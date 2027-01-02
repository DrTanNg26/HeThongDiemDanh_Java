/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.utt.diemdanh.util;

/**
 *
 * @author Admin
 */

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public class PasswordHelper {
    public static String hashSHA256(String input) {
        if (input == null ) {
            throw new IllegalArgumentException("Chuỗi mật khẩu không được null!");
        }
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(input.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(bytes);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("Không hỗ trợ SHA-256", e);
        }
    }
    public static boolean kiemTra(String matKhauNhap, String matKhauLuu){
        if (matKhauNhap == null || matKhauLuu == null) return false;
        String hash = hashSHA256(matKhauNhap);
        return hash.equalsIgnoreCase(matKhauLuu);
    }
}
