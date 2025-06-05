package WeatherETL.config;

public class ConfigLoader {
    public static String loadApiKey() {
        String key = System.getenv("WEATHER_API_KEY");
        if (key == null || key.isEmpty()) {
            throw new RuntimeException("La variable de entorno WEATHER_API_KEY no está definida.");
        }
        return key;
    }
}
