package WeatherETL.Excepcion;
public class DataTransformationException extends Exception {
    public DataTransformationException(String message) {
        super(message);
    }

    public DataTransformationException(String message, Throwable cause) {
        super(message, cause);
    }
}