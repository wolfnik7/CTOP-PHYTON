package HttpClient.auth;


import org.apache.http.client.methods.HttpRequestBase;

import java.net.HttpURLConnection;

public interface AuthStrategy {
    void applyAuth(HttpURLConnection connection);

    void applyAuth(HttpRequestBase request);
}
