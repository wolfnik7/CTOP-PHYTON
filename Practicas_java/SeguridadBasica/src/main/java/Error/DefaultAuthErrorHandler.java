package Error;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DefaultAuthErrorHandler implements AuthErrorHandler {
    private final ObjectMapper objectMapper;

    public DefaultAuthErrorHandler() {
        this.objectMapper = new ObjectMapper();
    }

    @Override
    public void handleAuthError(int statusCode, String responseBody) {
        switch (statusCode) {
            case 401:
                System.out.println(" ERROR 401 - No autorizado");
                System.out.println("Causas posibles:");
                System.out.println("  • Token ausente o inválido");
                System.out.println("  • Token expirado");
                System.out.println("  • Formato de Authorization header incorrecto");
                break;

            case 403:
                System.out.println(" ERROR 403 - Prohibido");
                System.out.println("Causas posibles:");
                System.out.println("  • Token válido pero sin permisos suficientes");
                System.out.println("  • API Key sin acceso al recurso solicitado");
                System.out.println("  • Límite de rate limiting excedido");
                break;

            case 429:
                System.out.println(" ERROR 429 - Demasiadas peticiones");
                System.out.println("Acción recomendada: Implementar retry con backoff exponencial");
                break;
        }

        parseErrorDetails(responseBody);
    }

    @Override
    public boolean isAuthError(int statusCode) {
        return statusCode == 401 || statusCode == 403 || statusCode == 429;
    }

    private void parseErrorDetails(String responseBody) {
        try {
            JsonNode errorJson = objectMapper.readTree(responseBody);
            if (errorJson.has("error")) {
                System.out.println("Detalle: " + errorJson.get("error").asText());
            }
            if (errorJson.has("message")) {
                System.out.println("Mensaje: " + errorJson.get("message").asText());
            }
        } catch (Exception e) {
            if (responseBody != null && !responseBody.trim().isEmpty()) {
                System.out.println("Respuesta de error: " + responseBody);
            }
        }
    }
}