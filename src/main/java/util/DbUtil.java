package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbUtil {



    private static final String URL = "jdbc:postgresql://localhost:5432/book";
    private static final String USER = "postgres";   // your pg username
    private static final String PASSWORD = "msby";  // your pg password

    public static Connection getConnection() throws SQLException {

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
