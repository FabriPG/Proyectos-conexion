
package videoclub;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    //atributos estaticos
    private static final String URL = "jdbc:mysql://localhost:3306/videoclub_poo";
    private static final String USUARIO = "root";
    private static final String CLAVE = "";
    //metodo estatico conexion
    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
    
}
