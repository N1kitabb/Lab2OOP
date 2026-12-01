import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class WikiLinkMaker {
    private final  HttpClient client = HttpClient.newHttpClient();
    private final Gson gson = new Gson();
    public List<Link> search(String query) throws Exception{
        String encodedQuery = URLEncoder.encode(query, StandardCharsets.UTF_8);
        String url = "https://ru.wikipedia.org/w/api.php?action=query&list=search&utf8=&format=json&srsearch="+encodedQuery;
        HttpRequest request= HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("User-Agent","JavaLabApp")
                .GET()
                .build();
    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
    JsonObject jsonObject = gson.fromJson(response.body(), JsonObject.class);
    List<Link> links = new ArrayList<>();

    if (jsonObject.has("query") && jsonObject.getAsJsonObject("query").has("search")){
        Link[] results = gson.fromJson(jsonObject.getAsJsonObject("query").getAsJsonArray("search"), Link[].class);
        for (Link l: results) {
            links.add(l);
        }
    }
    return links;
    }
}