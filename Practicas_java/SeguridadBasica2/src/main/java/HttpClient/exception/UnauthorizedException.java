package HttpClient.exception;


public class UnauthorizedException extends HttpClientException {
    public UnauthorizedException() {
        super("Error 401 Unauthorized: Token inválido o no proporcionado");
    }
}
