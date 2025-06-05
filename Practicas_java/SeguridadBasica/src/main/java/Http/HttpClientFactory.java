package Http;

import Config.AppConfig;
import org.apache.hc.client5.http.classic.HttpClient;
import Http.ApacheHttpClientImpl;

public class HttpClientFactory {
    public static HttpClient createOkHttpClient(AppConfig config) {
        return new OkHttpClientImpl(config);
    }

    public static HttpClient createApacheClient() {
        return new ApacheHttpClientImpl();
    }
}