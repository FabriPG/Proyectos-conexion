
package videoclub;

import java.util.ArrayList;

public class GestionContenido implements Mantenible{
    private ContenidoDAO dao;
    private GeneroDAO generoDAO;

    public GestionContenido() {
        this.dao = new ContenidoDAO();
        this.generoDAO = new GeneroDAO();
    }

    public void listarGeneros() {
        System.out.println("--- Generos disponibles ---");
        ArrayList<Genero> generos = generoDAO.listar();
        for (Genero g : generos) {
            System.out.println("ID: " + g.getIdGenero()+ " " + g.getNombre());
        }
    }

    @Override
    public void registrar() {
        System.out.println("\n--- REGISTRAR CONTENIDO ---");
        int tipo = Lector.leerEntero("Tipo: 1) Pelicula  2) Serie -> ");
        if (tipo != 1 && tipo != 2) {
            System.out.println("Tipo invalido.");
            return;
        }

        ArrayList<Genero> generos = generoDAO.listar();
        if (generos.isEmpty()) {
            System.out.println("Error: Primero debe registrar al menos un genero.");
            return;
        }
        listarGeneros();
        int idGenero = Lector.leerEntero("Seleccione ID del genero: ");
        Genero genero = generoDAO.buscarPorId(idGenero);
        if (genero == null) {
            System.out.println("Error: El genero seleccionado no existe.");
            return;
        }

        String titulo = Lector.leerTexto("Titulo: ");
        int anio = Lector.leerEntero("Anio de estreno: ");

        double precio;
        do {
            precio = Lector.leerDecimal("Precio de alquiler (> 0): ");
            if (precio <= 0) System.out.println("El precio debe ser mayor que 0.");
        } while (precio <= 0);

        int stock;
        do {
            stock = Lector.leerEntero("Stock (>= 0): ");
            if (stock < 0) System.out.println("El stock no puede ser negativo.");
        } while (stock < 0);

        Contenido nuevo;
        if (tipo == 1) {
            int duracion = Lector.leerEntero("Duracion en minutos: ");
            nuevo = new Pelicula(titulo, anio, precio, stock, genero, duracion);
        } else {
            int temporadas = Lector.leerEntero("Numero de temporadas: ");
            nuevo = new Serie(titulo, anio, precio, stock, genero, temporadas);
        }

        if (dao.insertar(nuevo)) {
            System.out.println("Contenido registrado correctamente.");
        }
    }

    @Override
    public void modificar() {
        System.out.println("\n--- MODIFICAR CONTENIDO ---");
        int id = Lector.leerEntero("ID del contenido a modificar: ");
        Contenido actual = dao.buscarPorId(id);
        if (actual == null) {
            System.out.println("No existe contenido con ID " + id);
            return;
        }

        actual.setTitulo(Lector.leerTexto("Nuevo titulo (" + actual.getTitulo() + "): "));
        actual.setAnioEstreno(Lector.leerEntero("Nuevo anio (" + actual.getAnioEstreno() + "): "));

        double precio;
        do {
            precio = Lector.leerDecimal("Nuevo precio (> 0): ");
            if (precio <= 0) System.out.println("El precio debe ser mayor que 0.");
        } while (precio <= 0);
        actual.setPrecioAlquiler(precio);

        int stock;
        do {
            stock = Lector.leerEntero("Nuevo stock (>= 0): ");
            if (stock < 0) System.out.println("El stock no puede ser negativo.");
        } while (stock < 0);
        actual.setStock(stock);

        listarGeneros();
        int idGenero = Lector.leerEntero("Nuevo ID de genero (" + actual.getGenero().getIdGenero() + "): ");
        Genero g = generoDAO.buscarPorId(idGenero);
        if (g == null) {
            System.out.println("Error: Genero no valido. Modificacion cancelada.");
            return;
        }
        actual.setGenero(g);

        if (actual instanceof Pelicula) {
            int dur = Lector.leerEntero("Nueva duracion en min (" + ((Pelicula) actual).getDuracionMin() + "): ");
            ((Pelicula) actual).setDuracionMin(dur);
        } else if (actual instanceof Serie) {
            int temp = Lector.leerEntero("Nuevas temporadas (" + ((Serie) actual).getTemporadas() + "): ");
            ((Serie) actual).setTemporadas(temp);
        }
        
        String act = Lector.leerTexto("¿Cambiar a Activo? (s/n): ");
        actual.setEstado(act.equalsIgnoreCase("s"));
        
        if (dao.actualizar(actual)) {
            System.out.println("Contenido actualizado correctamente.");
        }
    }

    @Override
    public void listar() {
        System.out.println("\n--- CATALOGO DE CONTENIDO ---");
        ArrayList<Contenido> lista = dao.listar();
        if (lista.isEmpty()) {
            System.out.println("No hay contenido registrado.");
            return;
        }
        for (Contenido c : lista) {
            String est = c.isEstado() ? "Activo" : "Inactivo";
            System.out.print("ID: " + c.getIdContenido() + " [" + est + "] ");
            c.mostrarFicha();
        }
    }

    @Override
    public void buscar() {
        System.out.println("\n--- BUSCAR CONTENIDO ---");
        int op = Lector.leerEntero("Buscar por: 1) ID  2) Titulo -> ");
        if (op == 1) {
            Contenido c = dao.buscarPorId(Lector.leerEntero("Ingrese ID: "));
            if (c != null) {
                c.mostrarFicha();
            } else {
                System.out.println("Contenido no encontrado.");
            }
        } else if (op == 2) {
            String titulo = Lector.leerTexto("Ingrese titulo o palabra clave: ");
            ArrayList<Contenido> lista = dao.buscarPorTitulo(titulo);
            if (lista.isEmpty()) {
                System.out.println("No se encontraron coincidencias.");
            } else {
                for (Contenido c : lista) {
                    c.mostrarFicha();
                }
            }
        } else {
            System.out.println("Opcion invalida.");
        }
    }

    @Override
    public void darDeBaja() {
        System.out.println("\n--- DAR DE BAJA CONTENIDO ---");
        int id = Lector.leerEntero("ID del contenido: ");
        Contenido c = dao.buscarPorId(id);
        if (c == null) {
            System.out.println("No existe contenido con ID " + id);
            return;
        }
        String conf = Lector.leerTexto("¿Dar de baja '" + c.getTitulo() + "'? (s/n): ");
        if (conf.equalsIgnoreCase("s")) {
            if (dao.darDeBaja(id)) {
                System.out.println("Contenido dado de baja (Estado = Inactivo).");
            }
        } else {
            System.out.println("Operacion cancelada.");
        }
    }
}
