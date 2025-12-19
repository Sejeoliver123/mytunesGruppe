package com.example.mytunes.bll;

import com.example.mytunes.be.Song;
import com.example.mytunes.dal.db.PlaylistSongDAO_DB;

import java.util.List;

public class PlaylistSongManager {

    private final PlaylistSongDAO_DB playlistSongDAO;

    public PlaylistSongManager() {
        playlistSongDAO = new PlaylistSongDAO_DB();
    }

    public List<Song> getSongsInPlaylist(int playlistId) {
        return playlistSongDAO.getSongsInPlaylist(playlistId);
    }

    public void addSongToPlaylist(int playlistId, Song song) {
        playlistSongDAO.addSongToPlaylist(playlistId, song);
    }

    public void removeSongFromPlaylist(int playlistId, Song song) {
        playlistSongDAO.removeSongFromPlaylist(playlistId, song);
    }
}
