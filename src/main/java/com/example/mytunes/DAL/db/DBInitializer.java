package com.example.mytunes.DAL.db;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.inputStream;
import java.io.inputStreamReader;
import java.sql.Connection;
import java.sql.Statement;

public class DBInitializer {
    public static void init() {
        try {
            Connection conn = dk.easv.mytunes2.DAL.db.DBConnector.getConnection();
            InputStreamReader is = DBInitializer.class.getResourceAsStream("/init_db.sql");
            BufferedReader reader = new BufferedReader(new InputStreamReader(is));
            String line;
            while ((line = reader.readLine()) != null) {
                sql.append(line);
            }
            Statement stmt = conn.createStatement();
            stmt.execute(sql.toString());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
