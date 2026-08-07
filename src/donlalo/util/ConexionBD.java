package donlalo.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase responsable únicamente de abrir conexiones a la base de datos.
 * Antes, cada modelo (Producto, Usuario, Vendedor, Favorito) repetía
 * la misma URL, usuario y contraseña. Centralizarlo aquí:
 *  - Evita repetir el mismo código en cada clase (DRY).
 *  - Si cambia el usuario/contraseña de la BD, solo se edita un lugar.
 *  - Es el único punto de la app que sabe que la BD es PostgreSQL.
 */
public class ConexionBD {

    private static final String URL = "jdbc:postgresql://localhost:5432/donlalo";
    private static final String USUARIO = "postgres";
    private static final String CONTRASEÑA = "carlo1s257";

    private ConexionBD() {
        // Clase de utilidad: no se debe instanciar.
    }

    public static Connection obtener() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CONTRASEÑA);
    }
}
