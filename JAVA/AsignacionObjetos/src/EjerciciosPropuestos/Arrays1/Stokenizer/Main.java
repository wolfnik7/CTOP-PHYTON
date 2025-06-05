package EjerciciosPropuestos.Arrays1.Stokenizer;

import java.io.*;

import static EjerciciosPropuestos.Arrays1.Stokenizer.Palindromo.procesarArchivo;

public class Main {


    public static void main(String[] args) {

        String entrada = (args.length > 0) ? args[0] : "estudiantes.txt";
        String salida = (args.length > 1) ? args[1] : "resultados.txt";

        System.out.println("Verificando palíndromos...");
        System.out.println("Archivo de entrada: " + entrada);
        System.out.println("Archivo de salida: " + salida);

        procesarArchivo(entrada, salida);
    }
}