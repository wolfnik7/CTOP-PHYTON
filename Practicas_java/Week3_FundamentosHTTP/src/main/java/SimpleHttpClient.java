import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.Map;

public class SimpleHttpClient {
    public static void main(String[] args) {

        String apiUrl = "https://jsonplaceholder.typicode.com/posts\n";

        try {

            URL url = new URL(apiUrl);


            HttpURLConnection connection = (HttpURLConnection) url.openConnection();


            connection.setRequestMethod("GET");


            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);


            int statusCode = connection.getResponseCode();
            System.out.println("---------------------------------------------");
            System.out.println("Código de estado HTTP: " + statusCode + " " + connection.getResponseMessage());
            System.out.println("----------------------------------------------- \n");


            System.out.println("HEADERS DE LA RESPUESTA:");
            System.out.println("--------------------------------");
            Map<String, List<String>> headers = connection.getHeaderFields();
            for (Map.Entry<String, List<String>> entry : headers.entrySet()) {
                if (entry.getKey() != null) {
                    System.out.println(entry.getKey() + ": " + String.join(", ", entry.getValue()));
                }
            }
            System.out.println("-------------------------------------------\n");


            if (statusCode == HttpURLConnection.HTTP_OK) {
                System.out.println("CUERPO DE LA RESPUESTA (JSON):");

                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(connection.getInputStream()));


                StringBuilder response = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
                reader.close();


                System.out.println(response.toString());
                System.out.println("-------------------------");
            } else {
                System.out.println("No se pudo obtener el cuerpo de la respuesta. Código de estado: " + statusCode);
            }


            connection.disconnect();

        } catch (MalformedURLException e) {
            System.out.println("URL mal formada: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error de conexión: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
            e.printStackTrace();
        }
    }
}