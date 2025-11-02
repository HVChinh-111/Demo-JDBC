package com.example.demo.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    public static Connection getConnection() throws SQLException {
        String URL = "jdbc:mysql://localhost:3306/quanlynhahang";
        String USER = "root";
        String PASSWORD = "123456";
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}


