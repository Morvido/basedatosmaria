import java.sql.Connection;

public class Main {
    public static void main(String[] args) {
        Connection conexion = ConexionMariaDB.getConexion();

        if (conexion != null) {
            System.out.println("TE HAZ CONECTADO EXITOSAMENTE!");
        } else {
            System.out.println("ERROR NO SE HA PODIDO CONECTAR");
        }
    }
}
