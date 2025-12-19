package com.example.mytunes.bll.util;

import com.example.mytunes.be.Playlist;
import com.example.mytunes.dal.db.PlaylistDAO_DB;

import java.util.List;

public class PlaylistManager {

    private final PlaylistDAO_DB playlistDAO = new PlaylistDAO_DB();

    public List<Playlist> getAllPlaylists() {
        return playlistDAO.getAllPlaylists();
    }

    public Playlist createPlaylist(Playlist playlist) {
        return playlistDAO.createPlaylist(playlist);
    }

    public void deletePlaylist(Playlist playlist) {
        playlistDAO.deletePlaylist(playlist.getId());
    }
}
