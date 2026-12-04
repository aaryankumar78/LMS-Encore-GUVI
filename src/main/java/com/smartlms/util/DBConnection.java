package com.smartlms.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DBConnection {
    private DBConnection() {}

    public static Connection getConnection() throws SQLException {
        String url = System.getenv().getOrDefault(
            "SMART_LMS_DB_URL",
            "jdbc:mysql://localhost:3306/smart_lms?serverTimezone=UTC"
        );
        String user = System.getenv().getOrDefault("SMART_LMS_DB_USER", "root");
        String password = System.getenv().getOrDefault("SMART_LMS_DB_PASSWORD", "");
        return DriverManager.getConnection(url, user, password);
    }
}
