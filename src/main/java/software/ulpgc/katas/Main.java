package software.ulpgc.katas;

import software.ulpgc.katas.adapters.JsonSongDeserializer;
import software.ulpgc.katas.model.Song;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class Main {
    public static void main(String[] args) throws URISyntaxException, IOException, InterruptedException {
        try (HttpClient client = HttpClient.newHttpClient()) {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI("https://api.deezer.com/album/448581475/tracks"))
                    .GET()
                    .build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            String json = response.body();

            List<Song> songs = new JsonSongDeserializer().deserialize(json);
            for (Song song : songs) {
                System.out.println(song);
            }
        }
    }
}
