package com.internship.dao;

import com.internship.db.DatabaseConnection;
import com.internship.model.Project;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProjectDao {

    public List<Project> findAll() {
        List<Project> projects = new ArrayList<>();
        String sql = "SELECT project_id, project_name, status FROM projects";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement statement = conn.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {

            while (rs.next()) {
                projects.add(mapRow(rs));
            }

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }

        return projects;
    }

    public Project findById(int id) {
        String sql = "SELECT project_id, project_name, status FROM projects WHERE project_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }

        return null;
    }

    public void insert(String projectName, String status) {
        String sql = "INSERT INTO projects (project_name, status) VALUES (?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql)) {

            statement.setString(1, projectName);
            statement.setString(2, status);

            int rows = statement.executeUpdate();
            System.out.println("Rows inserted: " + rows);

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    public void updateStatus(int projectId, String status) {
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

    public void deleteById(int id) {
        String sql = "DELETE FROM projects WHERE project_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql)) {

            statement.setInt(1, id);

            int rows = statement.executeUpdate();
            System.out.println("Rows deleted: " + rows);

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private Project mapRow(ResultSet rs) throws SQLException {
        return new Project(
                rs.getInt("project_id"),
                rs.getString("project_name"),
                rs.getString("status")
        );
    }
}
