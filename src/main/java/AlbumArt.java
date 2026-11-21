import com.google.gson.JsonObject;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class AlbumArt {

    public String getAlbumArt(String artist, String album) {
        try {
            String artistEncode = URLEncoder.encode(artist, "UTF-8");
            String albumEncode = URLEncoder.encode(album, "UTF-8");

            String mbData = String.format(
                "https://musicbrainz.org/ws/2/release-group/?query=artist:%1$s+AND+releasegroup:%2$s&fmt=json",
                artistEncode,
                albumEncode
            );
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create(mbData))
                .timeout(Duration.ofMinutes(1))
                .header(
                    "User-Agent",
                    "YTMDiscord/0.01 (chris@interliminal.dev)"
                )
                .GET()
                .build();

            HttpResponse<String> res = client.send(
                req,
                HttpResponse.BodyHandlers.ofString()
            );
            String json = res.body();
            return json;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
