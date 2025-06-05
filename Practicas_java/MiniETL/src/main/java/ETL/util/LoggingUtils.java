package ETL.util;

import ETL.exception.ETLException;
import ETL.exception.LoadException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LoggingUtils {

    private static final FileLogger fileLogger = FileLogger.getInstance();

    public static void logInfo(String message) {
        System.out.println(message);
        fileLogger.log("INFO", message, "SYSTEM");
    }

    public static void logSuccess(String message) {
        System.out.println(message);
        fileLogger.log("SUCCESS", message, "SYSTEM");
    }

    public static void logWarning(String message) {
        System.out.println(message);
        fileLogger.log("WARNING", message, "SYSTEM");
    }

    public static void logError(String message, Throwable throwable) {
        System.err.println(message);
        if (throwable != null) {
            System.err.println("Causa: " + throwable.getMessage());
        }
        fileLogger.log("ERROR", message, "SYSTEM", throwable);
    }

    public static void logError(String message) {
        System.err.println(message);
        fileLogger.log("ERROR", message, "SYSTEM");
    }

    public static void printSeparator() {
        System.out.println("═".repeat(60));
    }

    public static void printETLHeader() {
        printSeparator();
        System.out.println(" APLICACIÓN ETL - EXTRACT, TRANSFORM, LOAD");
        System.out.println(" Fecha de ejecución: " + DateUtil.formatForDisplay(DateUtil.now()));
        printSeparator();
    }

    public static void printETLFooter() {
        printSeparator();
        System.out.println(" Proceso ETL completado exitosamente");
        System.out.println(" Datos disponibles en: etl_database");
        System.out.println(" Log guardado en: src/main/resources/logs/etl.log");
        printSeparator();
    }

    // Método adicional para cerrar el logger
    public static void closeLogger() {
        fileLogger.close();
    }
}
