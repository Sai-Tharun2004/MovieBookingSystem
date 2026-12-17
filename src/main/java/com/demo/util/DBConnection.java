package com.demo.util;

import java.sql.*;

public final class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3307/movie_booking_db";
    private static final String USER = "root";
    private static final String PASSWORD = "#Tharun55555";

    private DBConnection() {}
    static {
        try { Class.forName("com.mysql.cj.jdbc.Driver"); }
        catch (ClassNotFoundException e) { throw new ExceptionInInitializerError(e); }
    }
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
