package com.internship.exercises;

import com.internship.db.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Exercise15_UpdateProjectStatus {

    public void updateProjectStatus(int projectId, String status) {
        String sql = "UPDATE projects SET status = ? WHERE project_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql)) {

            statement.setString(1, status);
            statement.setInt(2, projectId);

            int rows = statement.executeUpdate();
            System.out.println("Rows updated: " + rows);

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new Exercise15_UpdateProjectStatus().updateProjectStatus(1, "completed");
    }
}
