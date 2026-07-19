package conexion;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    private static final String URL =
            "jdbc:mysql://localhost:3306/crudjsp";

    private static final String USER = "root";
    private static final String PASSWORD = "1234R";

    public static Connection getConexion() {
        Connection con = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    URL, USER, PASSWORD);

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }

        return con;
    }
}