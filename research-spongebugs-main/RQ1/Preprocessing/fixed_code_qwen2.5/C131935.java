package com.sorald;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class C131935 {
    private final static String db_url = "jdbc:mysql://localhost:3306/oyutan/";

    private C131935() {
        // Private constructor
    }

    public static void main(String[] args) throws SQLException {
        Connection conn = DriverManager.getConnection(db_url);
        // Your code here
    }
}