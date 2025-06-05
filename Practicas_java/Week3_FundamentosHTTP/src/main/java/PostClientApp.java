import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.stream.Collectors;

public class PostClientApp {
    private final DataService dataService;

    public PostClientApp() {
        this.dataService = new DataService();
    }

    public void execute() {
        System.out.println("Iniciando proceso de obtención de datos...");
        try {
            CompletableFuture<List<Post>> postsFuture = CompletableFuture.supplyAsync(() -> {
                try {
                    return dataService.fetchPosts();
                } catch (IOException e) {
                    throw new CompletionException("Error al obtener posts: " + e.getMessage(), e);
                }
            });

            CompletableFuture<List<Usuario>> usersFuture = CompletableFuture.supplyAsync(() -> {
                try {
                    return dataService.fetchUsers();
                } catch (IOException e) {
                    throw new CompletionException("Error al obtener usuarios: " + e.getMessage(), e);
                }
            });

            List<Post> posts = postsFuture.get();
            List<Usuario> users = usersFuture.get();

            if (posts != null && users != null) {
                procesarDatos(posts, users);
            } else {
                System.out.println("No se pudieron obtener los datos necesarios de la API.");
            }

        } catch (Exception e) {
            System.err.println("Error en la ejecución: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void procesarDatos(List<Post> posts, List<Usuario> users) {
        System.out.println("\nProcesando datos obtenidos...");
        Map<Integer, Usuario> userMap = createUserMap(users);
        associateUsersWithPosts(posts, userMap);
        displayPostsWithUsers(posts);
    }

    private Map<Integer, Usuario> createUserMap(List<Usuario> users) {
        System.out.println("Creando mapa de usuarios...");
        return users.stream()
                .collect(Collectors.toMap(
                        Usuario::getId,
                        user -> user
                ));
    }

    private void associateUsersWithPosts(List<Post> posts, Map<Integer, Usuario> userMap) {
        System.out.println("Asociando usuarios con posts...");
        posts.forEach(post -> {
            Usuario author = userMap.get(post.getUserId());
            post.setAuthor(author);
        });
        System.out.println("Posts asociados: " + posts.size());
    }

    private void displayPostsWithUsers(List<Post> posts) {
        if (posts == null || posts.isEmpty()) {
            System.out.println("No se encontraron publicaciones.");
            return;
        }

        System.out.println("\n=============================================");
        System.out.println("PUBLICACIONES CON INFORMACIÓN DE AUTOR");
        System.out.println("=============================================");
        System.out.println("Total de publicaciones: " + posts.size());

        posts.stream()
                .limit(5)
                .forEach(post -> {
                    System.out.println("\n---------------------------------------------");
                    System.out.println(post);
                });

        if (posts.size() > 5) {
            System.out.println("\n... y " + (posts.size() - 5) + " publicaciones más.");
        }
        System.out.println("=============================================");
    }
}