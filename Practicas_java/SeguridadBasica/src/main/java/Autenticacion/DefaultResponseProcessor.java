package Autenticacion;

import Http.HttpResponse;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Scanner;
import Error.AuthErrorHandler;

import Autenticacion.ResponseProcessor;

public class DefaultResponseProcessor implements ResponseProcessor {
    private final AuthErrorHandler errorHandler;

    public DefaultResponseProcessor(AuthErrorHandler errorHandler) {
        this.errorHandler = errorHandler;
    }

    @Override
    public void process(HttpResponse response, String testName) {
        System.out.println("\n=== " + testName.toUpperCase() + " ===");
        System.out.println("Status: " + response.getStatusCode() + " " + response.getStatusMessage());

        printRelevantHeaders(response);

        if (response.isSuccessful()) {
            handleSuccessResponse(response);
        } else if (errorHandler.isAuthError(response.getStatusCode())) {
            errorHandler.handleAuthError(response.getStatusCode(), response.getBody());
        } else {
            System.out.println("⚠️ Error HTTP: " + response.getStatusCode());
            System.out.println("Respuesta: " + truncate(response.getBody(), 200));
        }
    }

    private void printRelevantHeaders(HttpResponse response) {
        System.out.println("Headers relevantes:");
        String[] relevantHeaders = {"Content-Type", "X-RateLimit-Remaining", "X-RateLimit-Reset"};

        for (String headerName : relevantHeaders) {
            String value = response.getHeader(headerName);
            if (value != null) {
                System.out.println("  " + headerName + ": " + value);
            }
        }
    }

    private void handleSuccessResponse(HttpResponse response) {
        System.out.println(" Petición exitosa");
        System.out.println("Respuesta (primeros 200 caracteres):");
        System.out.println(truncate(response.getBody(), 200));
    }

    private String truncate(String text, int maxLength) {
        if (text == null) return "";
        return text.length() > maxLength ? text.substring(0, maxLength) + "..." : text;
    }
}