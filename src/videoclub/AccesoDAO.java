
package videoclub;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
public class AccesoDAO {
    //metodos
    public boolean insertar(Acceso a) {
        String sql = "INSERT INTO acceso (Login, Clave) VALUES (?, ?)";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, a.getLogin());
            ps.setString(2, a.getClave());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar acceso: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(Acceso a) {
        String sql = "UPDATE acceso SET Login = ?, Clave = ? WHERE Codigo = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, a.getLogin());
            ps.setString(2, a.getClave());
            ps.setInt(3, a.getCodigo());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar acceso: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int codigo) {
        String sql = "DELETE FROM acceso WHERE Codigo = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, codigo);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar acceso: " + e.getMessage());
            return false;
        }
    }

    public Acceso buscarPorId(int codigo) {
        String sql = "SELECT * FROM acceso WHERE Codigo = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Acceso(
                        rs.getInt("Codigo"),
                        rs.getString("Login"),
                        rs.getString("Clave")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar acceso por ID: " + e.getMessage());
        }
        return null;
    }

    public Acceso buscarPorLogin(String login) {
        String sql = "SELECT * FROM acceso WHERE Login = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, login);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Acceso(
                        rs.getInt("Codigo"),
                        rs.getString("Login"),
                        rs.getString("Clave")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar acceso por login: " + e.getMessage());
        }
        return null;
    }

    public boolean validar(String login, String clave) {
        String sql = "SELECT * FROM acceso WHERE Login = ? AND Clave = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, login);
            ps.setString(2, clave);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.out.println("Error al validar acceso: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<Acceso> listar() {
        ArrayList<Acceso> lista = new ArrayList<>();
        String sql = "SELECT * FROM acceso";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Acceso(
                    rs.getInt("Codigo"),
                    rs.getString("Login"),
                    rs.getString("Clave")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar accesos: " + e.getMessage());
        }
        return lista;
    }
}
