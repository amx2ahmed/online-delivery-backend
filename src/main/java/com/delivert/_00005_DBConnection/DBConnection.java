package com.delivert._00005_DBConnection;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/online_del";
    private static final String USER = "root";
    private static final String PASSWORD = "admin";

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("DB Connected ✅");

            return conn;

        } catch (Exception e) {
            System.out.println("DB Connection Failed ❌");
            e.printStackTrace();
            return null;
        }
    }
}