package com.internship.exercises;

import com.internship.db.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;

public class Exercise05_InsertIntern {

    public void insertIntern(String fullName, String email, LocalDate joinDate, int trackId, Integer mentorId) {
        String sql = "INSERT INTO interns (name, email, start_date, track_id, mentor_id) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql)) {

            statement.setString(1, fullName);
            statement.setString(2, email);
            statement.setDate(3, java.sql.Date.valueOf(joinDate));
            statement.setInt(4, trackId);

            if (mentorId != null) {
                statement.setInt(5, mentorId);
            } else {
                statement.setNull(5, java.sql.Types.INTEGER);
            }

            int rows = statement.executeUpdate();
            System.out.println("Rows inserted: " + rows);

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Exercise05_InsertIntern exercise = new Exercise05_InsertIntern();
        exercise.insertIntern("Youssef Said", "Ysaid@example.com", LocalDate.of(2024, 7, 1), 1, 1);
    }
}
