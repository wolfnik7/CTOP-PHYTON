package EjerciciosPropuestos.Arrays1.LocalDatePropuesto;

public class Producto {
    private String nombre;
    private Fecha fechaCaducidad;

    public Producto(String nombre, Fecha fechaCaducidad) {
        this.nombre = nombre;
        this.fechaCaducidad = fechaCaducidad;
    }

    public boolean estaCaducado(Fecha fechaActual) {
        return fechaCaducidad.esMenorQue(fechaActual);
    }

    @Override
    public String toString() {
        return "Producto: " + nombre + ", Fecha de caducidad: " + fechaCaducidad;
    }
}