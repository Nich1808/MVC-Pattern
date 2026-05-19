package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataConnectionConfigure {

    private static final String username = "postgres";
    private static final String password = "180805";
    private static final String url = "jdbc:postgresql://localhost:5432/user_db";


    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                    url,
                    username,
                    password
            );

        } catch (Exception exception) {
            System.out.println("Database connection failed: " + exception.getMessage());
        } return null;
    }
}