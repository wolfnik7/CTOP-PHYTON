import java.text.SimpleDateFormat;

import java.util.List;
import java.util.Scanner;
import java.text.ParseException;

public class AppGestionUsuarios {
    private static Scanner scanner = new Scanner(System.in);
    private static UsuarioDAO usuarioDAO = new UsuarioDAO();


    public static void listarUsuarios() {
        System.out.println("\n--- LISTADO DE USUARIOS ---");
        try {
            List<Usuario> usuarios = usuarioDAO.getAllUsuarios();

            if (usuarios.isEmpty()) {
                System.out.println("No hay usuarios registrados.");
            } else {
                System.out.println("ID\tNOMBRE\t\t\tEMAIL\t\t\t");
                System.out.println("----------------------------------------------------------------------------------");
                for (Usuario u : usuarios) {
                    System.out.printf("%d\t%-20s\t%-20s\n",
                        u.getId(),
                        u.getNombre(),
                        u.getEmail());
                }
                System.out.println("\nTotal: " + usuarios.size() + " usuarios");
            }
        } catch (Exception e) {
            System.err.println("Error al listar usuarios: " + e.getMessage());
        }
    }

    public static void menuInteractivo() {
        boolean salir = false;

        while (!salir) {
            mostrarMenu();
            int opcion = obtenerOpcion();

            switch (opcion) {
                case 1 -> listarUsuarios();
                case 2 -> insertarUsuario();
                case 3 -> modificarEmailUsuario();
                case 4 -> eliminarUsuario();
                case 0 -> {
                    salir = true;
                    System.out.println("¡Hasta pronto!");
                }
                default -> System.out.println("Opción no válida. Por favor, intente de nuevo.");
            }
        }
        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n===== GESTIÓN DE USUARIOS =====");
        System.out.println("1. Listar todos los usuarios");
        System.out.println("2. Insertar nuevo usuario");
        System.out.println("3. Modificar email de usuario");
        System.out.println("4. Eliminar usuario");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static int obtenerOpcion() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void insertarUsuario() {
        System.out.println("\n--- INSERTAR NUEVO USUARIO ---");
        try {
            System.out.print("ID: ");
            int id = Integer.parseInt(scanner.nextLine());

            System.out.print("Nombre: ");
            String nombre = scanner.nextLine();

            System.out.print("Email: ");
            String email = scanner.nextLine();

            Usuario nuevoUsuario = new Usuario(id, nombre, email);

            if (usuarioDAO.insertUsuario(nuevoUsuario)) {
                System.out.println("Usuario insertado correctamente.");
            } else {
                System.out.println("No se pudo insertar el usuario.");
            }
        } catch (NumberFormatException e) {
            System.err.println("El ID debe ser un número entero.");
        } catch (Exception e) {
            System.err.println("Error al insertar usuario: " + e.getMessage());
        }
    }

    private static void modificarEmailUsuario() {
        System.out.println("\n--- MODIFICAR EMAIL DE USUARIO ---");
        try {
            System.out.print("ID del usuario a modificar: ");
            int id = Integer.parseInt(scanner.nextLine());

            System.out.print("Nuevo email: ");
            String nuevoEmail = scanner.nextLine();

            if (usuarioDAO.updateUsuarios(id, nuevoEmail)) {
                System.out.println("Email actualizado correctamente.");
            } else {
                System.out.println("No se pudo actualizar el email. Verifique el ID del usuario.");
            }
        } catch (NumberFormatException e) {
            System.err.println("El ID debe ser un número entero.");
        } catch (Exception e) {
            System.err.println("Error al modificar usuario: " + e.getMessage());
        }
    }

    private static void eliminarUsuario() {
        System.out.println("\n--- ELIMINAR USUARIO ---");
        try {
            System.out.print("ID del usuario a eliminar: ");
            int id = Integer.parseInt(scanner.nextLine());

            System.out.print("¿Está seguro de eliminar el usuario con ID " + id + "? (S/N): ");
            String confirmacion = scanner.nextLine();

            if (confirmacion.equalsIgnoreCase("S")) {
                if (usuarioDAO.deleteUsuario(id)) {
                    System.out.println("Usuario eliminado correctamente.");
                } else {
                    System.out.println("No se pudo eliminar el usuario. Verifique el ID.");
                }
            } else {
                System.out.println("Operación cancelada.");
            }
        } catch (NumberFormatException e) {
            System.err.println("El ID debe ser un número entero.");
        } catch (Exception e) {
            System.err.println("Error al eliminar usuario: " + e.getMessage());
        }
    }
}