package models;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class GeoData {
    private String city;
    private String countryCode;
    private double lat;
    private double lon;
    // Get
    //
    // ters y Setters


    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public double getLat() {
        return lat;
    }

    public void setLat(double lat) {
        this.lat = lat;
    }

    public double getLon() {
        return lon;
    }

    public void setLon(double lon) {
        this.lon = lon;
    }


    private static GeoData parseLocationJson(String json) throws Exception {
        JsonNode root = new ObjectMapper().readTree(json);
        JsonNode location = root.get(0);

        if (location == null) {
            throw new IllegalStateException("No se encontraron resultados para la ciudad especificada");
        }

        GeoData data = new GeoData();
        data.setCity(location.path("display_name").asText());
        data.setCountryCode(location.path("address").path("country_code").asText().toUpperCase());
        data.setLat(location.path("lat").asDouble());      // Cambiado a setLat
        data.setLon(location.path("lon").asDouble());      // Cambiado a setLon

        return data;
    }










}