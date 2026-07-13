package com.internship.exercises;

import com.internship.db.DatabaseConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Exercise11_CountInternsPerMentor {

    public void countInternsPerMentor() {
        String sql = """
                SELECT m.name AS mentor_name, COUNT(i.intern_id) AS intern_count
                FROM mentors m
                LEFT JOIN interns i ON m.mentor_id = i.mentor_id
                GROUP BY m.name
                ORDER BY intern_count DESC
                """;

        try (Connection conn = DatabaseConnection.getConnection();
             Statement statement = conn.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {

            while (rs.next()) {
                String mentorName = rs.getString("mentor_name");
                int count = rs.getInt("intern_count");
                System.out.println(mentorName + " -> " + count);
            }

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        new Exercise11_CountInternsPerMentor().countInternsPerMentor();
    }
}
