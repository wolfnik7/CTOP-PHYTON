import models.AirQualityData;
import models.EnrichedData;
import models.GeoData;
import models.PopulationData;
import models.Weather_data;
import services.AirQualityService;
import services.EnrichedService;
import services.GeoService;
import services.PopulationService;
import services.WeatherService;
import java.util.Scanner;

public class Main {
    private static final String ERROR_NUMERO_INVALIDO = "Error: Debe ingresar un número válido.";
    private static final String ERROR_OPCION_INVALIDA = "Opción no válida.";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            printMainMenu();

            try {
                int option = Integer.parseInt(scanner.nextLine().trim());
                exit = handleMainMenuOption(scanner, option);
            } catch (NumberFormatException e) {
                System.out.println(ERROR_NUMERO_INVALIDO);
            } catch (Exception e) {
                System.err.println("Error inesperado: " + e.getMessage());
                e.printStackTrace();
            }
        }
        scanner.close();
    }

    private static boolean handleMainMenuOption(Scanner scanner, int option) {
        switch (option) {
            case 1:
                handleGeoDataMenu(scanner);
                break;
            case 2:
                handleWeatherDataMenu(scanner);
                break;
            case 3:
                handleAirQualityMenu(scanner);
                break;
            case 4:
                handlePopulationMenu(scanner);
                break;
            case 5:
                generateEnrichedData(scanner);
                break;
            case 6:
                System.out.println("Saliendo del sistema...");
                return true;
            default:
                System.out.println("Opción no válida. Por favor ingrese un número del 1 al 6.");
        }
        return false;
    }

    private static void printMainMenu() {
        System.out.println("\n=== SISTEMA DE MONITOREO AMBIENTAL ===");
        System.out.println("1. Gestión de Datos Geográficos");
        System.out.println("2. Gestión de Datos Meteorológicos");
        System.out.println("3. Gestión de Calidad del Aire");
        System.out.println("4. Gestión de Datos de Población");
        System.out.println("5. Generar Reporte Enriquecido");
        System.out.println("6. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static void handleGeoDataMenu(Scanner scanner) {
        System.out.println("\n--- Gestión de Datos Geográficos ---");
        System.out.println("1. Insertar nuevos datos");
        System.out.println("2. Consultar datos existentes");
        System.out.println("3. Actualizar datos");
        System.out.println("4. Volver al menú principal");
        System.out.print("Seleccione: ");

        try {
            int subOption = Integer.parseInt(scanner.nextLine().trim());

            switch (subOption) {
                case 1:
                    handleGeoDataInsertion(scanner);
                    break;
                case 2:
                    System.out.println("Funcionalidad de consulta en desarrollo...");
                    break;
                case 3:
                    System.out.println("Funcionalidad de actualización en desarrollo...");
                    break;
                case 4:
                    return;
                default:
                    System.out.println(ERROR_OPCION_INVALIDA);
            }
        } catch (NumberFormatException e) {
            System.out.println(ERROR_NUMERO_INVALIDO);
        }
    }

    private static void handleGeoDataInsertion(Scanner scanner) {
        try {
            System.out.println("Ingrese el nombre de la ciudad para obtener datos geográficos:");
            System.out.print("Ciudad: ");
            String city = scanner.nextLine().trim();
            if (city.isEmpty()) {
                System.out.println("Error: La ciudad no puede estar vacía");
                return;
            }

            // Usar el servicio para obtener datos geográficos de la API
            GeoData geoData = GeoService.fetchGeoData(city);

            System.out.println("✓ Datos geográficos obtenidos:");
            System.out.println("Ciudad: " + geoData.getCity());
            System.out.println("País: " + geoData.getCountryCode());
            System.out.println("Latitud: " + geoData.getLat());
            System.out.println("Longitud: " + geoData.getLon());

        } catch (Exception e) {
            System.err.println("Error al obtener datos geográficos: " + e.getMessage());
        }
    }

    private static void handleWeatherDataMenu(Scanner scanner) {
        System.out.println("\n--- Gestión de Datos Meteorológicos ---");
        printSubMenu();

        try {
            int subOption = Integer.parseInt(scanner.nextLine().trim());

            switch (subOption) {
                case 1:
                    handleWeatherDataInsertion(scanner);
                    break;
                case 2:
                    System.out.println("Funcionalidad de consulta meteorológica en desarrollo...");
                    break;
                case 3:
                    return;
                default:
                    System.out.println(ERROR_OPCION_INVALIDA);
            }
        } catch (NumberFormatException e) {
            System.out.println(ERROR_NUMERO_INVALIDO);
        }
    }

    private static void handleWeatherDataInsertion(Scanner scanner) {
        try {
            System.out.print("Ingrese el nombre de la ciudad: ");
            String city = scanner.nextLine().trim();
            if (city.isEmpty()) {
                System.out.println("Error: La ciudad no puede estar vacía");
                return;
            }

            Weather_data weatherData = WeatherService.fetchWeatherData(city);

            System.out.println("✓ Datos meteorológicos obtenidos:");
            System.out.println("Ciudad: " + weatherData.getCity());
            System.out.println("Temperatura: " + weatherData.getTemperature() + "°C");
            System.out.println("Humedad: " + weatherData.getHumidity() + "%");

        } catch (Exception e) {
            System.err.println("Error al obtener datos meteorológicos: " + e.getMessage());
        }
    }

    private static void handleAirQualityMenu(Scanner scanner) {
        System.out.println("\n--- Gestión de Calidad del Aire ---");
        printSubMenu();

        try {
            int subOption = Integer.parseInt(scanner.nextLine().trim());

            switch (subOption) {
                case 1:
                    handleAirQualityInsertion(scanner);
                    break;
                case 2:
                    System.out.println("Funcionalidad de consulta de calidad del aire en desarrollo...");
                    break;
                case 3:
                    return;
                default:
                    System.out.println(ERROR_OPCION_INVALIDA);
            }
        } catch (NumberFormatException e) {
            System.out.println(ERROR_NUMERO_INVALIDO);
        }
    }

    private static void handleAirQualityInsertion(Scanner scanner) {
        try {
            System.out.println("Para obtener datos de calidad del aire necesitamos:");
            System.out.print("Ciudad: ");
            String city = scanner.nextLine().trim();
            System.out.print("Estado/Provincia: ");
            String state = scanner.nextLine().trim();
            System.out.print("País (en inglés): ");
            String country = scanner.nextLine().trim();

            if (city.isEmpty() || state.isEmpty() || country.isEmpty()) {
                System.out.println("Error: Todos los campos son obligatorios");
                return;
            }

            AirQualityData airQualityData = AirQualityService.fetchAirQualityData(city, state, country);

            System.out.println("✓ Datos de calidad del aire obtenidos:");
            System.out.println("Ciudad: " + airQualityData.getCity());
            System.out.println("AQI: " + airQualityData.getAqi());
            System.out.println("PM2.5: " + airQualityData.getPm25());

        } catch (Exception e) {
            System.err.println("Error al obtener datos de calidad del aire: " + e.getMessage());
            AirQualityService.printAvailableCitiesExample();
        }
    }

    private static void handlePopulationMenu(Scanner scanner) {
        System.out.println("\n--- Gestión de Datos de Población ---");
        printSubMenu();

        try {
            int subOption = Integer.parseInt(scanner.nextLine().trim());

            switch (subOption) {
                case 1:
                    handlePopulationInsertion(scanner);
                    break;
                case 2:
                    PopulationService.printAvailableCountries();
                    break;
                case 3:
                    return;
                default:
                    System.out.println(ERROR_OPCION_INVALIDA);
            }
        } catch (NumberFormatException e) {
            System.out.println(ERROR_NUMERO_INVALIDO);
        }
    }

    private static void handlePopulationInsertion(Scanner scanner) {
        try {
            System.out.print("Ingrese el código de país (2 letras, ej: ES, US, DE): ");
            String countryCode = scanner.nextLine().trim().toUpperCase();

            if (countryCode.length() != 2) {
                System.out.println("Error: El código de país debe tener exactamente 2 caracteres");
                return;
            }

            PopulationData populationData = PopulationService.fetchPopulationData(countryCode);

            System.out.println("✓ Datos de población obtenidos:");
            System.out.println("País: " + populationData.getCountryCode());
            System.out.println("Población: " + String.format("%,d", populationData.getPopulation()) + " habitantes");

        } catch (Exception e) {
            System.err.println("Error al obtener datos de población: " + e.getMessage());
            PopulationService.printAvailableCountries();
        }
    }

    private static void printSubMenu() {
        System.out.println("1. Insertar datos");
        System.out.println("2. Consultar datos");
        System.out.println("3. Volver al menú principal");
        System.out.print("Seleccione: ");
    }

    private static void generateEnrichedData(Scanner scanner) {
        try {
            System.out.print("\nIngrese el nombre de la ciudad: ");
            String city = scanner.nextLine().trim();

            if (city.isEmpty()) {
                System.out.println("Error: El nombre de la ciudad no puede estar vacío.");
                return;
            }

            System.out.println("Obteniendo datos geográficos...");
            GeoData geoData = GeoService.fetchGeoData(city);

            System.out.println("Obteniendo datos meteorológicos...");
            Weather_data weatherData = WeatherService.fetchWeatherData(city);

            // VALIDACIÓN AGREGADA: Verificar que el código de país no esté vacío
            String countryCode = geoData.getCountryCode();
            if (countryCode == null || countryCode.trim().isEmpty()) {
                System.out.println("Error: No se pudo obtener el código de país para la ciudad especificada.");
                System.out.print("Por favor, ingrese manualmente el código de país (2 letras, ej: ES, US, DE): ");
                countryCode = scanner.nextLine().trim().toUpperCase();

                if (countryCode.length() != 2) {
                    System.out.println("Error: El código de país debe tener exactamente 2 caracteres");
                    return;
                }
            }

            System.out.println("Obteniendo datos de población para el país: " + countryCode);
            PopulationData populationData = PopulationService.fetchPopulationData(countryCode);

            System.out.println("Para datos de calidad del aire necesitamos información adicional:");
            System.out.print("Estado/Provincia: ");
            String state = scanner.nextLine().trim();
            System.out.print("País (en inglés completo): ");
            String country = scanner.nextLine().trim();

            AirQualityData airQualityData = null;
            try {
                System.out.println("Obteniendo datos de calidad del aire...");
                airQualityData = AirQualityService.fetchAirQualityData(city, state, country);
            } catch (Exception e) {
                System.err.println("Advertencia: No se pudieron obtener datos de calidad del aire: " + e.getMessage());
                // Crear datos de ejemplo para poder continuar
                airQualityData = new AirQualityData();
                airQualityData.setCity(city);
                airQualityData.setAqi(0);
                airQualityData.setPm25("N/A");
            }

            // Generar datos enriquecidos usando el método estático
            EnrichedData enrichedData = EnrichedData.enrich(weatherData, populationData, airQualityData, geoData);

            // Mostrar resultados
            System.out.println("\n=== REPORTE ENRIQUECIDO ===");
            System.out.println("Ciudad: " + enrichedData.getCity());
            System.out.println("País: " + enrichedData.getCountryCode());
            System.out.println("Coordenadas: " + geoData.getLat() + ", " + geoData.getLon());
            System.out.println("Temperatura: " + enrichedData.getTemperature() + "°C");
            System.out.println("Humedad: " + enrichedData.getHumidity() + "%");
            System.out.println("Calidad del Aire (AQI): " + enrichedData.getAqi());
            System.out.println("Población: " + String.format("%,d", enrichedData.getPopulation()) + " habitantes");
            System.out.println("Índice de Confort: " + String.format("%.2f", enrichedData.getComfortIndex()));
            System.out.println("Tipo de Clima: " + enrichedData.getClimateType());
            System.out.println("\n✓ Reporte generado con éxito!");

        } catch (Exception e) {
            System.err.println("Error al generar reporte: " + e.getMessage());
            e.printStackTrace();
        }
    }
}