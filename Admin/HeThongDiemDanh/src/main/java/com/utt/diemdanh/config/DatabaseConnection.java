/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.utt.diemdanh.config;

/**
 *
 * @author Admin
 */

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseConnection {
    private static final String CONFIG_FILE = "db.properties";
    private static final String url;
    private static final String user;
    private static final String password;

    static {
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream(CONFIG_FILE)) {
            props.load(fis);
        } catch (IOException e) {
            throw new IllegalStateException(
                "Không đọc được file " + CONFIG_FILE
                + " (hãy copy từ db.properties.example). Lỗi: " + e.getMessage(), e);
        }

        url = props.getProperty("db.url");
        user = props.getProperty("db.user");
        password = props.getProperty("db.password", "");

        if (url == null || url.isBlank() || user == null || user.isBlank()) {
            throw new IllegalStateException(
                "Thiếu cấu hình db.url hoặc db.user trong " + CONFIG_FILE);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }
}