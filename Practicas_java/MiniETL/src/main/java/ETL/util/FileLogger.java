package ETL.util;

import ETL.model.ETLog;
import ETL.model.ETLog;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FileLogger {
    private static final String LOG_DIR = "src/main/resources/logs";
    private static final String LOG_FILE = "etl.log";
    private static final String LOG_PATH = LOG_DIR + "/" + LOG_FILE;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private static FileLogger instance;
    private PrintWriter logWriter;

    private FileLogger() {
        initializeLogFile();
    }

    public static synchronized FileLogger getInstance() {
        if (instance == null) {
            instance = new FileLogger();
        }
        return instance;
    }

    private void initializeLogFile() {
        try {
            // Crear directorio si no existe
            Path logDir = Paths.get(LOG_DIR);
            if (!Files.exists(logDir)) {
                Files.createDirectories(logDir);
            }

            // Inicializar escritor de archivo
            FileWriter fileWriter = new FileWriter(LOG_PATH, true);
            logWriter = new PrintWriter(fileWriter, true);

            // Escribir separador de sesión
            logWriter.println("\n" + "=".repeat(80));
            logWriter.println("NUEVA SESIÓN ETL INICIADA - " + LocalDateTime.now().format(FORMATTER));
            logWriter.println("=".repeat(80));

        } catch (IOException e) {
            System.err.println("Error al inicializar el archivo de log: " + e.getMessage());
        }
    }

    public void log(ETLog etlLog) {
        if (logWriter != null) {
            logWriter.println(etlLog.toString());
            logWriter.flush();
        }
    }

    public void log(String level, String message, String process) {
        log(new ETLog(level, message, process));
    }

    public void log(String level, String message, String process, Throwable throwable) {
        log(new ETLog(level, message, process, throwable));
    }

    public void close() {
        if (logWriter != null) {
            logWriter.println("SESIÓN ETL FINALIZADA - " + LocalDateTime.now().format(FORMATTER));
            logWriter.println("=".repeat(80) + "\n");
            logWriter.close();
        }
    }
}