package Modelo;

import java.time.LocalDate;

public class Usuario {
    private int id;
    private String nombre;
    private String email;
    private LocalDate fechaNacimiento;

    public Usuario(int id, String nombre, String email, LocalDate fechaNacimiento) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.fechaNacimiento = fechaNacimiento;
    }


    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }


    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }
    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    @Override
    public String toString() {
        return "Usuario " +
                " id=" + id +
                ", nombre='" + nombre + '\'' +
                ", email='" + email + '\''
                + ", fechaNacimiento = " + fechaNacimiento ;


    }
}