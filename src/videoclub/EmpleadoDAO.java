
package videoclub;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class EmpleadoDAO {
    //metodos
    public boolean insertar(Empleado emp) {
        String sql = "INSERT INTO empleado (DNI, Nombres, Apellidos, Telefono, Cargo, Estado) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, emp.getDni());
            ps.setString(2, emp.getNombres());
            ps.setString(3, emp.getApellidos());
            ps.setString(4, emp.getTelefono());
            ps.setString(5, emp.getCargo());
            ps.setBoolean(6, emp.isEstado());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar empleado: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(Empleado emp) {
        String sql = "UPDATE empleado SET DNI = ?, Nombres = ?, Apellidos = ?, Telefono = ?, Cargo = ?, Estado = ? WHERE IDEmpleado = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, emp.getDni());
            ps.setString(2, emp.getNombres());
            ps.setString(3, emp.getApellidos());
            ps.setString(4, emp.getTelefono());
            ps.setString(5, emp.getCargo());
            ps.setBoolean(6, emp.isEstado());
            ps.setInt(7, emp.getIdEmpleado());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar empleado: " + e.getMessage());
            return false;
        }
    }

    public boolean darDeBaja(int id) {
        String sql = "UPDATE empleado SET Estado = 0 WHERE IDEmpleado = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al dar de baja empleado: " + e.getMessage());
            return false;
        }
    }

    public Empleado buscarPorId(int id) {
        String sql = "SELECT * FROM empleado WHERE IDEmpleado = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearEmpleado(rs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar empleado por ID: " + e.getMessage());
        }
        return null;
    }

    public Empleado buscarPorDni(String dni) {
        String sql = "SELECT * FROM empleado WHERE DNI = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, dni);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearEmpleado(rs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar empleado por DNI: " + e.getMessage());
        }
        return null;
    }

    public ArrayList<Empleado> listar() {
        ArrayList<Empleado> lista = new ArrayList<>();
        String sql = "SELECT * FROM empleado";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapearEmpleado(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar empleados: " + e.getMessage());
        }
        return lista;
    }

    private Empleado mapearEmpleado(ResultSet rs) throws SQLException {
        return new Empleado(
            rs.getInt("IDEmpleado"),
            rs.getString("DNI"),
            rs.getString("Nombres"),
            rs.getString("Apellidos"),
            rs.getString("Telefono"),
            rs.getString("Cargo"),
            rs.getBoolean("Estado")
        );
    }
}
