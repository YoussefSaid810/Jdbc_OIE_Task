package com.internship.exercises;

import com.internship.db.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Exercise09_ProjectsByInternName {

    public List<String> findProjectsByInternName(String fullName) {
        List<String> result = new ArrayList<>();
        String sql = """
                SELECT i.name AS intern_name, p.project_name
                FROM interns i
                JOIN intern_projects ip ON i.intern_id = ip.intern_id
                JOIN projects p ON ip.project_id = p.project_id
                WHERE i.name = ?
                """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql)) {

            statement.setString(1, fullName);

            try (ResultSet rs = statement.executeQuery()) {
                while (rs.next()) {
                    String internName = rs.getString("intern_name");
                    String projectName = rs.getString("project_name");
                    result.add(internName + " -> " + projectName);
                }
            }

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }

        return result;
    }

    public static void main(String[] args) {
        Exercise09_ProjectsByInternName exercise = new Exercise09_ProjectsByInternName();
        List<String> projects = exercise.findProjectsByInternName("Sara Ahmed");

        for (String project : projects) {
            System.out.println(project);
        }

        System.out.println("\nTotal: " + projects.size());
    }
}
