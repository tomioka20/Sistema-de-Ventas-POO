package controlador;

import conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import modelo.Producto;

public class Ctrl_Producto {
    

    public boolean guardar(Producto objeto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
          
            String sql = "INSERT INTO tb_producto (nombre, cantidad, precio, descripcion, porcentajeIva, idCategoria, estado) " +
                         "VALUES (?, ?, ?, ?, ?, ?, ?) RETURNING idProducto";
            PreparedStatement consulta = cn.prepareStatement(sql);
            consulta.setString(1, objeto.getNombre());
            consulta.setInt(2, objeto.getCantidad());
            consulta.setDouble(3, objeto.getPrecio());
            consulta.setString(4, objeto.getDescripcion());
            consulta.setInt(5, objeto.getPorcentajeIva());
            consulta.setInt(6, objeto.getIdCategoria());
            consulta.setInt(7, objeto.getEstado());

            ResultSet rs = consulta.executeQuery();
            if (rs.next()) {
                objeto.setIdProducto(rs.getInt("idProducto"));
                respuesta = true;
            }

            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al guardar producto: " + e);
        }

        return respuesta;
    }

    // CONSULTAR SI EL PRODUCTO ESTA REGISTRADO 
    public boolean existeProducto(String producto) {
        boolean respuesta = false;
        String sql = "SELECT nombre FROM tb_producto WHERE nombre = ?";

        try {
            Connection cn = Conexion.conectar();
            PreparedStatement consulta = cn.prepareStatement(sql);
            consulta.setString(1, producto);
            ResultSet rs = consulta.executeQuery();
            if (rs.next()) {
                respuesta = true;
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar producto: " + e);
        }

        return respuesta;
    }
    // METODO PARA GUARDAR PRODUCTO 
    
    public boolean actualizar(Producto objeto, int idProducto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            String sql = "UPDATE tb_producto SET nombre=?, cantidad=?, precio=?, descripcion=?, porcentajeIva=?, idCategoria=?, estado=? WHERE idProducto=?";
            PreparedStatement consulta = cn.prepareStatement(sql);
            consulta.setString(1, objeto.getNombre());
            consulta.setInt(2, objeto.getCantidad());
            consulta.setDouble(3, objeto.getPrecio());
            consulta.setString(4, objeto.getDescripcion());
            consulta.setInt(5, objeto.getPorcentajeIva());
            consulta.setInt(6, objeto.getIdCategoria());
            consulta.setInt(7, objeto.getEstado());
            consulta.setInt(8, idProducto);

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al actualizar producto: " + e);
        }

        return respuesta;
    }
    
    // METODO PARA ELIMINAR UN PRODUCTO 
    public boolean eliminar(int idProducto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            String sql = "DELETE FROM tb_producto WHERE idProducto=?";
            PreparedStatement consulta = cn.prepareStatement(sql);
            consulta.setInt(1, idProducto);
            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al eliminar producto: " + e);
        }

        return respuesta;
    }
    
   // METODO PARA ACTUALIZAR EL STOCK
    public boolean actualizarStock(Producto objeto, int idProducto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            String sql = "UPDATE tb_producto SET cantidad=? WHERE idProducto=?";
            PreparedStatement consulta = cn.prepareStatement(sql);
            consulta.setInt(1, objeto.getCantidad());
            consulta.setInt(2, idProducto);

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al actualizar stock del producto: " + e);
        }
        
        return respuesta;
    }
}
