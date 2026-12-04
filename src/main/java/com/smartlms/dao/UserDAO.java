package com.smartlms.dao;

import com.smartlms.model.User;
import com.smartlms.service.UserFactory;
import com.smartlms.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserDAO {
    public Optional<User> findByEmail(String email) throws SQLException {
        String sql = "SELECT id, name, email, password_hash, role FROM users WHERE email = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(UserFactory.create(
                        rs.getLong("id"), rs.getString("name"), rs.getString("email"),
                        rs.getString("password_hash"), rs.getString("role")));
                }
            }
        }
        return Optional.empty();
    }

    public long createStudent(String name, String email, String passwordHash) throws SQLException {
        String sql = "INSERT INTO users(name, email, password_hash, role) VALUES (?, ?, ?, 'STUDENT')";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, passwordHash);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) return keys.getLong(1);
            }
        }
        throw new SQLException("Could not create the student record.");
    }

    public List<User> findAllStudents() throws SQLException {
        String sql = "SELECT id, name, email, password_hash, role FROM users WHERE role='STUDENT' ORDER BY id DESC";
        List<User> students = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                students.add(UserFactory.create(rs.getLong("id"), rs.getString("name"),
                    rs.getString("email"), rs.getString("password_hash"), rs.getString("role")));
            }
        }
        return students;
    }
}
