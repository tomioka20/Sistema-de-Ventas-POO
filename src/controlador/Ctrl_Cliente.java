package controlador;

import conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import modelo.Cliente;


public class Ctrl_Cliente {

    // GUARDAR NUEVO CLIENTE 
    public boolean guardar(Cliente objeto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            // No insertamos el idCliente manualmente, se autoincrementa
            PreparedStatement consulta = cn.prepareStatement("INSERT INTO tb_clientes (nombre, apellido, cedula, telefono, direccion, estado) VALUES (?, ?, ?, ?, ?, ?)");
            consulta.setString(1, objeto.getNombre());
            consulta.setString(2, objeto.getApellido());
            consulta.setString(3, objeto.getCedula());
            consulta.setString(4, objeto.getTelefono());
            consulta.setString(5, objeto.getDireccion());
            consulta.setInt(6, objeto.getEstado());

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al guardar cliente: " + e);
        }
        return respuesta;
    }

// CONSULTAR SI EL ID DEL CLIENTE YA EXISTE EN LA BASE DE DATOS
    public boolean existeCliente(String cedula) {
        boolean respuesta = false;
        String sql = "SELECT cedula FROM tb_clientes WHERE cedula = ?";  // Usar parámetros en la consulta
        try {
            Connection cn = Conexion.conectar();
            PreparedStatement consulta = cn.prepareStatement(sql);
            consulta.setString(1, cedula);
            ResultSet rs = consulta.executeQuery();
            while (rs.next()) {
                respuesta = true;
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al consultar cliente: " + e);
        }
        return respuesta;
    }

    // ACTUALIZAR CLIENTE
    public boolean actualizar(Cliente objeto, int idCliente) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            // Usar parámetros en lugar de concatenación para evitar errores
            PreparedStatement consulta = cn.prepareStatement("UPDATE tb_clientes SET nombre = ?, apellido = ?, cedula = ?, telefono = ?, direccion = ?, estado = ? WHERE idCliente = ?");
            consulta.setString(1, objeto.getNombre());
            consulta.setString(2, objeto.getApellido());
            consulta.setString(3, objeto.getCedula());
            consulta.setString(4, objeto.getTelefono());
            consulta.setString(5, objeto.getDireccion());
            consulta.setInt(6, objeto.getEstado());
            consulta.setInt(7, idCliente);  // Agregar idCliente como parámetro

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al actualizar cliente: " + e);
        }
        return respuesta;
    }

    // METODO PARA ELIMINAR CLIENTEN
    public boolean eliminar(int idCliente) {
    boolean respuesta = false;
    Connection cn = null;  
    PreparedStatement consulta = null;

    try {
        // Establecer la conexión a la base de datos
        cn = Conexion.conectar();

        // Usar parámetros en lugar de concatenación para evitar errores y vulnerabilidades (SQL injection)
        consulta = cn.prepareStatement("DELETE FROM tb_clientes WHERE idCliente = ?");
        consulta.setInt(1, idCliente);  // Agregar idCliente como parámetro

        // Ejecutar la consulta y verificar si se eliminó algún registro
        if (consulta.executeUpdate() > 0) {
            respuesta = true;  // Si se elimina al menos una fila, devolver true
        }
    } catch (SQLException e) {
        System.out.println("Error al eliminar cliente: " + e);
    } finally {
        // Asegurar que los recursos se liberen adecuadamente
        try {
            if (consulta != null) {
                consulta.close();
            }
            if (cn != null) {
                cn.close();
            }
        } catch (SQLException e) {
            System.out.println("Error al cerrar los recursos: " + e);
        }
    }

    return respuesta;
}


}
