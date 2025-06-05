package utils;

import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ApiConsumer {
    private static final ObjectMapper mapper = new ObjectMapper();

    public static String fetchDataFromAPI(String apiUrl, String method) throws Exception {
        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(apiUrl);
            return EntityUtils.toString(client.execute(request).getEntity());
        }
    }

    public static <T> T parseJson(String json, Class<T> clazz) throws Exception {
        return mapper.readValue(json, clazz);
    }
}
