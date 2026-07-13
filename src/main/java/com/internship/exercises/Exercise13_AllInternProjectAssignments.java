package com.internship.exercises;

import com.internship.db.DatabaseConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Exercise13_AllInternProjectAssignments {

    public void showAllAssignments() {
        String sql = """
                SELECT i.name AS intern_name, p.project_name, i.start_date
                FROM interns i
                JOIN intern_projects ip ON i.intern_id = ip.intern_id
                JOIN projects p ON ip.project_id = p.project_id
                ORDER BY i.name
                """;

        try (Connection conn = DatabaseConnection.getConnection();
             Statement statement = conn.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {

            while (rs.next()) {
                String internName = rs.getString("intern_name");
                String projectName = rs.getString("project_name");
                String startDate = rs.getString("start_date");
                System.out.println(internName + " | " + projectName + " | " + startDate);
            }

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new Exercise13_AllInternProjectAssignments().showAllAssignments();
    }
}
