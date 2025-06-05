package Config;

public class TokenService {
    private static final long TOKEN_EXPIRY_MINUTES = 5;

    public void demonstrateTokenExpiration() {
        System.out.println(" Demostrando manejo de expiración de tokens...");

        // Crear token con expiración
        long expirationTime = System.currentTimeMillis() + (TOKEN_EXPIRY_MINUTES * 60 * 1000);
        String tokenWithExpiration = createTokenWithExpiration(expirationTime);

        System.out.println("Token creado con expiración: " + new java.util.Date(expirationTime));

        // Verificar expiración
        if (isTokenExpired(tokenWithExpiration)) {
            System.out.println("⚠ Token expirado - Iniciando proceso de renovación");
            String newToken = refreshToken(tokenWithExpiration);
            System.out.println(" Token renovado exitosamente");
        } else {
            System.out.println("Token válido");
        }
    }

    private String createTokenWithExpiration(long expirationTime) {
        return "token-example:" + expirationTime;
    }

    private boolean isTokenExpired(String tokenWithExpiration) {
        try {
            String[] parts = tokenWithExpiration.split(":");
            if (parts.length == 2) {
                long expiration = Long.parseLong(parts[1]);
                return System.currentTimeMillis() > expiration;
            }
        } catch (NumberFormatException e) {
            System.err.println("Formato de token inválido para verificación de expiración");
        }
        return false;
    }

    private String refreshToken(String expiredToken) {
        // Simular proceso de refresh
        System.out.println("Ejecutando refresh token...");
        long newExpirationTime = System.currentTimeMillis() + (TOKEN_EXPIRY_MINUTES * 60 * 1000);
        return createTokenWithExpiration(newExpirationTime);
    }
}