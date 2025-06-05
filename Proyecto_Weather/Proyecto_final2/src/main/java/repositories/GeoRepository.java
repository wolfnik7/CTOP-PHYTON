package repositories;

import models.GeoData;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import utils.DataBaseConnection;

public class GeoRepository {
    public static void insertGeoData(GeoData data) throws SQLException {
        String sql = "INSERT INTO geo_data (city, country_code, latitude, longitude) " +
                "VALUES (?, ?, ?, ?) " +
                "ON DUPLICATE KEY UPDATE " +
                "latitude = VALUES(latitude), " +
                "longitude = VALUES(longitude)";

        try (Connection conn = DataBaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, data.getCity());
            stmt.setString(2, data.getCountryCode());
            stmt.setDouble(3, data.getLat());
            stmt.setDouble(4, data.getLon()); // CORRECCIÓN: Agregar longitude
            stmt.executeUpdate();
        }
    }
}
