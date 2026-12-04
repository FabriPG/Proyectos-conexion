
package videoclub;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class GeneroDAO {
    //metodos
    public boolean insertar(Genero g) {
        String sql = "INSERT INTO genero (Nombre) VALUES (?)";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, g.getNombre());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar genero: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(Genero g) {
        String sql = "UPDATE genero SET Nombre = ? WHERE IDGenero = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, g.getNombre());
            ps.setInt(2, g.getIdGenero());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar genero: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM genero WHERE IDGenero = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("No se puede eliminar el genero porque esta asociado a peliculas o series.");
            return false;
        }
    }

    public Genero buscarPorId(int id) {
        String sql = "SELECT * FROM genero WHERE IDGenero = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Genero(
                        rs.getInt("IDGenero"),
                        rs.getString("Nombre")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar genero: " + e.getMessage());
        }
        return null;
    }

    public ArrayList<Genero> listar() {
        ArrayList<Genero> lista = new ArrayList<>();
        String sql = "SELECT * FROM genero";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Genero(
                    rs.getInt("IDGenero"),
                    rs.getString("Nombre")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar generos: " + e.getMessage());
        }
        return lista;
    }
}
