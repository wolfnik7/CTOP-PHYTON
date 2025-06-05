package EjerciciosPropuestos.Arrays1.Stokenizer;

public class Estudiante {
    private String nombre;
    private double[] notas;


    public Estudiante(String nombre, double[] notas) {
        this.nombre = nombre;
        this.notas = notas;
    }


    public String getNombre() {
        return nombre;
    }


    public double[] getNotas() {
        return notas;
    }


    public double calcularPromedio() {
        double suma = 0;
        for (double nota : notas) {
            suma += nota;
        }
        return suma / notas.length;
    }


    public double calcularDesviacionEstandar() {
        double promedio = calcularPromedio();
        double sumaCuadrados = 0;

        for (double nota : notas) {
            sumaCuadrados += Math.pow(nota - promedio, 2);
        }

        return Math.sqrt(sumaCuadrados / notas.length);
    }


    public String imprimir() {
        return nombre + "; Promedio: " + String.format("%.2f", calcularPromedio()) +
                "; Desviacion Estandar: " + String.format("%.2f", calcularDesviacionEstandar());
    }
}