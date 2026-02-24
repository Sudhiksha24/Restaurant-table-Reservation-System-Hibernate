package com.kce.util;

import java.sql.*;

public class DBUtil {

    private static final String URL = "jdbc:oracle:thin:@localhost:1521/XEPDB1";
    private static final String USER = "system";
    private static final String PASS = "admin";

    public static Connection getDBConnection() throws Exception {

        Class.forName("oracle.jdbc.driver.OracleDriver");
        Connection con = DriverManager.getConnection(URL, USER, PASS);
        con.setAutoCommit(false);
        return con;
    }
}
