package co.istad.program.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConfig {
    private static Connection connection;

    public static Connection getInstance () {
        return connection;
    }

    public static void getConnection() {
        if ( connection == null) {
            try {
                // Step 1: Load driver
                Class.forName("org.postgresql.Driver");

                // Step 2: Establish connection
                String url = "jdbc:postgresql://localhost:5432/a01_a1";
                String user = "postgres";
                String password = "qwer";

                connection = DriverManager.getConnection(url, user, password);
            } catch (ClassNotFoundException e) {
                System.out.println("class not found: " + e.getMessage());
            } catch (SQLException e) {
                System.out.println("SQL error: " + e.getMessage());
            }
        } else {
            System.out.println("Connection already initialized");
        }

    }
}

