package HttpClient.Service;

import HttpClient.auth.AuthStrategy;
import HttpClient.exception.HttpClientException;
import HttpClient.model.HttpResponse;

import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpDelete;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.client.methods.HttpRequestBase;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Arrays;

public class HttpClientService {
    public HttpResponse sendRequest(String url, String method, String requestBody, AuthStrategy authStrategy) throws HttpClientException {
        CloseableHttpClient httpClient = HttpClients.createDefault();
        CloseableHttpResponse response = null;

        try {
            HttpRequestBase request = createRequest(method, url, requestBody);
            request.setHeader("Content-Type", "application/json");
            request.setHeader("Accept", "application/json");


            if (authStrategy != null) {
                authStrategy.applyAuth(request);
            }

            response = httpClient.execute(request);

            int statusCode = response.getStatusLine().getStatusCode();
            String statusMessage = response.getStatusLine().getReasonPhrase();

            Map<String, List<String>> headers = new HashMap<>();
            Arrays.stream(response.getAllHeaders()).forEach(header -> {
                headers.put(header.getName(), Arrays.asList(header.getValue()));
            });

            String responseBody = "";
            HttpEntity entity = response.getEntity();

            if (entity != null) {
                responseBody = EntityUtils.toString(entity);
            }

            return new HttpResponse(statusCode, statusMessage, headers, responseBody);

        } catch (IOException e) {
            throw new HttpClientException("Error con Apache HttpClient: " + e.getMessage());
        } finally {
            closeResources(response, httpClient);
        }
    }

    private HttpRequestBase createRequest(String method, String url, String requestBody) throws HttpClientException {
        switch (method.toUpperCase()) {
            case "GET":
                return new HttpGet(url);
            case "POST":
                HttpPost post = new HttpPost(url);
                if (requestBody != null && !requestBody.isEmpty()) {
                    try {
                        post.setEntity(new StringEntity(requestBody, StandardCharsets.UTF_8));
                    } catch (Exception e) {
                        throw new HttpClientException("Error al configurar POST body: " + e.getMessage());
                    }
                }
                return post;
            case "PUT":
                HttpPut put = new HttpPut(url);
                if (requestBody != null && !requestBody.isEmpty()) {
                    try {
                        put.setEntity(new StringEntity(requestBody, StandardCharsets.UTF_8));
                    } catch (Exception e) {
                        throw new HttpClientException("Error al configurar PUT body: " + e.getMessage());
                    }
                }
                return put;
            case "DELETE":
                return new HttpDelete(url);
            default:
                throw new HttpClientException("Método HTTP no soportado: " + method);
        }
    }

    private void closeResources(CloseableHttpResponse response, CloseableHttpClient httpClient) {
        try {
            if (response != null) response.close();
            if (httpClient != null) httpClient.close();
        } catch (IOException e) {
            System.err.println("Error cerrando recursos: " + e.getMessage());
        }
    }
}