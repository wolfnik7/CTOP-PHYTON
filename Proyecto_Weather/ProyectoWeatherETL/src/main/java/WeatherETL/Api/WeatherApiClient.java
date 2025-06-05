package WeatherETL.Api;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

import java.io.IOException;

public class WeatherApiClient {

    private static final String BASE_URL = "https://api.openweathermap.org/data/2.5/weather";
    private final String apiKey;
    private final OkHttpClient httpClient;

    public WeatherApiClient(String apiKey) {
        this.apiKey = apiKey;
        this.httpClient = new OkHttpClient();
    }

    public String getWeatherData(String city) throws IOException {
        // Construir URL con ciudad y apiKey
        String url = String.format("%s?q=%s&appid=%s&units=metric&lang=es", BASE_URL, city, apiKey);

        Request request = new Request.Builder()
                .url(url)
                .build();

        try (Response response = httpClient.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Error en la llamada API: " + response);
            }
            return response.body().string();
        }
    }
}
