
package videoclub;

import java.util.ArrayList;

public class GestionEmpleado implements Mantenible{
    private EmpleadoDAO dao;

    public GestionEmpleado() {
        this.dao = new EmpleadoDAO();
    }

    @Override
    public void registrar() {
        System.out.println("\n--- REGISTRAR EMPLEADO ---");
        String dni = Lector.leerDni("DNI (8 digitos): ");
        if (dao.buscarPorDni(dni) != null) {
            System.out.println("Error: El DNI " + dni + " ya existe.");
            return;
        }
        String nombres = Lector.leerTexto("Nombres: ");
        String apellidos = Lector.leerTexto("Apellidos: ");
        String telefono = Lector.leerTexto("Telefono: ");
        String cargo = Lector.leerTexto("Cargo: ");

        Empleado nuevo = new Empleado(dni, nombres, apellidos, telefono, cargo);
        if (dao.insertar(nuevo)) {
            System.out.println("Empleado registrado correctamente.");
        }
    }

    @Override
    public void modificar() {
        System.out.println("\n--- MODIFICAR EMPLEADO ---");
        int id = Lector.leerEntero("ID del empleado a modificar: ");
        Empleado actual = dao.buscarPorId(id);
        if (actual == null) {
            System.out.println("No existe empleado con ID " + id);
            return;
        }
        String dni = Lector.leerDni("Nuevo DNI (" + actual.getDni() + "): ");
        Empleado conMismoDni = dao.buscarPorDni(dni);
        if (conMismoDni != null && conMismoDni.getIdEmpleado() != id) {
            System.out.println("Error: Ese DNI ya pertenece a otro empleado.");
            return;
        }
        actual.setDni(dni);
        actual.setNombres(Lector.leerTexto("Nombres (" + actual.getNombres() + "): "));
        actual.setApellidos(Lector.leerTexto("Apellidos (" + actual.getApellidos() + "): "));
        actual.setTelefono(Lector.leerTexto("Telefono (" + actual.getTelefono() + "): "));
        actual.setCargo(Lector.leerTexto("Cargo (" + actual.getCargo() + "): "));
        
        String act = Lector.leerTexto("¿Cambiar a Activo? (s/n): ");
        actual.setEstado(act.equalsIgnoreCase("s"));
        
        if (dao.actualizar(actual)) {
            System.out.println("Empleado actualizado correctamente.");
        }
    }

    @Override
    public void listar() {
        System.out.println("\n--- LISTA DE EMPLEADOS ---");
        ArrayList<Empleado> lista = dao.listar();
        if (lista.isEmpty()) {
            System.out.println("No hay empleados registrados.");
            return;
        }
        for (Empleado e : lista) {
            String est = e.isEstado() ? "Activo" : "Inactivo";
            System.out.println("ID: " + e.getIdEmpleado() + " DNI: " + e.getDni() + " Nombre: " + e.nombreCompleto() + " Cargo: " + e.getCargo() + " Estado: " + est);
        }
    }

    @Override
    public void buscar() {
        System.out.println("\n--- BUSCAR EMPLEADO ---");
        int op = Lector.leerEntero("Buscar por: 1) ID  2) DNI -> ");
        Empleado e = null;
        if (op == 1) {
            e = dao.buscarPorId(Lector.leerEntero("Ingrese ID: "));
        } else if (op == 2) {
            e = dao.buscarPorDni(Lector.leerDni("Ingrese DNI: "));
        } else {
            System.out.println("Opcion invalida.");
            return;
        }

        if (e != null) {
            e.mostrarDatos();
            System.out.println("Estado: " + (e.isEstado() ? "Activo" : "Inactivo"));
        } else {
            System.out.println("Empleado no encontrado.");
        }
    }

    @Override
    public void darDeBaja() {
        System.out.println("\n--- DAR DE BAJA EMPLEADO ---");
        int id = Lector.leerEntero("ID del empleado: ");
        Empleado e = dao.buscarPorId(id);
        if (e == null) {
            System.out.println("No existe empleado con ID " + id);
            return;
        }
        String conf = Lector.leerTexto("¿Dar de baja a " + e.nombreCompleto() + "? (s/n): ");
        if (conf.equalsIgnoreCase("s")) {
            if (dao.darDeBaja(id)) {
                System.out.println("Empleado dado de baja (Estado = Inactivo).");
            }
        } else {
            System.out.println("Operacion cancelada.");
        }
    }
}
