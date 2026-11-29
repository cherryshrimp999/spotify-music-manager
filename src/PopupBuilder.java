import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class PopupBuilder {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JButton pauseButton = new JButton("Pause");
            JButton playButton = new JButton("Play");
            //Unsure how to add function that updates when the song changes;
            //Spotify API has a function to get currently playing track,
            // so this is an easier workaround
            JButton getSong = new JButton("Get Currently Playing Song");
            JLabel currentSong = new JLabel("Currently Playing: None");
            JLabel statusLabel = new JLabel("waiting...");
            JPanel panel = new JPanel();
            pauseButton.addActionListener(e -> {
                //todo
            });
            panel.add(pauseButton);
            panel.add(playButton);
            panel.add(getSong);
            panel.add(currentSong);
            panel.add(statusLabel);
            JFrame frame = new JFrame("Spotify Music Manager");
            frame.add(panel);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 200);
            frame.setVisible(true);
        });

    }
}
