package Geo_Coordenadas_Pais.service;

import okhttp3.*;
import org.json.JSONArray;
import org.json.JSONObject;

public class GeolocationService {
    private final OkHttpClient client = new OkHttpClient();

    public String getCountryForCity(String city) {
        String url = "https://nominatim.openstreetmap.org/search?city=" + city + "&format=json";

        Request request = new Request.Builder()
                .url(url)
                .addHeader("User-Agent", "JavaApp")
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (response.isSuccessful() && response.body() != null) {
                JSONArray array = new JSONArray(response.body().string());
                if (!array.isEmpty()) {
                    JSONObject obj = array.getJSONObject(0);
                    return obj.getString("display_name").split(",")[2].trim();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "Unknown";
    }
}