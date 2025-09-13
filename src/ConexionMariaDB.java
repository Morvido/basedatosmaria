import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionMariaDB {

    private static final String URL = "jdbc:mariadb://127.0.0.1:3306/mysql";

    private static final String USUARIO = "root";
    private static final String CONTRASEÑA = "root"; // según HeidiSQL

    public static Connection getConexion() {
        try {
            return DriverManager.getConnection(URL, USUARIO, CONTRASEÑA);
        } catch (SQLException e) {
            System.out.println("EXISTE UN ERROR EN LA CONEXION " + e.getMessage());
            return null;
        }
    }
}

