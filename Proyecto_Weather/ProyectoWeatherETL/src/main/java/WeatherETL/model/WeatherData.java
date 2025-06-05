package WeatherETL.model;

import java.time.LocalDateTime;

public class WeatherData {
    private String city;
    private String country;
    private double temperature;
    private double humidity;
    private String description;
    private LocalDateTime timestamp;
    private double pressure;
    private double windSpeed;

    // Constructor vacío para Jackson
    public WeatherData() {}

    public WeatherData(String city, String country, double temperature,
                       double humidity, String description, LocalDateTime timestamp,
                       double pressure, double windSpeed) {
        this.city = city;
        this.country = country;
        this.temperature = temperature;
        this.humidity = humidity;
        this.description = description;
        this.timestamp = timestamp;
        this.pressure = pressure;
        this.windSpeed = windSpeed;
    }

    // Getters y Setters
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public double getTemperature() { return temperature; }
    public void setTemperature(double temperature) { this.temperature = temperature; }

    public int getHumidity() { return humidity; }
    public void setHumidity(double humidity) { this.humidity = humidity; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public double getPressure() { return pressure; }
    public void setPressure(double pressure) { this.pressure = pressure; }

    public double getWindSpeed() { return windSpeed; }
    public void setWindSpeed(double windSpeed) { this.windSpeed = windSpeed; }

    @Override
    public String toString() {
        return String.format("WeatherData{city='%s', country='%s', temp=%.1f°C, humidity=%.1f%%, desc='%s', time=%s}",
                city, country, temperature, humidity, description, timestamp);
    }
}
