
package videoclub;

public class Acceso {
    private int codigo;
    private String login;
    private String clave;
    //constructor 1
    public Acceso(int codigo, String login, String clave) {
        this.codigo = codigo;
        this.login = login;
        this.clave = clave;
    }
    //constructor 2
    public Acceso(String login, String clave) {
        this.codigo = 0;
        this.login = login;
        this.clave = clave;
    }
    //getters y setters
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }
    
    
    
    
}
