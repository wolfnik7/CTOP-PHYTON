package repositories;

import utils.DataBaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class EnrichedRepository {
    public static void insertEnrichedSummary(int cityId, double aqi, double temperature,
                                             double humidity, long population) throws SQLException {
        String sql = "INSERT INTO enriched_summary (city_id, aqi, temperature, humidity, " +
                "population, timestamp) VALUES (?, ?, ?, ?, ?, NOW()) " +
                "ON DUPLICATE KEY UPDATE aqi = VALUES(aqi), temperature = VALUES(temperature), " +
                "humidity = VALUES(humidity), population = VALUES(population), " +
                "timestamp = NOW()";

        try (Connection conn = DataBaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, cityId);
            stmt.setDouble(2, aqi);
            stmt.setDouble(3, temperature);
            stmt.setDouble(4, humidity);
            stmt.setLong(5, population);
            stmt.executeUpdate();
        }
    }
}