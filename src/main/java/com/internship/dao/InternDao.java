package com.internship.dao;

import com.internship.db.DatabaseConnection;
import com.internship.model.Intern;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class InternDao {

    public List<Intern> findAll() {
        List<Intern> interns = new ArrayList<>();
        String sql = "SELECT intern_id, name, email, start_date, track_id, mentor_id FROM interns";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                interns.add(mapRow(rs));
            }

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }

        return interns;
    }

    public Intern findById(int id) {
        String sql = "SELECT * FROM interns WHERE intern_id = ?";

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

    public List<Intern> findByTrackName(String trackName) {
        List<Intern> interns = new ArrayList<>();
        String sql = """
                SELECT i.intern_id, i.name, i.email, i.start_date, i.track_id, i.mentor_id
                FROM interns i
                JOIN tracks t ON i.track_id = t.track_id
                WHERE t.track_name = ?
                """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql)) {

            statement.setString(1, trackName);

            try (ResultSet rs = statement.executeQuery()) {
                while (rs.next()) {
                    interns.add(mapRow(rs));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }

        return interns;
    }

    public void insert(String name, String email, LocalDate startDate, int trackId, Integer mentorId) {
        String sql = "INSERT INTO interns (name, email, start_date, track_id, mentor_id) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql)) {

            statement.setString(1, name);
            statement.setString(2, email);
            statement.setDate(3, Date.valueOf(startDate));
            statement.setInt(4, trackId);

            if (mentorId != null) {
                statement.setInt(5, mentorId);
            } else {
                statement.setNull(5, Types.INTEGER);
            }

            int rows = statement.executeUpdate();
            System.out.println("Rows inserted: " + rows);

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    public void updateMentor(int internId, Integer mentorId) {
        String sql = "UPDATE interns SET mentor_id = ? WHERE intern_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql)) {

            if (mentorId != null) {
                statement.setInt(1, mentorId);
            } else {
                statement.setNull(1, Types.INTEGER);
            }
            statement.setInt(2, internId);

            int rows = statement.executeUpdate();
            System.out.println("Rows updated: " + rows);

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    public void deleteById(int id) {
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

    private Intern mapRow(ResultSet rs) throws SQLException {
        int id = rs.getInt("intern_id");
        String name = rs.getString("name");
        String email = rs.getString("email");
        LocalDate startDate = rs.getDate("start_date").toLocalDate();
        int trackId = rs.getInt("track_id");
        int mentorIdRaw = rs.getInt("mentor_id");
        Integer mentorId = rs.wasNull() ? null : mentorIdRaw;

        return new Intern(id, name, email, startDate, trackId, mentorId);
    }
}
