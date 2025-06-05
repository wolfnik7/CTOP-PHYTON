package Main;

import Modelo.Usuario;
import Servicio.UsuarioServicio;
import dao.UsuarioDAO;
import dao.UsuarioDestinoDAO;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static int totalProcesados = 0;
    private static int totalInsertados = 0;
    private static int totalDuplicados = 0;
    private static int erroresInesperados = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Listar todos los usuarios");
            System.out.println("2. Insertar usuarios válidos");
            System.out.println("3. Ver resumen de operaciones");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();

            switch (opcion) {
                case 1: listarUsuarios(); break;
                case 2: insertarUsuarios(); break;
                case 3: mostrarResumen(); break;
                case 0: System.out.println("¡Hasta luego!"); break;
                default: System.out.println("Opción no válida");
            }
        } while (opcion != 0);

        scanner.close();
    }

    private static void mostrarResumen() {
        System.out.println("\n=== RESUMEN DE OPERACIONES ===");
        System.out.println("Total usuarios procesados: " + totalProcesados);
        System.out.println("Usuarios insertados: " + totalInsertados);
        System.out.println("Usuarios duplicados: " + totalDuplicados);
        System.out.println("Errores inesperados: " + erroresInesperados);
    }

    private static void insertarUsuarios() {
        UsuarioDestinoDAO usuarioDestinoDAO = null;
        try {
            usuarioDestinoDAO = new UsuarioDestinoDAO();
            if (!usuarioDestinoDAO.probarConexion()) {
                System.out.println("Error al conectar a empresa_destino");
                return;
            }

            UsuarioDAO usuarioDAO = new UsuarioDAO();
            UsuarioServicio usuarioServicio = new UsuarioServicio();
            List<Usuario> usuarios = usuarioDAO.getAllUsuarios();
            List<Usuario> usuariosValidos = new ArrayList<>();


            for (Usuario usuario : usuarios) {
                if (usuarioServicio.validarUsuario(usuario)) {
                    usuariosValidos.add(usuario);
                }
            }


            Usuario usuarioConError = new Usuario(
                    usuariosValidos.get(0).getId(),
                    null,
                    "error@test.com",
                    LocalDate.now()
            );
            usuariosValidos.add(usuarioConError);

            if (!usuariosValidos.isEmpty()) {
                System.out.println("Iniciando inserción de usuarios válidos...");
                ResultadoOperacion resultado = usuarioDestinoDAO.insertarUsuariosValidos(usuariosValidos);

                totalProcesados += resultado.getTotalProcesados();
                totalInsertados += resultado.getInsertados();
                totalDuplicados += resultado.getDuplicados();
                erroresInesperados += resultado.getErrores();
            } else {
                System.out.println("No hay usuarios válidos para insertar.");
            }

        } catch (SQLException e) {
            System.err.println("Error de base de datos: " + e.getMessage());
            erroresInesperados++;
        } finally {
            if (usuarioDestinoDAO != null) {
                usuarioDestinoDAO.cerrarConexion();
            }
        }
    }
    private static void listarUsuarios() {
        try {
            UsuarioDAO usuarioDAO = new UsuarioDAO();
            UsuarioServicio usuarioServicio = new UsuarioServicio();
            List<Usuario> usuarios = usuarioDAO.getAllUsuarios();

            if (usuarios.isEmpty()) {
                System.out.println("No se encontraron usuarios.");
                return;
            }

            System.out.println("\n=== LISTA DE USUARIOS ===");
            System.out.println("--------------------------------------------------");
            for (Usuario usuario : usuarios) {
                boolean esValido = usuarioServicio.validarUsuario(usuario);

            }
            System.out.println("--------------------------------------------------");

        } catch (SQLException e) {
            System.err.println("Error al listar usuarios: " + e.getMessage());
            erroresInesperados++;
        }
    }
}