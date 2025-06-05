package PoblationETL.model;

public class CityData {
    private String city;
    private String country;
    private double temperatureCelsius;
    private int humidity;
    private long population;
    private String airQualityLevel;
    private double comfortIndex;
    private double airQualityPerCapita;
    private String climateZone;

    public CityData(String city, String country, double temperatureCelsius, int humidity,
                   long population, String airQualityLevel, double comfortIndex) {
        this.city = city;
        this.country = country;
        this.temperatureCelsius = temperatureCelsius;
        this.humidity = humidity;
        this.population = population;
        this.airQualityLevel = airQualityLevel;
        this.comfortIndex = comfortIndex;
    }

    // Getters y setters existentes...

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
        return "CityData{" +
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