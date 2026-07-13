package com.internship.exercises;

import com.internship.db.DatabaseConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Exercise10_CountInternsPerTrack {

    public void countInternsPerTrack() {
        String sql = """
                SELECT t.track_name, COUNT(i.intern_id) AS intern_count
                FROM tracks t
                LEFT JOIN interns i ON t.track_id = i.track_id
                GROUP BY t.track_name
                ORDER BY intern_count DESC
                """;

        try (Connection conn = DatabaseConnection.getConnection();
             Statement statement = conn.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {

            while (rs.next()) {
                String trackName = rs.getString("track_name");
                int count = rs.getInt("intern_count");
                System.out.println(trackName + " -> " + count);
            }

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        new Exercise10_CountInternsPerTrack().countInternsPerTrack();
    }
}
