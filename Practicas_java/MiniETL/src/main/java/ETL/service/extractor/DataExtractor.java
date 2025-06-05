package ETL.service.extractor;

import ETL.model.Post;
import ETL.exception.ExtractionException;
import ETL.util.LoggingUtils;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;

public class DataExtractor {
    private static final String API_URL = "https://jsonplaceholder.typicode.com/posts";

    private final ApiClient apiClient;
    private final ObjectMapper objectMapper;

    public DataExtractor() {
        this.apiClient = new ApiClient();
        this.objectMapper = new ObjectMapper();
    }


    public List<Post> extractData() throws ExtractionException {
        LoggingUtils.logInfo("Iniciando extracción de datos desde: " + API_URL);

        try {
            String jsonResponse = apiClient.get(API_URL);
            List<Post> posts = objectMapper.readValue(
                    jsonResponse,
                    new TypeReference<List<Post>>() {}
            );


            List<Post> validPosts = posts.stream()
                    .filter(Post::isValid)
                    .toList();

            if (validPosts.size() != posts.size()) {
                LoggingUtils.logWarning(
                        "⚠️ Se filtraron " + (posts.size() - validPosts.size()) + " posts inválidos"
                );
            }

            LoggingUtils.logSuccess( "Extracción completada. Posts válidos: " + validPosts.size());
            return validPosts;

        } catch (Exception e) {
            LoggingUtils.logError(" Error durante la extracción", e);
            throw new ExtractionException("Error al extraer datos de la API", e);
        }
    }

    public void close() {
        if (apiClient != null) {
            apiClient.close();
        }
    }
}