package services;

import models.AirQualityData;
import models.EnrichedData;
import models.GeoData;
import models.PopulationData;
import models.Weather_data;
import repositories.EnrichedRepository;

import java.sql.SQLException;

public class EnrichedService {

    /**
     * Crea datos enriquecidos combinando información de diferentes fuentes
     */
    public EnrichedData createEnrichedData(GeoData geoData, Weather_data weatherData,
                                           AirQualityData airQualityData, PopulationData populationData) {
        return EnrichedData.enrich(weatherData, populationData, airQualityData, geoData);
    }

    /**
     * Enriquece y guarda datos en la base de datos
     */
    public void enrichAndSaveData(int cityId, AirQualityData airQuality,
                                  Weather_data weather, String countryCode) throws SQLException {
        PopulationData population = PopulationService.fetchPopulationData(countryCode);

        EnrichedRepository.insertEnrichedSummary(
                cityId,
                airQuality.getAqi(),
                weather.getTemperature(),
                weather.getHumidity(),
                population.getPopulation()
        );
    }
}