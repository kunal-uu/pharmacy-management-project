package com.pharmacy.config;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConfig {

    public static Connection getConnection() {

        try {
            return DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/pharmacy_db",
                    "root",          // default username
                    "root"           // ⚠️ change if your password is different
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}