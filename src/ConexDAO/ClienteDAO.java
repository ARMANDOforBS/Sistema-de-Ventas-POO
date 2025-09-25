    package ConexDAO;

import Conexion.Conexion;
import Modelo.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO implements Dao<Cliente, Integer> {

    private final Conexion cnx;
    private String message;

    public ClienteDAO() {
        cnx = Conexion.getInstance();
    }

    @Override
    public List<Cliente> select() {
        List<Cliente> lista = null;
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT ")
                .append("id_cliente, ")
                .append("nombre, ")
                .append("apellido, ")
                .append("dni, ")
                .append("direccion, ")
                .append("telefono, ")
                .append("email ")
                .append("FROM cliente");
        try (Connection c = cnx.getConexion()) {
            PreparedStatement ps = c.prepareStatement(sql.toString());
            ResultSet rs = ps.executeQuery();
            lista = new ArrayList<>();
            while (rs.next()) {
                Cliente cliente = new Cliente();
                cliente.setId(rs.getInt(1));
                cliente.setNombre(rs.getString(2));
                cliente.setApellido(rs.getString(3));
                cliente.setDni(rs.getString(4));
                cliente.setDireccion(rs.getString(5));
                cliente.setTelefono(rs.getString(6));
                cliente.setEmail(rs.getString(7));
                lista.add(cliente);
            }
        } catch (Exception e) {
            message = e.getMessage();
        }
        return lista;
    }

    @Override
    public Cliente get(Integer id) {
        Cliente cliente = null;
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT ")
                .append("id_cliente, ")
                .append("nombre, ")
                .append("apellido, ")
                .append("dni, ")
                .append("direccion, ")
                .append("telefono, ")
                .append("email ")
                .append("FROM cliente ")
                .append("WHERE id_cliente= ?");
        try (Connection c = cnx.getConexion()) {
            PreparedStatement ps = c.prepareStatement(sql.toString());
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                cliente = new Cliente();
                cliente.setId(rs.getInt(1));
                cliente.setNombre(rs.getString(2));
                cliente.setApellido(rs.getString(3));
                cliente.setDni(rs.getString(4));
                cliente.setDireccion(rs.getString(5));
                cliente.setTelefono(rs.getString(6));
                cliente.setEmail(rs.getString(7));
            }
        } catch (Exception e) {
            message = e.getMessage();
        }
        return cliente;
    }

    @Override
    public String insert(Cliente dato) {
        StringBuilder sql = new StringBuilder();
        sql.append("INSERT INTO cliente (")
                .append("nombre, ")
                .append("apellido, ")
                .append("dni, ")
                .append("direccion, ")
                .append("telefono, ")
                .append("email) ")
                .append("VALUES (?,?,?,?,?,?)");
        try (Connection c = cnx.getConexion()) {
            PreparedStatement ps = c.prepareStatement(sql.toString());
            ps.setString(1, dato.getNombre());
            ps.setString(2, dato.getApellido());
            ps.setString(3, dato.getDni());
            ps.setString(4, dato.getDireccion());
            ps.setString(5, dato.getTelefono());
            ps.setString(6, dato.getEmail());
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
    public String update(Cliente dato) {
        StringBuilder sql = new StringBuilder();
        sql.append("UPDATE cliente SET ")
                .append("nombre=?, ")
                .append("apellido=?, ")
                .append("dni=?, ")
                .append("direccion=?, ")
                .append("telefono=?, ")
                .append("email=? ")
                .append("WHERE id_cliente=?");
        try (Connection c = cnx.getConexion()) {
            PreparedStatement ps = c.prepareStatement(sql.toString());
            ps.setString(1, dato.getNombre());
            ps.setString(2, dato.getApellido());
            ps.setString(3, dato.getDni());
            ps.setString(4, dato.getDireccion());
            ps.setString(5, dato.getTelefono());
            ps.setString(6, dato.getEmail());
            ps.setInt(7, dato.getId());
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
        StringBuilder sql = new StringBuilder();
        sql.append("DELETE FROM cliente")
                .append(" WHERE id_cliente = ?");
        try (Connection c = cnx.getConexion()) {
            PreparedStatement ps = c.prepareStatement(sql.toString());
            ps.setInt(1, id);
            int cont = ps.executeUpdate();
            if (cont == 0) {
                message = "No se eliminó ningún registro";
            }
        } catch (Exception e) {
            message = e.getMessage();
        }
        return message;
    }

    @Override
    public String getMessage() {
        return message;
    }

    public List<Cliente> listarNombresClientes() {
        List<Cliente> lista = null;
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT ")
                .append("id_cliente, ")
                .append("nombre, ")
                .append("apellido ")
                .append("FROM cliente");
        try (Connection c = cnx.getConexion()) {
            PreparedStatement ps = c.prepareStatement(sql.toString());
            ResultSet rs = ps.executeQuery();
            lista = new ArrayList<>();
            while (rs.next()) {
                Cliente cliente = new Cliente();
                cliente.setId(rs.getInt(1));
                cliente.setNombre(rs.getString(2));
                cliente.setApellido(rs.getString(3));
                lista.add(cliente);
            }
        } catch (Exception e) {
            message = e.getMessage();
        }
        return lista;
    }

    public Cliente buscarClienteDni(String dni) {
        Cliente cliente = null;
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT ")
                .append("nombre, ")
                .append("apellido, ")
                .append("dni ")
                .append("FROM cliente ")
                .append("WHERE dni= ?");
        try (Connection c = cnx.getConexion(); PreparedStatement ps = c.prepareStatement(sql.toString())) {
            ps.setString(1, dni);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                cliente = new Cliente();
                cliente.setNombre(rs.getString(1));
                cliente.setApellido(rs.getString(2));
            }
        } catch (Exception e) {
            message = e.getMessage();
        }

        return cliente;
    }

    public Cliente obtenerClientePorNombre(String nombreCompleto) {
        Cliente cliente = null;
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT ")
                .append("id_cliente, ")
                .append("nombre, ")
                .append("apellido, ")
                .append("dni ")
                .append("FROM cliente ")
                .append("WHERE CONCAT(nombre, ' ', apellido) = ?");
        try (Connection c = cnx.getConexion(); PreparedStatement ps = c.prepareStatement(sql.toString())) {
            ps.setString(1, nombreCompleto);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                cliente = new Cliente();
                cliente.setId(rs.getInt(1));
                cliente.setNombre(rs.getString(2));
                cliente.setApellido(rs.getString(3));
                cliente.setDni(rs.getString(4));
            }
        } catch (Exception e) {
            message = e.getMessage();
        }
        return cliente;
    }

}
