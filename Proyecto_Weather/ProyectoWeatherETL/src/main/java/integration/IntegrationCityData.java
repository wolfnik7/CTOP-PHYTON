package integration;

public class IntegrationCityData {
    private String city;
    private String country;
    private double temperatureCelsius;
    private int humidity;
    private long population;
    private String airQualityLevel;
    private double comfortIndex;
    private double airQualityPerCapita;
    private String climateZone;

    // Constructor
    public IntegrationCityData(String city, String country) {
        this.city = city;
        this.country = country;
    }

    // Getters y Setters
    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getTemperatureCelsius() {
        return temperatureCelsius;
    }

    public void setTemperatureCelsius(double temperatureCelsius) {
        this.temperatureCelsius = temperatureCelsius;
    }

    public int getHumidity() {
        return humidity;
    }

    public void setHumidity(int humidity) {
        this.humidity = humidity;
    }

    public long getPopulation() {
        return population;
    }

    public void setPopulation(long population) {
        this.population = population;
    }

    public String getAirQualityLevel() {
        return airQualityLevel;
    }

    public void setAirQualityLevel(String airQualityLevel) {
        this.airQualityLevel = airQualityLevel;
    }

    public double getComfortIndex() {
        return comfortIndex;
    }

    public void setComfortIndex(double comfortIndex) {
        this.comfortIndex = comfortIndex;
    }

    public double getAirQualityPerCapita() {
        return airQualityPerCapita;
    }

    public void setAirQualityPerCapita(double airQualityPerCapita) {
        this.airQualityPerCapita = airQualityPerCapita;
    }

    public String getClimateZone() {
        return climateZone;
    }

    public void setClimateZone(String climateZone) {
        this.climateZone = climateZone;
    }

    @Override
    public String toString() {
        return "IntegratedCityData{" +
                "city='" + city + '\'' +
                ", country='" + country + '\'' +
                ", temperature=" + temperatureCelsius +
                "°C, humidity=" + humidity +
                "%, population=" + population +
                ", airQuality='" + airQualityLevel + '\'' +
                ", comfortIndex=" + comfortIndex +
                ", airQualityPerCapita=" + airQualityPerCapita +
                ", climateZone='" + climateZone + '\'' +
                '}';
    }
}