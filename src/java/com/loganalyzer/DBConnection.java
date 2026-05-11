package com.loganalyzer;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        Connection con = null;

        try {

            // Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            System.out.println("Driver Loaded");

            // Connect Database
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/logdb",
                    "root",
                    "Praveen@2005");

            System.out.println("Database Connected");

        } catch (Exception e) {

            System.out.println(e);
        }

        return con;
    }
}