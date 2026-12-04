package com.smartlms.dao;

import com.smartlms.model.Course;
import com.smartlms.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO {
    public List<Course> findAll() throws SQLException {
        String sql = "SELECT id, title, description, instructor FROM courses ORDER BY id DESC";
        List<Course> courses = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) courses.add(map(rs));
        }
        return courses;
    }

    public long create(String title, String description, String instructor) throws SQLException {
        String sql = "INSERT INTO courses(title, description, instructor) VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, title);
            ps.setString(2, description);
            ps.setString(3, instructor);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) return keys.getLong(1);
            }
        }
        throw new SQLException("Could not create course.");
    }

    public boolean delete(long id) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("DELETE FROM courses WHERE id = ?")) {
            ps.setLong(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private Course map(ResultSet rs) throws SQLException {
        return new Course(rs.getLong("id"), rs.getString("title"),
            rs.getString("description"), rs.getString("instructor"));
    }
}
