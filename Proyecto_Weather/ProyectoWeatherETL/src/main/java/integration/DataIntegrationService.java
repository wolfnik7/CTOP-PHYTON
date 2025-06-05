package integration;

import PoblationETL.model.CityData;
import java.util.*;
import java.text.Normalizer;

public class DataIntegrationService {
    private static final double TROPICAL_TEMP_MIN = 18.0;
    private static final double TEMPLADO_TEMP_MAX = 18.0;
    private static final double FRIO_TEMP_MAX = 10.0;

    public List<CityData> integrateData(List<CityData> rawData) {
        Map<String, CityData> normalizedData = new HashMap<>();

        for (CityData data : rawData) {
            String normalizedCity = normalizeCityName(data.getCity());
            if (normalizedData.containsKey(normalizedCity)) {
                CityData existing = normalizedData.get(normalizedCity);
                mergeData(existing, data);
            } else {
                enrichData(data);
                normalizedData.put(normalizedCity, data);
            }
        }

        return new ArrayList<>(normalizedData.values());
    }

    private String normalizeCityName(String city) {
        String normalized = Normalizer.normalize(city, Normalizer.Form.NFD)
                .replaceAll("[^\\p{ASCII}]", "")
                .toLowerCase()
                .trim();

        Map<String, String> cityAliases = new HashMap<>();
        cityAliases.put("madrid city", "madrid");
        cityAliases.put("barcelona city", "barcelona");

        return cityAliases.getOrDefault(normalized, normalized);
    }

    private void enrichData(CityData data) {
        data.setComfortIndex(calculateComfortIndex(data.getTempCelsius(), data.getHumidity()));

        if (data.getPopulation() > 0) {
            data.setAirQualityPopulationRatio(calculateAirQualityIndex(data.getAirQualityLevel()) /
                    (double) data.getPopulation() * 1000000);
        }

        data.setClimateType(classifyClimate(data.getTempCelsius()));
    }

    private void mergeData(CityData existing, CityData newData) {
        existing.setTempCelsius((existing.getTempCelsius() + newData.getTempCelsius()) / 2);
        existing.setHumidity((existing.getHumidity() + newData.getHumidity()) / 2);

        if (newData.getAirQualityLevel() != null) {
            existing.setAirQualityLevel(newData.getAirQualityLevel());
        }

        enrichData(existing);
    }

    private double calculateComfortIndex(double temperature, int humidity) {
        double tempFactor = 0.5 * temperature;
        double humidityFactor = 0.3 * humidity;
        return tempFactor + humidityFactor;
    }

    private double calculateAirQualityIndex(String airQuality) {
        Map<String, Double> airQualityValues = new HashMap<>();
        airQualityValues.put("good", 1.0);
        airQualityValues.put("moderate", 2.0);
        airQualityValues.put("poor", 3.0);
        airQualityValues.put("very poor", 4.0);

        return airQualityValues.getOrDefault(airQuality.toLowerCase(), 0.0);
    }

    private String classifyClimate(double temperature) {
        if (temperature >= TROPICAL_TEMP_MIN) {
            return "Tropical";
        } else if (temperature >= FRIO_TEMP_MAX && temperature < TEMPLADO_TEMP_MAX) {
            return "Templado";
        } else {
            return "Frío";
        }
    }
}