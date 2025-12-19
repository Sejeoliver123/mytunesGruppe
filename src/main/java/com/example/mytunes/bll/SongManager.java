package com.example.mytunes.bll;

import com.example.mytunes.be.Song;
import com.example.mytunes.dal.db.SongDAO_DB;
import java.util.List;

public class SongManager {

    private final SongDAO_DB songDAO;

    public SongManager() {
        songDAO = new SongDAO_DB();
    }
    public List<Song> getAllSongs() {
        return songDAO.getAllSongs();
    }
    public Song createSong(Song song) {
        return songDAO.createSong(song);
    }

    public void deleteSong(Song song) {
        songDAO.deleteSong(song);
    }
}

