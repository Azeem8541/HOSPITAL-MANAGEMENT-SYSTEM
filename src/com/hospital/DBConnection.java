package com.hospital;

import java.sql.*;

public class DBConnection {
    public static Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/hospital";
        String username = "root";
        String password = "sahilakhtar@321";
        return DriverManager.getConnection(url, username, password);
    }
}
