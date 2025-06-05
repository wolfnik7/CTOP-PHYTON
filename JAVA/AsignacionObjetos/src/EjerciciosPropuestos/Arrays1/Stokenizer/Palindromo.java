package EjerciciosPropuestos.Arrays1.Stokenizer;

import java.io.*;

public class Palindromo {

    public static boolean esPalindromo(String cadena) {
        int inicio = 0;
        int fin = cadena.length() - 1;

        while (inicio < fin) {
            if (cadena.charAt(inicio) != cadena.charAt(fin)) {
                return false;
            }
            inicio++;
            fin--;
        }

        return true;
    }


    public static boolean esFrasePalindroma(String frase) {

        String texto = frase.toLowerCase();


        texto = java.text.Normalizer.normalize(texto, java.text.Normalizer.Form.NFD)
                .replaceAll("\\p{InCombiningDiacriticalMarks}", "");


        texto = texto.replaceAll("[^a-z0-9]", "");


        return esPalindromo(texto);
    }
    public static void procesarArchivo(String archivoEntrada, String archivoSalida) {
        try (BufferedReader lector = new BufferedReader(new FileReader(archivoEntrada));
             BufferedWriter escritor = new BufferedWriter(new FileWriter(archivoSalida))) {

            String linea;

            while ((linea = lector.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    boolean resultado = esPalindromo(linea);
                    escritor.write(linea + " -> " + (resultado ? "ES PALÍNDROMO" : "NO ES PALÍNDROMO"));
                    escritor.newLine();
                }
            }

            System.out.println("Archivo procesado correctamente.");

        } catch (IOException e) {
            System.out.println("Error al procesar el archivo: " + e.getMessage());
        }
    }
}