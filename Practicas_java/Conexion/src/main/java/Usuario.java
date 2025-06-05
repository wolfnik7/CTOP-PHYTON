import java.sql.Date;

public class Usuario {
    private int id;
    private String nombre;
    private String email;
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }



    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", email='" + email + '\'' +
                '}';
    }


    public Usuario(int id, String nombre, String email) throws IllegalArgumentException {
        if (!validarNombre(nombre)) {
            throw new IllegalArgumentException("El nombre solo debe contener letras y espacios");
        }
        if (!validarEmail(email)) {
            throw new IllegalArgumentException("El email debe contener @");
        }
        this.id = id;
        this.nombre = nombre;
        this.email = email;

    }

  private boolean validarNombre(String nombre) {
        return nombre != null && nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+");
    }

    private boolean validarEmail(String email) {
        return email != null && email.contains("@");
    }


}