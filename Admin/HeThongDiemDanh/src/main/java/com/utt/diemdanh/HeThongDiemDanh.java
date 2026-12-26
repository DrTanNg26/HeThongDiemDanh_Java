/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.utt.diemdanh;

import java.net.ConnectException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.function.Predicate;

import com.utt.diemdanh.config.DatabaseConnection;

/**
 *
 * @author Admin
 */
public class HeThongDiemDanh {
 
    public static void main(String[] args) {
        String sql = "SELECT COUNT(*)  FROM Khoa ";
        try (Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery()){
            if (rs.next()){
                System.out.println("Ket noi MySQL thanh cong! So Khoa: " + rs.getInt(1));
            }
        } catch (Exception e){
            System.out.println("Lỗi kết nối: " + e.getMessage());
            e.printStackTrace();
        }
    }

}
