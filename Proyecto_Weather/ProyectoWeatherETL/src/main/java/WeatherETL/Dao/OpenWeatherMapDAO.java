package WeatherETL.Dao;

import WeatherETL.Excepcion.WeatherServiceException;
import WeatherETL.Response.WeatherRepository;
import WeatherETL.model.WeatherData;

import javax.sql.DataSource;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class OpenWeatherMapDAO implements WeatherDao {

    private final WeatherRepository weatherRepository;

    // Constructor que recibe credenciales JDBC
    public OpenWeatherMapDAO(String jdbcUrl, String jdbcUser, String jdbcPassword) {
        this.weatherRepository = new WeatherRepository(jdbcUrl, jdbcUser, jdbcPassword);
    }

    // Constructor que recibe DataSource
    public OpenWeatherMapDAO(DataSource dataSource) {
        this.weatherRepository = new WeatherRepository(dataSource);
    }

    @Override
    public WeatherData getWeatherByCity(String city) throws WeatherServiceException {
        try {
            List<WeatherData> dataList = weatherRepository.getWeatherByCity(city, 1);
            if (dataList.isEmpty()) {
                throw new WeatherServiceException("No se encontraron datos para la ciudad: " + city);
            }
            return dataList.get(0);
        } catch (SQLException e) {
            throw new WeatherServiceException("Error al obtener datos de la base: " + e.getMessage(), e);
        }
    }

    @Override
    public List<WeatherData> getWeatherForCities(List<String> cities) throws WeatherServiceException {
        try {
            return cities.stream()
                    .map(city -> {
                        try {
                            List<WeatherData> list = weatherRepository.getWeatherByCity(city, 1);
                            return list.isEmpty() ? null : list.get(0);
                        } catch (SQLException e) {
                            return null;
                        }
                    })
                    .filter(data -> data != null)
                    .toList();
        } catch (Exception e) {
            throw new WeatherServiceException("Error al obtener datos para ciudades: " + e.getMessage(), e);
        }
    }

    @Override
    public void saveWeatherData(WeatherData data) throws WeatherServiceException {
        try {
            weatherRepository.saveWeatherData(data);
        } catch (SQLException e) {
            throw new WeatherServiceException("Error al guardar datos: " + e.getMessage(), e);
        }
    }

    @Override
    public void saveWeatherDataBatch(List<WeatherData> dataList) throws WeatherServiceException {
        try {
            weatherRepository.saveWeatherDataBatch(dataList);
        } catch (SQLException e) {
            throw new WeatherServiceException("Error al guardar datos batch: " + e.getMessage(), e);
        }
    }

    // Nuevo método para eliminar registros antiguos
    public int deleteOldRecords(LocalDateTime before) throws WeatherServiceException {
        try {
            return weatherRepository.deleteOldRecords(before);
        } catch (SQLException e) {
            throw new WeatherServiceException("Error al eliminar registros antiguos: " + e.getMessage(), e);
        }
    }

    // Aquí agregamos el método findRecentRecords
    public List<WeatherData> findRecentRecords(LocalDateTime since) throws WeatherServiceException {
        try {
            return weatherRepository.getRecentWeatherData(since);
        } catch (SQLException e) {
            throw new WeatherServiceException("Error al obtener registros recientes: " + e.getMessage(), e);
        }
    }

    // Método para cerrar recursos si hace falta (opcional)
    public void shutdown() {
        // Por ejemplo, si usas DataSource con pool, cerrar pool aquí
        // Si usas DriverManager directamente, no es necesario
    }
}
