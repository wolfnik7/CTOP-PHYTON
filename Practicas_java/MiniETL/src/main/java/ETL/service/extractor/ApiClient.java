package ETL.service.extractor;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import ETL.exception.ExtractionException;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class ApiClient {
    private static final int CONNECT_TIMEOUT = 30;
    private static final int READ_TIMEOUT = 30;
    private static final String USER_AGENT = "ETL-Java-App/1.0";

    private final OkHttpClient client;

    public ApiClient() {
        this.client = new OkHttpClient.Builder()
                .connectTimeout(CONNECT_TIMEOUT, TimeUnit.SECONDS)
                .readTimeout(READ_TIMEOUT, TimeUnit.SECONDS)
                .retryOnConnectionFailure(true)
                .build();
    }


    public String get(String url) throws ExtractionException {
        Request request = new Request.Builder()
                .url(url)
                .addHeader("Accept", "application/json")
                .addHeader("User-Agent", USER_AGENT)
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new ExtractionException(
                        "Error HTTP " + response.code() + ": " + response.message()
                );
            }

            ResponseBody body = response.body();
            if (body == null) {
                throw new ExtractionException("Respuesta vacía de la API");
            }

            return body.string();

        } catch (IOException e) {
            throw new ExtractionException("Error de conexión: " + e.getMessage(), e);
        }
    }

    public void close() {
        if (client != null) {
            client.dispatcher().executorService().shutdown();
            client.connectionPool().evictAll();
        }
    }
}