package Main;

public class ResultadoOperacion {
    private final int totalProcesados;
    private final int insertados;
    private final int duplicados;
    private final int errores;

    public ResultadoOperacion(int totalProcesados, int insertados, int duplicados, int errores) {
        this.totalProcesados = totalProcesados;
        this.insertados = insertados;
        this.duplicados = duplicados;
        this.errores = errores;
    }

    public int getTotalProcesados() { return totalProcesados; }
    public int getInsertados() { return insertados; }
    public int getDuplicados() { return duplicados; }
    public int getErrores() { return errores; }
}
