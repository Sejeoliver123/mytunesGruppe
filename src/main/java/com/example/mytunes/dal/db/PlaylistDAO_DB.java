package com.example.mytunes.dal.db;

import com.example.mytunes.be.Playlist;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlaylistDAO_DB {

    // =========================
    // GET ALL PLAYLISTS
    // =========================
    public List<Playlist> getAllPlaylists() {
        List<Playlist> playlists = new ArrayList<>();
        String sql = "SELECT id, name FROM playlist";

        try (Connection conn = DBConnector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Playlist playlist = new Playlist(
                        rs.getInt("id"),
                        rs.getString("name"),
                        0,
                        "00:00"
                );
                playlists.add(playlist);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return playlists;
    }

    // =========================
    // CREATE PLAYLIST
    // =========================
    public Playlist createPlaylist(Playlist playlist) {
        String sql = "INSERT INTO playlist (name) VALUES (?)";

        try (Connection conn = DBConnector.getConnection();
             PreparedStatement ps =
                     conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, playlist.getName());
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                return new Playlist(rs.getInt(1), playlist.getName(), 0, "00:00");
            }

            return playlist;

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // =========================
    // DELETE PLAYLIST
    // =========================
    public void deletePlaylist(int playlistId) {
        String sql = "DELETE FROM playlist WHERE id = ?";

        try (Connection conn = DBConnector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, playlistId);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
