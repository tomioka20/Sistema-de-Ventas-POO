package controlador;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import conexion.Conexion;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.*;
import javax.swing.JOptionPane;

public class Reportes {

    private String getDownloadPath() {
        String home = System.getProperty("user.home");
        return home + "/Downloads/";
    }

    // ✅ Método auxiliar para obtener correctamente la ruta del logo
    private Image getLogo() throws IOException, BadElementException {
        String logoPath = System.getProperty("user.dir") + "/src/img/LOGOT__1.png";
        Image header = Image.getInstance(logoPath);
        header.scaleToFit(150, 160);
        header.setAlignment(Chunk.ALIGN_CENTER);
        return header;
    }

    public void ReportesClientes() {
        Document documento = new Document();
        try {
            String ruta = getDownloadPath() + "reporte_clientes.pdf";
            PdfWriter.getInstance(documento, new FileOutputStream(ruta));

            Image header = getLogo();

            Paragraph parrafo = new Paragraph();
            parrafo.setAlignment(Paragraph.ALIGN_CENTER);
            parrafo.setFont(FontFactory.getFont("Tahoma", 18, Font.BOLD, BaseColor.BLUE));
            parrafo.add("Reporte creado por \n  © Empleado N \n\n");
            parrafo.add("Reporte de Clientes \n\n");

            documento.open();
            documento.add(header);
            documento.add(parrafo);

            PdfPTable tabla = new PdfPTable(5);
            tabla.addCell("Código");
            tabla.addCell("Nombres");
            tabla.addCell("Cédula");
            tabla.addCell("Teléfono");
            tabla.addCell("Dirección");

            try (Connection cn = Conexion.conectar();
                 PreparedStatement pst = cn.prepareStatement(
                    "SELECT idCliente, CONCAT(nombre, ' ', apellido) AS nombres, cedula, telefono, direccion FROM tb_clientes");
                 ResultSet rs = pst.executeQuery()) {

                while (rs.next()) {
                    tabla.addCell(rs.getString(1));
                    tabla.addCell(rs.getString(2));
                    tabla.addCell(rs.getString(3));
                    tabla.addCell(rs.getString(4));
                    tabla.addCell(rs.getString(5));
                }
                documento.add(tabla);

            } catch (SQLException e) {
                System.out.println("Error en la consulta: " + e);
            }

            documento.close();
            JOptionPane.showMessageDialog(null, "Reporte creado en " + ruta);

        } catch (DocumentException | IOException e) {
            System.out.println("Error al crear el documento: " + e);
        }
    }

    public void ReportesProductos() {
        Document documento = new Document();
        try {
            String ruta = getDownloadPath() + "reporte_productos.pdf";
            PdfWriter.getInstance(documento, new FileOutputStream(ruta));

            Image header = getLogo();

            Paragraph parrafo = new Paragraph();
            parrafo.setAlignment(Paragraph.ALIGN_CENTER);
            parrafo.setFont(FontFactory.getFont("Tahoma", 18, Font.BOLD, BaseColor.BLUE));
            parrafo.add("Reporte creado por \n  © Empleado N\n\n");
            parrafo.add("Reporte de Productos \n\n");

            documento.open();
            documento.add(header);
            documento.add(parrafo);

            PdfPTable tabla = new PdfPTable(6);
            tabla.addCell("Código");
            tabla.addCell("Nombre");
            tabla.addCell("Cantidad");
            tabla.addCell("Precio");
            tabla.addCell("Descripción");
            tabla.addCell("Categoría");

            try (Connection cn = Conexion.conectar();
                 PreparedStatement pst = cn.prepareStatement(
                    "SELECT p.idProducto, p.nombre, p.cantidad, p.precio, p.descripcion, c.descripcion " +
                    "FROM tb_producto AS p, tb_categoria AS c WHERE p.idCategoria = c.idCategoria");
                 ResultSet rs = pst.executeQuery()) {

                while (rs.next()) {
                    tabla.addCell(rs.getString(1));
                    tabla.addCell(rs.getString(2));
                    tabla.addCell(rs.getString(3));
                    tabla.addCell(rs.getString(4));
                    tabla.addCell(rs.getString(5));
                    tabla.addCell(rs.getString(6));
                }
                documento.add(tabla);

            } catch (SQLException e) {
                System.out.println("Error en la consulta: " + e);
            }

            documento.close();
            JOptionPane.showMessageDialog(null, "Reporte creado en " + ruta);

        } catch (DocumentException | IOException e) {
            System.out.println("Error al crear el documento: " + e);
        }
    }

    public void ReportesCategorias() {
        Document documento = new Document();
        try {
            String ruta = getDownloadPath() + "reporte_categorias.pdf";
            PdfWriter.getInstance(documento, new FileOutputStream(ruta));

            Image header = getLogo();

            Paragraph parrafo = new Paragraph();
            parrafo.setAlignment(Paragraph.ALIGN_CENTER);
            parrafo.setFont(FontFactory.getFont("Tahoma", 18, Font.BOLD, BaseColor.BLUE));
            parrafo.add("Reporte creado por \n  © Empleado N\n\n");
            parrafo.add("Reporte de Categorías \n\n");

            documento.open();
            documento.add(header);
            documento.add(parrafo);

            PdfPTable tabla = new PdfPTable(2);
            tabla.addCell("Código");
            tabla.addCell("Descripción");

            try (Connection cn = Conexion.conectar();
                 PreparedStatement pst = cn.prepareStatement("SELECT * FROM tb_categorias");
                 ResultSet rs = pst.executeQuery()) {

                while (rs.next()) {
                    tabla.addCell(rs.getString("idCategoria"));
                    tabla.addCell(rs.getString("descripcion"));
                }
                documento.add(tabla);

            } catch (SQLException e) {
                System.out.println("Error en la consulta: " + e);
            }

            documento.close();
            JOptionPane.showMessageDialog(null, "Reporte creado en " + ruta);

        } catch (DocumentException | IOException e) {
            System.out.println("Error al crear el documento: " + e);
        }
    }

    public void ReportesVentas() {
        Document documento = new Document();
        try {
            String ruta = getDownloadPath() + "reporte_ventas.pdf";
            PdfWriter.getInstance(documento, new FileOutputStream(ruta));

            Image header = getLogo();

            Paragraph parrafo = new Paragraph();
            parrafo.setAlignment(Paragraph.ALIGN_CENTER);
            parrafo.setFont(FontFactory.getFont("Tahoma", 18, Font.BOLD, BaseColor.BLUE));
            parrafo.add("Reporte creado por \n  © Empleado N\n\n");
            parrafo.add("Reporte de Ventas \n\n");

            documento.open();
            documento.add(header);
            documento.add(parrafo);

            PdfPTable tabla = new PdfPTable(4);
            tabla.addCell("Código");
            tabla.addCell("Cliente");
            tabla.addCell("Total");
            tabla.addCell("Fecha");

            try (Connection cn = Conexion.conectar();
                 PreparedStatement pst = cn.prepareStatement(
                    "SELECT v.idCabeceraVenta, c.nombre, v.valorPagar, v.fechaVenta " +
                    "FROM tb_cabecera_venta AS v, tb_clientes AS c WHERE v.idCliente = c.idCliente");
                 ResultSet rs = pst.executeQuery()) {

                while (rs.next()) {
                    tabla.addCell(rs.getString(1));
                    tabla.addCell(rs.getString(2));
                    tabla.addCell(rs.getString(3));
                    tabla.addCell(rs.getString(4));
                }
                documento.add(tabla);

            } catch (SQLException e) {
                System.out.println("Error en la consulta: " + e);
            }

            documento.close();
            JOptionPane.showMessageDialog(null, "Reporte creado en " + ruta);

        } catch (DocumentException | IOException e) {
            System.out.println("Error al crear el documento: " + e);
        }
    }
}
