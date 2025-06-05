package models;

public class EnrichedData {
    private String city;
    private String countryCode;
    private double temperature;
    private double humidity;
    private long population;
    private double aqi;
    private double comfortIndex;
    private String climateType;

    // Getters
    public String getCity() {
        return city;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public double getTemperature() {
        return temperature;
    }

    public double getHumidity() {
        return humidity;
    }

    public long getPopulation() {
        return population;
    }

    public double getAqi() {
        return aqi;
    }

    public double getComfortIndex() {
        return comfortIndex;
    }

    public String getClimateType() {
        return climateType;
    }

    // Setters
    public void setCity(String city) {
        this.city = city;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public void setHumidity(double humidity) {
        this.humidity = humidity;
    }

    public void setPopulation(long population) {
        this.population = population;
    }

    public void setAqi(double aqi) {
        this.aqi = aqi;
    }

    public void setComfortIndex(double comfortIndex) {
        this.comfortIndex = comfortIndex;
    }

    public void setClimateType(String climateType) {
        this.climateType = climateType;
    }

    public static EnrichedData enrich(
            Weather_data weather,
            PopulationData population,
            AirQualityData airQuality,
            GeoData geo
    ) {
        EnrichedData data = new EnrichedData();
        data.setCity(weather.getCity());
        data.setCountryCode(geo.getCountryCode());
        data.setTemperature(weather.getTemperature());
        data.setHumidity(weather.getHumidity());
        data.setPopulation(population.getPopulation());
        data.setAqi(airQuality.getAqi());
        data.setComfortIndex(calculateComfortIndex(weather.getTemperature(), weather.getHumidity()));
        data.setClimateType(assignClimateType(weather.getTemperature()));
        return data;
    }

    private static double calculateComfortIndex(double temp, double humidity) {
        return temp + (humidity * 0.1);
    }

    private static String assignClimateType(double temp) {
        if (temp > 30) return "Tropical";
        else if (temp > 15) return "Templado";
        else return "Frío";
    }
}