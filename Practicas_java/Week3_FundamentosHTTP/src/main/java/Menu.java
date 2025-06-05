import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Menu {
    private final DataService dataService;
    private final Scanner scanner;

    public Menu() {
        this.dataService = new DataService();
        this.scanner = new Scanner(System.in);
    }

    public void mostrarMenu() {
        int opcion;
        do {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Petición HTTP básica");
            System.out.println("2. Petición HTTP con parámetros y headers");
            System.out.println("3. Ejercicio extra - Obtener posts filtrados");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (opcion) {
                    case 1:
                        realizarPeticionBasica();
                        break;
                    case 2:
                        realizarPeticionConParametros();
                        break;
                    case 3:
                        realizarEjercicioExtra();
                        break;
                    case 0:
                        System.out.println("¡Hasta luego!");
                        break;
                    default:
                        System.out.println("Opción no válida");
                }
            } catch (IOException e) {
                System.err.println("Error: " + e.getMessage());
            }
        } while (opcion != 0);
    }

    private void realizarPeticionBasica() throws IOException {
        System.out.println("\n=== Petición HTTP Básica ===");
        List<Post> posts = dataService.fetchPosts();
        mostrarPosts(posts);
    }

    private void realizarPeticionConParametros() throws IOException {
        System.out.println("\n=== Petición HTTP con Parámetros y Headers ===");


        Map<String, String> params = new HashMap<>();
        System.out.print("Ingrese userId para filtrar (Enter para omitir): ");
        String userId = scanner.nextLine();
        if (!userId.isEmpty()) {
            params.put("userId", userId);
        }


        Map<String, String> headers = new HashMap<>();
        headers.put("Accept", "application/json");
        headers.put("X-Custom-Header", "Menu-Test");

        List<Post> posts = dataService.fetchPostsWithParams(params, headers);
        mostrarPosts(posts);
    }
    private void realizarEjercicioExtra() throws IOException {
        System.out.println("\n=== Ejercicio Extra - Deserialización JSON ===");


        Map<String, String> params = new HashMap<>();
        System.out.print("Ingrese userId para filtrar (Enter para todos): ");
        String userId = scanner.nextLine();
        if (!userId.isEmpty()) {
            params.put("userId", userId);
        }


        Map<String, String> headers = new HashMap<>();
        headers.put("Accept", "application/json");
        headers.put("Content-Type", "application/json");
        headers.put("X-Process-Type", "JSON-Deserialization");


        List<Post> posts = dataService.fetchPostsWithParams(params, headers);


        System.out.println("\n=== RESULTADOS DE LA DESERIALIZACIÓN ===");
        System.out.println("Total de posts procesados: " + posts.size());

        posts.forEach(post -> {
            System.out.println("\n-----------------------------");
            System.out.println("ID: " + post.getId());
            System.out.println("Usuario ID: " + post.getUserId());
            System.out.println("Título: " + post.getTitle());
            System.out.println("Contenido: ");
            System.out.println(post.getBody());

            if (post.getAuthor() != null) {
                System.out.println("\nInformación del autor:");
                System.out.println("Nombre: " + post.getAuthor().getName());
                System.out.println("Email: " + post.getAuthor().getEmail());
            }
            System.out.println("-----------------------------");
        });


        long uniqueUsers = posts.stream()
                .map(Post::getUserId)
                .distinct()
                .count();

        System.out.println("\nEstadísticas:");
        System.out.println("- Número total de posts: " + posts.size());
        System.out.println("- Usuarios únicos: " + uniqueUsers);
        System.out.println("- Promedio de caracteres en títulos: " +
                posts.stream()
                        .mapToInt(p -> p.getTitle().length())
                        .average()
                        .orElse(0));
    }

    private void mostrarPosts(List<Post> posts) {
        System.out.println("\nPosts encontrados: " + posts.size());
        posts.forEach(post -> {
            System.out.println("ID: " + post.getId() + " - " + post.getTitle());
        });
    }

    private void mostrarPostsDetallados(List<Post> posts) {
        posts.forEach(post -> {
            System.out.println("\n=== Post #" + post.getId() + " ===");
            System.out.println("Usuario: " + post.getUserId());
            System.out.println("Título: " + post.getTitle());
            System.out.println("Contenido: " + post.getBody());
            System.out.println("------------------------");
        });
    }
}