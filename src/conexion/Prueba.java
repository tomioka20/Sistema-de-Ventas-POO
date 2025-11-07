package conexion;

import java.sql.Connection;

public class Prueba {
    public static void main(String[] args) {
        Connection cn = Conexion.conectar();

        if (cn != null) {
            System.out.println("✅ Conexión fue establecida correctamente.");
            try {
                cn.close();
                System.out.println("🔒 Conexión cerrada.");
            } catch (Exception e) {
                System.out.println("⚠️ Error al cerrar la conexión: " + e.getMessage());
            }
        } else {
            System.out.println("❌ No se pudo establecer la conexión.");
        }
    }
}
