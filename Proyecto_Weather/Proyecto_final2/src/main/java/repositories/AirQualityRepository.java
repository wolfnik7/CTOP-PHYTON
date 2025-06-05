package repositories;

import models.AirQualityData;
import utils.DataBaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AirQualityRepository {
    public static void insertAirQualityData(AirQualityData airQuality, int cityId) throws SQLException {
        String weatherSql = "INSERT IGNORE INTO weather_data (city_id, city_name) VALUES (?, ?)";
        String airQualitySql = "INSERT INTO air_quality_data (city_id, aqi, pollutant, timestamp) " +
                "VALUES (?, ?, ?, NOW())";

        try (Connection conn = DataBaseConnection.getConnection()) {
            conn.setAutoCommit(false);
            try {
                try (PreparedStatement weatherStmt = conn.prepareStatement(weatherSql)) {
                    weatherStmt.setInt(1, cityId);
                    weatherStmt.setString(2, airQuality.getCity());
                    weatherStmt.executeUpdate();
                }

                try (PreparedStatement airQualityStmt = conn.prepareStatement(airQualitySql)) {
                    airQualityStmt.setInt(1, cityId);
                    airQualityStmt.setInt(2, airQuality.getAqi());
                    airQualityStmt.setString(3, airQuality.getPm25());
                    airQualityStmt.executeUpdate();
                }

                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }
}