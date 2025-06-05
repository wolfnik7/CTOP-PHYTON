package ETL.service.extractor;


import ETL.model.Post;
import ETL.exception.ExtractionException;
import ETL.util.LoggingUtils;
import ETL.util.FileLogger;

import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class SecondaryApiExtractor {
    private final FileLogger fileLogger;
    private final Random random;

    public SecondaryApiExtractor() {
        this.fileLogger = FileLogger.getInstance();
        this.random = new Random();
    }

    public List<Post> extractFromSecondarySource() {
        LoggingUtils.logInfo("🌐 Iniciando extracción desde fuente secundaria simulada...");
        fileLogger.log("INFO", "Iniciando extracción desde fuente secundaria", "SECONDARY_API_EXTRACTION");

        try {
            // Simular delay de API
            Thread.sleep(1000);

            // Generar datos simulados
            List<Post> simulatedPosts = generateSimulatedPosts();

            String successMsg = "Extracción secundaria completada. Posts generados: " + simulatedPosts.size();
            LoggingUtils.logSuccess("✅ " + successMsg);
            fileLogger.log("SUCCESS", successMsg, "SECONDARY_API_EXTRACTION");

            return simulatedPosts;

        } catch (InterruptedException e) {
            String errorMsg = "Error en extracción secundaria: " + e.getMessage();
            LoggingUtils.logError("❌ " + errorMsg, e);
            fileLogger.log("ERROR", errorMsg, "SECONDARY_API_EXTRACTION", e);
            Thread.currentThread().interrupt();
            return new ArrayList<>();
        }
    }

    private List<Post> generateSimulatedPosts() {
        List<Post> posts = new ArrayList<>();
        String[] titles = {
                "Noticia Secundaria Importante",
                "Actualización del Sistema",
                "Nuevo Feature Disponible",
                "Mantenimiento Programado",
                "Mejoras de Rendimiento"
        };

        String[] bodies = {
                "Contenido de prueba desde fuente secundaria con información relevante.",
                "Datos simulados para testing de múltiples fuentes de extracción.",
                "Post generado automáticamente para demostrar integración multi-fuente.",
                "Ejemplo de contenido desde API secundaria simulada con datos de prueba.",
                "Información adicional desde segunda fuente de datos para completar el dataset principal."
        };

        for (int i = 0; i < 5; i++) {
            Post post = new Post(
                    200 + i, // userId diferente para distinguir
                    2000 + i, // id único
                    titles[i],
                    bodies[i]
            );
            posts.add(post);
        }

        return posts;
    }
}