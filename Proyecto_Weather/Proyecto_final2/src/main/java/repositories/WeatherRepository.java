package repositories;

import models.Weather_data;
import utils.DataBaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class WeatherRepository {
    public static void insertWeatherData(Weather_data weather, int cityId) throws SQLException {
        String sql = "INSERT INTO weather_data (city_id, city_name, temperature, humidity, last_updated) " +
                "VALUES (?, ?, ?, ?, CURRENT_TIMESTAMP) " +
                "ON DUPLICATE KEY UPDATE city_name = VALUES(city_name), " +
                "temperature = VALUES(temperature), humidity = VALUES(humidity), " +
                "last_updated = CURRENT_TIMESTAMP";

        try (Connection conn = DataBaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, cityId);
            stmt.setString(2, weather.getCity());
            stmt.setDouble(3, weather.getTemperature());
            stmt.setDouble(4, weather.getHumidity());
            stmt.executeUpdate();
        }
    }
}