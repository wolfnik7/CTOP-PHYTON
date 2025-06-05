package Http;

import Autenticacion.AuthCredential;
import Config.AppConfig;
import okhttp3.*;
import org.apache.hc.client5.http.classic.HttpClient;

import java.io.IOException;
import java.util.concurrent.TimeUnit;


public class OkHttpClientImpl implements HttpClient {
    private final OkHttpClient client;

    public OkHttpClientImpl(AppConfig config) {
        this.client = new OkHttpClient.Builder()
                .connectTimeout(config.getConnectTimeout(), TimeUnit.MILLISECONDS)
                .readTimeout(config.getReadTimeout(), TimeUnit.MILLISECONDS)
                .writeTimeout(15, TimeUnit.SECONDS)
                .build();
    }

    @Override
    public HttpResponse get(String url, AuthCredential credential) throws IOException {
        return get(url, credential, new java.util.HashMap<>());
    }

    @Override
    public HttpResponse get(String url, AuthCredential credential,
                            java.util.Map<String, String> extraHeaders) throws IOException {

        Request.Builder requestBuilder = new Request.Builder()
                .url(url)
                .addHeader(credential.getHeaderName(), credential.getHeaderValue())
                .addHeader("Accept", "application/json")
                .addHeader("User-Agent", "AuthenticatedClient-OkHttp/1.0")
                .get();

        // Agregar headers adicionales
        extraHeaders.forEach(requestBuilder::addHeader);

        Request request = requestBuilder.build();

        try (Response response = client.newCall(request).execute()) {
            return convertOkHttpResponse(response);
        }
    }

    private HttpResponse convertOkHttpResponse(Response response) throws IOException {
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        response.headers().forEach(pair ->
                headers.put(pair.getFirst(), pair.getSecond()));

        String body = response.body() != null ? response.body().string() : "";

        return new HttpResponse(
                response.code(),
                response.message(),
                body,
                headers
        );
    }

    @Override
    public void close() {

    }
}