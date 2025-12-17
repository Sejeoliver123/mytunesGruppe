package dk.easv.mytunes2.DAL.db;

import dk.easv.mytunes2.BE.Playlist;
import mytunes.be.Playlist;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlaylistDAO_DB {
    public List<Playlist> getAllPlaylists() {
        List<Playlist> playlists = new ArrayList<>();

        String sql = "SELECT * FROM playlists";

        try (Connection conn = dk.easv.mytunes2.DAL.db.DBConnector.getConnecton();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Playlists.add(new Playlist(
                        rs.getInt("id"),
                        rs.getString("name")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return playlists;
    }

    public Playlist createPlaylist(Playlist playlist) {
        String sql = "INSERT INTO playlists (name) VALUES (?)";

        try (Connection conn = dk.easv.mytunes2.DAL.db.DBConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, playlist.getName());
            stmt.executeUpdate();

            ResultSet keys = stmt.GetGeneratedKeys();
            if (keys.next()) {
                return new Playlist(keys.getInt(1), playlist.getName());
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public void deletePlaylist(int id) {
        String sql = "DELETE FROM playlists WHERE id = ?";

        try (Connection conn = dk.easv.mytunes2.DAL.db.DBConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
