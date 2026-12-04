
package videoclub;
import java.util.ArrayList;
public class GestionGenero implements Mantenible{
    private GeneroDAO dao;

    public GestionGenero() {
        this.dao = new GeneroDAO();
    }

    @Override
    public void registrar() {
        System.out.println("\n--- REGISTRAR GENERO ---");
        String nombre = Lector.leerTexto("Nombre del genero: ");
        if (dao.insertar(new Genero(nombre))) {
            System.out.println("Genero registrado correctamente.");
        }
    }

    @Override
    public void modificar() {
        System.out.println("\n--- MODIFICAR GENERO ---");
        int id = Lector.leerEntero("ID del genero a modificar: ");
        Genero actual = dao.buscarPorId(id);
        if (actual == null) {
            System.out.println("No existe un genero con ID " + id);
            return;
        }
        String nuevoNombre = Lector.leerTexto("Nuevo nombre (" + actual.getNombre() + "): ");
        actual.setNombre(nuevoNombre);
        if (dao.actualizar(actual)) {
            System.out.println("Genero actualizado correctamente.");
        }
    }

    @Override
    public void listar() {
        System.out.println("\n--- LISTA DE GENEROS ---");
        ArrayList<Genero> lista = dao.listar();
        if (lista.isEmpty()) {
            System.out.println("No hay generos registrados.");
            return;
        }
        for (Genero g : lista) {
            System.out.println("ID: " + g.getIdGenero() + " Nombre: " + g.getNombre());
        }
    }

    @Override
    public void buscar() {
        System.out.println("\n--- BUSCAR GENERO ---");
        int id = Lector.leerEntero("Ingrese ID del genero: ");
        Genero g = dao.buscarPorId(id);
        if (g != null) {
            System.out.println("Encontrado -> ID: " + g.getIdGenero() + " Nombre: " + g.getNombre());
        } else {
            System.out.println("Genero no encontrado.");
        }
    }

    @Override
    public void darDeBaja() {
        System.out.println("\n--- ELIMINAR GENERO ---");
        int id = Lector.leerEntero("ID del genero a eliminar: ");
        Genero g = dao.buscarPorId(id);
        if (g == null) {
            System.out.println("No existe un genero con ID " + id);
            return;
        }
        String conf = Lector.leerTexto("¿Eliminar '" + g.getNombre() + "'? (s/n): ");
        if (conf.equalsIgnoreCase("s")) {
            if (dao.eliminar(id)) {
                System.out.println("Genero eliminado correctamente.");
            }
        } else {
            System.out.println("Operacion cancelada.");
        }
    }
}
