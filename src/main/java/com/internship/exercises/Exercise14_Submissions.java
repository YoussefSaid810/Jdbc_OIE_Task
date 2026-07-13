package com.internship.exercises;

import com.internship.db.DatabaseConnection;

import java.sql.*;
import java.time.LocalDateTime;

public class Exercise14_Submissions {

    public void insertSubmission(int internId, int projectId, int score) {
        String sql = "INSERT INTO submissions (intern_id, project_id, submitted_at, score) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql)) {

            statement.setInt(1, internId);
            statement.setInt(2, projectId);
            statement.setTimestamp(3, Timestamp.valueOf(LocalDateTime.now()));
            statement.setInt(4, score);

            int rows = statement.executeUpdate();
            System.out.println("Rows inserted: " + rows);

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    public void showAllSubmissions() {
        String sql = """
                SELECT s.submission_id, i.name AS intern_name, p.project_name,
                       s.submitted_at, s.score
                FROM submissions s
                JOIN interns i ON s.intern_id = i.intern_id
                JOIN projects p ON s.project_id = p.project_id
                ORDER BY s.submitted_at DESC
                """;

        try (Connection conn = DatabaseConnection.getConnection();
             Statement statement = conn.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {

            while (rs.next()) {
                int id = rs.getInt("submission_id");
                String internName = rs.getString("intern_name");
                String projectName = rs.getString("project_name");
                Timestamp submittedAt = rs.getTimestamp("submitted_at");
                int score = rs.getInt("score");

                System.out.println("ID: " + id + " | Intern: " + internName
                        + " | Project: " + projectName
                        + " | Submitted: " + submittedAt
                        + " | Score: " + score);
            }

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Exercise14_Submissions exercise = new Exercise14_Submissions();

        exercise.insertSubmission(1, 1, 85);
        System.out.println("---");
        exercise.showAllSubmissions();
    }
}
