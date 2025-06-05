package services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import models.Weather_data;
import utils.Config;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class WeatherService {

    /**
     * Obtiene datos meteorológicos para una ciudad específica
     * Método de instancia para compatibilidad con Main
     */
    public Weather_data getWeatherData(String city) throws Exception {
        return fetchWeatherData(city);
    }

    /**
     * Obtiene datos meteorológicos desde la API de OpenWeather
     */
    public static Weather_data fetchWeatherData(String city) throws Exception {
        String url = Config.OPEN_WEATHER_URL + city + "&appid=" + Config.OPEN_WEATHER_API_KEY + "&units=metric";

        String json = HttpClient.newHttpClient()
                .send(HttpRequest.newBuilder(URI.create(url)).build(),
                        HttpResponse.BodyHandlers.ofString())
                .body();

        return parseWeatherJson(json);
    }

    private static Weather_data parseWeatherJson(String json) throws Exception {
        JsonNode root = new ObjectMapper().readTree(json);

        // Verificar si la respuesta es exitosa
        if (root.has("cod") && root.path("cod").asInt() != 200) {
            throw new IllegalStateException("Error en la API del clima: " + root.path("message").asText());
        }

        Weather_data data = new Weather_data();
        data.setCity(root.path("name").asText());
        data.setTemperature(root.path("main").path("temp").asDouble());
        data.setHumidity(root.path("main").path("humidity").asDouble());
        return data;
    }
}