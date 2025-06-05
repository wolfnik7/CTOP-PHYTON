package HttpClient.auth;

public class AuthStrategyFactory {
    public static AuthStrategy create(String authType, String credential) {
        if ("Bearer".equalsIgnoreCase(authType)) {
            return new BearerAuthStrategy(credential);
        } else if ("X-API-Key".equalsIgnoreCase(authType)) {
            return new ApiKeyAuthStrategy(credential);
        }
        throw new IllegalArgumentException("Tipo de autenticación no soportado: " + authType);
    }
}