package HttpClient.auth;

import java.net.HttpURLConnection;
import org.apache.http.client.methods.HttpRequestBase;

public class BearerAuthStrategy implements AuthStrategy {
    private final String token;

    public BearerAuthStrategy(String token) {
        this.token = token;
    }

    @Override
    public void applyAuth(HttpURLConnection connection) {
        connection.setRequestProperty("Authorization", "Bearer " + token);
    }

    @Override
    public void applyAuth(HttpRequestBase request) {
        request.setHeader("Authorization", "Bearer " + token);
    }


    public String getToken() {
        return token;
    }
}