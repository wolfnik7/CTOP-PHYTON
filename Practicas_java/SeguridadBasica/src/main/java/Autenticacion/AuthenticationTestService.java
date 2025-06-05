package Autenticacion;

import Config.ApiKey;
import Autenticacion.credentials.BearerToken;
import HttpClient;
import Http.HttpResponse;
import Config.AppConfig;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class AuthenticationTestService {
    private final HttpClient httpClient;
    private final ResponseProcessor responseProcessor;
    private final AppConfig config;

    public AuthenticationTestService(HttpClient httpClient, ResponseProcessor responseProcessor, AppConfig config) {
        this.httpClient = httpClient;
        this.responseProcessor = responseProcessor;
        this.config = config;
    }

    public void testBearerTokenAuth() {
        System.out.println(" Probando autenticación con Bearer Token...");

        try {
            BearerToken token = new BearerToken(config.getBearerToken());
            HttpResponse response = httpClient.get(config.getCoinGeckoUrl(), token);
            responseProcessor.process(response, "Bearer Token Authentication");
        } catch (IOException e) {
            System.err.println("Error en test Bearer Token: " + e.getMessage());
        }
    }

    public void testApiKeyAuth() {
        System.out.println("🔑 Probando autenticación con API Key...");

        try {
            ApiKey apiKey = new ApiKey(config.getApiKey());
            HttpResponse response = httpClient.get(config.getWeatherUrl(), apiKey);
            responseProcessor.process(response, "API Key Authentication");
        } catch (IOException e) {
            System.err.println("Error en test API Key: " + e.getMessage());
        }
    }

    public void testInvalidAuth() {
        System.out.println(" Probando autenticación inválida...");

        try {
            BearerToken invalidToken = new BearerToken("token-invalido");
            HttpResponse response = httpClient.get("https://httpstat.us/401", invalidToken);
            responseProcessor.process(response, "Invalid Authentication");
        } catch (IOException e) {
            System.err.println("Error en test autenticación inválida: " + e.getMessage());
        }
    }

    public void testMultipleHeaders() {
        System.out.println(" Probando múltiples headers de autenticación...");

        try {
            BearerToken token = new BearerToken(config.getBearerToken());
            Map<String, String> extraHeaders = new HashMap<>();
            extraHeaders.put("X-Client-ID", "client-123");
            extraHeaders.put("X-Timestamp", String.valueOf(System.currentTimeMillis()));

            HttpResponse response = httpClient.get(config.getCoinGeckoUrl(), token, extraHeaders);
            responseProcessor.process(response, "Multiple Auth Headers");
        } catch (IOException e) {
            System.err.println("Error en test múltiples headers: " + e.getMessage());
        }
    }
}