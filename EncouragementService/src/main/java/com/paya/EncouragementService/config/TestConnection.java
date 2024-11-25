package com.paya.EncouragementService.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class TestConnection {
    public static void main(String[] args) {
        // URL اتصال به پایگاه داده SQL Server
        String url = "jdbc:sqlserver://localhost:1433;databaseName=dbEncouragementService;encrypt=true;trustServerCertificate=true";
        String user = "sa";  // نام کاربری دیتابیس
        String password = "123";  // رمز عبور دیتابیس

        // تلاش برای برقراری اتصال
        try (Connection connection = DriverManager.getConnection(url, user, password)) {
            System.out.println("Connection successful!");
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Connection failed!");
        }
    }
}
