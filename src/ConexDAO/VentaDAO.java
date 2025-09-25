package ConexDAO;

import Conexion.Conexion;
import Modelo.Venta;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class VentaDAO {

    private final Conexion cnx;
    private String message;

    public VentaDAO() {
        cnx = Conexion.getInstance();
    }

    public String nroSerieVentas() {
        String serie = null;
        String sql = "SELECT MAX(num_serie) FROM venta";
        try (Connection con = cnx.getConexion(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                serie = rs.getString(1);
            }
        } catch (Exception e) {
            message = e.getMessage();
        }
        return serie;
    }

    public String insert(Venta venta) {
        StringBuilder sql = new StringBuilder();
        sql.append("INSERT INTO venta (")
                .append("num_serie, ")
                .append("total, ")
                .append("fecha, ")
                .append("id_cliente, ")
                .append("id_empleado) ")
                .append("VALUES (?, ?, ?, ?, ?)");
        try (Connection con = cnx.getConexion(); PreparedStatement ps = con.prepareStatement(sql.toString(), Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, venta.getNum_serie());
            ps.setDouble(2, venta.getTotal());
            ps.setString(3, venta.getFecha());
            ps.setInt(4, venta.getId_cliente());
            ps.setInt(5, venta.getId_empleado());

            int affectedRows = ps.executeUpdate();
            if (affectedRows == 0) {
                message = "No se insertó ningún registro";
                return message;
            }

            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    venta.setId(generatedKeys.getInt(1));
                } else {
                    message = "No se obtuvo el ID de la venta";
                }
            }
        } catch (Exception e) {
            message = e.getMessage();
        }
        return message;
    }

    public List<Venta> listarVentasPorFecha(String desde, String hasta) {
        List<Venta> ventas = new ArrayList<>();
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT * FROM venta ")
                .append("WHERE fecha BETWEEN ? AND ?");
        try (Connection con = cnx.getConexion(); PreparedStatement ps = con.prepareStatement(sql.toString())) {
            ps.setString(1, desde);
            ps.setString(2, hasta);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Venta venta = new Venta();
                venta.setId(rs.getInt("id_venta"));
                venta.setNum_serie(rs.getString("num_serie"));
                venta.setFecha(rs.getString("fecha"));
                venta.setTotal(rs.getDouble("total"));
                venta.setId_cliente(rs.getInt("id_cliente"));
                venta.setId_empleado(rs.getInt("id_empleado"));
                ventas.add(venta);
            }
        } catch (Exception e) {
            message = e.getMessage();
        }

        return ventas;
    }

    public String getMessage() {
        return message;
    }
}
