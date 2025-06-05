package ETL.service.extractor;

import ETL.model.Post;
import ETL.exception.ExtractionException;
import ETL.util.LoggingUtils;
import ETL.util.FileLogger;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;

public class LocalFileExtractor {
    private static final String LOCAL_FILE_PATH = "src/main/resources/data/local_posts.json";
    private final ObjectMapper objectMapper;
    private final FileLogger fileLogger;

    public LocalFileExtractor() {
        this.objectMapper = new ObjectMapper();
        this.fileLogger = FileLogger.getInstance();
    }

    public List<Post> extractFromFile() throws ExtractionException {
        LoggingUtils.logInfo("🗂 Iniciando extracción desde archivo local: " + LOCAL_FILE_PATH);
        fileLogger.log("INFO", "Iniciando extracción desde archivo local", "LOCAL_EXTRACTION");

        try {
            File file = new File(LOCAL_FILE_PATH);
            if (!file.exists()) {
                createSampleFile();
            }

            List<Post> posts = objectMapper.readValue(file, new TypeReference<List<Post>>() {});


            List<Post> validPosts = posts.stream()
                    .filter(Post::isValid)
                    .toList();

            if (validPosts.size() != posts.size()) {
                String warning = "Se filtraron " + (posts.size() - validPosts.size()) + " posts inválidos del archivo local";
                LoggingUtils.logWarning("⚠ " + warning);
                fileLogger.log("WARNING", warning, "LOCAL_EXTRACTION");
            }

            String successMsg = "Extracción local completada. Posts válidos: " + validPosts.size();
            LoggingUtils.logSuccess(" " + successMsg);
            fileLogger.log("SUCCESS", successMsg, "LOCAL_EXTRACTION");

            return validPosts;

        } catch (IOException e) {
            String errorMsg = "Error al leer archivo local: " + e.getMessage();
            LoggingUtils.logError(" " + errorMsg, e);
            fileLogger.log("ERROR", errorMsg, "LOCAL_EXTRACTION", e);
            throw new ExtractionException(errorMsg, e);
        }
    }

    private void createSampleFile() throws IOException {
        LoggingUtils.logInfo(" Creando archivo de datos de ejemplo...");

        // Crear directorio si no existe
        File dir = new File("src/main/resources/data");
        if (!dir.exists()) {
            dir.mkdirs();
        }

        // Datos de ejemplo
        List<Post> samplePosts = List.of(
                new Post(101, 1001, "Post Local Premium 1", "Este es un post de ejemplo desde fuente local para usuario premium."),
                new Post(102, 1002, "Post Local Premium 2", "Otro post local con contenido de prueba para categoría premium."),
                new Post(103, 1005, "Post Local Standard", "Post de ejemplo para categoría standard desde archivo local."),
                new Post(104, 1008, "Post Local Basic", "Post básico desde fuente local de datos."),
                new Post(105, 1001, "Post Local Largo Premium", "Este es un post muy largo desde archivo local que debería ser categorizado como post largo debido a su extensión de contenido que supera el límite establecido para posts normales.")
        );

        objectMapper.writerWithDefaultPrettyPrinter()
                .writeValue(new File(LOCAL_FILE_PATH), samplePosts);

        LoggingUtils.logSuccess(" Archivo de ejemplo creado en: " + LOCAL_FILE_PATH);
    }
}