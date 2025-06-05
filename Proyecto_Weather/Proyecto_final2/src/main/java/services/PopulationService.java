package services;

import models.PopulationData;
import utils.DataBaseConnection;

import java.util.HashMap;
import java.util.Map;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PopulationService {

    // Datos de población por país (en millones) - datos aproximados 2023
    private static final Map<String, Long> POPULATION_DATA = new HashMap<>();

    static {
        POPULATION_DATA.put("DE", 83200000L);  // Alemania
        POPULATION_DATA.put("ES", 47400000L);  // España
        POPULATION_DATA.put("US", 331900000L); // Estados Unidos
        POPULATION_DATA.put("FR", 68000000L);  // Francia
        POPULATION_DATA.put("IT", 59100000L);  // Italia
        POPULATION_DATA.put("UK", 67500000L);  // Reino Unido
        POPULATION_DATA.put("JP", 125800000L); // Japón
        POPULATION_DATA.put("CN", 1412000000L);// China
        POPULATION_DATA.put("IN", 1380000000L);// India
        POPULATION_DATA.put("BR", 215300000L); // Brasil
        POPULATION_DATA.put("MX", 128900000L); // México
        POPULATION_DATA.put("CA", 38200000L);  // Canadá
        POPULATION_DATA.put("AU", 25700000L);  // Australia
        POPULATION_DATA.put("RU", 146200000L); // Rusia
        POPULATION_DATA.put("KR", 51800000L);  // Corea del Sur
        POPULATION_DATA.put("TR", 84300000L);  // Turquía
        POPULATION_DATA.put("NL", 17400000L);  // Países Bajos
        POPULATION_DATA.put("BE", 11600000L);  // Bélgica
        POPULATION_DATA.put("CH", 8700000L);   // Suiza
        POPULATION_DATA.put("AT", 9000000L);   // Austria
        POPULATION_DATA.put("PT", 10300000L);  // Portugal
        POPULATION_DATA.put("GR", 10700000L);  // Grecia
        POPULATION_DATA.put("SE", 10400000L);  // Suecia
        POPULATION_DATA.put("NO", 5400000L);   // Noruega
        POPULATION_DATA.put("DK", 5800000L);   // Dinamarca
        POPULATION_DATA.put("FI", 5500000L);   // Finlandia
        POPULATION_DATA.put("PL", 38000000L);  // Polonia
        POPULATION_DATA.put("CZ", 10700000L);  // República Checa
        POPULATION_DATA.put("HU", 9700000L);   // Hungría
        POPULATION_DATA.put("RO", 19200000L);  // Rumania
    }

    /**
     * Obtiene los datos de población para un código de país específico
     * Primero intenta desde la base de datos, luego desde datos hardcodeados
     * @param countryCode Código ISO de 2 letras del país (ej: DE, ES, US)
     * @return PopulationData con la información del país
     * @throws IllegalStateException si no se encuentran datos para el país
     */
    public static PopulationData fetchPopulationData(String countryCode) {
        if (countryCode == null || countryCode.trim().isEmpty()) {
            throw new IllegalArgumentException("El código de país no puede estar vacío");
        }

        String code = countryCode.trim().toUpperCase();

        if (code.length() != 2) {
            throw new IllegalArgumentException("El código de país debe tener exactamente 2 caracteres");
        }

        // Primero intentar desde la base de datos
        try {
            PopulationData dbData = fetchFromDatabase(code);
            if (dbData != null) {
                return dbData;
            }
        } catch (Exception e) {
            System.err.println("Error consultando base de datos, usando datos hardcodeados: " + e.getMessage());
        }

        // Si no se encuentra en BD, usar datos hardcodeados
        Long population = POPULATION_DATA.get(code);

        if (population == null) {
            // Mostrar países disponibles para ayudar al usuario
            System.err.println("Países disponibles:");
            POPULATION_DATA.entrySet().stream()
                    .sorted(Map.Entry.comparingByKey())
                    .forEach(entry -> System.err.println("  " + entry.getKey() + " - " +
                            String.format("%,d", entry.getValue()) + " habitantes"));

            throw new IllegalStateException("No se encontraron datos para el país: " + countryCode);
        }

        return new PopulationData(code, population);
    }

    /**
     * Consulta datos de población desde la base de datos
     * @param countryCode Código ISO de 2 letras del país
     * @return PopulationData o null si no se encuentra
     */
    private static PopulationData fetchFromDatabase(String countryCode) {
        String sql = "SELECT country_code, country_name, population, year FROM population_data WHERE country_code = ? ORDER BY year DESC LIMIT 1";

        try (Connection conn = DataBaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, countryCode.toUpperCase());

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    String code = rs.getString("country_code");
                    long population = rs.getLong("population");

                    System.out.println("✓ Datos encontrados en BD para " + code + ": " + String.format("%,d", population));
                    return new PopulationData(code, population);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error consultando base de datos: " + e.getMessage());
        }

        return null;
    }

    /**
     * Inserta o actualiza datos de población en la base de datos
     * @param countryCode Código del país
     * @param countryName Nombre del país
     * @param population Población
     * @param year Año de los datos
     */
    public static void saveToDatabase(String countryCode, String countryName, long population, int year) {
        String sql = "INSERT INTO population_data (country_code, country_name, population, year, urban_population_percent, source_info) " +
                "VALUES (?, ?, ?, ?, ?, ?) " +
                "ON DUPLICATE KEY UPDATE population = VALUES(population), country_name = VALUES(country_name)";

        try (Connection conn = DataBaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, countryCode.toUpperCase());
            pstmt.setString(2, countryName);
            pstmt.setLong(3, population);
            pstmt.setInt(4, year);
            pstmt.setDouble(5, 0.0); // Valor por defecto
            pstmt.setString(6, "Hardcoded data");

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("✓ Datos guardados en BD: " + countryCode + " - " + String.format("%,d", population));
            }

        } catch (SQLException e) {
            System.err.println("Error guardando en base de datos: " + e.getMessage());
        }
    }

    /**
     * Verifica si hay datos disponibles para un código de país
     * @param countryCode Código ISO de 2 letras del país
     * @return true si hay datos disponibles, false en caso contrario
     */
    public static boolean hasDataForCountry(String countryCode) {
        if (countryCode == null) return false;
        return POPULATION_DATA.containsKey(countryCode.trim().toUpperCase());
    }

    /**
     * Obtiene todos los códigos de países disponibles
     * @return Array con todos los códigos de países disponibles
     */
    public static String[] getAvailableCountries() {
        return POPULATION_DATA.keySet().toArray(new String[0]);
    }

    /**
     * Muestra una lista de países disponibles en la consola
     */
    public static void printAvailableCountries() {
        System.out.println("Países disponibles:");
        System.out.println("==================");
        POPULATION_DATA.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry -> System.out.printf("%-3s - %,15d habitantes%n",
                        entry.getKey(), entry.getValue()));
    }

    /**
     * Poblar la base de datos con datos iniciales
     * Útil para llenar la tabla population_data
     */
    public static void seedDatabase() {
        System.out.println("Poblando base de datos con datos iniciales...");

        // Nombres de países para los códigos
        Map<String, String> countryNames = new HashMap<>();
        countryNames.put("DE", "Germany");
        countryNames.put("ES", "Spain");
        countryNames.put("US", "United States");
        countryNames.put("FR", "France");
        countryNames.put("IT", "Italy");
        countryNames.put("UK", "United Kingdom");
        countryNames.put("JP", "Japan");
        countryNames.put("CN", "China");
        countryNames.put("IN", "India");
        countryNames.put("BR", "Brazil");
        countryNames.put("MX", "Mexico");
        countryNames.put("CA", "Canada");
        countryNames.put("AU", "Australia");
        countryNames.put("RU", "Russia");
        countryNames.put("KR", "South Korea");
        countryNames.put("TR", "Turkey");
        countryNames.put("NL", "Netherlands");
        countryNames.put("BE", "Belgium");
        countryNames.put("CH", "Switzerland");
        countryNames.put("AT", "Austria");
        countryNames.put("PT", "Portugal");
        countryNames.put("GR", "Greece");
        countryNames.put("SE", "Sweden");
        countryNames.put("NO", "Norway");
        countryNames.put("DK", "Denmark");
        countryNames.put("FI", "Finland");
        countryNames.put("PL", "Poland");
        countryNames.put("CZ", "Czech Republic");
        countryNames.put("HU", "Hungary");
        countryNames.put("RO", "Romania");

        int year = 2023;
        int totalInserted = 0;

        for (Map.Entry<String, Long> entry : POPULATION_DATA.entrySet()) {
            String code = entry.getKey();
            String name = countryNames.getOrDefault(code, "Unknown Country");
            long population = entry.getValue();

            try {
                saveToDatabase(code, name, population, year);
                totalInserted++;
            } catch (Exception e) {
                System.err.println("Error insertando " + code + ": " + e.getMessage());
            }
        }

        System.out.println("✓ Base de datos poblada con " + totalInserted + " países.");
    }
}