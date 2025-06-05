package ETL.service.extractor;

import ETL.model.Post;
import ETL.exception.ExtractionException;
import ETL.util.LoggingUtils;
import ETL.util.FileLogger;

import java.util.List;
import java.util.ArrayList;
import java.util.stream.Stream;

public class MultiSourceExtractor {
    private final DataExtractor primaryExtractor;
    private final LocalFileExtractor localExtractor;
    private final SecondaryApiExtractor secondaryExtractor;
    private final FileLogger fileLogger;

    public MultiSourceExtractor() {
        this.primaryExtractor = new DataExtractor();
        this.localExtractor = new LocalFileExtractor();
        this.secondaryExtractor = new SecondaryApiExtractor();
        this.fileLogger = FileLogger.getInstance();
    }

    public List<Post> extractFromAllSources() throws ExtractionException {
        LoggingUtils.logInfo(" Iniciando extracción multi-fuente...");
        fileLogger.log("INFO", "Iniciando proceso de extracción multi-fuente", "MULTI_SOURCE_EXTRACTION");

        List<Post> allPosts = new ArrayList<>();
        int primaryCount = 0, localCount = 0, secondaryCount = 0;

        try {
            // 1. Extracción desde API principal
            LoggingUtils.logInfo("\n FUENTE 1: JSONPlaceholder API");
            List<Post> primaryPosts = primaryExtractor.extractData();
            primaryCount = primaryPosts.size();
            allPosts.addAll(primaryPosts);

            // 2. Extracción desde archivo local
            LoggingUtils.logInfo("\n🗂 FUENTE 2: Archivo Local");
            List<Post> localPosts = localExtractor.extractFromFile();
            localCount = localPosts.size();
            allPosts.addAll(localPosts);

            // 3. Extracción desde fuente secundaria simulada
            LoggingUtils.logInfo("\n FUENTE 3: API Secundaria Simulada");
            List<Post> secondaryPosts = secondaryExtractor.extractFromSecondarySource();
            secondaryCount = secondaryPosts.size();
            allPosts.addAll(secondaryPosts);

            // Resumen de extracción
            LoggingUtils.logSuccess("\n EXTRACCIÓN MULTI-FUENTE COMPLETADA");
            System.out.println("   • API Principal: " + primaryCount + " posts");
            System.out.println("   • Archivo Local: " + localCount + " posts");
            System.out.println("   • API Secundaria: " + secondaryCount + " posts");
            System.out.println("   • TOTAL COMBINADO: " + allPosts.size() + " posts");

            String summaryMsg = String.format("Extracción multi-fuente completada: API=%d, Local=%d, Secundaria=%d, Total=%d",
                    primaryCount, localCount, secondaryCount, allPosts.size());
            fileLogger.log("SUCCESS", summaryMsg, "MULTI_SOURCE_EXTRACTION");

            return allPosts;

        } catch (Exception e) {
            String errorMsg = "Error en extracción multi-fuente: " + e.getMessage();
            LoggingUtils.logError(" " + errorMsg, e);
            fileLogger.log("ERROR", errorMsg, "MULTI_SOURCE_EXTRACTION", e);
            throw new ExtractionException(errorMsg, e);
        }
    }

    public void close() {
        if (primaryExtractor != null) {
            primaryExtractor.close();
        }
    }
}