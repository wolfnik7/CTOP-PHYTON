import java.text.SimpleDateFormat;

public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  Sistema de Gestión de Usuarios ");
        System.out.println("========================================");

        try {
            inicializarBaseDeDatos();
            AppGestionUsuarios.menuInteractivo();
        } catch (Exception e) {
            System.err.println("Error fatal en la aplicación: ");
            e.printStackTrace();
        }
    }

    private static void inicializarBaseDeDatos() {
        try {
            UsuarioDAO dao = new UsuarioDAO();

            if (dao.getAllUsuarios().isEmpty()) {
                System.out.println("Inicializando la base de datos con usuarios...");

                if (dao.insertUsuario(new Usuario(1, "Ana López", "ana@email.com")) &&
                        dao.insertUsuario(new Usuario(2, "Pedro García", "pedro@email.com")) &&
                        dao.insertUsuario(new Usuario(3, "María Sánchez", "maria@email.com"))) {

                    System.out.println("Usuarios insertados correctamente.");
                }
                System.out.println("----------------------------------------");
            }
        } catch (Exception e) {
            System.err.println("Error al inicializar la base de datos: " + e.getMessage());
        }
    }
}