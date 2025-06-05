package Config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class AppConfig {
    private final Properties properties;

    public AppConfig() {
        this.properties = new Properties();
        loadProperties();
    }

    private void loadProperties() {
        try (InputStream input = getClass().getClassLoader().getResourceAsStream("application.properties")) {
            if (input != null) {
                properties.load(input);
            }
        } catch (IOException e) {
            System.err.println("Error cargando configuración: " + e.getMessage());
        }

        // Cargar variables de entorno si están disponibles
        loadEnvironmentVariables();
    }

    private void loadEnvironmentVariables() {
        String bearerToken = System.getenv("BEARER_TOKEN");
        String apiKey = System.getenv("API_KEY");

        if (bearerToken != null) properties.setProperty("auth.bearer.token", bearerToken);
        if (apiKey != null) properties.setProperty("auth.api.key", apiKey);
    }

    public String getBearerToken() {
        return properties.getProperty("auth.bearer.token", "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.example");
    }

    public String getApiKey() {
        return properties.getProperty("auth.api.key", "your-api-key-here");
    }

    public String getCoinGeckoUrl() {
        return properties.getProperty("api.coingecko.url", "https://api.coingecko.com/api/v3/ping");
    }

    public String getWeatherUrl() {
        return properties.getProperty("api.weather.url", "https://api.openweathermap.org/data/2.5/weather?q=Madrid");
    }

    public int getConnectTimeout() {
        return Integer.parseInt(properties.getProperty("http.timeout.connect", "10000"));
    }

    public int getReadTimeout() {
        return Integer.parseInt(properties.getProperty("http.timeout.read", "30000"));
    }
}