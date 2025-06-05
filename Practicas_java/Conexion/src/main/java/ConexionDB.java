import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    private static final String URL = "jdbc:mariadb://localhost:3306/jdbc";

    private static final String USUARIO_CORRECTO = "frabaigar";

    private static final String USUARIO_INCORRECTO = "usuario_inexistente";
    private static final String CONTRASEÑA = "foc";


    private static boolean usarCredencialesIncorrectas = false;


    public static void simularFalloConexion(boolean usar) {
        usarCredencialesIncorrectas = usar;
    }


    public static Connection obtenerConexion() throws SQLException {
        String usuarioActual = usarCredencialesIncorrectas ? USUARIO_INCORRECTO : USUARIO_CORRECTO;
        Connection conexion = null;

        try {
            conexion = DriverManager.getConnection(URL, usuarioActual, CONTRASEÑA);
            System.out.println("¡Conexión exitosa a la base de datos!");
            return conexion;
        } catch (SQLException e) {
            System.err.println("Error al conectar a la base de datos: " + e.getMessage());
            throw e;
        }
    }


    public static void cerrarConexion(Connection conexion) {
        if (conexion != null) {
            try {
                conexion.close();
                System.out.println("Conexión cerrada correctamente.");
            } catch (SQLException e) {
                System.err.println("Error al cerrar la conexión: " + e.getMessage());
            }
        }
    }
}
