package App.Menu;

import HttpClient.auth.AuthStrategy;
import HttpClient.auth.AuthStrategyFactory;
import HttpClient.auth.ApiClient;
import HttpClient.exception.ForbiddenException;
import HttpClient.exception.HttpClientException;
import HttpClient.exception.UnauthorizedException;
import HttpClient.model.HttpResponse;
import HttpClient.Service.HttpClientService;
import org.jline.reader.LineReader;
import org.jline.reader.LineReaderBuilder;
import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;

import java.io.IOException;
import java.util.Scanner;

public class InteractiveMenu {
    private final HttpClientService httpClient;
    private final ApiClient apiClient;
    private String currentUrl = "https://jsonplaceholder.typicode.com/posts";
    private String currentAuthType;
    private String currentToken;
    private AuthStrategy currentAuthStrategy;

    public InteractiveMenu() {
        this.httpClient = new HttpClientService();
        this.apiClient = new ApiClient(currentUrl);
    }

    public void start() {
        try {
            Terminal terminal = TerminalBuilder.terminal();
            LineReader reader = LineReaderBuilder.builder()
                    .terminal(terminal)
                    .build();

            System.out.println("=== JSONPlaceholder API Client ===");
            System.out.println("URL por defecto configurada: " + currentUrl);
            displayMainMenu(reader);
        } catch (IOException e) {
            System.err.println("Error al inicializar la terminal: " + e.getMessage());
            fallbackToScanner();
        }
    }

    private void displayMainMenu(LineReader reader) {
        boolean running = true;
        while (running) {
            printMenuHeader();
            String choice = reader.readLine("Seleccione una opción: ").trim();

            switch (choice) {
                case "1":
                    configureUrl(reader);
                    break;
                case "2":
                    configureAuth(reader);
                    break;
                case "3":
                    listPosts();
                    break;
                case "4":
                    getPostById(reader);
                    break;
                case "5":
                    createPost(reader);
                    break;
                case "6":
                    updatePost(reader);
                    break;
                case "7":
                    deletePost(reader);
                    break;
                case "8":
                    simulateInvalidToken(reader);
                    break;
                case "9":
                    showCurrentConfig();
                    break;
                case "10":
                    running = false;
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }
        }
    }

    private void fallbackToScanner() {
        System.out.println("Usando modo de consola básico...");
        Scanner scanner = new Scanner(System.in);

        boolean running = true;
        while (running) {
            printMenuHeader();
            System.out.print("Seleccione una opción: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    configureUrlWithScanner(scanner);
                    break;
                case "2":
                    configureAuthWithScanner(scanner);
                    break;
                case "3":
                    listPosts();
                    break;
                case "4":
                    getPostByIdWithScanner(scanner);
                    break;
                case "5":
                    createPostWithScanner(scanner);
                    break;
                case "6":
                    updatePostWithScanner(scanner);
                    break;
                case "7":
                    deletePostWithScanner(scanner);
                    break;
                case "8":
                    simulateInvalidTokenWithScanner(scanner);
                    break;
                case "9":
                    showCurrentConfig();
                    break;
                case "10":
                    running = false;
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }
        }
        scanner.close();
    }

    private void printMenuHeader() {
        System.out.println("\n=== Menú Principal ===");
        System.out.println("1. Cambiar URL de la API (Actual: " + currentUrl + ")");
        System.out.println("2. Configurar autenticación");
        System.out.println("3. Listar todos los posts");
        System.out.println("4. Obtener post por ID");
        System.out.println("5. Crear nuevo post");
        System.out.println("6. Actualizar post existente");
        System.out.println("7. Eliminar post");
        System.out.println("8. 🔍 Simular token inválido y analizar respuesta");
        System.out.println("9. Mostrar configuración actual");
        System.out.println("10. Salir");
    }

    private void configureUrl(LineReader reader) {
        String newUrl = reader.readLine("Ingrese la nueva URL (deje vacío para usar JSONPlaceholder): ").trim();
        if (!newUrl.isEmpty()) {
            currentUrl = newUrl;
            apiClient.setBaseUrl(currentUrl);
            System.out.println("URL actualizada correctamente.");
        } else {
            currentUrl = "https://jsonplaceholder.typicode.com/posts";
            apiClient.setBaseUrl(currentUrl);
            System.out.println("Usando JSONPlaceholder por defecto.");
        }
    }

    private void configureAuth(LineReader reader) {
        System.out.println("Tipos de autenticación disponibles:");
        System.out.println("1. Bearer Token");
        System.out.println("2. API Key (X-API-Key)");
        System.out.println("3. Sin autenticación");

        String choice = reader.readLine("Seleccione el tipo de autenticación: ").trim();

        switch (choice) {
            case "1":
                String bearerToken = reader.readLine("Ingrese el Bearer Token: ").trim();
                if (!bearerToken.isEmpty()) {
                    currentAuthType = "Bearer";
                    currentToken = bearerToken;
                    currentAuthStrategy = AuthStrategyFactory.create("Bearer", bearerToken);
                    apiClient.setBearerToken(bearerToken);
                    System.out.println("Autenticación Bearer configurada correctamente.");
                }
                break;
            case "2":
                String apiKey = reader.readLine("Ingrese la API Key: ").trim();
                if (!apiKey.isEmpty()) {
                    currentAuthType = "X-API-Key";
                    currentToken = apiKey;
                    currentAuthStrategy = AuthStrategyFactory.create("X-API-Key", apiKey);
                    apiClient.setApiKey(apiKey);
                    System.out.println("Autenticación API Key configurada correctamente.");
                }
                break;
            case "3":
                currentAuthType = null;
                currentToken = null;
                currentAuthStrategy = null;
                apiClient.clearAuthentication();
                System.out.println("Autenticación deshabilitada.");
                break;
            default:
                System.out.println("Opción no válida.");
        }
    }

    private void configureAuthWithScanner(Scanner scanner) {
        System.out.println("Tipos de autenticación disponibles:");
        System.out.println("1. Bearer Token");
        System.out.println("2. API Key (X-API-Key)");
        System.out.println("3. Sin autenticación");

        System.out.print("Seleccione el tipo de autenticación: ");
        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":
                System.out.print("Ingrese el Bearer Token: ");
                String bearerToken = scanner.nextLine().trim();
                if (!bearerToken.isEmpty()) {
                    currentAuthType = "Bearer";
                    currentToken = bearerToken;
                    currentAuthStrategy = AuthStrategyFactory.create("Bearer", bearerToken);
                    apiClient.setBearerToken(bearerToken);
                    System.out.println("Autenticación Bearer configurada correctamente.");
                }
                break;
            case "2":
                System.out.print("Ingrese la API Key: ");
                String apiKey = scanner.nextLine().trim();
                if (!apiKey.isEmpty()) {
                    currentAuthType = "X-API-Key";
                    currentToken = apiKey;
                    currentAuthStrategy = AuthStrategyFactory.create("X-API-Key", apiKey);
                    apiClient.setApiKey(apiKey);
                    System.out.println("Autenticación API Key configurada correctamente.");
                }
                break;
            case "3":
                currentAuthType = null;
                currentToken = null;
                currentAuthStrategy = null;
                apiClient.clearAuthentication();
                System.out.println("Autenticación deshabilitada.");
                break;
            default:
                System.out.println("Opción no válida.");
        }
    }

    private void listPosts() {
        try {
            HttpResponse response = httpClient.sendRequest(currentUrl, "GET", null, currentAuthStrategy);
            printResponse(response);
        } catch (HttpClientException e) {
            System.out.println("Error al listar posts: " + e.getMessage());
        }
    }

    private void getPostById(LineReader reader) {
        String id = reader.readLine("Ingrese el ID del post: ").trim();
        try {
            HttpResponse response = httpClient.sendRequest(currentUrl + "/" + id, "GET", null, currentAuthStrategy);
            printResponse(response);
        } catch (HttpClientException e) {
            System.out.println("Error al obtener el post: " + e.getMessage());
        }
    }

    private void createPost(LineReader reader) {
        System.out.println("Ingrese los datos del nuevo post (formato JSON):");
        System.out.println("Ejemplo: {\"title\": \"foo\", \"body\": \"bar\", \"userId\": 1}");
        System.out.println("(Escriba END en una línea nueva para finalizar)");

        try {
            StringBuilder bodyBuilder = new StringBuilder();
            String line;
            while (!(line = reader.readLine()).equals("END")) {
                bodyBuilder.append(line).append("\n");
            }
            String requestBody = bodyBuilder.toString().trim();

            HttpResponse response = httpClient.sendRequest(currentUrl, "POST", requestBody, currentAuthStrategy);
            printResponse(response);
        } catch (Exception e) {
            System.out.println("Error al crear el post: " + e.getMessage());
        }
    }

    private void updatePost(LineReader reader) {
        String id = reader.readLine("Ingrese el ID del post a actualizar: ").trim();
        System.out.println("Ingrese los nuevos datos del post (formato JSON):");
        System.out.println("Ejemplo: {\"id\": 1, \"title\": \"foo\", \"body\": \"bar\", \"userId\": 1}");
        System.out.println("(Escriba END en una línea nueva para finalizar)");

        try {
            StringBuilder bodyBuilder = new StringBuilder();
            String line;
            while (!(line = reader.readLine()).equals("END")) {
                bodyBuilder.append(line).append("\n");
            }
            String requestBody = bodyBuilder.toString().trim();

            HttpResponse response = httpClient.sendRequest(currentUrl + "/" + id, "PUT", requestBody, currentAuthStrategy);
            printResponse(response);
        } catch (Exception e) {
            System.out.println("Error al actualizar el post: " + e.getMessage());
        }
    }

    private void deletePost(LineReader reader) {
        String id = reader.readLine("Ingrese el ID del post a eliminar: ").trim();
        try {
            HttpResponse response = httpClient.sendRequest(currentUrl + "/" + id, "DELETE", null, currentAuthStrategy);
            printResponse(response);
        } catch (HttpClientException e) {
            System.out.println("Error al eliminar el post: " + e.getMessage());
        }
    }

    private void configureUrlWithScanner(Scanner scanner) {
        System.out.print("Ingrese la nueva URL (deje vacío para usar JSONPlaceholder): ");
        String newUrl = scanner.nextLine().trim();
        if (!newUrl.isEmpty()) {
            currentUrl = newUrl;
            apiClient.setBaseUrl(currentUrl);
            System.out.println("URL actualizada correctamente.");
        } else {
            currentUrl = "https://jsonplaceholder.typicode.com/posts";
            apiClient.setBaseUrl(currentUrl);
            System.out.println("Usando JSONPlaceholder por defecto.");
        }
    }

    private void getPostByIdWithScanner(Scanner scanner) {
        System.out.print("Ingrese el ID del post: ");
        String id = scanner.nextLine().trim();
        try {
            HttpResponse response = httpClient.sendRequest(currentUrl + "/" + id, "GET", null, currentAuthStrategy);
            printResponse(response);
        } catch (HttpClientException e) {
            System.out.println("Error al obtener el post: " + e.getMessage());
        }
    }

    private void createPostWithScanner(Scanner scanner) {
        System.out.println("Ingrese los datos del nuevo post (formato JSON):");
        System.out.println("Ejemplo: {\"title\": \"foo\", \"body\": \"bar\", \"userId\": 1}");
        System.out.println("(Escriba END en una línea nueva para finalizar)");

        try {
            StringBuilder bodyBuilder = new StringBuilder();
            String line;
            while (!(line = scanner.nextLine()).equals("END")) {
                bodyBuilder.append(line).append("\n");
            }
            String requestBody = bodyBuilder.toString().trim();

            HttpResponse response = httpClient.sendRequest(currentUrl, "POST", requestBody, currentAuthStrategy);
            printResponse(response);
        } catch (Exception e) {
            System.out.println("Error al crear el post: " + e.getMessage());
        }
    }

    private void updatePostWithScanner(Scanner scanner) {
        System.out.print("Ingrese el ID del post a actualizar: ");
        String id = scanner.nextLine().trim();
        System.out.println("Ingrese los nuevos datos del post (formato JSON):");
        System.out.println("Ejemplo: {\"id\": 1, \"title\": \"foo\", \"body\": \"bar\", \"userId\": 1}");
        System.out.println("(Escriba END en una línea nueva para finalizar)");

        try {
            StringBuilder bodyBuilder = new StringBuilder();
            String line;
            while (!(line = scanner.nextLine()).equals("END")) {
                bodyBuilder.append(line).append("\n");
            }
            String requestBody = bodyBuilder.toString().trim();

            HttpResponse response = httpClient.sendRequest(currentUrl + "/" + id, "PUT", requestBody, currentAuthStrategy);
            printResponse(response);
        } catch (Exception e) {
            System.out.println("Error al actualizar el post: " + e.getMessage());
        }
    }

    private void deletePostWithScanner(Scanner scanner) {
        System.out.print("Ingrese el ID del post a eliminar: ");
        String id = scanner.nextLine().trim();
        try {
            HttpResponse response = httpClient.sendRequest(currentUrl + "/" + id, "DELETE", null, currentAuthStrategy);
            printResponse(response);
        } catch (HttpClientException e) {
            System.out.println("Error al eliminar el post: " + e.getMessage());
        }
    }

    private void printResponse(HttpResponse response) {
        System.out.println("\n=== Respuesta HTTP ===");
        System.out.println("Status: " + response.getStatusCode() + " " + response.getStatusMessage());

        System.out.println("\nHeaders:");
        response.getHeaders().forEach((key, value) -> {
            if (key != null) {
                System.out.println(key + ": " + value);
            }
        });

        System.out.println("\nBody:");
        System.out.println(response.getBody());
    }

    private void showCurrentConfig() {
        System.out.println("\n=== Configuración Actual ===");
        System.out.println("URL API: " + currentUrl);
        System.out.println("Tipo Autenticación: " + (currentAuthType != null ? currentAuthType : "No configurada"));
        System.out.println("Token/API Key: " + (currentToken != null ? "*****" : "No configurado"));
        System.out.println("ApiClient: " + apiClient.getAuthInfo());
    }

    private void simulateInvalidToken(LineReader reader) {
        System.out.println("\n === SIMULACIÓN DE TOKEN INVÁLIDO ===");
        System.out.println("Esta función simula diferentes escenarios de tokens inválidos");
        System.out.println("para analizar las respuestas del servidor.\n");

        System.out.println("Opciones de simulación:");
        System.out.println("1. Token completamente inválido");
        System.out.println("2. Token expirado simulado");
        System.out.println("3. Token con formato incorrecto");
        System.out.println("4. Introducir token manualmente");
        System.out.println("5. Volver al menú principal");

        String choice = reader.readLine("Seleccione una opción: ").trim();

        switch (choice) {
            case "1":
                testInvalidToken("token_completamente_invalido_12345", "");
                break;
            case "2":
                testInvalidToken("eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.expired.token", "");
                break;
            case "3":
                testInvalidToken("malformed-token-without-proper-format", "");
                break;
            case "4":
                String customToken = reader.readLine("Introduzca su token personalizado: ").trim();
                String endpoint = reader.readLine("Endpoint a probar (deje vacío para usar ''): ").trim();
                testInvalidToken(customToken, endpoint);
                break;
            case "5":
                return;
            default:
                System.out.println("Opción no válida.");
        }
    }

    private void simulateInvalidTokenWithScanner(Scanner scanner) {
        System.out.println("\n === SIMULACIÓN DE TOKEN INVÁLIDO ===");
        System.out.println("Esta función simula diferentes escenarios de tokens inválidos");
        System.out.println("para analizar las respuestas del servidor.\n");

        System.out.println("Opciones de simulación:");
        System.out.println("1. Token completamente inválido");
        System.out.println("2. Token expirado simulado");
        System.out.println("3. Token con formato incorrecto");
        System.out.println("4. Introducir token manualmente");
        System.out.println("5. Volver al menú principal");

        System.out.print("Seleccione una opción: ");
        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":
                testInvalidToken("token_completamente_invalido_12345", "");
                break;
            case "2":
                testInvalidToken("eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.expired.token", "");
                break;
            case "3":
                testInvalidToken("malformed-token-without-proper-format", "");
                break;
            case "4":
                System.out.print("Introduzca su token personalizado: ");
                String customToken = scanner.nextLine().trim();
                System.out.print("Endpoint a probar (deje vacío para usar ''): ");
                String endpoint = scanner.nextLine().trim();
                testInvalidToken(customToken, endpoint);
                break;
            case "5":
                return;
            default:
                System.out.println("Opción no válida.");
        }
    }

    private void testInvalidToken(String invalidToken, String endpoint) {
        if (endpoint.isEmpty()) {
            endpoint = "";
        }

        System.out.println("\n === INICIANDO PRUEBA DE TOKEN INVÁLIDO ===");
        System.out.println("Token a probar: " + (invalidToken.length() > 20 ?
                invalidToken.substring(0, 20) + "..." : invalidToken));
        System.out.println("Endpoint: " + (endpoint.isEmpty() ? "raíz" : endpoint));

        try {
            // Probar con el ApiClient
            HttpResponse response = apiClient.testInvalidToken(endpoint, invalidToken);

            // Si llegamos aquí, la petición fue exitosa (no debería pasar con token inválido)
            System.out.println("️ ADVERTENCIA: El servidor aceptó un token que debería ser inválido");
            apiClient.analyzeAuthResponse(response);

        } catch (UnauthorizedException e) {
            System.out.println(" Comportamiento esperado: " + e.getMessage());

            // Intentar obtener más información haciendo una petición directa
            try {
                HttpResponse response = httpClient.sendRequest(
                        currentUrl + "/" + endpoint,
                        "GET",
                        null,
                        AuthStrategyFactory.create("Bearer", invalidToken)
                );
                apiClient.analyzeAuthResponse(response);
            } catch (HttpClientException ex) {
                System.out.println("Error al obtener respuesta detallada: " + ex.getMessage());
            }

        } catch (ForbiddenException e) {
            System.out.println(" Token rechazado por permisos: " + e.getMessage());

        } catch (HttpClientException e) {
            System.out.println(" Error inesperado: " + e.getMessage());
        }

        // Demostrar la diferencia con un token válido si existe
        if (currentAuthStrategy != null) {
            System.out.println("\n === COMPARACIÓN CON TOKEN VÁLIDO ===");
            try {
                HttpResponse validResponse = httpClient.sendRequest(
                        currentUrl + "/" + endpoint,
                        "GET",
                        null,
                        currentAuthStrategy
                );
                System.out.println(" Respuesta con token válido:");
                System.out.println("Status: " + validResponse.getStatusCode() + " " + validResponse.getStatusMessage());

            } catch (HttpClientException e) {
                System.out.println(" Tu token configurado también falló: " + e.getMessage());
            }
        } else {
            System.out.println("\nℹ No hay token válido configurado para comparar.");
            System.out.println("Usa la opción 2 del menú para configurar autenticación.");
        }

        System.out.println("\n === LECCIONES APRENDIDAS ===");
        System.out.println("• Los tokens inválidos generalmente retornan HTTP 401 (Unauthorized)");
        System.out.println("• Algunos APIs pueden retornar 403 (Forbidden) si el token es válido pero sin permisos");
        System.out.println("• Es importante manejar estos errores en tu aplicación");
        System.out.println("• Siempre valida las credenciales antes de hacer peticiones importantes");
    }
}