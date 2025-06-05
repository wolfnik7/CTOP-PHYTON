import java.io.*;
import java.sql.*;
import java.util.*;

public class ProcesadorNotas {
    static final String DB_URL = "jdbc:mariadb://localhost:3306/empresa_origen";
    static final String DB_USER = "frabaigar";
    static final String DB_PASSWORD = "foc";

    public static void main(String[] args) {
        String archivoEntrada = "estudiantes.txt";
        String archivoSalida = "resultados.txt";

        try {
            procesarArchivo(archivoEntrada, archivoSalida);
        } catch (Exception e) {
            System.err.println("Error general: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void procesarArchivo(String archivoEntrada, String archivoSalida) throws IOException, SQLException {
        BufferedReader br = new BufferedReader(new FileReader(archivoEntrada));
        BufferedWriter bw = new BufferedWriter(new FileWriter(archivoSalida));

        int registrosExitosos = 0;
        int registrosFallidos = 0;


        Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
        PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO resultados_estudiantes (nombre, promedio, desviacion) VALUES (?, ?, ?)");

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

                try {

                    bw.write("Nombre: " + nombreEstudiante);
                    bw.newLine();
                    bw.write("Promedio: " + String.format("%.2f", promedio));
                    bw.newLine();
                    bw.write("Desviación estándar: " + String.format("%.2f", desviacionEstandar));
                    bw.newLine();
                    bw.newLine();


                    ps.setString(1, nombreEstudiante);
                    ps.setDouble(2, promedio);
                    ps.setDouble(3, desviacionEstandar);
                    ps.executeUpdate();

                    registrosExitosos++;
                } catch (SQLException ex) {
                    System.err.println("Error al insertar datos para " + nombreEstudiante + ": " + ex.getMessage());
                    registrosFallidos++;
                }
            }
        }

        br.close();
        bw.close();
        ps.close();
        conn.close();


        System.out.println("Procesamiento completado.");
        System.out.println("Registros exitosos: " + registrosExitosos);
        System.out.println("Registros fallidos: " + registrosFallidos);
    }

    public static double calcularPromedio(List<Double> notas) {
        if (notas.isEmpty()) return 0.0;
        double suma = 0.0;
        for (Double nota : notas) suma += nota;
        return suma / notas.size();
    }

    public static double calcularDesviacionEstandar(List<Double> notas, double promedio) {
        if (notas.size() <= 1) return 0.0;
        double sumaCuadrados = 0.0;
        for (Double nota : notas) sumaCuadrados += Math.pow(nota - promedio, 2);
        return Math.sqrt(sumaCuadrados / notas.size());
    }
}
