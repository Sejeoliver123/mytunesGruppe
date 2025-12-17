package dk.easv.mytunes2.DAL.db;

import mytunes.be.Song;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SongDAO_DB {
    public List<Song> getAllSongs() {
        List<Song> songs = new ArrayList<>();

        String sql = "SELECT * FROM Song";

        try (Connection conn = dk.easv.mytunes2.DAL.db.DBConnector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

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
            catch (SQLException e) {
                e.printStackTrace();
            }
            return songs;
        }
        public Song createSong(Song song) {
            String sql = """
                    INSERT INTO song (title, artist, category, time, filepath)
                    VALUES (?, ?, ?, ?, ?)
                    """;

            try (Connection conn = dk.easv.mytunes2.DAL.db.DBConnector.getConnection());
            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

                stmt.setString(1, song.getTitle());
                stmt.setString(2, song.getArtist());
                stmt.setString(3, song.getCategory());
                stmt.setString(4, song.getTime());
                stmt.setString(5, song.getFilepath());

                stmt.executeUpdate();

                ResultSet keys = stmt.getGeneratedKeys();
                if (keys.next()) {
                    return new Song(
                            keys.getInt(1),
                            song.getTitle(),
                            song.getArtist(),
                            song.getCategory(),
                            song.getTime(),
                            song.getFilepath()
                    );
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            return null;
        }

        public void deleteSong(int id) {
            String sql = "Delete FROM song WHERE id = ?";

            try (Connection conn = dk.easv.mytunes2.DAL.db.DBConnector.getConnection());
            PreparedStatement stmt = conn.prepareStatement(sql)) {

                stmt.setInt(1, id);
                stmt.executeUpdate();

            }catch SQLException e) {
                e.printStackTrace();
            }
        }
    }
}