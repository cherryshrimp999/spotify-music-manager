import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse;

public class SpotifyManager {
    private String accessToken;
    private String tokenType;
    private String clientID;
    private String clientSecret;

    public SpotifyManager() {
        accessToken = null;
        tokenType = null;
        clientID = "9e3c2ed114c44ffb9af788863c7ae183";
        clientSecret = "49d4e0ccdf244ce1b8bf9175ca1a973b";
    }
    //aligns with the data Spotify API sends over
    private class Client {
        String access_token;
        String token_type;
        int expires_in;
    }
    public void getToken() {
        try {
            //making the grant type string with the client id and client secret to make code more readable
            String grantType = "grant_type=client_credentials&client_id=" + clientID + "&client_secret=" + clientSecret;

            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://accounts.spotify.com/api/token"))
                    .POST(BodyPublishers.ofString(grantType))
                    .setHeader("Content-Type", "application/x-www-form-urlencoded")
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            Gson gson = new Gson();
            Client accessResponse = gson.fromJson(response.body(), Client.class);
            accessToken = accessResponse.access_token;
            tokenType = accessResponse.token_type;
            System.out.println("accessToken: " + accessToken);
            System.out.println("tokenType: " + tokenType);
        } catch (Exception e) {
            System.out.println("error");
        }

    }
    public boolean isPlaying() {
        //todo
        return false;
    }
}