package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** DBUtil - Maneja la conexión a MySQL */
public class DBUtil {

    private static final String URL =
            "jdbc:mysql://localhost:3306/gimnasio?serverTimezone=UTC";

    private static final String USER = "root";
    private static final String PASSWORD = "";

    /** Devuelve una conexión lista para usar */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}