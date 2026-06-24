package com.pharmacy;

import com.pharmacy.config.DatabaseConfig;
import java.sql.Connection;

public class TestDB {
    public static void main(String[] args) {

        Connection conn = DatabaseConfig.getConnection();

        if (conn != null) {
            System.out.println("✅ DB Connected Successfully");
        } else {
            System.out.println("❌ Connection Failed");
        }
    }
}