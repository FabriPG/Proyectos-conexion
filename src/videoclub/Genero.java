
package videoclub;

public class Genero {
    private int idGenero;
    private String nombre;
    //constructor 1
    public Genero(int idGenero, String nombre) {
        this.idGenero = idGenero;
        this.nombre = nombre;
    }
    //constructor 2
    public Genero(String nombre) {
        this.idGenero = 0;
        this.nombre = nombre;
    }
    //metodos
    @Override
    public String toString() {
        return nombre;
    }
    //getters y setters
    public int getIdGenero() {
        return idGenero;
    }

    public void setIdGenero(int idGenero) {
        this.idGenero = idGenero;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    
    
}
