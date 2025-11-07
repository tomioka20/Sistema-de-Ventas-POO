package controlador;

import conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import modelo.Categoria;
import extras.Estado;
import extras.OperacionesCRUD;

public abstract class Ctrl_Categoria implements OperacionesCRUD<Categoria> {

    @Override
    public boolean guardar(Categoria objeto) {
        boolean respuesta = false;
        String sql = "INSERT INTO tb_categoria (descripcion, estado) VALUES (?, ?)";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement consulta = cn.prepareStatement(sql)) {
            consulta.setString(1, objeto.getDescripcion());
            consulta.setInt(2, objeto.getEstado().getValor());  // Usamos el enum Estado

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
        } catch (SQLException e) {
            System.out.println("Error al guardar categoría: " + e);
        }
        return respuesta;
    }

    @Override
    public boolean actualizar(Categoria objeto, int idCategoria) {
        boolean respuesta = false;
        String sql = "UPDATE tb_categoria SET descripcion = ?, estado = ? WHERE idCategoria = ?";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement consulta = cn.prepareStatement(sql)) {
            consulta.setString(1, objeto.getDescripcion());
            consulta.setInt(2, objeto.getEstado().getValor());  // Usamos el enum Estado
            consulta.setInt(3, idCategoria);

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
        } catch (SQLException e) {
            System.out.println("Error al actualizar categoría: " + e);
        }
        return respuesta;
    }

    @Override
    public boolean eliminar(int idCategoria) {
        boolean respuesta = false;
        String sql = "DELETE FROM tb_categoria WHERE idCategoria = ?";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement consulta = cn.prepareStatement(sql)) {
            consulta.setInt(1, idCategoria);

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
        } catch (SQLException e) {
            System.out.println("Error al eliminar categoría: " + e);
        }
        return respuesta;
    }

    public boolean existeCategoria(String categoria) {
        boolean respuesta = false;
        String sql = "SELECT descripcion FROM tb_categoria WHERE descripcion = ?";

        try (Connection cn = Conexion.conectar(); 
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, categoria);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                respuesta = true;
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar categoría: " + e);
        }
        return respuesta;
    }
}
