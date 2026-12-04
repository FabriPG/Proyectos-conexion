
package videoclub;

import java.time.LocalDate;
import java.util.ArrayList;

public class Alquiler {
    private int idAlquiler;
    private Usuario usuario;
    private Empleado empleado;
    private LocalDate fechaAlquiler;
    private LocalDate fechaLimite;
    private LocalDate fechaDevolucion;
    private double total;
    private char estado;
    private ArrayList<DetalleAlquiler> detalles;
    //constructor 1
    public Alquiler(int idAlquiler, Usuario usuario, Empleado empleado, LocalDate fechaAlquiler, LocalDate fechaLimite, LocalDate fechaDevolucion, double total, char estado) {
        this.idAlquiler = idAlquiler;
        this.usuario = usuario;
        this.empleado = empleado;
        this.fechaAlquiler = fechaAlquiler;
        this.fechaLimite = fechaLimite;
        this.fechaDevolucion = fechaDevolucion;
        this.total = total;
        this.estado = estado;
        this.detalles = new ArrayList<>();
    }
    //constructor 2
    public Alquiler(Usuario usuario, Empleado empleado, LocalDate fechaAlquiler, LocalDate fechaLimite) {
        this.idAlquiler = 0;
        this.usuario = usuario;
        this.empleado = empleado;
        this.fechaAlquiler = fechaAlquiler;
        this.fechaLimite = fechaLimite;
        this.fechaDevolucion = null;
        this.total = 0;
        this.estado = 'P';
        this.detalles = new ArrayList<>();
    }
    //metodos 
    public void agregarDetalle(Contenido contenido) {
        DetalleAlquiler detalle = new DetalleAlquiler(contenido, contenido.getPrecioAlquiler());
        detalles.add(detalle);
    }

    public double calcularTotal() {
        double suma = 0;
        for (DetalleAlquiler d : detalles) {
            suma += d.getPrecio();
        }
        this.total = suma;
        return this.total;
    }

    public void registrarDevolucion(LocalDate fecha) {
        this.fechaDevolucion = fecha;
        this.estado = 'D';
    }

    public boolean estaVencido(LocalDate fechaActual) {
        return this.estado == 'P' && fechaActual.isAfter(this.fechaLimite);
    }

    public void mostrarBoleta() {
        System.out.println("=========================================");
        System.out.println("            BOLETA DE ALQUILER           ");
        System.out.println("=========================================");
        System.out.println("Cliente:  " + usuario.nombreCompleto());
        System.out.println("Atendido: " + empleado.nombreCompleto());
        System.out.println("Alquiler: " + fechaAlquiler + " | Limite: " + fechaLimite);
        System.out.println("Estado:   " + (estado == 'P' ? "Pendiente" : "Devuelto (" + fechaDevolucion + ")"));
        System.out.println("-----------------------------------------");
        for (DetalleAlquiler d : detalles) {
            System.out.println("- " + d.getContenido().getTitulo() + " (" + d.getContenido().diasPrestamo() + " dias) : S/ " + d.getPrecio());
        }
        System.out.println("-----------------------------------------");
        System.out.println("TOTAL A PAGAR: S/ " + calcularTotal());
        System.out.println("=========================================");
    }
    //setters y getters
    public int getIdAlquiler() {
        return idAlquiler;
    }

    public void setIdAlquiler(int idAlquiler) {
        this.idAlquiler = idAlquiler;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }

    public LocalDate getFechaAlquiler() {
        return fechaAlquiler;
    }

    public void setFechaAlquiler(LocalDate fechaAlquiler) {
        this.fechaAlquiler = fechaAlquiler;
    }

    public LocalDate getFechaLimite() {
        return fechaLimite;
    }

    public void setFechaLimite(LocalDate fechaLimite) {
        this.fechaLimite = fechaLimite;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(LocalDate fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public char getEstado() {
        return estado;
    }

    public void setEstado(char estado) {
        this.estado = estado;
    }

    public ArrayList<DetalleAlquiler> getDetalles() {
        return detalles;
    }

    public void setDetalles(ArrayList<DetalleAlquiler> detalles) {
        this.detalles = detalles;
    }
}
