import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class DataService {
    private static final String POSTS_API_URL = "https://jsonplaceholder.typicode.com/posts";
    private static final String USERS_API_URL = "https://jsonplaceholder.typicode.com/users";

    private final HttpClient httpClient;
    private final Gson gson;

    public DataService() {
        this.httpClient = new HttpClient();
        this.gson = new GsonBuilder().create();
    }

    public List<Post> fetchPosts() throws IOException {
        String json = httpClient.fetchData(POSTS_API_URL, "POSTS");
        return parseJsonToPosts(json);
    }

    public List<Post> fetchPostsWithParams(Map<String, String> queryParams,
                                         Map<String, String> headers) throws IOException {
        String json = httpClient.fetchData(POSTS_API_URL, "posts", queryParams, headers);
        return parseJsonToPosts(json);
    }

    public List<Usuario> fetchUsers() throws IOException {
        String json = httpClient.fetchData(USERS_API_URL, "USERS");
        return parseJsonToUsers(json);
    }

    private List<Post> parseJsonToPosts(String json) {
        Type postListType = new TypeToken<ArrayList<Post>>(){}.getType();
        return gson.fromJson(json, postListType);
    }

    private List<Usuario> parseJsonToUsers(String json) {
        Type userListType = new TypeToken<ArrayList<Usuario>>(){}.getType();
        return gson.fromJson(json, userListType);
    }
}