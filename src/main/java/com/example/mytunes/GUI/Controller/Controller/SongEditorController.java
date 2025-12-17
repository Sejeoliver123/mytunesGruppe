package com.example.mytunes.GUI.Controller.Controller;

import com.example.mytunes.BE.Song;
import com.example.mytunes.BLL.SongManager;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import mytunes.be.Song;
import mytunes.bll.SongManager;
import java.io.File;

public class SongEditorController {
    @FXML private TextField txtTitle;
    @FXML private TextField txtArtist;
    @FXML private TextField txtCategory;
    @FXML private TextField txtFilepath;

    private SongManager songManager;
    private Stage stage;

    public void setStage(Stage stage) {
        this.stage = stage;
    }
    public SongEditorController() {
        songManager = new SongManager();
    }
    @FXML
    private void handleBrowse() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add( new FileChooser.ExtensionFilter("MP3 File", "*.mp3")
        );

        File file = fileChooser.showOpenDialog(stage);
        if (file != null) {
            txtFilepath.setText(file.getAbsolutePath());
        }
    }
    @FXML
    private void handleSave() {
        Song song = new Song(
                txtTitle.getText(),
                txtArtist.getText(),
                txtCategory.getText(),
                txtTime.getText(),
                txtFilepath.getFilepath()
        );
        SongManager createSong(song);
        stage.close();
    }
    @FXML private void handleCancel() {
        stage.close();
    }
}
