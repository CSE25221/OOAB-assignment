package com.bank.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL =
            "jdbc:sqlserver://localhost:1433;databaseName=BankSystemDB;encrypt=true;trustServerCertificate=true;";

    // Use SQL Server login credentials if not using integrated/Windows auth
    private static final String USERNAME = "sa";
    private static final String PASSWORD = "YourStrongPassword123";

    private DatabaseConnection() {
        // Prevent instantiation of utility class
    }

    public static Connection getConnection() throws SQLException {
        // For SQL Server authentication:
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);

        // If using Windows / integrated authentication on Windows with sqljdbc_auth.dll:
        // return DriverManager.getConnection(URL + "integratedSecurity=true;");
    }
}