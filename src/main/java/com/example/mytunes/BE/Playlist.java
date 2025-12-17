package dk.easv.mytunes2.BE;

import java.util.ArrayList;
import java.util.List;

public class Playlist {
    private int id;
    private String name;
    private List<PlaylistItem> songs = new ArrayList<>();

    public Playlist(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public Playlist(String name) {
        this(-1, name);
    }

    public int getId() {
        return id; }
    public String getName() {
        return name; }
    public List<PlaylistItem> getSongs() {
        return songs; }

    public void addSong(PlaylistItem item) {
        songs.add(item); }

    @Override
    public String toString() {
        return name;
    }
}