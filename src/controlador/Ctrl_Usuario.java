package controlador;

import conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import modelo.Usuario;

public class Ctrl_Usuario {

 // GUARDAR USUARIOS
    public boolean guardar(Usuario objeto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            // Insert sin especificar el ID (autogenerado)
            PreparedStatement consulta = cn.prepareStatement(
                "INSERT INTO tb_usuario (nombre, apellido, usuario, password, telefono, estado) VALUES (?, ?, ?, ?, ?, ?)"
            );
            consulta.setString(1, objeto.getNombre());
            consulta.setString(2, objeto.getApellido());
            consulta.setString(3, objeto.getUsuario());
            consulta.setString(4, objeto.getPassword());
            consulta.setString(5, objeto.getTelefono());
            consulta.setInt(6, objeto.getEstado());
            
            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al guardar usuario: " + e);
        }
        return respuesta;
    }

    // CONSULTAR SI EL USUARIO YA ESTA REGISTRADO
    public boolean existeUsuario(String usuario) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            String sql = "SELECT usuario FROM tb_usuario WHERE usuario = ?";
            PreparedStatement consulta = cn.prepareStatement(sql);
            consulta.setString(1, usuario);
            ResultSet rs = consulta.executeQuery();
            if (rs.next()) {
                respuesta = true;
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al consultar usuario: " + e);
        }
        return respuesta;
    }

  // LOGEAR EL USUARIO
    public boolean loginUser(Usuario objeto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            String sql = "SELECT usuario, password FROM tb_usuario WHERE usuario = ? AND password = ?";
            PreparedStatement consulta = cn.prepareStatement(sql);
            consulta.setString(1, objeto.getUsuario());
            consulta.setString(2, objeto.getPassword());
            ResultSet rs = consulta.executeQuery();
            if (rs.next()) {
                respuesta = true;
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al iniciar sesión: " + e);
            JOptionPane.showMessageDialog(null, "Error al iniciar sesión");
        }
        return respuesta;
    }

    // ACTUALIZAR EL USUARIO
    public boolean actualizar(Usuario objeto, int idUsuario) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            String sql = "UPDATE tb_usuario SET nombre = ?, apellido = ?, usuario = ?, password = ?, telefono = ?, estado = ? WHERE idusuario = ?";
            PreparedStatement consulta = cn.prepareStatement(sql);
            consulta.setString(1, objeto.getNombre());
            consulta.setString(2, objeto.getApellido());
            consulta.setString(3, objeto.getUsuario());
            consulta.setString(4, objeto.getPassword());
            consulta.setString(5, objeto.getTelefono());
            consulta.setInt(6, objeto.getEstado());
            consulta.setInt(7, idUsuario);

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al actualizar usuario: " + e);
        }
        return respuesta;
    }

    // ELIMINAR EL USUARIO
    public boolean eliminar(int idUsuario) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            String sql = "DELETE FROM tb_usuario WHERE idusuario = ?";
            PreparedStatement consulta = cn.prepareStatement(sql);
            consulta.setInt(1, idUsuario);

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al eliminar usuario: " + e);
        }
        return respuesta;
    }
}
