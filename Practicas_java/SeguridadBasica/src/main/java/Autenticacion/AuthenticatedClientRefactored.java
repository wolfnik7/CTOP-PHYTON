package Autenticacion;


import Autenticacion.credentials.BearerToken;
import Config.AppConfig;
import Config.TokenService;
import Error.AuthErrorHandler;
import Error.DefaultAuthErrorHandler;

import Http.HttpClient;
import Http.HttpResponse;

import java.io.IOException;

import java.util.Scanner;

public class AuthenticatedHttpClientRefactored {
    private final AppConfig config;
    private final AuthErrorHandler errorHandler;
    private final ResponseProcessor responseProcessor;
    private final TokenService tokenService;
    private final Scanner scanner;

    public AuthenticatedHttpClientRefactored() {
        this.config = new AppConfig();
        this.errorHandler = new DefaultAuthErrorHandler();
        this.responseProcessor = new DefaultResponseProcessor(errorHandler);
        this.tokenService = new TokenService();
        this.scanner = new Scanner(System.in);
    }

    /**
     * Inicia el menú interactivo
     */
    public void startInteractiveMenu() {
        printWelcome();

        boolean continueRunning = true;
        while (continueRunning) {
            showMainMenu();
            int choice = getMenuChoice();
            continueRunning = processMenuChoice(choice);
        }

        System.out.println("\n👋 ¡Gracias por usar el Cliente HTTP Autenticado!");
        scanner.close();
    }

    private void printWelcome() {
        System.out.println("=" .repeat(70));
        System.out.println(" CLIENTE HTTP AUTENTICADO - MENÚ INTERACTIVO");
        System.out.println("=" .repeat(70));
        System.out.println("Versión: 2.0 Refactorizada");
        System.out.println("Arquitectura: Clean Code + SOLID Principles");
        System.out.println("Fecha: " + new java.util.Date());
        System.out.println("=" .repeat(70));
    }

    private void showMainMenu() {
        System.out.println("\n MENÚ PRINCIPAL");
        System.out.println("-".repeat(50));
        System.out.println("1.️  Pruebas con OkHttp");
        System.out.println("2.  Pruebas con Apache HttpClient");
        System.out.println("3.  Gestión de Tokens");
        System.out.println("4.  Configuración Actual");
        System.out.println("5. Ejecutar Todas las Pruebas");
        System.out.println("6.  Mejores Prácticas y Teoría");
        System.out.println("7. Pruebas de Errores");
        System.out.println("0.  Salir");
        System.out.println("-".repeat(50));
        System.out.print(" Selecciona una opción: ");
    }

    private int getMenuChoice() {
        try {
            int choice = scanner.nextInt();
            scanner.nextLine();
            return choice;
        } catch (java.util.InputMismatchException e) {
            scanner.nextLine();
            System.out.println(" Por favor, ingresa un número válido.");
            return -1;
        }
    }

    private boolean processMenuChoice(int choice) {
        switch (choice) {
            case 1:
                showOkHttpSubmenu();
                break;
            case 2:
                showApacheSubmenu();
                break;
            case 3:
                showTokenManagementSubmenu();
                break;
            case 4:
                showCurrentConfiguration();
                break;
            case 5:
                runAllTests();
                break;
            case 6:
                showBestPracticesMenu();
                break;
            case 7:
                showErrorTestsSubmenu();
                break;
            case 0:
                return false;
            default:
                System.out.println(" Opción no válida. Por favor, selecciona una opción del menú.");
        }

        if (choice != 0) {
            waitForUserInput();
        }
        return true;
    }

    private void showOkHttpSubmenu() {
        System.out.println("\n🔧 PRUEBAS CON OKHTTP");
        System.out.println("-".repeat(40));
        System.out.println("1. Bearer Token Authentication");
        System.out.println("2. API Key Authentication");
        System.out.println("3. Múltiples Headers");
        System.out.println("4. Todas las pruebas OkHttp");
        System.out.println("0. Volver al menú principal");
        System.out.print("👉 Selecciona: ");

        int choice = getMenuChoice();

        try (HttpClient client = HttpClientFactory.createOkHttpClient(config)) {
            AuthenticationTestService testService = new AuthenticationTestService(client, responseProcessor, config);

            switch (choice) {
                case 1:
                    testService.testBearerTokenAuth();
                    break;
                case 2:
                    testService.testApiKeyAuth();
                    break;
                case 3:
                    testService.testMultipleHeaders();
                    break;
                case 4:
                    System.out.println("\n Ejecutando todas las pruebas OkHttp...");
                    testService.testBearerTokenAuth();
                    testService.testApiKeyAuth();
                    testService.testMultipleHeaders();
                    break;
                case 0:
                    return;
                default:
                    System.out.println(" Opción no válida");
            }
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private void showApacheSubmenu() {
        System.out.println("\n PRUEBAS CON APACHE HTTPCLIENT");
        System.out.println("-".repeat(40));
        System.out.println("1. Bearer Token Authentication");
        System.out.println("2. Múltiples Headers de Autenticación");
        System.out.println("3. API Key con Headers Personalizados");
        System.out.println("4. Todas las pruebas Apache");
        System.out.println("0. Volver al menú principal");
        System.out.print("👉 Selecciona: ");

        int choice = getMenuChoice();

        try (HttpClient client = HttpClientFactory.createApacheClient()) {
            AuthenticationTestService testService = new AuthenticationTestService(client, responseProcessor, config);

            switch (choice) {
                case 1:
                    testService.testBearerTokenAuth();
                    break;
                case 2:
                    testService.testMultipleHeaders();
                    break;
                case 3:
                    testService.testApiKeyAuth();
                    break;
                case 4:
                    System.out.println("\n Ejecutando todas las pruebas Apache...");
                    testService.testBearerTokenAuth();
                    testService.testMultipleHeaders();
                    testService.testApiKeyAuth();
                    break;
                case 0:
                    return;
                default:
                    System.out.println(" Opción no válida");
            }
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private void showTokenManagementSubmenu() {
        System.out.println("\n GESTIÓN DE TOKENS");
        System.out.println("-".repeat(40));
        System.out.println("1. Demostrar Expiración de Token");
        System.out.println("2. Simular Renovación de Token");
        System.out.println("3. Validar Token Actual");
        System.out.println("4. Crear Token Personalizado");
        System.out.println("0. Volver al menú principal");
        System.out.print("👉 Selecciona: ");

        int choice = getMenuChoice();

        switch (choice) {
            case 1:
                tokenService.demonstrateTokenExpiration();
                break;
            case 2:
                simulateTokenRefresh();
                break;
            case 3:
                validateCurrentToken();
                break;
            case 4:
                createCustomToken();
                break;
            case 0:
                return;
            default:
                System.out.println(" Opción no válida");
        }
    }

    private void showErrorTestsSubmenu() {
        System.out.println("\n PRUEBAS DE ERRORES");
        System.out.println("-".repeat(40));
        System.out.println("1. Error 401 - No Autorizado");
        System.out.println("2. Error 403 - Prohibido");
        System.out.println("3. Error 429 - Rate Limit");
        System.out.println("4. Token Inválido");
        System.out.println("5. Todas las pruebas de error");
        System.out.println("0. Volver al menú principal");
        System.out.print("👉 Selecciona: ");

        int choice = getMenuChoice();

        try (HttpClient client = HttpClientFactory.createOkHttpClient(config)) {
            switch (choice) {
                case 1:
                    testSpecificError(client, 401);
                    break;
                case 2:
                    testSpecificError(client, 403);
                    break;
                case 3:
                    testSpecificError(client, 429);
                    break;
                case 4:
                    testInvalidToken(client);
                    break;
                case 5:
                    testAllErrors(client);
                    break;
                case 0:
                    return;
                default:
                    System.out.println("❌ Opción no válida");
            }
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private void showBestPracticesMenu() {
        System.out.println("\n📚 MEJORES PRÁCTICAS Y TEORÍA");
        System.out.println("-".repeat(50));
        System.out.println("1. Diferencias: API Key vs Bearer Token");
        System.out.println("2. Headers de Autenticación");
        System.out.println("3. Manejo de Errores de Autenticación");
        System.out.println("4. Expiración y Renovación de Tokens");
        System.out.println("5. Principios SOLID Implementados");
        System.out.println("6. Patrones de Diseño Utilizados");
        System.out.println("0. Volver al menú principal");
        System.out.print("👉 Selecciona: ");

        int choice = getMenuChoice();

        switch (choice) {
            case 1:
                explainApiKeyVsBearerToken();
                break;
            case 2:
                explainAuthHeaders();
                break;
            case 3:
                explainErrorHandling();
                break;
            case 4:
                explainTokenManagement();
                break;
            case 5:
                explainSOLIDPrinciples();
                break;
            case 6:
                explainDesignPatterns();
                break;
            case 0:
                return;
            default:
                System.out.println("❌ Opción no válida");
        }
    }

    private void showCurrentConfiguration() {
        System.out.println("\n⚙️ CONFIGURACIÓN ACTUAL");
        System.out.println("=".repeat(50));
        System.out.println("🌐 URLs configuradas:");
        System.out.println("  • CoinGecko: " + config.getCoinGeckoUrl());
        System.out.println("  • Weather API: " + config.getWeatherUrl());

        System.out.println("\n🔐 Autenticación:");
        System.out.println("  • Bearer Token: " + maskSensitiveData(config.getBearerToken()));
        System.out.println("  • API Key: " + maskSensitiveData(config.getApiKey()));

        System.out.println("\n⏱️ Timeouts:");
        System.out.println("  • Conexión: " + config.getConnectTimeout() + "ms");
        System.out.println("  • Lectura: " + config.getReadTimeout() + "ms");
    }

    private String maskSensitiveData(String data) {
        if (data == null || data.length() <= 6) return "***";
        return data.substring(0, 3) + "*".repeat(data.length() - 6) + data.substring(data.length() - 3);
    }

    // Métodos auxiliares para simulaciones y pruebas específicas

    private void simulateTokenRefresh() {
        System.out.println("\n🔄 SIMULANDO RENOVACIÓN DE TOKEN");
        System.out.println("-".repeat(40));
        System.out.println("1. Token actual expirado detectado");
        System.out.println("2. Solicitando nuevo token al servidor...");
        try {
            Thread.sleep(1000); // Simular delay de red
            System.out.println("3. Nuevo token recibido: " + maskSensitiveData("new-token-xyz123"));
            System.out.println("✅ Token renovado exitosamente");
        } catch (InterruptedException e) {
            System.err.println("Error en simulación: " + e.getMessage());
        }
    }

    private void validateCurrentToken() {
        System.out.println("\n✅ VALIDANDO TOKEN ACTUAL");
        System.out.println("-".repeat(40));
        String currentToken = config.getBearerToken();
        System.out.println("Token: " + maskSensitiveData(currentToken));
        System.out.println("Formato: " + (currentToken.startsWith("eyJ") ? "JWT válido" : "Token simple"));
        System.out.println("Longitud: " + currentToken.length() + " caracteres");
        System.out.println("Estado: Token configurado correctamente ✅");
    }

    private void createCustomToken() {
        System.out.println("\n🎨 CREAR TOKEN PERSONALIZADO");
        System.out.println("-".repeat(40));
        System.out.print("Ingresa tu token personalizado: ");

        String customToken = scanner.nextLine();
        if (!customToken.trim().isEmpty()) {
            System.out.println("Token personalizado creado: " + maskSensitiveData(customToken));
            System.out.println("💡 Para usarlo permanentemente, configúralo en application.properties");
        } else {
            System.out.println("❌ Token vacío, operación cancelada");
        }
    }

    private void testSpecificError(HttpClient client, int errorCode) {
        System.out.println("\n🧪 PROBANDO ERROR " + errorCode);
        try {
            BearerToken token = new BearerToken("invalid-token");
            HttpResponse response = client.get("https://httpstat.us/" + errorCode, token);
            responseProcessor.process(response, "Error " + errorCode + " Test");
        } catch (IOException e) {
            System.err.println("Error en prueba: " + e.getMessage());
        }
    }

    private void testInvalidToken(HttpClient client) {
        System.out.println("\n🧪 PROBANDO TOKEN INVÁLIDO");
        try {
            BearerToken invalidToken = new BearerToken("clearly-invalid-token-123");
            HttpResponse response = client.get("https://httpstat.us/401", invalidToken);
            responseProcessor.process(response, "Invalid Token Test");
        } catch (IOException e) {
            System.err.println("Error en prueba: " + e.getMessage());
        }
    }

    private void testAllErrors(HttpClient client) {
        System.out.println("\n🧪 EJECUTANDO TODAS LAS PRUEBAS DE ERROR");
        testSpecificError(client, 401);
        testSpecificError(client, 403);
        testSpecificError(client, 429);
        testInvalidToken(client);
    }

    // Métodos para explicaciones teóricas

    private void explainApiKeyVsBearerToken() {
        System.out.println("\n📖 API KEY vs BEARER TOKEN");
        System.out.println("=".repeat(50));
        System.out.println("🔑 API KEY:");
        System.out.println("  • Identificador estático de aplicación");
        System.out.println("  • No expira automáticamente");
        System.out.println("  • Se envía en headers personalizados");
        System.out.println("  • Ejemplo: X-API-Key: abc123");

        System.out.println("\n🎫 BEARER TOKEN:");
        System.out.println("  • Token temporal, a menudo JWT");
        System.out.println("  • Tiene fecha de expiración");
        System.out.println("  • Se envía en Authorization header");
        System.out.println("  • Ejemplo: Authorization: Bearer eyJhbG...");

        System.out.println("\n🔒 SEGURIDAD:");
        System.out.println("  • Bearer Token es más seguro");
        System.out.println("  • API Key es más simple pero menos flexible");
        System.out.println("  • Usar HTTPS siempre en producción");
    }

    private void explainAuthHeaders() {
        System.out.println("\n📖 HEADERS DE AUTENTICACIÓN");
        System.out.println("=".repeat(50));
        System.out.println("📍 UBICACIONES COMUNES:");
        System.out.println("  • Authorization: Bearer <token>");
        System.out.println("  • X-API-Key: <key>");
        System.out.println("  • X-Auth-Token: <token>");
        System.out.println("  • Como query param: ?api_key=<key> (menos seguro)");

        System.out.println("\n💡 MEJORES PRÁCTICAS:");
        System.out.println("  • Usar headers, no query params");
        System.out.println("  • Siempre con HTTPS");
        System.out.println("  • No loggear headers de autenticación");
        System.out.println("  • Verificar formato antes de enviar");
    }

    private void explainErrorHandling() {
        System.out.println("\n📖 MANEJO DE ERRORES DE AUTENTICACIÓN");
        System.out.println("=".repeat(50));
        System.out.println("🔍 CÓDIGOS DE ESTADO:");
        System.out.println("  • 401 Unauthorized: Token inválido/ausente");
        System.out.println("  • 403 Forbidden: Token válido, sin permisos");
        System.out.println("  • 429 Too Many Requests: Rate limit excedido");

        System.out.println("\n🛠️ ESTRATEGIAS:");
        System.out.println("  • Retry automático con backoff exponencial");
        System.out.println("  • Refresh token cuando sea posible");
        System.out.println("  • Logging detallado para debugging");
        System.out.println("  • Fallback a credenciales alternativas");
    }

    private void explainTokenManagement() {
        System.out.println("\n📖 GESTIÓN DE TOKENS");
        System.out.println("=".repeat(50));
        System.out.println("⏰ EXPIRACIÓN:");
        System.out.println("  • Verificar fecha de expiración antes de usar");
        System.out.println("  • Renovar proactivamente (5-10 min antes)");
        System.out.println("  • Cache de tokens para reutilización");

        System.out.println("\n🔄 RENOVACIÓN:");
        System.out.println("  • Usar refresh tokens cuando estén disponibles");
        System.out.println("  • Implement retry logic para renovación fallida");
        System.out.println("  • Thread-safe para aplicaciones concurrentes");

        System.out.println("\n🔐 ALMACENAMIENTO:");
        System.out.println("  • Variables de entorno en producción");
        System.out.println("  • Keystore para aplicaciones enterprise");
        System.out.println("  • Nunca hardcodear en código fuente");
    }

    private void explainSOLIDPrinciples() {
        System.out.println("\n📖 PRINCIPIOS SOLID IMPLEMENTADOS");
        System.out.println("=".repeat(50));
        System.out.println("🎯 Single Responsibility (SRP):");
        System.out.println("  • HttpClient: solo peticiones HTTP");
        System.out.println("  • ResponseProcessor: solo procesar respuestas");
        System.out.println("  • AuthErrorHandler: solo errores de auth");

        System.out.println("\n🔓 Open/Closed (OCP):");
        System.out.println("  • Nuevos tipos de auth extienden AuthCredential");
        System.out.println("  • Nuevos clientes implementan HttpClient");

        System.out.println("\n🔄 Dependency Inversion (DIP):");
        System.out.println("  • Servicios dependen de interfaces");
        System.out.println("  • Factory crea implementaciones concretas");

        System.out.println("\n📦 Interface Segregation (ISP):");
        System.out.println("  • Interfaces específicas y cohesivas");
        System.out.println("  • No forcing unused methods");
    }

    private void explainDesignPatterns() {
        System.out.println("\n📖 PATRONES DE DISEÑO UTILIZADOS");
        System.out.println("=".repeat(50));
        System.out.println("🏭 Factory Pattern:");
        System.out.println("  • HttpClientFactory crea clientes");
        System.out.println("  • Abstrae la creación de objetos complejos");

        System.out.println("\n📋 Strategy Pattern:");
        System.out.println("  • ResponseProcessor implementa diferentes estrategias");
        System.out.println("  • AuthErrorHandler maneja errores específicos");

        System.out.println("\n📊 Template Method:");
        System.out.println("  • AuthCredential define template para auth");
        System.out.println("  • Subclases implementan detalles específicos");

        System.out.println("\n🎯 Facade Pattern:");
        System.out.println("  • AuthenticationTestService simplifica testing");
        System.out.println("  • Oculta complejidad de configuración");
    }

    private void waitForUserInput() {
        System.out.println("\n⏸️  Presiona ENTER para continuar...");
        scanner.nextLine();
    }

    public void runAllTests() {
        printHeader();

        // Pruebas con OkHttp
        runOkHttpTests();

        // Pruebas con Apache HttpClient
        runApacheHttpTests();

        // Demostración de expiración de tokens
        tokenService.demonstrateTokenExpiration();

        printBestPractices();
    }

    private void runOkHttpTests() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("PRUEBAS CON OKHTTP");
        System.out.println("=".repeat(50));

        try (HttpClient client = HttpClientFactory.createOkHttpClient(config)) {
            AuthenticationTestService testService = new AuthenticationTestService(client, responseProcessor, config);

            testService.testBearerTokenAuth();
            testService.testApiKeyAuth();
            testService.testInvalidAuth();
            testService.testMultipleHeaders();

        } catch (IOException e) {
            System.err.println("Error cerrando cliente OkHttp: " + e.getMessage());
        }
    }

    private void runApacheHttpTests() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("PRUEBAS CON APACHE HTTPCLIENT");
        System.out.println("=".repeat(50));

        try (HttpClient client = HttpClientFactory.createApacheClient()) {
            AuthenticationTestService testService = new AuthenticationTestService(client, responseProcessor, config);

            testService.testBearerTokenAuth();
            testService.testMultipleHeaders();

        } catch (IOException e) {
            System.err.println("Error cerrando cliente Apache: " + e.getMessage());
        }
    }

    private void printHeader() {
        System.out.println("🔐 CLIENTE HTTP AUTENTICADO - VERSIÓN REFACTORIZADA");
        System.out.println("Arquitectura: Clean Code + SOLID Principles");
        System.out.println("Fecha: " + new java.util.Date());
    }

    private void printBestPractices() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("MEJORES PRÁCTICAS IMPLEMENTADAS");
        System.out.println("=".repeat(60));
        System.out.println("✅ Separación de responsabilidades (SRP)");
        System.out.println("✅ Principio abierto/cerrado (OCP)");
        System.out.println("✅ Inversión de dependencias (DIP)");
        System.out.println("✅ Configuración externa centralizada");
        System.out.println("✅ Manejo de recursos con try-with-resources");
        System.out.println("✅ Factory pattern para creación de objetos");
        System.out.println("✅ Strategy pattern para procesamiento de respuestas");
        System.out.println("✅ Modelos de datos inmutables");
        System.out.println("✅ Interfaces para abstracción");
        System.out.println("✅ Manejo robusto de errores");
    }