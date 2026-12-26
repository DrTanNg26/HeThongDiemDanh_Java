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
    private static String url;
    private static String user;
    private static String password; 

    static {
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream(CONFIG_FILE)) {
            props.load(fis);
            url = props.getProperty("db.url");
            user = props.getProperty("db.user");
            password = props.getProperty("db.password");
        } catch (IOException e ){
            throw new RuntimeException("Khong doc duoc file " + CONFIG_FILE + "; " + e.getMessage(), e);
        }
    }
        public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }  
}

