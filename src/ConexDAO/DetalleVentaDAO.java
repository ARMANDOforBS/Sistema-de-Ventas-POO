package ConexDAO;

import Conexion.Conexion;
import Modelo.DetalleVenta;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DetalleVentaDAO {

    private final Conexion cnx;
    private String message;

    public DetalleVentaDAO() {
        cnx = Conexion.getInstance();
    }

    public String insert(DetalleVenta detalleVenta) {
        StringBuilder sql = new StringBuilder();
        sql.append("INSERT INTO detalleventa (")
                .append("cantidad, ")
                .append("precioVenta, ")
                .append("id_venta, ")
                .append("id_producto) ")
                .append("VALUES (?, ?, ?, ?)");
        try (Connection con = cnx.getConexion(); PreparedStatement ps = con.prepareStatement(sql.toString())) {
            ps.setInt(1, detalleVenta.getCantidad());
            ps.setDouble(2, detalleVenta.getPrecioVenta());
            ps.setInt(3, detalleVenta.getId_venta());
            ps.setInt(4, detalleVenta.getId_producto());
            int cont = ps.executeUpdate();
            if (cont == 0) {
                message = "No se insertó ningún registro";
            }
        } catch (Exception e) {
            message = e.getMessage();
        }
        return message;
    }

    public List<DetalleVenta> listarVentasPorFecha(String desde, String hasta) {
        List<DetalleVenta> detallesVentas = new ArrayList<>();
        String sql = "SELECT v.id_venta AS id_venta, "
                + "v.num_serie, "
                + "v.fecha, "
                + "p.nombre AS nombre_producto, "
                + "dv.cantidad, "
                + "dv.precioVenta AS precio_unitario, "
                + "(dv.cantidad * COALESCE(dv.precioVenta, 0.0)) AS total "
                + "FROM venta v "
                + "JOIN detalleventa dv ON v.id_venta = dv.id_venta "
                + "JOIN producto p ON dv.id_producto = p.id_producto "
                + "WHERE v.fecha BETWEEN ? AND ? "
                + "ORDER BY v.fecha, v.num_serie";
        try (Connection con = cnx.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, desde);
            ps.setString(2, hasta);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                DetalleVenta detalle = new DetalleVenta();
                detalle.setId_venta(rs.getInt("id_venta"));
                detalle.setNumSerie(rs.getString("num_serie"));
                detalle.setFecha(rs.getString("fecha"));
                detalle.setNombreProducto(rs.getString("nombre_producto"));
                detalle.setCantidad(rs.getInt("cantidad"));

                Double precioVenta = rs.getDouble("precio_unitario");
                if (rs.wasNull()) {
                    precioVenta = 0.0;
                }
                detalle.setPrecioVenta(precioVenta);

                detallesVentas.add(detalle);
            }
        } catch (Exception e) {
            message = e.getMessage();
        }
        return detallesVentas;
    }
    
    public List<DetalleVenta> listarDetallesPorVenta(int idVenta) {
        List<DetalleVenta> detalles = new ArrayList<>();
        String sql = "SELECT dv.id_detalleventa, dv.cantidad, dv.precioVenta, dv.id_venta, dv.id_producto, p.nombre " +
                     "FROM DetalleVenta dv " +
                     "JOIN Producto p ON dv.id_producto = p.id_producto " +
                     "WHERE dv.id_venta = ?";

        try (Connection con = cnx.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idVenta);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                DetalleVenta detalle = new DetalleVenta();
                detalle.setId(rs.getInt("id_detalleventa"));
                detalle.setCantidad(rs.getInt("cantidad"));
                detalle.setPrecioVenta(rs.getDouble("precioVenta"));
                detalle.setId_venta(rs.getInt("id_venta"));
                detalle.setId_producto(rs.getInt("id_producto"));
                detalle.setNombreProducto(rs.getString("nombre"));
                detalles.add(detalle);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return detalles;
    }
}
