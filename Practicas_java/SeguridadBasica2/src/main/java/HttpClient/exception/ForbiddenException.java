package HttpClient.exception;

public class ForbiddenException extends HttpClientException {
    public ForbiddenException() {
        super("Error 403 Forbidden: No tienes permisos para acceder a este recurso");
    }
}
