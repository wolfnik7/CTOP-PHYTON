package utils;

public class Config {
    // CORRECCIÓN: Asegúrate de que tu API key de OpenWeather sea válida
    public static final String OPEN_WEATHER_API_KEY = "9dd9147e0a667ba72c160248c65a4255";
    public static final String OPEN_WEATHER_URL = "https://api.openweathermap.org/data/2.5/weather?q=";

    public static final String IQAIR_API_KEY = "523b7e01-16dc-422a-9efa-fc3f6acde50a";
    public static final String IQAIR_URL = "http://api.airvisual.com/v2/city?";

    public static final String LOCATIONIQ_API_KEY = "pk.689ea094bc3c7704cbb8b2c459047c3c";
    public static final String LOCATIONIQ_URL = "https://us1.locationiq.com/v1/search.php?q=";

    // CORRECCIÓN: Verificar que esta ruta existe
    public static final String WORLD_BANK_CSV_PATH = "C:\\Users\\fbg\\Desktop\\Proyecto_Weather\\Proyecto_final2\\src\\main\\resources\\SYB61_253_Population Growth Rates in Urban areas and Capital cities.csv";
    public static final String OUTPUT_CSV_PATH = "output/enriched_data.csv";
}