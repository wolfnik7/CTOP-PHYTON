package WeatherETL.config;

import WeatherETL.model.WeatherData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.sql.DataSource;
import java.io.PrintWriter;
import java.sql.*;
import java.time.LocalDateTime;

public class DataBaseConfig {
    private static final Logger logger = LoggerFactory.getLogger(DataBaseConfig.class);

    public static final String DEFAULT_DB_URL = "jdbc:mariadb://localhost:3306/weather_etl";
    public static final String DEFAULT_DB_USER = "frabaigar";
    public static final String DEFAULT_DB_PASSWORD = "foc";
    public static final String DEFAULT_DB_DRIVER = "org.mariadb.jdbc.Driver";

    private static DataSource dataSource;

    public static void initDataSource() {
        dataSource = createDataSource(DEFAULT_DB_URL, DEFAULT_DB_USER, DEFAULT_DB_PASSWORD);
    }

    public static int insertCity(String name, String country) throws SQLException {
        String sql = "INSERT INTO city (name, country) VALUES (?, ?)";
        String checkSql = "SELECT id FROM city WHERE name = ? AND country = ?";

        try (Connection conn = dataSource.getConnection()) {
            // Primero verificar si la ciudad ya existe
            try (PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
                checkStmt.setString(1, name);
                checkStmt.setString(2, country);
                ResultSet rs = checkStmt.executeQuery();

                if (rs.next()) {
                    return rs.getInt("id");
                }
            }

            // Si no existe, insertar nueva ciudad
            try (PreparedStatement insertStmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                insertStmt.setString(1, name);
                insertStmt.setString(2, country);
                insertStmt.executeUpdate();

                ResultSet rs = insertStmt.getGeneratedKeys();
                if (rs.next()) {
                    int cityId = rs.getInt(1);
                    logger.info("Ciudad insertada con ID: {}", cityId);
                    return cityId;
                }
            }
        }
        throw new SQLException("No se pudo insertar o recuperar la ciudad");
    }

    public static void insertWeatherData(WeatherData data, String cityName) throws SQLException {
        int cityId = insertCity(cityName, "ES");

        String sql = """
            INSERT INTO weather_data (city_id, temperature, humidity, pressure, wind_speed, 
            weather_description, data_timestamp)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, cityId);
            stmt.setDouble(2, data.getTemperature());
            stmt.setInt(3, data.getHumidity());
            stmt.setDouble(4, data.getPressure());
            stmt.setDouble(5, data.getWindSpeed());
            stmt.setString(6, data.getDescription());
            stmt.setTimestamp(7, Timestamp.valueOf(LocalDateTime.now()));
            stmt.executeUpdate();
            logger.info("Datos meteorológicos guardados para ciudad ID: {}", cityId);
        }
    }

    public static void insertPopulationData(String cityName, long population, int year) throws SQLException {
        int cityId = insertCity(cityName, "ES");

        String sql = """
            INSERT INTO population_data (city_id, population, year, data_timestamp)
            VALUES (?, ?, ?, ?)
            """;

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, cityId);
            stmt.setLong(2, population);
            stmt.setInt(3, year);
            stmt.setTimestamp(4, Timestamp.valueOf(LocalDateTime.now()));
            stmt.executeUpdate();
            logger.info("Datos de población guardados para ciudad ID: {}", cityId);
        }
    }

    public static void insertAirQualityData(String cityName, String airQualityLevel) throws SQLException {
        int cityId = insertCity(cityName, "ES");

        String sql = """
            INSERT INTO air_quality_data (city_id, air_quality_level, timestamp)
            VALUES (?, ?, ?)
            """;

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, cityId);
            stmt.setString(2, airQualityLevel);
            stmt.setTimestamp(3, Timestamp.valueOf(LocalDateTime.now()));
            stmt.executeUpdate();
            logger.info("Datos de calidad del aire guardados para ciudad ID: {}", cityId);
        }
    }

    public static void checkConnection(DataSource dataSource) throws SQLException {
        try (Connection conn = dataSource.getConnection()) {
            logger.info("Conexión a la base de datos establecida correctamente");
        } catch (SQLException e) {
            logger.error("Error al conectar con la base de datos", e);
            throw e;
        }
    }

    public static DataSource createDataSource(String url, String user, String password) {
        return new SimpleDriverDataSource(url, user, password);
    }

    private static class SimpleDriverDataSource implements DataSource {
        private final String url;
        private final String user;
        private final String password;

        public SimpleDriverDataSource(String url, String user, String password) {
            this.url = url;
            this.user = user;
            this.password = password;
            try {
                Class.forName(DEFAULT_DB_DRIVER);
            } catch (ClassNotFoundException e) {
                throw new RuntimeException("No se pudo cargar el driver JDBC", e);
            }
        }

        @Override
        public Connection getConnection() throws SQLException {
            return DriverManager.getConnection(url, user, password);
        }

        @Override
        public Connection getConnection(String username, String pwd) throws SQLException {
            return DriverManager.getConnection(url, username, pwd);
        }

        // Métodos de la interfaz DataSource
        @Override
        public PrintWriter getLogWriter() { return null; }
        @Override
        public void setLogWriter(PrintWriter out) { }
        @Override
        public void setLoginTimeout(int seconds) { }
        @Override
        public int getLoginTimeout() { return 0; }
        @Override
        public java.util.logging.Logger getParentLogger() { return java.util.logging.Logger.getGlobal(); }
        @Override
        public <T> T unwrap(Class<T> iface) { throw new UnsupportedOperationException(); }
        @Override
        public boolean isWrapperFor(Class<?> iface) { return false; }
    }
}