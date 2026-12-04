
package videoclub;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;

public class AlquilerDAO {
    //Metodos
    public boolean insertar(Alquiler a) {
        String sqlAlquiler = "INSERT INTO alquiler (Usuario_IDUsuario, Empleado_IDEmpleado, FechaAlquiler, FechaLimite, Total, Estado) VALUES (?, ?, ?, ?, ?, ?)";
        String sqlDetalle = "INSERT INTO detallealquiler (Alquiler_IDAlquiler, Contenido_IDContenido, Precio) VALUES (?, ?, ?)";
        ContenidoDAO contenidoDAO = new ContenidoDAO();

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement psAlq = con.prepareStatement(sqlAlquiler, Statement.RETURN_GENERATED_KEYS)) {

            psAlq.setInt(1, a.getUsuario().getIdUsuario());
            psAlq.setInt(2, a.getEmpleado().getIdEmpleado());
            psAlq.setDate(3, Date.valueOf(a.getFechaAlquiler()));
            psAlq.setDate(4, Date.valueOf(a.getFechaLimite()));
            psAlq.setDouble(5, a.calcularTotal());
            psAlq.setString(6, String.valueOf(a.getEstado()));

            if (psAlq.executeUpdate() > 0) {
                try (ResultSet rsKeys = psAlq.getGeneratedKeys()) {
                    if (rsKeys.next()) {
                        int idGenerado = rsKeys.getInt(1);
                        a.setIdAlquiler(idGenerado);

                        try (PreparedStatement psDet = con.prepareStatement(sqlDetalle)) {
                            for (DetalleAlquiler d : a.getDetalles()) {
                                psDet.setInt(1, idGenerado);
                                psDet.setInt(2, d.getContenido().getIdContenido());
                                psDet.setDouble(3, d.getPrecio());
                                psDet.executeUpdate();

                                // Descontar 1 unidad de stock en la BD
                                contenidoDAO.actualizarStock(d.getContenido().getIdContenido(), -1);
                            }
                        }
                        return true;
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al registrar alquiler: " + e.getMessage());
        }
        return false;
    }

    public boolean registrarDevolucion(int idAlquiler, LocalDate fechaDevolucion) {
        Alquiler alq = buscarPorId(idAlquiler);
        if (alq == null || alq.getEstado() == 'D') {
            return false;
        }

        String sql = "UPDATE alquiler SET FechaDevolucion = ?, Estado = 'D' WHERE IDAlquiler = ?";
        ContenidoDAO contenidoDAO = new ContenidoDAO();

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(fechaDevolucion));
            ps.setInt(2, idAlquiler);

            if (ps.executeUpdate() > 0) {
                // Devolver el stock de cada película/serie alquilada
                for (DetalleAlquiler d : alq.getDetalles()) {
                    contenidoDAO.actualizarStock(d.getContenido().getIdContenido(), 1);
                }
                return true;
            }
        } catch (SQLException e) {
            System.out.println("Error al registrar devolucion: " + e.getMessage());
        }
        return false;
    }

    public Alquiler buscarPorId(int id) {
        String sql = "SELECT * FROM alquiler WHERE IDAlquiler = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearAlquiler(rs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar alquiler: " + e.getMessage());
        }
        return null;
    }

    public ArrayList<Alquiler> listar() {
        ArrayList<Alquiler> lista = new ArrayList<>();
        String sql = "SELECT * FROM alquiler";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapearAlquiler(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar alquileres: " + e.getMessage());
        }
        return lista;
    }

    private Alquiler mapearAlquiler(ResultSet rs) throws SQLException {
        int idAlquiler = rs.getInt("IDAlquiler");
        int idUsuario = rs.getInt("Usuario_IDUsuario");
        int idEmpleado = rs.getInt("Empleado_IDEmpleado");
        LocalDate fechaAlq = rs.getDate("FechaAlquiler").toLocalDate();
        LocalDate fechaLim = rs.getDate("FechaLimite").toLocalDate();

        Date sqlFechaDev = rs.getDate("FechaDevolucion");
        LocalDate fechaDev = (sqlFechaDev != null) ? sqlFechaDev.toLocalDate() : null;

        double total = rs.getDouble("Total");
        char estado = rs.getString("Estado").charAt(0);

        Usuario u = new UsuarioDAO().buscarPorId(idUsuario);
        Empleado e = new EmpleadoDAO().buscarPorId(idEmpleado);

        Alquiler alquiler = new Alquiler(idAlquiler, u, e, fechaAlq, fechaLim, fechaDev, total, estado);
        alquiler.setDetalles(listarDetalles(idAlquiler));
        return alquiler;
    }

    private ArrayList<DetalleAlquiler> listarDetalles(int idAlquiler) {
        ArrayList<DetalleAlquiler> detalles = new ArrayList<>();
        String sql = "SELECT * FROM detallealquiler WHERE Alquiler_IDAlquiler = ?";
        ContenidoDAO contenidoDAO = new ContenidoDAO();

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idAlquiler);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int idContenido = rs.getInt("Contenido_IDContenido");
                    double precio = rs.getDouble("Precio");
                    Contenido c = contenidoDAO.buscarPorId(idContenido);
                    detalles.add(new DetalleAlquiler(c, precio));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al listar detalles del alquiler: " + e.getMessage());
        }
        return detalles;
    }
}
