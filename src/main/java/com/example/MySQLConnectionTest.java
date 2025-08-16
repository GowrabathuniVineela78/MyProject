
package com.example;

import java.sql.Connection;
import java.sql.DriverManager;

public class MySQLConnectionTest {
    public static void main(String[] args) {
        String jdbcURL = "jdbc:mysql://localhost:3306/myapp_db?useSSL=false&serverTimezone=UTC";
        String username = "root"; // your username
        String password = "root"; // your password

        try {
            Connection connection = DriverManager.getConnection(jdbcURL, username, password);
            System.out.println("✅ Connected Successfully to MySQL!");
            connection.close();
        } catch (Exception e) {
            System.out.println("❌ Connection Failed!");
            e.printStackTrace();
        }
    }
}
