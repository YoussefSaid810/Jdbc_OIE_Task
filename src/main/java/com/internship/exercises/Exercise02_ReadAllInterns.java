package com.internship.exercises;

import com.internship.db.DatabaseConnection;
import com.internship.model.Intern;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Exercise02_ReadAllInterns {

    public List<Intern> findAllInterns() {
        List<Intern> interns = new ArrayList<>();
        String sql = "SELECT * FROM interns";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement statement = conn.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {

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

        } catch (SQLException e) {
            System.err.println("Error fetching interns: " + e.getMessage());
        }

        return interns;
    }

    public static void main(String[] args) {
        Exercise02_ReadAllInterns exercise = new Exercise02_ReadAllInterns();
        List<Intern> interns = exercise.findAllInterns();

        for (Intern intern : interns) {
            System.out.println(intern);
        }

        System.out.println("\nTotal interns: " + interns.size());
    }
}
