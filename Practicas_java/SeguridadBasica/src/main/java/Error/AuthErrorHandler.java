package Error;

public interface AuthErrorHandler {
    void handleAuthError(int statusCode, String responseBody);
    boolean isAuthError(int statusCode);
}