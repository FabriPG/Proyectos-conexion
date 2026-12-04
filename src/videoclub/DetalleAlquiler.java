
package videoclub;

public class DetalleAlquiler {
    private Contenido contenido;
    private double precio;
    //contructor 
    public DetalleAlquiler(Contenido contenido, double precio) {
        this.contenido = contenido;
        this.precio = precio;
    }
    //getters y setters
    public Contenido getContenido() {
        return contenido;
    }

    public void setContenido(Contenido contenido) {
        this.contenido = contenido;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    
    
}
