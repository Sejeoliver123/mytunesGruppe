package myTunes;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.io.File;

public class MyTunesController {

    // TOP CONTROLS
    @FXML private Button backwardButton;
    @FXML private Button playButton;
    @FXML private Button forwardButton;
    @FXML private Slider soundBar;
    @FXML private Label nowPlayingLabel;

    // SEARCH
    @FXML private TextField searchFilter;
    @FXML private Button searchButton;

    // LEFT — PLAYLIST TABLE
    @FXML private TableView<?> playlistTableView;
    @FXML private Button newPlaylistButton;
    @FXML private Button editPlaylistButton;
    @FXML private Button deletePlaylistButton;

    // CENTER — SONGS ON PLAYLIST
    @FXML private ListView<String> playlistSongsList;
    @FXML private Button upButton;
    @FXML private Button downButton;
    @FXML private Button deleteSongFromPlaylistButton;

    // RIGHT — SONG TABLE
    @FXML private TableView<?> songsTableView;
    @FXML private Button newSongButton;
    @FXML private Button editSongButton;
    @FXML private Button deleteSongButton;
    @FXML private Button closeSongButton;

    // MEDIA PLAYER
    private MediaPlayer mediaPlayer;

    // === PLAYLIST BUTTON ACTIONS ===
    @FXML
    private void onNewPlaylistClicked() { System.out.println("New playlist clicked!"); }

    @FXML
    private void onEditPlaylistClicked() { System.out.println("Edit playlist clicked!"); }

    @FXML
    private void onDeletePlaylistClicked() { System.out.println("Delete playlist clicked!"); }

    // === SONG BUTTON ACTIONS ===
    @FXML
    private void onNewSongClicked() { System.out.println("New song clicked!"); }

    @FXML
    private void onEditSongClicked() { System.out.println("Edit song clicked!"); }

    // === AUDIO PLAYER ===
    @FXML
    private void onPlaySongClicked() {
        try {
            String filepath = "C:/Users/You/Music/test.mp3";  // Change this
            Media media = new Media(new File(filepath).toURI().toString());
            mediaPlayer = new MediaPlayer(media);
            mediaPlayer.play();
            nowPlayingLabel.setText("Playing: test.mp3");
        } catch (Exception e) {
            System.out.println("Error playing song: " + e.getMessage());
        }
    }
}
