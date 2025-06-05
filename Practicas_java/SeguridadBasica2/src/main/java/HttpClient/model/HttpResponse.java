package HttpClient.model;

import java.util.Map;
import java.util.List;

public class HttpResponse {
    private final int statusCode;
    private final String statusMessage;
    private final Map<String, List<String>> headers;
    private final String body;

    public HttpResponse(int statusCode, String statusMessage, Map<String, List<String>> headers, String body) {
        this.statusCode = statusCode;
        this.statusMessage = statusMessage;
        this.headers = headers;
        this.body = body;
    }

    // Getters
    public int getStatusCode() { return statusCode; }
    public String getStatusMessage() { return statusMessage; }
    public Map<String, List<String>> getHeaders() { return headers; }
    public String getBody() { return body; }
}