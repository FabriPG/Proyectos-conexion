
package videoclub;
import java.time.LocalDate;
public class Usuario extends Persona{
    private int idUsuario;
    private String direccion;
    private LocalDate fechaRegistro;
    private boolean estado;
    //Primer constructor
    public Usuario(int idUsuario, String dni, String nombres, String apellidos, String telefono, String direccion, LocalDate fechaRegistro, boolean estado) {
        super(dni, nombres, apellidos, telefono);
        this.idUsuario = idUsuario;
        this.direccion = direccion;
        this.fechaRegistro = fechaRegistro;
        this.estado = estado;
    }
    //2do Constructor
    public Usuario(String dni, String nombres, String apellidos, String telefono, String direccion) {
        super(dni, nombres, apellidos, telefono);
        this.idUsuario = 0;
        this.direccion = direccion;
        this.fechaRegistro = LocalDate.now();
        this.estado = true;
    }
    //Metodos
    @Override
    public void mostrarDatos() {
        System.out.println("Usuario: " + nombreCompleto() + " DNI: " + getDni() + " Tel: " + getTelefono() + " Dir: " + direccion);
    }
    
    //Setters y Getters
    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }
    
}
