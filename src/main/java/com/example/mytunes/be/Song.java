package com.example.mytunes.be;

public class Song {

    private int id;
    private String title;
    private String artist;
    private String category;
    private String time;
    private String filepath;

    public Song(int id, String title, String artist, String category, String time, String filepath) {
        this.id = id;
        this.title = title;
        this.artist = artist;
        this.category = category;
        this.time = time;
        this.filepath = filepath;
    }

    public Song(String title, String artist, String category, String time, String filepath) {
        this(-1, title, artist, category, time, filepath);
    }

    // --- REQUIRED BY DAO ---
    public void setId(int id) {
        this.id = id;
    }

    // --- Getters ---
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getArtist() { return artist; }
    public String getCategory() { return category; }
    public String getTime() { return time; }
    public String getFilepath() { return filepath; }
}
