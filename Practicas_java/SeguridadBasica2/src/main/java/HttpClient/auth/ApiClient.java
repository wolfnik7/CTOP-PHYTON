package HttpClient.auth;



import HttpClient.auth.AuthStrategy;
import HttpClient.auth.AuthStrategyFactory;
import HttpClient.exception.ForbiddenException;
import HttpClient.exception.HttpClientException;
import HttpClient.exception.UnauthorizedException;
import HttpClient.model.HttpResponse;
import HttpClient.Service.HttpClientService;


public class ApiClient {
    private final HttpClientService httpService;
    private AuthStrategy authStrategy;
    private String baseUrl;

    public ApiClient(String baseUrl) {
        this.httpService = new HttpClientService();
        this.baseUrl = baseUrl;
    }


    public void setAuthentication(String authType, String credential) {
        if (authType == null || credential == null) {
            this.authStrategy = null;
            return;
        }

        try {
            this.authStrategy = AuthStrategyFactory.create(authType, credential);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Tipo de autenticación no válido: " + authType);
        }
    }


    public void clearAuthentication() {
        this.authStrategy = null;
    }


    public void setBearerToken(String token) {
        setAuthentication("Bearer", token);
    }


    public void setApiKey(String apiKey) {
        setAuthentication("X-API-Key", apiKey);
    }


    public void setBaseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
    }


    public HttpResponse get(String endpoint) throws HttpClientException {
        return makeRequest("GET", endpoint, null);
    }

    public HttpResponse post(String endpoint, String requestBody) throws HttpClientException {
        return makeRequest("POST", endpoint, requestBody);
    }


    public HttpResponse put(String endpoint, String requestBody) throws HttpClientException {
        return makeRequest("PUT", endpoint, requestBody);
    }


    public HttpResponse delete(String endpoint) throws HttpClientException {
        return makeRequest("DELETE", endpoint, null);
    }


    private HttpResponse makeRequest(String method, String endpoint, String requestBody) throws HttpClientException {
        String fullUrl = baseUrl + (endpoint.startsWith("/") ? endpoint : "/" + endpoint);

        try {
            HttpResponse response = httpService.sendRequest(fullUrl, method, requestBody, authStrategy);


            switch (response.getStatusCode()) {
                case 401:
                    throw new UnauthorizedException();
                case 403:
                    throw new ForbiddenException();
                default:
                    return response;
            }

        } catch (UnauthorizedException | ForbiddenException e) {
            throw e;
        } catch (HttpClientException e) {
            throw new HttpClientException("Error en petición " + method + " a " + fullUrl + ": " + e.getMessage(), e);
        }
    }


    public HttpResponse testInvalidToken(String endpoint, String invalidToken) throws HttpClientException {
        System.out.println(" Simulando token inválido: " + invalidToken);


        AuthStrategy originalAuth = this.authStrategy;

        try {

            setBearerToken(invalidToken);


            return get(endpoint);

        } catch (UnauthorizedException e) {
            System.out.println(" Token inválido detectado - Error 401 Unauthorized");
            throw e;
        } catch (ForbiddenException e) {
            System.out.println(" Token sin permisos - Error 403 Forbidden");
            throw e;
        } finally {

            this.authStrategy = originalAuth;
        }
    }


    public void analyzeAuthResponse(HttpResponse response) {
        System.out.println("\n === ANÁLISIS DE RESPUESTA DE AUTENTICACIÓN ===");
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Status Message: " + response.getStatusMessage());

        switch (response.getStatusCode()) {
            case 200:
            case 201:
                System.out.println(" Autenticación exitosa");
                break;
            case 401:
                System.out.println(" Error de autenticación:");
                System.out.println("   - Token no proporcionado");
                System.out.println("   - Token expirado");
                System.out.println("   - Token malformado");
                System.out.println("   - Credenciales incorrectas");
                break;
            case 403:
                System.out.println(" Error de autorización:");
                System.out.println("   - Token válido pero sin permisos");
                System.out.println("   - Acceso denegado al recurso");
                System.out.println("   - Rol insuficiente");
                break;
            default:
                System.out.println("ℹ Otro tipo de respuesta");
        }


        System.out.println("\n Headers relevantes:");
        response.getHeaders().forEach((key, values) -> {
            if (key != null && (key.toLowerCase().contains("auth") ||
                    key.toLowerCase().contains("www-authenticate") ||
                    key.toLowerCase().contains("authorization"))) {
                System.out.println("   " + key + ": " + values);
            }
        });


        if (response.getStatusCode() >= 400 && response.getBody() != null && !response.getBody().isEmpty()) {
            System.out.println("\n Cuerpo de la respuesta:");
            System.out.println(response.getBody());
        }
    }


    public String getAuthInfo() {
        if (authStrategy == null) {
            return "Sin autenticación configurada";
        }


        String authType = authStrategy.getClass().getSimpleName().replace("AuthStrategy", "");
        return "Autenticación configurada: " + authType;
    }

    public String getBaseUrl() {
        return baseUrl;
    }

    public boolean hasAuthentication() {
        return authStrategy != null;
    }
}