package NumerosAleatorios;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el número de lanzamientos: ");
        int lanzamientos = scanner.nextInt();

        LanzaMonedas lanzador = new LanzaMonedas(lanzamientos);
        lanzador.simularLanzamientos();
        lanzador.mostrarResultados();

        scanner.close();
    }
}
