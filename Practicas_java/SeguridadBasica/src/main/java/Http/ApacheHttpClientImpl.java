package Http;

import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.ClassicHttpResponse;
import org.apache.hc.core5.http.Header;
import org.apache.hc.core5.http.io.entity.EntityUtils;

/**
 * Implementación con Apache HttpClient
 */
class ApacheHttpClientImpl implements HttpClient {
    private final CloseableHttpClient client;

    public ApacheHttpClientImpl() {
        this.client = HttpClients.createDefault();
    }

    @Override
    public HttpResponse get(String url, AuthCredential credential) throws IOException {
        return get(url, credential, new java.util.HashMap<>());
    }

    @Override
    public HttpResponse get(String url, AuthCredential credential,
                            java.util.Map<String, String> extraHeaders) throws IOException {

        HttpGet httpGet = new HttpGet(url);

        // Configurar autenticación
        httpGet.setHeader(credential.getHeaderName(), credential.getHeaderValue());

        // Headers básicos
        httpGet.setHeader("Accept", "application/json");
        httpGet.setHeader("User-Agent", "AuthenticatedClient-Apache/1.0");

        // Headers adicionales
        extraHeaders.forEach(httpGet::setHeader);

        try (CloseableHttpClient client = HttpClients.createDefault()) {
            ClassicHttpResponse response = client.execute(httpGet);
            return convertApacheResponse(response);
        }
    }

    private HttpResponse convertApacheResponse(ClassicHttpResponse response) throws IOException {
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        for (Header header : response.getHeaders()) {
            headers.put(header.getName(), header.getValue());
        }

        String body = "";
        if (response.getEntity() != null) {
            body = EntityUtils.toString(response.getEntity());
        }

        return new HttpResponse(
                response.getCode(),
                response.getReasonPhrase(),
                body,
                headers
        );
    }

    @Override
    public void close() throws IOException {
        client.close();
    }
}
