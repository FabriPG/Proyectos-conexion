
package videoclub;

public class Principal {
    public static void main(String[] args) {
        GestionAcceso gestionAcceso = new GestionAcceso();

        // 1. Validar inicio de sesión (máximo 3 intentos)
        if (!gestionAcceso.iniciarSesion()) {
            return;
        }

        // 2. Instanciar todos los módulos de gestión
        GestionContenido gestionContenido = new GestionContenido();
        GestionUsuario gestionUsuario = new GestionUsuario();
        GestionEmpleado gestionEmpleado = new GestionEmpleado();
        GestionGenero gestionGenero = new GestionGenero();
        GestionAlquiler gestionAlquiler = new GestionAlquiler();

        int opcion;
        do {
            System.out.println("\n=========================================");
            System.out.println("      SISTEMA DE GESTION VIDEOCLUB       ");
            System.out.println("=========================================");
            System.out.println("1. Contenido (Peliculas y Series)");
            System.out.println("2. Usuarios");
            System.out.println("3. Empleados");
            System.out.println("4. Generos");
            System.out.println("5. Accesos");
            System.out.println("6. Alquileres");
            System.out.println("0. Salir");
            System.out.println("-----------------------------------------");
            opcion = Lector.leerEntero("Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    subMenu("CONTENIDO", gestionContenido);
                    break;
                case 2:
                    subMenu("USUARIOS", gestionUsuario);
                    break;
                case 3:
                    subMenu("EMPLEADOS", gestionEmpleado);
                    break;
                case 4:
                    subMenu("GENEROS", gestionGenero);
                    break;
                case 5:
                    subMenu("ACCESOS", gestionAcceso);
                    break;
                case 6:
                    subMenuAlquileres(gestionAlquiler);
                    break;
                case 0:
                    System.out.println("Saliendo del sistema. Hasta pronto");
                    break;
                default:
                    System.out.println("Opcion no valida. Intente nuevamente.");
            }
        } while (opcion != 0);
    }

    // Método auxiliar polimórfico que reutiliza la interfaz Mantenible
    public static void subMenu(String titulo, Mantenible gestion) {
        int opcion;
        do {
            System.out.println("\n--- GESTION DE " + titulo + " ---");
            System.out.println("1. Registrar");
            System.out.println("2. Modificar");
            System.out.println("3. Listar");
            System.out.println("4. Buscar");
            System.out.println("5. Dar de baja");
            System.out.println("0. Volver al menu principal");
            opcion = Lector.leerEntero("Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    gestion.registrar();
                    break;
                case 2:
                    gestion.modificar();
                    break;
                case 3:
                    gestion.listar();
                    break;
                case 4:
                    gestion.buscar();
                    break;
                case 5:
                    gestion.darDeBaja();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);
    }

    // Método auxiliar para el submenú de Alquileres
    public static void subMenuAlquileres(GestionAlquiler gestionAlquiler) {
        int opcion;
        do {
            System.out.println("\n--- GESTION DE ALQUILERES ---");
            System.out.println("1. Nuevo Alquiler");
            System.out.println("2. Registrar Devolucion");
            System.out.println("3. Listar Alquileres");
            System.out.println("4. Listar Pendientes");
            System.out.println("5. Ver Boleta por ID");
            System.out.println("6. Listar Vencidos");
            System.out.println("0. Volver al menu principal");
            opcion = Lector.leerEntero("Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    gestionAlquiler.registrarAlquiler();
                    break;
                case 2:
                    gestionAlquiler.registrarDevolucion();
                    break;
                case 3:
                    gestionAlquiler.listar();
                    break;
                case 4:
                    gestionAlquiler.listarPendientes();
                    break;
                case 5:
                    gestionAlquiler.verBoleta();
                    break;
                case 6:
                    gestionAlquiler.listarVencidos();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);
    }
}
