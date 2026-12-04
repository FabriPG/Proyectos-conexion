
package videoclub;

public abstract class Contenido {
    protected int idContenido;
    protected String titulo;
    protected int anioEstreno;
    protected double precioAlquiler;
    protected int stock;
    protected boolean estado;
    protected Genero genero;
    //contructor 1
    public Contenido(int idContenido, String titulo, int anioEstreno, double precioAlquiler, int stock, boolean estado, Genero genero) {
        this.idContenido = idContenido;
        this.titulo = titulo;
        this.anioEstreno = anioEstreno;
        this.precioAlquiler = precioAlquiler;
        this.stock = stock;
        this.estado = estado;
        this.genero = genero;
    }
    //constructor 2
    public Contenido(String titulo, int anioEstreno, double precioAlquiler, int stock, Genero genero) {
        this.idContenido = 0;
        this.titulo = titulo;
        this.anioEstreno = anioEstreno;
        this.precioAlquiler = precioAlquiler;
        this.stock = stock;
        this.estado = true;
        this.genero = genero;
    }
    //metodos
    public boolean hayStock() {
        return stock > 0;
    }
    
    public void descontarStock() {
        if (stock > 0) {
            stock--;
        }
    }
    
    public void aumentarStock() {
        stock++;
    }
    
    public abstract int diasPrestamo();
    
    public abstract void mostrarFicha();
    
    //getters y setters
    public int getIdContenido() {
        return idContenido;
    }

    public void setIdContenido(int idContenido) {
        this.idContenido = idContenido;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAnioEstreno() {
        return anioEstreno;
    }

    public void setAnioEstreno(int anioEstreno) {
        this.anioEstreno = anioEstreno;
    }

    public double getPrecioAlquiler() {
        return precioAlquiler;
    }

    public void setPrecioAlquiler(double precioAlquiler) {
        this.precioAlquiler = precioAlquiler;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }
}
