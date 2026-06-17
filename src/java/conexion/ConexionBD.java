package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    public static Connection conectar() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("No se encontró el driver JDBC", e);
        }
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/inventario?useSSL=false&serverTimezone=UTC",
            "root",
            ""
        );
    }
}
