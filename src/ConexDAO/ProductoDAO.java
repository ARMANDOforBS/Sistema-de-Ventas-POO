package ConexDAO;

import Conexion.Conexion;
import Modelo.Producto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO implements Dao<Producto, Integer> {

    private final Conexion cnx;
    private String message;

    public ProductoDAO() {
        cnx = Conexion.getInstance();
    }

    @Override
    public List<Producto> select() {
        List<Producto> lista = new ArrayList<>();
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT p.*, c.nombre AS categoria_nombre, d.nombre AS proveedor_nombre ")
                .append("FROM producto p ")
                .append("INNER JOIN categoria c ON p.id_categoria = c.id_categoria ")
                .append("INNER JOIN proveedor d ON d.id_proveedor = p.id_proveedor ")
                .append("WHERE c.estado = 'Activo' AND d.estado = 'Activo'")
                .append("GROUP BY p.id_producto");
        try (Connection con = cnx.getConexion(); PreparedStatement ps = con.prepareStatement(sql.toString()); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Producto p = new Producto();
                p.setId(rs.getInt("id_producto"));
                p.setNombre(rs.getString("nombre"));
                p.setDescripcion(rs.getString("descripcion"));
                p.setPrecio(rs.getDouble("precio"));
                p.setStock(rs.getInt("stock"));
                p.setMarca(rs.getString("marca"));
                p.setId_categoria(rs.getInt("id_categoria"));
                p.setId_proveedor(rs.getInt("id_proveedor"));
                p.setCategoriaNombre(rs.getString("categoria_nombre"));
                p.setProveedorNombre(rs.getString("proveedor_nombre"));
                lista.add(p);
            }
        } catch (SQLException e) {
            message = e.getMessage();
        }
        return lista;
    }

    @Override
    public Producto get(Integer id) {
        Producto p = null;
        String sql = "SELECT p.*, c.nombre AS categoria_nombre, d.nombre AS proveedor_nombre "
                + "FROM producto p "
                + "INNER JOIN categoria c ON p.id_categoria = c.id_categoria "
                + "INNER JOIN proveedor d ON d.id_proveedor = p.id_proveedor "
                + "WHERE p.id_producto = ?";
        try (Connection con = cnx.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    p = new Producto();
                    p.setId(rs.getInt("id_producto"));
                    p.setNombre(rs.getString("nombre"));
                    p.setDescripcion(rs.getString("descripcion"));
                    p.setPrecio(rs.getDouble("precio"));
                    p.setStock(rs.getInt("stock"));
                    p.setMarca(rs.getString("marca"));
                    p.setId_categoria(rs.getInt("categoria_nombre"));
                    p.setId_proveedor(rs.getInt("proveedor_nombre"));
                }
            }
        } catch (SQLException e) {
            message = e.getMessage();
        }
        return p;
    }

    @Override
    public String insert(Producto dato) {
        StringBuilder sql = new StringBuilder();
        sql.append("INSERT INTO producto (")
                .append("nombre, ")
                .append("descripcion, ")
                .append("precio, ")
                .append("stock, ")
                .append("marca, ")
                .append("id_categoria, ")
                .append("id_proveedor) ")
                .append("VALUES (?,?,?,?,?,?,?)");
        try (Connection con = cnx.getConexion(); PreparedStatement ps = con.prepareStatement(sql.toString())) {
            ps.setString(1, dato.getNombre());
            ps.setString(2, dato.getDescripcion());
            ps.setDouble(3, dato.getPrecio());
            ps.setInt(4, dato.getStock());
            ps.setString(5, dato.getMarca());
            ps.setInt(6, dato.getId_categoria());
            ps.setInt(7, dato.getId_proveedor());
            int cont = ps.executeUpdate();
            if (cont == 0) {
                message = "No se insertó ningún registro";
            }
        } catch (SQLException e) {
            message = e.getMessage();
        }
        return message;
    }

    @Override
    public String update(Producto dato) {
        StringBuilder sql = new StringBuilder();
        sql.append("UPDATE producto SET ")
                .append("nombre=?, ")
                .append("descripcion=?, ")
                .append("precio=?, ")
                .append("stock=?, ")
                .append("marca=?, ")
                .append("id_categoria=?, ")
                .append("id_proveedor=? ")
                .append("WHERE id_producto=?");
        try (Connection con = cnx.getConexion(); PreparedStatement ps = con.prepareStatement(sql.toString())) {
            ps.setString(1, dato.getNombre());
            ps.setString(2, dato.getDescripcion());
            ps.setDouble(3, dato.getPrecio());
            ps.setInt(4, dato.getStock());
            ps.setString(5, dato.getMarca());
            ps.setInt(6, dato.getId_categoria());
            ps.setInt(7, dato.getId_proveedor());
            ps.setInt(8, dato.getId());
            int cont = ps.executeUpdate();
            if (cont == 0) {
                message = "No se actualizó ningún registro";
            }
        } catch (SQLException e) {
            message = e.getMessage();
        }
        return message;
    }

    @Override
    public String delete(Integer id) {
        StringBuilder sql = new StringBuilder();
        sql.append("DELETE FROM ")
                .append("producto ")
                .append("WHERE id_producto=?");
        try (Connection con = cnx.getConexion(); PreparedStatement ps = con.prepareStatement(sql.toString())) {
            ps.setInt(1, id);
            int cont = ps.executeUpdate();
            if (cont == 0) {
                message = "No se eliminó ningún registro. Verifique si el ID existe.";
            } else {
                message = "Producto eliminado correctamente.";
            }
        } catch (SQLException e) {
            if (e.getErrorCode() == 1451) {
                message = "No se puede eliminar el producto porque está relacionado con ventas.";
            } else {
                message = "Error al eliminar el producto: " + e.getMessage();
            }
        }
        return message;
    }

    public int obtenerIdCategoria(String nombreCategoria) {
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT ")
                .append("id_categoria ")
                .append("FROM categoria ")
                .append("WHERE nombre = ?");
        int idCategoria = 0;
        try (Connection con = cnx.getConexion(); PreparedStatement ps = con.prepareStatement(sql.toString())) {
            ps.setString(1, nombreCategoria);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    idCategoria = rs.getInt("id_categoria");
                }
            }
        } catch (SQLException e) {
            message = e.getMessage();
        }
        return idCategoria;
    }

    public int obtenerIdProveedor(String nombreProveedor) {
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT ")
                .append("id_proveedor ")
                .append("FROM proveedor ")
                .append("WHERE nombre = ?");
        int idProveedor = 0;
        try (Connection con = cnx.getConexion(); PreparedStatement ps = con.prepareStatement(sql.toString())) {
            ps.setString(1, nombreProveedor);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    idProveedor = rs.getInt("id_proveedor");
                }
            }
        } catch (SQLException e) {
            message = e.getMessage();
        }
        return idProveedor;
    }

    public List<Producto> listarNombresProductos() {
        List<Producto> lista = null;
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT ")
                .append("id_producto, ")
                .append("nombre ")
                .append("FROM producto");
        try (Connection c = cnx.getConexion()) {
            PreparedStatement ps = c.prepareStatement(sql.toString());
            ResultSet rs = ps.executeQuery();
            lista = new ArrayList<>();
            while (rs.next()) {
                Producto producto = new Producto();
                producto.setId(rs.getInt(1));
                producto.setNombre(rs.getString(2));
                lista.add(producto);
            }
        } catch (Exception e) {
            message = e.getMessage();
        }
        return lista;
    }

    @Override
    public String getMessage() {
        return message;
    }

    public Producto obtenerProductoPorNombre(String nombreProducto) {
        Producto producto = null;
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT ")
                .append("id_producto, ")
                .append("nombre, ")
                .append("descripcion, ")
                .append("precio, ")
                .append("stock, ")
                .append("marca, ")
                .append("id_categoria, ")
                .append("id_proveedor ")
                .append("FROM producto ")
                .append("WHERE nombre = ?");
        try (Connection c = cnx.getConexion(); PreparedStatement ps = c.prepareStatement(sql.toString())) {
            ps.setString(1, nombreProducto);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                producto = new Producto();  // Cambiado de 'p' a 'producto'
                producto.setId(rs.getInt(1));
                producto.setNombre(rs.getString(2));
                producto.setDescripcion(rs.getString(3));
                producto.setPrecio(rs.getDouble(4));
                producto.setStock(rs.getInt(5));
                producto.setMarca(rs.getString(6));
                producto.setId_categoria(rs.getInt(7));
                producto.setId_proveedor(rs.getInt(8));
            }
        } catch (Exception e) {
            message = e.getMessage();
        }
        return producto;
    }

    public Producto buscarProductoId(String id) {
        Producto producto = null;
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT ")
                .append("id_producto, ")
                .append("nombre, ")
                .append("precio, ")
                .append("stock ")
                .append("FROM producto ")
                .append("WHERE id_producto= ?");
        try (Connection c = cnx.getConexion(); PreparedStatement ps = c.prepareStatement(sql.toString())) {
            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                producto = new Producto();
                producto.setId(rs.getInt(1));
                producto.setNombre(rs.getString(2));
                producto.setPrecio(rs.getDouble(3));
                producto.setStock(rs.getInt(4));
            }
        } catch (Exception e) {
            message = e.getMessage();
        }
        return producto;
    }

    public String actualizarStock(int idProducto, int nuevaCantidad) {
        String sql = "UPDATE producto SET stock = ? WHERE id_producto = ?";
        try (Connection con = cnx.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, nuevaCantidad);
            ps.setInt(2, idProducto);
            int cont = ps.executeUpdate();
            if (cont == 0) {
                message = "No se pudo actualizar el stock del producto con ID: " + idProducto;
            }
        } catch (Exception e) {
            message = e.getMessage();
        }
        return message;
    }
}
