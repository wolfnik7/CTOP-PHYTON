package AirQuality.service;

import okhttp3.*;
import org.json.JSONObject;

public class AirQualityService {
    private final String apiKey;
    private final OkHttpClient client = new OkHttpClient();


    public AirQualityService(String apiKey) {
        this.apiKey = apiKey;
    }

    public String getAirQualityForCity(String city) {
        String url = "https://api.openaq.org/v2/latest?city=" + city;
        Request request = new Request.Builder()
                .url(url)
                .addHeader("X-API-Key", apiKey)
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (response.isSuccessful() && response.body() != null) {
                JSONObject json = new JSONObject(response.body().string());
                return json.toString(); // Adaptar para extraer el valor exacto
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "N/A";
    }
}

