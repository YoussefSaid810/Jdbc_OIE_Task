package com.internship.exercises;

import com.internship.db.DatabaseConnection;
import com.internship.model.Intern;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Exercise08_FindInternsByTrackName {

    public List<Intern> findInternsByTrackName(String trackName) {
        List<Intern> interns = new ArrayList<>();
        String sql = """
                SELECT * FROM interns i
                JOIN tracks t ON i.track_id = t.track_id
                WHERE t.track_name = ?
                """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, trackName);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    int id = rs.getInt("intern_id");
                    String name = rs.getString("name");
                    String email = rs.getString("email");
                    LocalDate startDate = rs.getDate("start_date").toLocalDate();
                    int trackId = rs.getInt("track_id");
                    int mentorIdRaw = rs.getInt("mentor_id");
                    Integer mentorId = rs.wasNull() ? null : mentorIdRaw;

                    interns.add(new Intern(id, name, email, startDate, trackId, mentorId));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }

        return interns;
    }

    public static void main(String[] args) {
        Exercise08_FindInternsByTrackName exercise = new Exercise08_FindInternsByTrackName();
        List<Intern> interns = exercise.findInternsByTrackName("Backend");

        for (Intern intern : interns) {
            System.out.println(intern);
        }

    }
}
