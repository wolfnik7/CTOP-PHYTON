package EjerciciosPropuestos.Arrays1;

import java.util.Scanner;

public class Curso {
    private Estudiante[] estudiantes;
    private int numEstudiantes;
    private static final int MAX_ESTUDIANTES = 100;

    public Curso() {
        estudiantes = new Estudiante[MAX_ESTUDIANTES];
        numEstudiantes = 0;
    }

    public boolean agregarEstudiante(Estudiante estudiante) {
        if (buscarEstudiante(estudiante.getCodigo()) != null) {
            System.out.println("Error: El código ya existe");
            return false;
        }
        if (numEstudiantes < MAX_ESTUDIANTES) {
            estudiantes[numEstudiantes++] = estudiante;
            return true;
        }
        System.out.println("Error: Curso lleno");
        return false;
    }

    public Estudiante buscarEstudiante(String codigo) {
        for (int i = 0; i < numEstudiantes; i++) {
            if (estudiantes[i].getCodigo().equals(codigo)) {
                return estudiantes[i];
            }
        }
        return null;
    }

    public boolean eliminarEstudiante(String codigo) {
        for (int i = 0; i < numEstudiantes; i++) {
            if (estudiantes[i].getCodigo().equals(codigo)) {
                System.out.println("Estudiante encontrado: " + estudiantes[i]);
                System.out.println("¿Confirmar eliminación? (S/N)");
                if (new Scanner(System.in).nextLine().equalsIgnoreCase("S")) {
                    for (int j = i; j < numEstudiantes - 1; j++) {
                        estudiantes[j] = estudiantes[j + 1];
                    }
                    numEstudiantes--;
                    return true;
                }
                return false;
            }
        }
        System.out.println("Estudiante no encontrado");
        return false;
    }

    public double calcularPromedio() {
        if (numEstudiantes == 0) return 0;
        double suma = 0;
        for (int i = 0; i < numEstudiantes; i++) {
            suma += estudiantes[i].getNotaFinal();
        }
        return suma / numEstudiantes;
    }

    public void mostrarEstadisticas() {
        int aprobados = 0;
        for (int i = 0; i < numEstudiantes; i++) {
            if (estudiantes[i].getNotaFinal() >= 3.0) {
                aprobados++;
            }
        }
        double porcentajeAprobados = numEstudiantes > 0 ? (double) aprobados / numEstudiantes : 0;

        System.out.printf("Estudiantes aprobados: %d%n", aprobados);
        System.out.printf("Porcentaje de aprobados: %.2f%n", porcentajeAprobados);
    }
}
