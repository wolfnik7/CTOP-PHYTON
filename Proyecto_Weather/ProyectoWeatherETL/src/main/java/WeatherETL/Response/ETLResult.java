package WeatherETL.Response;

import WeatherETL.model.WeatherData;

import java.time.LocalDateTime;
import java.util.List;

public class ETLResult {
    private boolean success;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private long durationMs;
    private int extractedRecords;
    private int transformedRecords;
    private int loadedRecords;
    private String errorMessage;
    private List<WeatherData> weatherData;

    // Getters y Setters
    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }

    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }

    public long getDurationMs() { return durationMs; }
    public void setDurationMs(long durationMs) { this.durationMs = durationMs; }

    public int getExtractedRecords() { return extractedRecords; }
    public void setExtractedRecords(int extractedRecords) { this.extractedRecords = extractedRecords; }

    public int getTransformedRecords() { return transformedRecords; }
    public void setTransformedRecords(int transformedRecords) { this.transformedRecords = transformedRecords; }

    public int getLoadedRecords() { return loadedRecords; }
    public void setLoadedRecords(int loadedRecords) { this.loadedRecords = loadedRecords; }

    public String getErrorMessage() { return errorMessage; }
    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }

    public List<WeatherData> getWeatherData() { return weatherData; }
    public void setWeatherData(List<WeatherData> weatherData) { this.weatherData = weatherData; }
}
