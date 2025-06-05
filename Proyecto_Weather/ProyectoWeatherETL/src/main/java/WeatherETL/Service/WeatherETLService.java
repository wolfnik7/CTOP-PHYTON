package WeatherETL.Service;

import WeatherETL.Dao.WeatherDao;
import WeatherETL.Excepcion.WeatherServiceException;
import WeatherETL.Response.ETLResult;
import WeatherETL.model.WeatherData;
import WeatherETL.Api.WeatherApiClient;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class WeatherETLService {
    private static final Logger logger = LoggerFactory.getLogger(WeatherETLService.class);

    private final WeatherApiClient apiClient;
    private final WeatherDao weatherDAO;
    private final Gson gson;

    // Constructor recibe apiKey y DAO
    public WeatherETLService(String apiKey, WeatherDao weatherDAO) {
        this.weatherDAO = weatherDAO;
        this.apiClient = new WeatherApiClient(apiKey);  // Aquí uso apiKey recibido
        this.gson = new Gson();
    }

    public ETLResult processWeatherData(List<String> cities) {
        ETLResult result = new ETLResult();
        result.setStartTime(LocalDateTime.now());
        List<WeatherData> weatherDataList = new ArrayList<>();

        for (String city : cities) {
            try {
                String json = apiClient.getWeatherData(city);
                WeatherData data = parseWeatherJson(city, json);
                weatherDataList.add(data);
                result.setExtractedRecords(result.getExtractedRecords() + 1);
                result.setTransformedRecords(result.getTransformedRecords() + 1);
            } catch (IOException | WeatherServiceException e) {
                logger.error("Error procesando ciudad {}: {}", city, e.getMessage());
            }
        }

        try {
            weatherDAO.saveWeatherDataBatch(weatherDataList);
            result.setLoadedRecords(weatherDataList.size());
            result.setSuccess(true);
        } catch (WeatherServiceException e) {
            logger.error("Error guardando datos: {}", e.getMessage());
            result.setSuccess(false);
            result.setErrorMessage(e.getMessage());
        }

        result.setWeatherData(weatherDataList);
        result.setEndTime(LocalDateTime.now());
        return result;
    }

    private WeatherData parseWeatherJson(String city, String json) throws WeatherServiceException {
        try {
            JsonObject root = gson.fromJson(json, JsonObject.class);
            JsonObject main = root.getAsJsonObject("main");
            JsonObject weather = root.getAsJsonArray("weather").get(0).getAsJsonObject();

            WeatherData data = new WeatherData();
            data.setCity(city);
            data.setTemperature(main.get("temp").getAsDouble());
            data.setHumidity(main.get("humidity").getAsDouble());
            data.setDescription(weather.get("description").getAsString());
            data.setTimestamp(LocalDateTime.now());

            return data;
        } catch (Exception e) {
            throw new WeatherServiceException("Error al parsear JSON: " + e.getMessage(), e);
        }
    }
}
