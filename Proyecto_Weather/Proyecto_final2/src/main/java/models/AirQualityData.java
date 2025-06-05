package models;

import java.time.LocalDateTime;

public class AirQualityData {
    private int aqi;
    private String pm25;
    private LocalDateTime timestamp;
    private String city;

    public void setAqi(int aqi) {
        this.aqi = aqi;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setPm25(String pm25) {
        this.pm25 = pm25;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    // Getters
    public int getAqi() {
        return aqi;
    }

    public String getPm25() {
        return pm25;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}