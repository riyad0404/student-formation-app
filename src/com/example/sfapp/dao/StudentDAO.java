package com.example.sfapp.dao;

import com.example.sfapp.db.Database;
import com.example.sfapp.model.Student;

import java.sql.*;
import java.util.*;

public class StudentDAO {
    public static List<Student> findByFormation(String formationId) {
        List<Student> res = new ArrayList<>();
        String sql = "SELECT id,name,moyenne,formation_id FROM Student WHERE formation_id=? ORDER BY name";
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, formationId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    res.add(new Student(
                        rs.getString("id"),
                        rs.getString("name"),
                        rs.getDouble("moyenne"),
                        rs.getString("formation_id")));
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return res;
    }

    public static void insert(Student s) throws Exception {
        validateMoyenne(s.getMoyenne());
        String sql = "INSERT INTO Student(id,name,moyenne,formation_id) VALUES(?,?,?,?)";
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, s.getId());
            ps.setString(2, s.getName());
            ps.setDouble(3, s.getMoyenne());
            ps.setString(4, s.getFormationId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new Exception("Erreur BD lors de l'insertion: " + e.getMessage(), e);
        }
    }

    private static void validateMoyenne(double m) throws Exception {
        if (m < 0 || m > 20) {
            throw new Exception("La moyenne doit être comprise entre 0 et 20.");
        }
    }
}