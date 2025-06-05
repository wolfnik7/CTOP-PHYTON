package Tokenizer;


import java.util.StringTokenizer;

public class Persona {

    public void mostrarApellidos(String apellidos) {
        StringTokenizer tokenizer = new StringTokenizer(apellidos);
        while (tokenizer.hasMoreTokens()) {
            System.out.println(tokenizer.nextToken());
        }
    }

    public void mostrarApellidosConId(String apellidosConId) {
        StringTokenizer tokenizer = new StringTokenizer(apellidosConId);
        while (tokenizer.hasMoreTokens()) {
            String token = tokenizer.nextToken();
            System.out.println(token.substring(token.indexOf("-") + 1));
        }
    }
}