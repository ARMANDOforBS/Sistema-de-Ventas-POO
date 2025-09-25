package ConexDAO;

import Conexion.Conexion;
import Modelo.Empleado;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoDAO implements Dao<Empleado, Integer> {

    private final Conexion cnx;
    private String message;

    public EmpleadoDAO() {
        cnx = Conexion.getInstance();
    }

    @Override
    public List<Empleado> select() {
        List<Empleado> lista = null;
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT ")
                .append("id_empleado, ")
                .append("nombre, ")
                .append("apellido, ")
                .append("dni, ")
                .append("usuario, ")
                .append("contrasena, ")
                .append("cargo ")
                .append("FROM empleado");
        try (Connection c = cnx.getConexion()) {
            PreparedStatement ps = c.prepareStatement(sql.toString());
            ResultSet rs = ps.executeQuery();
            lista = new ArrayList<>();
            while (rs.next()) {
                Empleado empleado = new Empleado();
                empleado.setId(rs.getInt(1));
                empleado.setNombre(rs.getString(2));
                empleado.setApellido(rs.getString(3));
                empleado.setDni(rs.getString(4));
                empleado.setUsuario(rs.getString(5));
                empleado.setContrasena(rs.getString(6));
                empleado.setCargo(rs.getString(7));
                lista.add(empleado);
            }
        } catch (Exception e) {
            message = e.getMessage();
        }
        return lista;
    }

    @Override
    public Empleado get(Integer id) {
        Empleado empleado = null;
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT ")
                .append("id_empleado, ")
                .append("nombre, ")
                .append("apellido, ")
                .append("dni, ")
                .append("usuario, ")
                .append("contrasena, ")
                .append("cargo ")
                .append("FROM empleado ")
                .append("WHERE id_empleado = ?");
        try (Connection c = cnx.getConexion()) {
            PreparedStatement ps = c.prepareStatement(sql.toString());
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                empleado = new Empleado();
                empleado.setId(rs.getInt(1));
                empleado.setNombre(rs.getString(2));
                empleado.setApellido(rs.getString(3));
                empleado.setDni(rs.getString(4));
                empleado.setUsuario(rs.getString(5));
                empleado.setContrasena(rs.getString(6));
                empleado.setCargo(rs.getString(7));
            }
        } catch (Exception e) {
            message = e.getMessage();
        }
        return empleado;
    }

    @Override
    public String insert(Empleado dato) {
        StringBuilder sql = new StringBuilder();
        sql.append("INSERT INTO empleado (")
                .append("nombre, ")
                .append("apellido, ")
                .append("dni, ")
                .append("usuario, ")
                .append("contrasena, ")
                .append("cargo) ")
                .append("VALUES (?,?,?,?,TO_BASE64(AES_ENCRYPT(?, 'contrasena')),?)");
        try (Connection c = cnx.getConexion()) {
            PreparedStatement ps = c.prepareStatement(sql.toString());
            ps.setString(1, dato.getNombre());
            ps.setString(2, dato.getApellido());
            ps.setString(3, dato.getDni());
            ps.setString(4, dato.getUsuario());
            ps.setString(5, dato.getContrasena());
            ps.setString(6, dato.getCargo());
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
    public String update(Empleado dato) {
        StringBuilder sql = new StringBuilder();
        sql.append("UPDATE empleado SET ")
                .append("nombre=?, ")
                .append("apellido=?, ")
                .append("dni=?, ")
                .append("usuario=?, ");
        if (dato.getContrasena() != null && !dato.getContrasena().isEmpty()) {
            sql.append("contrasena=TO_BASE64(AES_ENCRYPT(?, 'contrasena')), ");
        }
        sql.append("cargo=? ")
                .append("WHERE id_empleado=?");
        try (Connection c = cnx.getConexion()) {
            PreparedStatement ps = c.prepareStatement(sql.toString());
            ps.setString(1, dato.getNombre());
            ps.setString(2, dato.getApellido());
            ps.setString(3, dato.getDni());
            ps.setString(4, dato.getUsuario());
            int index = 5;
            if (dato.getContrasena() != null && !dato.getContrasena().isEmpty()) {
                ps.setString(index++, dato.getContrasena());
            }
            ps.setString(index++, dato.getCargo());
            ps.setInt(index, dato.getId());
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
        sql.append("DELETE FROM empleado")
                .append(" WHERE id_empleado = ?");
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

    public Empleado ValidarEmpleado(String usuario, String contrasena) {
        Empleado empleado = null;
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT ")
                .append("id_empleado, ")
                .append("nombre, ")
                .append("apellido, ")
                .append("dni, ")
                .append("usuario, ")
                .append("contrasena, ")
                .append("cargo ")
                .append("FROM empleado ")
                .append("WHERE usuario=? ")
                .append("AND AES_DECRYPT(FROM_BASE64(contrasena), 'contrasena') = ?");
        try (Connection c = cnx.getConexion(); PreparedStatement ps = c.prepareStatement(sql.toString());) {
            ps.setString(1, usuario);
            ps.setString(2, contrasena);
            try (ResultSet rs = ps.executeQuery();) {
                if (rs.next()) {
                    empleado = new Empleado();
                    empleado.setId(rs.getInt(1));
                    empleado.setNombre(rs.getString(2));
                    empleado.setApellido(rs.getString(3));
                    empleado.setDni(rs.getString(4));
                    empleado.setUsuario(rs.getString(5));
                    empleado.setContrasena(rs.getString(6));
                    empleado.setCargo(rs.getString(7));
                } else {
                    message = "Credenciales inválidas";
                }
            } catch (Exception e) {
                message = e.getMessage();
            }
        } catch (Exception e) {
            message = e.getMessage();
        }
        return empleado;
    }
}
