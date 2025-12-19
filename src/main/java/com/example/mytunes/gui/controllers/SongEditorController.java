package com.example.mytunes.gui.controllers;

import com.example.mytunes.be.Song;
import com.example.mytunes.bll.SongManager;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.io.File;

public class SongEditorController {

    @FXML private TextField txtTitle;
    @FXML private TextField txtArtist;
    @FXML private TextField txtCategory;
    @FXML private TextField txtTime;
    @FXML private TextField txtFilepath;

    private SongManager songManager;
    private Stage stage;

    @FXML
    private void initialize() {
        songManager = new SongManager();
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    @FXML
    private void handleSave() {

        Song song = new Song(
                txtTitle.getText(),
                txtArtist.getText(),
                txtCategory.getText(),
                txtTime.getText(),
                txtFilepath.getText()
        );

        songManager.createSong(song);
        stage.close();
    }

    @FXML
    private void handleCancel() {
        stage.close();
    }
}
