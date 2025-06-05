package repositories;

import utils.DataBaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PopulationRepository {
    public static void insertPopulationData(String countryCode, long population) throws SQLException {
        String sql = "INSERT INTO population_data (country_code, country_name, population) " +
                "VALUES (?, ?, ?) " +
                "ON DUPLICATE KEY UPDATE population = VALUES(population)";

        try (Connection conn = DataBaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, countryCode);
            stmt.setString(2, "Nombre del País"); // Puedes obtenerlo de una API o CSV
            stmt.setLong(3, population);
            stmt.executeUpdate();
        }
    }
}