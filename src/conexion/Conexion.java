package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    // Método para conectar a PostgreSQL
    public static Connection conectar() {
        // ✅ URL JDBC completa (con puerto y nombre de base de datos)
        String url = "jdbc:postgresql://technova.c5ioaua00eij.us-east-2.rds.amazonaws.com:5432/technova";
        String usuario = "postgres";   // Usuario de PostgreSQL
        String password = "tech2020";  // Contraseña del usuario

        try {
            Connection cn = DriverManager.getConnection(url, usuario, password);
            System.out.println("✅ Conexión exitosa a la base de datos TECHNOVA");
            return cn;
        } catch (SQLException e) {
            System.out.println("❌ Error en la conexión: " + e.getMessage());
            return null;
        }
    }
}
