package com.example.mytunes.GUI.Controller.Controller;

import com.example.mytunes.BE.Song;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

@FXML
public class MainViewController {
    private void handleAddSong() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/views/AddSongView.fxml"));

            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setTitle("Add Song");
            stage.setScene(new Scene(root));

            SongEditorController controller = loader.getController();
            controller.setStage(stage);

            stage.showAndWait();
            loadSongs();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void handleNewPlaylist() {
        try {
            FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/views/PlaylistEditorView.fxml"));

            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setTitle("New Playlist");
            stage.setScene(new Scene(root));

            PlaylistEditorController controller = loader.getController();
            controller.setStage(stage);

            stage.showAndWait();
            loadPlaylists();

        } catch (Exception e) {
        e.printStackTrace();
    }
}
}
