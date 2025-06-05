import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.conn.ConnectTimeoutException;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;

import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class HttpClient {
    private static final int TIMEOUT = 5000; // milliseconds
    private final CloseableHttpClient httpClient;
    private final RequestConfig requestConfig;

    public HttpClient() {
        this.requestConfig = RequestConfig.custom()
                .setConnectTimeout(TIMEOUT)
                .setSocketTimeout(TIMEOUT)
                .build();

        this.httpClient = HttpClients.custom()
                .setDefaultRequestConfig(requestConfig)
                .build();
    }

    public String fetchData(String apiUrl, String resourceType) throws IOException {
        return fetchData(apiUrl, resourceType, null, null);
    }

    public String fetchData(String apiUrl, String resourceType, Map<String, String> queryParams,
                            Map<String, String> headers) throws IOException {
        try {
            URIBuilder uriBuilder = new URIBuilder(apiUrl);

            if (queryParams != null && !queryParams.isEmpty()) {
                List<NameValuePair> params = new ArrayList<>();
                for (Map.Entry<String, String> entry : queryParams.entrySet()) {
                    params.add(new BasicNameValuePair(entry.getKey(), entry.getValue()));
                }
                uriBuilder.addParameters(params);
            }

            URI uri = uriBuilder.build();
            HttpGet request = new HttpGet(uri);

            request.addHeader("User-Agent", "Java-HttpClient/1.0");
            request.addHeader("X-Curso-Java", "ETL2025");

            if (headers != null && !headers.isEmpty()) {
                for (Map.Entry<String, String> entry : headers.entrySet()) {
                    request.addHeader(entry.getKey(), entry.getValue());
                }
            }

            HttpResponse response = httpClient.execute(request);
            int statusCode = response.getStatusLine().getStatusCode();
            String statusMessage = response.getStatusLine().getReasonPhrase();


            if (statusCode >= 400) {
                throw new HttpClientException(
                        "Error en la petición HTTP: " + statusCode + " " + statusMessage,
                        statusCode
                );
            }

            logResponse(resourceType, statusCode, statusMessage);
            logHeaders(response);

            HttpEntity entity = response.getEntity();
            if (entity == null) {
                throw new IOException("Respuesta vacía del servidor");
            }

            String responseBody = EntityUtils.toString(entity);
            logResponseBody(responseBody);
            return responseBody;

        } catch (SocketTimeoutException e) {
            throw new IOException("Timeout en la conexión: " + e.getMessage(), e);
        } catch (ConnectTimeoutException e) {
            throw new IOException("Timeout al establecer conexión: " + e.getMessage(), e);
        } catch (URISyntaxException e) {
            throw new IOException("URI mal formada: " + e.getMessage(), e);
        } catch (Exception e) {
            throw new IOException("Error inesperado: " + e.getMessage(), e);
        }
    }

    private void logResponse(String resourceType, int statusCode, String message) {
        System.out.println("---------------------------------------------");
        System.out.println("Obteniendo " + resourceType + " - Código HTTP: " + statusCode + " " + message);
        System.out.println("----------------------------------------------- \n");
    }

    private void logHeaders(HttpResponse response) {
        System.out.println("HEADERS DE RESPUESTA:");
        org.apache.http.Header[] allHeaders = response.getAllHeaders();
        for (org.apache.http.Header header : allHeaders) {
            System.out.println(header.getName() + ": " + header.getValue());
        }
        System.out.println("----------------------------------------------- \n");
    }

    private void logResponseBody(String body) {
        System.out.println("CUERPO DE RESPUESTA (primeros 300 caracteres):");
        System.out.println(body.length() > 300 ? body.substring(0, 300) + "..." : body);
        System.out.println("\n----------------------------------------------- \n");
    }

    public void close() throws IOException {
        if (httpClient != null) {
            httpClient.close();
        }
    }
}