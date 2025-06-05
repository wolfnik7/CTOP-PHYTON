package EjerciciosPropuestos.Arrays1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Curso curso = new Curso();
        int opcion;

        do {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Agregar estudiante");
            System.out.println("2. Buscar estudiante");
            System.out.println("3. Eliminar estudiante");
            System.out.println("4. Calcular promedio del curso");
            System.out.println("5. Mostrar estadísticas");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Apellidos: ");
                    String apellidos = scanner.nextLine();
                    System.out.print("Código: ");
                    String codigo = scanner.nextLine();
                    System.out.print("Semestre: ");
                    int semestre = scanner.nextInt();
                    System.out.print("Nota final: ");
                    double nota = scanner.nextDouble();

                    Estudiante nuevoEstudiante = new Estudiante(nombre, apellidos, codigo, semestre, nota);
                    if (curso.agregarEstudiante(nuevoEstudiante)) {
                        System.out.println("Estudiante agregado exitosamente");
                    }
                    break;

                case 2:
                    System.out.print("Ingrese el código a buscar: ");
                    codigo = scanner.nextLine();
                    Estudiante encontrado = curso.buscarEstudiante(codigo);
                    if (encontrado != null) {
                        System.out.println("Estudiante encontrado: " + encontrado);
                    } else {
                        System.out.println("Estudiante no encontrado");
                    }
                    break;

                case 3:
                    System.out.print("Ingrese el código del estudiante a eliminar: ");
                    codigo = scanner.nextLine();
                    curso.eliminarEstudiante(codigo);
                    break;

                case 4:
                    System.out.printf("El promedio del curso es: %.2f%n", curso.calcularPromedio());
                    break;

                case 5:
                    curso.mostrarEstadisticas();
                    break;

                case 0:
                    System.out.println("¡Hasta luego!");
                    break;

                default:
                    System.out.println("Opción no válida");
            }
        } while (opcion != 0);

        scanner.close();
    }
}