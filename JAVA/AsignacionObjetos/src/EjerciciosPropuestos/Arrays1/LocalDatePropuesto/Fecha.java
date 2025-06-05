package EjerciciosPropuestos.Arrays1.LocalDatePropuesto;

public class Fecha {
    private int dia;
    private int mes;
    private int anio;

    public Fecha(int dia, int mes, int anio) {
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    public boolean esMenorQue(Fecha otra) {
        if (this.anio < otra.anio) return true;
        if (this.anio > otra.anio) return false;
        if (this.mes < otra.mes) return true;
        if (this.mes > otra.mes) return false;
        return this.dia < otra.dia;
    }

    public void agregarTiempo(int anios, int meses, int dias) {
        this.anio += anios;
        this.mes += meses;
        this.dia += dias;

        while (this.dia > 30) {
            this.dia -= 30;
            this.mes++;
        }

        while (this.mes > 12) {
            this.mes -= 12;
            this.anio++;
        }
    }

    @Override
    public String toString() {
        return dia + "/" + mes + "/" + anio;
    }

    public int getDia() { return dia; }
    public int getMes() { return mes; }
    public int getAnio() { return anio; }
}