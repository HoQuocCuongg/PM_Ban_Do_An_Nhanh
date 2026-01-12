package database;


import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseHelper {

    private static final String URL =
            "jdbc:mysql://localhost:3306/db_quanlynhanvien_v2?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "";

    public static Connection getDBConnect() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception e) {
            System.out.println("CONNECT ERROR: " + e);
            return null;
        }
    }
}
