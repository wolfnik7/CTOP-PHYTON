package Main;

import AirQuality.service.AirQualityService;
import PoblationETL.model.CityData;
import PoblationETL.service.PopulationService;
import WeatherETL.Service.WeatherETLService;
import WeatherETL.model.WeatherData;
import java.io.IOException;
import java.util.*;

public class AppETL {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);

        // Inicialización de servicios
        PopulationService populationService = new PopulationService("C:\\Users\\fbg\\Desktop\\Proyecto_Weather\\ProyectoWeatherETL\\SYB61_253_Population Growth Rates in Urban areas and Capital cities.csv");
        WeatherETLService weatherService = new WeatherETLService("9dd9147e0a667ba72c160248c65a4255");
        AirQualityService airService = new AirQualityService("74e756f88bb6c88b4e4c1a111323e4ab3f24727db11987ef9092a03cce802f67");

        List<CityData> enrichedDataList = new ArrayList<>();

        while (true) {
            System.out.println("\n=== SISTEMA DE ETL DE DATOS ===");
            System.out.println("1. Gestión de Datos Meteorológicos");
            System.out.println("2. Gestión de Datos de Población");
            System.out.println("3. Gestión de Calidad del Aire");
            System.out.println("4. Integración de Datos");
            System.out.println("5. Ver Resumen de Datos");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");

            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    gestionarDatosMeteorologicos(scanner, weatherService);
                    break;
                case 2:
                    gestionarDatosPoblacion(scanner, populationService);
                    break;
                case 3:
                    gestionarCalidadAire(scanner, airService);
                    break;
                case 4:
                    integrarDatos(scanner, weatherService, populationService, airService, enrichedDataList);
                    break;
                case 5:
                    mostrarResumenDatos(enrichedDataList);
                    break;
                case 6:
                    System.out.println("Saliendo del sistema...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Opción inválida. Por favor, intente nuevamente.");
            }
        }
    }

    private static void gestionarDatosMeteorologicos(Scanner scanner, WeatherETLService weatherService) {
        System.out.println("\n=== GESTIÓN DE DATOS METEOROLÓGICOS ===");
        System.out.println("1. Consultar clima actual");
        System.out.println("2. Ver histórico de datos");
        System.out.println("3. Volver al menú principal");

        int opcion = scanner.nextInt();
        scanner.nextLine();

        switch (opcion) {
            case 1:
                System.out.print("Ingrese ciudad: ");
                String ciudad = scanner.nextLine();
                try {
                    WeatherData datos = weatherService.getWeatherData(ciudad);
                    System.out.println("Temperatura: " + datos.getTemperature() + "°C");
                    System.out.println("Humedad: " + datos.getHumidity() + "%");
                } catch (Exception e) {
                    System.out.println("Error al obtener datos: " + e.getMessage());
                }
                break;
            case 2:
                System.out.println("Consultando histórico...");
                break;
            case 3:
                return;
        }
    }

    private static void gestionarDatosPoblacion(Scanner scanner, PopulationService populationService) {
        System.out.println("\n=== GESTIÓN DE DATOS DE POBLACIÓN ===");
        System.out.println("1. Consultar población de ciudad");
        System.out.println("2. Cargar datos desde archivo");
        System.out.println("3. Volver al menú principal");

        int opcion = scanner.nextInt();
        scanner.nextLine();

        switch (opcion) {
            case 1:
                System.out.print("Ingrese ciudad: ");
                String ciudad = scanner.nextLine();
                // Implementar consulta de población
                break;
            case 2:
                System.out.println("Cargando datos de población...");
                break;
            case 3:
                return;
        }
    }

    private static void gestionarCalidadAire(Scanner scanner, AirQualityService airService) {
        System.out.println("\n=== GESTIÓN DE CALIDAD DEL AIRE ===");
        System.out.println("1. Consultar calidad del aire actual");
        System.out.println("2. Ver histórico de calidad");
        System.out.println("3. Volver al menú principal");

        int opcion = scanner.nextInt();
        scanner.nextLine();

        switch (opcion) {
            case 1:
                System.out.print("Ingrese ciudad: ");
                String ciudad = scanner.nextLine();
                try {
                    String calidad = airService.getAirQualityForCity(ciudad);
                    System.out.println("Calidad del aire: " + calidad);
                } catch (Exception e) {
                    System.out.println("Error al obtener datos: " + e.getMessage());
                }
                break;
            case 2:
                System.out.println("Consultando histórico...");
                break;
            case 3:
                return;
        }
    }

    private static void integrarDatos(Scanner scanner, WeatherETLService weatherService,
                                      PopulationService populationService, AirQualityService airService,
                                      List<CityData> enrichedDataList) {
        System.out.println("\n=== INTEGRACIÓN DE DATOS ===");
        System.out.print("Ingrese ciudades separadas por coma: ");
        String input = scanner.nextLine();
        String[] cities = input.split(",");
        enrichedDataList.clear();

        for (String city : cities) {
            city = city.trim();
            try {
                WeatherData weatherData = weatherService.getWeatherData(city);
                String airQuality = airService.getAirQualityForCity(city);
                double comfortIndex = calculateComfortIndex(weatherData.getTemperature(), weatherData.getHumidity());

                CityData cityData = new CityData(
                        city,
                        "N/A",
                        weatherData.getTemperature(),
                        weatherData.getHumidity(),
                        0L,
                        airQuality,
                        comfortIndex
                );

                enrichedDataList.add(cityData);
                System.out.println(">> Datos integrados para " + city);
            } catch (Exception e) {
                System.out.println("Error procesando " + city + ": " + e.getMessage());
            }
        }
    }

private static void mostrarResumenDatos(List<CityData> enrichedDataList) {
    if (enrichedDataList.isEmpty()) {
        System.out.println("No hay datos procesados.");
        return;
    }

    System.out.println("\n=== RESUMEN DE DATOS ===");
    for (CityData data : enrichedDataList) {
        System.out.println("\nCiudad: " + data.getName());
        System.out.println("Temperatura: " + data.getTemperature() + "°C");
        System.out.println("Humedad: " + data.getHumidityLevel() + "%");
        System.out.println("Calidad del aire: " + data.getAirQuality());
        System.out.println("Índice de confort: " + data.getComfort());
        System.out.println("Zona climática: " + data.getClimateZone());
    }
}

    private static double calculateComfortIndex(double temperature, int humidity) {
        return 0.5 * temperature + 0.3 * humidity;
    }
}