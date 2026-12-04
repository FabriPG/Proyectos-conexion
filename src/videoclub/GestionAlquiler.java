
package videoclub;

import java.time.LocalDate;
import java.util.ArrayList;

public class GestionAlquiler {
    private AlquilerDAO dao;
    private UsuarioDAO usuarioDAO;
    private EmpleadoDAO empleadoDAO;
    private ContenidoDAO contenidoDAO;
    //constructor
    public GestionAlquiler() {
        this.dao = new AlquilerDAO();
        this.usuarioDAO = new UsuarioDAO();
        this.empleadoDAO = new EmpleadoDAO();
        this.contenidoDAO = new ContenidoDAO();
    }
    //metodos
    public void registrarAlquiler() {
        System.out.println("\n--- NUEVO ALQUILER ---");

        //Seleccionar Usuario activo
        int idUsuario = Lector.leerEntero("ID del Usuario (cliente): ");
        Usuario usuario = usuarioDAO.buscarPorId(idUsuario);
        if (usuario == null || !usuario.isEstado()) {
            System.out.println("Error: Usuario no encontrado o se encuentra inactivo.");
            return;
        }

        //Seleccionar Empleado activo
        int idEmpleado = Lector.leerEntero("ID del Empleado que atiende: ");
        Empleado empleado = empleadoDAO.buscarPorId(idEmpleado);
        if (empleado == null || !empleado.isEstado()) {
            System.out.println("Error: Empleado no encontrado o se encuentra inactivo.");
            return;
        }

        //Crear alquiler provisional
        LocalDate hoy = LocalDate.now();
        Alquiler alquiler = new Alquiler(usuario, empleado, hoy, hoy.plusDays(3));

        int maxDias = 0;
        String continuar;

        do {
            int idContenido = Lector.leerEntero("ID de la Pelicula/Serie a alquilar: ");
            Contenido c = contenidoDAO.buscarPorId(idContenido);

            if (c == null || !c.isEstado()) {
                System.out.println("Error: Contenido no encontrado o inactivo.");
            } else if (!c.hayStock()) {
                System.out.println("Error: No hay stock disponible para '" + c.getTitulo() + "'.");
            } else {
                // Evitar agregar el mismo contenido dos veces en el mismo alquiler
                boolean yaAgregado = false;
                for (DetalleAlquiler d : alquiler.getDetalles()) {
                    if (d.getContenido().getIdContenido() == idContenido) {
                        yaAgregado = true;
                        break;
                    }
                }

                if (yaAgregado) {
                    System.out.println("Ese titulo ya está en la lista de este alquiler.");
                } else {
                    alquiler.agregarDetalle(c);
                    if (c.diasPrestamo() > maxDias) {
                        maxDias = c.diasPrestamo();
                    }
                    System.out.println("Agregado: " + c.getTitulo() + " (S/ " + c.getPrecioAlquiler() + ")");
                }
            }

            continuar = Lector.leerTexto("Agregar otro titulo? (s/n): ");
        } while (continuar.equalsIgnoreCase("s"));

        if (alquiler.getDetalles().isEmpty()) {
            System.out.println("Alquiler cancelado: no se agrego ningun contenido.");
            return;
        }

        // Ajusta la fecha límite segun el mayor plazo
        alquiler.setFechaLimite(hoy.plusDays(maxDias));

        if (dao.insertar(alquiler)) {
            System.out.println("\nAlquiler registrado con exito (ID: " + alquiler.getIdAlquiler() + ")");
            alquiler.mostrarBoleta();
        }
    }

    public void registrarDevolucion() {
        System.out.println("\n--- REGISTRAR DEVOLUCION ---");
        int id = Lector.leerEntero("ID del Alquiler a devolver: ");
        Alquiler alq = dao.buscarPorId(id);

        if (alq == null) {
            System.out.println("No existe un alquiler con ID " + id);
            return;
        }
        if (alq.getEstado() == 'D') {
            System.out.println("Este alquiler ya fue devuelto el " + alq.getFechaDevolucion());
            return;
        }

        alq.mostrarBoleta();
        String conf = Lector.leerTexto("Confirmar devolucion con fecha de hoy? (s/n): ");
        if (conf.equalsIgnoreCase("s")) {
            if (dao.registrarDevolucion(id, LocalDate.now())) {
                System.out.println("Devolucion registrada y stock restaurado correctamente.");
            }
        } else {
            System.out.println("Operacion cancelada.");
        }
    }

    public void listar() {
        System.out.println("\n--- HISTORIAL DE ALQUILERES ---");
        ArrayList<Alquiler> lista = dao.listar();
        if (lista.isEmpty()) {
            System.out.println("No hay alquileres registrados.");
            return;
        }
        for (Alquiler a : lista) {
            String estadoTxt = (a.getEstado() == 'P') ? "Pendiente" : "Devuelto (" + a.getFechaDevolucion() + ")";
            System.out.println("ID: " + a.getIdAlquiler()
                    + " | Cliente: " + a.getUsuario().nombreCompleto()
                    + " | Fecha: " + a.getFechaAlquiler()
                    + " | Limite: " + a.getFechaLimite()
                    + " | Total: S/ " + a.getTotal()
                    + " | Estado: " + estadoTxt);
        }
    }

    public void verBoleta() {
        System.out.println("\n--- CONSULTAR BOLETA DE ALQUILER ---");
        int id = Lector.leerEntero("Ingrese ID del Alquiler: ");
        Alquiler a = dao.buscarPorId(id);
        if (a != null) {
            a.mostrarBoleta();
        } else {
            System.out.println("Alquiler no encontrado.");
        }
    }

    public void listarVencidos() {
        System.out.println("\n--- ALQUILERES VENCIDOS ---");
        ArrayList<Alquiler> lista = dao.listar();
        LocalDate hoy = LocalDate.now();
        boolean hayVencidos = false;

        for (Alquiler a : lista) {
            if (a.estaVencido(hoy)) {
                hayVencidos = true;
                System.out.println("ID: " + a.getIdAlquiler()
                        + " | Cliente: " + a.getUsuario().nombreCompleto()
                        + " | Tel: " + a.getUsuario().getTelefono()
                        + " | Vencio el: " + a.getFechaLimite()
                        + " | Total: S/ " + a.getTotal());
            }
        }

        if (!hayVencidos) {
            System.out.println("No hay alquileres vencidos a la fecha.");
        }
    }
    
    public void listarPendientes() {
        System.out.println("\n--- ALQUILERES PENDIENTES ---");
        ArrayList<Alquiler> lista = dao.listar();
        boolean hayPendientes = false;

        for (Alquiler a : lista) {
            if (a.getEstado() == 'P') {
                hayPendientes = true;
                System.out.println("ID: " + a.getIdAlquiler()
                        + " Cliente: " + a.getUsuario().nombreCompleto()
                        + " Fecha: " + a.getFechaAlquiler()
                        + " Limite: " + a.getFechaLimite()
                        + " Total: S/ " + a.getTotal());
            }
        }

        if (!hayPendientes) {
            System.out.println("No hay alquileres pendientes.");
        }
    }
}
