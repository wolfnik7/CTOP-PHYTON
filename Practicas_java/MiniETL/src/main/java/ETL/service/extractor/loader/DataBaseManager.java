package ETL.service.extractor.loader;

import ETL.config.DatabaseConfig;
import ETL.exception.LoadException;
import ETL.util.LoggingUtils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DataBaseManager {

    public Connection getConnection() throws LoadException {
        try {
            Class.forName(DatabaseConfig.DB_DRIVER);
            return DriverManager.getConnection(
                DatabaseConfig.DB_URL,
                DatabaseConfig.DB_USER,
                DatabaseConfig.DB_PASSWORD
            );
        } catch (ClassNotFoundException | SQLException e) {
            throw new LoadException("Error al conectar con la base de datos MariaDB", e);
        }
    }

    public void initializeDatabase() throws LoadException {
        LoggingUtils.logInfo("🔄 Inicializando base de datos MariaDB...");

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute(DatabaseConfig.CREATE_POSTS_TABLE);
            LoggingUtils.logSuccess(" Tabla 'posts' creada/verificada correctamente en MariaDB");

        } catch (SQLException e) {
            LoggingUtils.logError(" Error al inicializar la base de datos MariaDB", e);
            throw new LoadException("Error al inicializar la base de datos MariaDB", e);
        }
    }

    public void clearData() throws LoadException {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute(DatabaseConfig.CLEAR_POSTS);
            LoggingUtils.logInfo("🗑 Datos previos eliminados de la tabla");

        } catch (SQLException e) {
            LoggingUtils.logError(" Error al limpiar datos previos en MariaDB", e);
            throw new LoadException("Error al limpiar datos previos en MariaDB", e);
        }
    }
}