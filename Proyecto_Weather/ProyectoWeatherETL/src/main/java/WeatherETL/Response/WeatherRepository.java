package WeatherETL.Response;

import WeatherETL.model.WeatherData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.sql.DataSource;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class WeatherRepository {
    private static final Logger logger = LoggerFactory.getLogger(WeatherRepository.class);

    private final String jdbcUrl;
    private final String jdbcUser;
    private final String jdbcPassword;
    private final DataSource dataSource;

    private static final String INSERT_WEATHER_SQL = """
        INSERT INTO weather_data 
        (city, country, temperature, humidity, pressure, wind_speed, weather_description, data_timestamp)
        VALUES (?, ?, ?, ?, ?, ?, ?, ?)
        """;

    private static final String SELECT_BY_CITY_SQL = """
        SELECT city, country, temperature, humidity, pressure, wind_speed, 
               weather_description, data_timestamp
        FROM weather_data 
        WHERE city = ? 
        ORDER BY data_timestamp DESC
        LIMIT ?
        """;

    private static final String SELECT_ALL_RECENT_SQL = """
        SELECT city, country, temperature, humidity, pressure, wind_speed, 
               weather_description, data_timestamp
        FROM weather_data 
        WHERE data_timestamp >= ?
        ORDER BY data_timestamp DESC
        """;

    private static final String DELETE_OLD_RECORDS_SQL = """
        DELETE FROM weather_data 
        WHERE data_timestamp < ?
        """;

    /**
     * Constructor con credenciales JDBC
     */
    public WeatherRepository(String jdbcUrl, String jdbcUser, String jdbcPassword) {
        this.jdbcUrl = jdbcUrl;
        this.jdbcUser = jdbcUser;
        this.jdbcPassword = jdbcPassword;
        this.dataSource = null;

        try {
            // Cargar driver JDBC explícitamente si es necesario (según driver)
            Class.forName("org.mariadb.jdbc.Driver"); // o "com.mysql.cj.jdbc.Driver"
        } catch (ClassNotFoundException e) {
            logger.error("Error cargando driver JDBC", e);
        }
    }

    /**
     * Constructor con DataSource
     */
    public WeatherRepository(DataSource dataSource) {
        this.dataSource = dataSource;
        this.jdbcUrl = null;
        this.jdbcUser = null;
        this.jdbcPassword = null;
    }

    /**
     * Obtiene conexión según modo de conexión usado
     */
    private Connection getConnection() throws SQLException {
        if (dataSource != null) {
            return dataSource.getConnection();
        } else {
            return DriverManager.getConnection(jdbcUrl, jdbcUser, jdbcPassword);
        }
    }

    public long saveWeatherData(WeatherData data) throws SQLException {
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(INSERT_WEATHER_SQL, Statement.RETURN_GENERATED_KEYS)) {

            setWeatherDataParameters(stmt, data);

            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Error al insertar datos del clima, no se afectaron filas");
            }

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    long id = generatedKeys.getLong(1);
                    logger.debug("Datos del clima guardados con ID: {} para ciudad: {}", id, data.getCity());
                    return id;
                } else {
                    throw new SQLException("Error al obtener ID generado");
                }
            }
        }
    }

    public List<Long> saveWeatherDataBatch(List<WeatherData> dataList) throws SQLException {
        if (dataList == null || dataList.isEmpty()) {
            return Collections.emptyList();
        }

        List<Long> insertedIds = new ArrayList<>();

        try (Connection conn = getConnection()) {
            conn.setAutoCommit(false); // Iniciar transacción

            try (PreparedStatement stmt = conn.prepareStatement(INSERT_WEATHER_SQL, Statement.RETURN_GENERATED_KEYS)) {

                for (WeatherData data : dataList) {
                    setWeatherDataParameters(stmt, data);
                    stmt.addBatch();
                }

                int[] results = stmt.executeBatch();

                for (int i = 0; i < results.length; i++) {
                    if (results[i] == Statement.EXECUTE_FAILED) {
                        throw new SQLException("Error en batch insert, fila " + i + " falló");
                    }
                }

                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    while (generatedKeys.next()) {
                        insertedIds.add(generatedKeys.getLong(1));
                    }
                }

                conn.commit();
                logger.info("Batch insert exitoso: {} registros insertados", dataList.size());

            } catch (SQLException e) {
                conn.rollback();
                logger.error("Error en batch insert, transacción revertida: {}", e.getMessage());
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }

        return insertedIds;
    }

    public List<WeatherData> getWeatherByCity(String city, int limit) throws SQLException {
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(SELECT_BY_CITY_SQL)) {

            stmt.setString(1, city);
            stmt.setInt(2, limit);

            try (ResultSet rs = stmt.executeQuery()) {
                return mapResultSetToWeatherData(rs);
            }
        }
    }

    public List<WeatherData> getRecentWeatherData(LocalDateTime since) throws SQLException {
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(SELECT_ALL_RECENT_SQL)) {

            stmt.setTimestamp(1, Timestamp.valueOf(since));

            try (ResultSet rs = stmt.executeQuery()) {
                return mapResultSetToWeatherData(rs);
            }
        }
    }

    public int deleteOldRecords(LocalDateTime before) throws SQLException {
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(DELETE_OLD_RECORDS_SQL)) {

            stmt.setTimestamp(1, Timestamp.valueOf(before));
            int deletedRows = stmt.executeUpdate();
            logger.info("Eliminados {} registros antiguos", deletedRows);
            return deletedRows;
        }
    }

    private void setWeatherDataParameters(PreparedStatement stmt, WeatherData data) throws SQLException {
        stmt.setString(1, data.getCity());
        stmt.setString(2, data.getCountry());
        stmt.setDouble(3, data.getTemperature());
        stmt.setDouble(4, data.getHumidity());
        stmt.setDouble(5, data.getPressure());
        stmt.setDouble(6, data.getWindSpeed());
        stmt.setString(7, data.getDescription());
        stmt.setTimestamp(8, Timestamp.valueOf(data.getTimestamp()));
    }

    private List<WeatherData> mapResultSetToWeatherData(ResultSet rs) throws SQLException {
        List<WeatherData> results = new ArrayList<>();

        while (rs.next()) {
            WeatherData data = new WeatherData();
            data.setCity(rs.getString("city"));
            data.setCountry(rs.getString("country"));
            data.setTemperature(rs.getDouble("temperature"));
            data.setHumidity(rs.getDouble("humidity"));
            data.setPressure(rs.getDouble("pressure"));
            data.setWindSpeed(rs.getDouble("wind_speed"));
            data.setDescription(rs.getString("weather_description"));
            data.setTimestamp(rs.getTimestamp("data_timestamp").toLocalDateTime());
            results.add(data);
        }

        return results;
    }
}
