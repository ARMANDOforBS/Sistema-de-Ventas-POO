package ConexDAO;

import Conexion.Conexion;
import Modelo.Categoria;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CategoriaDAO implements Dao<Categoria, Integer> {

    private final Conexion cnx;
    private String message;

    public CategoriaDAO() {
        cnx = Conexion.getInstance();
    }

    @Override
    public List<Categoria> select() {
        List<Categoria> lista = null;
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT ")
                .append("id_categoria, ")
                .append("nombre, ")
                .append("estado ")
                .append("FROM categoria");
        try (Connection c = cnx.getConexion()) {
            PreparedStatement ps = c.prepareStatement(sql.toString());
            ResultSet rs = ps.executeQuery();
            lista = new ArrayList<>();
            while (rs.next()) {
                Categoria categoria = new Categoria();
                categoria.setId(rs.getInt(1));
                categoria.setNombre(rs.getString(2));
                categoria.setEstado(rs.getString(3));
                lista.add(categoria);
            }
        } catch (Exception e) {
            message = e.getMessage();
        }
        return lista;
    }

    @Override
    public Categoria get(Integer id) {
        Categoria categoria = null;
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT ")
                .append("id_categoria, ")
                .append("nombre, ")
                .append("estado ")
                .append("WHERE id_categoria= ?");
        try (Connection c = cnx.getConexion()) {
            PreparedStatement ps = c.prepareStatement(sql.toString());
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                categoria = new Categoria();
                categoria.setId(rs.getInt(1));
                categoria.setNombre(rs.getString(2));
                categoria.setEstado(rs.getString(3));
            }
        } catch (Exception e) {
            message = e.getMessage();
        }
        return categoria;
    }

    @Override
    public String insert(Categoria dato) {
        StringBuilder sql = new StringBuilder();
        sql.append("INSERT INTO categoria (")
                .append("nombre, ")
                .append("estado) ")
                .append("VALUES (?,?)");
        try (Connection c = cnx.getConexion()) {
            PreparedStatement ps = c.prepareStatement(sql.toString());
            ps.setString(1, dato.getNombre());
            ps.setString(2, dato.getEstado());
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
    public String update(Categoria dato) {
        StringBuilder sql = new StringBuilder();
        sql.append("UPDATE categoria SET ")
                .append("nombre=?, ")
                .append("estado=? ")
                .append("WHERE id_categoria=?");
        try (Connection c = cnx.getConexion()) {
            PreparedStatement ps = c.prepareStatement(sql.toString());
            ps.setString(1, dato.getNombre());
            ps.setString(2, dato.getEstado());
            ps.setInt(3, dato.getId());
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
        if (categoriaConProductos(id)) {
            return "No se puede eliminar la categoría porque tiene productos asociados.";
        }
        StringBuilder sql = new StringBuilder();
        sql.append("DELETE FROM categoria")
                .append(" WHERE id_categoria = ?");
        try (Connection c = cnx.getConexion()) {
            PreparedStatement ps = c.prepareStatement(sql.toString());
            ps.setInt(1, id);
            int cont = ps.executeUpdate();
            if (cont == 0) {
                return "No se eliminó ningún registro.";
            }
        } catch (Exception e) {
            message = e.getMessage();
            return "Error: " + e.getMessage();
        }
        return "Operación exitosa";
    }

    @Override
    public String getMessage() {
        return message;
    }

    public List<Categoria> listarCategoriasActivas() {
        List<Categoria> lista = null;
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT ")
                .append("id_categoria, ")
                .append("nombre, ")
                .append("estado ")
                .append("FROM categoria ")
                .append("WHERE estado = 'Activo'");
        try (Connection c = cnx.getConexion()) {
            PreparedStatement ps = c.prepareStatement(sql.toString());
            ResultSet rs = ps.executeQuery();
            lista = new ArrayList<>();
            while (rs.next()) {
                Categoria categoria = new Categoria();
                categoria.setId(rs.getInt(1));
                categoria.setNombre(rs.getString(2));
                categoria.setEstado(rs.getString(3));
                lista.add(categoria);
            }
        } catch (Exception e) {
            message = e.getMessage();
        }
        return lista;
    }

    public boolean categoriaConProductos(Integer id) {
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT COUNT(*) ")
                .append("FROM producto ")
                .append("WHERE id_categoria = ?");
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
