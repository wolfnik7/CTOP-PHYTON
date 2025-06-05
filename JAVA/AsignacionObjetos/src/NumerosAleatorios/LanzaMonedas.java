package NumerosAleatorios;


import java.text.NumberFormat;
import java.util.Random;
import java.util.Scanner;

public class LanzaMonedas {
    private int caras;
    private int cruces;
    private int lanzamientos;

    public LanzaMonedas(int lanzamientos) {
        this.lanzamientos = lanzamientos;
        this.caras = 0;
        this.cruces = 0;
    }

    public void simularLanzamientos() {
        Random random = new Random();
        for (int i = 0; i < lanzamientos; i++) {
            if (random.nextBoolean()) {
                caras++;
            } else {
                cruces++;
            }
        }
    }

    public void mostrarResultados() {
        NumberFormat formatoPorcentaje = NumberFormat.getPercentInstance();
        double probabilidadCaras = (double) caras / lanzamientos;
        double probabilidadCruces = (double) cruces / lanzamientos;

        System.out.println("Resultados después de " + lanzamientos + " lanzamientos:");
        System.out.printf("Caras: %d (%.3f)%n", caras, probabilidadCaras);
        System.out.printf("Cruces: %d (%.3f)%n", cruces, probabilidadCruces);
    }
}
