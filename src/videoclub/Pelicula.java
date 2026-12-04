
package videoclub;

public class Pelicula extends Contenido{
    private int duracionMin;
    //constructor 1
    public Pelicula(int idContenido, String titulo, int anioEstreno, double precioAlquiler, int stock, boolean estado, Genero genero, int duracionMin) {
        super(idContenido, titulo, anioEstreno, precioAlquiler, stock, estado, genero);
        this.duracionMin = duracionMin;
    }
    //contructor 2
    public Pelicula(String titulo, int anioEstreno, double precioAlquiler, int stock, Genero genero, int duracionMin) {
        super(titulo, anioEstreno, precioAlquiler, stock, genero);
        this.duracionMin = duracionMin;
    }
    //metodos
    @Override
    public int diasPrestamo() {
        return 3; // Plazo de Prestamo de peliculas: 3 dias
    }
    
    @Override
    public void mostrarFicha() {
        System.out.println("[Pelicula] " + titulo + " (" + anioEstreno + ") - Genero: " + genero + " | Duracion: " + duracionMin + " min | Precio: S/" + precioAlquiler + " | Stock: " + stock);
    }
    //getters y setters
    public int getDuracionMin() {
        return duracionMin;
    }

    public void setDuracionMin(int duracionMin) {
        this.duracionMin = duracionMin;
    }
}
