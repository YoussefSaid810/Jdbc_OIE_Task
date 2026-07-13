package com.internship.exercises;

import com.internship.db.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Exercise12_AssignProjectToIntern {

    public void assignProjectToIntern(int internId, int projectId) {
        String sql = "INSERT INTO intern_projects (intern_id, project_id) VALUES (?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql)) {

            statement.setInt(1, internId);
            statement.setInt(2, projectId);

            int rows = statement.executeUpdate();
            System.out.println("Rows inserted: " + rows);

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        new Exercise12_AssignProjectToIntern().assignProjectToIntern(6, 1);
    }
}
