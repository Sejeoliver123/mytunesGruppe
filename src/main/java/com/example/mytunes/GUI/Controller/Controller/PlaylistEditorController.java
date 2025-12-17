package mytunes.gui.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import mytunes.be.Playlist;
import mytunes.bll.PlaylistManager;

public class PlaylistEditorController {

    @FXML private TextField txtName;

    private PlaylistManager playlistManager;
    private Stage stage;

    public PlaylistEditorController() {
        playlistManager = new PlaylistManager();
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    @FXML
    private void handleSave() {
        Playlist playlist = new Playlist(txtName.getText());
        playlistManager.createPlaylist(playlist);
        stage.close();
    }

    @FXML
    private void handleCancel() {
        stage.close();
    }
}