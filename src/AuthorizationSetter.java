import se.michaelthelin.spotify.SpotifyApi;
import se.michaelthelin.spotify.SpotifyHttpManager;
import se.michaelthelin.spotify.enums.CountryCode;
import se.michaelthelin.spotify.model_objects.miscellaneous.CurrentlyPlaying;
import se.michaelthelin.spotify.requests.authorization.authorization_code.AuthorizationCodeRequest;
import se.michaelthelin.spotify.requests.authorization.authorization_code.AuthorizationCodeUriRequest;
import java.io.IOException;
import java.net.URI;
import se.michaelthelin.spotify.exceptions.SpotifyWebApiException;
import se.michaelthelin.spotify.model_objects.credentials.AuthorizationCodeCredentials;
import org.apache.hc.core5.http.ParseException;
import se.michaelthelin.spotify.requests.data.player.GetCurrentlyPlayingTrackRequest;
import se.michaelthelin.spotify.requests.data.player.PausePlaybackRequest;
import se.michaelthelin.spotify.requests.data.player.SkipToNextRequest;
import se.michaelthelin.spotify.requests.data.player.StartResumePlaybackRequest;

// gives the user authorization as demanded by Spotify's Web API
// code taken from Spotify Web API Java library
public class AuthorizationSetter {
    private static final String clientId = "9e3c2ed114c44ffb9af788863c7ae183";
    private static final String clientSecret = "49d4e0ccdf244ce1b8bf9175ca1a973b";
    private static final URI redirectUri = SpotifyHttpManager.makeUri("http://127.0.0.1:8888/callback");
    public static String code = "";
    private static final SpotifyApi spotifyApi = new SpotifyApi.Builder()
            .setClientId(clientId)
            .setClientSecret(clientSecret)
            .setRedirectUri(redirectUri)
            .build();
    private static final AuthorizationCodeUriRequest authorizationCodeUriRequest = spotifyApi.authorizationCodeUri()
            .scope("user-read-playback-state, user-modify-playback-state, user-read-currently-playing")
            .build();
    /*
    private static final AuthorizationCodeRequest authorizationCodeRequest = spotifyApi.authorizationCode(code)
            .build();
     */
    public static void authorizationCodeUri_Sync() {
        final URI uri = authorizationCodeUriRequest.execute();
        System.out.println("URI: " + uri.toString());
    }
    //getting the code
    public static void authorizationCode_Sync() {
        try {
            AuthorizationCodeRequest authorizationCodeRequest = spotifyApi.authorizationCode(code)
                .build();
            final AuthorizationCodeCredentials authorizationCodeCredentials = authorizationCodeRequest.execute();

            // Set access and refresh token for further "spotifyApi" object usage
            spotifyApi.setAccessToken(authorizationCodeCredentials.getAccessToken());
            spotifyApi.setRefreshToken(authorizationCodeCredentials.getRefreshToken());

            System.out.println("Expires in: " + authorizationCodeCredentials.getExpiresIn());
        } catch (IOException | SpotifyWebApiException | ParseException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    //throwing errors so PopupBuilder can catch them and update labels accordingly
    public static void pausePlayback() throws Exception {
        PausePlaybackRequest pausePlaybackRequest = spotifyApi.pausePlayback()
            .build();
        try {
            final String string = pausePlaybackRequest.execute();
        } catch (IOException | SpotifyWebApiException | ParseException e) {
            //System.out.println("Error: " + e.getMessage());
            throw new Exception();
        }
    }
    public static void startPlayback() throws Exception {
        StartResumePlaybackRequest startUsersPlaybackRequest = spotifyApi
            .startResumePlayback()
            .build();
        try {
            final String string = startUsersPlaybackRequest.execute();
        } catch (IOException | SpotifyWebApiException | ParseException e) {
            System.out.println("Error: " + e.getMessage());
            throw new Exception();
        }
    }
    public static String getCurrentSong() throws Exception {
        GetCurrentlyPlayingTrackRequest getCurrentlyPlayingTrackRequest = spotifyApi
            .getCurrentlyPlayingTrack()
            .market(CountryCode.US)
            .build();
        try {
            final CurrentlyPlaying currentlyPlaying = getCurrentlyPlayingTrackRequest.execute();
            return (currentlyPlaying.getItem().getName());
        } catch (IOException | SpotifyWebApiException | ParseException e) {
            throw new Exception();
        }
    }
    public static void skipSong() throws Exception {
        SkipToNextRequest skipToNextRequest = spotifyApi
            .skipToNext()
            .build();
        try {
            final String string = skipToNextRequest.execute();
        } catch (IOException | SpotifyWebApiException | ParseException e) {
            System.out.println("Error: " + e.getMessage());
            throw new Exception();
        }
    }

}
