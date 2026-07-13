package com.internship.exercises;

import com.internship.db.DatabaseConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Exercise03_InternsWithTrackAndMentor {

    public record InternInfo(String name, String email, String trackName, String mentorName) {}

    public List<InternInfo> findInternsWithTrackAndMentor() {
        List<InternInfo> result = new ArrayList<>();
        String sql = """
                SELECT i.name, i.email, t.track_name, m.name AS mentor_name
                FROM interns i
                JOIN tracks t ON i.track_id = t.track_id
                LEFT JOIN mentors m ON i.mentor_id = m.mentor_id
                """;

        try (Connection conn = DatabaseConnection.getConnection();
             Statement statement = conn.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {

            while (rs.next()) {
                String name = rs.getString("name");
                String email = rs.getString("email");
                String trackName = rs.getString("track_name");
                String mentorName = rs.getString("mentor_name");

                result.add(new InternInfo(name, email, trackName, mentorName));
            }

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }

        return result;
    }

    public static void main(String[] args) {
        Exercise03_InternsWithTrackAndMentor exercise = new Exercise03_InternsWithTrackAndMentor();
        List<InternInfo> list = exercise.findInternsWithTrackAndMentor();

        for (InternInfo info : list) {
            System.out.println("Intern: " + info.name() + " | Email: " + info.email()
                    + " | Track: " + info.trackName() + " | Mentor: " + info.mentorName());
        }

        System.out.println("\nTotal: " + list.size());
    }
}
