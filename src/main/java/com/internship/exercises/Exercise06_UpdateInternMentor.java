package com.internship.exercises;

import com.internship.db.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Exercise06_UpdateInternMentor {

    public void updateInternMentor(int internId, Integer mentorId) {
        String sql = "UPDATE interns SET mentor_id = ? WHERE intern_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql)) {

            if (mentorId != null) {
                statement.setInt(1, mentorId);
            } else {
                statement.setNull(1, java.sql.Types.INTEGER);
            }
            statement.setInt(2, internId);

            int rows = statement.executeUpdate();
            System.out.println("Rows updated: " + rows);

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Exercise06_UpdateInternMentor exercise = new Exercise06_UpdateInternMentor();
        exercise.updateInternMentor(6, 2);
    }
}
