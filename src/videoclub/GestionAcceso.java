
package videoclub;
import java.util.ArrayList;
public class GestionAcceso implements Mantenible{
    private AccesoDAO dao;
    //contructor
    public GestionAcceso() {
        this.dao = new AccesoDAO();
    }
    //metodos
    public boolean iniciarSesion() {
        System.out.println("\n=== INICIO DE SESION ===");
        for (int intento = 1; intento <= 3; intento++) {
            String login = Lector.leerTexto("Usuario: ");
            String clave = Lector.leerTexto("Clave: ");

            if (dao.validar(login, clave)) {
                System.out.println("Bienvenido, " + login);
                return true;
            } else {
                System.out.println("Credenciales incorrectas. Intento " + intento + " de 3.");
            }
        }
        System.out.println("Se agotaron los 3 intentos. Sistema bloqueado.");
        return false;
    }
    
    @Override
    public void registrar() {
        System.out.println("\n--- REGISTRAR ACCESO ---");
        String login = Lector.leerTexto("Nuevo login: ");
        if (dao.buscarPorLogin(login) != null) {
            System.out.println("Error: El login '" + login + "' ya existe.");
            return;
        }
        String clave = Lector.leerTexto("Clave: ");
        if (dao.insertar(new Acceso(login, clave))) {
            System.out.println("Acceso registrado correctamente.");
        }
    }   
    
    @Override
    public void modificar() {
        System.out.println("\n--- MODIFICAR ACCESO ---");
        int codigo = Lector.leerEntero("Codigo del acceso a modificar: ");
        Acceso actual = dao.buscarPorId(codigo);
        if (actual == null) {
            System.out.println("No se encontro un acceso con codigo " + codigo);
            return;
        }
        String nuevoLogin = Lector.leerTexto("Nuevo login (" + actual.getLogin() + "): ");
        Acceso repetido = dao.buscarPorLogin(nuevoLogin);
        if (repetido != null && repetido.getCodigo() != codigo) {
            System.out.println("Error: Ese login ya esta en uso.");
            return;
        }
        String nuevaClave = Lector.leerTexto("Nueva clave: ");
        actual.setLogin(nuevoLogin);
        actual.setClave(nuevaClave);
        if (dao.actualizar(actual)) {
            System.out.println("Acceso actualizado correctamente.");
        }
    }
    
    @Override
    public void listar() {
        System.out.println("\n--- LISTA DE ACCESOS ---");
        ArrayList<Acceso> lista = dao.listar();
        if (lista.isEmpty()) {
            System.out.println("No hay accesos registrados.");
            return;
        }
        for (Acceso a : lista) {
            System.out.println("Codigo: " + a.getCodigo() + " Login: " + a.getLogin());
        }
    }
    
    @Override
    public void buscar() {
        System.out.println("\n--- BUSCAR ACCESO ---");
        int op = Lector.leerEntero("Buscar por: 1) Codigo  2) Login -> ");
        Acceso encontrado = null;
        if (op == 1) {
            int codigo = Lector.leerEntero("Ingrese codigo: ");
            encontrado = dao.buscarPorId(codigo);
        } else if (op == 2) {
            String login = Lector.leerTexto("Ingrese login: ");
            encontrado = dao.buscarPorLogin(login);
        } else {
            System.out.println("Opcion invalida.");
            return;
        }

        if (encontrado != null) {
            System.out.println("Encontrado -> Codigo: " + encontrado.getCodigo() + " Login: " + encontrado.getLogin());
        } else {
            System.out.println("Acceso no encontrado.");
        }
    }
    
    @Override
    public void darDeBaja() {
        System.out.println("\n--- ELIMINAR ACCESO ---");
        if (dao.listar().size() <= 1) {
            System.out.println("Error: No se puede eliminar el unico acceso disponible del sistema.");
            return;
        }

        int codigo = Lector.leerEntero("Codigo del acceso a eliminar: ");
        Acceso actual = dao.buscarPorId(codigo);
        if (actual == null) {
            System.out.println("No se encontro un acceso con codigo " + codigo);
            return;
        }
        String conf = Lector.leerTexto("¿Seguro que desea eliminar '" + actual.getLogin() + "'? (s/n): ");
        if (conf.equalsIgnoreCase("s")) {
            if (dao.eliminar(codigo)) {
                System.out.println("Acceso eliminado.");
            }
        } else {
            System.out.println("Operacion cancelada.");
        }
    }
}
