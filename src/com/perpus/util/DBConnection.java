package com.perpus.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // Sesuai instruksi: static final variable
    private static final String URL = "jdbc:mysql://localhost:3306/db_perpus";
    private static final String USER = "root"; // Default XAMPP
    private static final String PASS = "";     // Default XAMPP kosong

    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Register driver (opsional di java baru, tapi bagus untuk memastikan)
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Koneksi Berhasil!");
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("Koneksi Gagal : " + e.getMessage());
        }
        return conn;
    }
}