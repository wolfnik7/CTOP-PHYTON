package services;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import models.GeoData;
import repositories.GeoRepository;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class GeoService {
    private static final String API_KEY = "pk.689ea094bc3c7704cbb8b2c459047c3c";
    private static final String BASE_URL = "https://us1.locationiq.com/v1/search";

    /**
     * Obtiene datos geográficos de una ciudad desde la API
     */
    public static GeoData fetchGeoData(String city) throws Exception {
        String url = String.format("%s?key=%s&q=%s&format=json",
                BASE_URL, API_KEY, URLEncoder.encode(city, "UTF-8"));

        String response = HttpClient.newHttpClient()
                .send(HttpRequest.newBuilder(URI.create(url)).build(),
                        HttpResponse.BodyHandlers.ofString())
                .body();

        return parseLocationJson(response);
    }

    /**
     * Obtiene datos geográficos por ciudad (método de instancia para compatibilidad)
     */
    public GeoData getGeoDataByCity(String city) throws Exception {
        return fetchGeoData(city);
    }

    /**
     * Guarda datos geográficos en la base de datos
     */
    public void saveGeoData(GeoData geoData) throws Exception {
        GeoRepository.insertGeoData(geoData);
    }

    private static GeoData parseLocationJson(String json) throws Exception {
        JsonNode root = new ObjectMapper().readTree(json);

        if (root.isArray() && root.size() == 0) {
            throw new IllegalStateException("No se encontraron resultados para la ciudad especificada");
        }

        JsonNode location = root.isArray() ? root.get(0) : root;

        if (location == null) {
            throw new IllegalStateException("No se encontraron resultados para la ciudad especificada");
        }

        GeoData data = new GeoData();
        data.setCity(location.path("display_name").asText());
        data.setCountryCode(location.path("address").path("country_code").asText().toUpperCase());
        data.setLat(location.path("lat").asDouble());
        data.setLon(location.path("lon").asDouble());

        return data;
    }
}