package com.example.mytunes.gui.controllers;

import com.example.mytunes.be.Playlist;
import com.example.mytunes.be.Song;
import com.example.mytunes.bll.util.PlaylistManager;
import com.example.mytunes.bll.SongManager;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;

public class MainViewController {

    // PLAYLIST TABLE
    @FXML
    private TableView<Playlist> playlistTableView;
    @FXML
    private TableColumn<Playlist, String> colPlaylistName;
    @FXML
    private TableColumn<Playlist, Integer> colPlaylistSongs;
    @FXML
    private TableColumn<Playlist, String> colPlaylistTime;

    // SONGS TABLE
    @FXML
    private TableView<Song> songTableView;

    // SONGS IN PLAYLIST
    @FXML
    private ListView<Song> playlistSongsListView;

    // ===== MANAGERS =====
    private final PlaylistManager playlistManager = new PlaylistManager();
    private final SongManager songManager = new SongManager();

    // ===== INITIALIZATION =====
    @FXML
    private void initialize() {

        // --- Playlist table columns ---

        colTitle.setCellValueFactory(data -> data.getValue().titleProperty());
        colArtist.setCellValueFactory(data -> data.getValue().artistProperty());
        colCategory.setCellValueFactory(data -> data.getValue().categoryProperty());
        colTime.setCellValueFactory(data -> data.getValue().timeProperty());

        songTableView.getItems().setAll(songManager.getAllSongs());
    }

    // ===== LOAD DATA =====
    private void loadPlaylists() {
        playlistTableView.setItems(
                FXCollections.observableArrayList(
                        playlistManager.getAllPlaylists()
                )
        );
    }

    private void loadSongs() {
        songTableView.setItems(
                FXCollections.observableArrayList(
                        songManager.getAllSongs()
                )
        );
    }

    // ===== PLAYLIST SELECTION → SHOW SONGS =====
    private void setupPlaylistSelectionListener() {
        playlistTableView
                .getSelectionModel()
                .selectedItemProperty()
                .addListener((obs, oldPlaylist, selectedPlaylist) -> {
                    if (selectedPlaylist != null) {
                        playlistSongsListView.setItems(
                                FXCollections.observableArrayList(
                                        selectedPlaylist.getSongs()
                                )
                        );
                    } else {
                        playlistSongsListView.getItems().clear();
                    }
                });
    }
}
