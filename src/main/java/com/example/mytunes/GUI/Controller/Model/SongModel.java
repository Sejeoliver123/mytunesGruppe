package com.example.mytunes.GUI.Controller.Model;

import java.util.Objects;

public class SongModel {
    //Data Object holding song info
    private int id;
    private String title;
    private String artist;
    private String category;
    private String time;

    public SongModel(String title, String artist, String category, String time) {
        this.title = title;
        this.artist = artist;
        this.category = category;
        this.time = time;
    }
    public int getId()  { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getArtist() { return artist; }
    public void setArtist(String artist) { this.artist = artist; }
    public String getCategory() { return category; }
    public void setCategory( String category) { this.category = category; }
    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    @Override
    //returns the song title, and if the artist is not null, adds " - " followed by the artist
    public String toString() {
        return title + (artist != null ? " - " + artist : "");

    }

    @Override
    //Checks if two Song objects are equal by comparing their id values
    //Returns true if both references are the same, or if the other object is a Song with the same id
    public boolean equals (Object o) {
        if (this == o) return true;
        if(!(o instanceof SongModel)) return false;
        SongModel song = (SongModel) o;
        return id == song.id;
    }

    @Override
    //Generates a hashcode based only on the song id
    //This ensures consistency with equals(): songs with the same id have the same hashcode
    public int hashCode() {
        return Objects.hash(id);
    }
}
