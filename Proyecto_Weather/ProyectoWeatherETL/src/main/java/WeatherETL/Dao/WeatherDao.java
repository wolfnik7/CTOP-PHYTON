package WeatherETL.Dao;

import WeatherETL.Excepcion.WeatherServiceException;
import WeatherETL.model.WeatherData;

import java.time.LocalDateTime;
import java.util.List;

public interface WeatherDao {
    WeatherData getWeatherByCity(String city) throws WeatherServiceException;

    List<WeatherData> getWeatherForCities(List<String> cities) throws WeatherServiceException;

    void saveWeatherData(WeatherData data) throws WeatherServiceException;

    void saveWeatherDataBatch(List<WeatherData> dataList) throws WeatherServiceException;


    int deleteOldRecords(LocalDateTime before) throws WeatherServiceException;


    void shutdown() throws Exception;
}
