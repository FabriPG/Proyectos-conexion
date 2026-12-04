
package videoclub;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
public class ContenidoDAO {
    //metodos
    public boolean insertar(Contenido c) {
        String sql = "INSERT INTO contenido (Titulo, AnioEstreno, PrecioAlquiler, Stock, Tipo, DuracionMin, Temporadas, Estado, Genero_IDGenero) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getTitulo());
            ps.setInt(2, c.getAnioEstreno());
            ps.setDouble(3, c.getPrecioAlquiler());
            ps.setInt(4, c.getStock());

            if (c instanceof Pelicula) {
                ps.setString(5, "Pelicula");
                ps.setInt(6, ((Pelicula) c).getDuracionMin());
                ps.setNull(7, Types.INTEGER);
            } else if (c instanceof Serie) {
                ps.setString(5, "Serie");
                ps.setNull(6, Types.INTEGER);
                ps.setInt(7, ((Serie) c).getTemporadas());
            }

            ps.setBoolean(8, c.isEstado());
            ps.setInt(9, c.getGenero().getIdGenero());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar contenido: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(Contenido c) {
        String sql = "UPDATE contenido SET Titulo = ?, AnioEstreno = ?, PrecioAlquiler = ?, Stock = ?, Tipo = ?, DuracionMin = ?, Temporadas = ?, Estado = ?, Genero_IDGenero = ? WHERE IDContenido = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getTitulo());
            ps.setInt(2, c.getAnioEstreno());
            ps.setDouble(3, c.getPrecioAlquiler());
            ps.setInt(4, c.getStock());

            if (c instanceof Pelicula) {
                ps.setString(5, "Pelicula");
                ps.setInt(6, ((Pelicula) c).getDuracionMin());
                ps.setNull(7, Types.INTEGER);
            } else if (c instanceof Serie) {
                ps.setString(5, "Serie");
                ps.setNull(6, Types.INTEGER);
                ps.setInt(7, ((Serie) c).getTemporadas());
            }

            ps.setBoolean(8, c.isEstado());
            ps.setInt(9, c.getGenero().getIdGenero());
            ps.setInt(10, c.getIdContenido());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar contenido: " + e.getMessage());
            return false;
        }
    }

    public boolean darDeBaja(int id) {
        String sql = "UPDATE contenido SET Estado = 0 WHERE IDContenido = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al dar de baja contenido: " + e.getMessage());
            return false;
        }
    }

    public Contenido buscarPorId(int id) {
        String sql = "SELECT * FROM contenido WHERE IDContenido = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearContenido(rs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar contenido por ID: " + e.getMessage());
        }
        return null;
    }

    public ArrayList<Contenido> buscarPorTitulo(String titulo) {
        ArrayList<Contenido> lista = new ArrayList<>();
        String sql = "SELECT * FROM contenido WHERE Titulo LIKE ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + titulo + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearContenido(rs));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar contenido por titulo: " + e.getMessage());
        }
        return lista;
    }

    public boolean actualizarStock(int id, int cantidad) {
        String sql = "UPDATE contenido SET Stock = Stock + ? WHERE IDContenido = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, cantidad);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar stock: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<Contenido> listar() {
        ArrayList<Contenido> lista = new ArrayList<>();
        String sql = "SELECT * FROM contenido";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapearContenido(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar contenido: " + e.getMessage());
        }
        return lista;
    }

    private Contenido mapearContenido(ResultSet rs) throws SQLException {
        int id = rs.getInt("IDContenido");
        String titulo = rs.getString("Titulo");
        int anio = rs.getInt("AnioEstreno");
        double precio = rs.getDouble("PrecioAlquiler");
        int stock = rs.getInt("Stock");
        String tipo = rs.getString("Tipo");
        boolean estado = rs.getBoolean("Estado");
        int idGenero = rs.getInt("Genero_IDGenero");

        GeneroDAO generoDAO = new GeneroDAO();
        Genero genero = generoDAO.buscarPorId(idGenero);

        if ("Pelicula".equalsIgnoreCase(tipo)) {
            int duracion = rs.getInt("DuracionMin");
            return new Pelicula(id, titulo, anio, precio, stock, estado, genero, duracion);
        } else {
            int temporadas = rs.getInt("Temporadas");
            return new Serie(id, titulo, anio, precio, stock, estado, genero, temporadas);
        }
    }
}
