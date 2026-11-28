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
    //gets token from spotify's api
    public void getToken() {
        try {
            //making the grant type string with the client id and client secret
            String grantType = "grant_type=client_credentials&client_id=" + clientID + "&client_secret=" + clientSecret;

            //requesting the token from spotify
            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://accounts.spotify.com/api/token"))
                    .POST(BodyPublishers.ofString(grantType))
                    .setHeader("Content-Type", "application/x-www-form-urlencoded")
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        } catch (Exception e) {
            System.out.println("error");
        }

    }
}