package com.example.mytunes.dal.db;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.Statement;

public class DBInitializer {

    public static void init() {
        try (Connection conn = DBConnector.getConnection();
             Statement stmt = conn.createStatement()) {

            InputStream is = DBInitializer.class.getResourceAsStream("/init_db.sql");
            BufferedReader reader = new BufferedReader(new InputStreamReader(is));

            StringBuilder sql = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                sql.append(line);
            }

            stmt.execute(sql.toString());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
