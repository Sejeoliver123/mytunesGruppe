package com.example.mytunes.be;

import javafx.beans.property.*;

public class Playlist {

    private final IntegerProperty id = new SimpleIntegerProperty();
    private final StringProperty name = new SimpleStringProperty();
    private final IntegerProperty songCount = new SimpleIntegerProperty(0);
    private final StringProperty totalTime = new SimpleStringProperty("00:00");

    public Playlist(int id, String name, int songCount, String totalTime) {
        this.id.set(id);
        this.name.set(name);
        this.songCount.set(songCount);
        this.totalTime.set(totalTime);
    }

    public int getId() {
        return id.get();
    }

    public IntegerProperty idProperty() {
        return id;
    }

    public String getName() {
        return name.get();
    }

    public StringProperty nameProperty() {
        return name;
    }

    public IntegerProperty songCountProperty() {
        return songCount;
    }

    public StringProperty totalTimeProperty() {
        return totalTime;
    }

    @Override
    public String toString() {
        return name.get();
    }
}
