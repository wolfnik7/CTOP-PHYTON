import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.logging.*;

public class MigracionOracleMariaDB {
    private static final Logger logger = Logger.getLogger(MigracionOracleMariaDB.class.getName());

    public static void migrarDatos() {
        try {

            configurarLogger();
            logger.info("Iniciando el proceso de migración de Oracle a MariaDB...");


            UsuarioDAO usuarioDAO = new UsuarioDAO();
            usuarioDAO.migrarDatos();

            logger.info("Migración completada con éxito.");

        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error durante la migración", e);
        } finally {
            logger.info("Proceso finalizado");
        }
    }

    private static void configurarLogger() throws IOException {

        ConsoleHandler consoleHandler = new ConsoleHandler();
        consoleHandler.setFormatter(new SimpleFormatter() {
            private static final String format = "[%1$tF %1$tT] [%2$-7s] %3$s %n";

            @Override
            public synchronized String format(LogRecord lr) {
                return String.format(format,
                        new java.util.Date(lr.getMillis()),
                        lr.getLevel().getLocalizedName(),
                        lr.getMessage()
                );
            }
        });


        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        FileHandler fileHandler = new FileHandler("migracion_oracle_mariadb_" + timestamp + ".log");
        fileHandler.setFormatter(new SimpleFormatter());


        logger.setUseParentHandlers(false);
        logger.addHandler(consoleHandler);
        logger.addHandler(fileHandler);
    }
}