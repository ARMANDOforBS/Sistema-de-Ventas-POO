package ConexDAO;

import Conexion.Conexion;
import Modelo.Proveedor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ProveedorDAO implements Dao<Proveedor, Integer> {

    private final Conexion cnx;
    private String message;

    public ProveedorDAO() {
        cnx = Conexion.getInstance();
    }

    @Override
    public List<Proveedor> select() {
        List<Proveedor> lista = null;
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT ")
                .append("id_proveedor, ")
                .append("ruc, ")
                .append("nombre, ")
                .append("telefono, ")
                .append("direccion, ")
                .append("estado ")
                .append("FROM proveedor");
        try (Connection c = cnx.getConexion()) {
            PreparedStatement ps = c.prepareStatement(sql.toString());
            ResultSet rs = ps.executeQuery();
            lista = new ArrayList<>();
            while (rs.next()) {
                Proveedor proveedor = new Proveedor();
                proveedor.setId(rs.getInt(1));
                proveedor.setRuc(rs.getString(2));
                proveedor.setNombre(rs.getString(3));
                proveedor.setTelefono(rs.getString(4));
                proveedor.setDireccion(rs.getString(5));
                proveedor.setEstado(rs.getString(6));
                lista.add(proveedor);
            }
        } catch (Exception e) {
            message = e.getMessage();
        }
        return lista;
    }

    @Override
    public Proveedor get(Integer id) {
        Proveedor proveedor = null;
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT ")
                .append("id_proveedor, ")
                .append("ruc, ")
                .append("nombre, ")
                .append("telefono, ")
                .append("direccion, ")
                .append("estado ")
                .append("FROM proveedor ")
                .append("WHERE id_proveedor= ?");
        try (Connection c = cnx.getConexion()) {
            PreparedStatement ps = c.prepareStatement(sql.toString());
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                proveedor = new Proveedor();
                proveedor.setId(rs.getInt(1));
                proveedor.setRuc(rs.getString(2));
                proveedor.setNombre(rs.getString(3));
                proveedor.setTelefono(rs.getString(4));
                proveedor.setDireccion(rs.getString(5));
                proveedor.setEstado(rs.getString(6));
            }
        } catch (Exception e) {
            message = e.getMessage();
        }
        return proveedor;
    }

    @Override
    public String insert(Proveedor dato) {
        StringBuilder sql = new StringBuilder();
        sql.append("INSERT INTO proveedor (")
                .append("ruc, ")
                .append("nombre, ")
                .append("telefono, ")
                .append("direccion, ")
                .append("estado) ")
                .append("VALUES (?,?,?,?,?)");
        try (Connection c = cnx.getConexion()) {
            PreparedStatement ps = c.prepareStatement(sql.toString());
            ps.setString(1, dato.getRuc());
            ps.setString(2, dato.getNombre());
            ps.setString(3, dato.getTelefono());
            ps.setString(4, dato.getDireccion());
            ps.setString(5, dato.getEstado());
            int cont = ps.executeUpdate();
            if (cont == 0) {
                message = "No se insertó ningún registro";
            }
        } catch (Exception e) {
            message = e.getMessage();
        }
        return message;
    }

    @Override
    public String update(Proveedor dato) {
        StringBuilder sql = new StringBuilder();
        sql.append("UPDATE proveedor SET ")
                .append("ruc=?, ")
                .append("nombre=?, ")
                .append("telefono=?, ")
                .append("direccion=?, ")
                .append("estado=? ")
                .append("WHERE id_proveedor=?");
        try (Connection c = cnx.getConexion()) {
            PreparedStatement ps = c.prepareStatement(sql.toString());
            ps.setString(1, dato.getRuc());
            ps.setString(2, dato.getNombre());
            ps.setString(3, dato.getTelefono());
            ps.setString(4, dato.getDireccion());
            ps.setString(5, dato.getEstado());
            ps.setInt(6, dato.getId());
            int cont = ps.executeUpdate();
            if (cont == 0) {
                message = "No se actualizó ningún registro";
            }
        } catch (Exception e) {
            message = e.getMessage();
        }
        return message;
    }

    @Override
    public String delete(Integer id) {
        if (proveedorConProductos(id)) {
            return "No se puede eliminar el proveedor porque tiene productos asociados.";
        }
        StringBuilder sql = new StringBuilder();
        sql.append("DELETE FROM proveedor WHERE id_proveedor = ?");
        try (Connection c = cnx.getConexion()) {
            PreparedStatement ps = c.prepareStatement(sql.toString());
            ps.setInt(1, id);
            int cont = ps.executeUpdate();
            if (cont == 0) {
                return "No se eliminó ningún registro.";
            }
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
        return "Operación exitosa";
    }

    @Override
    public String getMessage() {
        return message;
    }

    public List<Proveedor> listarProveedoresActivos() {
        List<Proveedor> lista = null;
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT ")
                .append("id_proveedor, ")
                .append("ruc, ")
                .append("nombre, ")
                .append("telefono, ")
                .append("direccion, ")
                .append("estado ")
                .append("FROM proveedor ")
                .append("WHERE estado = 'Activo'");
        try (Connection c = cnx.getConexion()) {
            PreparedStatement ps = c.prepareStatement(sql.toString());
            ResultSet rs = ps.executeQuery();
            lista = new ArrayList<>();
            while (rs.next()) {
                Proveedor proveedor = new Proveedor();
                proveedor.setId(rs.getInt(1));
                proveedor.setRuc(rs.getString(2));
                proveedor.setNombre(rs.getString(3));
                proveedor.setTelefono(rs.getString(4));
                proveedor.setDireccion(rs.getString(5));
                proveedor.setEstado(rs.getString(6));
                lista.add(proveedor);
            }
        } catch (Exception e) {
            message = e.getMessage();
        }
        return lista;
    }

    public boolean proveedorConProductos(Integer id) {
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT COUNT(*) ")
                .append("FROM producto ")
                .append("WHERE id_proveedor = ?");
        try (Connection c = cnx.getConexion(); PreparedStatement ps = c.prepareStatement(sql.toString())) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (Exception e) {
            message = e.getMessage();
        }
        return false;
    }
}
