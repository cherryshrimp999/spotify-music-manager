import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class PopupBuilder {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            //AuthorizationSetter a = new AuthorizationSetter();
            AuthorizationSetter.authorizationCodeUri_Sync();
            JButton pauseButton = new JButton("Pause");
            JButton playButton = new JButton("Play");
            JButton skipButton = new JButton("Skip");
            //Unsure how to add function that updates when the song changes;
            //Spotify API has a function to get currently playing track,
            // so this is an easier workaround
            JButton getSongButton = new JButton("Get Currently Playing Song");
            JLabel currentSong = new JLabel("Currently Playing: None");
            JLabel statusLabel = new JLabel("(waiting...)");
            //unsure how to parse the code from web url, so the user has to input it manually
            JTextField inputField = new JTextField("Input code: ");
            JButton submitInput = new JButton("Submit code");
            JPanel panel = new JPanel();
            pauseButton.addActionListener(e -> {
                try {
                    AuthorizationSetter.pausePlayback();
                    statusLabel.setText("Paused");
                } catch (Exception ex) {
                    statusLabel.setText("Error");
                }
            });
            playButton.addActionListener(e -> {
                try {
                    AuthorizationSetter.startPlayback();
                    statusLabel.setText("Resumed");
                } catch (Exception ex) {
                    statusLabel.setText("Error");
                }
            });
            getSongButton.addActionListener(e -> {
                String songName = "";
                try {
                    songName = AuthorizationSetter.getCurrentSong();
                    currentSong.setText(songName);
                } catch (Exception ex) {
                    statusLabel.setText("Error");
                }
            });
            skipButton.addActionListener(e -> {
                try {
                    AuthorizationSetter.skipSong();
                    statusLabel.setText("Skipped");
                } catch (Exception ex) {
                    statusLabel.setText("Error");
                }
            });
            submitInput.addActionListener(e -> {
                AuthorizationSetter.code = inputField.getText();
                AuthorizationSetter.authorizationCode_Sync();
            });
            panel.add(pauseButton);
            panel.add(playButton);
            panel.add(skipButton);
            panel.add(getSongButton);
            panel.add(currentSong);
            panel.add(statusLabel);
            panel.add(inputField);
            panel.add(submitInput);
            JFrame frame = new JFrame("Spotify Music Manager");
            frame.add(panel);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 200);
            frame.setVisible(true);
        });

    }
}
