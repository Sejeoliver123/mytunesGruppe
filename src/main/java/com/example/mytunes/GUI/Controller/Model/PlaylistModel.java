package com.example.mytunes.GUI.Controller.Model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class PlaylistModel {
    private int id;
    private String name;
    private List<SongModel> songs = new ArrayList<>();
    public PlaylistModel p = new PlaylistModel();

    public PlaylistModel() {}
    public PlaylistModel(String name) {
        this.name = name;
    }

    public int getID() { return id; }
    public void setID(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<SongModel> getSongs() { return songs; }
    public void setSongs(List<SongModel> songs) { this.songs = songs; }
    public void addSong(SongModel s) { songs.add(s); }
    public void removeSong(int index) { songs.remove(index); }

    @Override
    public String toString() { return name; }

    @Override
    public boolean equals(Object o) {
        //Checks if the objects are the same reference
        if (this == o) return true;
        //Checks if the other object is null
        if (o == null) return false;
        //Checks if the other object is an instance of Playlist
        if (!(o instanceof PlaylistModel)) return false;
        //Casts the object to Playlist
        PlaylistModel p = (PlaylistModel) o;
        //Compare the IDs
        if ( this.id == p.id ) {
            return true;
        } else {
            return false;
        }
    }
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}


