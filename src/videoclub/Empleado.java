
package videoclub;

public class Empleado extends Persona{
    private int idEmpleado;
    private String cargo;
    private boolean estado;
    //1er constructor 
    public Empleado(int idEmpleado, String dni, String nombres, String apellidos, String telefono, String cargo, boolean estado) {
        super(dni, nombres, apellidos, telefono);
        this.idEmpleado = idEmpleado;
        this.cargo = cargo;
        this.estado = estado;
    }
    //2do constructor
    public Empleado(String dni, String nombres, String apellidos, String telefono, String cargo) {
        super(dni, nombres, apellidos, telefono);
        this.idEmpleado = 0;
        this.cargo = cargo;
        this.estado = true;
    }
    //metodos
    @Override
    public void mostrarDatos() {
        System.out.println("Empleado: " + nombreCompleto() + " DNI: " + getDni() + " Cargo: " + cargo);
    }
    //Getters y setters
    public int getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }
}
