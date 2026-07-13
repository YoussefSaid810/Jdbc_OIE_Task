package com.internship.exercises;

import com.internship.db.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Exercise07_DeleteInternById {

    public void deleteInternById(int id) {
        String sql = "DELETE FROM interns WHERE intern_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql)) {

            statement.setInt(1, id);

            int rows = statement.executeUpdate();
            System.out.println("Rows deleted: " + rows);

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Exercise07_DeleteInternById exercise = new Exercise07_DeleteInternById();
        exercise.deleteInternById(1);
    }
}
