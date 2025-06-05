package Servicio;

import Modelo.Usuario;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class UsuarioServicio {
    private static final String EMAIL_REGEX = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$";
    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final int EDAD_MIN = 18;

    public boolean validarUsuario(Usuario usuario) {
        if (usuario.getNombre() == null || usuario.getEmail() == null) {
            return false;
        }

        String nombreLimpio = usuario.getNombre().trim();
        String emailLimpio = usuario.getEmail().trim().toLowerCase();


        Matcher emailMatcher = EMAIL_PATTERN.matcher(emailLimpio);
        boolean emailValido = emailMatcher.matches();

        try {

            LocalDate fechaValida;
            if (usuario.getFechaNacimiento() instanceof LocalDate) {
                fechaValida = (LocalDate) usuario.getFechaNacimiento();
            } else {

                String fechaStr = usuario.getFechaNacimiento().toString();
                fechaValida = LocalDate.parse(fechaStr, FORMATO_FECHA);
                usuario.setFechaNacimiento(fechaValida);
            }


            int edad = calcularEdad(fechaValida);


            System.out.println("-----------------------------------");
            System.out.println("Datos del usuario:");
            System.out.println("Nombre: " + nombreLimpio);
            System.out.println("Email: " + emailLimpio);
            System.out.println("Fecha de Nacimiento: " + fechaValida.format(FORMATO_FECHA));
            System.out.println("Edad : " + edad + " años");
            System.out.println("Email: " + (emailValido ? "válido" : "no válido"));


            if(edad < EDAD_MIN){
                System.out.println("El usuario debe tener al menos " + EDAD_MIN + " años.");
                return false;
            }

            if(!emailValido){
                return false;
            }
        } catch(DateTimeParseException e){
            System.out.println("Fecha no válida: " + usuario.getFechaNacimiento());
            return false;
        }

        usuario.setNombre(nombreLimpio);
        usuario.setEmail(emailLimpio);

        return true;
    }


    private int calcularEdad(LocalDate fechaNacimiento) {
        LocalDate fechaActual = LocalDate.now();
        Period periodo = Period.between(fechaNacimiento, fechaActual);
        return periodo.getYears();
    }

    public void procesarUsuarios(List<Usuario> usuarios) {
        for (Usuario usuario : usuarios) {
            validarUsuario(usuario);
        }
    }
}