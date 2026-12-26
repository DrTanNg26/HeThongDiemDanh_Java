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

public class PasswordHelper {
    public static String hashSHA256(String input) {
        if (input == null ) return "";
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(input.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            
            for (byte b : bytes){
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Khong ho tro  SHA 256", e);
        }
    }
    public static boolean kiemTra(String matKhauNhap, String matKhauLuu){
        if (matKhauNhap == null || matKhauLuu == null) return false;
        String hash = hashSHA256(matKhauNhap);
        return hash.equalsIgnoreCase(matKhauLuu) || matKhauNhap.equals(matKhauLuu);
    }
}
