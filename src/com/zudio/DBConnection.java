package com.zudio;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/zudio?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";          // Your MySQL username
    private static final String PASSWORD = "abhi";      // Your MySQL password

    private static Connection connection;

    public static Connection getConnection() {
        try {
            if(connection == null || connection.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        return connection;
    }

    // Test connection
    public static void main(String[] args) {
        if(getConnection() != null) System.out.println("Connected to DB!");
    }
}
