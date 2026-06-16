package com.sorald;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class DatabaseUtil1 {
    private static final String DRIVER = "oracle.jdbc.driver.OracleDriver";
    private static final String URL = "jdbc:oracle:thin:@DIPAK-PC:1521:xe";
    private static final String USERNAME = "system";
    private static final String PASSWORD = "password";

    private DatabaseUtil1() {
        throw new UnsupportedOperationException("This class cannot be instantiated.");
    }
    public static Connection getConnection() throws ClassNotFoundException, SQLException {
        Connection con = null;
        Class.forName(DRIVER);
        con = DriverManager.getConnection(URL, USERNAME, PASSWORD);

        System.out.println(con);
        return con; 
    }

    public static void closePreparedStatement(PreparedStatement pst) throws SQLException {
        if (pst != null) {
            pst.close();
        }
    }

    public static void closeConnection(Connection con) throws SQLException {
        if (con != null) {
            con.close();
        }
    }
}