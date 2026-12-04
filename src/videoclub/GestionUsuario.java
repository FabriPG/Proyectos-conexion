
package videoclub;
import java.util.ArrayList;
public class GestionUsuario implements Mantenible{
    private UsuarioDAO dao;

    public GestionUsuario() {
        this.dao = new UsuarioDAO();
    }

    @Override
    public void registrar() {
        System.out.println("\n--- REGISTRAR USUARIO ---");
        String dni = Lector.leerDni("DNI (8 digitos): ");
        if (dao.buscarPorDni(dni) != null) {
            System.out.println("Error: El DNI " + dni + " ya existe.");
            return;
        }
        String nombres = Lector.leerTexto("Nombres: ");
        String apellidos = Lector.leerTexto("Apellidos: ");
        String telefono = Lector.leerTexto("Telefono: ");
        String direccion = Lector.leerTexto("Direccion: ");

        Usuario nuevo = new Usuario(dni, nombres, apellidos, telefono, direccion);
        if (dao.insertar(nuevo)) {
            System.out.println("Usuario registrado correctamente.");
        }
    }

    @Override
    public void modificar() {
        System.out.println("\n--- MODIFICAR USUARIO ---");
        int id = Lector.leerEntero("ID del usuario a modificar: ");
        Usuario actual = dao.buscarPorId(id);
        if (actual == null) {
            System.out.println("No existe usuario con ID " + id);
            return;
        }
        String dni = Lector.leerDni("Nuevo DNI (" + actual.getDni() + "): ");
        Usuario conMismoDni = dao.buscarPorDni(dni);
        if (conMismoDni != null && conMismoDni.getIdUsuario() != id) {
            System.out.println("Error: Ese DNI ya pertenece a otro usuario.");
            return;
        }
        actual.setDni(dni);
        actual.setNombres(Lector.leerTexto("Nombres (" + actual.getNombres() + "): "));
        actual.setApellidos(Lector.leerTexto("Apellidos (" + actual.getApellidos() + "): "));
        actual.setTelefono(Lector.leerTexto("Telefono (" + actual.getTelefono() + "): "));
        actual.setDireccion(Lector.leerTexto("Direccion (" + actual.getDireccion() + "): "));
        
        String act = Lector.leerTexto("¿Cambiar a Activo? (s/n): ");
        actual.setEstado(act.equalsIgnoreCase("s"));
        
        if (dao.actualizar(actual)) {
            System.out.println("Usuario actualizado correctamente.");
        }
    }

    @Override
    public void listar() {
        System.out.println("\n--- LISTA DE USUARIOS ---");
        ArrayList<Usuario> lista = dao.listar();
        if (lista.isEmpty()) {
            System.out.println("No hay usuarios registrados.");
            return;
        }
        for (Usuario u : lista) {
            String est = u.isEstado() ? "Activo" : "Inactivo";
            System.out.println("ID: " + u.getIdUsuario() + " DNI: " + u.getDni() + " Nombre: " + u.nombreCompleto() + " Tel: " + u.getTelefono() + " Estado: " + est);
        }
    }

    @Override
    public void buscar() {
        System.out.println("\n--- BUSCAR USUARIO ---");
        int op = Lector.leerEntero("Buscar por: 1) ID  2) DNI -> ");
        Usuario u = null;
        if (op == 1) {
            u = dao.buscarPorId(Lector.leerEntero("Ingrese ID: "));
        } else if (op == 2) {
            u = dao.buscarPorDni(Lector.leerDni("Ingrese DNI: "));
        } else {
            System.out.println("Opcion invalida.");
            return;
        }

        if (u != null) {
            u.mostrarDatos();
            System.out.println("Estado: " + (u.isEstado() ? "Activo" : "Inactivo") + " Registro: " + u.getFechaRegistro());
        } else {
            System.out.println("Usuario no encontrado.");
        }
    }

    @Override
    public void darDeBaja() {
        System.out.println("\n--- DAR DE BAJA USUARIO ---");
        int id = Lector.leerEntero("ID del usuario: ");
        Usuario u = dao.buscarPorId(id);
        if (u == null) {
            System.out.println("No existe usuario con ID " + id);
            return;
        }
        String conf = Lector.leerTexto("¿Dar de baja a " + u.nombreCompleto() + "? (s/n): ");
        if (conf.equalsIgnoreCase("s")) {
            if (dao.darDeBaja(id)) {
                System.out.println("Usuario dado de baja (Estado = Inactivo).");
            }
        } else {
            System.out.println("Operacion cancelada.");
        }
    }
}
