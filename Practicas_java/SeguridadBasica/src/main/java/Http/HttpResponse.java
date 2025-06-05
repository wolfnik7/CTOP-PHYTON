package Http;

public class HttpResponse {
    private final int statusCode;
    private final String statusMessage;
    private final String body;
    private final java.util.Map<String, String> headers;
    private final boolean isSuccessful;

    public HttpResponse(int statusCode, String statusMessage, String body,
                        java.util.Map<String, String> headers) {
        this.statusCode = statusCode;
        this.statusMessage = statusMessage;
        this.body = body;
        this.headers = headers;
        this.isSuccessful = statusCode >= 200 && statusCode < 300;
    }


    public int getStatusCode() { return statusCode; }
    public String getStatusMessage() { return statusMessage; }
    public String getBody() { return body; }
    public java.util.Map<String, String> getHeaders() { return headers; }
    public boolean isSuccessful() { return isSuccessful; }

    public String getHeader(String name) {
        return headers.get(name);
    }
}