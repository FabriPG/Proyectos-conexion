
package videoclub;

public class Serie extends Contenido{
    private int temporadas;
    //Contructor 1
    public Serie(int idContenido, String titulo, int anioEstreno, double precioAlquiler, int stock, boolean estado, Genero genero, int temporadas) {
        super(idContenido, titulo, anioEstreno, precioAlquiler, stock, estado, genero);
        this.temporadas = temporadas;
    }
    // Constructor 2
    public Serie(String titulo, int anioEstreno, double precioAlquiler, int stock, Genero genero, int temporadas) {
        super(titulo, anioEstreno, precioAlquiler, stock, genero);
        this.temporadas = temporadas;
    }
    //metodos
    @Override
    public int diasPrestamo() {
        return 7; // plazo de prestamos de series: 7 dias
    }

    @Override
    public void mostrarFicha() {
        System.out.println("[Serie] " + titulo + " (" + anioEstreno + ") - Genero: " + genero + " | Temporadas: " + temporadas + " | Precio: S/" + precioAlquiler + " | Stock: " + stock);
    }
    //setter y getter
    public int getTemporadas() {
        return temporadas;
    }

    public void setTemporadas(int temporadas) {
        this.temporadas = temporadas;
    }
}
