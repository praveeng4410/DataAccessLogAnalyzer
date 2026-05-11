package com.loganalyzer;

import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {

        Connection con = DBConnection.getConnection();

        if(con != null) {

            System.out.println("CONNECTED SUCCESSFULLY");

        } else {

            System.out.println("CONNECTION FAILED");
        }
    }
}