package com.example.mytunes.dal.db;

import com.example.mytunes.be.Song;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SongDAO_DB {
    public List<Song> getAllSongs() {
        List<Song> songs = new ArrayList<>();
        String sql = "SELECT * FROM song";

        try (Connection conn = DBConnector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql))

            while (rs.next()) {
                Song song = new Song(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("artist"),
                        rs.getString("category"),
                        rs.getString("time"),
                        rs.getString("filepath")
                );
                songs.add(song);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return songs;
    }

    public Song createSong(Song song) {
        String sql = "INSERT INTO song (title, artist, category, time, filepath) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, song.getTitle());
            ps.setString(2, song.getArtist());
            ps.setString(3, song.getCategory());
            ps.setString(4, song.getTime());
            ps.setString(5, song.getFilepath());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                song.setId(rs.getInt(1));
            }
            return song;

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void deleteSong(Song song) {
        String sql = "DELETE FROM song WHERE id = ?";

        try (Connection conn = DBConnector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, song.getId());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
