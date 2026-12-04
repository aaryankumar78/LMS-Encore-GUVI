package com.smartlms.dao;

import com.smartlms.model.Course;
import com.smartlms.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentDAO {
    public boolean enroll(long userId, long courseId) throws SQLException {
        String sql = "INSERT IGNORE INTO enrollments(user_id, course_id) VALUES (?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, userId);
            ps.setLong(2, courseId);
            return ps.executeUpdate() == 1;
        }
    }

    public List<Course> findCoursesForUser(long userId) throws SQLException {
        String sql = "SELECT c.id, c.title, c.description, c.instructor " +
            "FROM courses c JOIN enrollments e ON c.id=e.course_id WHERE e.user_id=? ORDER BY e.enrolled_at DESC";
        List<Course> courses = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) courses.add(new Course(rs.getLong("id"), rs.getString("title"),
                    rs.getString("description"), rs.getString("instructor")));
            }
        }
        return courses;
    }
}
