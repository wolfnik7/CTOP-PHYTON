package services;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import models.AirQualityData;
import utils.Config;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDateTime;

public class AirQualityService {

    /**
     * Obtiene datos de calidad del aire para una ciudad específica
     * Método de instancia para compatibilidad con Main
     */
    public AirQualityData getAirQualityData(String city) throws Exception {
        // Para el método de instancia, usamos valores por defecto
        // En un caso real, estos deberían ser parámetros
        return fetchAirQualityData(city, "State", "Country");
    }

    /**
     * Obtiene datos de calidad del aire desde la API IQAir
     */
    public static AirQualityData fetchAirQualityData(String city, String state, String country) throws Exception {
        String url = String.format("%scity=%s&state=%s&country=%s&key=%s",
                Config.IQAIR_URL,
                URLEncoder.encode(city, "UTF-8"),
                URLEncoder.encode(state, "UTF-8"),
                URLEncoder.encode(country, "UTF-8"),
                Config.IQAIR_API_KEY);

        System.out.println("🔍 Consultando API: " + url.replace(Config.IQAIR_API_KEY, "***"));

        String response = HttpClient.newHttpClient()
                .send(HttpRequest.newBuilder(URI.create(url)).build(),
                        HttpResponse.BodyHandlers.ofString())
                .body();

        System.out.println("📡 Respuesta de la API: " + response);

        JsonNode root = new ObjectMapper().readTree(response);

        // Verificar el status de la respuesta
        String status = root.path("status").asText();
        if (!status.equals("success")) {
            String errorMessage = root.path("data").path("message").asText();
            if (errorMessage.isEmpty()) {
                errorMessage = "Error desconocido en la API";
            }

            // Proporcionar sugerencias específicas según el error
            String suggestion = getSuggestionForError(errorMessage, city, state, country);
            throw new IllegalStateException("Error en la API: " + errorMessage + "\n" + suggestion);
        }

        JsonNode data = root.path("data").path("current").path("pollution");

        AirQualityData airData = new AirQualityData();
        airData.setCity(city);
        airData.setAqi(data.path("aqius").asInt());
        airData.setPm25(data.path("mainus").asText());
        airData.setTimestamp(LocalDateTime.now());

        return airData;
    }

    private static String getSuggestionForError(String error, String city, String state, String country) {
        StringBuilder suggestion = new StringBuilder("\n💡 Sugerencias:\n");

        if (error.contains("city_not_found")) {
            suggestion.append("• Verifica que el nombre de la ciudad esté en inglés\n");
            suggestion.append("• Ejemplos válidos:\n");
            suggestion.append("  - Madrid, Madrid, Spain\n");
            suggestion.append("  - Barcelona, Catalonia, Spain\n");
            suggestion.append("  - New York, New York, USA\n");
            suggestion.append("  - London, England, United Kingdom\n");
            suggestion.append("  - Paris, Ile-de-France, France\n");
            suggestion.append("• El estado/provincia debe ser específico\n");
            suggestion.append("• El país debe estar en inglés completo (Spain, no ES)\n");
        } else if (error.contains("feature_not_available")) {
            suggestion.append("• Esta ciudad no tiene datos de calidad del aire disponibles\n");
            suggestion.append("• Prueba con una ciudad más grande del mismo país\n");
        } else if (error.contains("call_limit_reached")) {
            suggestion.append("• Has alcanzado el límite de llamadas a la API\n");
            suggestion.append("• Espera unos minutos antes de volver a intentar\n");
        }

        return suggestion.toString();
    }

    public static void printAvailableCitiesExample() {
        System.out.println("\n🌍 Ejemplos de ciudades que funcionan con IQAir:");
        System.out.println("España:");
        System.out.println("  - Madrid, Madrid, Spain");
        System.out.println("  - Barcelona, Catalonia, Spain");
        System.out.println("Estados Unidos:");
        System.out.println("  - New York, New York, USA");
        System.out.println("  - Los Angeles, California, USA");
        System.out.println("Reino Unido:");
        System.out.println("  - London, England, United Kingdom");
        System.out.println("Francia:");
        System.out.println("  - Paris, Ile-de-France, France");
        System.out.println("Alemania:");
        System.out.println("  - Berlin, Berlin, Germany");
        System.out.println("\nNota: Los nombres deben estar exactamente como se muestran");
    }
}