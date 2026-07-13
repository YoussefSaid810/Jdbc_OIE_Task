package com.internship.exercises;

import com.internship.db.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Exercise16_HandleErrors {

    private void insertInternWithTrack(String name, String email, int trackId) {
        String sql = "INSERT INTO interns (name, email, start_date, track_id) VALUES (?, ?, CURRENT_DATE, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql)) {

            statement.setString(1, name);
            statement.setString(2, email);
            statement.setInt(3, trackId);
            statement.executeUpdate();
            System.out.println("Inserted: " + name);

        } catch (SQLException e) {
            System.err.println("Message:  " + e.getMessage());
            System.err.println("SQLState: " + e.getSQLState());
            System.err.println();
        }
    }

    private void insertInternProject(int internId, int projectId) {
        String sql = "INSERT INTO intern_projects (intern_id, project_id) VALUES (?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql)) {

            statement.setInt(1, internId);
            statement.setInt(2, projectId);
            statement.executeUpdate();
            System.out.println("Assigned intern " + internId + " to project " + projectId);

        } catch (SQLException e) {
            System.err.println("Message:  " + e.getMessage());
            System.err.println("SQLState: " + e.getSQLState());
            System.err.println();
        }
    }

    public static void main(String[] args) {
        Exercise16_HandleErrors exercise = new Exercise16_HandleErrors();

        System.out.println("=== Test 1: Duplicate intern email ===");
        exercise.insertInternWithTrack("Ali", "ali@example.com", 1);
        exercise.insertInternWithTrack("Ali", "ali@example.com", 1);

        System.out.println("=== Test 2: Invalid track_id ===");
        exercise.insertInternWithTrack("Sara", "sara@example.com", 9999);

        System.out.println("=== Test 3: Duplicate intern_projects ===");
        exercise.insertInternProject(1, 1);
        exercise.insertInternProject(1, 1);
    }
}
