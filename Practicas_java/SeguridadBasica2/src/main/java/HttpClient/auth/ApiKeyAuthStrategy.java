package HttpClient.auth;


import java.net.HttpURLConnection;
import org.apache.http.client.methods.HttpRequestBase;

public class ApiKeyAuthStrategy implements AuthStrategy {
    private final String apiKey;

    public ApiKeyAuthStrategy(String apiKey) {
        this.apiKey = apiKey;
    }

    @Override
    public void applyAuth(HttpURLConnection connection) {
        connection.setRequestProperty("X-API-Key", apiKey);
    }

    @Override
    public void applyAuth(HttpRequestBase request) {
        request.setHeader("X-API-Key", apiKey);
    }


    public String getApiKey() {
        return apiKey;
    }
}
