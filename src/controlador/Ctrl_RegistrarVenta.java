package controlador;

import conexion.Conexion;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import modelo.CabeceraVenta;
import modelo.DetalleVenta;

public class Ctrl_RegistrarVenta {

    //último id de la cabecera
    public static int idCabeceraRegistrada;

    // METODO PARA GUARDAR CABECERADEVENTA
    public boolean guardar(CabeceraVenta objeto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            // Modificado: ya no se pasa el idCabeceraVenta en la inserción
            PreparedStatement consulta = cn.prepareStatement(
                    "insert into tb_cabecera_venta (idCliente, valorPagar, fechaVenta, estado) values(?,?,?,?)",
                    Statement.RETURN_GENERATED_KEYS);

            consulta.setInt(1, objeto.getIdCliente());
            consulta.setDouble(2, objeto.getValorPagar());

            // Convertir el String fechaVenta a java.sql.Date
            Date fecha = Date.valueOf(objeto.getFechaVenta());  // Convierte la cadena a Date
            consulta.setDate(3, fecha);

            consulta.setInt(4, objeto.getEstado());

            if (consulta.executeUpdate() > 0) {
                // Obtener el ID generado automáticamente
                ResultSet rs = consulta.getGeneratedKeys();
                if (rs.next()) {
                    idCabeceraRegistrada = rs.getInt(1); 
                    respuesta = true;
                }
            }

            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al guardar cabecera de venta: " + e.getMessage());
            e.printStackTrace();
        }
        return respuesta;
    }


    public boolean guardarDetalle(DetalleVenta objeto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            // Modificado: no se incluye el idDetalleVenta en la inserción
            PreparedStatement consulta = cn.prepareStatement(
                    "insert into tb_detalle_venta (idCabeceraVenta, idProducto, cantidad, precioUnitario, subTotal, iva, totalPagar, estado) values(?,?,?,?,?,?,?,?)");

            // Ajustar los valores de los parámetros
            consulta.setInt(1, idCabeceraRegistrada);
            consulta.setInt(2, objeto.getIdProducto());
            consulta.setInt(3, objeto.getCantidad());
            consulta.setDouble(4, objeto.getPrecioUnitario());
            consulta.setDouble(5, objeto.getSubTotal());
            consulta.setDouble(6, objeto.getIva());
            consulta.setDouble(7, objeto.getTotalPagar());
            consulta.setInt(8, objeto.getEstado());

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al guardar detalle de venta: " + e.getMessage());
            e.printStackTrace();
        }
        return respuesta;
    }

    // Método para actualizar una cabecera de venta
    public boolean actualizar(CabeceraVenta objeto, int idCabeceraVenta) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement(
                    "update tb_cabecera_venta set idCliente = ?, estado = ? where idCabeceraVenta = ?");

            consulta.setInt(1, objeto.getIdCliente());
            consulta.setInt(2, objeto.getEstado());
            consulta.setInt(3, idCabeceraVenta);

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al actualizar cabecera de venta: " + e.getMessage());
            e.printStackTrace();
        }
        return respuesta;
    }
}
