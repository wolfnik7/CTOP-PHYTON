package WeatherETL;

import WeatherETL.Dao.OpenWeatherMapDAO;
import WeatherETL.Excepcion.WeatherServiceException;
import WeatherETL.Response.ETLResult;
import WeatherETL.Service.WeatherETLService;
import WeatherETL.config.DataBaseConfig;
import WeatherETL.model.WeatherData;
import WeatherETL.config.DataBaseConfig;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.sql.DataSource;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class WeatherETLMain {
    private static final Logger logger = LoggerFactory.getLogger(WeatherETLMain.class);
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");

    public static void main(String[] args) {
        String apiKey = "9dd9147e0a667ba72c160248c65a4255";
        if (apiKey == null || apiKey.isEmpty()) {
            logger.error("API Key de OpenWeatherMap no configurada");
            System.exit(1);
        }

        List<String> cities = Arrays.asList(
                "Madrid,ES", "Barcelona,ES", "Valencia,ES", "Sevilla,ES",
                "Zaragoza,ES", "Málaga,ES", "Murcia,ES", "Palma de Mallorca,ES",
                "Las Palmas de Gran Canaria,ES", "Bilbao,ES", "Alicante,ES",
                "Córdoba,ES", "Valladolid,ES", "Vigo,ES", "Gijón,ES"
        );

        OpenWeatherMapDAO weatherDAO = null;
        WeatherETLService etlService = null;

        try {
            // Crear datasource y preparar base de datos
            DataSource dataSource = DataBaseConfig.createDataSource(
                    DataBaseConfig.DEFAULT_DB_URL,
                    DataBaseConfig.DEFAULT_DB_USER,
                    DataBaseConfig.DEFAULT_DB_PASSWORD
            );
            DataBaseConfig.initializeDatabase(dataSource);

            // Instanciar DAO y servicio ETL
            weatherDAO = new OpenWeatherMapDAO( dataSource);
            etlService = new WeatherETLService(apiKey, weatherDAO);

            // Mostrar datos existentes de ayer
            showExistingData(weatherDAO);

            logger.info("Iniciando proceso ETL para {} ciudades...", cities.size());

            // Procesar datos
            ETLResult result = etlService.processWeatherData(cities);

            // Mostrar resultados
            displayResults(result);

            // Mostrar datos recientes de la BD (última hora)
            showDatabaseData(weatherDAO);

            // Eliminar datos antiguos (más de 7 días)
            LocalDateTime weekAgo = LocalDateTime.now().minusDays(7);
            int deletedCount = weatherDAO.deleteOldRecords(weekAgo);
            logger.info("Registros antiguos eliminados: {}", deletedCount);

        } catch (Exception e) {
            logger.error("Error crítico en la aplicación", e);
            System.exit(1);
        } finally {
            if (weatherDAO != null) {
                try {
                    weatherDAO.shutdown();
                    logger.info("WeatherDAO cerrado correctamente");
                } catch (Exception e) {
                    logger.warn("Error al cerrar WeatherDAO: {}", e.getMessage());
                }
            }
        }
    }

    private static void showExistingData(OpenWeatherMapDAO weatherDAO) throws WeatherServiceException {
        LocalDateTime yesterday = LocalDateTime.now().minusDays(1);
        List<WeatherData> existingData = weatherDAO.findRecentRecords(yesterday);

        if (!existingData.isEmpty()) {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("DATOS EXISTENTES EN BASE DE DATOS");
            System.out.println("=".repeat(60));

            existingData.forEach(data -> {
                System.out.printf("%-20s | %6.1f°C | %5.1f%% | %s%n",
                        data.getCity(),
                        data.getTemperature(),
                        data.getHumidity(),
                        data.getTimestamp().format(DATE_FORMATTER)
                );
            });
        } else {
            logger.info("No hay datos existentes en la base de datos");
        }
    }

    private static void showDatabaseData(OpenWeatherMapDAO weatherDAO) throws WeatherServiceException {
        LocalDateTime oneHourAgo = LocalDateTime.now().minusHours(1);
        List<WeatherData> recentData = weatherDAO.findRecentRecords(oneHourAgo);

        if (!recentData.isEmpty()) {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("DATOS GUARDADOS EN BASE DE DATOS");
            System.out.println("=".repeat(60));

            Map<String, List<WeatherData>> groupedByCity = recentData.stream()
                    .collect(Collectors.groupingBy(WeatherData::getCity));

            groupedByCity.forEach((city, dataList) -> {
                System.out.printf("\n%s (%d registros):%n", city, dataList.size());
                dataList.forEach(data -> {
                    System.out.printf("  %s | %6.1f°C | %5.1f%% | %s%n",
                            data.getTimestamp().format(TIME_FORMATTER),
                            data.getTemperature(),
                            data.getHumidity(),
                            data.getDescription()
                    );
                });
            });
        } else {
            logger.info("No hay datos recientes en la base de datos");
        }
    }

    private static void displayResults(ETLResult result) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("RESULTADOS DEL PROCESO ETL");
        System.out.println("=".repeat(60));

        System.out.printf("Estado: %s%n", result.isSuccess() ? "EXITOSO" : "FALLIDO");
        System.out.printf("Duración: %d ms%n", result.getDurationMs());
        System.out.printf("Registros extraídos: %d%n", result.getExtractedRecords());
        System.out.printf("Registros transformados: %d%n", result.getTransformedRecords());
        System.out.printf("Registros cargados: %d%n", result.getLoadedRecords());

        if (!result.isSuccess() && result.getErrorMessage() != null) {
            System.out.printf("Error: %s%n", result.getErrorMessage());
        }

        if (result.getWeatherData() != null && !result.getWeatherData().isEmpty()) {
            System.out.println("\nDATOS DEL CLIMA PROCESADOS:");
            System.out.println("-".repeat(60));

            result.getWeatherData().forEach(data -> {
                System.out.printf("%-20s | %6.1f°C | %5.1f%% | %-20s%n",
                        data.getCity(),
                        data.getTemperature(),
                        data.getHumidity(),
                        data.getDescription()
                );
            });
        }

        System.out.println("=".repeat(60) + "\n");
    }
}
