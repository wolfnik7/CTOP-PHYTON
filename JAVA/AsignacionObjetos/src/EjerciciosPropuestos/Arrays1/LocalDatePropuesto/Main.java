package EjerciciosPropuestos.Arrays1.LocalDatePropuesto;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Calcular diferencia entre fechas");
            System.out.println("2. Verificar caducidad de producto");
            System.out.println("3. Agregar tiempo a fecha");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Primera fecha:");
                    Fecha fecha1 = leerFecha(scanner);
                    System.out.println("Segunda fecha:");
                    Fecha fecha2 = leerFecha(scanner);

                    if (!fecha1.esMenorQue(fecha2)) {
                        System.out.println("Error: La primera fecha debe ser menor que la segunda");
                        break;
                    }

                    calcularDiferencia(fecha1, fecha2);
                    break;

                case 2:
                    System.out.println("Ingrese nombre del producto:");
                    scanner.nextLine();
                    String nombre = scanner.nextLine();
                    System.out.println("Ingrese fecha de caducidad:");
                    Fecha fechaCad = leerFecha(scanner);
                    Producto producto = new Producto(nombre, fechaCad);

                    System.out.println("Ingrese fecha actual:");
                    Fecha fechaActual = leerFecha(scanner);

                    if (producto.estaCaducado(fechaActual)) {
                        System.out.println("El producto está caducado");
                    } else {
                        System.out.println("El producto NO está caducado");
                    }
                    break;

                case 3:
                    System.out.println("Ingrese fecha inicial:");
                    Fecha fecha = leerFecha(scanner);
                    System.out.println("Ingrese tiempo a agregar:");
                    System.out.print("Años: ");
                    int anios = scanner.nextInt();
                    System.out.print("Meses: ");
                    int meses = scanner.nextInt();
                    System.out.print("Días: ");
                    int dias = scanner.nextInt();

                    fecha.agregarTiempo(anios, meses, dias);
                    System.out.println("Nueva fecha: " + fecha);
                    break;
            }
        } while (opcion != 0);

        scanner.close();
    }

    private static Fecha leerFecha(Scanner scanner) {
        System.out.print("Día: ");
        int dia = scanner.nextInt();
        System.out.print("Mes: ");
        int mes = scanner.nextInt();
        System.out.print("Año: ");
        int anio = scanner.nextInt();
        return new Fecha(dia, mes, anio);
    }

    private static void calcularDiferencia(Fecha fecha1, Fecha fecha2) {
        int dias = fecha2.getDia() - fecha1.getDia();
        int meses = fecha2.getMes() - fecha1.getMes();
        int anios = fecha2.getAnio() - fecha1.getAnio();

        if (dias < 0) {
            meses--;
            dias += 30;
        }
        if (meses < 0) {
            anios--;
            meses += 12;
        }

        System.out.printf("Diferencia: %d años, %d meses, %d días%n", anios, meses, dias);
    }
}