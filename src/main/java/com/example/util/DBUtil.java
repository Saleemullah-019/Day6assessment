package com.example.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {

    private static final String URL =
            "jdbc:postgresql://localhost:5432/bugtracker";

    private static final String USER = "postgres";
    private static final String PASSWORD = "Saleemullah2005";

    public static Connection getConnection() {

        Connection conn = null;

        try {
            Class.forName("org.postgresql.Driver");

            conn = DriverManager.getConnection(URL, USER, PASSWORD);

        } catch (Exception e) {
            System.out.println("Database Connection Failed");
            e.printStackTrace();
        }

        return conn;
    }
}