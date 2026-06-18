package project1;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBconnection {

    private static final String URL =
            "jdbc:postgresql://localhost:5432/stockdb";

    private static final String USER = "postgres";
    private static final String PASSWORD = "root";

    public static Connection getConnection() {

        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}