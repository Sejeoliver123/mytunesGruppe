package com.example.mytunes.BE;

/**
 * The song class represents a single song in the application
 * It stores information such as the song's id, title, artist, category(genre), duration(time), and file-path
 * Management when the song is saved on the computer
 */

    //storing data
    public class Song {
        private int id;
        private String title;
        private String artist;
        private String category;
        private String time;
        private String filepath;

    //Constructor that creates a Song object and sets all its fields/properties
    public Song(int id, String title, String artist, String category, String
            time, String filepath) {
        this.id = id;              //sets the song's unique ID
        this.title = title;        //set the song title
        this.artist = artist;      //set the artist name
        this.category = category;  //set the song category/genre
        this.time = time;          //set the duration of the song
        this.filepath = filepath;  //Set the location of the song-file on the computer
    }
    //Constructor that creates a Song without specifying an ID
    public Song(String title, String artist, String category, String time, String filepath){
        this(-1, title, artist, category, time, filepath);
        //Calls the other constructors with ID=-1 as a placeholder
        //-1 means that the song does not have a real ID yet
    }
    //Getter&Setter-Methods: Allows other parts of the program to access private fields
    public int getId() { return id; }
    public void setId() { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getArtist() { return artist; }
    public void setArtist(String artist) { this.artist = artist; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }
    public String getFilepath() { return filepath; }
    public void setFilepath(String filepath) { this.filepath = filepath; }

    // toString method: defines how the Song will be displayed as a text
    @Override
    public String toString() {
        return title + " (" + artist + ")";
    }
}