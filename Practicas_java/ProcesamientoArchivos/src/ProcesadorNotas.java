import java.io.*;
import java.util.*;

public class ProcesadorNotas {
    public static void main(String[] args) {
        String archivoEntrada = "estudiantes.txt";
        String archivoSalida = "resultados.txt";

        try {
            procesarArchivo(archivoEntrada, archivoSalida);
            System.out.println("Procesamiento completado. Resultados guardados en " + archivoSalida);
        } catch (IOException e) {
            System.err.println("Error durante el procesamiento: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void procesarArchivo(String archivoEntrada, String archivoSalida) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(archivoEntrada));
        BufferedWriter bw = new BufferedWriter(new FileWriter(archivoSalida));

        String linea;
        while ((linea = br.readLine()) != null) {
            if (!linea.trim().isEmpty()) {
                StringTokenizer tokenizer = new StringTokenizer(linea, ";");
                String nombreEstudiante = tokenizer.nextToken().trim();

                List<Double> notas = new ArrayList<>();
                while (tokenizer.hasMoreTokens()) {
                    try {
                        double nota = Double.parseDouble(tokenizer.nextToken().trim());
                        notas.add(nota);
                    } catch (NumberFormatException e) {
                        System.err.println("Error al convertir nota para " + nombreEstudiante + ": " + e.getMessage());
                    }
                }

                double promedio = calcularPromedio(notas);
                double desviacionEstandar = calcularDesviacionEstandar(notas, promedio);

                bw.write("Nombre: " + nombreEstudiante);
                bw.newLine();
                bw.write("Promedio: " + String.format("%.2f", promedio));
                bw.newLine();
                bw.write("Desviación estándar: " + String.format("%.2f", desviacionEstandar));
                bw.newLine();
                bw.newLine(); // Línea en blanco entre estudiantes
            }
        }

        br.close();
        bw.close();
    }

    public static double calcularPromedio(List<Double> notas) {
        if (notas.isEmpty()) {
            return 0.0;
        }

        double suma = 0.0;
        for (Double nota : notas) {
            suma += nota;
        }

        return suma / notas.size();
    }

    public static double calcularDesviacionEstandar(List<Double> notas, double promedio) {
        if (notas.size() <= 1) {
            return 0.0;
        }

        double sumaCuadrados = 0.0;
        for (Double nota : notas) {
            sumaCuadrados += Math.pow(nota - promedio, 2);
        }

        return Math.sqrt(sumaCuadrados / notas.size());
    }
}