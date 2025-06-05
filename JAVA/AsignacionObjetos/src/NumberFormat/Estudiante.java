package NumberFormat;

import java.text.NumberFormat;
import java.util.Locale;

public class Estudiante {
    private String nombre;
    private double porcentajeAvance;
    private double costoMatricula;

    public Estudiante(String nombre, double porcentajeAvance, double costoMatricula) {
        this.nombre = nombre;
        this.porcentajeAvance = porcentajeAvance;
        this.costoMatricula = costoMatricula;
    }

    public void imprimir() {
        NumberFormat formatoPorcentaje = NumberFormat.getPercentInstance();
        NumberFormat formatoMoneda = NumberFormat.getCurrencyInstance(new Locale("es", "ES"));
        System.out.println("Nombre: " + nombre);
        System.out.println("Porcentaje de avance: " + formatoPorcentaje.format(porcentajeAvance/100));
        System.out.println("Costo de matrícula: " + formatoMoneda.format(costoMatricula));
    }

}
