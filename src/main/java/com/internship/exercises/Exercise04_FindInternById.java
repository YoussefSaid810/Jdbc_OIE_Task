package com.internship.exercises;

import com.internship.db.DatabaseConnection;
import com.internship.model.Intern;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class Exercise04_FindInternById {

    public Intern findInternById(int id) {
        String sql = "SELECT * FROM interns WHERE intern_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    int internId = rs.getInt("intern_id");
                    String name = rs.getString("name");
                    String email = rs.getString("email");
                    LocalDate startDate = rs.getDate("start_date").toLocalDate();
                    int trackId = rs.getInt("track_id");
                    int mentorIdRaw = rs.getInt("mentor_id");
                    Integer mentorId = rs.wasNull() ? null : mentorIdRaw;

                    return new Intern(internId, name, email, startDate, trackId, mentorId);
                }
            }

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }

        return null;
    }

    public static void main(String[] args) {
        Exercise04_FindInternById exercise = new Exercise04_FindInternById();
        Intern intern = exercise.findInternById(1);

        if (intern != null) {
            System.out.println(intern);
        } else {
            System.out.println("Intern not found.");
        }
    }
}
